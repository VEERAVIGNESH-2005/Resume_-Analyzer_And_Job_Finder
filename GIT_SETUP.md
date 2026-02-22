# Git Setup Guide

## Before Pushing to Git

### 1. Protect Sensitive Data ✅

**Already Done:**
- ✅ `.gitignore` updated to exclude `application.properties`
- ✅ `application.properties.example` created as template

**Action Required:**
```bash
# Verify your API key is NOT in git
git status
# Should NOT show application.properties
```

### 2. Remove Sensitive Data from application.properties

Your current `application.properties` contains:
```
GROQ_API_KEY=your_groq_api_key_here
```

**Keep this file LOCAL only!** It's already in `.gitignore`.

### 3. Initialize Git (if not already done)

```bash
cd "c:\Users\veera\Desktop\Resume Analyzer Project"

# Initialize git
git init

# Add all files
git add .

# First commit
git commit -m "Initial commit: Resume Analyzer with MongoDB integration"
```

### 4. Connect to Remote Repository

```bash
# Add your GitHub/GitLab repository
git remote add origin <your-repo-url>

# Push to main branch
git branch -M main
git push -u origin main
```

## Files That Will Be Committed

### ✅ Will be committed:
- All source code (.java, .jsx, .js)
- Configuration templates (.example files)
- README.md
- pom.xml, package.json
- .gitignore files

### ❌ Will NOT be committed (ignored):
- `application.properties` (contains API key)
- `node_modules/`
- `target/`
- `logs/`
- `.env` files
- IDE files (.idea, .vscode)

## Setup Instructions for Team Members

After cloning, team members should:

```bash
# 1. Clone repository
git clone <repo-url>
cd Resume-Analyzer-Project

# 2. Setup backend config
cd backend/src/main/resources
cp application.properties.example application.properties

# Edit application.properties and add their own Groq API key
# groq.api.key=their_key_here

# 3. Install backend dependencies
cd ../../..
mvn clean install

# 4. Install frontend dependencies
cd ../frontend
npm install

# 5. Start MongoDB
mongod

# 6. Start embedding service
cd ../backend/src/main/java/backend/Embedding_service
pip install flask sentence-transformers flask-cors
python embed.py

# 7. Start backend
cd ../../../../..
mvn spring-boot:run

# 8. Start frontend
cd ../frontend
npm run dev
```

## Verify Before Push

```bash
# Check what will be committed
git status

# Verify application.properties is NOT listed
# If it shows up, run:
git rm --cached backend/src/main/resources/application.properties

# Check ignored files
git check-ignore -v backend/src/main/resources/application.properties
# Should show: .gitignore:7:backend/src/main/resources/application.properties
```

## Create GitHub Repository

1. Go to https://github.com/new
2. Repository name: `resume-analyzer`
3. Description: "AI-powered resume analysis and job recommendation system"
4. Public or Private (your choice)
5. Don't initialize with README (you already have one)
6. Create repository

Then:
```bash
git remote add origin https://github.com/YOUR_USERNAME/resume-analyzer.git
git branch -M main
git push -u origin main
```

## Important Notes

⚠️ **NEVER commit:**
- API keys
- Passwords
- Database credentials
- Personal data
- Large binary files

✅ **Always commit:**
- Source code
- Configuration templates (.example)
- Documentation
- .gitignore files

## Quick Commands

```bash
# Check status
git status

# Add changes
git add .

# Commit
git commit -m "Your message"

# Push
git push

# Pull latest
git pull
```

## Ready to Push! 🚀

Your project is now configured for Git. Run:

```bash
git init
git add .
git commit -m "Initial commit: Resume Analyzer with MongoDB"
git remote add origin <your-repo-url>
git push -u origin main
```
