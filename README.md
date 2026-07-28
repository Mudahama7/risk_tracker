## Portfolio P&L & Risk Tracker

A lightweight Java application designed to calculate real-time portfolio profit and loss (P&L), sector exposure, and basic risk metrics from a list of trades and current market prices.

---

### 🎯 Project Goal

The main objective of this project is to process financial trade histories and live asset prices to provide key portfolio insights:
* **Consolidated Positions**: Calculate open quantities, average cost basis, and total market value.
* **P&L Performance**: Compute both Realized P&L (closed gains/losses) and Unrealized P&L (mark-to-market floating gains/losses).
* **Sector Exposure**: Track portfolio allocation across different industry sectors.
* **Risk Metrics**: Monitor peak-to-trough drawdowns (e.g., Maximum Drawdown).

The core technical focus is **clean Object-Oriented Programming (OOP)** and functional processing using the **Java Streams API**, cleanly separating core domain calculations from file I/O operations.

---

### 💡 How It Was Built

1. **Domain Modeling**: Designed clean, focused classes (`Position`, `Trade`, `Portfolio`) to encapsulate state and logic without side effects.
2. **Functional Processing**: Replaced manual `for`/`while` loops with **Java Streams API** (`groupingBy`, `summingDouble`, etc.) for high-performance data aggregation.
3. **Decoupled Architecture**: Divided the application into distinct layers:
    * **Ingestion**: Reads CSV data for trades and current prices.
    * **Analytics Engine**: Computes financial metrics without depending on console or UI logic.
    * **Reporting**: Formats and prints the formatted terminal report.

---

### 🚀 How to Run the Project

#### Prerequisites
* **Java Development Kit (JDK 17+)** installed.

---

#### Clone the Repository and Run the project
```bash
git clone [https://github.com/Mudahama7/risk_tracker](https://github.com/Mudahama7/risk_tracker)
cd risk_tracker
chmod +x run.sh
./run.sh
```