package com.kwad.sdk.core.p1113e.p1115b;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.sdk.core.e.b.f */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC15035f extends IInterface {
    String getSerID(String str, String str2, String str3);

    /* JADX INFO: renamed from: com.kwad.sdk.core.e.b.f$a */
    public static final class a implements InterfaceC15035f {
        private IBinder aUQ;

        public a(IBinder iBinder) {
            this.aUQ = iBinder;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.aUQ;
        }

        @Override // com.kwad.sdk.core.p1113e.p1115b.InterfaceC15035f
        public final String getSerID(String str, String str2, String str3) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                try {
                    parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    this.aUQ.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } catch (Exception e) {
                    C14994c.printStackTrace(e);
                    parcelObtain.recycle();
                    parcelObtain2.recycle();
                    return null;
                }
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        }
    }
}
