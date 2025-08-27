package com.blocksim;

import java.util.ArrayList;
import java.util.List;

public class Blockchain {
    private final List<Block> chain;
    private List<Transaction> pendingTransactions;
    private final int difficulty;
    private final double miningReward;

    public Blockchain(int difficulty, double miningReward) {
        this.chain = new ArrayList<>();
        this.pendingTransactions = new ArrayList<>();
        this.difficulty = difficulty;
        this.miningReward = miningReward;

        // Genesis block: optionally include a faucet tx so "alice" has initial balance
        List<Transaction> genesisTxs = new ArrayList<>();
        genesisTxs.add(new Transaction("SYSTEM", "alice", 50.0)); // initial balance for demo
        Block genesis = new Block(genesisTxs, "0");
        genesis.mineBlock(difficulty);
        chain.add(genesis);
    }

    public void addTransaction(Transaction tx) {
        // allow system (reward/faucet) transactions
        if (tx.getFrom() == null || tx.getFrom().equals("SYSTEM")) {
            pendingTransactions.add(tx);
            return;
        }

        double balance = getBalanceOfAddress(tx.getFrom());
        if (balance < tx.getAmount()) {
            throw new RuntimeException("Transaction rejected! Not enough balance for " + tx.getFrom());
        }

        pendingTransactions.add(tx);
    }

    public void minePendingTransactions(String minerAddress) {
        if (pendingTransactions.isEmpty()) {
            System.out.println("Nothing to mine!");
            return;
        }

        Block block = new Block(new ArrayList<>(pendingTransactions), getLatestBlock().getHash());
        block.mineBlock(difficulty);
        chain.add(block);

        // reset pending and add reward to miner (appears in next block)
        pendingTransactions = new ArrayList<>();
        pendingTransactions.add(new Transaction("SYSTEM", minerAddress, miningReward));
    }

    public double getBalanceOfAddress(String address) {
        double balance = 0.0;

        // Confirmed transactions (in blocks)
        for (Block block : chain) {
            for (Transaction tx : block.getTransactions()) {
                if (tx.getFrom() != null && tx.getFrom().equals(address)) balance -= tx.getAmount();
                if (tx.getTo() != null && tx.getTo().equals(address)) balance += tx.getAmount();
            }
        }

        // Pending transactions (not yet mined)
        for (Transaction tx : pendingTransactions) {
            if (tx.getFrom() != null && tx.getFrom().equals(address)) balance -= tx.getAmount();
            if (tx.getTo() != null && tx.getTo().equals(address)) balance += tx.getAmount();
        }

        return balance;
    }

    public boolean isChainValid() {
        for (int i = 1; i < chain.size(); i++) {
            Block cur = chain.get(i);
            Block prev = chain.get(i - 1);
            if (!cur.getHash().equals(cur.calculateHash())) return false;
            if (!cur.getPreviousHash().equals(prev.getHash())) return false;
        }
        return true;
    }

    private Block getLatestBlock() {
        return chain.get(chain.size() - 1);
    }

    // getters for Gson/Main
    public List<Block> getChain() { return new ArrayList<>(chain); }
    public List<Transaction> getPendingTransactions() { return new ArrayList<>(pendingTransactions); }
    public int getDifficulty() { return difficulty; }
    public double getMiningReward() { return miningReward; }
}
