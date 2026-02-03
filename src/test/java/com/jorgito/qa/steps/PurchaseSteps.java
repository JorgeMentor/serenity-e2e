package com.jorgito.qa.steps;

import com.jorgito.qa.model.Buyer;
import com.jorgito.qa.tasks.OpenDemoblaze;
import com.jorgito.qa.ui.DemoblazePage;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.ensure.Ensure;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class PurchaseSteps {

    private Actor user;
    private WebDriver driver;

    @Before
    public void setUp() {
        user = Actor.named("User");
        driver = Serenity.getDriver(); // Serenity crea y maneja el driver
        user.can(BrowseTheWeb.with(driver));
    }

    @Given("que el usuario abre Demoblaze")
    public void abre_demoblaze() {
        user.attemptsTo(OpenDemoblaze.open());
    }

    @When("agrega dos productos al carrito")
    public void agrega_dos_productos() {
        user.attemptsTo(
                Click.on(DemoblazePage.productLinkByName("Samsung galaxy s6")),
                Click.on(DemoblazePage.ADD_TO_CART),
                AcceptAlertIfPresent.withTimeoutSeconds(5),

                Click.on(DemoblazePage.HOME),

                Click.on(DemoblazePage.productLinkByName("Nokia lumia 1520")),
                Click.on(DemoblazePage.ADD_TO_CART),
                AcceptAlertIfPresent.withTimeoutSeconds(5),

                // Esto ES "visualizar el carrito" (navega explícitamente al carrito)
                Click.on(DemoblazePage.CART_LINK)
        );
    }

    // --- Caso base (hardcode), lo dejamos para el escenario E2E original ---
    @And("completa el formulario de compra")
    public void completa_formulario() {
        completa_el_formulario("Jorge QA", "Ecuador", "Quito", "4111111111111111", "01", "2026");
    }

    @When("completa el formulario de compra con {string} {string} {string} {string} {string} {string}")
    public void completa_el_formulario(String name, String country, String city,
                                       String card, String month, String year) {

        Buyer b = new Buyer(name, country, city, card, month, year);

        user.attemptsTo(
                Click.on(DemoblazePage.PLACE_ORDER),
                Enter.theValue(b.name).into(DemoblazePage.NAME),
                Enter.theValue(b.country).into(DemoblazePage.COUNTRY),
                Enter.theValue(b.city).into(DemoblazePage.CITY),
                Enter.theValue(b.card).into(DemoblazePage.CARD),
                Enter.theValue(b.month).into(DemoblazePage.MONTH),
                Enter.theValue(b.year).into(DemoblazePage.YEAR),
                Click.on(DemoblazePage.PURCHASE)
        );
    }

    // --- ✅ Criterio 4: Consumo CSV ---
    @And("completa el formulario de compra desde csv {string}")
    public void completa_formulario_desde_csv(String csvFile) {
        List<Buyer> buyers = loadBuyersFromCsv("data/" + csvFile);

        if (buyers.isEmpty()) {
            throw new AssertionError("El archivo CSV está vacío o no se pudo leer: " + csvFile);
        }

        // Ejecuta una compra por cada fila del CSV.
        // Para NO romper el Then, dejamos la última compra con el modal abierto (sin darle OK).
        for (int i = 0; i < buyers.size(); i++) {
            Buyer b = buyers.get(i);
            boolean isLast = (i == buyers.size() - 1);

            user.attemptsTo(
                    Click.on(DemoblazePage.PLACE_ORDER),
                    Enter.theValue(b.name).into(DemoblazePage.NAME),
                    Enter.theValue(b.country).into(DemoblazePage.COUNTRY),
                    Enter.theValue(b.city).into(DemoblazePage.CITY),
                    Enter.theValue(b.card).into(DemoblazePage.CARD),
                    Enter.theValue(b.month).into(DemoblazePage.MONTH),
                    Enter.theValue(b.year).into(DemoblazePage.YEAR),
                    Click.on(DemoblazePage.PURCHASE)
            );

            // Validamos que salió el modal de confirmación en cada compra
            user.attemptsTo(Ensure.that(DemoblazePage.CONFIRM_TITLE).isDisplayed());

            // Cerramos solo si NO es el último, para que el Then valide la confirmación final
            if (!isLast) {
                user.attemptsTo(Click.on(DemoblazePage.OK));
            }
        }
    }

    @Then("se confirma la compra exitosamente")
    public void confirma_compra() {
        user.attemptsTo(
                Ensure.that(DemoblazePage.CONFIRM_TITLE).isDisplayed(),
                Click.on(DemoblazePage.OK)
        );
    }

    /**
     * Task para aceptar el alert cuando aparezca (Demoblaze a veces demora en mostrarlo).
     * Evita el error: org.openqa.selenium.NoAlertPresentException: no such alert
     */
    public static class AcceptAlertIfPresent implements Task {

        private final int timeoutSeconds;

        private AcceptAlertIfPresent(int timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
        }

        public static AcceptAlertIfPresent withTimeoutSeconds(int seconds) {
            return new AcceptAlertIfPresent(seconds);
        }

        @Override
        public <T extends Actor> void performAs(T actor) {
            WebDriver driver = BrowseTheWeb.as(actor).getDriver();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));

            try {
                Alert alert = wait.until(ExpectedConditions.alertIsPresent());
                alert.accept();
            } catch (Exception e) {
                throw new AssertionError(
                        "No apareció el alert de 'Add to cart' en " + timeoutSeconds + "s. " +
                        "Demoblaze puede estar lento o el click no disparó el alert."
                );
            }
        }
    }

    // ---------- Helper: leer buyers.csv desde src/test/resources ----------
    private List<Buyer> loadBuyersFromCsv(String resourcePath) {
        List<Buyer> buyers = new ArrayList<>();

        try (InputStream is = getClass().getClassLoader().getResourceAsStream(resourcePath)) {

            if (is == null) {
                throw new AssertionError("No se encontró el CSV en resources: " + resourcePath);
            }

            try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {

                String line;
                boolean isFirstLine = true;

                while ((line = br.readLine()) != null) {
                    line = line.trim();
                    if (line.isEmpty()) continue;

                    // Salta header
                    if (isFirstLine) {
                        isFirstLine = false;
                        continue;
                    }

                    // CSV simple: name,country,city,card,month,year
                    String[] parts = line.split(",", -1);
                    if (parts.length < 6) {
                        throw new AssertionError("Fila CSV inválida (se esperaban 6 columnas): " + line);
                    }

                    String name = parts[0].trim();
                    String country = parts[1].trim();
                    String city = parts[2].trim();
                    String card = parts[3].trim();
                    String month = parts[4].trim();
                    String year = parts[5].trim();

                    buyers.add(new Buyer(name, country, city, card, month, year));
                }
            }

        } catch (Exception e) {
            throw new AssertionError("Error leyendo CSV: " + resourcePath + " | " + e.getMessage(), e);
        }

        return buyers;
    }
}