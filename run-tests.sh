#!/bin/bash

# Color codes for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Print banner
echo -e "${BLUE}╔════════════════════════════════════════════════════════╗${NC}"
echo -e "${BLUE}║   Technical Task Automation Framework - Test Runner   ║${NC}"
echo -e "${BLUE}╚════════════════════════════════════════════════════════╝${NC}"
echo ""

# Function to print section header
print_header() {
    echo -e "${YELLOW}━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━${NC}"
    echo -e "${YELLOW}  $1${NC}"
    echo -e "${YELLOW}━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━${NC}"
}

# Function to print success message
print_success() {
    echo -e "${GREEN}✓ $1${NC}"
}

# Function to print error message
print_error() {
    echo -e "${RED}✗ $1${NC}"
}

# Function to print info message
print_info() {
    echo -e "${BLUE}ℹ $1${NC}"
}

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    print_error "Maven is not installed. Please install Maven first."
    exit 1
fi

print_success "Maven is installed"

# Check if Java is installed
if ! command -v java &> /dev/null; then
    print_error "Java is not installed. Please install Java 11 or higher."
    exit 1
fi

print_success "Java is installed"
java -version

echo ""
print_header "Available Test Options"
echo ""
echo "1) Run API Tests Only (Section 1)"
echo "2) Run Web Tests Only (Section 3)"
echo "3) Run Mobile Tests Only (Section 2) - Requires Appium"
echo "4) Run API + Web Tests (Recommended)"
echo "5) Run All Tests (API + Web + Mobile)"
echo "6) Clean and Build Project"
echo "7) Exit"
echo ""

read -p "Select an option (1-7): " option

case $option in
    1)
        print_header "Running API Tests (Section 1)"
        print_info "Testing Zippopotam API..."
        mvn clean test -pl api-automation
        ;;
    2)
        print_header "Running Web Tests (Section 3)"
        print_info "Testing STC TV Subscription page..."
        mvn clean test -pl web-automation
        ;;
    3)
        print_header "Running Mobile Tests (Section 2)"
        print_info "Checking if Appium is running..."
        
        if lsof -Pi :4723 -sTCP:LISTEN -t >/dev/null ; then
            print_success "Appium server is running"
            
            print_info "Checking device connection..."
            if adb devices | grep -q "device$"; then
                print_success "Device is connected"
                print_info "Running mobile tests..."
                mvn clean test -pl mobile-automation
            else
                print_error "No device connected. Please connect a device or start an emulator."
                exit 1
            fi
        else
            print_error "Appium server is not running!"
            print_info "Please start Appium server in another terminal: appium"
            exit 1
        fi
        ;;
    4)
        print_header "Running API + Web Tests (Recommended)"
        print_info "This will run tests for Section 1 and Section 3..."
        mvn clean test
        ;;
    5)
        print_header "Running All Tests"
        print_info "Checking prerequisites..."
        
        # Check Appium
        if ! lsof -Pi :4723 -sTCP:LISTEN -t >/dev/null ; then
            print_error "Appium server is not running. Mobile tests will be skipped."
            print_info "To run mobile tests, start Appium: appium"
        fi
        
        # Run tests
        mvn clean test
        ;;
    6)
        print_header "Cleaning and Building Project"
        mvn clean install -DskipTests
        if [ $? -eq 0 ]; then
            print_success "Build successful!"
        else
            print_error "Build failed!"
            exit 1
        fi
        ;;
    7)
        print_info "Exiting..."
        exit 0
        ;;
    *)
        print_error "Invalid option selected"
        exit 1
        ;;
esac

# Check exit status
if [ $? -eq 0 ]; then
    echo ""
    print_header "Test Execution Completed"
    print_success "All tests passed successfully!"
    echo ""
    print_info "View reports:"
    echo "  - Extent Reports: test-reports/*.html"
    echo "  - Cucumber Reports: web-automation/test-reports/cucumber-reports/cucumber.html"
    echo "  - Logs: logs/automation.log"
    echo ""
    
    # Try to open reports
    if [[ "$OSTYPE" == "darwin"* ]]; then
        print_info "Opening test reports..."
        sleep 2
        open test-reports/*.html 2>/dev/null || echo "No reports found yet"
    fi
else
    echo ""
    print_header "Test Execution Failed"
    print_error "Some tests failed. Please check the reports for details."
    echo ""
    print_info "Check logs: logs/automation.log"
    exit 1
fi

