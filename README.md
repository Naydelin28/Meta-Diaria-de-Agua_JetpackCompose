# Meta Diaria de Agua - Jetpack Compose

**Nombre completo:** Naydelin Catalina Ortiz Gomez  
**Fecha:** 30 de noviembre de 2026  
---

## Preguntas

### 1. ¿Dónde se guarda físicamente el archivo de SharedPreferences y qué formato tiene?

Se guarda en la ruta interna de la aplicación:
`/data/data/com.example.sharedpreference/shared_prefs/`
Tiene formato **XML**.

### 2. ¿Qué diferencia hay entre apply() y commit()? ¿Cuál usaste y por qué?

- **apply()**: Guarda los datos de forma **asíncrona** (en segundo plano), no devuelve valor, es más rápido y no bloquea el hilo principal.
- **commit()**: Guarda los datos de forma **síncrona** (inmediata), devuelve un `boolean` indicando si fue exitoso, puede bloquear el hilo principal.

**Usé `apply()`** porque es más eficiente, no bloquea la UI y no necesitamos confirmar el resultado inmediatamente.

### 3. ¿Qué pasa con los datos al desinstalar la app? ¿Y al limpiar el almacenamiento desde Ajustes del teléfono?

- **Al desinstalar la app:** Los datos de SharedPreferences se **eliminan completamente**, ya que se almacenan en el espacio privado de la aplicación.
- **Al limpiar el almacenamiento desde Ajustes:** Los datos también se **borran**, ya que se elimina el directorio privado de la aplicación.

---

## 🛠️ Tecnologías

- Kotlin
- Jetpack Compose
- SharedPreferences
