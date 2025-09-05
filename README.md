# 📈 Real-time Stock Monitoring System  

## 📑 Table of Contents  
- [📖 Overview](#-overview)  
- [⚙️ Features](#-features)  
- [🏗️ System Architecture](#-system-architecture)  
- [🛠️ Design Patterns Used](#-design-patterns-used)  
- [📂 Project Structure](#-project-structure)  
- [🚀 Getting Started](#-getting-started)  
- [🧪 Example Console Output](#-example-console-output)  


## 📌 Overview  
This project is an implementation of a **Real-time Stock Monitoring System**, developed as part of the *Advanced Programming* course at Ho Chi Minh City University of Technology.  
The system simulates real-time stock monitoring, providing up-to-date stock information aggregated from multiple sources.  

Key objectives of the project:  
- Demonstrate the use of **Observer**, **Adapter**, and **Singleton** design patterns.  
- Provide a customizable view of stock data in real time.  
- Showcase logging, notifications, and event-driven updates.  

---

## ⚙️ Features  
- **Stock Management**: Add and track stocks from HOSE and HNX exchanges.  
- **Real-time Updates**: Fetch stock prices every minute using adapters.  
- **Observers**: Multiple viewers can subscribe/unsubscribe to updates.  
- **Ticker View**: Logs ticker information (highest, lowest, open, close, volume, average price, timestamp) every 10 seconds.  
- **Alerts**: Notify users when predefined price conditions are met.  
- **Logging**: Centralized logging using `Logger` class.  

---

## 🏗️ System Architecture  
Main components include:  
- **Stock**: Represents a stock (code, name).  
- **StockPrice**: Holds stock price updates (average price, volume, timestamp).  
- **StockFeeder**: Manages stocks and notifies observers.  
- **StockViewer (Observer)**: Interface for all views to receive updates.  
- **PriceFetchManager (Adapter)**: Retrieves stock data from external APIs/libraries.  
- **PriceFetcher (Interface)**: Adapter interface for fetching prices.  
- **Utility Libraries**:  
  - `HosePriceFetchLib`  
  - `HnxPriceFetchLib`  
- **Views**:  
  - `StockRealtimePriceView` – shows live updates.  
  - `StockTickerView` – shows ticker every 10s.  
  - `StockAlertView` – raises alerts when conditions met.  

---

## 🛠️ Design Patterns Used  
- **Observer Pattern**: For real-time notification of stock price changes to all registered viewers.  
- **Adapter Pattern**: To unify different external APIs (`HosePriceFetchLib`, `HnxPriceFetchLib`) under a common interface.  
- **Singleton Pattern**: Ensures only one instance of certain managers (e.g., Logger).  

---

## 📂 Project Structure (Maven Standard)  
```

 ├── src/
 │   ├── main/
 │   │   ├── java/com/myproject/  # Java source files
 │   │   │   ├── Main.java
 │   │   │   ├── Stock.java
 │   │   │   ├── StockPrice.java
 │   │   │   ├── StockFeeder.java               
 │   │   │   ├── StockViewer.java
 │   │   │   ├── StockAlertView.java            
 │   │   │   ├── StockRealtimePriceView.java    
 │   │   │   ├── StockTickerView.java
 │   │   │   ├── Logger.java
 │   │   │   ├── PriceFetchManager.java
 │   │   │   ├── PriceFetcher.java
 │   │   │   ├── HosePriceFetchLib.java
 │   │   │   ├── HoseAdapter.java               
 │   │   │   ├── HoseData.java
 │   │   │   ├── HnxPriceFetchLib.java
 │   │   │   ├── HnxAdapter.java
 │   │   │   ├── HnxData.java
 │   ├── resources/
 │   │   ├── stocks.json          
 ├── target/                      
 ├── pom.xml                      
 ├── README.md                    
```

## 🚀 Getting Started  
1. Clone the repository:  
   ```bash
   git clone https://github.com/<your-username>/<repo-name>.git
   cd <repo-name>
2. Build with Maven:
    ```bash
    mvn clean install
3. Run the project:
    ```bash     
    mvn exec:java -Dexec.mainClass="com.myproject.Main"
4. Run tests:
    ```bash
    mvn test

## 🧪 Example Console Output
- **StockRealtimePriceView:**
    ```bash
    [LOG] Stock ACB updated - Avg Price: 25.4, Volume: 1200, Time: 10:01
- **StockTickerView (every 10s):**
    ```bash
    Ticker - Code: ACB | High: 26 | Low: 25 | Open: 25.2 | Close: 25.8 | Vol: 5200 | Avg: 25.5 | Time: 10:10
- **StockAlertView:**
    ```bash
    ALERT: Stock ACB exceeded threshold 26.0 at 10:15
    
