# Multi-Domain Support Triage Agent (Java)

## 📌 Overview

This project implements a terminal-based support triage agent that processes support tickets and generates structured outputs.

The system reads support tickets from a CSV file, classifies the request type, determines the product area, decides whether to reply or escalate, and retrieves responses from a predefined corpus.

---

## ⚙️ Features

* Rule-based request classification using keywords
* Product detection (HackerRank, Claude, Visa)
* Escalation logic for billing and fraud issues
* Corpus-based response retrieval
* CSV input and output handling
* Basic logging of processed tickets

---

## 🧠 Approach

### 1. Corpus Loading

* The system reads a `corpus.txt` file
* Stores keyword-response pairs in a HashMap

### 2. Request Classification

* Queries are classified into:

  * account_issue → for "password", "login"
  * billing_issue → for "charged", "billing"
  * fraud_issue → for "fraud", "hack"
  * general_query → default case

### 3. Product Detection

* "visa" → Visa
* "claude" → Claude
* Default → HackerRank

### 4. Escalation Decision

* billing_issue and fraud_issue → escalate
* others → reply

### 5. Response Retrieval

* The system loops through corpus keywords
* If a keyword matches the query, its response is returned
* If no match is found, a default response is used:
  "Please refer to support documentation."

---

## 📂 Project Structure

supportagent/
├── src/
│   └── Main.java
├── output.csv
├── log.txt

---

## ▶️ How to Run

1. Compile:
   javac src/Main.java

2. Run:
   java -cp src Main

---

## 📥 Input Format (CSV)

ticket_id,query
1,I forgot my password
2,My card was charged twice

---

## 📤 Output Format (CSV)

ticket_id,request_type,product_area,action,response

---

## ⚠️ Assumptions

* Keyword-based matching is sufficient for classification
* The corpus file contains all necessary responses
* Default product is HackerRank if no keyword is found

---

## 🛡️ Safety Considerations

* Billing and fraud-related queries are escalated
* Responses are only generated from the provided corpus
* No external data sources are used

---

## 🚀 Limitations

* Matching is based on simple keyword search
* No priority handling between overlapping keywords
* Limited product detection logic

---

## 👨‍💻 Author

Submitted for HackerRank Multi-Domain Support Triage Challenge
