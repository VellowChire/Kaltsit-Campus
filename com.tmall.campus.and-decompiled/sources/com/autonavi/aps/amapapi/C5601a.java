package com.autonavi.aps.amapapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.a */
/* JADX INFO: compiled from: AMapLocationStaticsEntity.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5601a implements Parcelable {
    public static final Parcelable.Creator<C5601a> CREATOR = new Parcelable.Creator<C5601a>() { // from class: com.autonavi.aps.amapapi.a.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ C5601a createFromParcel(Parcel parcel) {
            return m17250a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ C5601a[] newArray(int i) {
            return m17251a(i);
        }

        /* JADX INFO: renamed from: a */
        private static C5601a m17250a(Parcel parcel) {
            C5601a c5601a = new C5601a();
            c5601a.m17240c(parcel.readString());
            c5601a.m17243d(parcel.readString());
            c5601a.m17245e(parcel.readString());
            c5601a.m17247f(parcel.readString());
            c5601a.m17237b(parcel.readString());
            c5601a.m17239c(parcel.readLong());
            c5601a.m17242d(parcel.readLong());
            c5601a.m17233a(parcel.readLong());
            c5601a.m17236b(parcel.readLong());
            c5601a.m17234a(parcel.readString());
            return c5601a;
        }

        /* JADX INFO: renamed from: a */
        private static C5601a[] m17251a(int i) {
            return new C5601a[i];
        }
    };

    /* JADX INFO: renamed from: e */
    private String f20480e;

    /* JADX INFO: renamed from: f */
    private String f20481f;

    /* JADX INFO: renamed from: a */
    private long f20476a = 0;

    /* JADX INFO: renamed from: b */
    private long f20477b = 0;

    /* JADX INFO: renamed from: c */
    private long f20478c = 0;

    /* JADX INFO: renamed from: d */
    private long f20479d = 0;

    /* JADX INFO: renamed from: g */
    private String f20482g = AtomString.ATOM_EXT_first;

    /* JADX INFO: renamed from: h */
    private String f20483h = "";

    /* JADX INFO: renamed from: i */
    private String f20484i = "";

    /* JADX INFO: renamed from: j */
    private String f20485j = null;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public final long m17232a() {
        long j = this.f20479d;
        long j2 = this.f20478c;
        if (j - j2 <= 0) {
            return 0L;
        }
        return j - j2;
    }

    /* JADX INFO: renamed from: b */
    public final String m17235b() {
        return this.f20484i;
    }

    /* JADX INFO: renamed from: a */
    public final void m17234a(String str) {
        this.f20484i = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m17233a(long j) {
        this.f20478c = j;
    }

    /* JADX INFO: renamed from: b */
    public final void m17236b(long j) {
        this.f20479d = j;
    }

    /* JADX INFO: renamed from: c */
    public final void m17239c(long j) {
        this.f20476a = j;
    }

    /* JADX INFO: renamed from: d */
    public final void m17242d(long j) {
        this.f20477b = j;
    }

    /* JADX INFO: renamed from: c */
    public final String m17238c() {
        return this.f20485j;
    }

    /* JADX INFO: renamed from: b */
    public final void m17237b(String str) {
        this.f20485j = str;
    }

    /* JADX INFO: renamed from: d */
    public final String m17241d() {
        return this.f20480e;
    }

    /* JADX INFO: renamed from: c */
    public final void m17240c(String str) {
        this.f20480e = str;
    }

    /* JADX INFO: renamed from: e */
    public final String m17244e() {
        return this.f20481f;
    }

    /* JADX INFO: renamed from: d */
    public final void m17243d(String str) {
        this.f20481f = str;
    }

    /* JADX INFO: renamed from: f */
    public final String m17246f() {
        return this.f20482g;
    }

    /* JADX INFO: renamed from: e */
    public final void m17245e(String str) {
        this.f20482g = str;
    }

    /* JADX INFO: renamed from: g */
    public final String m17248g() {
        return this.f20483h;
    }

    /* JADX INFO: renamed from: f */
    public final void m17247f(String str) {
        this.f20483h = str;
    }

    /* JADX INFO: renamed from: h */
    public final long m17249h() {
        long j = this.f20477b;
        long j2 = this.f20476a;
        if (j <= j2) {
            return 0L;
        }
        return j - j2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        try {
            parcel.writeString(this.f20480e);
            parcel.writeString(this.f20481f);
            parcel.writeString(this.f20482g);
            parcel.writeString(this.f20483h);
            parcel.writeString(this.f20485j);
            parcel.writeLong(this.f20476a);
            parcel.writeLong(this.f20477b);
            parcel.writeLong(this.f20478c);
            parcel.writeLong(this.f20479d);
            parcel.writeString(this.f20484i);
        } catch (Throwable unused) {
        }
    }
}
