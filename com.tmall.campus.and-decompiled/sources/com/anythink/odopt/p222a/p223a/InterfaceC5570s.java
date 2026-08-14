package com.anythink.odopt.p222a.p223a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.alipay.sdk.p048m.p070k0.InterfaceC3720a;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.s */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5570s extends IInterface {

    /* JADX INFO: renamed from: com.anythink.odopt.a.a.s$a */
    public static class a implements InterfaceC5570s {

        /* JADX INFO: renamed from: a */
        private IBinder f20275a;

        public a(IBinder iBinder) {
            this.f20275a = iBinder;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.f20275a;
        }

        /* JADX INFO: renamed from: a */
        public final String m17127a() {
            String string;
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken(InterfaceC3720a.a.f5171a);
                this.f20275a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                string = parcelObtain2.readString();
            } catch (Throwable th) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                th.printStackTrace();
                string = null;
            }
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return string;
        }
    }
}
