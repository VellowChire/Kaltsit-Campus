package com.anythink.odopt.p222a.p223a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.alipay.sdk.p048m.p082q0.InterfaceC3765a;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.v */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5573v extends IInterface {
    /* JADX INFO: renamed from: a */
    String mo17130a();

    /* JADX INFO: renamed from: b */
    String mo17131b();

    /* JADX INFO: renamed from: com.anythink.odopt.a.a.v$a */
    public static class a implements InterfaceC5573v {

        /* JADX INFO: renamed from: a */
        private IBinder f20283a;

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return null;
        }

        public a(IBinder iBinder) {
            this.f20283a = iBinder;
        }

        @Override // com.anythink.odopt.p222a.p223a.InterfaceC5573v
        /* JADX INFO: renamed from: a */
        public final String mo17130a() {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    this.f20283a.transact(1, parcelObtain, parcelObtain2, 0);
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

        @Override // com.anythink.odopt.p222a.p223a.InterfaceC5573v
        /* JADX INFO: renamed from: b */
        public final String mo17131b() {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    this.f20283a.transact(4, parcelObtain, parcelObtain2, 0);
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
    }
}
