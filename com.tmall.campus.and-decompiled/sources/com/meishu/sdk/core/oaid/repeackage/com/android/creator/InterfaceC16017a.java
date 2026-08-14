package com.meishu.sdk.core.oaid.repeackage.com.android.creator;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.repeackage.com.android.creator.a */
/* JADX INFO: compiled from: IdsSupplier.java */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16017a extends IInterface {

    /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.repeackage.com.android.creator.a$a */
    /* JADX INFO: compiled from: IdsSupplier.java */
    public static abstract class a extends Binder implements InterfaceC16017a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int f60009a = 0;

        /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.repeackage.com.android.creator.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IdsSupplier.java */
        public static class C26177a implements InterfaceC16017a {

            /* JADX INFO: renamed from: a */
            public IBinder f60010a;

            public C26177a(IBinder iBinder) {
                this.f60010a = iBinder;
            }

            @Override // com.meishu.sdk.core.oaid.repeackage.com.android.creator.InterfaceC16017a
            /* JADX INFO: renamed from: a */
            public String mo71767a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.android.creator.IdsSupplier");
                    if (!this.f60010a.transact(3, parcelObtain, parcelObtain2, 0)) {
                        int i = a.f60009a;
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
                return this.f60010a;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    String mo71767a() throws RemoteException;
}
