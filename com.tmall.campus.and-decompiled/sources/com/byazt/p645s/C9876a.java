package com.byazt.p645s;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.os.Parcel;
import android.os.Parcelable;
import com.byazt.p384gb.RunnableC7953a;
import com.byazt.p495l.C8763vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.p1574uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.byazt.s.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, LogType.UNEXP_OTHER, 63})
public class C9876a implements Parcelable {
    public static final Parcelable.Creator<C9876a> CREATOR = new Parcelable.Creator<C9876a>() { // from class: com.byazt.s.a.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public C9876a createFromParcel(Parcel parcel) {
            return new C9876a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public C9876a[] newArray(int i) {
            return new C9876a[i];
        }
    };

    /* JADX INFO: renamed from: vf */
    public static final String f44443vf = "a";

    /* JADX INFO: renamed from: a */
    public int f44444a;

    /* JADX INFO: renamed from: dt */
    public AtomicLong f44445dt;

    /* JADX INFO: renamed from: fo */
    public List<C9876a> f44446fo;

    /* JADX INFO: renamed from: g */
    public long f44447g;

    /* JADX INFO: renamed from: h */
    public AtomicBoolean f44448h;

    /* JADX INFO: renamed from: i */
    public long f44449i;

    /* JADX INFO: renamed from: ju */
    public boolean f44450ju;

    /* JADX INFO: renamed from: l */
    public int f44451l;

    /* JADX INFO: renamed from: lg */
    public RunnableC7953a f44452lg;

    /* JADX INFO: renamed from: mj */
    public int f44453mj;

    /* JADX INFO: renamed from: t */
    public long f44454t;

    /* JADX INFO: renamed from: w */
    public long f44455w;

    /* JADX INFO: renamed from: y */
    public AtomicInteger f44456y;

    /* JADX INFO: renamed from: z */
    public C9876a f44457z;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private C9876a(vf vfVar) {
        if (vfVar == null) {
            return;
        }
        this.f44444a = vfVar.f44463vf;
        this.f44454t = vfVar.f44458a;
        this.f44445dt = new AtomicLong(vfVar.f44462t);
        this.f44449i = vfVar.f44459dt;
        this.f44455w = vfVar.f44460i;
        this.f44453mj = vfVar.f44464w;
        this.f44447g = vfVar.f44461mj;
        this.f44456y = new AtomicInteger(-1);
        m47594vf(vfVar.f44465y);
        this.f44448h = new AtomicBoolean(false);
    }

    public C9876a(Cursor cursor) {
        if (cursor == null) {
            return;
        }
        this.f44444a = cursor.getInt(cursor.getColumnIndex("_id"));
        this.f44453mj = cursor.getInt(cursor.getColumnIndex("chunkIndex"));
        this.f44454t = cursor.getLong(cursor.getColumnIndex("startOffset"));
        int columnIndex = cursor.getColumnIndex("curOffset");
        if (columnIndex != -1) {
            this.f44445dt = new AtomicLong(cursor.getLong(columnIndex));
        } else {
            this.f44445dt = new AtomicLong(0L);
        }
        this.f44449i = cursor.getLong(cursor.getColumnIndex("endOffset"));
        int columnIndex2 = cursor.getColumnIndex("hostChunkIndex");
        if (columnIndex2 != -1) {
            this.f44456y = new AtomicInteger(cursor.getInt(columnIndex2));
        } else {
            this.f44456y = new AtomicInteger(-1);
        }
        int columnIndex3 = cursor.getColumnIndex("chunkContentLen");
        if (columnIndex3 != -1) {
            this.f44455w = cursor.getLong(columnIndex3);
        }
        this.f44448h = new AtomicBoolean(false);
    }

    public C9876a(Parcel parcel) {
        this.f44444a = parcel.readInt();
        this.f44454t = parcel.readLong();
        this.f44445dt = new AtomicLong(parcel.readLong());
        this.f44449i = parcel.readLong();
        this.f44455w = parcel.readLong();
        this.f44453mj = parcel.readInt();
        this.f44456y = new AtomicInteger(parcel.readInt());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f44444a);
        parcel.writeLong(this.f44454t);
        AtomicLong atomicLong = this.f44445dt;
        parcel.writeLong(atomicLong != null ? atomicLong.get() : 0L);
        parcel.writeLong(this.f44449i);
        parcel.writeLong(this.f44455w);
        parcel.writeInt(this.f44453mj);
        AtomicInteger atomicInteger = this.f44456y;
        parcel.writeInt(atomicInteger != null ? atomicInteger.get() : -1);
    }

    /* JADX INFO: renamed from: vf */
    public ContentValues m47588vf() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_id", Integer.valueOf(this.f44444a));
        contentValues.put("chunkIndex", Integer.valueOf(this.f44453mj));
        contentValues.put("startOffset", Long.valueOf(this.f44454t));
        contentValues.put("curOffset", Long.valueOf(m47576h()));
        contentValues.put("endOffset", Long.valueOf(this.f44449i));
        contentValues.put("chunkContentLen", Long.valueOf(this.f44455w));
        contentValues.put("hostChunkIndex", Integer.valueOf(m47568a()));
        return contentValues;
    }

    /* JADX INFO: renamed from: vf */
    public void m47592vf(SQLiteStatement sQLiteStatement) {
        if (sQLiteStatement == null) {
            return;
        }
        this.f44451l = 0;
        sQLiteStatement.clearBindings();
        int i = this.f44451l + 1;
        this.f44451l = i;
        sQLiteStatement.bindLong(i, this.f44444a);
        int i2 = this.f44451l + 1;
        this.f44451l = i2;
        sQLiteStatement.bindLong(i2, this.f44453mj);
        int i3 = this.f44451l + 1;
        this.f44451l = i3;
        sQLiteStatement.bindLong(i3, this.f44454t);
        int i4 = this.f44451l + 1;
        this.f44451l = i4;
        sQLiteStatement.bindLong(i4, m47576h());
        int i5 = this.f44451l + 1;
        this.f44451l = i5;
        sQLiteStatement.bindLong(i5, this.f44449i);
        int i6 = this.f44451l + 1;
        this.f44451l = i6;
        sQLiteStatement.bindLong(i6, this.f44455w);
        int i7 = this.f44451l + 1;
        this.f44451l = i7;
        sQLiteStatement.bindLong(i7, m47568a());
    }

    /* JADX INFO: renamed from: a */
    public int m47568a() {
        AtomicInteger atomicInteger = this.f44456y;
        if (atomicInteger == null) {
            return -1;
        }
        return atomicInteger.get();
    }

    /* JADX INFO: renamed from: vf */
    public void m47590vf(int i) {
        AtomicInteger atomicInteger = this.f44456y;
        if (atomicInteger == null) {
            this.f44456y = new AtomicInteger(i);
        } else {
            atomicInteger.set(i);
        }
    }

    /* JADX INFO: renamed from: t */
    public boolean m47586t() {
        AtomicBoolean atomicBoolean = this.f44448h;
        if (atomicBoolean == null) {
            return false;
        }
        return atomicBoolean.get();
    }

    /* JADX INFO: renamed from: vf */
    public void m47593vf(RunnableC7953a runnableC7953a) {
        this.f44452lg = runnableC7953a;
        m47578jq();
    }

    /* JADX INFO: renamed from: vf */
    public void m47596vf(boolean z) {
        AtomicBoolean atomicBoolean = this.f44448h;
        if (atomicBoolean == null) {
            this.f44448h = new AtomicBoolean(z);
        } else {
            atomicBoolean.set(z);
        }
        this.f44452lg = null;
    }

    /* JADX INFO: renamed from: vf */
    public void m47594vf(C9876a c9876a) {
        this.f44457z = c9876a;
        if (c9876a != null) {
            m47590vf(c9876a.m47587tn());
        }
    }

    /* JADX INFO: renamed from: dt */
    public boolean m47573dt() {
        return m47568a() == -1;
    }

    /* JADX INFO: renamed from: i */
    public C9876a m47577i() {
        C9876a c9876a = !m47573dt() ? this.f44457z : this;
        if (c9876a == null || !c9876a.m47597w()) {
            return null;
        }
        return c9876a.m47582mj().get(0);
    }

    /* JADX INFO: renamed from: w */
    public boolean m47597w() {
        List<C9876a> list = this.f44446fo;
        return list != null && list.size() > 0;
    }

    /* JADX INFO: renamed from: vf */
    public void m47595vf(List<C9876a> list) {
        this.f44446fo = list;
    }

    /* JADX INFO: renamed from: mj */
    public List<C9876a> m47582mj() {
        return this.f44446fo;
    }

    /* JADX INFO: renamed from: y */
    public boolean m47598y() {
        C9876a c9876a = this.f44457z;
        if (c9876a == null) {
            return true;
        }
        if (!c9876a.m47597w()) {
            return false;
        }
        for (int i = 0; i < this.f44457z.m47582mj().size(); i++) {
            C9876a c9876a2 = this.f44457z.m47582mj().get(i);
            if (c9876a2 != null) {
                int iIndexOf = this.f44457z.m47582mj().indexOf(this);
                if (iIndexOf > i && !c9876a2.m47575g()) {
                    return false;
                }
                if (iIndexOf == i) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m47571a(boolean z) {
        this.f44450ju = z;
    }

    /* JADX INFO: renamed from: g */
    public boolean m47575g() {
        long j = this.f44454t;
        if (m47573dt()) {
            long j2 = this.f44447g;
            if (j2 > this.f44454t) {
                j = j2;
            }
        }
        return m47576h() - j >= this.f44455w;
    }

    /* JADX INFO: renamed from: fo */
    public long m47574fo() {
        C9876a c9876a = this.f44457z;
        if (c9876a != null && c9876a.m47582mj() != null) {
            int iIndexOf = this.f44457z.m47582mj().indexOf(this);
            boolean z = false;
            for (int i = 0; i < this.f44457z.m47582mj().size(); i++) {
                C9876a c9876a2 = this.f44457z.m47582mj().get(i);
                if (c9876a2 != null) {
                    if (z) {
                        return c9876a2.m47576h();
                    }
                    if (iIndexOf == i) {
                        z = true;
                    }
                }
            }
        }
        return -1L;
    }

    /* JADX INFO: renamed from: a */
    public void m47569a(int i) {
        this.f44444a = i;
    }

    /* JADX INFO: renamed from: t */
    public void m47585t(int i) {
        this.f44453mj = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m47591vf(long j) {
        this.f44455w = j;
    }

    /* JADX INFO: renamed from: z */
    public int m47599z() {
        return this.f44444a;
    }

    /* JADX INFO: renamed from: l */
    public long m47580l() {
        return this.f44454t;
    }

    /* JADX INFO: renamed from: ju */
    public long m47579ju() {
        AtomicLong atomicLong = this.f44445dt;
        if (atomicLong != null) {
            return atomicLong.get();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: h */
    public long m47576h() {
        if (m47573dt() && m47597w()) {
            long jM47579ju = 0;
            for (int i = 0; i < this.f44446fo.size(); i++) {
                C9876a c9876a = this.f44446fo.get(i);
                if (c9876a != null) {
                    if (!c9876a.m47575g()) {
                        return c9876a.m47579ju();
                    }
                    if (jM47579ju < c9876a.m47579ju()) {
                        jM47579ju = c9876a.m47579ju();
                    }
                }
            }
            return jM47579ju;
        }
        return m47579ju();
    }

    /* JADX INFO: renamed from: a */
    public void m47570a(long j) {
        AtomicLong atomicLong = this.f44445dt;
        if (atomicLong != null) {
            atomicLong.set(j);
        } else {
            this.f44445dt = new AtomicLong(j);
        }
    }

    /* JADX INFO: renamed from: lg */
    public long m47581lg() {
        long jM47576h = m47576h() - this.f44454t;
        if (m47597w()) {
            jM47576h = 0;
            for (int i = 0; i < this.f44446fo.size(); i++) {
                C9876a c9876a = this.f44446fo.get(i);
                if (c9876a != null) {
                    jM47576h += c9876a.m47576h() - c9876a.m47580l();
                }
            }
        }
        return jM47576h;
    }

    /* JADX INFO: renamed from: qa */
    public long m47583qa() {
        return this.f44449i;
    }

    /* JADX INFO: renamed from: cz */
    public long m47572cz() {
        return this.f44455w;
    }

    /* JADX INFO: renamed from: jq */
    public void m47578jq() {
        this.f44447g = m47576h();
    }

    /* JADX INFO: renamed from: t */
    public long m47584t(boolean z) {
        long jM47576h = m47576h();
        long j = this.f44455w;
        long j2 = this.f44447g;
        long j3 = j - (jM47576h - j2);
        if (!z && jM47576h == j2) {
            j3 = j - (jM47576h - this.f44454t);
        }
        C8763vf.m40734a("DownloadChunk", "contentLength:" + this.f44455w + " curOffset:" + m47576h() + " oldOffset:" + this.f44447g + " retainLen:" + j3);
        if (j3 < 0) {
            return 0L;
        }
        return j3;
    }

    /* JADX INFO: renamed from: vf */
    public List<C9876a> m47589vf(int i, long j) {
        C9876a c9876a;
        long jM47583qa;
        long jM47580l;
        long j2;
        long j3;
        C9876a c9876a2 = this;
        int i2 = i;
        if (!m47573dt() || m47597w()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        long jM47579ju = m47579ju();
        long jM47584t = c9876a2.m47584t(true);
        long j4 = jM47584t / ((long) i2);
        C8763vf.m40734a(f44443vf, "retainLen:" + jM47584t + " divideChunkForReuse chunkSize:" + j4 + " current host downloadChunk index:" + c9876a2.f44453mj);
        int i3 = 0;
        while (i3 < i2) {
            if (i3 == 0) {
                jM47580l = m47580l();
            } else {
                int i4 = i2 - 1;
                if (i3 == i4) {
                    long jM47583qa2 = m47583qa();
                    j2 = jM47583qa2;
                    j3 = jM47583qa2 > jM47579ju ? (jM47583qa2 - jM47579ju) + 1 : jM47584t - (((long) i4) * j4);
                    jM47580l = jM47579ju;
                    long j5 = jM47584t;
                    long j6 = j3;
                    C9876a c9876aM47617vf = new vf(c9876a2.f44444a).m47614vf((-i3) - 1).m47615vf(jM47580l).m47610a(jM47579ju).m47612i(jM47579ju).m47613t(j2).m47611dt(j6).m47616vf(c9876a2).m47617vf();
                    C8763vf.m40734a(f44443vf, "divide sub chunk : " + i3 + " startOffset:" + jM47580l + " curOffset:" + jM47579ju + " endOffset:" + j2 + " contentLen:" + j6);
                    arrayList.add(c9876aM47617vf);
                    jM47579ju += j4;
                    i3++;
                    c9876a2 = this;
                    i2 = i;
                    jM47584t = j5;
                } else {
                    jM47580l = jM47579ju;
                }
            }
            j2 = (jM47579ju + j4) - 1;
            j3 = j4;
            long j52 = jM47584t;
            long j62 = j3;
            C9876a c9876aM47617vf2 = new vf(c9876a2.f44444a).m47614vf((-i3) - 1).m47615vf(jM47580l).m47610a(jM47579ju).m47612i(jM47579ju).m47613t(j2).m47611dt(j62).m47616vf(c9876a2).m47617vf();
            C8763vf.m40734a(f44443vf, "divide sub chunk : " + i3 + " startOffset:" + jM47580l + " curOffset:" + jM47579ju + " endOffset:" + j2 + " contentLen:" + j62);
            arrayList.add(c9876aM47617vf2);
            jM47579ju += j4;
            i3++;
            c9876a2 = this;
            i2 = i;
            jM47584t = j52;
        }
        long jM47572cz = 0;
        for (int size = arrayList.size() - 1; size > 0; size--) {
            C9876a c9876a3 = arrayList.get(size);
            if (c9876a3 != null) {
                jM47572cz += c9876a3.m47572cz();
            }
        }
        C8763vf.m40734a(f44443vf, "reuseChunkContentLen:".concat(String.valueOf(jM47572cz)));
        C9876a c9876a4 = arrayList.get(0);
        if (c9876a4 != null) {
            if (m47583qa() == 0) {
                jM47583qa = j - m47580l();
            } else {
                jM47583qa = (m47583qa() - m47580l()) + 1;
            }
            c9876a4.m47591vf(jM47583qa - jM47572cz);
            c9876a = this;
            c9876a4.m47585t(c9876a.f44453mj);
            RunnableC7953a runnableC7953a = c9876a.f44452lg;
            if (runnableC7953a != null) {
                runnableC7953a.m35408vf(c9876a4.m47583qa(), m47572cz() - jM47572cz);
            }
        } else {
            c9876a = this;
        }
        c9876a.m47595vf(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: tn */
    public int m47587tn() {
        return this.f44453mj;
    }

    /* JADX INFO: renamed from: com.byazt.s.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, LogType.UNEXP_OTHER, 108})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public long f44458a;

        /* JADX INFO: renamed from: dt */
        public long f44459dt;

        /* JADX INFO: renamed from: i */
        public long f44460i;

        /* JADX INFO: renamed from: mj */
        public long f44461mj;

        /* JADX INFO: renamed from: t */
        public long f44462t;

        /* JADX INFO: renamed from: vf */
        public int f44463vf;

        /* JADX INFO: renamed from: w */
        public int f44464w;

        /* JADX INFO: renamed from: y */
        public C9876a f44465y;

        public vf(int i) {
            this.f44463vf = i;
        }

        /* JADX INFO: renamed from: vf */
        public vf m47615vf(long j) {
            this.f44458a = j;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m47610a(long j) {
            this.f44462t = j;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m47613t(long j) {
            this.f44459dt = j;
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m47611dt(long j) {
            this.f44460i = j;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m47614vf(int i) {
            this.f44464w = i;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m47616vf(C9876a c9876a) {
            this.f44465y = c9876a;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public vf m47612i(long j) {
            this.f44461mj = j;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C9876a m47617vf() {
            return new C9876a(this);
        }
    }
}
