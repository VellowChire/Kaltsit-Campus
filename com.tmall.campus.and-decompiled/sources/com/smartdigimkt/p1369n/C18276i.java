package com.smartdigimkt.p1369n;

import android.os.IBinder;
import android.os.Parcel;
import com.alipay.sdk.p048m.p053c.C3658b;

/* JADX INFO: renamed from: com.smartdigimkt.n.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C18276i implements InterfaceC18280k {

    /* JADX INFO: renamed from: a */
    public final IBinder f67838a;

    public C18276i(IBinder iBinder) {
        this.f67838a = iBinder;
    }

    /* JADX INFO: renamed from: a */
    public final String m77320a() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(C3658b.f4934a);
            this.f67838a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f67838a;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m77321b() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(C3658b.f4934a);
            this.f67838a.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
