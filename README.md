# Currency Converter

A Java console application developed for an Alura challenge. It requests exchange-rate data from the ExchangeRate API and provides a menu for currency conversions.

## Technology

- Java
- Maven
- Gson
- ExchangeRate API

## Documented conversions

- USD to CLP
- USD to ARS
- USD to BRL

## Run locally

1. Install a compatible JDK and Maven.
2. Open the project directory that contains `pom.xml`.
3. Configure the API access key if the application requires one.
4. Run:

```bash
mvn spring-boot:run
```

If the project is configured as a plain Java application rather than a Spring Boot application, use the main class and run configuration defined in its `pom.xml`.

## Notes

The availability and precision of rates depend on the external API and its plan. Do not commit API keys or other credentials.

## Author

Alex Zavalla — https://github.com/alexzavallam
