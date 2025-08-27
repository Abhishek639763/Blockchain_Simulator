package com.blocksim;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Block {
    private String hash;
    private final String previousHash;
    private final List<Transaction> transactions;
    private final long timeStamp;
    private int nonce;

    public Block(List<Transaction> transactions, String previousHash) {
        this.transactions = new ArrayList<>(transactions);
        this.previousHash = previousHash;
        this.timeStamp = Instant.now().toEpochMilli();
        this.nonce = 0;
        this.hash = calculateHash();
    }

    // convenience constructor for empty block
    public Block(String previousHash) {
        this(new ArrayList<>(), previousHash);
    }

    public String calculateHash() {
        String data = previousHash + timeStamp + nonce + transactions.toString();
        return HashUtil.applySha256(data);
    }

    public void mineBlock(int difficulty) {
        String target = "0".repeat(Math.max(0, difficulty));
        while (!hash.startsWith(target)) {
            nonce++;
            hash = calculateHash();
        }
        System.out.println("Block mined: " + hash);
    }

    public void addTransaction(Transaction tx) {
        transactions.add(tx);
    }

    // getters used by Blockchain and Gson
    public String getHash() { return hash; }
    public String getPreviousHash() { return previousHash; }
    public List<Transaction> getTransactions() { return new ArrayList<>(transactions); }
    public long getTimeStamp() { return timeStamp; }
    public int getNonce() { return nonce; }
}
