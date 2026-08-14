package com.smartdigimkt.p1382p0;

import com.smartdigimkt.p1364m0.InterfaceC18200b;

/* JADX INFO: renamed from: com.smartdigimkt.p0.c */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18428c implements InterfaceC18200b {
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "SCTE-35 splice command: type=".concat(getClass().getSimpleName());
    }
}
