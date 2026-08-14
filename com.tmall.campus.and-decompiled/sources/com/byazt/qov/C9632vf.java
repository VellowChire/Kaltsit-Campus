package com.byazt.qov;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.byazt.p325di.C7516w;
import com.byazt.p376ft.InterfaceC7881w;
import com.byazt.p545nl.C9158vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p700uj.C10221dt;
import com.byazt.p700uj.C10223mj;
import com.byazt.p700uj.C10225vf;
import com.byazt.p700uj.C10226w;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.byazt.qov.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2493, 16})
public class C9632vf extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a */
    public InterfaceC7881w f43269a;

    /* JADX INFO: renamed from: vf */
    public final Context f43270vf;

    public C9632vf(Context context, InterfaceC7881w interfaceC7881w) {
        super(new C9158vf(context), "ttadlog.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.f43270vf = context;
        this.f43269a = interfaceC7881w;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            m46132vf(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m46132vf(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(C10226w.m49917dt(this.f43269a.mo34837a()));
        sQLiteDatabase.execSQL(C10221dt.m49899a(this.f43269a.mo34842vf()));
        sQLiteDatabase.execSQL(C10223mj.m49903dt(this.f43269a.mo34838dt()));
        sQLiteDatabase.execSQL(C10225vf.m49915a(this.f43269a.mo34839i()));
        sQLiteDatabase.execSQL(C7516w.m32145a());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        try {
            if (i > i2) {
                m46130a(sQLiteDatabase);
                m46132vf(sQLiteDatabase);
            } else {
                m46132vf(sQLiteDatabase);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m46130a(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayListM46131t = m46131t(sQLiteDatabase);
        if (arrayListM46131t == null || arrayListM46131t.size() <= 0) {
            return;
        }
        Iterator<String> it = arrayListM46131t.iterator();
        while (it.hasNext()) {
            sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it.next()));
        }
    }

    /* JADX INFO: renamed from: t */
    private ArrayList<String> m46131t(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type='table' order by name", null);
            if (cursorRawQuery != null) {
                while (cursorRawQuery.moveToNext()) {
                    String string = cursorRawQuery.getString(0);
                    if (!string.equals("android_metadata") && !string.equals("sqlite_sequence")) {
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
