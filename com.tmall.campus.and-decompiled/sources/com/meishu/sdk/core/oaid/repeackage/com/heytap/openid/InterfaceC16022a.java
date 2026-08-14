package com.meishu.sdk.core.oaid.repeackage.com.heytap.openid;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.repeackage.com.heytap.openid.a */
/* JADX INFO: compiled from: IOpenID.java */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16022a extends IInterface {

    /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.repeackage.com.heytap.openid.a$a */
    /* JADX INFO: compiled from: IOpenID.java */
    public static abstract class a extends Binder implements InterfaceC16022a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int f60019a = 0;

        /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.repeackage.com.heytap.openid.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IOpenID.java */
        public static class C26182a implements InterfaceC16022a {

            /* JADX INFO: renamed from: a */
            public IBinder f60020a;

            public C26182a(IBinder iBinder) {
                this.f60020a = iBinder;
            }

            @Override // com.meishu.sdk.core.oaid.repeackage.com.heytap.openid.InterfaceC16022a
            /* JADX INFO: renamed from: a */
            public String mo71775a(String str, String str2, String str3) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    if (!this.f60020a.transact(1, parcelObtain, parcelObtain2, 0)) {
                        int i = a.f60019a;
                    }
                    parcelObtain2.readException();
                    String string = parcelObtain2.readString();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return string;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f60020a;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    String mo71775a(String str, String str2, String str3) throws RemoteException;
}
