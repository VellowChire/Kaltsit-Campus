package com.smartdigimkt.p1408t0;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.smartdigimkt.p1395r0.C18555k0;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.t0.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18938d implements Parcelable {

    /* JADX INFO: renamed from: a */
    public final SparseArray f69964a;

    /* JADX INFO: renamed from: b */
    public final SparseBooleanArray f69965b;

    /* JADX INFO: renamed from: c */
    public final String f69966c;

    /* JADX INFO: renamed from: d */
    public final String f69967d;

    /* JADX INFO: renamed from: e */
    public final boolean f69968e;

    /* JADX INFO: renamed from: f */
    public final int f69969f;

    /* JADX INFO: renamed from: g */
    public final int f69970g;

    /* JADX INFO: renamed from: h */
    public final int f69971h;

    /* JADX INFO: renamed from: i */
    public final int f69972i;

    /* JADX INFO: renamed from: j */
    public final boolean f69973j;

    /* JADX INFO: renamed from: k */
    public final int f69974k;

    /* JADX INFO: renamed from: l */
    public final int f69975l;

    /* JADX INFO: renamed from: m */
    public final boolean f69976m;

    /* JADX INFO: renamed from: n */
    public final boolean f69977n;

    /* JADX INFO: renamed from: o */
    public final boolean f69978o;

    /* JADX INFO: renamed from: p */
    public final boolean f69979p;

    /* JADX INFO: renamed from: q */
    public final boolean f69980q;

    /* JADX INFO: renamed from: r */
    public final int f69981r;

    /* JADX INFO: renamed from: s */
    public static final C18938d f69963s = new C18938d();
    public static final Parcelable.Creator<C18938d> CREATOR = new C18937c();

    public C18938d() {
        SparseArray sparseArray = new SparseArray();
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.f69964a = sparseArray;
        this.f69965b = sparseBooleanArray;
        this.f69966c = AbstractC19100t.m78045b(null);
        this.f69967d = AbstractC19100t.m78045b(null);
        this.f69968e = false;
        this.f69969f = 0;
        this.f69977n = false;
        this.f69978o = false;
        this.f69979p = true;
        this.f69970g = Integer.MAX_VALUE;
        this.f69971h = Integer.MAX_VALUE;
        this.f69972i = Integer.MAX_VALUE;
        this.f69973j = true;
        this.f69980q = true;
        this.f69974k = Integer.MAX_VALUE;
        this.f69975l = Integer.MAX_VALUE;
        this.f69976m = true;
        this.f69981r = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18938d.class != obj.getClass()) {
            return false;
        }
        C18938d c18938d = (C18938d) obj;
        if (this.f69968e == c18938d.f69968e && this.f69969f == c18938d.f69969f && this.f69977n == c18938d.f69977n && this.f69978o == c18938d.f69978o && this.f69979p == c18938d.f69979p && this.f69970g == c18938d.f69970g && this.f69971h == c18938d.f69971h && this.f69973j == c18938d.f69973j && this.f69980q == c18938d.f69980q && this.f69976m == c18938d.f69976m && this.f69974k == c18938d.f69974k && this.f69975l == c18938d.f69975l && this.f69972i == c18938d.f69972i && this.f69981r == c18938d.f69981r && TextUtils.equals(this.f69966c, c18938d.f69966c) && TextUtils.equals(this.f69967d, c18938d.f69967d)) {
            SparseBooleanArray sparseBooleanArray = this.f69965b;
            SparseBooleanArray sparseBooleanArray2 = c18938d.f69965b;
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() == size) {
                int i = 0;
                while (true) {
                    if (i >= size) {
                        SparseArray sparseArray = this.f69964a;
                        SparseArray sparseArray2 = c18938d.f69964a;
                        int size2 = sparseArray.size();
                        if (sparseArray2.size() == size2) {
                            for (int i2 = 0; i2 < size2; i2++) {
                                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i2));
                                if (iIndexOfKey >= 0) {
                                    Map map = (Map) sparseArray.valueAt(i2);
                                    Map map2 = (Map) sparseArray2.valueAt(iIndexOfKey);
                                    if (map2.size() == map.size()) {
                                        for (Map.Entry entry : map.entrySet()) {
                                            C18555k0 c18555k0 = (C18555k0) entry.getKey();
                                            if (!map2.containsKey(c18555k0) || !AbstractC19100t.m78043a(entry.getValue(), map2.get(c18555k0))) {
                                            }
                                        }
                                    }
                                }
                            }
                            return true;
                        }
                    } else {
                        if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i)) < 0) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (((((((((((((((((((((((((((this.f69968e ? 1 : 0) * 31) + this.f69969f) * 31) + (this.f69977n ? 1 : 0)) * 31) + (this.f69978o ? 1 : 0)) * 31) + (this.f69979p ? 1 : 0)) * 31) + this.f69970g) * 31) + this.f69971h) * 31) + (this.f69973j ? 1 : 0)) * 31) + (this.f69980q ? 1 : 0)) * 31) + (this.f69976m ? 1 : 0)) * 31) + this.f69974k) * 31) + this.f69975l) * 31) + this.f69972i) * 31) + this.f69981r) * 31;
        String str = this.f69966c;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f69967d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        SparseArray sparseArray = this.f69964a;
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            int iKeyAt = sparseArray.keyAt(i2);
            Map map = (Map) sparseArray.valueAt(i2);
            int size2 = map.size();
            parcel.writeInt(iKeyAt);
            parcel.writeInt(size2);
            for (Map.Entry entry : map.entrySet()) {
                parcel.writeParcelable((Parcelable) entry.getKey(), 0);
                parcel.writeParcelable((Parcelable) entry.getValue(), 0);
            }
        }
        parcel.writeSparseBooleanArray(this.f69965b);
        parcel.writeString(this.f69966c);
        parcel.writeString(this.f69967d);
        parcel.writeInt(this.f69968e ? 1 : 0);
        parcel.writeInt(this.f69969f);
        parcel.writeInt(this.f69977n ? 1 : 0);
        parcel.writeInt(this.f69978o ? 1 : 0);
        parcel.writeInt(this.f69979p ? 1 : 0);
        parcel.writeInt(this.f69970g);
        parcel.writeInt(this.f69971h);
        parcel.writeInt(this.f69972i);
        parcel.writeInt(this.f69973j ? 1 : 0);
        parcel.writeInt(this.f69980q ? 1 : 0);
        parcel.writeInt(this.f69974k);
        parcel.writeInt(this.f69975l);
        parcel.writeInt(this.f69976m ? 1 : 0);
        parcel.writeInt(this.f69981r);
    }

    public C18938d(Parcel parcel) {
        int i = parcel.readInt();
        SparseArray sparseArray = new SparseArray(i);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            HashMap map = new HashMap(i4);
            for (int i5 = 0; i5 < i4; i5++) {
                map.put((C18555k0) parcel.readParcelable(C18555k0.class.getClassLoader()), (C18940f) parcel.readParcelable(C18940f.class.getClassLoader()));
            }
            sparseArray.put(i3, map);
        }
        this.f69964a = sparseArray;
        this.f69965b = parcel.readSparseBooleanArray();
        this.f69966c = parcel.readString();
        this.f69967d = parcel.readString();
        this.f69968e = parcel.readInt() != 0;
        this.f69969f = parcel.readInt();
        this.f69977n = parcel.readInt() != 0;
        this.f69978o = parcel.readInt() != 0;
        this.f69979p = parcel.readInt() != 0;
        this.f69970g = parcel.readInt();
        this.f69971h = parcel.readInt();
        this.f69972i = parcel.readInt();
        this.f69973j = parcel.readInt() != 0;
        this.f69980q = parcel.readInt() != 0;
        this.f69974k = parcel.readInt();
        this.f69975l = parcel.readInt();
        this.f69976m = parcel.readInt() != 0;
        this.f69981r = parcel.readInt();
    }
}
