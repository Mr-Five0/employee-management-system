# Employee Management System Testing Guide

## Test File Location

Complete feature test file: `test/test_all_features.txt`

## How to Run Tests

Run directly:
```bash
cd complete/src
javac *.java model/*.java command/*.java exception/*.java
java Main
```

## Features Covered by Test File

### 1. Employee Management
- Hire employees (hire)
- List all employees (listEmployees)
- Exception handling: duplicate hire, insufficient arguments, wrong format

### 2. Team Management
- Create team (setupTeam)
- Employee join team (joinTeam)
- List all teams (listTeams)
- List team members (listTeamMembers)
- Exception handling: duplicate creation, employee not found, employee already in team

### 3. Project Management
- Create project (createProject)
- Assign project to team (assign)
- List all projects (listProjects)
- Exception handling: duplicate creation, project not found, team not found, project already assigned

### 4. Leave Management
- Employee take leave (takeLeave)
- List all leave records (listLeaves)
- List specific employee leave records (listLeaves|employee name)
- Exception handling: insufficient leave balance, overlapping dates, project final stage restriction

### 5. Undo/Redo Functionality
- Undo operation (undo)
- Redo operation (redo)
- Test empty list scenarios

### 6. Date Management
- Update system date (startNewDay)
- Automatic cleanup of expired leave records

### 7. Error Handling
- Unknown command handling

## Test Path Summary

**Complete test path: `complete/test/test_all_features.txt`**

This test file tests all system features in sequence, including:
- Normal operation flows
- Various exception scenarios
- Boundary conditions
- Undo/redo mechanisms
- Date change impacts

## Expected Output

The test file will generate extensive output, including:
- "Done." messages for successful operations
- Various exception error messages
- List displays (employees, teams, projects, leave records)
- Undo/redo prompt messages

## Notes

1. Lines starting with `#` in the test file are comments and will be automatically skipped
2. Some tests intentionally trigger exceptions, which is normal test behavior
3. Leave records will be automatically cleaned up based on system date
4. The `suggestProjectTeam` command is not yet implemented and will throw an exception
