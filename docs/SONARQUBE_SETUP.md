# SonarQube Setup Guide

## 🎯 Your SonarQube is Running!

✅ SonarQube server is running at: http://localhost:9000

---

## 🔑 Generate Authentication Token

SonarQube requires a token for authentication. Follow these steps:

### Step 1: Login to SonarQube

1. Open your browser and go to: **http://localhost:9000**
2. Login with:
   - **Username**: `admin`
   - **Password**: `123456WaWaWa`

### Step 2: Generate a Token

1. Click on your profile icon (top right) → **My Account**
2. Click on the **Security** tab
3. Under "Generate Tokens":
   - **Name**: `cloud-resource-management` (or any name)
   - **Type**: Select "User Token"
   - **Expires in**: 30 days (or No expiration)
4. Click **Generate**
5. **COPY THE TOKEN** - it will look like: `squ_a1b2c3d4e5f6g7h8i9j0k1l2m3n4o5p6q7r8`

⚠️ **Important**: Copy this token immediately! You won't be able to see it again.

---

## 🚀 Run SonarQube Analysis

Once you have the token, run this command (replace `YOUR_TOKEN_HERE` with your actual token):

```bash
cd /Users/alan/Desktop/CloudResourceManagement

/tmp/apache-maven-3.9.6/bin/mvn sonar:sonar \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.token=YOUR_TOKEN_HERE \
  -Dmaven.compiler.failOnError=false
```

**Example** (with fake token):
```bash
/tmp/apache-maven-3.9.6/bin/mvn sonar:sonar \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.token=squ_a1b2c3d4e5f6g7h8i9j0k1l2m3n4o5p6q7r8 \
  -Dmaven.compiler.failOnError=false
```

---

## 📊 View Results

After the analysis completes:

1. Go to: **http://localhost:9000**
2. You should see your project: **cloud-resource-management**
3. Click on it to view:
   - **Bugs**
   - **Vulnerabilities**
   - **Code Smells**
   - **Coverage** (if tests are run)
   - **Duplications**
   - **Technical Debt**

---

## 📸 Take Screenshots for Your Report

Capture these views:

1. **Overview Dashboard** - Shows overall project health
2. **Issues Tab** - Shows all bugs, vulnerabilities, code smells
3. **Measures Tab** - Shows metrics and technical debt
4. **Code Tab** - Shows code with highlighted issues

---

## 🔧 Alternative: Use sonar-project.properties

If you don't want to pass the token via command line, you can add it to the properties file:

Edit `sonar-project.properties` and add:
```properties
sonar.token=YOUR_TOKEN_HERE
```

Then run simply:
```bash
/tmp/apache-maven-3.9.6/bin/mvn sonar:sonar -Dmaven.compiler.failOnError=false
```

---

## ⚠️ Troubleshooting

### Issue: "Not authorized"
- Make sure you copied the token correctly
- Check that the token hasn't expired
- Try generating a new token

### Issue: "Connection refused"
- Make sure SonarQube is running: `curl http://localhost:9000`
- Restart SonarQube if needed

### Issue: "Project not found"
- The project will be created automatically on first analysis
- Refresh the SonarQube web page after analysis completes

---

## ✅ What Happens During Analysis

The Maven command will:
1. ✅ Connect to SonarQube server
2. ✅ Analyze your source code (39 Java files)
3. ✅ Detect bugs, vulnerabilities, code smells
4. ✅ Calculate technical debt
5. ✅ Calculate code duplication
6. ✅ Upload results to SonarQube server
7. ✅ Generate a report you can view in the web UI

**Time**: Usually takes 30-60 seconds for a project this size.

---

## 📋 Next Steps After Analysis

1. **Review the dashboard** - Note the overall quality grade
2. **Check Issues tab** - See what problems were found
3. **Export/Screenshot** - Save evidence for your report
4. **Document findings** - Create summary table of metrics

---

Good luck! 🚀
