package com.ubixnow.ooooo;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.ubixnow.ooooo.d */
/* JADX INFO: compiled from: IDidAidlInterface.java */
/* JADX INFO: loaded from: classes8.dex */
public interface InterfaceC23641d extends IInterface {

    /* JADX INFO: renamed from: com.ubixnow.ooooo.d$OooO00o */
    /* JADX INFO: compiled from: IDidAidlInterface.java */
    public static class OooO00o implements InterfaceC23641d {
        @Override // com.ubixnow.ooooo.InterfaceC23641d
        public String OooO00o() throws RemoteException {
            return null;
        }

        @Override // com.ubixnow.ooooo.InterfaceC23641d
        public String OooO0O0() throws RemoteException {
            return null;
        }

        @Override // com.ubixnow.ooooo.InterfaceC23641d
        public String OooO0OO() throws RemoteException {
            return null;
        }

        @Override // com.ubixnow.ooooo.InterfaceC23641d
        public boolean OooO0o() throws RemoteException {
            return false;
        }

        @Override // com.ubixnow.ooooo.InterfaceC23641d
        public String OooO0o0() throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    String OooO00o() throws RemoteException;

    String OooO0O0() throws RemoteException;

    String OooO0OO() throws RemoteException;

    boolean OooO0o() throws RemoteException;

    String OooO0o0() throws RemoteException;

    /* JADX INFO: renamed from: com.ubixnow.ooooo.d$OooO0O0 */
    /* JADX INFO: compiled from: IDidAidlInterface.java */
    public static abstract class OooO0O0 extends Binder implements InterfaceC23641d {
        private static final String OooO00o = "com.asus.msa.SupplementaryDID.IDidAidlInterface";
        public static final int OooO0O0 = 1;
        public static final int OooO0OO = 2;
        public static final int OooO0Oo = 3;
        public static final int OooO0o = 5;
        public static final int OooO0o0 = 4;

        /* JADX INFO: renamed from: com.ubixnow.ooooo.d$OooO0O0$OooO00o */
        /* JADX INFO: compiled from: IDidAidlInterface.java */
        public static class OooO00o implements InterfaceC23641d {
            public static InterfaceC23641d OooO00o;
            private IBinder OooO0O0;

            public OooO00o(IBinder iBinder) {
                this.OooO0O0 = iBinder;
            }

            @Override // com.ubixnow.ooooo.InterfaceC23641d
            public String OooO00o() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(OooO0O0.OooO00o);
                    if (!this.OooO0O0.transact(3, parcelObtain, parcelObtain2, 0) && OooO0O0.OooOOO() != null) {
                        return OooO0O0.OooOOO().OooO00o();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ubixnow.ooooo.InterfaceC23641d
            public String OooO0O0() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(OooO0O0.OooO00o);
                    if (!this.OooO0O0.transact(4, parcelObtain, parcelObtain2, 0) && OooO0O0.OooOOO() != null) {
                        return OooO0O0.OooOOO().OooO0O0();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ubixnow.ooooo.InterfaceC23641d
            public String OooO0OO() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(OooO0O0.OooO00o);
                    if (!this.OooO0O0.transact(5, parcelObtain, parcelObtain2, 0) && OooO0O0.OooOOO() != null) {
                        return OooO0O0.OooOOO().OooO0OO();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ubixnow.ooooo.InterfaceC23641d
            public boolean OooO0o() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(OooO0O0.OooO00o);
                    if (!this.OooO0O0.transact(1, parcelObtain, parcelObtain2, 0) && OooO0O0.OooOOO() != null) {
                        return OooO0O0.OooOOO().OooO0o();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ubixnow.ooooo.InterfaceC23641d
            public String OooO0o0() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(OooO0O0.OooO00o);
                    if (!this.OooO0O0.transact(2, parcelObtain, parcelObtain2, 0) && OooO0O0.OooOOO() != null) {
                        return OooO0O0.OooOOO().OooO0o0();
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

        public static InterfaceC23641d OooO00o(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(OooO00o);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC23641d)) ? new OooO00o(iBinder) : (InterfaceC23641d) iInterfaceQueryLocalInterface;
        }

        public static InterfaceC23641d OooOOO() {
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
            if (i == 1) {
                parcel.enforceInterface(OooO00o);
                boolean zOooO0o = OooO0o();
                parcel2.writeNoException();
                parcel2.writeInt(zOooO0o ? 1 : 0);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(OooO00o);
                String strOooO0o0 = OooO0o0();
                parcel2.writeNoException();
                parcel2.writeString(strOooO0o0);
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface(OooO00o);
                String strOooO00o = OooO00o();
                parcel2.writeNoException();
                parcel2.writeString(strOooO00o);
                return true;
            }
            if (i == 4) {
                parcel.enforceInterface(OooO00o);
                String strOooO0O0 = OooO0O0();
                parcel2.writeNoException();
                parcel2.writeString(strOooO0O0);
                return true;
            }
            if (i != 5) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(OooO00o);
            String strOooO0OO = OooO0OO();
            parcel2.writeNoException();
            parcel2.writeString(strOooO0OO);
            return true;
        }

        public static boolean OooO00o(InterfaceC23641d interfaceC23641d) {
            if (OooO00o.OooO00o != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (interfaceC23641d == null) {
                return false;
            }
            OooO00o.OooO00o = interfaceC23641d;
            return true;
        }
    }
}
