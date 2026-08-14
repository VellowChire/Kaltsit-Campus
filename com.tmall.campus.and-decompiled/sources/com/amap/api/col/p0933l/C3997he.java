package com.amap.api.col.p0933l;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.amap.api.col.3l.he */
/* JADX INFO: compiled from: DBOperation.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3997he {

    /* JADX INFO: renamed from: d */
    public static Map<Class<? extends InterfaceC3996hd>, InterfaceC3996hd> f7191d = new HashMap();

    /* JADX INFO: renamed from: a */
    public C4000hh f7192a;

    /* JADX INFO: renamed from: b */
    public SQLiteDatabase f7193b;

    /* JADX INFO: renamed from: c */
    public InterfaceC3996hd f7194c;

    /* JADX INFO: renamed from: a */
    public static synchronized InterfaceC3996hd m4864a(Class<? extends InterfaceC3996hd> cls) throws IllegalAccessException, InstantiationException {
        try {
            if (f7191d.get(cls) == null) {
                f7191d.put(cls, cls.newInstance());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f7191d.get(cls);
    }

    public C3997he(Context context, InterfaceC3996hd interfaceC3996hd) {
        try {
            this.f7192a = new C4000hh(context.getApplicationContext(), interfaceC3996hd.mo3559b(), interfaceC3996hd.mo3560c(), interfaceC3996hd);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f7194c = interfaceC3996hd;
    }

    /* JADX INFO: renamed from: a */
    public final <T> void m4874a(String str, Class<T> cls) {
        SQLiteDatabase sQLiteDatabase;
        synchronized (this.f7194c) {
            try {
                String strM4866a = m4866a(m4870b((Class) cls));
                if (TextUtils.isEmpty(strM4866a)) {
                    return;
                }
                SQLiteDatabase sQLiteDatabaseM4877b = m4877b();
                this.f7193b = sQLiteDatabaseM4877b;
                if (sQLiteDatabaseM4877b == null) {
                    return;
                }
                try {
                    sQLiteDatabaseM4877b.delete(strM4866a, str, null);
                    sQLiteDatabase = this.f7193b;
                } catch (Throwable th) {
                    try {
                        C3984gs.m4765a(th, "dbs", "dld");
                        SQLiteDatabase sQLiteDatabase2 = this.f7193b;
                        if (sQLiteDatabase2 != null) {
                            sQLiteDatabase2.close();
                        }
                    } catch (Throwable th2) {
                        SQLiteDatabase sQLiteDatabase3 = this.f7193b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteDatabase3.close();
                            this.f7193b = null;
                        }
                        throw th2;
                    }
                }
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.close();
                    this.f7193b = null;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final <T> void m4875a(String str, Object obj) {
        SQLiteDatabase sQLiteDatabase;
        synchronized (this.f7194c) {
            try {
                if (obj == null) {
                    return;
                }
                InterfaceC3998hf interfaceC3998hfM4870b = m4870b((Class) obj.getClass());
                String strM4866a = m4866a(interfaceC3998hfM4870b);
                if (TextUtils.isEmpty(strM4866a)) {
                    return;
                }
                ContentValues contentValuesM4863a = m4863a(obj, interfaceC3998hfM4870b);
                SQLiteDatabase sQLiteDatabaseM4877b = m4877b();
                this.f7193b = sQLiteDatabaseM4877b;
                if (sQLiteDatabaseM4877b == null) {
                    return;
                }
                try {
                    sQLiteDatabaseM4877b.update(strM4866a, contentValuesM4863a, str, null);
                    sQLiteDatabase = this.f7193b;
                } catch (Throwable th) {
                    try {
                        C3984gs.m4765a(th, "dbs", "udd");
                        SQLiteDatabase sQLiteDatabase2 = this.f7193b;
                        if (sQLiteDatabase2 != null) {
                            sQLiteDatabase2.close();
                        }
                    } catch (Throwable th2) {
                        SQLiteDatabase sQLiteDatabase3 = this.f7193b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteDatabase3.close();
                            this.f7193b = null;
                        }
                        throw th2;
                    }
                }
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.close();
                    this.f7193b = null;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final <T> void m4880b(String str, Object obj) {
        m4875a(str, obj);
    }

    /* JADX INFO: renamed from: a */
    public final void m4873a(Object obj, String str) {
        synchronized (this.f7194c) {
            try {
                List listM4878b = m4878b(str, (Class) obj.getClass());
                if (listM4878b == null || listM4878b.size() == 0) {
                    m4872a(obj);
                } else {
                    m4880b(str, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final <T> void m4872a(T t) {
        m4879b(t);
    }

    /* JADX INFO: renamed from: b */
    public final <T> void m4879b(T t) {
        SQLiteDatabase sQLiteDatabase;
        synchronized (this.f7194c) {
            SQLiteDatabase sQLiteDatabaseM4877b = m4877b();
            this.f7193b = sQLiteDatabaseM4877b;
            if (sQLiteDatabaseM4877b == null) {
                return;
            }
            try {
                m4867a(sQLiteDatabaseM4877b, t);
                sQLiteDatabase = this.f7193b;
            } catch (Throwable th) {
                try {
                    C3984gs.m4765a(th, "dbs", "itd");
                    SQLiteDatabase sQLiteDatabase2 = this.f7193b;
                    if (sQLiteDatabase2 != null) {
                        sQLiteDatabase2.close();
                    }
                } catch (Throwable th2) {
                    SQLiteDatabase sQLiteDatabase3 = this.f7193b;
                    if (sQLiteDatabase3 != null) {
                        sQLiteDatabase3.close();
                        this.f7193b = null;
                    }
                    throw th2;
                }
            }
            if (sQLiteDatabase != null) {
                sQLiteDatabase.close();
                this.f7193b = null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> void m4867a(SQLiteDatabase sQLiteDatabase, T t) {
        InterfaceC3998hf interfaceC3998hfM4870b = m4870b((Class) t.getClass());
        String strM4866a = m4866a(interfaceC3998hfM4870b);
        if (TextUtils.isEmpty(strM4866a) || sQLiteDatabase == null) {
            return;
        }
        sQLiteDatabase.insert(strM4866a, null, m4863a(t, interfaceC3998hfM4870b));
    }

    /* JADX INFO: renamed from: a */
    public final <T> void m4876a(List<T> list) {
        String str;
        String str2;
        synchronized (this.f7194c) {
            try {
                if (list.size() == 0) {
                    return;
                }
                SQLiteDatabase sQLiteDatabaseM4877b = m4877b();
                this.f7193b = sQLiteDatabaseM4877b;
                if (sQLiteDatabaseM4877b == null) {
                    return;
                }
                try {
                    sQLiteDatabaseM4877b.beginTransaction();
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        m4867a(this.f7193b, it.next());
                    }
                    this.f7193b.setTransactionSuccessful();
                    try {
                        this.f7193b.close();
                        this.f7193b = null;
                    } catch (Throwable th) {
                        th = th;
                        str = "dbs";
                        str2 = "ild";
                        C3984gs.m4765a(th, str, str2);
                    }
                } catch (Throwable th2) {
                    try {
                        C3984gs.m4765a(th2, "dbs", "ild");
                        try {
                            if (this.f7193b.inTransaction()) {
                                this.f7193b.endTransaction();
                            }
                        } catch (Throwable th3) {
                            C3984gs.m4765a(th3, "dbs", "ild");
                        }
                        try {
                            this.f7193b.close();
                            this.f7193b = null;
                        } catch (Throwable th4) {
                            th = th4;
                            str = "dbs";
                            str2 = "ild";
                            C3984gs.m4765a(th, str, str2);
                        }
                    } finally {
                        try {
                            if (this.f7193b.inTransaction()) {
                                this.f7193b.endTransaction();
                            }
                        } catch (Throwable th5) {
                            C3984gs.m4765a(th5, "dbs", "ild");
                        }
                        try {
                            this.f7193b.close();
                            this.f7193b = null;
                            throw th;
                        } catch (Throwable th6) {
                            C3984gs.m4765a(th6, "dbs", "ild");
                        }
                    }
                }
            } catch (Throwable th7) {
                throw th7;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final <T> List<T> m4881c(String str, Class<T> cls) {
        ArrayList arrayList;
        InterfaceC3998hf interfaceC3998hfM4870b;
        String strM4866a;
        Cursor cursorQuery;
        String str2;
        String str3;
        synchronized (this.f7194c) {
            try {
                arrayList = new ArrayList();
                interfaceC3998hfM4870b = m4870b((Class) cls);
                strM4866a = m4866a(interfaceC3998hfM4870b);
                if (this.f7193b == null) {
                    this.f7193b = m4871a();
                }
            } catch (Throwable th) {
                throw th;
            }
            if (this.f7193b == null || TextUtils.isEmpty(strM4866a) || str == null) {
                return arrayList;
            }
            try {
                cursorQuery = this.f7193b.query(strM4866a, null, str, null, null, null, null);
            } catch (Throwable th2) {
                th = th2;
                cursorQuery = null;
            }
            try {
            } catch (Throwable th3) {
                th = th3;
                try {
                    C3984gs.m4765a(th, "dbs", "sld");
                    try {
                        SQLiteDatabase sQLiteDatabase = this.f7193b;
                        if (sQLiteDatabase != null) {
                            sQLiteDatabase.close();
                            this.f7193b = null;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        str2 = "dbs";
                        str3 = "sld";
                        C3984gs.m4765a(th, str2, str3);
                    }
                } finally {
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable th5) {
                            C3984gs.m4765a(th5, "dbs", "sld");
                        }
                    }
                    try {
                        SQLiteDatabase sQLiteDatabase2 = this.f7193b;
                        if (sQLiteDatabase2 == null) {
                            throw th;
                        }
                        sQLiteDatabase2.close();
                        this.f7193b = null;
                        throw th;
                    } catch (Throwable th6) {
                        C3984gs.m4765a(th6, "dbs", "sld");
                    }
                }
            }
            if (cursorQuery == null) {
                this.f7193b.close();
                this.f7193b = null;
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable th7) {
                        C3984gs.m4765a(th7, "dbs", "sld");
                    }
                }
                try {
                    SQLiteDatabase sQLiteDatabase3 = this.f7193b;
                    if (sQLiteDatabase3 != null) {
                        sQLiteDatabase3.close();
                        this.f7193b = null;
                    }
                } catch (Throwable th8) {
                    C3984gs.m4765a(th8, "dbs", "sld");
                }
                return arrayList;
            }
            while (cursorQuery.moveToNext()) {
                arrayList.add(m4865a(cursorQuery, cls, interfaceC3998hfM4870b));
            }
            try {
                cursorQuery.close();
            } catch (Throwable th9) {
                C3984gs.m4765a(th9, "dbs", "sld");
            }
            try {
                SQLiteDatabase sQLiteDatabase4 = this.f7193b;
                if (sQLiteDatabase4 != null) {
                    sQLiteDatabase4.close();
                    this.f7193b = null;
                }
            } catch (Throwable th10) {
                th = th10;
                str2 = "dbs";
                str3 = "sld";
                C3984gs.m4765a(th, str2, str3);
            }
            return arrayList;
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final <T> List<T> m4878b(String str, Class<T> cls) {
        return m4881c(str, cls);
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m4865a(Cursor cursor, Class<T> cls, InterfaceC3998hf interfaceC3998hf) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Field[] fieldArrM4869a = m4869a((Class<?>) cls, interfaceC3998hf.m4883b());
        Constructor<T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
        declaredConstructor.setAccessible(true);
        T tNewInstance = declaredConstructor.newInstance(new Object[0]);
        for (Field field : fieldArrM4869a) {
            field.setAccessible(true);
            Annotation annotation = field.getAnnotation(InterfaceC3999hg.class);
            if (annotation != null) {
                InterfaceC3999hg interfaceC3999hg = (InterfaceC3999hg) annotation;
                int iM4885b = interfaceC3999hg.m4885b();
                int columnIndex = cursor.getColumnIndex(interfaceC3999hg.m4884a());
                switch (iM4885b) {
                    case 1:
                        field.set(tNewInstance, Short.valueOf(cursor.getShort(columnIndex)));
                        break;
                    case 2:
                        field.set(tNewInstance, Integer.valueOf(cursor.getInt(columnIndex)));
                        break;
                    case 3:
                        field.set(tNewInstance, Float.valueOf(cursor.getFloat(columnIndex)));
                        break;
                    case 4:
                        field.set(tNewInstance, Double.valueOf(cursor.getDouble(columnIndex)));
                        break;
                    case 5:
                        field.set(tNewInstance, Long.valueOf(cursor.getLong(columnIndex)));
                        break;
                    case 6:
                        field.set(tNewInstance, cursor.getString(columnIndex));
                        break;
                    case 7:
                        field.set(tNewInstance, cursor.getBlob(columnIndex));
                        break;
                }
            }
        }
        return tNewInstance;
    }

    /* JADX INFO: renamed from: a */
    public static void m4868a(Object obj, Field field, ContentValues contentValues) {
        Annotation annotation = field.getAnnotation(InterfaceC3999hg.class);
        if (annotation == null) {
        }
        InterfaceC3999hg interfaceC3999hg = (InterfaceC3999hg) annotation;
        try {
            switch (interfaceC3999hg.m4885b()) {
                case 1:
                    contentValues.put(interfaceC3999hg.m4884a(), Short.valueOf(field.getShort(obj)));
                    break;
                case 2:
                    contentValues.put(interfaceC3999hg.m4884a(), Integer.valueOf(field.getInt(obj)));
                    break;
                case 3:
                    contentValues.put(interfaceC3999hg.m4884a(), Float.valueOf(field.getFloat(obj)));
                    break;
                case 4:
                    contentValues.put(interfaceC3999hg.m4884a(), Double.valueOf(field.getDouble(obj)));
                    break;
                case 5:
                    contentValues.put(interfaceC3999hg.m4884a(), Long.valueOf(field.getLong(obj)));
                    break;
                case 6:
                    contentValues.put(interfaceC3999hg.m4884a(), (String) field.get(obj));
                    break;
                case 7:
                    contentValues.put(interfaceC3999hg.m4884a(), (byte[]) field.get(obj));
                    break;
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static ContentValues m4863a(Object obj, InterfaceC3998hf interfaceC3998hf) {
        ContentValues contentValues = new ContentValues();
        for (Field field : m4869a(obj.getClass(), interfaceC3998hf.m4883b())) {
            field.setAccessible(true);
            m4868a(obj, field, contentValues);
        }
        return contentValues;
    }

    /* JADX INFO: renamed from: a */
    public static Field[] m4869a(Class<?> cls, boolean z) {
        if (cls == null) {
            return null;
        }
        if (z) {
            return cls.getSuperclass().getDeclaredFields();
        }
        return cls.getDeclaredFields();
    }

    /* JADX INFO: renamed from: a */
    public final SQLiteDatabase m4871a() {
        try {
            if (this.f7193b == null) {
                this.f7193b = this.f7192a.getReadableDatabase();
            }
        } catch (Throwable th) {
            C3984gs.m4765a(th, "dbs", "grd");
        }
        return this.f7193b;
    }

    /* JADX INFO: renamed from: b */
    public final SQLiteDatabase m4877b() {
        try {
            SQLiteDatabase sQLiteDatabase = this.f7193b;
            if (sQLiteDatabase == null || sQLiteDatabase.isReadOnly()) {
                SQLiteDatabase sQLiteDatabase2 = this.f7193b;
                if (sQLiteDatabase2 != null) {
                    sQLiteDatabase2.close();
                }
                this.f7193b = this.f7192a.getWritableDatabase();
            }
        } catch (Throwable th) {
            C3984gs.m4765a(th, "dbs", "gwd");
        }
        return this.f7193b;
    }

    /* JADX INFO: renamed from: a */
    public static <T> String m4866a(InterfaceC3998hf interfaceC3998hf) {
        if (interfaceC3998hf == null) {
            return null;
        }
        return interfaceC3998hf.m4882a();
    }

    /* JADX INFO: renamed from: b */
    public static <T> InterfaceC3998hf m4870b(Class<T> cls) {
        Annotation annotation = cls.getAnnotation(InterfaceC3998hf.class);
        if (annotation != null) {
            return (InterfaceC3998hf) annotation;
        }
        return null;
    }
}
