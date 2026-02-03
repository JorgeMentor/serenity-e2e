package com.jorgito.qa.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

public class OpenDemoblaze {

    public static Task open() {
        return Task.where("{0} abre Demoblaze",
                Open.url("https://www.demoblaze.com/")
        );
    }
}