⛓️ Blockchain Simulator in Java

A lightweight Blockchain simulation built in Java, demonstrating fundamental blockchain concepts such as blocks, transactions, mining, rewards, and chain validation.

📌 Features

✅ Block Creation – Each block contains transactions, timestamp, hash, and previous hash.

✅ Proof of Work – Adjustable mining difficulty.

✅ Transactions – Transfer tokens between addresses with balance validation.

✅ Mining Reward – Incentivizes miners with configurable rewards.

✅ Chain Validation – Detects tampering and ensures blockchain integrity.

✅ JSON Export – Blockchain state is saved into chain_output.json for inspection.

🛠️ Tech Stack

Language: Java (JDK 11+)

Dependencies: Google Gson
 (for JSON export)

Build Tool: Manual (javac) or Maven (optional)

📂 Project Structure
Blockchain-simulator/
│── src/main/java/com/blocksim/
│   ├── Main.java          # Entry point
│   ├── Blockchain.java    # Core blockchain logic
│   ├── Block.java         # Block structure & hashing
│   ├── Transaction.java   # Transaction model
│   ├── HashUtil.java      # Hashing utilities
│── gson-2.11.0.jar        # External library (JSON)
│── chain_output.json      # Blockchain output (generated after run)

⚡ Getting Started
1️⃣ Compile the code
javac -d out -classpath "gson-2.11.0.jar;." src/main/java/com/blocksim/*.java

2️⃣ Run the simulator
java -classpath "out;gson-2.11.0.jar" com.blocksim.Main

⚙️ Configuration

You can pass custom CLI arguments:

java -classpath "out;gson-2.11.0.jar" com.blocksim.Main --difficulty=5 --reward=50 --miner=miner-xyz


--difficulty= ⛏️ Mining difficulty (default: 4)

--reward= 💰 Mining reward (default: 25.0)

--miner= 👷 Miner address (default: miner-addr-1)

📊 Example Output
Block mined! 0000a5b5a28131063ca494ab65344c0fa7ae022ead0c812be0695d30b25b7b8f

Current balances:
alice => 42.0
bob   => 5.0
carol => 1.5
dave  => 4.0
miner => 50.0

Chain valid? true

===== BLOCKCHAIN JSON =====
{ ... full chain JSON ... }

Saved JSON to C:\Users\abhis\eclipse-workspace\Blockchain-simulator\chain_output.json

📈 Use Cases

🎓 Educational demo for blockchain basics

🧪 Experimentation with mining difficulty & rewards

🛠️ Foundation for custom blockchain/cryptocurrency projects

🤝 Contributing

Pull requests are welcome! For major changes, please open an issue first to discuss your ideas.
