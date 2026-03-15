# 🏥 Sistema de Gestión de Pacientes (MVC + Java Swing)

Este es un sistema de escritorio diseñado para la administración eficiente de pacientes. Utiliza el patrón de diseño **Modelo-Vista-Controlador (MVC)** para separar la lógica de negocio, la interfaz gráfica y la persistencia de datos.

## ✨ Características Principales
- **Gestión Completa (CRUD):** Registro, consulta, búsqueda y eliminación de pacientes.
- **Estructura de Datos Optimizada:** Implementación de una **Lista Enlazada Simple** para la gestión de nodos en memoria, permitiendo inserciones $O(1)$.
- **Persistencia de Datos:** Conexión a base de datos relacional mediante **JDBC**.
- **Interfaz Intuitiva:** Menú interactivo desarrollado con **Java Swing** y diseño responsivo con Layouts.
- **Validaciones Robustas:** Control de duplicados de ID, tipos de datos y rangos de edad (0-120).

## 🛠️ Tecnologías Utilizadas

- **Lenguaje:** Java 17+
- **Interfaz Gráfica:** Java Swing
- **Base de Datos:** MySQL / MariaDB (vía phpMyAdmin/XAMPP)
- **Conector:** MySQL Connector/J 8.x (Driver JDBC)

## 📦 Configuración del MySQL Connector (Obligatorio)

Para que Java pueda comunicarse con la base de datos en **phpMyAdmin**, sigue estos pasos:

1. Clona el repositorio:
   ```
   git clone git@github.com:Nicovel98/Gestionar_Pacientes.git
   ```
2. **Descarga:** Ve a [MySQL Community Downloads Connector](https://dev.mysql.com/downloads/connector/j/) y descarga el archivo "Platform Independent (ZIP)".
3. **Extracción:** Copia el archivo `.jar` (ej. `mysql-connector-j-9.x.x.jar`) a una carpeta llamada `lib` dentro de tu proyecto.

## 🚀 Guía de Instalación y Ejecución
1. Configura la base de datos:
   - **Ejecuta** el script `db/SistemaClinico.sql` para crear la base de datos.
   - **Ejecuta** `db/inserts.sql` para insertar datos de prueba.
2. Compila el proyecto *(Usa la versión de tu connector)*:
   ```
   javac -cp lib/mysql-connector-j-9.x.x.jar -d out $(find . -name '*.java')
   ```
3. Ejecuta la aplicación:
   ```
   java -cp out:lib/mysql-connector-j-9.x.x.jar controller.Main
   ```
