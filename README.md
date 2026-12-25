<div align="center">
<img src="src/main/webapp/images/sorrentoMarina.png" width="200" height="200" alt="Logo">

[![CI/CD Pipeline](https://github.com/M0in4/SorrentoMarina-SWDependability/actions/workflows/ci.yml/badge.svg)](https://github.com/M0in4/SorrentoMarina-SWDependability/actions/workflows/ci.yml)
[![Docker Build](https://github.com/M0in4/SorrentoMarina-SWDependability/actions/workflows/docker-build.yml/badge.svg)](https://github.com/M0in4/SorrentoMarina-SWDependability/actions/workflows/docker-build.yml)
[![End-to-End Tests](https://github.com/M0in4/SorrentoMarina-SWDependability/actions/workflows/e2e.yml/badge.svg)](https://github.com/M0in4/SorrentoMarina-SWDependability/actions/workflows/e2e.yml)
[![Code Coverage](https://codecov.io/gh/M0in4/SorrentoMarina-SWDependability/branch/main/graph/badge.svg)](https://codecov.io/gh/M0in4/SorrentoMarina-SWDependability)
[![Mutation Testing](https://github.com/M0in4/SorrentoMarina-SWDependability/actions/workflows/mutation.yml/badge.svg)](https://github.com/M0in4/SorrentoMarina-SWDependability/actions/workflows/mutation.yml)
[![Mutation Score](https://img.shields.io/badge/mutation%20score-84%25-brightgreen)](mutation.md)

Piattaforma web per la gestione e prenotazione dei lidi balneari presenti all'interno del consorzio SorrentoMarina.

[Documentazione CI/CD](CICD.md)

[Documentazione Docker](Docker.md)

[Documentazione dei test](testing.md)

[Copertura del codice](coverage.md)

[Mutation testing](mutation.md)

[Verifica formale con JML](verification.md)

[Microbenchmark con JMH](benchmarking.md)

[Sicurezza del codice](security.md)

[Sicurezza e qualità: GitGuardian, Snyk e SonarQube Cloud](Security_and_Quality.md)

# Test

I test di unità usano JUnit 6 e Mockito 5. Per eseguirli con il report di copertura JaCoCo:

```bash
mvn clean test
```

Il quality gate di copertura si esegue con `mvn clean verify`, il mutation testing con `mvn test-compile org.pitest:pitest-maven:mutationCoverage`. I test end-to-end con Selenium sono descritti in [testing.md](testing.md).

# Contributors

<a href="https://github.com/GPS-IS-The-Boys/SorrentoMarina/graphs/contributors">
  <img
  src="https://contrib.rocks/image?repo=GPS-IS-The-Boys/SorrentoMarina"
  />
</a>