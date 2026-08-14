package com.smartdigimkt.p1382p0;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.smartdigimkt.p0.n */
/* JADX INFO: loaded from: classes6.dex */
public final class C18439n implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return new C18440o(0, parcel.readLong(), parcel.readLong());
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new C18440o[i];
    }
}
