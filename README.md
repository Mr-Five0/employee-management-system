# Employee Management System

## Directory Structure

```
complete/
├── src/                    # Source code
│   ├── Main.java          # Main entry point
│   ├── model/             # Core model classes
│   │   ├── Company.java
│   │   ├── Employee.java
│   │   ├── Team.java
│   │   ├── Project.java
│   │   ├── Leave.java
│   │   ├── Day.java
│   │   └── SystemDate.java
│   ├── command/           # Command pattern classes
│   │   ├── Command.java
│   │   ├── RecordedCommand.java
│   │   └── Cmd*.java      # All command implementations
│   └── exception/         # Exception classes
│       └── Ex*.java       # All exception classes
├── test/                  # Test files
│   └── test_all_features.txt
└── docs/                  # Documentation
    └── README_TEST.md
```

## How to Compile and Run

### Compile all Java files:
```bash
cd complete/src
javac -d ../bin *.java model/*.java command/*.java exception/*.java
```

Or compile from the complete directory:
```bash
cd complete
javac -d bin src/*.java src/model/*.java src/command/*.java src/exception/*.java
```

### Run the program:
```bash
cd complete
java -cp bin Main
# When prompted, enter: test/test_all_features.txt
```

### Alternative: Compile in place (simpler)
```bash
cd complete/src
javac *.java model/*.java command/*.java exception/*.java
java Main
# When prompted, enter: ../test/test_all_features.txt
```

## File Categories

### Model Classes (`src/model/`)
Core business logic and data models:
- `Company.java` - Singleton company manager
- `Employee.java` - Employee entity
- `Team.java` - Team entity
- `Project.java` - Project entity
- `Leave.java` - Leave record entity
- `Day.java` - Date utility class
- `SystemDate.java` - System date singleton

### Command Classes (`src/command/`)
Command pattern implementation:
- `Command.java` - Command interface
- `RecordedCommand.java` - Abstract class for undoable commands
- `CmdHire.java` - Hire employee command
- `CmdSetupTeam.java` - Create team command
- `CmdJoinTeam.java` - Join team command
- `CmdCreateProject.java` - Create project command
- `CmdAssign.java` - Assign project command
- `CmdTakeLeave.java` - Take leave command
- `CmdStartNewDay.java` - Update system date command
- `CmdList*.java` - List commands (employees, teams, projects, leaves, team members)
- `CmdSuggestProjectTeam.java` - Suggest project team (not implemented)

### Exception Classes (`src/exception/`)
Custom exceptions for error handling:
- `ExEmployee*.java` - Employee-related exceptions
- `ExTeam*.java` - Team-related exceptions
- `ExProject*.java` - Project-related exceptions
- `ExLeave*.java` - Leave-related exceptions
- `ExInsufficient*.java` - Insufficient resource exceptions
- `ExWrongCommand.java` - Unknown command exception

## Testing

See `docs/README_TEST.md` for detailed testing instructions.

Test file location: `test/test_all_features.txt`

