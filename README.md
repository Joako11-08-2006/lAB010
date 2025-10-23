# CasasMontesinosSemana10

Aplicación Android (Jetpack Compose + MVVM) que muestra una lista de usuarios obtenida desde un servicio remoto. El proyecto está configurado para compilar con Gradle 8.13 y Android SDK 34.

## Tecnologías
- Android Gradle Plugin 8.x
- Gradle 8.13 (wrapper incluido)
- Kotlin (Compatibilidad con JDK 17)
- Jetpack Compose

## Requisitos
- JDK `17`
- Android SDK `34` (Android 14)
- Android Studio Koala o más reciente

## Configuración local
- Asegúrate de que `local.properties` tenga la ruta del SDK:
  ```
  sdk.dir=C:\\Users\\<TU_USUARIO>\\AppData\\Local\\Android\\Sdk
  ```
- Los repositorios están centralizados en `settings.gradle.kts` usando `dependencyResolutionManagement`.

## Compilar
- Windows:
  ```powershell
  .\gradlew.bat clean assembleDebug
  ```
- Linux/Mac:
  ```bash
  ./gradlew clean assembleDebug
  ```
- APK generado: `app/build/outputs/apk/debug/app-debug.apk`

## Ejecutar
- Desde Android Studio: Run en un dispositivo/emulador.
- Con `adb`:
  ```bash
  adb install -r app/build/outputs/apk/debug/app-debug.apk
  ```

## Estructura
```
app/
  src/main/
    AndroidManifest.xml
    java/com/casas/semana10_servicios/
      MainActivity.kt
      data/...
      ui/theme/...
      viewmodel/...
  build.gradle.kts
build.gradle.kts
settings.gradle.kts
gradle.properties
```

## Notas
- Comentario en `build.gradle.kts`: los repos se definen en `settings.gradle.kts` para una única fuente de verdad (`google()`, `mavenCentral()`).
- Warning conocido: parámetro `query` no usado en `MainActivity.kt` (no afecta el build).

## Troubleshooting
- Memoria baja durante el build: ajustado en `gradle.properties`. Si necesitas más:
  ```
  org.gradle.jvmargs=-Xmx2g -Dfile.encoding=UTF-8
  kotlin.daemon.jvmargs=-Xmx2g
  ```
- SDK no encontrado: revisa `local.properties`.

---
Proyecto listo para compilar y desplegar. Cualquier duda o mejora, ¡bienvenida!