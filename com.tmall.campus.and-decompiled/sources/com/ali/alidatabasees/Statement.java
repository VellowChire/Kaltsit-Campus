package com.ali.alidatabasees;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class Statement extends NativeBridgedObject implements Serializable {
    public abstract ResultSet executeQuery();

    public abstract Result executeUpdate();

    public Statement(long j) {
        super(j);
    }

    public void close() {
        freeNativeBridgedObject();
    }
}
