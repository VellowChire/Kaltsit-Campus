package com.ubixnow.ooooo;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.ubixnow.ooooo.j */
/* JADX INFO: compiled from: IAdvertisingIdService.java */
/* JADX INFO: loaded from: classes8.dex */
public interface InterfaceC23647j extends IInterface {

    /* JADX INFO: renamed from: com.ubixnow.ooooo.j$OooO00o */
    /* JADX INFO: compiled from: IAdvertisingIdService.java */
    public static class OooO00o implements InterfaceC23647j {
        @Override // com.ubixnow.ooooo.InterfaceC23647j
        public boolean OooO00o(boolean z) throws RemoteException {
            return false;
        }

        @Override // com.ubixnow.ooooo.InterfaceC23647j
        public String OooO0oo() throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    boolean OooO00o(boolean z) throws RemoteException;

    String OooO0oo() throws RemoteException;

    /* JADX INFO: renamed from: com.ubixnow.ooooo.j$OooO0O0 */
    /* JADX INFO: compiled from: IAdvertisingIdService.java */
    public static abstract class OooO0O0 extends Binder implements InterfaceC23647j {
        private static final String OooO00o = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService";
        public static final int OooO0O0 = 1;
        public static final int OooO0OO = 2;

        /* JADX INFO: renamed from: com.ubixnow.ooooo.j$OooO0O0$OooO00o */
        /* JADX INFO: compiled from: IAdvertisingIdService.java */
        public static class OooO00o implements InterfaceC23647j {
            public static InterfaceC23647j OooO00o;
            private IBinder OooO0O0;

            public OooO00o(IBinder iBinder) {
                this.OooO0O0 = iBinder;
            }

            @Override // com.ubixnow.ooooo.InterfaceC23647j
            public boolean OooO00o(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(OooO0O0.OooO00o);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.OooO0O0.transact(2, parcelObtain, parcelObtain2, 0) && OooO0O0.OooOOO() != null) {
                        return OooO0O0.OooOOO().OooO00o(z);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ubixnow.ooooo.InterfaceC23647j
            public String OooO0oo() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(OooO0O0.OooO00o);
                    if (!this.OooO0O0.transact(1, parcelObtain, parcelObtain2, 0) && OooO0O0.OooOOO() != null) {
                        return OooO0O0.OooOOO().OooO0oo();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String OooOOO() {
                return OooO0O0.OooO00o;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.OooO0O0;
            }
        }

        public OooO0O0() {
            attachInterface(this, OooO00o);
        }

        public static InterfaceC23647j OooO00o(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(OooO00o);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC23647j)) ? new OooO00o(iBinder) : (InterfaceC23647j) iInterfaceQueryLocalInterface;
        }

        public static InterfaceC23647j OooOOO() {
            return OooO00o.OooO00o;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(OooO00o);
                String strOooO0oo = OooO0oo();
                parcel2.writeNoException();
                parcel2.writeString(strOooO0oo);
                return true;
            }
            if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString(OooO00o);
                return true;
            }
            parcel.enforceInterface(OooO00o);
            boolean zOooO00o = OooO00o(parcel.readInt() != 0);
            parcel2.writeNoException();
            parcel2.writeInt(zOooO00o ? 1 : 0);
            return true;
        }

        public static boolean OooO00o(InterfaceC23647j interfaceC23647j) {
            if (OooO00o.OooO00o != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (interfaceC23647j == null) {
                return false;
            }
            OooO00o.OooO00o = interfaceC23647j;
            return true;
        }
    }
}
