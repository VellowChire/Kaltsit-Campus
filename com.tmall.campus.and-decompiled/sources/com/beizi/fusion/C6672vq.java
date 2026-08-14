package com.beizi.fusion;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: com.beizi.fusion.vq */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6672vq implements InterfaceC6773xq {

    /* JADX INFO: renamed from: a */
    private IBinder f26893a;

    public C6672vq(IBinder iBinder) {
        this.f26893a = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f26893a;
    }

    @Override // com.beizi.fusion.InterfaceC6773xq
    public String getOAID() {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
            this.f26893a.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            string = parcelObtain2.readString();
        } catch (Throwable unused) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            string = null;
        }
        parcelObtain2.recycle();
        parcelObtain.recycle();
        return string;
    }
}
