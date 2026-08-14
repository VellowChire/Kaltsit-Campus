package com.beizi.fusion;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.alipay.sdk.p048m.p070k0.InterfaceC3720a;

/* JADX INFO: renamed from: com.beizi.fusion.wm */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6741wm implements IInterface {

    /* JADX INFO: renamed from: a */
    private IBinder f27415a;

    public C6741wm(IBinder iBinder) {
        this.f27415a = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f27415a;
    }

    /* JADX INFO: renamed from: b */
    public String m25490b() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC3720a.a.f5171a);
            this.f27415a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                parcelObtain2.recycle();
                parcelObtain.recycle();
                return null;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }
}
