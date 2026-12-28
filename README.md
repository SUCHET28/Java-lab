# Java Lab Experiments

This repository contains Java lab experiments organized from **LAB 1** to **LAB 12**. LAB 12 is currently empty.

## Requirements

- Java JDK 17 or newer (Java 17 is recommended)
- Visual Studio Code with the **Extension Pack for Java**, or
- The Java command-line tools (`javac` and `java`)
- **LAB 11 only:** an SQLite JDBC driver JAR

Check the installed JDK:

```powershell
java -version
javac -version
```

## Quick start in VS Code

1. Open the repository folder in VS Code.
2. Open the Java file you want to run.
3. Make sure the correct JDK is selected.
4. Use **Run** above the `main` method, or press `F5`.
5. Use the VS Code terminal for programs that require typed input.

For the best results, open each lab in the folder containing that lab and its source files.

## Run programs from the terminal

Open PowerShell in the repository root.

### General command pattern

For a lab without packages:

```powershell
cd "LAB 1"
javac -d out *.java
java -cp out Appointmentmanagement
```

Replace `Appointmentmanagement` with the public class whose `main` method you want to run.

## Lab guide

### LAB 1 - Java basics and classes

| File | Run command |
|---|---|
| `Appointmentmanagement.java` | `java -cp out Appointmentmanagement` |
| `Electricitybill.java` | `java -cp out Electricitybill` |
| `Product.java` | `java -cp out Product` |

```powershell
cd "LAB 1"
javac -d out *.java
java -cp out Appointmentmanagement
```

### LAB 2 - Inheritance and polymorphism

| File | Run command |
|---|---|
| `EmployeePayroll.java` | `java -cp out EmployeePayroll` |
| `PaymentProcessing.java` | `java -cp out PaymentProcessing` |
| `TransportFare.java` | `java -cp out TransportFare` |

```powershell
cd "LAB 2"
javac -d out *.java
java -cp out EmployeePayroll
```

### LAB 3 - Interfaces and packages

The source files are in three subpackages. Compile and run each package from its own folder.

```powershell
# Notification system
cd "LAB 3\Notifications"
javac -d out *.java
java -cp out Notifications.Main
```

```powershell
# Document exporters
cd "LAB 3\exporters"
javac -d out *.java
java -cp out exporters.Main
```

```powershell
# Smart-home devices
cd "LAB 3\smarthome"
javac -d out *.java
java -cp out smarthome.Main
```

### LAB 4 - Exceptions and file handling

| File | Run command |
|---|---|
| `ATMWithdrawal.java` | `java -cp out ATMWithdrawal` |
| `FileImport.java` | `java -cp out FileImport` |
| `TicketBooking.java` | `java -cp out TicketBooking` |

```powershell
cd "LAB 4"
javac -d out *.java
java -cp out ATMWithdrawal
```

`FileImport.java` reads `marks.txt`, so run it from the `LAB 4` folder.

### LAB 5 - Collections

| File | Run command |
|---|---|
| `ContactDirectory.java` | `java -cp out ContactDirectory` |
| `HospitalQueue.java` | `java -cp out HospitalQueue` |
| `WordFrequency.java` | `java -cp out WordFrequency` |

```powershell
cd "LAB 5"
javac -d out *.java
java -cp out ContactDirectory
```

### LAB 6 - Functional interfaces

| File | Run command |
|---|---|
| `DiscountPolicyEngine.java` | `java -cp out DiscountPolicyEngine` |
| `OrderProcessing.java` | `java -cp out OrderProcessing` |
| `TemperatureMonitoring.java` | `java -cp out TemperatureMonitoring` |

```powershell
cd "LAB 6"
javac -d out *.java
java -cp out DiscountPolicyEngine
```

### LAB 7 - Streams and analytics

| File | Run command |
|---|---|
| `AttendanceAnalytics.java` | `java -cp out AttendanceAnalytics` |
| `RetailSalesAnalytics.java` | `java -cp out RetailSalesAnalytics` |
| `SportsPerformanceAnalytics.java` | `java -cp out SportsPerformanceAnalytics` |

```powershell
cd "LAB 7"
javac -d out *.java
java -cp out AttendanceAnalytics
```

### LAB 8 - Multithreading

| File | Run command |
|---|---|
| `ConcurrentDownloadManager.java` | `java -cp out ConcurrentDownloadManager` |
| `TrafficSignalController.java` | `java -cp out TrafficSignalController` |
| `WarehouseOrderProcessing.java` | `java -cp out WarehouseOrderProcessing` |

```powershell
cd "LAB 8"
javac -d out *.java
java -cp out ConcurrentDownloadManager
```

> Current source status: `TrafficSignalController.java` has an existing compile error because `SignalController` calls `isFinished()`, but no matching method is defined. The other two LAB 8 programs compile normally.

### LAB 9 - Java Swing applications

| File | Run command |
|---|---|
| `ExpenseTracker.java` | `java -cp out ExpenseTracker` |
| `InteractiveQuiz.java` | `java -cp out InteractiveQuiz` |
| `UnitConverter.java` | `java -cp out UnitConverter` |

```powershell
cd "LAB 9"
javac -d out *.java
java -cp out ExpenseTracker
```

These programs open desktop windows. A graphical desktop session is required.

### LAB 10 - Networking and sockets

Each experiment consists of a server and a client. Start the server in one terminal and then start the client in a second terminal.

```powershell
cd "LAB 10"
javac -d out *.java
```

#### Product lookup

Server port: `5000`

```powershell
# Terminal 1
java -cp out ProductServer

# Terminal 2
java -cp out ProductClient
```

Available product codes: `P101`, `P102`, `P103`, and `P104`.

#### Calculator

Server port: `5001`

```powershell
# Terminal 1
java -cp out CalculatorServer

# Terminal 2
java -cp out CalculatorClient
```

#### Group chat

Server port: `5002`

```powershell
# Terminal 1
java -cp out GroupChatServer

# Open additional terminals for each user
java -cp out GroupChatClient
```

Enter `bye` to leave a group chat. Keep the server running until all client terminals are closed.

### LAB 11 - JDBC and SQLite databases

LAB 11 uses SQLite. Its programs create database files automatically:

| Program | Database file |
|---|---|
| `InventoryDatabase.java` | `inventory.db` |
| `LibraryManagement.java` | `library.db` |
| `StaffLeaveManagement.java` | `staff_leave.db` |
| `DatabaseConnection.java` | Contains the connection helper used by database-based experiments |

Download the Xerial SQLite JDBC JAR from the [official SQLite JDBC releases](https://github.com/xerial/sqlite-jdbc/releases). Download the asset named `sqlite-jdbc-<version>.jar` (not the source archive), create `LAB 11\lib`, and place the JAR there. For example:

```powershell
New-Item -ItemType Directory -Force "D:\Java lab\LAB 11\lib"
```

The workspace `.vscode\settings.json` references JARs in `LAB 11\lib` for the Java extension. Open `D:\Java lab` as the VS Code workspace and reload the Java project after adding the JAR.

To compile and run `InventoryDatabase.java` in PowerShell:

```powershell
Set-Location "D:\Java lab\LAB 11"
$driver = (Get-ChildItem ".\lib\sqlite-jdbc-*.jar" | Select-Object -First 1).FullName
if (-not $driver) { throw "Put the downloaded sqlite-jdbc-<version>.jar in .\lib first." }
New-Item -ItemType Directory -Force ".\out" | Out-Null
javac -cp "$driver" -d ".\out" ".\InventoryDatabase.java"
if ($LASTEXITCODE -ne 0) { throw "Compilation failed." }
java -cp ".\out;$driver" InventoryDatabase
```

Run from the `LAB 11` directory so `inventory.db` is created there. SQLite creates the database on the first successful connection; the program then creates its `products` table. If `No suitable driver` appears, verify that the JAR is on the runtime classpath as shown above.

### LAB 12

LAB 12 currently has no source files.

## Troubleshooting

### `class not found`

- Confirm that you compiled with `javac -d out`.
- Confirm that the class name matches the filename.
- Use `java -cp out ClassName`.

### Package errors

- Compile from the package's folder.
- Use the fully qualified class name, for example `java -cp out Notifications.Main`.

### Socket connection refused

- Start the matching server first.
- Check that no firewall is blocking localhost ports.
- Use port `5000`, `5001`, or `5002` exactly as shown.

### Swing window does not appear

- Run the program in a graphical desktop environment.
- Use the VS Code terminal or run `java -cp out ExpenseTracker`.

### SQLite `No suitable driver`

- Download a compatible SQLite JDBC JAR.
- Add the JAR to the VS Code Java Referenced Libraries or the terminal classpath.
- Do not use the JAR filename placeholder literally.
