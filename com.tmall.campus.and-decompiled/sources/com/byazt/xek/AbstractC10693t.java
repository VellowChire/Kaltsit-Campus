package com.byazt.xek;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.C9158vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.byazt.xek.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 14, 15})
public abstract class AbstractC10693t extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a */
    public final String f48992a;

    /* JADX INFO: renamed from: vf */
    public final Context f48993vf;

    /* JADX INFO: renamed from: vf */
    public void mo52501vf(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    /* JADX INFO: renamed from: vf */
    public void mo52502vf(SQLiteDatabase sQLiteDatabase, Context context) {
    }

    public AbstractC10693t(Context context, String str, int i) {
        super(new C9158vf(context), str, (SQLiteDatabase.CursorFactory) null, i);
        this.f48992a = "CSJSQLiteOpenHelper";
        this.f48993vf = context;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            mo52502vf(sQLiteDatabase, this.f48993vf);
        } catch (Throwable th) {
            C8826qa.m41125dt("CSJSQLiteOpenHelper", th.getMessage());
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i > i2) {
            try {
                m52504vf(sQLiteDatabase);
            } catch (Throwable th) {
                C8826qa.m41125dt("CSJSQLiteOpenHelper", th.getMessage());
                return;
            }
        }
        mo52502vf(sQLiteDatabase, this.f48993vf);
        mo52501vf(sQLiteDatabase, i, i2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i > i2) {
            m52504vf(sQLiteDatabase);
            mo52502vf(sQLiteDatabase, this.f48993vf);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m52504vf(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayListM52503a = m52503a(sQLiteDatabase);
        if (arrayListM52503a == null || arrayListM52503a.size() <= 0) {
            return;
        }
        Iterator<String> it = arrayListM52503a.iterator();
        while (it.hasNext()) {
            sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it.next()));
        }
    }

    /* JADX INFO: renamed from: a */
    private ArrayList<String> m52503a(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type='table' order by name", null);
            if (cursorRawQuery != null) {
                while (cursorRawQuery.moveToNext()) {
                    String string = cursorRawQuery.getString(0);
                    if (!TextUtils.equals(string, "android_metadata") && !TextUtils.equals(string, "sqlite_sequence")) {
                        arrayList.add(string);
                    }
                }
                cursorRawQuery.close();
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }
}
