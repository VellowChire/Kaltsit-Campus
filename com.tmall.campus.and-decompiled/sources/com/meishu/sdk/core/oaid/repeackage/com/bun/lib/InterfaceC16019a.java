package com.meishu.sdk.core.oaid.repeackage.com.bun.lib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.repeackage.com.bun.lib.a */
/* JADX INFO: compiled from: MsaIdInterface.java */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16019a extends IInterface {

    /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.repeackage.com.bun.lib.a$a */
    /* JADX INFO: compiled from: MsaIdInterface.java */
    public static abstract class a extends Binder implements InterfaceC16019a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int f60013a = 0;

        /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.repeackage.com.bun.lib.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MsaIdInterface.java */
        public static class C26179a implements InterfaceC16019a {

            /* JADX INFO: renamed from: a */
            public IBinder f60014a;

            public C26179a(IBinder iBinder) {
                this.f60014a = iBinder;
            }

            @Override // com.meishu.sdk.core.oaid.repeackage.com.bun.lib.InterfaceC16019a
            /* JADX INFO: renamed from: a */
            public String mo71770a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                    if (!this.f60014a.transact(3, parcelObtain, parcelObtain2, 0)) {
                        int i = a.f60013a;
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
                return this.f60014a;
            }

            @Override // com.meishu.sdk.core.oaid.repeackage.com.bun.lib.InterfaceC16019a
            /* JADX INFO: renamed from: d */
            public boolean mo71771d() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                    if (!this.f60014a.transact(1, parcelObtain, parcelObtain2, 0)) {
                        int i = a.f60013a;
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
    String mo71770a() throws RemoteException;

    /* JADX INFO: renamed from: d */
    boolean mo71771d() throws RemoteException;
}
