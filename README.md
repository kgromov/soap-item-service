# SOAP Item Service

A simple SOAP web service for managing items, built with Java and JAX-WS.

## Features

- CRUD operations for items
- WSDL generation
- SOAP client generation

## Prerequisites

- Java 21+
- Maven 3.8+

## Building and Running

1. **Start the server**:
   ```bash
   mvn clean compile exec:java -Dexec.mainClass="org.kgromov.Server"
   ```
   The WSDL will be available at: http://localhost:8080/ws/ItemService?wsdl

2. **Generate client code**:
   ```bash
   mvn generate-sources
   ```
   The client code will be generated in `target/generated-sources/wsimport`

3. **Run the client**:
   ```bash
   mvn exec:java -Dexec.mainClass="org.kgromov.Client"
   ```

## Project Structure

- `src/main/java/org/kgromov/` - Server implementation
- `src/main/java/org/kgromov/client/` - Generated client code
- `target/generated-sources/wsdl/` - Generated WSDL files

## Dependencies

- JAX-WS API & Implementation
- Jakarta XML Binding (JAXB)
- Weld (CDI implementation)

## API Endpoint

- **WSDL**: http://localhost:8080/ws/ItemService?wsdl
- **Service URL**: http://localhost:8080/ws/ItemService
