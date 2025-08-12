# Task Board - Java (Console)

Projeto simples de board de tarefas em Java (console), organizado em camadas: model, dao, service e ui.

## Requisitos
- Java 17+
- Maven

## Como rodar
1. Compile:
```
mvn clean package
```
2. Execute:
```
mvn exec:java -Dexec.mainClass="com.exemplo.taskboard.App"
```

ou com o wrapper mvn:
```
mvnw.cmd clean package
mvnw.cmd exec:java -Dexec.mainClass="com.exemplo.taskboard.App"
```

## Estrutura
- `model/` - entidade Task
- `dao/` - acesso a dados (in-memory)
- `service/` - regras de negócio
- `ui/` - interface no console

## Testes
```
mvn test
```
