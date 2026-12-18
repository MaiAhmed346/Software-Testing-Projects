# 🛒 E-Commerce (SauceDemo) – Manual & UI Automation Testing

## 📌 Overview

Testing project for the [SauceDemo](https://www.saucedemo.com) online shop. It has two parts: **manual test cases** written in Excel, and a **Python + Selenium script** that automates the main user flow. Screenshots are saved as evidence.

---

## 🛠️ Tools & Technologies

| Area | Tools |
|---|---|
| 📝 Manual Testing | Microsoft Excel |
| 🐍 Language | Python |
| 🌐 UI Automation | Selenium WebDriver |
| ⚙️ Driver Setup | webdriver-manager |

---

## 📁 Project Structure

```
E-Commerce
├── E-Commerce_Platform.xlsx          → manual test cases
├── Screenshots/                      → evidence for the manual test cases
└── Automated Testing for Saucedemo website
    ├── Selenium test.py              → automation script
    └── screenshots/                  → evidence from the automated run
```

---

## 🧪 Part 1: Manual Testing

The Excel file lists each test case with its ID, scenario, steps, test data, expected result and actual result.

### 🔹 1. Login
- ✅ Login with valid username and password
- ❌ Incorrect username with a correct password
- ❌ Correct username with an incorrect password
- ❌ Correct username with an empty password
- ❌ Empty username or password
- 💬 The error message is clear

### 🔹 2. Products
- 📦 The product inventory is displayed
- 🔤 Products can be sorted from A to Z

📸 Each test case has a screenshot in the `Screenshots` folder, named with its ID (for example `TC_001`).

---

## 🤖 Part 2: Automated Testing

The script `Selenium test.py` runs three scenarios in one browser session:

| # | Scenario | Expected result |
|---|---|---|
| 1️⃣ | Valid login | The inventory page opens |
| 2️⃣ | Add a product to the cart | The cart badge shows "1" |
| 3️⃣ | Logout | The user returns to the login page |

### ✨ Implementation highlights
- ⏱️ Explicit waits (`WebDriverWait`) instead of fixed delays
- ✅ Assertions to check the results
- 📸 Screenshots saved automatically in `screenshots/`

---

## ▶️ How to Run

You need Python and Chrome.

```bash
pip install selenium webdriver-manager
cd "E-Commerce/Automated Testing for Saucedemo website"
python "Selenium test.py"
```

💡 At the end, the script waits for you to press **Enter** before it closes the browser.

---

## 🚀 Planned

- [ ] Move the script to Pytest with one test per scenario
- [ ] Add a Page Object Model
- [ ] Automate the negative login tests
- [ ] Add an HTML test report

---

## 👩‍💻 Author

**Mai Ahmed**, QA Engineer

- 💼 LinkedIn: [Mai Ahmed](https://www.linkedin.com/in/mai-kamal-a47619156)
- ✉️ Email: maikamal346@gmail.com
