package com.kwad.framework.filedownloader.p1064b;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.kwad.framework.filedownloader.p1064b.InterfaceC14261a;
import com.kwad.framework.filedownloader.p1066d.C14270a;
import com.kwad.framework.filedownloader.p1066d.C14272c;
import com.kwad.framework.filedownloader.p1068f.C14291c;
import com.kwad.framework.filedownloader.p1068f.C14292d;
import com.kwad.framework.filedownloader.p1068f.C14294f;
import com.kwad.sdk.crash.utils.C15320b;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mtopsdk.common.util.HttpHeaderConstant;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.b.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C14264d implements InterfaceC14261a {
    private static boolean aAF = false;
    private final C14265e aAG = new C14265e(C14291c.m65867Dx());
    private SQLiteDatabase aAH;

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: cB */
    public final void mo65633cB(int i) {
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: cG */
    public final void mo65638cG(int i) {
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0033: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:10:0x0033 */
    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: cC */
    public final C14272c mo65634cC(int i) throws Throwable {
        Cursor cursorRawQuery;
        Closeable closeable;
        Closeable closeable2 = null;
        try {
            try {
                cursorRawQuery = m65653BT().rawQuery(C14294f.m65906c("SELECT * FROM %s WHERE %s = ?", "ksad_file_download", "_id"), new String[]{Integer.toString(i)});
                try {
                    if (cursorRawQuery.moveToNext()) {
                        C14272c c14272cM65659d = m65659d(cursorRawQuery);
                        C15320b.closeQuietly(cursorRawQuery);
                        return c14272cM65659d;
                    }
                } catch (SQLiteException e) {
                    e = e;
                    m65656a(i, e);
                } catch (Exception e2) {
                    e = e2;
                    printStackTrace(e);
                }
            } catch (Throwable th) {
                th = th;
                closeable2 = closeable;
                C15320b.closeQuietly(closeable2);
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorRawQuery = null;
        } catch (Exception e4) {
            e = e4;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            C15320b.closeQuietly(closeable2);
            throw th;
        }
        C15320b.closeQuietly(cursorRawQuery);
        return null;
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    @SuppressLint({"Range"})
    /* JADX INFO: renamed from: cD */
    public final List<C14270a> mo65635cD(int i) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = m65653BT().rawQuery(C14294f.m65906c("SELECT * FROM %s WHERE %s = ?", "ksad_file_download_connection", "id"), new String[]{Integer.toString(i)});
                while (cursorRawQuery.moveToNext()) {
                    C14270a c14270a = new C14270a();
                    c14270a.setId(i);
                    c14270a.setIndex(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("connectionIndex")));
                    c14270a.setStartOffset(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("startOffset")));
                    c14270a.m65708ad(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("currentOffset")));
                    c14270a.m65709ae(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("endOffset")));
                    arrayList.add(c14270a);
                }
            } catch (SQLiteException e) {
                m65656a(i, e);
            } catch (Exception e2) {
                printStackTrace(e2);
            }
            return arrayList;
        } finally {
            C15320b.closeQuietly(cursorRawQuery);
        }
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: cE */
    public final void mo65636cE(int i) {
        try {
            m65653BT().execSQL("DELETE FROM ksad_file_download_connection WHERE id = " + i);
        } catch (SQLiteException e) {
            printStackTrace(e);
        } catch (Exception e2) {
            printStackTrace(e2);
        }
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: a */
    public final void mo65629a(C14270a c14270a) {
        if (c14270a != null) {
            try {
                m65653BT().insert("ksad_file_download_connection", null, c14270a.m65707CV());
            } catch (SQLiteException e) {
                m65656a(c14270a.getId(), e);
            } catch (Exception e2) {
                printStackTrace(e2);
            }
        }
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: a */
    public final void mo65624a(int i, int i2, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("currentOffset", Long.valueOf(j));
        try {
            m65653BT().update("ksad_file_download_connection", contentValues, "id = ? AND connectionIndex = ?", new String[]{Integer.toString(i), Integer.toString(i2)});
        } catch (SQLiteException e) {
            m65656a(i, e);
        } catch (Exception e2) {
            printStackTrace(e2);
        }
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: w */
    public final void mo65640w(int i, int i2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("connectionCount", Integer.valueOf(i2));
        try {
            m65653BT().update("ksad_file_download", contentValues, "_id = ? ", new String[]{Integer.toString(i)});
        } catch (SQLiteException e) {
            m65656a(i, e);
        } catch (Exception e2) {
            printStackTrace(e2);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m65660d(C14272c c14272c) {
        try {
            m65653BT().insert("ksad_file_download", null, c14272c.m65719CV());
        } catch (SQLiteException e) {
            c14272c.m65730ch(e.toString());
            c14272c.m65732d((byte) -1);
            m65656a(c14272c.getId(), e);
        } catch (Exception e2) {
            printStackTrace(e2);
        }
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: b */
    public final void mo65631b(C14272c c14272c) {
        if (c14272c == null) {
            C14292d.m65881d(this, "update but model == null!", new Object[0]);
            return;
        }
        if (mo65634cC(c14272c.getId()) != null) {
            try {
                m65653BT().update("ksad_file_download", c14272c.m65719CV(), "_id = ? ", new String[]{String.valueOf(c14272c.getId())});
                return;
            } catch (SQLiteException e) {
                c14272c.m65730ch(e.toString());
                c14272c.m65732d((byte) -1);
                m65656a(c14272c.getId(), e);
                return;
            } catch (Exception e2) {
                printStackTrace(e2);
                return;
            }
        }
        m65660d(c14272c);
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: cF */
    public final boolean mo65637cF(int i) {
        try {
            return m65653BT().delete("ksad_file_download", "_id = ?", new String[]{String.valueOf(i)}) != 0;
        } catch (SQLiteException e) {
            printStackTrace(e);
            return false;
        } catch (Exception e2) {
            printStackTrace(e2);
            return false;
        }
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    public final void clear() {
        try {
            m65653BT().delete("ksad_file_download", null, null);
        } catch (SQLiteException e) {
            m65657a(e);
        }
        try {
            m65653BT().delete("ksad_file_download_connection", null, null);
        } catch (SQLiteException e2) {
            m65657a(e2);
        }
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: a */
    public final void mo65626a(int i, String str, long j, long j2, int i2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("sofar", Long.valueOf(j));
        contentValues.put("total", Long.valueOf(j2));
        contentValues.put(HttpHeaderConstant.ETAG, str);
        contentValues.put("connectionCount", Integer.valueOf(i2));
        m65655a(i, contentValues);
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: a */
    public final void mo65625a(int i, long j, String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Byte) (byte) 2);
        contentValues.put("total", Long.valueOf(j));
        contentValues.put(HttpHeaderConstant.ETAG, str);
        contentValues.put("filename", str2);
        m65655a(i, contentValues);
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: b */
    public final void mo65630b(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Byte) (byte) 3);
        contentValues.put("sofar", Long.valueOf(j));
        m65655a(i, contentValues);
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: a */
    public final void mo65628a(int i, Throwable th, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(TLogEventConst.PARAM_ERR_MSG, th.toString());
        contentValues.put("status", (Byte) (byte) -1);
        contentValues.put("sofar", Long.valueOf(j));
        m65655a(i, contentValues);
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: a */
    public final void mo65627a(int i, Throwable th) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(TLogEventConst.PARAM_ERR_MSG, th.toString());
        contentValues.put("status", (Byte) (byte) 5);
        m65655a(i, contentValues);
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: c */
    public final void mo65632c(int i, long j) {
        mo65637cF(i);
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: d */
    public final void mo65639d(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Byte) (byte) -2);
        contentValues.put("sofar", Long.valueOf(j));
        m65655a(i, contentValues);
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: BR */
    public final InterfaceC14261a.a mo65623BR() {
        return new a(null, null);
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC14261a.a m65664a(SparseArray<C14272c> sparseArray, SparseArray<List<C14270a>> sparseArray2) {
        return new a(sparseArray, sparseArray2);
    }

    /* JADX INFO: renamed from: a */
    private void m65655a(int i, ContentValues contentValues) {
        try {
            m65653BT().update("ksad_file_download", contentValues, "_id = ? ", new String[]{String.valueOf(i)});
        } catch (SQLiteException e) {
            m65656a(i, e);
        } catch (Exception e2) {
            printStackTrace(e2);
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.b.d$a */
    public class a implements InterfaceC14261a.a {
        private final SparseArray<C14272c> aAI = new SparseArray<>();
        private b aAJ;
        private final SparseArray<C14272c> aAv;
        private final SparseArray<List<C14270a>> aAw;

        public a(SparseArray<C14272c> sparseArray, SparseArray<List<C14270a>> sparseArray2) {
            this.aAv = sparseArray;
            this.aAw = sparseArray2;
        }

        @Override // java.lang.Iterable
        public final Iterator<C14272c> iterator() {
            b bVar = C14264d.this.new b();
            this.aAJ = bVar;
            return bVar;
        }

        @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a.a
        /* JADX INFO: renamed from: BS */
        public final void mo65641BS() {
            b bVar = this.aAJ;
            if (bVar != null) {
                bVar.m65666BS();
            }
            try {
                SQLiteDatabase sQLiteDatabaseM65653BT = C14264d.this.m65653BT();
                if (sQLiteDatabaseM65653BT == null) {
                    return;
                }
                int size = this.aAI.size();
                try {
                    if (size < 0) {
                        return;
                    }
                    try {
                        sQLiteDatabaseM65653BT.beginTransaction();
                        for (int i = 0; i < size; i++) {
                            int iKeyAt = this.aAI.keyAt(i);
                            C14272c c14272c = this.aAI.get(iKeyAt);
                            sQLiteDatabaseM65653BT.delete("ksad_file_download", "_id = ?", new String[]{String.valueOf(iKeyAt)});
                            sQLiteDatabaseM65653BT.insert("ksad_file_download", null, c14272c.m65719CV());
                            if (c14272c.m65723Da() > 1) {
                                List<C14270a> listMo65635cD = C14264d.this.mo65635cD(iKeyAt);
                                if (listMo65635cD.size() > 0) {
                                    sQLiteDatabaseM65653BT.delete("ksad_file_download_connection", "id = ?", new String[]{String.valueOf(iKeyAt)});
                                    for (C14270a c14270a : listMo65635cD) {
                                        c14270a.setId(c14272c.getId());
                                        sQLiteDatabaseM65653BT.insert("ksad_file_download_connection", null, c14270a.m65707CV());
                                    }
                                }
                            }
                        }
                        SparseArray<C14272c> sparseArray = this.aAv;
                        if (sparseArray != null && this.aAw != null) {
                            synchronized (sparseArray) {
                                try {
                                    int size2 = this.aAv.size();
                                    for (int i2 = 0; i2 < size2; i2++) {
                                        int id = this.aAv.valueAt(i2).getId();
                                        List<C14270a> listMo65635cD2 = C14264d.this.mo65635cD(id);
                                        if (listMo65635cD2 != null && listMo65635cD2.size() > 0) {
                                            synchronized (this.aAw) {
                                                this.aAw.put(id, listMo65635cD2);
                                            }
                                        }
                                    }
                                } finally {
                                }
                            }
                        }
                        sQLiteDatabaseM65653BT.setTransactionSuccessful();
                        try {
                            sQLiteDatabaseM65653BT.endTransaction();
                        } catch (Exception e) {
                            C14264d.printStackTrace(e);
                        }
                    } catch (SQLiteException e2) {
                        C14264d.this.m65657a(e2);
                        try {
                            sQLiteDatabaseM65653BT.endTransaction();
                        } catch (Exception e3) {
                            C14264d.printStackTrace(e3);
                        }
                    } catch (Exception e4) {
                        C14264d.printStackTrace(e4);
                        try {
                            sQLiteDatabaseM65653BT.endTransaction();
                        } catch (Exception e5) {
                            C14264d.printStackTrace(e5);
                        }
                    }
                } finally {
                    try {
                        sQLiteDatabaseM65653BT.endTransaction();
                    } catch (Exception e6) {
                        C14264d.printStackTrace(e6);
                    }
                }
            } catch (Throwable unused) {
            }
        }

        @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a.a
        /* JADX INFO: renamed from: c */
        public final void mo65643c(C14272c c14272c) {
            SparseArray<C14272c> sparseArray = this.aAv;
            if (sparseArray != null) {
                synchronized (sparseArray) {
                    this.aAv.put(c14272c.getId(), c14272c);
                }
            }
        }

        @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a.a
        /* JADX INFO: renamed from: a */
        public final void mo65642a(int i, C14272c c14272c) {
            this.aAI.put(i, c14272c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: BT */
    public SQLiteDatabase m65653BT() {
        if (this.aAH == null) {
            this.aAH = this.aAG.getWritableDatabase();
        }
        return this.aAH;
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.b.d$b */
    public class b implements Iterator<C14272c> {
        private Cursor aAL;
        private final List<Integer> aAM = new ArrayList();
        private int aAN;

        public b() {
            try {
                this.aAL = C14264d.this.m65653BT().query("ksad_file_download", null, null, null, null, null, null);
            } catch (SQLiteException e) {
                C14264d.this.m65657a(e);
            } catch (Exception e2) {
                C14264d.printStackTrace(e2);
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            try {
                Cursor cursor = this.aAL;
                if (cursor != null) {
                    return cursor.moveToNext();
                }
                return false;
            } catch (Throwable th) {
                C14264d.printStackTrace(th);
                return false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.util.Iterator
        /* JADX INFO: renamed from: BU, reason: merged with bridge method [inline-methods] */
        public C14272c next() {
            C14272c c14272cM65659d = C14264d.m65659d(this.aAL);
            this.aAN = c14272cM65659d.getId();
            return c14272cM65659d;
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.aAM.add(Integer.valueOf(this.aAN));
        }

        /* JADX INFO: renamed from: BS */
        public final void m65666BS() {
            Cursor cursor = this.aAL;
            if (cursor == null) {
                return;
            }
            cursor.close();
            if (this.aAM.isEmpty()) {
                return;
            }
            String strJoin = TextUtils.join(", ", this.aAM);
            if (C14292d.aDr) {
                C14292d.m65880c(this, "delete %s", strJoin);
            }
            try {
                SQLiteDatabase sQLiteDatabaseM65653BT = C14264d.this.m65653BT();
                sQLiteDatabaseM65653BT.execSQL(C14294f.m65906c("DELETE FROM %s WHERE %s IN (%s);", "ksad_file_download", "_id", strJoin));
                sQLiteDatabaseM65653BT.execSQL(C14294f.m65906c("DELETE FROM %s WHERE %s IN (%s);", "ksad_file_download_connection", "id", strJoin));
            } catch (SQLiteException e) {
                C14264d.this.m65657a(e);
            } catch (Exception e2) {
                C14264d.printStackTrace(e2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"Range"})
    /* JADX INFO: renamed from: d */
    public static C14272c m65659d(Cursor cursor) {
        C14272c c14272c = new C14272c();
        if (cursor == null) {
            return c14272c;
        }
        c14272c.setId(cursor.getInt(cursor.getColumnIndex("_id")));
        c14272c.setUrl(cursor.getString(cursor.getColumnIndex("url")));
        c14272c.m65733d(cursor.getString(cursor.getColumnIndex(FileProvider.ATTR_PATH)), cursor.getShort(cursor.getColumnIndex("pathAsDirectory")) == 1);
        c14272c.m65732d((byte) cursor.getShort(cursor.getColumnIndex("status")));
        c14272c.m65725af(cursor.getLong(cursor.getColumnIndex("sofar")));
        c14272c.m65727ah(cursor.getLong(cursor.getColumnIndex("total")));
        c14272c.m65730ch(cursor.getString(cursor.getColumnIndex(TLogEventConst.PARAM_ERR_MSG)));
        c14272c.m65729cg(cursor.getString(cursor.getColumnIndex(HttpHeaderConstant.ETAG)));
        c14272c.m65731ci(cursor.getString(cursor.getColumnIndex("filename")));
        c14272c.m65728cV(cursor.getInt(cursor.getColumnIndex("connectionCount")));
        return c14272c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m65657a(SQLiteException sQLiteException) {
        m65656a(-1, sQLiteException);
    }

    /* JADX INFO: renamed from: a */
    private void m65656a(int i, @Nullable SQLiteException sQLiteException) {
        if (sQLiteException instanceof SQLiteFullException) {
            if (i != -1) {
                mo65637cF(i);
                mo65636cE(i);
            }
            m65662o(sQLiteException);
            aAF = true;
            return;
        }
        printStackTrace(sQLiteException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void printStackTrace(Throwable th) {
        m65662o(th);
    }

    /* JADX INFO: renamed from: o */
    private static void m65662o(Throwable th) {
        if (th != null) {
            th.printStackTrace();
        }
    }
}
