package com.kwad.components.core.page.widget.p1029a;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.components.core.page.widget.a.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13890e implements Parcelable {
    public static final Parcelable.Creator<C13890e> CREATOR = new Parcelable.Creator<C13890e>() { // from class: com.kwad.components.core.page.widget.a.e.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ C13890e createFromParcel(Parcel parcel) {
            return m64440b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ C13890e[] newArray(int i) {
            return m64441bK(i);
        }

        /* JADX INFO: renamed from: b */
        private static C13890e m64440b(Parcel parcel) {
            return new C13890e(parcel);
        }

        /* JADX INFO: renamed from: bK */
        private static C13890e[] m64441bK(int i) {
            return new C13890e[i];
        }
    };
    public int ahA;
    public boolean ahB;
    public boolean ahC;
    public boolean ahD;
    public int ahE;
    public boolean ahF = true;
    public C13888c ahG;
    public Map<String, String> ahH;
    public boolean ahw;
    public float ahx;
    public float ahy;
    public float ahz;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: vn */
    public final float m64439vn() {
        float f = this.ahy;
        if (f > 0.0f) {
            return f;
        }
        return -1.0f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.ahw ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.ahx);
        parcel.writeFloat(this.ahy);
        parcel.writeFloat(this.ahz);
        parcel.writeInt(this.ahA);
        parcel.writeByte(this.ahB ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.ahC ? (byte) 1 : (byte) 0);
    }

    public C13890e() {
    }

    public C13890e(Parcel parcel) {
        this.ahw = parcel.readByte() != 0;
        this.ahx = parcel.readFloat();
        this.ahy = parcel.readFloat();
        this.ahz = parcel.readFloat();
        this.ahA = parcel.readInt();
        this.ahB = parcel.readByte() != 0;
        this.ahC = parcel.readByte() != 0;
    }
}
