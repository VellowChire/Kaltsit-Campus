package com.unionpay.tsmservice.mini;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes8.dex */
public interface ITsmProgressCallback extends IInterface {

    public abstract class Stub extends Binder implements ITsmProgressCallback {

        /* JADX INFO: renamed from: com.unionpay.tsmservice.mini.ITsmProgressCallback$Stub$a */
        final class C23883a implements ITsmProgressCallback {

            /* JADX INFO: renamed from: a */
            public static ITsmProgressCallback f75461a;

            /* JADX INFO: renamed from: b */
            private IBinder f75462b;

            public C23883a(IBinder iBinder) {
                this.f75462b = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f75462b;
            }

            @Override // com.unionpay.tsmservice.mini.ITsmProgressCallback
            public final void onProgress(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.unionpay.tsmservice.mini.ITsmProgressCallback");
                    parcelObtain.writeInt(i);
                    if (this.f75462b.transact(1, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onProgress(i);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.unionpay.tsmservice.mini.ITsmProgressCallback");
        }

        public static ITsmProgressCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.unionpay.tsmservice.mini.ITsmProgressCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ITsmProgressCallback)) ? new C23883a(iBinder) : (ITsmProgressCallback) iInterfaceQueryLocalInterface;
        }

        public static ITsmProgressCallback getDefaultImpl() {
            return C23883a.f75461a;
        }

        public static boolean setDefaultImpl(ITsmProgressCallback iTsmProgressCallback) {
            if (C23883a.f75461a != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iTsmProgressCallback == null) {
                return false;
            }
            C23883a.f75461a = iTsmProgressCallback;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.unionpay.tsmservice.mini.ITsmProgressCallback");
                return true;
            }
            parcel.enforceInterface("com.unionpay.tsmservice.mini.ITsmProgressCallback");
            onProgress(parcel.readInt());
            parcel2.writeNoException();
            return true;
        }
    }

    void onProgress(int i);
}
