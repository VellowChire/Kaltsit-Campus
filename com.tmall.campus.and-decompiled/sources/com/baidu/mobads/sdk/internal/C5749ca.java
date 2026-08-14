package com.baidu.mobads.sdk.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.ca */
/* JADX INFO: loaded from: classes2.dex */
class C5749ca implements Parcelable.Creator<C5747bz> {
    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C5747bz createFromParcel(Parcel parcel) {
        return new C5747bz(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C5747bz[] newArray(int i) {
        return new C5747bz[i];
    }
}
