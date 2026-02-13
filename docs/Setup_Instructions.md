# =========================================================
# MediTrack – Java Setup & Execution Instructions
# =========================================================

# ---------------------------------------------------------
# 1. CHECK JAVA INSTALLATION
# ---------------------------------------------------------

java -version
javac -version

# Expected output:
# java version "17.x" OR "21.x"
# javac 17.x / 21.x


# ---------------------------------------------------------
# 2. INSTALL JAVA (IF NOT INSTALLED)
# ---------------------------------------------------------
# Download OpenJDK from:
# https://jdk.java.net/

# ---------------------------------------------------------
# 3. SET JAVA_HOME
# ---------------------------------------------------------

# -------- Windows (PowerShell) --------
# Run PowerShell as Administrator

setx JAVA_HOME "C:\Program Files\Java\jdk-21"
setx PATH "%JAVA_HOME%\bin;%PATH%"

# Restart terminal after this


# -------- Linux / macOS --------
# Add to ~/.bashrc or ~/.zshrc

export JAVA_HOME=/usr/lib/jvm/jdk-21
export PATH=$JAVA_HOME/bin:$PATH

source ~/.bashrc


# ---------------------------------------------------------
# 4. VERIFY JAVA SETUP
# ---------------------------------------------------------

java -version
javac -version


# ---------------------------------------------------------
# 5. PROJECT STRUCTURE (REFERENCE)
# ---------------------------------------------------------

# com.airtribe.meditrack/
# ├── src/main/java/com/airtribe/meditrack
# │   ├── Main.java
# │   ├── entity/
# │   ├── service/
# │   ├── util/
# │   ├── exception/
# │   ├── interface/
# │   ├── constants/
# │   └── test/
# ├── docs/
# │   ├── Setup_Instructions.md
# │   ├── JVM_Report.md
# │   └── Design_Decisions.md
# └── build.gradle


# ---------------------------------------------------------
# 6. RUN APPLICATION USING GRADLE
# ---------------------------------------------------------

# Linux / macOS
./gradlew run

# Windows
gradlew run


# ---------------------------------------------------------
# 7. RUN APPLICATION USING IDE
# ---------------------------------------------------------
# Open project in IntelliJ / Eclipse
# Navigate to:
# src/main/java/com/airtribe/meditrack/Main.java
# Right click → Run Main


# ---------------------------------------------------------
# 8. APPLICATION STARTUP FLOW
# ---------------------------------------------------------

# - CSV files are loaded on startup
# - IdGenerator initializes via static block
# - Menu-driven console UI is shown

# Sample Menu:
# ====== MediTrack ======
# 1. Add Doctor
# 2. Add Patient
# 3. Create Appointment
# 4. View Appointments
# 5. Cancel Appointment
# 6. Generate Bill
# 7. View Analytics
# 0. Exit


# ---------------------------------------------------------
# 9. DATA PERSISTENCE
# ---------------------------------------------------------

# - Doctors, Patients, Appointments stored in CSV
# - CSV paths defined in Constants.java
# - Auto-load on startup
# - Auto-save after create/update/delete


# ---------------------------------------------------------
# 10. TROUBLESHOOTING
# ---------------------------------------------------------

# If java not found:
# → Verify JAVA_HOME
# → Restart terminal

# If CSV errors:
# → Empty or missing CSV files are handled safely
# → Application starts with fresh data


# ---------------------------------------------------------
# 11. PLATFORM SUPPORT
# ---------------------------------------------------------

# - Windows
# - Linux
# - macOS

# =========================================================
# SETUP COMPLETE – MEDITRACK READY TO RUN
# =========================================================





