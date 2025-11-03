# API Aferição de Sensores IoT

Projeto Spring Boot (Gradle) com MySQL via Docker.

## Pré-requisitos
- Windows 10/11
- Docker Desktop instalado
- PowerShell
- Java 17+ (JDK)
- Gradle (apenas para gerar o Wrapper uma vez)

## Passo a passo

1) Instalar Java 17

Abra um PowerShell (de preferência Admin) e execute:

```powershell
winget install EclipseAdoptium.Temurin.17.JDK
```

Valide a versão:

```powershell
java -version
```

Se ainda mostrar Java 8, feche e reabra o terminal. Em caso de necessidade, para a sessão atual:

```powershell
$env:JAVA_HOME = (Get-ChildItem "C:\\Program Files\\Eclipse Adoptium" -Directory | Sort-Object Name -Descending | Select-Object -First 1).FullName
$env:Path = "$env:JAVA_HOME\\bin;" + $env:Path
java -version
```

2) Instalar Gradle (opcional, uma vez)

```powershell
winget install Gradle.Gradle
```

3) Gerar o Gradle Wrapper (uma única vez)

Na raiz do projeto:

```powershell
gradle wrapper --gradle-version 8.10.2
```

Isso criará `gradlew`, `gradlew.bat` e `gradle/wrapper/*`. Depois disso, sempre use o Wrapper.

4) Subir o MySQL com Docker

- Inicie o Docker Desktop e aguarde o status "Engine running".
- Então, na raiz do projeto:

```powershell
docker-compose up -d db
```

Os scripts SQL em `assets/data` serão aplicados automaticamente.

5) Rodar a aplicação

Usando o Wrapper (preferível):

```powershell
.\gradlew.bat bootRun
```

Ou build completo:

```powershell
.\gradlew.bat build
```

A aplicação usará as configs de `src/main/resources/application.properties`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/application
spring.datasource.username=root
spring.datasource.password=rootpass
```

6) Encerrando

```powershell
docker-compose down
```

## Dicas
- Se `docker ps` falhar com pipe não encontrado, abra o Docker Desktop ou inicie o serviço como Administrador:

```powershell
Start-Service com.docker.service
```

- Se `gradle` não for reconhecido, instale com winget ou use diretamente o `gradlew.bat` após gerar o Wrapper.

## Licença
Este projeto é disponibilizado no estado em que se encontra.
