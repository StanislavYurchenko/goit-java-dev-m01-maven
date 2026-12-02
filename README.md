# goit-java-dev-m01-maven

An educational Maven project demonstrating how to integrate an external library from Maven Central (`Gson`) and package the application into an executable Fat JAR (`myname.jar`).

## Functionality

When launched, the application creates a `Person` object with a first and last name in English, serializes it into JSON format using the Google Gson library, and prints the result to the console:

```json
{"name":"Stanislav","lastName":"Yurchenko"}
```

## Tech Stack

* **Java** 25
* **Apache Maven** (configured with `maven-assembly-plugin` to build a Fat JAR)
* **Google Gson** `2.15.0`

## Build and Run

### 1. Build the executable JAR file

Run the following command in the project root directory (or execute the `package` lifecycle phase via the Maven tool window in IntelliJ IDEA):

```bash
mvn package
```

After a successful build, the executable Fat JAR will be generated at `target/myname.jar`.

### 2. Run the application

```bash
java -jar target/myname.jar
```