package com.meishu.sdk.core.oaid.repeackage.com.zui.deviceidservice;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.alipay.sdk.p048m.p082q0.InterfaceC3765a;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.repeackage.com.zui.deviceidservice.a */
/* JADX INFO: compiled from: IDeviceidInterface.java */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16024a extends IInterface {

    /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.repeackage.com.zui.deviceidservice.a$a */
    /* JADX INFO: compiled from: IDeviceidInterface.java */
    public static abstract class a extends Binder implements InterfaceC16024a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int f60023a = 0;

        /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.repeackage.com.zui.deviceidservice.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IDeviceidInterface.java */
        public static class C26184a implements InterfaceC16024a {

            /* JADX INFO: renamed from: a */
            public IBinder f60024a;

            public C26184a(IBinder iBinder) {
                this.f60024a = iBinder;
            }

            @Override // com.meishu.sdk.core.oaid.repeackage.com.zui.deviceidservice.InterfaceC16024a
            /* JADX INFO: renamed from: a */
            public String mo71777a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    if (!this.f60024a.transact(1, parcelObtain, parcelObtain2, 0)) {
                        int i = a.f60023a;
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
                return this.f60024a;
            }

            @Override // com.meishu.sdk.core.oaid.repeackage.com.zui.deviceidservice.InterfaceC16024a
            /* JADX INFO: renamed from: b */
            public boolean mo71778b() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    if (!this.f60024a.transact(3, parcelObtain, parcelObtain2, 0)) {
                        int i = a.f60023a;
                    }
                    parcelObtain2.readException();
                    boolean z = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return z;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    String mo71777a() throws RemoteException;

    /* JADX INFO: renamed from: b */
    boolean mo71778b() throws RemoteException;
}
