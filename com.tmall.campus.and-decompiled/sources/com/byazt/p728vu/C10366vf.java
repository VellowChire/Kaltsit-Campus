package com.byazt.p728vu;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.byazt.p254ad.C6962t;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.vu.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FILE_FORMAT, 16})
public class C10366vf {

    /* JADX INFO: renamed from: t */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile C10366vf f47060t;

    /* JADX INFO: renamed from: a */
    public Context f47061a;

    /* JADX INFO: renamed from: vf */
    public a f47062vf;

    /* JADX INFO: renamed from: vf */
    public static C10366vf m50615vf(Context context) {
        if (f47060t == null) {
            synchronized (C10366vf.class) {
                try {
                    if (f47060t == null) {
                        f47060t = new C10366vf(context);
                    }
                } finally {
                }
            }
        }
        return f47060t;
    }

    private C10366vf(Context context) {
        try {
            this.f47061a = context.getApplicationContext();
            if (this.f47062vf == null) {
                this.f47062vf = new a();
            }
        } catch (Throwable unused) {
        }
    }

    private Context getContext() {
        return this.f47061a;
    }

    /* JADX INFO: renamed from: com.byazt.vu.vf$a */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FILE_FORMAT, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA})
    public class a {
        public a() {
        }

        /* JADX INFO: renamed from: vf */
        private SQLiteDatabase m50618vf(InterfaceC7877i interfaceC7877i) {
            boolean zM50617a;
            try {
                SQLiteDatabase sQLiteDatabaseMo34841vf = interfaceC7877i.mo34784a().mo34841vf(interfaceC7877i.getContext());
                if (sQLiteDatabaseMo34841vf == null || !sQLiteDatabaseMo34841vf.isOpen()) {
                    return null;
                }
                sQLiteDatabaseMo34841vf.setLockingEnabled(false);
                return sQLiteDatabaseMo34841vf;
            } finally {
                if (!zM50617a) {
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public void m50619vf(InterfaceC7877i interfaceC7877i, String str) throws SQLException {
            try {
                SQLiteDatabase sQLiteDatabaseM50618vf = m50618vf(interfaceC7877i);
                if (sQLiteDatabaseM50618vf != null) {
                    sQLiteDatabaseM50618vf.execSQL(str);
                }
            } catch (Throwable th) {
                if (m50617a(interfaceC7877i)) {
                    throw th;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Cursor query(InterfaceC7877i interfaceC7877i, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            Object[] objArr = 0;
            try {
                SQLiteDatabase sQLiteDatabaseM50618vf = m50618vf(interfaceC7877i);
                return sQLiteDatabaseM50618vf != null ? sQLiteDatabaseM50618vf.query(str, strArr, str2, strArr2, str3, str4, str5) : null;
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
                vf vfVar = new vf();
                if (m50617a(interfaceC7877i)) {
                    throw th;
                }
                return vfVar;
            }
        }

        public int update(InterfaceC7877i interfaceC7877i, String str, ContentValues contentValues, String str2, String[] strArr) throws Exception {
            try {
                SQLiteDatabase sQLiteDatabaseM50618vf = m50618vf(interfaceC7877i);
                if (sQLiteDatabaseM50618vf != null) {
                    return sQLiteDatabaseM50618vf.update(str, contentValues, str2, strArr);
                }
                return 0;
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                if (m50617a(interfaceC7877i)) {
                    throw e;
                }
                return 0;
            }
        }

        public long insert(InterfaceC7877i interfaceC7877i, String str, String str2, ContentValues contentValues) throws Exception {
            try {
                SQLiteDatabase sQLiteDatabaseM50618vf = m50618vf(interfaceC7877i);
                if (sQLiteDatabaseM50618vf != null) {
                    return sQLiteDatabaseM50618vf.insert(str, str2, contentValues);
                }
                return -1L;
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                if (m50617a(interfaceC7877i)) {
                    throw e;
                }
                return -1L;
            }
        }

        public synchronized void insert(InterfaceC7877i interfaceC7877i, String str, String str2, List<InterfaceC7873a> list) {
            JSONObject jSONObjectMo34749mj;
            SQLiteDatabase sQLiteDatabaseM50618vf = null;
            try {
                try {
                    sQLiteDatabaseM50618vf = m50618vf(interfaceC7877i);
                    if (sQLiteDatabaseM50618vf != null) {
                        sQLiteDatabaseM50618vf.beginTransaction();
                        ContentValues contentValues = new ContentValues();
                        for (int i = 0; i < list.size(); i++) {
                            InterfaceC7873a interfaceC7873a = list.get(i);
                            if (interfaceC7873a != null && (jSONObjectMo34749mj = interfaceC7873a.mo34749mj()) != null) {
                                contentValues.put("id", interfaceC7873a.mo34750t());
                                String strMo34761a = interfaceC7877i.mo34785dt().mo34761a(jSONObjectMo34749mj.toString());
                                if (!TextUtils.isEmpty(strMo34761a)) {
                                    contentValues.put("value", strMo34761a);
                                    contentValues.put("gen_time", Long.valueOf(System.currentTimeMillis()));
                                    contentValues.put("retry", (Integer) 0);
                                    contentValues.put("encrypt", (Integer) 1);
                                    sQLiteDatabaseM50618vf.insert(str, str2, contentValues);
                                }
                                contentValues.clear();
                            }
                        }
                        sQLiteDatabaseM50618vf.setTransactionSuccessful();
                        C6962t.m26529vf("DBHelper", str + " insert list size=" + list.size(), interfaceC7877i);
                    }
                    if (sQLiteDatabaseM50618vf != null) {
                        sQLiteDatabaseM50618vf.endTransaction();
                    }
                } catch (Exception e) {
                    C6962t.m26529vf("DBHelper", str + " insert list error=" + list.size(), interfaceC7877i);
                    C8826qa.m41139vf(e);
                    if (m50617a(interfaceC7877i)) {
                        throw e;
                    }
                    if (sQLiteDatabaseM50618vf != null) {
                        sQLiteDatabaseM50618vf.endTransaction();
                    }
                }
            } catch (Throwable th) {
                if (sQLiteDatabaseM50618vf != null) {
                    sQLiteDatabaseM50618vf.endTransaction();
                }
                throw th;
            }
        }

        public int delete(InterfaceC7877i interfaceC7877i, String str, String str2, String[] strArr) throws Exception {
            try {
                SQLiteDatabase sQLiteDatabaseM50618vf = m50618vf(interfaceC7877i);
                if (sQLiteDatabaseM50618vf != null) {
                    return sQLiteDatabaseM50618vf.delete(str, str2, strArr);
                }
                return 0;
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                if (m50617a(interfaceC7877i)) {
                    throw e;
                }
                return 0;
            }
        }

        /* JADX INFO: renamed from: a */
        private boolean m50617a(InterfaceC7877i interfaceC7877i) {
            SQLiteDatabase sQLiteDatabaseM50618vf = m50618vf(interfaceC7877i);
            return sQLiteDatabaseM50618vf != null && sQLiteDatabaseM50618vf.inTransaction();
        }
    }

    /* JADX INFO: renamed from: vf */
    public a m50616vf() {
        return this.f47062vf;
    }

    /* JADX INFO: renamed from: com.byazt.vu.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FILE_FORMAT, 303})
    public class vf extends AbstractCursor {
        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getCount() {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public double getDouble(int i) {
            return 0.0d;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public float getFloat(int i) {
            return 0.0f;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getInt(int i) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public long getLong(int i) {
            return 0L;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public short getShort(int i) {
            return (short) 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String getString(int i) {
            return null;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public boolean isNull(int i) {
            return true;
        }

        private vf() {
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[0];
        }
    }
}
