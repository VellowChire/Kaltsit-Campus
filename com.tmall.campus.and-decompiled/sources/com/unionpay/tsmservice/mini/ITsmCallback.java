package com.unionpay.tsmservice.mini;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes8.dex */
public interface ITsmCallback extends IInterface {

    public abstract class Stub extends Binder implements ITsmCallback {
        private static final String DESCRIPTOR = "com.unionpay.tsmservice.mini.ITsmCallback";
        static final int TRANSACTION_onError = 2;
        static final int TRANSACTION_onResult = 1;

        /* JADX INFO: renamed from: com.unionpay.tsmservice.mini.ITsmCallback$Stub$a */
        final class C23882a implements ITsmCallback {

            /* JADX INFO: renamed from: a */
            public static ITsmCallback f75459a;

            /* JADX INFO: renamed from: b */
            private IBinder f75460b;

            public C23882a(IBinder iBinder) {
                this.f75460b = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f75460b;
            }

            @Override // com.unionpay.tsmservice.mini.ITsmCallback
            public final void onError(String str, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (this.f75460b.transact(2, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onError(str, str2);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.unionpay.tsmservice.mini.ITsmCallback
            public final void onResult(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f75460b.transact(1, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onResult(bundle);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ITsmCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ITsmCallback)) ? new C23882a(iBinder) : (ITsmCallback) iInterfaceQueryLocalInterface;
        }

        public static ITsmCallback getDefaultImpl() {
            return C23882a.f75459a;
        }

        public static boolean setDefaultImpl(ITsmCallback iTsmCallback) {
            if (C23882a.f75459a != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iTsmCallback == null) {
                return false;
            }
            C23882a.f75459a = iTsmCallback;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                onResult(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            } else {
                if (i != 2) {
                    if (i != 1598968902) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel2.writeString(DESCRIPTOR);
                    return true;
                }
                parcel.enforceInterface(DESCRIPTOR);
                onError(parcel.readString(), parcel.readString());
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void onError(String str, String str2);

    void onResult(Bundle bundle);
}
