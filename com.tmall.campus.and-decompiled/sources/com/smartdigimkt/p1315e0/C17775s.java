package com.smartdigimkt.p1315e0;

import android.os.Parcel;
import android.os.Parcelable;
import com.smartdigimkt.p1340i0.C18035d;
import com.smartdigimkt.p1364m0.C18201c;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import com.smartdigimkt.p1426w0.C19148b;
import com.smartdigimkt.p1437y.AbstractC19212g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: com.smartdigimkt.e0.s */
/* JADX INFO: loaded from: classes6.dex */
public final class C17775s implements Parcelable {
    public static final Parcelable.Creator<C17775s> CREATOR = new C17774r();

    /* JADX INFO: renamed from: A */
    public int f65782A;

    /* JADX INFO: renamed from: a */
    public final String f65783a;

    /* JADX INFO: renamed from: b */
    public final int f65784b;

    /* JADX INFO: renamed from: c */
    public final String f65785c;

    /* JADX INFO: renamed from: d */
    public final C18201c f65786d;

    /* JADX INFO: renamed from: e */
    public final String f65787e;

    /* JADX INFO: renamed from: f */
    public final String f65788f;

    /* JADX INFO: renamed from: g */
    public final int f65789g;

    /* JADX INFO: renamed from: h */
    public final List f65790h;

    /* JADX INFO: renamed from: i */
    public final C18035d f65791i;

    /* JADX INFO: renamed from: j */
    public final long f65792j;

    /* JADX INFO: renamed from: k */
    public final int f65793k;

    /* JADX INFO: renamed from: l */
    public final int f65794l;

    /* JADX INFO: renamed from: m */
    public final float f65795m;

    /* JADX INFO: renamed from: n */
    public final int f65796n;

    /* JADX INFO: renamed from: o */
    public final float f65797o;

    /* JADX INFO: renamed from: p */
    public final int f65798p;

    /* JADX INFO: renamed from: q */
    public final byte[] f65799q;

    /* JADX INFO: renamed from: r */
    public final C19148b f65800r;

    /* JADX INFO: renamed from: s */
    public final int f65801s;

    /* JADX INFO: renamed from: t */
    public final int f65802t;

    /* JADX INFO: renamed from: u */
    public final int f65803u;

    /* JADX INFO: renamed from: v */
    public final int f65804v;

    /* JADX INFO: renamed from: w */
    public final int f65805w;

    /* JADX INFO: renamed from: x */
    public final int f65806x;

    /* JADX INFO: renamed from: y */
    public final String f65807y;

    /* JADX INFO: renamed from: z */
    public final int f65808z;

    public C17775s(String str, String str2, String str3, String str4, int i, int i2, int i3, int i4, float f, int i5, float f2, byte[] bArr, int i6, C19148b c19148b, int i7, int i8, int i9, int i10, int i11, int i12, String str5, int i13, long j, List list, C18035d c18035d, C18201c c18201c) {
        this.f65783a = str;
        this.f65787e = str2;
        this.f65788f = str3;
        this.f65785c = str4;
        this.f65784b = i;
        this.f65789g = i2;
        this.f65793k = i3;
        this.f65794l = i4;
        this.f65795m = f;
        int i14 = i5;
        this.f65796n = i14 == -1 ? 0 : i14;
        this.f65797o = f2 == -1.0f ? 1.0f : f2;
        this.f65799q = bArr;
        this.f65798p = i6;
        this.f65800r = c19148b;
        this.f65801s = i7;
        this.f65802t = i8;
        this.f65803u = i9;
        int i15 = i10;
        this.f65804v = i15 == -1 ? 0 : i15;
        this.f65805w = i11 != -1 ? i11 : 0;
        this.f65806x = i12;
        this.f65807y = str5;
        this.f65808z = i13;
        this.f65792j = j;
        this.f65790h = list == null ? Collections.emptyList() : list;
        this.f65791i = c18035d;
        this.f65786d = c18201c;
    }

    /* JADX INFO: renamed from: a */
    public static C17775s m76750a(String str, String str2, int i, int i2, int i3, List list, C18035d c18035d, String str3) {
        return new C17775s(str, null, str2, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, i, i2, i3, -1, -1, 0, str3, -1, LongCompanionObject.MAX_VALUE, list, c18035d, null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C17775s.class != obj.getClass()) {
            return false;
        }
        C17775s c17775s = (C17775s) obj;
        if (this.f65784b == c17775s.f65784b && this.f65789g == c17775s.f65789g && this.f65793k == c17775s.f65793k && this.f65794l == c17775s.f65794l && this.f65795m == c17775s.f65795m && this.f65796n == c17775s.f65796n && this.f65797o == c17775s.f65797o && this.f65798p == c17775s.f65798p && this.f65801s == c17775s.f65801s && this.f65802t == c17775s.f65802t && this.f65803u == c17775s.f65803u && this.f65804v == c17775s.f65804v && this.f65805w == c17775s.f65805w && this.f65792j == c17775s.f65792j && this.f65806x == c17775s.f65806x && AbstractC19100t.m78043a(this.f65783a, c17775s.f65783a) && AbstractC19100t.m78043a(this.f65807y, c17775s.f65807y) && this.f65808z == c17775s.f65808z && AbstractC19100t.m78043a(this.f65787e, c17775s.f65787e) && AbstractC19100t.m78043a(this.f65788f, c17775s.f65788f) && AbstractC19100t.m78043a(this.f65785c, c17775s.f65785c) && AbstractC19100t.m78043a(this.f65791i, c17775s.f65791i) && AbstractC19100t.m78043a(this.f65786d, c17775s.f65786d) && AbstractC19100t.m78043a(this.f65800r, c17775s.f65800r) && Arrays.equals(this.f65799q, c17775s.f65799q) && this.f65790h.size() == c17775s.f65790h.size()) {
            for (int i = 0; i < this.f65790h.size(); i++) {
                if (Arrays.equals((byte[]) this.f65790h.get(i), (byte[]) c17775s.f65790h.get(i))) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (this.f65782A == 0) {
            String str = this.f65783a;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + 527) * 31;
            String str2 = this.f65787e;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f65788f;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f65785c;
            int iHashCode4 = (((((((((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.f65784b) * 31) + this.f65793k) * 31) + this.f65794l) * 31) + this.f65801s) * 31) + this.f65802t) * 31;
            String str5 = this.f65807y;
            int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.f65808z) * 31;
            C18035d c18035d = this.f65791i;
            int iHashCode6 = (iHashCode5 + (c18035d == null ? 0 : c18035d.hashCode())) * 31;
            C18201c c18201c = this.f65786d;
            this.f65782A = iHashCode6 + (c18201c != null ? Arrays.hashCode(c18201c.f67620a) : 0);
        }
        return this.f65782A;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Format(");
        sb.append(this.f65783a);
        sb.append(", ");
        sb.append(this.f65787e);
        sb.append(", ");
        sb.append(this.f65788f);
        sb.append(", ");
        sb.append(this.f65784b);
        sb.append(", ");
        sb.append(this.f65807y);
        sb.append(", [");
        sb.append(this.f65793k);
        sb.append(", ");
        sb.append(this.f65794l);
        sb.append(", ");
        sb.append(this.f65795m);
        sb.append("], [");
        sb.append(this.f65801s);
        sb.append(", ");
        return AbstractC19212g.m78189a(sb, this.f65802t, "])");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f65783a);
        parcel.writeString(this.f65787e);
        parcel.writeString(this.f65788f);
        parcel.writeString(this.f65785c);
        parcel.writeInt(this.f65784b);
        parcel.writeInt(this.f65789g);
        parcel.writeInt(this.f65793k);
        parcel.writeInt(this.f65794l);
        parcel.writeFloat(this.f65795m);
        parcel.writeInt(this.f65796n);
        parcel.writeFloat(this.f65797o);
        int i2 = this.f65799q != null ? 1 : 0;
        int i3 = AbstractC19100t.f70365a;
        parcel.writeInt(i2);
        byte[] bArr = this.f65799q;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
        parcel.writeInt(this.f65798p);
        parcel.writeParcelable(this.f65800r, i);
        parcel.writeInt(this.f65801s);
        parcel.writeInt(this.f65802t);
        parcel.writeInt(this.f65803u);
        parcel.writeInt(this.f65804v);
        parcel.writeInt(this.f65805w);
        parcel.writeInt(this.f65806x);
        parcel.writeString(this.f65807y);
        parcel.writeInt(this.f65808z);
        parcel.writeLong(this.f65792j);
        int size = this.f65790h.size();
        parcel.writeInt(size);
        for (int i4 = 0; i4 < size; i4++) {
            parcel.writeByteArray((byte[]) this.f65790h.get(i4));
        }
        parcel.writeParcelable(this.f65791i, 0);
        parcel.writeParcelable(this.f65786d, 0);
    }

    public C17775s(Parcel parcel) {
        this.f65783a = parcel.readString();
        this.f65787e = parcel.readString();
        this.f65788f = parcel.readString();
        this.f65785c = parcel.readString();
        this.f65784b = parcel.readInt();
        this.f65789g = parcel.readInt();
        this.f65793k = parcel.readInt();
        this.f65794l = parcel.readInt();
        this.f65795m = parcel.readFloat();
        this.f65796n = parcel.readInt();
        this.f65797o = parcel.readFloat();
        int i = AbstractC19100t.f70365a;
        this.f65799q = parcel.readInt() != 0 ? parcel.createByteArray() : null;
        this.f65798p = parcel.readInt();
        this.f65800r = (C19148b) parcel.readParcelable(C19148b.class.getClassLoader());
        this.f65801s = parcel.readInt();
        this.f65802t = parcel.readInt();
        this.f65803u = parcel.readInt();
        this.f65804v = parcel.readInt();
        this.f65805w = parcel.readInt();
        this.f65806x = parcel.readInt();
        this.f65807y = parcel.readString();
        this.f65808z = parcel.readInt();
        this.f65792j = parcel.readLong();
        int i2 = parcel.readInt();
        this.f65790h = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.f65790h.add(parcel.createByteArray());
        }
        this.f65791i = (C18035d) parcel.readParcelable(C18035d.class.getClassLoader());
        this.f65786d = (C18201c) parcel.readParcelable(C18201c.class.getClassLoader());
    }
}
