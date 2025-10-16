# Environment Setup Guide

## Creating your .env file

1. Copy the example file:
```bash
cp .env.example .env
```

2. Edit `.env` with your values:
```properties
# Server Configuration
SERVER_PORT=8080

# MongoDB Configuration (adjust if needed)
MONGODB_HOST=localhost
MONGODB_PORT=27017
MONGODB_DATABASE=reactive_crud_db

# MongoDB Authentication (if required)
MONGODB_USERNAME=your_username
MONGODB_PASSWORD=your_password
MONGODB_AUTH_SOURCE=admin

# Application Configuration
APP_NAME=reactive-crud
LOG_LEVEL=INFO
APP_LOG_LEVEL=DEBUG

# Timezone
APP_TIMEZONE=UTC
```

## Running the application

### Option 1: Using Gradle with environment variables (Recommended)

**Linux/Mac:**
```bash
export $(cat .env | xargs) && ./gradlew bootRun
```

**Windows (PowerShell):**
```powershell
Get-Content .env | ForEach-Object {
    $name, $value = $_.split('=')
    Set-Content env:\$name $value
}
./gradlew.bat bootRun
```

### Option 2: Using IntelliJ/IDE
- Install EnvFile plugin to automatically load `.env`
- Or manually set environment variables in Run Configuration:
  - Edit Configurations → Environment Variables → Load from file (.env)

### Option 3: Using docker-compose (recommended for production)
```yaml
version: '3.8'
services:
  app:
    build: .
    env_file:
      - .env
    ports:
      - "${SERVER_PORT}:${SERVER_PORT}"
```

## Security Notes

⚠️ **IMPORTANT:**
- `.env` is in `.gitignore` and should NEVER be committed
- Always use `.env.example` as a template
- For production, use proper secret management (Vault, AWS Secrets Manager, etc.)
- Rotate credentials regularly
