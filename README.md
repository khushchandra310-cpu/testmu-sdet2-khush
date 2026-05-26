# TestMu AI – SDET-2 Automation Framework

## 📌 Overview
This project is a production-grade automation testing framework built as part of the TestMu AI SDET-2 assessment.

It covers:
- UI Automation Testing
- API Automation Testing
- Integration Testing (UI + API)
- Scalable framework architecture
- Reporting with Allure

---

## ⚙️ Tech Stack
- Java
- Selenium WebDriver
- TestNG
- RestAssured
- Maven
- Allure Reports
- Git & GitHub

---

## ▶️ How to Run Tests

### Prerequisites
Make sure the following are installed:
- Java (JDK 8 or above)
- Maven
- Git
- Allure Command Line (optional for reports)

### Execution Steps
Clone the repository and navigate into the project directory:
```bash
git clone https://github.com/khushchandra310-cpu/testmu-sdet2-khush.git
cd testmu-sdet2-khush
````

Run all tests using Maven:

```bash
mvn clean test
```

This will execute UI, API, and Integration tests.

Generate Allure report:

```bash
allure serve allure-results
```
This will open a detailed HTML report showing test execution results, logs, and failure screenshots.

----

## 🏗️ Project Structure

The framework is designed using a clean and scalable architecture following Page Object Model (POM) and separation of concerns principles.

src
├── main
│ └── java
│ ├── base
│ ├── pages
│ ├── utils
│ └── listeners
│
└── test
├── java
│ └── tests
│ ├── ui
│ ├── api
│ └── integration
│
└── resources
├── config
├── testdata
└── screenshots

```

### 🧠 Design Highlights
- `pages` → Page Object Model (UI abstraction)
- `tests` → Separated by UI, API, and Integration layers
- `utils` → Reusable utilities (waits, helpers, assertions)
- `base` → WebDriver / API setup and teardown
- `listeners` → TestNG listeners for reporting and logging
- `resources` → External configuration, test data, and artifacts
```



## 🤖 AI Usage

AI tools (ChatGPT) were used for guidance in:
- Framework structure design
- Test strategy formatting
- Documentation improvements
- CI/CD setup understanding

