# Quick Demo Commands for Presentation

## Two Essential Demo Commands

### Command 1: Run All 139 Unit Tests (10-15 seconds)
```bash
./mvnw test
```

**What to say while running:**
"Let me demonstrate the test suite. This command runs all 139 unit tests that validate the 21 OCL constraints across all 6 model elements."

**Expected Output:**
```
[INFO] Tests run: 139, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
[INFO] Total time: 10-15 seconds
```

**Points to highlight:**
- 139 tests executed
- 0 failures, 0 errors
- 100% success rate
- Fast execution (under 15 seconds)
- Shows ComputeInstanceTest, ContainerTest, DatabaseTest, VolumeTest, ResourcePoolTest, AutoScalerTest

---

### Command 2: Generate Coverage Report and Open It (20-30 seconds)
```bash
./mvnw clean test jacoco:report && open target/site/jacoco/index.html
```

**What to say while running:**
"Now let me show the code coverage report. This generates a JaCoCo coverage report and opens it in the browser."

**Expected Output:**
- Terminal shows test execution and report generation
- Browser opens with JaCoCo coverage report
- Shows 8% overall coverage (explain: 60% is auto-generated EMF code)
- Can drill down to ComputeInstanceImpl showing 29% coverage

**Points to highlight:**
- Overall coverage: 8% (expected due to generated code)
- Business logic coverage: 29% (ComputeInstanceImpl)
- Click on "cloudmgmt.impl" package
- Click on "ComputeInstanceImpl" to show covered/uncovered lines
- Green = covered by tests (guard conditions, state transitions)
- Red = uncovered (generated code we don't test)

---

## Optional Command 3: Show Project Structure (5 seconds)
```bash
tree -L 2 -I 'target|bin|.git' --dirsfirst
```

**If tree not installed:**
```bash
find . -maxdepth 2 -type d -not -path '*/\.*' -not -path '*/target*' | sort
```

**What to say:**
"Here's the project structure showing the model layer, implementation layer, state machine layer, and test suites."

---

## Optional Command 4: Run Demo Application (5 seconds)
```bash
./mvnw exec:java -Dexec.mainClass="demo.CloudResourceDemo"
```

**What to say:**
"This demonstrates the system in action, creating resources, managing lifecycle, and enforcing constraints."

**Expected Output:**
- Creates ComputeInstance
- Transitions through states: PENDING → RUNNING → STOPPED → TERMINATED
- Shows guard conditions in action
- Validates OCL constraints

---

## Recommended Demo Flow

### Option A: Minimal Demo (25 seconds total)
1. Run tests: `./mvnw test` (15 sec)
2. Show project: `tree -L 2` or `find` command (5 sec)
3. Optional: `./mvnw exec:java -Dexec.mainClass="demo.CloudResourceDemo"` (5 sec)

### Option B: Full Demo with Coverage (45 seconds total)
1. Run tests: `./mvnw test` (15 sec)
2. Generate coverage: `./mvnw clean test jacoco:report && open target/site/jacoco/index.html` (30 sec)
   - Let audience see the browser open
   - Click through to ComputeInstanceImpl
   - Show green/red coverage highlighting

---

## Pre-Demo Checklist

Before your presentation:
1. ✓ Ensure all tests pass: `./mvnw test`
2. ✓ Clean previous builds: `./mvnw clean`
3. ✓ Close unnecessary applications (free up resources)
4. ✓ Increase terminal font size for visibility
5. ✓ Have browser ready for JaCoCo report
6. ✓ Test demo commands work on your machine
7. ✓ Prepare what to say during execution time

---

## Troubleshooting

**If tests fail:**
- Check Java version: `java -version` (should be 21+)
- Clean and retry: `./mvnw clean test`

**If Maven wrapper doesn't work:**
- Use system Maven: `mvn test` (if installed)
- Or download wrapper: `mvn wrapper:wrapper`

**If coverage report doesn't open:**
- Manually open: `open target/site/jacoco/index.html`
- Or navigate to: `/Users/alan/Desktop/CloudResourceManagement/target/site/jacoco/index.html`

**If demo hangs:**
- Press Ctrl+C to cancel
- Move to next slide
- Have backup: show screenshots of expected output

---

## Demo Tips

1. **Talk While Running:** Don't stand silent waiting for commands
2. **Explain What's Happening:** Narrate the process
3. **Zoom Terminal:** Make sure audience can read
4. **Have Backup:** Take screenshots in case demo fails
5. **Practice Timing:** Know how long each command takes
6. **Confidence:** Even if something fails, explain what should happen

---

## Example Narration

**Starting demo:**
"Now let me show you a quick demonstration. [Run command] I'm running all 139 unit tests that validate every OCL constraint, business logic, and state machine integration..."

**While tests run:**
"You can see the test suites executing - ComputeInstanceTest with 29 tests, ContainerTest with 20 tests, DatabaseTest, VolumeTest, ResourcePoolTest, and AutoScalerTest..."

**Tests complete:**
"And there we have it - 139 tests run, zero failures, zero errors, 100% success rate. This proves all OCL constraints are correctly implemented and all business logic works as designed."

**Coverage report:**
"Let me show you the coverage report... [Open browser] Here's the JaCoCo report showing 8% overall coverage. As I mentioned earlier, this is expected because 60% of the codebase is auto-generated by EMF. If I drill down to my business logic in ComputeInstanceImpl... [Click through] you can see 29% coverage on the code I actually wrote - the guard conditions and state machine integration. The green lines are covered by tests, including the three guard condition methods."

---

## Time-Saving Tips

**If short on time:**
- Run `./mvnw test` before presentation starts
- Show terminal with completed output
- No need to wait for execution

**If tight schedule:**
- Skip coverage demo
- Just run tests quickly
- Focus on test count and success rate

**If extra time:**
- Show demo application
- Click through coverage report
- Explain specific test cases
