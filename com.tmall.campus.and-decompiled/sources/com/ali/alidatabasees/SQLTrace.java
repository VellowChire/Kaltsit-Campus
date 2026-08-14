package com.ali.alidatabasees;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class SQLTrace implements Serializable {
    protected final String dbName;

    public abstract void onDBError(String str, int i, String str2);

    public abstract void onSQLFail(String str, int i, String str2, int i2);

    public abstract void onSQLSuccess(String str, int i);

    public SQLTrace(String str) {
        this.dbName = str;
    }
}
