package com.ali.alidatabasees;

import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class DBConfig implements Serializable {
    private String dbName;
    private DBOpenCallback dbOpenCallback;
    private String key;
    private int maxConnectionsCount;
    private String path;
    private Map<Property, String> properties;
    private SQLTrace sqlTrace;
    private int userVersion;

    public DBOpenCallback getDbOpenCallback() {
        return null;
    }

    public void onDatabaseOpenedCallback(long j, int i, int i2) {
    }

    public void setDbOpenCallback(DBOpenCallback dBOpenCallback) {
    }

    public DBConfig(String str) {
        this.path = str;
        String[] strArrSplit = str.split(File.pathSeparator);
        if (strArrSplit.length > 0) {
            this.dbName = strArrSplit[strArrSplit.length - 1];
        } else {
            this.dbName = "";
        }
        this.properties = new HashMap();
    }

    public DBConfig(String str, String str2) {
        this.path = str;
        this.dbName = str2;
        this.properties = new HashMap();
    }

    public void setProperty(Property property, String str) {
        this.properties.put(property, str);
        if (property == Property.Key) {
            this.key = str;
        } else if (property == Property.UserVersion) {
            this.userVersion = Integer.valueOf(str).intValue();
        }
    }

    public String getPath() {
        return this.path;
    }

    public String getDbName() {
        return this.dbName;
    }

    public String getKey() {
        return this.key;
    }

    public int getUserVersion() {
        return this.userVersion;
    }

    public void setMaxConnectionsCount(int i) {
        this.maxConnectionsCount = i;
    }

    public int getMaxConnectionsCount() {
        return this.maxConnectionsCount;
    }

    public void setSqlTrace(SQLTrace sQLTrace) {
        this.sqlTrace = sQLTrace;
    }

    public SQLTrace getSqlTrace() {
        return this.sqlTrace;
    }

    public Map<Property, String> getProperties() {
        return this.properties;
    }
}
