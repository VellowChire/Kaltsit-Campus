package com.kwad.sdk.liteapi.oaid.interfaces;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.annotation.Keep;
import com.alipay.sdk.p048m.p070k0.InterfaceC3720a;
import com.kwad.sdk.liteapi.LiteApiLogger;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public interface SamsungIDInterface extends IInterface {
    String getID();

    /* JADX INFO: renamed from: com.kwad.sdk.liteapi.oaid.interfaces.SamsungIDInterface$a */
    public static class C15431a implements SamsungIDInterface {
        private IBinder aUR;

        public C15431a(IBinder iBinder) {
            this.aUR = iBinder;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.aUR;
        }

        @Override // com.kwad.sdk.liteapi.oaid.interfaces.SamsungIDInterface
        public final String getID() {
            String string;
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3720a.a.f5171a);
                    this.aUR.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    string = parcelObtain2.readString();
                } catch (Exception e) {
                    LiteApiLogger.printStackTrace(e);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    string = null;
                }
                return string;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }
}
