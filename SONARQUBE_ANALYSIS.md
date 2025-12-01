# SonarQube Analysis Instructions

## Current Status
- ✅ SonarQube is running on http://localhost:9000
- ✅ SonarQube version: 25.11.0.114957
- ❌ Authentication token needed

## How to Run SonarQube Analysis

### Option 1: Generate Token and Run

1. **Generate a SonarQube Token:**
   - Open: http://localhost:9000
   - Login (default credentials: admin/admin)
   - Go to: My Account → Security → Generate Tokens
   - Name: `cloud-resource-management`
   - Type: `User Token`
   - Expiration: Set as needed
   - Click "Generate"
   - **Copy the token immediately** (you won't see it again!)

2. **Run analysis with token:**
   ```bash
   ./mvnw clean compile sonar:sonar \
     -Dsonar.host.url=http://localhost:9000 \
     -Dsonar.token=YOUR_TOKEN_HERE
   ```

### Option 2: Use Default Admin Token

If you're using default setup, try:
```bash
./mvnw clean compile sonar:sonar \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.login=admin \
  -Dsonar.password=admin
```

### Option 3: Save Token to Maven Settings

Create `~/.m2/settings.xml`:
```xml
<settings>
  <profiles>
    <profile>
      <id>sonar</id>
      <properties>
        <sonar.host.url>http://localhost:9000</sonar.host.url>
        <sonar.token>YOUR_TOKEN_HERE</sonar.token>
      </properties>
    </profile>
  </profiles>
  <activeProfiles>
    <activeProfile>sonar</activeProfile>
  </activeProfiles>
</settings>
```

Then run simply:
```bash
./mvnw sonar:sonar
```

## What Will Be Analyzed

The analysis will scan:
- **Source Code:**
  - `cloudmgmt/` - EMF-generated model classes
  - `statemachine/` - SMC-generated state machine code
  - `demo/` - **NEW! Your interactive demo code**

- **New Code Added:**
  - `CloudResourceDemo.java` - Basic demo
  - `ComprehensiveCloudDemo.java` - Full system demo
  - `InteractiveCloudDemo.java` - **Interactive user input demo**
  - Business logic in ComputeInstanceImpl

- **Metrics Tracked:**
  - Code coverage
  - Code smells
  - Bugs
  - Vulnerabilities
  - Security hotspots
  - Technical debt
  - Duplications
  - Complexity

## Expected Results

### Before (Original Code)
- **Quality Gate:** Passed
- **Reliability:** A (No bugs)
- **Security:** A (No vulnerabilities)
- **Maintainability:** A (Low technical debt)
- **Coverage:** 0% (no tests)
- **Duplications:** Low
- **Lines of Code:** ~3,500

### After (With Demo Code)
- **Quality Gate:** Should still pass
- **Lines of Code:** ~7,000+ (doubled!)
- **New Business Logic:**
  - Input validation methods
  - OCL constraint checking
  - State machine integration
  - Resource management
  - Cost calculations
- **Potential Issues:**
  - System.out usage (for demo purposes - acceptable)
  - Cyclomatic complexity in InteractiveCloudDemo (large switch/menu)
  - Code duplication in utility methods

## Viewing Results

After analysis completes:
1. Open: http://localhost:9000
2. Select project: "Cloud Resource Management System"
3. Review dashboards:
   - **Overview:** Overall quality metrics
   - **Issues:** Code smells, bugs, vulnerabilities
   - **Measures:** Detailed metrics
   - **Code:** Browse source with annotations

## Quick Commands

```bash
# Full analysis
./mvnw clean compile sonar:sonar -Dsonar.token=YOUR_TOKEN

# Analysis with coverage
./mvnw clean test jacoco:report sonar:sonar -Dsonar.token=YOUR_TOKEN

# Skip tests but analyze
./mvnw clean compile sonar:sonar -DskipTests -Dsonar.token=YOUR_TOKEN
```

## Troubleshooting

### Error: "Not authorized"
- Need to generate a token (see Option 1 above)

### Error: "Connection refused"
- SonarQube not running
- Start it: `brew services start sonarqube` or check documentation

### Error: "Project not found"
- First time analysis will create the project automatically
- Check project key in `sonar-project.properties`

## Analysis Focus Areas

### Demo Code Quality
Your new demo code will be analyzed for:
1. **Code Smells:**
   - Long methods (InteractiveCloudDemo has many menu methods)
   - Cognitive complexity
   - Code duplication
   - Magic numbers

2. **Best Practices:**
   - Exception handling
   - Resource management (Scanner closing)
   - Input validation
   - Error messages

3. **Maintainability:**
   - Method length
   - Class complexity
   - Comment quality
   - Naming conventions

### Business Logic Quality
ComputeInstanceImpl additions:
- Guard conditions (resourcesAvailable, etc.)
- State machine integration
- OCL constraint validation
- Entry/exit actions

## Next Steps After Analysis

1. **Review Issues:** Check all new issues flagged
2. **Prioritize:** Focus on bugs and vulnerabilities first
3. **Refactor:** Address code smells in demo code
4. **Document:** Add JavaDoc to public methods
5. **Test:** Write tests to improve coverage

## CodeMR Analysis

For refactoring metrics, you mentioned CodeMR is installed.

### Using CodeMR in IntelliJ:
1. Open project in IntelliJ IDEA
2. **Tools** → **CodeMR** → **Analyze**
3. View metrics:
   - **Quality Metrics:** Coupling, cohesion, complexity
   - **Code Smells:** Detected refactoring opportunities
   - **Dependency Graph:** Visualize relationships
   - **HTML Report:** Exportable detailed report

### CodeMR will show:
- Class coupling metrics
- Method complexity
- Code duplication
- Refactoring suggestions
- Dependency graphs
- Quality trends

Location: IntelliJ IDEA → CodeMR plugin (already installed)

## Summary

Your project has grown significantly with the interactive demo:
- **Original:** ~3,500 LOC (mostly generated)
- **Current:** ~7,000+ LOC (with business logic)
- **New Features:** Full interactive system with OCL validation

SonarQube will help assess the quality of your new business logic!
