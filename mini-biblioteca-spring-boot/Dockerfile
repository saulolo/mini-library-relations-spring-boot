# Primera etapa: imagen Base (Construcción del jar)
FROM maven:3.9-eclipse-temurin-17 AS build

# Establecer directorio de trabajo
WORKDIR /app

# Copiar archivo pom.xml para descargar las dependencias
COPY pom.xml .
RUN mvn dependency:go-offline # Comando para descargar las dependecnias del proyecto

# Pasar el codigo completo del proyecto
COPY src ./src
RUN mvn clean package -DskipTests # Compila el codigo y crea el archivo .jar

RUN ls -la /app/target # Verifica que el archivo .jar se haya generado correctamente

# Segunda etapa: Construcción imagen final (es una distribución de linux para poder ejecutar la app)
FROM eclipse-temurin:17-jre-alpine

# Crear usuario no-root por seguridad
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

WORKDIR /app

COPY --from=build /app/target/mini-biblioteca-spring-boot-0.0.1-SNAPSHOT.jar /app/mini-biblioteca-spring-boot.jar

# Puerto que escuchara la app
EXPOSE 9093

# Ejecuta el jar, por ende toda la aplicación
ENTRYPOINT ["java", "-jar", "/app/mini-biblioteca-spring-boot.jar"]
