# 📈 Nasdaq Stock Exchange Simulation

A distributed system simulating a stock exchange using Java. The system focuses on secure multithreaded execution, high concurrency, and real-time data distribution via RPC and reactive TCP sockets. Multiple clients interact with the server to retrieve, track, and trade stocks, while a logging system archives trades for analysis.

---

## Features

* **Multithreaded Execution** — Secure handling of multiple clients simultaneously
* **gRPC Communication** — Remote Procedure Calls for fetching stock data and submitting orders
* **KryoNet Sockets** — Non-blocking TCP server for real-time stock feed updates
* **Synchronization Primitives** — Intrinsic locks, external locks, and atomic variables for safe shared access
* **Dynamic Market Simulation** — Multiple automated clients generate buy/sell orders
* **Real-time Stock Tracking** — Clients receive updates on selected stocks, including hourly, daily, and weekly changes

##  How to Run

**Terminal 1:** Start server and automated clients

```bash
docker-compose up server bot-client-1 bot-client-2 bot-client-3
```

**Terminal 2:** Start playground client for interactive use

```bash
docker-compose run playground-client
```

##  Basic Workflow

Use the help command in the playground client to see available actions

Common commands:

* `feed <symbols...>` — Subscribe to real-time price updates for selected stocks
* `ask <symbol> <count>` — View the lowest sell offers
* `bid <symbol> <count>` — View the highest buy offers
* `order <symbol> <buy|sell> <price> <shares>` — Place a buy or sell order
* `transactions <symbol> <dd-mm-yyyy>` — View trades for a specific day
* `bye` — Disconnect from the server
---
##  Supported Companies

| Symbol | Name                                               |
|--------|---------------------------------------------------|
| APPL   | Apple Inc. Common Stock                            |
| MSFT   | Microsoft Corporation Common Stock                |
| GOOG   | Alphabet Inc. Class C Capital Stock               |
| AMZN   | Amazon.com, Inc. Common Stock                      |
| TSLA   | Tesla, Inc. Common Stock                           |
| META   | Meta Platforms, Inc. Class A Common Stock         |
| NVDA   | NVIDIA Corporation Common Stock                    |
| ADBE   | Adobe Inc. Common Stock                             |
| MA     | Mastercard Incorporated Common Stock               |
| NFLX   | Netflix, Inc. Common Stock                          |
| V      | Visa Inc.                                          |
| WMT    | Walmart Inc. Common Stock                           |

---



## Client Interaction Example

```bash
> feed APPL MSFT TSLA
Subscribed to: APPL, MSFT, TSLA

> ask MSFT 1
MSFT 50 178.57$

> bid TSLA 3
TSLA 25 652.40$
TSLA 10 650.00$
TSLA 5 649.50$

> order APPL buy 166.00 100
Order placed successfully!
```



## Technical Overview

### Server
* Maintains stock prices and active buy/sell listings
* Processes RPC calls for stock data, orders, and historical trades
* Sends real-time updates to connected clients via non-blocking TCP

### Client
* RPC client for requesting stock data and submitting orders
* Reactive feed client for real-time stock updates
* Command-line interface with interactive commands and help system

### Concurrency & Safety
* Multiple clients operate concurrently
* Synchronization primitives ensure safe updates to shared data
* Simulated market hours accelerate trading (e.g., 1 simulated hour = 3 real minutes)
