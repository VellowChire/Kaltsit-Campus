package com.meishu.sdk.core.oaid.repeackage.com.asus.msa.SupplementaryDID;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.repeackage.com.asus.msa.SupplementaryDID.a */
/* JADX INFO: compiled from: IDidAidlInterface.java */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16018a extends IInterface {

    /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.repeackage.com.asus.msa.SupplementaryDID.a$a */
    /* JADX INFO: compiled from: IDidAidlInterface.java */
    public static abstract class a extends Binder implements InterfaceC16018a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int f60011a = 0;

        /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.repeackage.com.asus.msa.SupplementaryDID.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IDidAidlInterface.java */
        public static class C26178a implements InterfaceC16018a {

            /* JADX INFO: renamed from: a */
            public IBinder f60012a;

            public C26178a(IBinder iBinder) {
                this.f60012a = iBinder;
            }

            @Override // com.meishu.sdk.core.oaid.repeackage.com.asus.msa.SupplementaryDID.InterfaceC16018a
            /* JADX INFO: renamed from: a */
            public String mo71768a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                    if (!this.f60012a.transact(3, parcelObtain, parcelObtain2, 0)) {
                        int i = a.f60011a;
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
                return this.f60012a;
            }

            @Override // com.meishu.sdk.core.oaid.repeackage.com.asus.msa.SupplementaryDID.InterfaceC16018a
            /* JADX INFO: renamed from: b */
            public boolean mo71769b() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                    if (!this.f60012a.transact(1, parcelObtain, parcelObtain2, 0)) {
                        int i = a.f60011a;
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
    String mo71768a() throws RemoteException;

    /* JADX INFO: renamed from: b */
    boolean mo71769b() throws RemoteException;
}
