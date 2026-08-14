package com.meishu.sdk.core.oaid.repeackage.com.google.android.gms.ads.identifier.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.repeackage.com.google.android.gms.ads.identifier.internal.a */
/* JADX INFO: compiled from: IAdvertisingIdService.java */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16021a extends IInterface {

    /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.repeackage.com.google.android.gms.ads.identifier.internal.a$a */
    /* JADX INFO: compiled from: IAdvertisingIdService.java */
    public static abstract class a extends Binder implements InterfaceC16021a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int f60017a = 0;

        /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.repeackage.com.google.android.gms.ads.identifier.internal.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IAdvertisingIdService.java */
        public static class C26181a implements InterfaceC16021a {

            /* JADX INFO: renamed from: a */
            public IBinder f60018a;

            public C26181a(IBinder iBinder) {
                this.f60018a = iBinder;
            }

            @Override // com.meishu.sdk.core.oaid.repeackage.com.google.android.gms.ads.identifier.internal.InterfaceC16021a
            /* JADX INFO: renamed from: a */
            public boolean mo71773a(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.f60018a.transact(2, parcelObtain, parcelObtain2, 0)) {
                        int i = a.f60017a;
                    }
                    parcelObtain2.readException();
                    boolean z2 = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return z2;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f60018a;
            }

            @Override // com.meishu.sdk.core.oaid.repeackage.com.google.android.gms.ads.identifier.internal.InterfaceC16021a
            /* JADX INFO: renamed from: c */
            public String mo71774c() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    if (!this.f60018a.transact(1, parcelObtain, parcelObtain2, 0)) {
                        int i = a.f60017a;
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
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo71773a(boolean z) throws RemoteException;

    /* JADX INFO: renamed from: c */
    String mo71774c() throws RemoteException;
}
