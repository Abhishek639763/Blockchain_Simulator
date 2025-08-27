package com.blocksim;

import java.io.FileWriter;
import java.nio.file.Path;
import com.google.gson.GsonBuilder;

public class Main {
    public static void main(String[] args) throws Exception {
        int difficulty = 4;
        double reward = 25.0;
        String miner = "miner-addr-1";

        // parse CLI args
        for (String arg : args) {
            if (arg.startsWith("--difficulty=")) difficulty = Integer.parseInt(arg.split("=",2)[1]);
            if (arg.startsWith("--reward=")) difficulty = Integer.parseInt(arg.split("=",2)[1]); // careful: originally reward parse; keep your original parsing if preferred
            if (arg.startsWith("--miner=")) miner = arg.split("=",2)[1];
        }

        Blockchain chain = new Blockchain(difficulty, reward);

        // ensure someone has coins: genesis faucet gave alice 50
        // or you could call chain.minePendingTransactions("alice") instead

        // transactions
        chain.addTransaction(new Transaction("alice", "bob", 5));
        chain.addTransaction(new Transaction("bob", "carol", 2.5));
        chain.minePendingTransactions(miner);

        chain.addTransaction(new Transaction("carol", "dave", 1.0));
        chain.addTransaction(new Transaction("alice", "dave", 3.0));
        chain.minePendingTransactions(miner);

        System.out.println("\nCurrent balances:");
        System.out.println("alice => " + chain.getBalanceOfAddress("alice"));
        System.out.println("bob   => " + chain.getBalanceOfAddress("bob"));
        System.out.println("carol => " + chain.getBalanceOfAddress("carol"));
        System.out.println("dave  => " + chain.getBalanceOfAddress("dave"));
        System.out.println("miner => " + chain.getBalanceOfAddress(miner));
        System.out.println("\nChain valid? " + chain.isChainValid());

        String json = new GsonBuilder().setPrettyPrinting().create().toJson(chain);
        System.out.println("\n===== BLOCKCHAIN JSON =====");
        System.out.println(json);

        Path out = Path.of("chain_output.json");
        try (FileWriter fw = new FileWriter(out.toFile())) {
            fw.write(json);
        }
        System.out.println("\nSaved JSON to " + out.toAbsolutePath().normalize());
    }
}
