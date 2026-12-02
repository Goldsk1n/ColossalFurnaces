package com.colossalfurnaces.fabric.gametest;

/**
 * Game tests only: NeoForge's transaction as the tests use it, over Fabric's (see ResourceHandler). Closing without
 * {@link #commit()} rolls back, as both do.
 */
public final class Transaction implements AutoCloseable {
    private final net.fabricmc.fabric.api.transfer.v1.transaction.Transaction fabric;

    private Transaction(net.fabricmc.fabric.api.transfer.v1.transaction.Transaction fabric) {
        this.fabric = fabric;
    }

    public static Transaction openRoot() {
        return new Transaction(net.fabricmc.fabric.api.transfer.v1.transaction.Transaction.openOuter());
    }

    net.fabricmc.fabric.api.transfer.v1.transaction.Transaction fabric() {
        return this.fabric;
    }

    public void commit() {
        this.fabric.commit();
    }

    @Override
    public void close() {
        this.fabric.close();
    }
}
