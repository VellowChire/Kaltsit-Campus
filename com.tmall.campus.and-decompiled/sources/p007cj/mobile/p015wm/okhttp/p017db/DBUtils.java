package p007cj.mobile.p015wm.okhttp.p017db;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import p007cj.mobile.p015wm.dexc;

/* JADX INFO: loaded from: classes.dex */
public class DBUtils {
    public static boolean isFieldExists(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        boolean z = false;
        if (str == null || sQLiteDatabase == null || str2 == null || !sQLiteDatabase.isOpen()) {
            return false;
        }
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery(dexc.dexa("TFMFDU!+!GSPN!") + str + dexc.dexa("!MJNJU!1"), null);
            if (cursorRawQuery != null) {
                if (cursorRawQuery.getColumnIndex(str2) != -1) {
                    z = true;
                }
            }
            return z;
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return false;
            } finally {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            }
        }
    }

    public static boolean isNeedUpgradeTable(SQLiteDatabase sQLiteDatabase, TableEntity tableEntity) {
        if (!isTableExists(sQLiteDatabase, tableEntity.tableName)) {
            return true;
        }
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery(dexc.dexa("tfmfdu!+!gspn!") + tableEntity.tableName, null);
        if (cursorRawQuery == null) {
            return false;
        }
        try {
            int columnCount = tableEntity.getColumnCount();
            if (columnCount != cursorRawQuery.getColumnCount()) {
                return true;
            }
            for (int i = 0; i < columnCount; i++) {
                if (tableEntity.getColumnIndex(cursorRawQuery.getColumnName(i)) == -1) {
                    return true;
                }
            }
            return false;
        } finally {
            cursorRawQuery.close();
        }
    }

    public static boolean isTableExists(SQLiteDatabase sQLiteDatabase, String str) {
        int i;
        if (str == null || sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            return false;
        }
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery(dexc.dexa("TFMFDU!DPVOU)+*!GSPN!trmjuf`nbtufs!XIFSF!uzqf!>!@!BOE!obnf!>!@"), new String[]{dexc.dexa("ubcmf"), str});
            if (!cursorRawQuery.moveToFirst()) {
                cursorRawQuery.close();
                return false;
            }
            i = cursorRawQuery.getInt(0);
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                if (cursorRawQuery == null) {
                    return false;
                }
                i = 0;
            } catch (Throwable th2) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th2;
            }
        }
        cursorRawQuery.close();
        return i > 0;
    }
}
