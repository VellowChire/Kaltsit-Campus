package com.smartdigimkt.p1369n;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.alipay.sdk.p048m.p082q0.InterfaceC3765a;

/* JADX INFO: renamed from: com.smartdigimkt.n.k0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18281k0 implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f67844a;

    public C18281k0(IBinder iBinder) {
        this.f67844a = iBinder;
    }

    /* JADX INFO: renamed from: a */
    public final String m77323a() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            try {
                parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                this.f67844a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } catch (Exception e) {
                e.printStackTrace();
                parcelObtain2.recycle();
                parcelObtain.recycle();
                return null;
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return null;
    }
}
