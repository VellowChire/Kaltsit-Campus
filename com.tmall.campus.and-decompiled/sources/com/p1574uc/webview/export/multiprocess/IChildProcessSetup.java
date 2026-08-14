package com.p1574uc.webview.export.multiprocess;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public interface IChildProcessSetup extends IInterface {
    public static final String DESCRIPTOR = "com.uc.webview.export.multiprocess.IChildProcessSetup";

    IBinder preSetupConnection(Bundle bundle) throws RemoteException;

    /* JADX INFO: compiled from: U4Source */
    @Api
    public static abstract class Stub extends Binder implements IChildProcessSetup {
        static final int TRANSACTION_preSetupConnection = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IChildProcessSetup.DESCRIPTOR);
        }

        public static IChildProcessSetup asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IChildProcessSetup.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IChildProcessSetup)) {
                return (IChildProcessSetup) iInterfaceQueryLocalInterface;
            }
            return new C23730a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString(IChildProcessSetup.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                parcel.enforceInterface(IChildProcessSetup.DESCRIPTOR);
                IBinder iBinderPreSetupConnection = preSetupConnection(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(iBinderPreSetupConnection);
                return true;
            }
            return super.onTransact(i, parcel, parcel2, i2);
        }

        /* JADX INFO: renamed from: com.uc.webview.export.multiprocess.IChildProcessSetup$Stub$a */
        /* JADX INFO: compiled from: U4Source */
        public static class C23730a implements IChildProcessSetup {

            /* JADX INFO: renamed from: a */
            public static IChildProcessSetup f74210a;

            /* JADX INFO: renamed from: b */
            private IBinder f74211b;

            public C23730a(IBinder iBinder) {
                this.f74211b = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f74211b;
            }

            @Override // com.p1574uc.webview.export.multiprocess.IChildProcessSetup
            public final IBinder preSetupConnection(Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IChildProcessSetup.DESCRIPTOR);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f74211b.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        IBinder iBinderPreSetupConnection = Stub.getDefaultImpl().preSetupConnection(bundle);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return iBinderPreSetupConnection;
                    }
                    parcelObtain2.readException();
                    IBinder strongBinder = parcelObtain2.readStrongBinder();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return strongBinder;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        public static boolean setDefaultImpl(IChildProcessSetup iChildProcessSetup) {
            if (C23730a.f74210a != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iChildProcessSetup == null) {
                return false;
            }
            C23730a.f74210a = iChildProcessSetup;
            return true;
        }

        public static IChildProcessSetup getDefaultImpl() {
            return C23730a.f74210a;
        }
    }
}
