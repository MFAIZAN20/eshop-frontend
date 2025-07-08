# EShop Android App - Testing Strategy

## Unit Testing
- ViewModel testing with mock repositories
- Business logic validation
- State management testing

## Integration Testing
- API integration tests
- Database operations
- Navigation flow testing

## UI Testing
- Compose UI component tests
- Screen interaction tests
- User journey validation

## Test Coverage Goals
- Minimum 80% code coverage
- Critical path testing
- Error scenario coverage

## Running Tests
```bash
./gradlew test          # Unit tests
./gradlew connectedTest # Instrumented tests
./gradlew testCoverage  # Coverage report
```

## CI/CD Integration
- Automated testing on pull requests
- Performance regression testing
- UI screenshot testing
