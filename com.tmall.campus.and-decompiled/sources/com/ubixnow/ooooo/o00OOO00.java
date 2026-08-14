package com.ubixnow.ooooo;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import org.android.agoo.common.AgooConstants;
import p1609qm.p1610qm.p1611qm.C25842a;

/* JADX INFO: compiled from: SpDao.java */
/* JADX INFO: loaded from: classes8.dex */
public class o00OOO00 extends o00OO0OO<o00OOO0> {
    public static final String OooO0O0 = "SpDao";
    private static final String OooO0OO = "spinfo";

    public o00OOO00(Context context) {
        super(context);
    }

    public static void OooO00o(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("create table spinfo(_id integer primary key autoincrement, keys text,body text)");
    }

    public static void OooO0O0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("drop table if exists spinfo");
    }

    public void OooO00o(o00OOO0 o00ooo0) {
        SQLiteDatabase sQLiteDatabaseOooO0OO = OooO0OO();
        Cursor cursorRawQuery = sQLiteDatabaseOooO0OO.rawQuery("select * from spinfo where keys = ?", new String[]{o00ooo0.OooO00o});
        if (cursorRawQuery == null || cursorRawQuery.getCount() <= 0) {
            sQLiteDatabaseOooO0OO.execSQL("insert into spinfo(keys,body) values(?,?)", new Object[]{o00ooo0.OooO00o, o00ooo0.OooO0O0});
            oO00o00O.OooO00o(OooO0O0, "insert");
        } else {
            String str = o00ooo0.OooO00o;
            sQLiteDatabaseOooO0OO.execSQL("update spinfo set  keys=?,body=? where keys = ? ", new Object[]{str, o00ooo0.OooO0O0, str});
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

    public void OooO00o(String... strArr) {
        SQLiteDatabase sQLiteDatabaseOooO0OO = OooO0OO();
        if (sQLiteDatabaseOooO0OO != null) {
            for (String str : strArr) {
                sQLiteDatabaseOooO0OO.delete(OooO0OO, "keys LIKE ?", new String[]{"%" + str + "%"});
            }
        }
    }

    public String OooO00o(String str) {
        Cursor cursorRawQuery = OooO0O0().rawQuery("select * from spinfo where keys = ?", new String[]{str});
        o00OOO0 o00ooo0 = new o00OOO0();
        while (cursorRawQuery.moveToNext()) {
            o00ooo0.OooO00o = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("keys"));
            o00ooo0.OooO0O0 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(AgooConstants.MESSAGE_BODY));
        }
        cursorRawQuery.close();
        return o00ooo0.OooO0O0;
    }
}
