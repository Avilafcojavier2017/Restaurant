
# Restaurant

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?logo=android&logoColor=white)
![Android Studio](https://img.shields.io/badge/Android%20Studio-3DDC84?logo=androidstudio&logoColor=white)
![Status](https://img.shields.io/badge/Estado-Completado-brightgreen)

<p align="center">
  <img src="app/src/main/res/drawable/logorestaurant.png" width="200" alt="Restaurant Logo">
</p>

## Descripción

Restaurant es una aplicación móvil para Android desarrollada en Kotlin como parte del desarrollo del ejercicio planteado en la Evaluacion 1 del ramo Programación II.

La aplicación permite gestionar el consumo de una mesa de restaurante, calcular los subtotales de los productos seleccionados, incorporar una propina opcional del 10% y determinar el monto total a pagar.

Los cálculos se actualizan automáticamente cuando el usuario modifica las cantidades de los productos o activa y desactiva la propina.

## Funcionalidades

- Visualización de los productos disponibles.
- Ingreso de cantidades por producto.
- Cálculo automático de subtotales.
- Cálculo del total de consumo.
- Incorporación opcional de una propina del 10%.
- Actualización dinámica del total a pagar.
- Formato monetario en pesos chilenos (CLP).
- Interfaz gráfica con imágenes de los productos.

## Captura de pantalla

<p align="center">
  <img src="docs/screenshots/restaurant.png" width="320" alt="Aplicación Restaurant en funcionamiento">
</p>

## Menú del restaurante

| Producto | Precio unitario |
|----------|----------------:|
| Pastel de Choclo | $12.000 |
| Cazuela | $10.000 |

## Tecnologías utilizadas

| Tecnología | Propósito |
|------------|-----------|
| Kotlin | Lenguaje de programación |
| Android Studio | Entorno de desarrollo |
| XML | Diseño de interfaz gráfica |
| ConstraintLayout | Distribución de componentes visuales |
| Gradle | Gestión de dependencias y compilación |
| JUnit | Pruebas unitarias |
| Git | Control de versiones |
| GitHub | Repositorio remoto |

## Arquitectura de la aplicación

La aplicación utiliza una separación entre las clases modelo y la Activity principal, permitiendo mantener la lógica de negocio independiente de la interfaz gráfica.

### Clases modelo

| Clase | Responsabilidad |
|-------|-----------------|
| ItemMenu | Representa un producto del menú y su precio unitario. |
| ItemMesa | Representa un producto seleccionado y su cantidad. Calcula el subtotal correspondiente. |
| CuentaMesa | Gestiona los productos de una mesa y calcula el consumo, la propina y el total a pagar. |

### MainActivity

La clase MainActivity es responsable de:

- Inicializar los componentes visuales.
- Instanciar las clases modelo.
- Gestionar los eventos de la interfaz.
- Actualizar las cantidades de los productos.
- Controlar la aplicación de la propina.
- Mostrar los resultados de los cálculos.
- Aplicar el formato monetario CLP.

## Diagrama de clases

```mermaid
classDiagram
    class ItemMenu {
        +String nombre
        +Int precio
    }

    class ItemMesa {
        +ItemMenu itemMenu
        +Int cantidad
        +calcularSubtotal() Int
    }

    class CuentaMesa {
        +Int mesa
        -MutableList items
        +Boolean aceptaPropina
        +agregarItem()
        +calcularTotalSinPropina() Int
        +calcularPropina() Int
        +calcularTotalConPropina() Int
    }

    CuentaMesa "1" o-- "0..*" ItemMesa
    ItemMesa "0..*" --> "1" ItemMenu
```

## Estructura del proyecto

```text
Restaurant/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/restaurant/
│   │   │   │   ├── model/
│   │   │   │   │   ├── CuentaMesa.kt
│   │   │   │   │   ├── ItemMenu.kt
│   │   │   │   │   └── ItemMesa.kt
│   │   │   │   └── MainActivity.kt
│   │   │   ├── res/
│   │   │   │   ├── drawable/
│   │   │   │   ├── layout/
│   │   │   │   │   └── activity_main.xml
│   │   │   │   └── values/
│   │   │   └── AndroidManifest.xml
│   │   ├── androidTest/
│   │   └── test/
│   └── build.gradle.kts
├── gradle/
├── .gitignore
├── build.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
├── settings.gradle.kts
└── README.md
```

## Lógica de cálculo

La aplicación utiliza las siguientes reglas:

- Subtotal = Precio unitario × Cantidad.
- Total de consumo = Suma de los subtotales.
- Propina = Total de consumo × 10%, si está activada.
- Total a pagar = Total de consumo + Propina.

### Ejemplo de funcionamiento

| Concepto | Monto |
|----------|------:|
| 3 Pasteles de Choclo | $36.000 |
| 4 Cazuelas | $40.000 |
| Total de consumo | $76.000 |
| Propina (10%) | $7.600 |
| **Total a pagar** | **$83.600** |

## Requisitos de ejecución

- Android Studio.
- Android SDK compatible con la configuración del proyecto.
- Emulador Android o dispositivo físico.
- Git.
- Conexión a Internet para la descarga inicial de dependencias.

## Instalación y ejecución

1. Clonar el repositorio:

   ```bash
   git clone https://github.com/Avilafcojavier2017/Restaurant.git
   ```

2. Abrir el proyecto Restaurant en Android Studio.
3. Esperar la sincronización de Gradle.
4. Seleccionar un emulador o dispositivo Android.
5. Ejecutar la aplicación mediante el botón Run.

## Pruebas

El proyecto incorpora pruebas unitarias para verificar la lógica de negocio y una estructura de pruebas instrumentadas de Android.

Para ejecutar las pruebas unitarias desde Windows:

```bash
gradlew.bat test
```

## Control de versiones

El proyecto utiliza Git para gestionar el historial de cambios y GitHub como repositorio remoto.

Los archivos de compilación, cachés, configuraciones locales y otros archivos innecesarios se excluyen mediante el archivo .gitignore.

## Autor

**Francisco Ávila**

Proyecto académico de desarrollo de aplicaciones móviles con Kotlin.

## Estado del proyecto

Desarrollo completado.
