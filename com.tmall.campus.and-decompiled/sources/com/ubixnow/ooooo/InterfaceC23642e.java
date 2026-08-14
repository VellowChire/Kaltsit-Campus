package com.ubixnow.ooooo;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.ubixnow.ooooo.e */
/* JADX INFO: compiled from: OpenDeviceIdentifierService.java */
/* JADX INFO: loaded from: classes8.dex */
public interface InterfaceC23642e extends IInterface {

    /* JADX INFO: renamed from: com.ubixnow.ooooo.e$OooO00o */
    /* JADX INFO: compiled from: OpenDeviceIdentifierService.java */
    public static class OooO00o implements InterfaceC23642e {
        @Override // com.ubixnow.ooooo.InterfaceC23642e
        public boolean OooO0oO() throws RemoteException {
            return false;
        }

        @Override // com.ubixnow.ooooo.InterfaceC23642e
        public String OooOO0O() throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    boolean OooO0oO() throws RemoteException;

    String OooOO0O() throws RemoteException;

    /* JADX INFO: renamed from: com.ubixnow.ooooo.e$OooO0O0 */
    /* JADX INFO: compiled from: OpenDeviceIdentifierService.java */
    public static abstract class OooO0O0 extends Binder implements InterfaceC23642e {
        private static final String OooO00o = "com.uodis.opendevice.aidl.OpenDeviceIdentifierService";
        public static final int OooO0O0 = 1;
        public static final int OooO0OO = 2;

        /* JADX INFO: renamed from: com.ubixnow.ooooo.e$OooO0O0$OooO00o */
        /* JADX INFO: compiled from: OpenDeviceIdentifierService.java */
        public static class OooO00o implements InterfaceC23642e {
            public static InterfaceC23642e OooO00o;
            private IBinder OooO0O0;

            public OooO00o(IBinder iBinder) {
                this.OooO0O0 = iBinder;
            }

            @Override // com.ubixnow.ooooo.InterfaceC23642e
            public boolean OooO0oO() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                    if (!this.OooO0O0.transact(2, parcelObtain, parcelObtain2, 0) && OooO0O0.OooOOO() != null) {
                        return OooO0O0.OooOOO().OooO0oO();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ubixnow.ooooo.InterfaceC23642e
            public String OooOO0O() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                    if (!this.OooO0O0.transact(1, parcelObtain, parcelObtain2, 0) && OooO0O0.OooOOO() != null) {
                        return OooO0O0.OooOOO().OooOO0O();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String OooOOO() {
                return "com.uodis.opendevice.aidl.OpenDeviceIdentifierService";
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.OooO0O0;
            }
        }

        public OooO0O0() {
            attachInterface(this, "com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
        }

        public static InterfaceC23642e OooO00o(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC23642e)) ? new OooO00o(iBinder) : (InterfaceC23642e) iInterfaceQueryLocalInterface;
        }

        public static InterfaceC23642e OooOOO() {
            return OooO00o.OooO00o;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                String strOooOO0O = OooOO0O();
                parcel2.writeNoException();
                parcel2.writeString(strOooOO0O);
                return true;
            }
            if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                return true;
            }
            parcel.enforceInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            boolean zOooO0oO = OooO0oO();
            parcel2.writeNoException();
            parcel2.writeInt(zOooO0oO ? 1 : 0);
            return true;
        }

        public static boolean OooO00o(InterfaceC23642e interfaceC23642e) {
            if (OooO00o.OooO00o != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (interfaceC23642e == null) {
                return false;
            }
            OooO00o.OooO00o = interfaceC23642e;
            return true;
        }
    }
}
