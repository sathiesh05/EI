# Rocket Launch Simulator (Java)

### Build & Run

**Using Maven**
```
mvn package
java -cp target/classes simulator.Main
```

**Manual Compile**
```
javac -d out $(find src/main/java -name "*.java")
java -cp out simulator.Main
```
Commands inside simulator:  
`start_checks`, `launch`, `fast_forward X`, `status`, `exit`
