package com.taobao.accs.statistics;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.kwad.sdk.collector.AppStatusRules;
import com.taobao.accs.common.Constants;
import com.taobao.accs.p1451ut.monitor.TrafficsMonitor;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes6.dex */
public class DBHelper extends SQLiteOpenHelper {
    private static final int MAX_DB_COUNT = 4000;
    private static final int MAX_SQL_NUM = 5;
    private static final String TAG = "DBHelper";
    private static final Lock lock = new ReentrantLock();
    private static volatile DBHelper sInstance;
    LinkedList<SQLObject> cachedSql;
    public int curLogsCount;
    private Context mContext;

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getWritableDatabase() {
        if (AdapterUtilityImpl.checkIsWritable(super.getWritableDatabase().getPath(), AppStatusRules.UploadConfig.DEFAULT_FILE_MAX_SIZE)) {
            return super.getWritableDatabase();
        }
        return null;
    }

    public static DBHelper getInstance(Context context) {
        if (sInstance == null) {
            synchronized (DBHelper.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new DBHelper(context, Constants.DB_NAME, null, 3);
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private DBHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, str, cursorFactory, i);
        this.curLogsCount = 0;
        this.cachedSql = new LinkedList<>();
        this.mContext = context;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            Lock lock2 = lock;
            if (lock2.tryLock()) {
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS traffic(_id INTEGER PRIMARY KEY AUTOINCREMENT, date TEXT, host TEXT,serviceid TEXT, bid TEXT, isbackground TEXT, size TEXT)");
            }
            lock2.unlock();
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i < i2) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS service");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS network");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS ping");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS msg");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS ack");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS election");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS bindApp");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS bindUser");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS traffic");
            onCreate(sQLiteDatabase);
        }
    }

    public void onTraffics(String str, String str2, String str3, boolean z, long j, String str4) {
        if (!checkTrafficsExist(str, str2, str3, z, j, str4)) {
            execSQL("INSERT INTO traffic VALUES(null,?,?,?,?,?,?)", new Object[]{str4, str, str2, str3, String.valueOf(z), Long.valueOf(j)}, true);
        } else {
            execSQL("UPDATE traffic SET size=? WHERE date=? AND host=? AND bid=? AND isbackground=?", new Object[]{Long.valueOf(j), str4, str, str3, String.valueOf(z)}, true);
        }
    }

    private synchronized boolean checkTrafficsExist(String str, String str2, String str3, boolean z, long j, String str4) {
        SQLiteDatabase writableDatabase;
        Cursor cursorQuery = null;
        try {
            try {
                writableDatabase = getWritableDatabase();
            } catch (Exception e) {
                ALog.m78460w(TAG, e.toString(), new Object[0]);
                if (cursorQuery != null) {
                }
            }
            if (writableDatabase == null) {
                return false;
            }
            cursorQuery = writableDatabase.query("traffic", new String[]{"_id", MUSConstants.DATE, "host", "serviceid", C4875g.f14994i, "isbackground", "size"}, "date=? AND host=? AND bid=? AND isbackground=?", new String[]{str4, str, str3, String.valueOf(z)}, null, null, null, String.valueOf(100));
            if (cursorQuery != null) {
                if (cursorQuery.getCount() > 0) {
                    cursorQuery.close();
                    return true;
                }
            }
            return false;
            return false;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    public void clearTraffics() {
        execSQL("DELETE FROM traffic", null, true);
    }

    public List<TrafficsMonitor.TrafficInfo> getTraffics(boolean z) {
        SQLiteDatabase writableDatabase;
        int i;
        int i2;
        int i3;
        Cursor cursorQuery;
        Cursor cursor;
        synchronized (this) {
            ArrayList arrayList = new ArrayList();
            Cursor cursor2 = null;
            try {
                try {
                    writableDatabase = getWritableDatabase();
                } catch (Exception e) {
                    e = e;
                }
                if (writableDatabase == null) {
                    return null;
                }
                try {
                    if (z) {
                        i = 1;
                        i2 = 2;
                        i3 = 3;
                        cursorQuery = writableDatabase.query("traffic", new String[]{"_id", MUSConstants.DATE, "host", "serviceid", C4875g.f14994i, "isbackground", "size"}, "date=?", new String[]{UtilityImpl.formatDay(System.currentTimeMillis())}, null, null, null, String.valueOf(100));
                    } else {
                        i = 1;
                        i2 = 2;
                        i3 = 3;
                        cursorQuery = writableDatabase.query("traffic", new String[]{"_id", MUSConstants.DATE, "host", "serviceid", C4875g.f14994i, "isbackground", "size"}, null, null, null, null, null, String.valueOf(100));
                    }
                    cursor = cursorQuery;
                } catch (Exception e2) {
                    e = e2;
                    cursor2 = null;
                } catch (Throwable th) {
                    th = th;
                    cursor2 = null;
                }
                if (cursor == null) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
                try {
                    if (cursor.moveToFirst()) {
                        do {
                            String string = cursor.getString(i);
                            String string2 = cursor.getString(i2);
                            String string3 = cursor.getString(i3);
                            String string4 = cursor.getString(4);
                            boolean zBooleanValue = Boolean.valueOf(cursor.getString(5)).booleanValue();
                            long j = cursor.getLong(6);
                            if (string4 != null && j > 0) {
                                arrayList.add(new TrafficsMonitor.TrafficInfo(string, string4, string3, zBooleanValue, string2, j));
                            }
                        } while (cursor.moveToNext());
                    }
                    cursor.close();
                } catch (Exception e3) {
                    e = e3;
                    cursor2 = cursor;
                    ALog.m78460w(TAG, e.toString(), new Object[0]);
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
                return arrayList;
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        com.taobao.accs.utl.ALog.m78454d(com.taobao.accs.statistics.DBHelper.TAG, "db is full!", new java.lang.Object[0]);
        onUpgrade(r5, 0, 1);
        r4.curLogsCount = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized void execSQL(String str, Object[] objArr, boolean z) {
        try {
            try {
                this.cachedSql.add(new SQLObject(str, objArr));
                if (this.cachedSql.size() > 5 || z) {
                    SQLiteDatabase writableDatabase = getWritableDatabase();
                    if (writableDatabase == null) {
                        return;
                    }
                    while (true) {
                        try {
                            if (this.cachedSql.size() <= 0) {
                                break;
                            }
                            SQLObject sQLObjectRemoveFirst = this.cachedSql.removeFirst();
                            Object[] objArr2 = sQLObjectRemoveFirst.args;
                            if (objArr2 != null) {
                                writableDatabase.execSQL(sQLObjectRemoveFirst.sql, objArr2);
                            } else {
                                writableDatabase.execSQL(sQLObjectRemoveFirst.sql);
                            }
                            if (sQLObjectRemoveFirst.sql.contains("INSERT")) {
                                int i = this.curLogsCount + 1;
                                this.curLogsCount = i;
                                if (i > 4000) {
                                    break;
                                }
                            }
                        } catch (Throwable th) {
                            writableDatabase.close();
                            throw th;
                        }
                    }
                    writableDatabase.close();
                }
            } catch (Exception e) {
                ALog.m78454d(TAG, e.toString(), new Object[0]);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public class SQLObject {
        Object[] args;
        String sql;

        private SQLObject(String str, Object[] objArr) {
            this.sql = str;
            this.args = objArr;
        }
    }
}
