package com.kuaishou.weapon.p887p0;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.t */
/* JADX INFO: loaded from: classes5.dex */
public class C13009t {

    /* JADX INFO: renamed from: E */
    private static C13009t f54739E = null;

    /* JADX INFO: renamed from: a */
    public static final String f54740a = "k";

    /* JADX INFO: renamed from: b */
    public static final String f54741b = "p";

    /* JADX INFO: renamed from: c */
    public static final String f54742c = "v";

    /* JADX INFO: renamed from: d */
    public static final String f54743d = "l";

    /* JADX INFO: renamed from: e */
    public static final String f54744e = "i";

    /* JADX INFO: renamed from: f */
    public static final String f54745f = "a";

    /* JADX INFO: renamed from: g */
    public static final String f54746g = "s";

    /* JADX INFO: renamed from: h */
    public static final String f54747h = "n";

    /* JADX INFO: renamed from: i */
    public static final String f54748i = "u";

    /* JADX INFO: renamed from: j */
    public static final String f54749j = "c";

    /* JADX INFO: renamed from: k */
    public static final String f54750k = "r";

    /* JADX INFO: renamed from: l */
    public static final String f54751l = "b";

    /* JADX INFO: renamed from: m */
    public static final String f54752m = "m";

    /* JADX INFO: renamed from: n */
    public static final String f54753n = "el";

    /* JADX INFO: renamed from: o */
    public static final String f54754o = "ail";

    /* JADX INFO: renamed from: p */
    public static final String f54755p = "aps";

    /* JADX INFO: renamed from: q */
    public static final String f54756q = "dp";

    /* JADX INFO: renamed from: r */
    public static final String f54757r = "pcn";

    /* JADX INFO: renamed from: s */
    public static final String f54758s = "pst";

    /* JADX INFO: renamed from: t */
    public static final String f54759t = "d";

    /* JADX INFO: renamed from: u */
    public static final String f54760u = "at";

    /* JADX INFO: renamed from: v */
    public static final String f54761v = "dm";

    /* JADX INFO: renamed from: w */
    public static final String f54762w = "rm";

    /* JADX INFO: renamed from: x */
    public static final String f54763x = "pc";

    /* JADX INFO: renamed from: y */
    public static final String f54764y = "cbl";

    /* JADX INFO: renamed from: B */
    private a f54766B;

    /* JADX INFO: renamed from: C */
    private SQLiteDatabase f54767C;

    /* JADX INFO: renamed from: D */
    private Context f54768D;

    /* JADX INFO: renamed from: z */
    private int f54769z = 1;

    /* JADX INFO: renamed from: A */
    private String f54765A = "create table wp(k INTEGER PRIMARY KEY ON CONFLICT ABORT,p TEXT UNIQUE ON CONFLICT ABORT,v TEXT,n INTEGER,s INTEGER,i INTEGER,u INTEGER,el INTEGER,c INTEGER,r INTEGER,aps INTEGER,dp TEXT,pcn TEXT,b TEXT,m TEXT,ail BLOB,pst INTEGER,d INTEGER,at INTEGER,dm TEXT,rm INTEGER,l TEXT,pc INTEGER DEFAULT -1,a TEXT,cbl INTEGER)";

    /* JADX INFO: renamed from: com.kuaishou.weapon.p0.t$a */
    public class a extends SQLiteOpenHelper {
        public a(Context context) {
            super(context, C12930bg.f54276p, (SQLiteDatabase.CursorFactory) null, C13009t.this.f54769z);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                sQLiteDatabase.execSQL(C13009t.this.f54765A);
            } catch (Throwable unused) {
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            if (i >= 3 || i2 < 3) {
                return;
            }
            try {
                sQLiteDatabase.beginTransaction();
                try {
                    sQLiteDatabase.execSQL("ALTER TABLE wp ADD COLUMN pc INTEGER  DEFAULT -1");
                    sQLiteDatabase.setTransactionSuccessful();
                } catch (Throwable unused) {
                }
                sQLiteDatabase.endTransaction();
            } catch (Throwable unused2) {
            }
        }
    }

    private C13009t(Context context) {
        this.f54768D = context.getApplicationContext();
        this.f54766B = new a(context.getApplicationContext());
        try {
            if (context.getFilesDir().getParentFile().exists()) {
                this.f54767C = this.f54766B.getWritableDatabase();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C13009t m58713a(Context context) {
        try {
            if (f54739E == null) {
                f54739E = new C13009t(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f54739E;
    }

    /* JADX INFO: renamed from: a */
    public long m58716a(C13008s c13008s) {
        long jInsert = 0;
        if (c13008s == null) {
            return 0L;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("n", Integer.valueOf(c13008s.f54715b));
        contentValues.put(f54755p, Integer.valueOf(c13008s.f54729p));
        contentValues.put("p", c13008s.f54716c);
        contentValues.put("a", c13008s.f54718e);
        contentValues.put("l", c13008s.f54721h);
        contentValues.put("v", c13008s.f54717d);
        contentValues.put(f54756q, c13008s.f54727n);
        contentValues.put("a", c13008s.f54718e);
        contentValues.put(f54757r, c13008s.f54728o);
        contentValues.put(f54758s, Long.valueOf(c13008s.f54732s));
        contentValues.put(f54762w, Integer.valueOf(c13008s.f54736w));
        contentValues.put("at", Integer.valueOf(c13008s.f54730q));
        contentValues.put(f54763x, Integer.valueOf(c13008s.f54737x));
        contentValues.put(f54764y, Integer.valueOf(c13008s.f54738y ? 1 : 0));
        if (!TextUtils.isEmpty(c13008s.f54723j)) {
            contentValues.put(f54761v, c13008s.f54723j);
        }
        try {
            if (m58723b(c13008s.f54714a)) {
                jInsert = this.f54767C.update(C12930bg.f54277q, contentValues, "k=" + c13008s.f54714a, null);
            } else {
                contentValues.put(f54740a, Integer.valueOf(c13008s.f54714a));
                jInsert = this.f54767C.insert(C12930bg.f54277q, null, contentValues);
            }
        } catch (Throwable unused) {
        }
        return jInsert;
    }

    /* JADX INFO: renamed from: a */
    public List<C13008s> m58718a() {
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        try {
            cursorQuery = this.f54767C.query(C12930bg.f54277q, null, null, null, null, null, null);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    try {
                        C13008s c13008s = new C13008s();
                        c13008s.f54714a = cursorQuery.getInt(cursorQuery.getColumnIndex(f54740a));
                        c13008s.f54716c = cursorQuery.getString(cursorQuery.getColumnIndex("p"));
                        c13008s.f54718e = cursorQuery.getString(cursorQuery.getColumnIndex("a"));
                        c13008s.f54721h = cursorQuery.getString(cursorQuery.getColumnIndex("l"));
                        c13008s.f54717d = cursorQuery.getString(cursorQuery.getColumnIndex("v"));
                        c13008s.f54732s = cursorQuery.getLong(cursorQuery.getColumnIndex(f54758s));
                        c13008s.f54733t = cursorQuery.getInt(cursorQuery.getColumnIndex("d"));
                        c13008s.f54736w = cursorQuery.getInt(cursorQuery.getColumnIndex(f54762w));
                        c13008s.f54737x = cursorQuery.getInt(cursorQuery.getColumnIndex(f54763x));
                        boolean z = true;
                        if (cursorQuery.getInt(cursorQuery.getColumnIndex(f54764y)) != 1) {
                            z = false;
                        }
                        c13008s.f54738y = z;
                        arrayList.add(c13008s);
                    } catch (Throwable unused) {
                        if (cursorQuery != null && !cursorQuery.isClosed()) {
                        }
                        return arrayList;
                    }
                }
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        if (cursorQuery != null && !cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public C13008s m58717a(int i) {
        C13008s c13008s;
        Cursor cursor = null;
        c13008s = null;
        C13008s c13008s2 = null;
        try {
            Cursor cursorQuery = this.f54767C.query(C12930bg.f54277q, null, "k=" + i, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        c13008s = new C13008s();
                        try {
                            c13008s.f54714a = i;
                            c13008s.f54715b = cursorQuery.getInt(cursorQuery.getColumnIndex("n"));
                            c13008s.f54716c = cursorQuery.getString(cursorQuery.getColumnIndex("p"));
                            c13008s.f54718e = cursorQuery.getString(cursorQuery.getColumnIndex("a"));
                            c13008s.f54721h = cursorQuery.getString(cursorQuery.getColumnIndex("l"));
                            c13008s.f54717d = cursorQuery.getString(cursorQuery.getColumnIndex("v"));
                            c13008s.f54727n = cursorQuery.getString(cursorQuery.getColumnIndex(f54756q));
                            c13008s.f54729p = cursorQuery.getInt(cursorQuery.getColumnIndex(f54755p));
                            c13008s.f54728o = cursorQuery.getString(cursorQuery.getColumnIndex(f54757r));
                            c13008s.f54730q = cursorQuery.getInt(cursorQuery.getColumnIndex("at"));
                            c13008s.f54732s = cursorQuery.getLong(cursorQuery.getColumnIndex(f54758s));
                            c13008s.f54733t = cursorQuery.getInt(cursorQuery.getColumnIndex("d"));
                            c13008s.f54736w = cursorQuery.getInt(cursorQuery.getColumnIndex(f54762w));
                            c13008s.f54723j = cursorQuery.getString(cursorQuery.getColumnIndex(f54761v));
                            c13008s.f54737x = cursorQuery.getInt(cursorQuery.getColumnIndex(f54763x));
                            boolean z = true;
                            if (cursorQuery.getInt(cursorQuery.getColumnIndex(f54764y)) != 1) {
                                z = false;
                            }
                            c13008s.f54738y = z;
                            c13008s2 = c13008s;
                        } catch (Throwable unused) {
                            cursor = cursorQuery;
                            if (cursor != null && !cursor.isClosed()) {
                                cursor.close();
                            }
                            return c13008s;
                        }
                    }
                } catch (Throwable unused2) {
                    c13008s = null;
                }
            }
            if (cursorQuery == null || cursorQuery.isClosed()) {
                return c13008s2;
            }
            cursorQuery.close();
            return c13008s2;
        } catch (Throwable unused3) {
            c13008s = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m58723b(int i) {
        Cursor cursorQuery;
        boolean z = false;
        try {
            cursorQuery = this.f54767C.query(C12930bg.f54277q, new String[]{"p"}, "k=" + i, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        z = true;
                    }
                } catch (Throwable unused) {
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                    }
                    return z;
                }
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        if (cursorQuery != null && !cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return z;
    }

    /* JADX INFO: renamed from: c */
    public int m58724c(int i) {
        Cursor cursorQuery;
        int i2 = 0;
        try {
            cursorQuery = this.f54767C.query(C12930bg.f54277q, new String[]{"n"}, "k=" + i, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("n"));
                    }
                } catch (Throwable unused) {
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                    }
                    return i2;
                }
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        if (cursorQuery != null && !cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return i2;
    }

    /* JADX INFO: renamed from: a */
    public void m58719a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.f54767C.delete(C12930bg.f54277q, "p=?", new String[]{str});
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public void m58721b() {
        ArrayList<C13008s> arrayList = new ArrayList();
        for (C13008s c13008s : m58718a()) {
            if (!C12989dl.m58543a(c13008s.f54718e)) {
                arrayList.add(c13008s);
            }
        }
        try {
            C13007r c13007rM58700a = C13007r.m58700a();
            for (C13008s c13008s2 : arrayList) {
                if (c13007rM58700a != null) {
                    c13007rM58700a.m58707a(c13008s2.f54718e);
                }
                this.f54767C.delete(C12930bg.f54277q, "k=" + c13008s2.f54714a, null);
                List<Integer> list = C13007r.f54706b;
                if (list != null && !list.contains(Integer.valueOf(c13008s2.f54714a))) {
                    C12989dl.m58547c(this.f54768D.getFilesDir().getCanonicalPath() + C12930bg.f54270j + c13008s2.f54714a);
                }
                if (c13007rM58700a.m58708b() != null && c13007rM58700a.m58708b().get(c13008s2.f54716c) != null) {
                    C12989dl.m58547c(this.f54768D.getFileStreamPath(c13008s2.f54716c).getAbsolutePath());
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m58728d(int i) {
        Cursor cursorQuery;
        boolean z = false;
        try {
            cursorQuery = this.f54767C.query(C12930bg.f54277q, new String[]{"s"}, "k=" + i, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        if (cursorQuery.getInt(cursorQuery.getColumnIndex("s")) == 1) {
                            z = true;
                        }
                    }
                } catch (Throwable unused) {
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                    }
                    return z;
                }
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        if (cursorQuery != null && !cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return z;
    }

    /* JADX INFO: renamed from: a */
    public int m58715a(int i, int i2) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(f54748i, Integer.valueOf(i2));
            return this.f54767C.update(C12930bg.f54277q, contentValues, "k=" + i, null);
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m58722b(int i, int i2) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("n", Integer.valueOf(i2));
            this.f54767C.update(C12930bg.f54277q, contentValues, "k=" + i, null);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public void m58725c() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("n", (Integer) 0);
        try {
            this.f54767C.update(C12930bg.f54277q, contentValues, "n=-1", null);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    public void m58727d() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(f54748i, (Integer) 0);
        try {
            this.f54767C.update(C12930bg.f54277q, contentValues, "u=1", null);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public void m58726c(int i, int i2) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(f54763x, Integer.valueOf(i2));
            this.f54767C.update(C12930bg.f54277q, contentValues, "k=" + i, null);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public C13008s m58720b(String str) {
        C13008s c13008s;
        Cursor cursor = null;
        c13008s = null;
        C13008s c13008s2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Cursor cursorQuery = this.f54767C.query(C12930bg.f54277q, null, "p=?", new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        c13008s = new C13008s();
                        try {
                            c13008s.f54714a = cursorQuery.getInt(cursorQuery.getColumnIndex(f54740a));
                            c13008s.f54715b = cursorQuery.getInt(cursorQuery.getColumnIndex("n"));
                            c13008s.f54716c = cursorQuery.getString(cursorQuery.getColumnIndex("p"));
                            c13008s.f54718e = cursorQuery.getString(cursorQuery.getColumnIndex("a"));
                            c13008s.f54721h = cursorQuery.getString(cursorQuery.getColumnIndex("l"));
                            c13008s.f54717d = cursorQuery.getString(cursorQuery.getColumnIndex("v"));
                            c13008s.f54727n = cursorQuery.getString(cursorQuery.getColumnIndex(f54756q));
                            c13008s.f54729p = cursorQuery.getInt(cursorQuery.getColumnIndex(f54755p));
                            c13008s.f54728o = cursorQuery.getString(cursorQuery.getColumnIndex(f54757r));
                            c13008s.f54730q = cursorQuery.getInt(cursorQuery.getColumnIndex("at"));
                            c13008s.f54732s = cursorQuery.getLong(cursorQuery.getColumnIndex(f54758s));
                            c13008s.f54733t = cursorQuery.getInt(cursorQuery.getColumnIndex("d"));
                            c13008s.f54736w = cursorQuery.getInt(cursorQuery.getColumnIndex(f54762w));
                            c13008s.f54723j = cursorQuery.getString(cursorQuery.getColumnIndex(f54761v));
                            c13008s.f54737x = cursorQuery.getInt(cursorQuery.getColumnIndex(f54763x));
                            boolean z = true;
                            if (cursorQuery.getInt(cursorQuery.getColumnIndex(f54764y)) != 1) {
                                z = false;
                            }
                            c13008s.f54738y = z;
                            c13008s2 = c13008s;
                        } catch (Throwable unused) {
                            cursor = cursorQuery;
                            if (cursor != null && !cursor.isClosed()) {
                                cursor.close();
                            }
                            return c13008s;
                        }
                    }
                } catch (Throwable unused2) {
                    c13008s = null;
                }
            }
            if (cursorQuery == null || cursorQuery.isClosed()) {
                return c13008s2;
            }
            cursorQuery.close();
            return c13008s2;
        } catch (Throwable unused3) {
            c13008s = null;
        }
    }
}
