package com.smartdigimkt.p1426w0;

import android.os.Parcel;
import android.os.Parcelable;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.w0.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C19148b implements Parcelable {
    public static final Parcelable.Creator<C19148b> CREATOR = new C19147a();

    /* JADX INFO: renamed from: a */
    public final int f70500a;

    /* JADX INFO: renamed from: b */
    public final int f70501b;

    /* JADX INFO: renamed from: c */
    public final int f70502c;

    /* JADX INFO: renamed from: d */
    public final byte[] f70503d;

    /* JADX INFO: renamed from: e */
    public int f70504e;

    public C19148b(Parcel parcel) {
        this.f70500a = parcel.readInt();
        this.f70501b = parcel.readInt();
        this.f70502c = parcel.readInt();
        int i = AbstractC19100t.f70365a;
        this.f70503d = parcel.readInt() != 0 ? parcel.createByteArray() : null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C19148b.class != obj.getClass()) {
            return false;
        }
        C19148b c19148b = (C19148b) obj;
        return this.f70500a == c19148b.f70500a && this.f70501b == c19148b.f70501b && this.f70502c == c19148b.f70502c && Arrays.equals(this.f70503d, c19148b.f70503d);
    }

    public final int hashCode() {
        if (this.f70504e == 0) {
            this.f70504e = Arrays.hashCode(this.f70503d) + ((((((this.f70500a + 527) * 31) + this.f70501b) * 31) + this.f70502c) * 31);
        }
        return this.f70504e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ColorInfo(");
        sb.append(this.f70500a);
        sb.append(", ");
        sb.append(this.f70501b);
        sb.append(", ");
        sb.append(this.f70502c);
        sb.append(", ");
        sb.append(this.f70503d != null);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f70500a);
        parcel.writeInt(this.f70501b);
        parcel.writeInt(this.f70502c);
        int i2 = this.f70503d != null ? 1 : 0;
        int i3 = AbstractC19100t.f70365a;
        parcel.writeInt(i2);
        byte[] bArr = this.f70503d;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
    }
}
