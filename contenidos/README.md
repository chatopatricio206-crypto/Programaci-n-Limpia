Proyecto: Sistema de Contenidos Audiovisuales
Unidad 4 – Programación Limpia y POO  
Universidad Politécnica Salesiana

 1. Descripción del Proyecto
 
Este sistema permite gestionar diferentes tipos de contenidos audiovisuales como:
- Películas  
- Series de TV  
- Documentales  
- Actores  
- Temporadas  
- Investigadores  

El proyecto sigue las indicaciones de la Unidad 4, incluyendo:
- Manejo de archivos CSV  
- Código limpio y refactorización  
- Principios SOLID  
- Patrón MVC (Modelo – Vista – Controlador)  
- Pruebas unitarias con JUnit  

---

 2. Arquitectura del Proyecto (MVC)

 * Modelo
Incluye las clases que representan la información del sistema:
Pelicula, SerieDeTV, Actor, Documental, Temporada, Investigador, etc.

 * Vista
`ConsoleView` es la interfaz de usuario por consola.  
Aquí se muestran menús y se recibe información del usuario.

 * Controlador
`MediaController` maneja la lógica del sistema y conecta la vista con el modelo.  
También utiliza `CSVHandler` para leer y guardar información en archivos CSV.

---

 3. Manejo de Archivos CSV
El sistema puede:

 * Lectura  
Cargar información desde archivos CSV para inicializar objetos.

 * Escritura  
Guardar el estado del sistema en archivos CSV.  
Esto permite almacenar el registro de películas, series, actores, etc.

---

 4. Código Limpio y Refactorización
 
Se aplicaron varios conceptos de programación limpia:
- Métodos más cortos y fáciles de entender  
- Eliminación de duplicaciones  
- Nombres descriptivos para clases y funciones  
- Comentarios solo cuando son necesarios  
- Separación de responsabilidades  

Esto ayuda a que el código sea más claro y fácil de mantener.

---

 5. Aplicación de Principios SOLID

**SRP – Responsabilidad Única:**  
Cada clase tiene un propósito específico (por ejemplo, Actor solo maneja información del actor).

**OCP – Abierto/Cerrado:**  
El sistema permite agregar nuevas clases sin modificar las existentes.

**LSP – Sustitución:**  
Las clases hijas pueden reemplazar a la clase padre sin causar errores.

**ISP – Segregación de Interfaces:**  
Se usan clases específicas en lugar de obligar a depender de métodos innecesarios.

**DIP – Inversión de Dependencias:**  
El controlador trabaja con abstracciones, no con implementaciones rígidas.

---

 6. Pruebas Unitarias (JUnit)

Se desarrollaron pruebas para verificar el funcionamiento del sistema.  
Incluyen pruebas para:

- Actor  
- Película  
- Serie  
- Documental  
- Investigador  
- Temporada  
- CSVHandler  

Estas pruebas validan:
- Constructores  
- Métodos principales  
- Reglas de negocio (por ejemplo, no permitir duplicados)  
- Lectura y escritura de CSV  

Para ejecutarlas:
