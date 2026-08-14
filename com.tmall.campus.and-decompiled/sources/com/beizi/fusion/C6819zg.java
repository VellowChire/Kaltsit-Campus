package com.beizi.fusion;

import android.os.IBinder;
import android.os.Parcel;
import com.alipay.sdk.p048m.p082q0.InterfaceC3765a;

/* JADX INFO: renamed from: com.beizi.fusion.zg */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6819zg implements InterfaceC6089bh {

    /* JADX INFO: renamed from: a */
    private IBinder f28007a;

    public C6819zg(IBinder iBinder) {
        this.f28007a = iBinder;
    }

    @Override // com.beizi.fusion.InterfaceC6089bh
    /* JADX INFO: renamed from: a */
    public String mo20143a() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            try {
                parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                this.f28007a.transact(1, parcelObtain, parcelObtain2, 0);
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
    public IBinder asBinder() {
        return null;
    }
}
