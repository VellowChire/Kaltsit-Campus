package com.ubixnow.ooooo;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import org.android.agoo.common.AgooConstants;
import p1609qm.p1610qm.p1611qm.C25842a;

/* JADX INFO: compiled from: StrategyDao.java */
/* JADX INFO: loaded from: classes8.dex */
public class o00OOO0O extends o00OO0OO<o0o0Oo> {
    public static final String OooO0O0 = "StrategyDB";
    private static final String OooO0OO = "strategyinfo";

    public o00OOO0O(Context context) {
        super(context);
    }

    public static void OooO00o(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("create table strategyinfo(_id integer primary key autoincrement, slotid text,body text)");
    }

    public static void OooO0O0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("drop table if exists strategyinfo");
    }

    public void OooO00o(o0o0Oo o0o0oo) {
        SQLiteDatabase sQLiteDatabaseOooO0OO = OooO0OO();
        Cursor cursorRawQuery = sQLiteDatabaseOooO0OO.rawQuery("select * from strategyinfo where slotid = ?", new String[]{o0o0oo.OooO00o});
        if (cursorRawQuery == null || cursorRawQuery.getCount() <= 0) {
            sQLiteDatabaseOooO0OO.execSQL("insert into strategyinfo(slotid,body) values(?,?)", new Object[]{o0o0oo.OooO00o, o0o0oo.OooO0O0});
            oO00o00O.OooO00o(OooO0O0, "insert");
        } else {
            String str = o0o0oo.OooO00o;
            sQLiteDatabaseOooO0OO.execSQL("update strategyinfo set  slotid=?,body=? where slotid = ? ", new Object[]{str, o0o0oo.OooO0O0, str});
            oO00o00O.OooO00o(OooO0O0, C25842a.f78984d);
        }
        if (cursorRawQuery != null) {
            try {
                cursorRawQuery.close();
            } catch (Exception e) {
                oO00o00O.OooO00o(OooO0O0, e.toString());
            }
        }
    }

    public String OooO00o(String str) {
        Cursor cursorRawQuery = OooO0O0().rawQuery("select * from strategyinfo where slotid = ?", new String[]{str});
        o0o0Oo o0o0oo = new o0o0Oo();
        while (cursorRawQuery.moveToNext()) {
            o0o0oo.OooO00o = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("slotid"));
            o0o0oo.OooO0O0 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(AgooConstants.MESSAGE_BODY));
        }
        cursorRawQuery.close();
        return o0o0oo.OooO0O0;
    }
}
