package com.beizi.fusion;

import android.os.IBinder;
import android.os.Parcel;
import com.alipay.sdk.p048m.p082q0.InterfaceC3765a;

/* JADX INFO: renamed from: com.beizi.fusion.ah */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6004ah implements InterfaceC6117ch {

    /* JADX INFO: renamed from: a */
    private IBinder f22782a;

    public C6004ah(IBinder iBinder) {
        this.f22782a = iBinder;
    }

    @Override // com.beizi.fusion.InterfaceC6117ch
    /* JADX INFO: renamed from: a */
    public String mo19521a() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            try {
                parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                this.f22782a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } catch (Exception e) {
                AbstractC6556rm.m24193a(e);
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
    public IBinder asBinder() {
        return null;
    }
}
