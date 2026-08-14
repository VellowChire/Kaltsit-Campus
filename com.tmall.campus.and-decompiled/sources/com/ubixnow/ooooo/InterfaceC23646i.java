package com.ubixnow.ooooo;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.ubixnow.ooooo.i */
/* JADX INFO: compiled from: IDeviceIdManager.java */
/* JADX INFO: loaded from: classes8.dex */
public interface InterfaceC23646i extends IInterface {

    /* JADX INFO: renamed from: com.ubixnow.ooooo.i$OooO00o */
    /* JADX INFO: compiled from: IDeviceIdManager.java */
    public static class OooO00o implements InterfaceC23646i {
        @Override // com.ubixnow.ooooo.InterfaceC23646i
        public String OooO() throws RemoteException {
            return null;
        }

        @Override // com.ubixnow.ooooo.InterfaceC23646i
        public String OooO00o(String str) throws RemoteException {
            return null;
        }

        @Override // com.ubixnow.ooooo.InterfaceC23646i
        public String OooO0O0(String str) throws RemoteException {
            return null;
        }

        @Override // com.ubixnow.ooooo.InterfaceC23646i
        public String OooO0OO(String str) throws RemoteException {
            return null;
        }

        @Override // com.ubixnow.ooooo.InterfaceC23646i
        public String OooO0Oo(String str) throws RemoteException {
            return null;
        }

        @Override // com.ubixnow.ooooo.InterfaceC23646i
        public String OooO0o(String str) throws RemoteException {
            return null;
        }

        @Override // com.ubixnow.ooooo.InterfaceC23646i
        public boolean OooOO0o() throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    String OooO() throws RemoteException;

    String OooO00o(String str) throws RemoteException;

    String OooO0O0(String str) throws RemoteException;

    String OooO0OO(String str) throws RemoteException;

    String OooO0Oo(String str) throws RemoteException;

    String OooO0o(String str) throws RemoteException;

    boolean OooOO0o() throws RemoteException;

    /* JADX INFO: renamed from: com.ubixnow.ooooo.i$OooO0O0 */
    /* JADX INFO: compiled from: IDeviceIdManager.java */
    public static abstract class OooO0O0 extends Binder implements InterfaceC23646i {
        private static final String OooO00o = "com.coolpad.deviceidsupport.IDeviceIdManager";
        public static final int OooO0O0 = 1;
        public static final int OooO0OO = 2;
        public static final int OooO0Oo = 3;
        public static final int OooO0o = 5;
        public static final int OooO0o0 = 4;
        public static final int OooO0oO = 6;
        public static final int OooO0oo = 7;

        /* JADX INFO: renamed from: com.ubixnow.ooooo.i$OooO0O0$OooO00o */
        /* JADX INFO: compiled from: IDeviceIdManager.java */
        public static class OooO00o implements InterfaceC23646i {
            public static InterfaceC23646i OooO00o;
            private IBinder OooO0O0;

            public OooO00o(IBinder iBinder) {
                this.OooO0O0 = iBinder;
            }

            @Override // com.ubixnow.ooooo.InterfaceC23646i
            public String OooO() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(OooO0O0.OooO00o);
                    if (!this.OooO0O0.transact(7, parcelObtain, parcelObtain2, 0) && OooO0O0.OooOOO() != null) {
                        return OooO0O0.OooOOO().OooO();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ubixnow.ooooo.InterfaceC23646i
            public String OooO00o(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(OooO0O0.OooO00o);
                    parcelObtain.writeString(str);
                    if (!this.OooO0O0.transact(4, parcelObtain, parcelObtain2, 0) && OooO0O0.OooOOO() != null) {
                        return OooO0O0.OooOOO().OooO00o(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ubixnow.ooooo.InterfaceC23646i
            public String OooO0O0(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(OooO0O0.OooO00o);
                    parcelObtain.writeString(str);
                    if (!this.OooO0O0.transact(3, parcelObtain, parcelObtain2, 0) && OooO0O0.OooOOO() != null) {
                        return OooO0O0.OooOOO().OooO0O0(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ubixnow.ooooo.InterfaceC23646i
            public String OooO0OO(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(OooO0O0.OooO00o);
                    parcelObtain.writeString(str);
                    if (!this.OooO0O0.transact(1, parcelObtain, parcelObtain2, 0) && OooO0O0.OooOOO() != null) {
                        return OooO0O0.OooOOO().OooO0OO(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ubixnow.ooooo.InterfaceC23646i
            public String OooO0Oo(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(OooO0O0.OooO00o);
                    parcelObtain.writeString(str);
                    if (!this.OooO0O0.transact(5, parcelObtain, parcelObtain2, 0) && OooO0O0.OooOOO() != null) {
                        return OooO0O0.OooOOO().OooO0Oo(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ubixnow.ooooo.InterfaceC23646i
            public String OooO0o(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(OooO0O0.OooO00o);
                    parcelObtain.writeString(str);
                    if (!this.OooO0O0.transact(2, parcelObtain, parcelObtain2, 0) && OooO0O0.OooOOO() != null) {
                        return OooO0O0.OooOOO().OooO0o(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ubixnow.ooooo.InterfaceC23646i
            public boolean OooOO0o() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(OooO0O0.OooO00o);
                    if (!this.OooO0O0.transact(6, parcelObtain, parcelObtain2, 0) && OooO0O0.OooOOO() != null) {
                        return OooO0O0.OooOOO().OooOO0o();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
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

        public static InterfaceC23646i OooO00o(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(OooO00o);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC23646i)) ? new OooO00o(iBinder) : (InterfaceC23646i) iInterfaceQueryLocalInterface;
        }

        public static InterfaceC23646i OooOOO() {
            return OooO00o.OooO00o;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString(OooO00o);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(OooO00o);
                    String strOooO0OO = OooO0OO(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strOooO0OO);
                    return true;
                case 2:
                    parcel.enforceInterface(OooO00o);
                    String strOooO0o = OooO0o(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strOooO0o);
                    return true;
                case 3:
                    parcel.enforceInterface(OooO00o);
                    String strOooO0O0 = OooO0O0(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strOooO0O0);
                    return true;
                case 4:
                    parcel.enforceInterface(OooO00o);
                    String strOooO00o = OooO00o(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strOooO00o);
                    return true;
                case 5:
                    parcel.enforceInterface(OooO00o);
                    String strOooO0Oo = OooO0Oo(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strOooO0Oo);
                    return true;
                case 6:
                    parcel.enforceInterface(OooO00o);
                    boolean zOooOO0o = OooOO0o();
                    parcel2.writeNoException();
                    parcel2.writeInt(zOooOO0o ? 1 : 0);
                    return true;
                case 7:
                    parcel.enforceInterface(OooO00o);
                    String strOooO = OooO();
                    parcel2.writeNoException();
                    parcel2.writeString(strOooO);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        public static boolean OooO00o(InterfaceC23646i interfaceC23646i) {
            if (OooO00o.OooO00o != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (interfaceC23646i == null) {
                return false;
            }
            OooO00o.OooO00o = interfaceC23646i;
            return true;
        }
    }
}
