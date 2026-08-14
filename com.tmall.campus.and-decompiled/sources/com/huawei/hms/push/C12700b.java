package com.huawei.hms.push;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.huawei.hms.push.b */
/* JADX INFO: compiled from: RemoteMessage.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12700b implements Parcelable.Creator<RemoteMessage> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public RemoteMessage createFromParcel(Parcel parcel) {
        return new RemoteMessage(parcel);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public RemoteMessage[] newArray(int i) {
        return new RemoteMessage[i];
    }
}
