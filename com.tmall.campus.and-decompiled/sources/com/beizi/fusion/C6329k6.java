package com.beizi.fusion;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Log;
import com.beizi.fusion.model.EventItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.k6 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6329k6 {

    /* JADX INFO: renamed from: b */
    private static volatile C6329k6 f24835b;

    /* JADX INFO: renamed from: a */
    private C6804z1 f24836a;

    private C6329k6(Context context) {
        this.f24836a = C6804z1.m26238a(context);
    }

    /* JADX INFO: renamed from: a */
    public static C6329k6 m22543a(Context context) {
        if (f24835b == null) {
            synchronized (C6329k6.class) {
                try {
                    if (f24835b == null) {
                        f24835b = new C6329k6(context);
                    }
                } finally {
                }
            }
        }
        return f24835b;
    }

    /* JADX INFO: renamed from: b */
    private synchronized void m22546b(String str) {
        SQLiteDatabase writableDatabase = this.f24836a.getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            try {
                String str2 = "create table " + str + "(id integer primary key autoincrement,event_code nvarchar,channel nvarchar,space_id nvarchar,timestamp nvarchar)";
                AbstractC6396mh.m23008a("DaoManager", "sql createTable tableName = " + str2);
                writableDatabase.execSQL(str2);
                writableDatabase.setTransactionSuccessful();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    private synchronized int m22547d(String str) {
        Cursor cursorQuery = this.f24836a.getWritableDatabase().query(str, null, null, null, null, null, null);
        if (cursorQuery == null) {
            return 0;
        }
        int count = cursorQuery.getCount();
        cursorQuery.close();
        return count;
    }

    /* JADX INFO: renamed from: e */
    private synchronized boolean m22548e(String str) {
        boolean z = false;
        if (str == null) {
            return false;
        }
        Cursor cursorQuery = null;
        try {
            cursorQuery = this.f24836a.getWritableDatabase().query("Sqlite_master", new String[]{"count('*') as c"}, "type=? and name =?", new String[]{"table", str.trim()}, null, null, null);
            if (cursorQuery.moveToNext()) {
                int i = cursorQuery.getInt(0);
                Log.e("DaoManager", "DaoManager count:" + i);
                if (i > 0) {
                    z = true;
                }
            }
            cursorQuery.close();
            return z;
        } catch (Exception unused) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return false;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized List m22551c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String str2 = "T_" + str;
        m22545a(str2);
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = this.f24836a.getWritableDatabase().query(str2, null, null, null, null, null, null);
        if (cursorQuery == null || cursorQuery.getCount() <= 0) {
            return arrayList;
        }
        cursorQuery.moveToFirst();
        do {
            try {
                arrayList.add(m22544a(cursorQuery));
            } finally {
                cursorQuery.close();
            }
        } while (cursorQuery.moveToNext());
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private EventItem m22544a(Cursor cursor) {
        EventItem eventItem = new EventItem();
        eventItem.setCode(cursor.getString(cursor.getColumnIndex("event_code")));
        eventItem.setChannel(cursor.getString(cursor.getColumnIndex("channel")));
        eventItem.setSpaceId(cursor.getString(cursor.getColumnIndex("space_id")));
        eventItem.setTimeStamp(cursor.getString(cursor.getColumnIndex("timestamp")));
        return eventItem;
    }

    /* JADX INFO: renamed from: a */
    private ContentValues m22542a(EventItem eventItem) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("event_code", eventItem.getCode());
        contentValues.put("channel", eventItem.getChannel());
        contentValues.put("space_id", eventItem.getSpaceId());
        contentValues.put("timestamp", eventItem.getTimeStamp());
        return contentValues;
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m22545a(String str) {
        boolean zM22548e = m22548e(str);
        AbstractC6396mh.m23008a("DaoManager", "sql table is exist == " + zM22548e);
        if (zM22548e) {
            return;
        }
        m22546b(str);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m22550a(String str, EventItem eventItem) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String str2 = "T_" + str;
        m22545a(str2);
        int iM22547d = m22547d(str2);
        long jInsert = this.f24836a.getWritableDatabase().insert(str2, null, m22542a(eventItem));
        StringBuilder sb = new StringBuilder();
        sb.append("insert before size == ");
        sb.append(iM22547d);
        sb.append(", insert data success = ");
        sb.append(jInsert != -1);
        AbstractC6396mh.m23008a("DaoManager", sb.toString());
        m22549a(str2, Math.max(86400000L, AbstractC6359l8.m22702a(str) * 2));
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m22549a(String str, long j) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            int iM22547d = m22547d(str);
            if (iM22547d > 0 && j > 0 && jCurrentTimeMillis > 0) {
                int iDelete = this.f24836a.getWritableDatabase().delete(str, "timestamp<=?", new String[]{String.valueOf(jCurrentTimeMillis)});
                StringBuilder sb = new StringBuilder();
                sb.append("start first delete data success = ");
                sb.append(iDelete > 0);
                sb.append(", intervalTime = ");
                sb.append(j);
                AbstractC6396mh.m23008a("DaoManager", sb.toString());
            }
            if (iM22547d >= 1000) {
                this.f24836a.getWritableDatabase().execSQL("delete from " + str + " where rowid in(select rowid from " + str + " order by id limit 200)");
                AbstractC6396mh.m23008a("DaoManager", "start second delete data");
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
