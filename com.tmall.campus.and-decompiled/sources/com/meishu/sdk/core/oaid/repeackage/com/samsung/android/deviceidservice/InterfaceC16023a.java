package com.meishu.sdk.core.oaid.repeackage.com.samsung.android.deviceidservice;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.alipay.sdk.p048m.p070k0.InterfaceC3720a;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.repeackage.com.samsung.android.deviceidservice.a */
/* JADX INFO: compiled from: IDeviceIdService.java */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16023a extends IInterface {

    /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.repeackage.com.samsung.android.deviceidservice.a$a */
    /* JADX INFO: compiled from: IDeviceIdService.java */
    public static abstract class a extends Binder implements InterfaceC16023a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int f60021a = 0;

        /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.repeackage.com.samsung.android.deviceidservice.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IDeviceIdService.java */
        public static class C26183a implements InterfaceC16023a {

            /* JADX INFO: renamed from: a */
            public IBinder f60022a;

            public C26183a(IBinder iBinder) {
                this.f60022a = iBinder;
            }

            @Override // com.meishu.sdk.core.oaid.repeackage.com.samsung.android.deviceidservice.InterfaceC16023a
            /* JADX INFO: renamed from: a */
            public String mo71776a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3720a.a.f5171a);
                    if (!this.f60022a.transact(1, parcelObtain, parcelObtain2, 0)) {
                        int i = a.f60021a;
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
                return this.f60022a;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    String mo71776a() throws RemoteException;
}
