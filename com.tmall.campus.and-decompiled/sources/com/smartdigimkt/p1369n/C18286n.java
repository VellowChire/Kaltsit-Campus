package com.smartdigimkt.p1369n;

import android.os.IBinder;
import android.os.Parcel;
import com.anythink.odopt.p222a.p223a.InterfaceC5561j;

/* JADX INFO: renamed from: com.smartdigimkt.n.n */
/* JADX INFO: loaded from: classes6.dex */
public final class C18286n implements InterfaceC18288p {

    /* JADX INFO: renamed from: a */
    public final IBinder f67854a;

    public C18286n(IBinder iBinder) {
        this.f67854a = iBinder;
    }

    /* JADX INFO: renamed from: a */
    public final void m77327a(BinderC18289q binderC18289q) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC5561j.f20235a);
            parcelObtain.writeStrongBinder(binderC18289q);
            this.f67854a.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f67854a;
    }
}
