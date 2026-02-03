
# 📝 Conclusiones y Observaciones – Prueba E2E Demoblaze

## ✅ Resultados generales
- Todos los escenarios ejecutaron **exitosamente**
- No se presentaron errores ni fallos durante la ejecución
- La cobertura funcional alcanzó el **100%**
- Los reportes de Serenity se generaron correctamente

---

## 🔍 Observaciones durante la prueba

### 1. Comportamiento de la aplicación
- Demoblaze presenta **alerts asíncronos** al agregar productos al carrito
- Fue necesario manejar explícitamente los **alerts** para evitar errores de sincronización
- El sitio puede presentar **latencias variables**, por lo que se utilizaron esperas controladas

---

### 2. Automatización
El uso de **Serenity BDD + Screenplay** permitió:

- Código más limpio y mantenible
- Separación clara de responsabilidades
- Steps más legibles y orientados al negocio
- Reutilización de componentes (Tasks, UI, Models)
- Escalabilidad del proyecto

---

### 3. Datos de prueba
- Se implementó el consumo de datos desde archivo **CSV**
- Esto permite:
  - Ejecutar múltiples combinaciones de datos
  - Evitar datos hardcodeados
  - Facilitar mantenimiento y extensión de pruebas

---

## 🚀 Consideraciones finales
- El framework utilizado es adecuado para pruebas E2E complejas
- Serenity proporciona reportes visuales claros y detallados
- La solución es fácilmente extensible a nuevos escenarios
- El enfoque aplicado cumple con buenas prácticas de automatización profesional