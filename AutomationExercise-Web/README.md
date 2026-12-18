# 🤖 AutomationExercise Web Test Automation

## 📌 Overview

UI test automation framework for the [Automation Exercise](https://automationexercise.com) online shop. It uses **API calls** to create and delete test users, so each test starts from a clean state.

---

## 🛠️ Tools & Technologies

| Area | Tools |
|---|---|
| ☕ Language & Build | Java, Maven |
| 🌐 UI Automation | Selenium WebDriver |
| ▶️ Test Runner | TestNG |
| 🔌 API Setup | REST Assured |
| 📊 Reporting | Allure Report |
| 📜 Logging | Log4j2 |
| ⚙️ CI | GitHub Actions |

---

## 🧪 What Is Tested

### 🔹 1. Account
- ✅ Sign up with a new email
- ✅ Sign up with an existing email (error message)
- ✅ Valid and invalid login

### 🔹 2. Products
- 🔍 Product search
- 📄 Product details
- ⭐ Product review

### 🔹 3. Cart & Checkout
- 🛒 Add products and check cart contents
- 📍 Delivery address at checkout

### 🔹 4. Payment
- 💳 Payment and order confirmation

---

## 🏗️ Framework Design

1. 📦 **Page Object Model:** each page has its own class
2. 🗂️ **JSON test data:** no test data inside the code
3. 🔌 **API setup:** test users are created and deleted through API calls
4. 📸 **Screenshots:** attached to the report
5. 🌍 **Browsers:** Chrome, Edge, Firefox and Safari drivers

---

## 📁 Project Structure

```
AutomationExercise-Web
├── src/main/java      → pages, drivers, API helpers, utilities
├── src/test/java      → test classes
└── src/test/resources → JSON test data
```

---

## ▶️ How to Run

You need a JDK, Maven and a browser.

```bash
cd AutomationExercise-Web
mvn clean test -DbrowserType="Chrome"
```

💡 Add `-DexecutionType="LocalHeadless"` to run without opening the browser.

📊 The HTML report is saved in `test-outputs/reports/`.

---

## 🚀 Planned

- [ ] Logout tests
- [ ] Invoice download tests
- [ ] Billing address check
- [ ] Allure screenshot in this README

---

## 👩‍💻 Author

**Mai Ahmed**, QA Engineer

- 💼 LinkedIn: [Mai Ahmed](https://www.linkedin.com/in/mai-kamal-a47619156)
- ✉️ Email: maikamal346@gmail.com
