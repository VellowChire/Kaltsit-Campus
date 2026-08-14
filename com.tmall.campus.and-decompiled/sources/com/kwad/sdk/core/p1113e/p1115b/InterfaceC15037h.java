package com.kwad.sdk.core.p1113e.p1115b;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.sdk.core.e.b.h */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC15037h extends IInterface {
    String getOAID();

    /* JADX INFO: renamed from: com.kwad.sdk.core.e.b.h$a */
    public static final class a implements InterfaceC15037h {
        private IBinder aUQ;

        public a(IBinder iBinder) {
            this.aUQ = iBinder;
        }

        @Override // com.kwad.sdk.core.p1113e.p1115b.InterfaceC15037h
        public final String getOAID() {
            String string;
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                try {
                    parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                    this.aUQ.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    string = parcelObtain2.readString();
                } catch (Exception e) {
                    C14994c.printStackTrace(e);
                    parcelObtain.recycle();
                    parcelObtain2.recycle();
                    string = null;
                }
                return string;
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.aUQ;
        }
    }
}
