package com.taobao.android.cipherdb;

import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public class CipherDB {
    private static String DEFAULT_CIPHERDB_DIR_NAME = "CipherDB";
    protected CipherDBBridge cipherDBBridge;
    protected String dbPath;
    protected String key;
    public ICipherDBUpgradeCallback mICipherDBUpgradeCallback;
    protected long nativeCipherDBInstance;
    protected boolean threadSafe;
    protected int version;

    public CipherDB(String str, int i) {
        this.nativeCipherDBInstance = 0L;
        this.threadSafe = true;
        this.version = -1;
        this.key = null;
        this.cipherDBBridge = null;
        this.dbPath = str;
        int iLastIndexOf = str.lastIndexOf(47);
        if (iLastIndexOf > 0) {
            File file = new File(str.substring(0, iLastIndexOf));
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        this.version = i;
        this.cipherDBBridge = new CipherDBBridge(this);
    }

    public CipherDB(String str, int i, String str2) {
        this(str, i);
        this.key = str2;
    }

    public boolean isThreadSafe() {
        return this.threadSafe;
    }

    public void setThreadSafe(boolean z) {
        this.threadSafe = z;
    }

    public CipherDBError open(int i, ICipherDBUpgradeCallback iCipherDBUpgradeCallback) {
        this.mICipherDBUpgradeCallback = iCipherDBUpgradeCallback;
        try {
            long dBHandleInstance = this.cipherDBBridge.getDBHandleInstance();
            this.nativeCipherDBInstance = dBHandleInstance;
            this.cipherDBBridge.openDB(dBHandleInstance, this.threadSafe, this.dbPath, i, this.key, this.version);
            return null;
        } catch (CipherDBException e) {
            this.nativeCipherDBInstance = 0L;
            return new CipherDBError(e.getErrorCode(), e.getMessage());
        } catch (Error unused) {
            this.nativeCipherDBInstance = 0L;
            return new CipherDBError(-100, CipherErrorCode.CIPHERDB_ERR_LINK_MSG);
        }
    }

    public CipherDBError close() {
        try {
            this.cipherDBBridge.close(this.nativeCipherDBInstance);
            this.nativeCipherDBInstance = 0L;
            return null;
        } catch (CipherDBException e) {
            return new CipherDBError(e.getErrorCode(), e.getMessage());
        } catch (Error unused) {
            this.nativeCipherDBInstance = 0L;
            return new CipherDBError(-100, CipherErrorCode.CIPHERDB_ERR_LINK_MSG);
        }
    }

    public int beginTransaction() {
        long j = this.nativeCipherDBInstance;
        if (0 != j) {
            return this.cipherDBBridge.beginTransaction(j, this.threadSafe);
        }
        return -9;
    }

    public int setTransactionSuccessful() {
        long j = this.nativeCipherDBInstance;
        if (0 != j) {
            return this.cipherDBBridge.setTransactionSuccessful(j, this.threadSafe);
        }
        return -9;
    }

    public int endTransaction() {
        long j = this.nativeCipherDBInstance;
        if (0 != j) {
            return this.cipherDBBridge.endTransaction(j, this.threadSafe);
        }
        return -9;
    }

    public int getChangeCount(boolean z) {
        long j = this.nativeCipherDBInstance;
        if (0 != j) {
            return this.cipherDBBridge.getChangeCount(j, z, this.threadSafe);
        }
        return -9;
    }

    public long getStatement(String str) {
        try {
            return this.cipherDBBridge.createStatement(this.nativeCipherDBInstance, this.threadSafe, str);
        } catch (Error unused) {
            this.nativeCipherDBInstance = 0L;
            return 0L;
        }
    }

    public CipherDBUpdateResult execUpdate(String str) {
        return execUpdate(str, null);
    }

    public CipherDBUpdateResult execUpdate(String str, Object[] objArr) {
        boolean z;
        if (0 == this.nativeCipherDBInstance) {
            return new CipherDBUpdateResult(new CipherDBError(-9, CipherErrorCode.CIPHERDB_ERR_CLOSED_MSG));
        }
        long statement = getStatement(str);
        CipherDBError cipherDBErrorBindParam = bindParam(statement, objArr);
        try {
            try {
                if (cipherDBErrorBindParam == null) {
                    try {
                        try {
                            this.cipherDBBridge.execStatement(statement, this.threadSafe);
                        } catch (Error unused) {
                            this.nativeCipherDBInstance = 0L;
                            if (0 != statement) {
                                z = this.threadSafe;
                                CipherDBBridge.closeStatement(statement, z);
                            }
                        }
                        if (0 != statement) {
                            z = this.threadSafe;
                            CipherDBBridge.closeStatement(statement, z);
                        }
                    } catch (CipherDBException e) {
                        CipherDBUpdateResult cipherDBUpdateResult = new CipherDBUpdateResult(new CipherDBError(e.getErrorCode(), e.getMessage()));
                        if (0 != statement) {
                            try {
                                CipherDBBridge.closeStatement(statement, this.threadSafe);
                            } catch (Error unused2) {
                                this.nativeCipherDBInstance = 0L;
                            }
                        }
                        return cipherDBUpdateResult;
                    }
                }
            } catch (Throwable th) {
                if (0 != statement) {
                    try {
                        CipherDBBridge.closeStatement(statement, this.threadSafe);
                    } catch (Error unused3) {
                        this.nativeCipherDBInstance = 0L;
                    }
                }
                throw th;
            }
        } catch (Error unused4) {
            this.nativeCipherDBInstance = 0L;
        }
        return new CipherDBUpdateResult(cipherDBErrorBindParam);
    }

    public CipherDBUpdateResult execBatchUpdate(String str) {
        long j = this.nativeCipherDBInstance;
        if (0 == j) {
            return new CipherDBUpdateResult(new CipherDBError(-9, CipherErrorCode.CIPHERDB_ERR_CLOSED_MSG));
        }
        try {
            this.cipherDBBridge.execBatchUpdate(j, str, this.threadSafe);
        } catch (CipherDBException e) {
            return new CipherDBUpdateResult(new CipherDBError(e.getErrorCode(), e.getMessage()));
        } catch (Error unused) {
            this.nativeCipherDBInstance = 0L;
        }
        return new CipherDBUpdateResult(null);
    }

    private CipherDBError bindParam(long j, Object[] objArr) {
        int i;
        int i2;
        String str;
        try {
            int paramCount = this.cipherDBBridge.getParamCount(j, this.threadSafe);
            CipherDBError cipherDBError = null;
            String str2 = CipherErrorCode.CIPHERDB_ERR_ARGUMENT_MSG;
            int i3 = -2;
            if (objArr == null) {
                if (paramCount == 0) {
                    return null;
                }
                return new CipherDBError(-2, CipherErrorCode.CIPHERDB_ERR_ARGUMENT_MSG);
            }
            if (objArr.length != paramCount) {
                return new CipherDBError(-2, CipherErrorCode.CIPHERDB_ERR_ARGUMENT_MSG);
            }
            int i4 = 0;
            while (i4 < objArr.length) {
                try {
                    Object obj = objArr[i4];
                    if (obj instanceof byte[]) {
                        i = i4;
                        i2 = i3;
                        this.cipherDBBridge.bind(j, this.threadSafe, i4 + 1, (byte[]) obj);
                        str = str2;
                    } else {
                        i = i4;
                        i2 = i3;
                        if ((obj instanceof Float) || (obj instanceof Double)) {
                            str = str2;
                            this.cipherDBBridge.bind(j, this.threadSafe, i + 1, ((Double) obj).doubleValue());
                        } else if (obj instanceof Long) {
                            str = str2;
                            this.cipherDBBridge.bind(j, this.threadSafe, i + 1, ((Long) obj).longValue());
                        } else {
                            str = str2;
                            if ((obj instanceof Integer) || (obj instanceof Short) || (obj instanceof Byte)) {
                                this.cipherDBBridge.bind(j, this.threadSafe, i + 1, ((Integer) obj).intValue());
                            } else if (obj instanceof String) {
                                this.cipherDBBridge.bind(j, this.threadSafe, i + 1, (String) obj);
                            } else if (obj == null) {
                                this.cipherDBBridge.bind(j, this.threadSafe, i + 1);
                            } else {
                                return new CipherDBError(i2, str);
                            }
                        }
                    }
                    i4 = i + 1;
                    i3 = i2;
                    str2 = str;
                    cipherDBError = null;
                } catch (CipherDBException e) {
                    return new CipherDBError(e.getErrorCode(), e.getMessage());
                } catch (Error unused) {
                    this.nativeCipherDBInstance = 0L;
                    return new CipherDBError(-100, CipherErrorCode.CIPHERDB_ERR_LINK_MSG);
                }
            }
            return cipherDBError;
        } catch (Error unused2) {
            this.nativeCipherDBInstance = 0L;
            return new CipherDBError(-100, CipherErrorCode.CIPHERDB_ERR_LINK_MSG);
        }
    }

    public CipherDBQueryResult execQuery(String str) {
        return execQuery(str, null);
    }

    public CipherDBQueryResult execQuery(String str, Object[] objArr) {
        if (0 == this.nativeCipherDBInstance) {
            return new CipherDBQueryResult(new CipherDBError(-3, CipherErrorCode.CIPHERDB_ERR_HANDLE_MSG), null);
        }
        long statement = getStatement(str);
        CipherDBError cipherDBErrorBindParam = bindParam(statement, objArr);
        if (cipherDBErrorBindParam != null) {
            return new CipherDBQueryResult(cipherDBErrorBindParam, null);
        }
        try {
            return new CipherDBQueryResult(null, new CipherResultSet(statement));
        } catch (CipherDBException e) {
            return new CipherDBQueryResult(new CipherDBError(e.getErrorCode(), e.getMessage()), null);
        }
    }

    public String getErrorMsg(int i) {
        try {
            return CipherDBBridge.getErrorMsg(i);
        } catch (Error unused) {
            this.nativeCipherDBInstance = 0L;
            return "";
        }
    }
}
