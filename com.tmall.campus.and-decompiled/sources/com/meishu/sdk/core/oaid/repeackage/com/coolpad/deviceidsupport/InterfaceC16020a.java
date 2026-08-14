package com.meishu.sdk.core.oaid.repeackage.com.coolpad.deviceidsupport;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.repeackage.com.coolpad.deviceidsupport.a */
/* JADX INFO: compiled from: IDeviceIdManager.java */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16020a extends IInterface {

    /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.repeackage.com.coolpad.deviceidsupport.a$a */
    /* JADX INFO: compiled from: IDeviceIdManager.java */
    public static abstract class a extends Binder implements InterfaceC16020a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int f60015a = 0;

        /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.repeackage.com.coolpad.deviceidsupport.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IDeviceIdManager.java */
        public static class C26180a implements InterfaceC16020a {

            /* JADX INFO: renamed from: a */
            public IBinder f60016a;

            public C26180a(IBinder iBinder) {
                this.f60016a = iBinder;
            }

            @Override // com.meishu.sdk.core.oaid.repeackage.com.coolpad.deviceidsupport.InterfaceC16020a
            /* JADX INFO: renamed from: a */
            public String mo71772a(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    parcelObtain.writeString(str);
                    if (!this.f60016a.transact(2, parcelObtain, parcelObtain2, 0)) {
                        int i = a.f60015a;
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
                return this.f60016a;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    String mo71772a(String str) throws RemoteException;
}
