# Design Patterns Demo

This project demonstrates various design patterns implemented in Java. The purpose of this project is to provide a clear understanding of different design patterns and how they can be utilized in software development.

## Project Structure

```
DesignPatternsDemo
├── src
│   └── main
│       └── java
│           └── App.java
│           └── demo
│               ├── behavioural
│               │   ├── observer
│               │   └── strategy
│               ├── creational
│               │   ├── singleton
│               │   └── factory
│               └── structural
│                   ├── adapter
│                   └── decorator
├── pom.xml
└── README.md
```

## How to Run the Project

1. Ensure you have Maven installed on your machine.
2. Clone the repository or download the project files.
3. Navigate to the project directory in your terminal.
4. Run the following command to build the project:

   ```
   mvn clean install
   ```

5. After the build is successful, you can run the application using:

   ```
   mvn exec:java -Dexec.mainClass="demo.Main"
   ```

## Design Patterns Included

- **Observer Pattern**: Implemented in the `behavioural/observer` directory.
- **Strategy Pattern**: Implemented in the `behavioural/strategy` directory.
- **Singleton Pattern**: Implemented in the `creational/singleton` directory.
- **Factory Pattern**: Implemented in the `creational/factory` directory.
- **Adapter Pattern**: Implemented in the `structural/adapter` directory.
- **Decorator Pattern**: Implemented in the `structural/decorator` directory.

Feel free to explore the code and see how each design pattern is implemented!