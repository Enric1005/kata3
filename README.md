# Kata3

### 👥 Autor
[Enrique Sosa Ojeda](https://github.com/Enric1005)

## 1. Objetivo de la entrega

Proyecto Java para aprender el uso de APIS externas. El programa obtiene usuarios aleatorios de la API pública [Random User](https://randomuser.me/), convierte la respuesta JSON en objetos de dominio y guarda en disco la foto de cada usuario.

La clase de dominio es `User`, que contiene los atributos `name`, `birthday` y `picture`. La lectura y el almacenamiento se definen como interfaces, de modo que el origen y el destino de los datos pueden cambiarse sin modificar el dominio.

## 2. Cómo compilar y ejecutar

**Desde IntelliJ IDEA:** abrir la carpeta del proyecto y ejecutar `Main` con el botón ▶ junto al método `main`.

Se necesita conexión a Internet. Al ejecutarlo se descargan 10 usuarios y sus fotos se guardan en la carpeta `users/`, con el nombre de cada usuario y extensión `.jpg`.

## 3. Dependencias y versión de JDK

- JDK: Oracle OpenJDK 27
- Gestor de dependencias: Maven
- Gson 2.15.0

## 4. Estructura de la entrega y clases principales

```
kata3/
├── src/main/java/software/ulpgc/katas/
│   ├── adapters/
│   │   ├── FileUserStore.java
│   │   ├── RandomUserReader.java
│   │   └── UserDto.java
│   ├── model/
│   │   └── User.java
│   ├── ports/
│   │   ├── UserReader.java
│   │   └── UserStore.java
│   └── Main.java
├── pom.xml
├── .gitignore
└── README.md
```

- **`User`** (`model`): `record` con el nombre, la fecha de nacimiento y la foto en bytes.
- **`UserReader`** (`ports`): interfaz que lee una cantidad `n` de usuarios.
- **`UserStore`** (`ports`): interfaz que almacena un usuario.
- **`RandomUserReader`** (`adapters`): consulta la API con `HttpClient`, interpreta el JSON con Gson y descarga la foto de cada usuario.
- **`UserDto`** (`adapters`): representa la estructura del JSON de la API.
- **`FileUserStore`** (`adapters`): guarda la foto de cada usuario en un fichero, creando la carpeta si no existe.
- **`Main`**: lee 10 usuarios y los almacena.

Paquete base: `software.ulpgc.katas`.

## 5. Flujo Git usado

- **Ramas:** `master` y `develop`.
- **Proceso:** `master` contiene la creación del proyecto. El trabajo y los commits posteriores se realizaron en `develop`, que se subió a GitHub.

## 6. Vídeo explicativo (máximo 7 minutos)

▶️ [Ver vídeo](https://www.youtube.com/watch?v=2RUbKXOobcU)
