# Loan Origination & Document Verification Pipeline

This is a core Java low-level design project that demonstrates:

- Strategy for loan eligibility
- Factory for strategy selection
- Observer for notifications
- Simple state classes for loan lifecycle concepts

## Project Structure

```text
src/
  Main.java
  models/
  strategy/
  factory/
  state/
  observer/
  service/
```

## Run

You need a JDK installed and `javac` available on PATH, or `JAVA_HOME` set correctly.

From the project root:

```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out Main
```

## Notes

- The project uses only the Java standard library.
- `Main` wires together the notifier, verifier, and processor.