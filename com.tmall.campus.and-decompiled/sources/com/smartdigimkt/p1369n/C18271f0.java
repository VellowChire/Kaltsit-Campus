package com.smartdigimkt.p1369n;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: com.smartdigimkt.n.f0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18271f0 implements InterfaceC18275h0 {

    /* JADX INFO: renamed from: a */
    public final IBinder f67834a;

    public C18271f0(IBinder iBinder) {
        this.f67834a = iBinder;
    }

    /* JADX INFO: renamed from: a */
    public final String m77318a(String str, String str2) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.oplus.stdid.IStdID");
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            parcelObtain.writeString("OUID");
            this.f67834a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f67834a;
    }
}
