package com.huawei.hms.core.aidl;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.huawei.hms.core.aidl.b */
/* JADX INFO: compiled from: DataBuffer.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12549b implements Parcelable {
    public static final Parcelable.Creator<C12549b> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public String f53107a;

    /* JADX INFO: renamed from: b */
    public Bundle f53108b;

    /* JADX INFO: renamed from: c */
    private int f53109c;

    /* JADX INFO: renamed from: d */
    private Bundle f53110d;

    /* JADX INFO: renamed from: com.huawei.hms.core.aidl.b$a */
    /* JADX INFO: compiled from: DataBuffer.java */
    public static class a implements Parcelable.Creator<C12549b> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public C12549b createFromParcel(Parcel parcel) {
            return new C12549b(parcel, (a) null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public C12549b[] newArray(int i) {
            return new C12549b[i];
        }
    }

    public /* synthetic */ C12549b(Parcel parcel, a aVar) {
        this(parcel);
    }

    /* JADX INFO: renamed from: a */
    private static ClassLoader m56410a(Class cls) {
        return cls.getClassLoader();
    }

    /* JADX INFO: renamed from: b */
    public int m56414b() {
        return this.f53110d == null ? 0 : 1;
    }

    /* JADX INFO: renamed from: c */
    public int m56415c() {
        return this.f53109c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f53109c);
        parcel.writeString(this.f53107a);
        parcel.writeBundle(this.f53108b);
        parcel.writeBundle(this.f53110d);
    }

    private C12549b(Parcel parcel) {
        this.f53108b = null;
        this.f53109c = 1;
        this.f53110d = null;
        m56411a(parcel);
    }

    /* JADX INFO: renamed from: a */
    public C12549b m56413a(Bundle bundle) {
        this.f53110d = bundle;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public Bundle m56412a() {
        return this.f53110d;
    }

    /* JADX INFO: renamed from: a */
    private void m56411a(Parcel parcel) {
        this.f53109c = parcel.readInt();
        this.f53107a = parcel.readString();
        this.f53108b = parcel.readBundle(m56410a(Bundle.class));
        this.f53110d = parcel.readBundle(m56410a(Bundle.class));
    }

    public C12549b() {
        this.f53108b = null;
        this.f53109c = 1;
        this.f53110d = null;
    }

    public C12549b(String str, int i) {
        this.f53108b = null;
        this.f53110d = null;
        this.f53107a = str;
        this.f53109c = i;
    }
}
