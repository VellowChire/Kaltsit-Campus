package com.ubixnow.ooooo;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.ubixnow.ooooo.h */
/* JADX INFO: compiled from: IDeviceidInterface.java */
/* JADX INFO: loaded from: classes8.dex */
public interface InterfaceC23645h extends IInterface {

    /* JADX INFO: renamed from: com.ubixnow.ooooo.h$OooO00o */
    /* JADX INFO: compiled from: IDeviceidInterface.java */
    public static class OooO00o implements InterfaceC23645h {
        @Override // com.ubixnow.ooooo.InterfaceC23645h
        public String OooO00o() throws RemoteException {
            return null;
        }

        @Override // com.ubixnow.ooooo.InterfaceC23645h
        public String OooO00o(String str) throws RemoteException {
            return null;
        }

        @Override // com.ubixnow.ooooo.InterfaceC23645h
        public String OooO0O0(String str) throws RemoteException {
            return null;
        }

        @Override // com.ubixnow.ooooo.InterfaceC23645h
        public boolean OooO0o() throws RemoteException {
            return false;
        }

        @Override // com.ubixnow.ooooo.InterfaceC23645h
        public String OooO0o0() throws RemoteException {
            return null;
        }

        @Override // com.ubixnow.ooooo.InterfaceC23645h
        public String OooO0o0(String str) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    String OooO00o() throws RemoteException;

    String OooO00o(String str) throws RemoteException;

    String OooO0O0(String str) throws RemoteException;

    boolean OooO0o() throws RemoteException;

    String OooO0o0() throws RemoteException;

    String OooO0o0(String str) throws RemoteException;

    /* JADX INFO: renamed from: com.ubixnow.ooooo.h$OooO0O0 */
    /* JADX INFO: compiled from: IDeviceidInterface.java */
    public static abstract class OooO0O0 extends Binder implements InterfaceC23645h {
        private static final String OooO00o = "com.zui.deviceidservice.IDeviceidInterface";
        public static final int OooO0O0 = 1;
        public static final int OooO0OO = 2;
        public static final int OooO0Oo = 3;
        public static final int OooO0o = 5;
        public static final int OooO0o0 = 4;
        public static final int OooO0oO = 6;

        public OooO0O0() {
            attachInterface(this, "com.zui.deviceidservice.IDeviceidInterface");
        }

        public static InterfaceC23645h OooO00o(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.zui.deviceidservice.IDeviceidInterface");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC23645h)) ? new OooO00o(iBinder) : (InterfaceC23645h) iInterfaceQueryLocalInterface;
        }

        public static InterfaceC23645h OooOOO() {
            return OooO00o.OooO00o;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.zui.deviceidservice.IDeviceidInterface");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.zui.deviceidservice.IDeviceidInterface");
                    String strOooO00o = OooO00o();
                    parcel2.writeNoException();
                    parcel2.writeString(strOooO00o);
                    return true;
                case 2:
                    parcel.enforceInterface("com.zui.deviceidservice.IDeviceidInterface");
                    String strOooO0o0 = OooO0o0();
                    parcel2.writeNoException();
                    parcel2.writeString(strOooO0o0);
                    return true;
                case 3:
                    parcel.enforceInterface("com.zui.deviceidservice.IDeviceidInterface");
                    boolean zOooO0o = OooO0o();
                    parcel2.writeNoException();
                    parcel2.writeInt(zOooO0o ? 1 : 0);
                    return true;
                case 4:
                    parcel.enforceInterface("com.zui.deviceidservice.IDeviceidInterface");
                    String strOooO0O0 = OooO0O0(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strOooO0O0);
                    return true;
                case 5:
                    parcel.enforceInterface("com.zui.deviceidservice.IDeviceidInterface");
                    String strOooO00o2 = OooO00o(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strOooO00o2);
                    return true;
                case 6:
                    parcel.enforceInterface("com.zui.deviceidservice.IDeviceidInterface");
                    String strOooO0o02 = OooO0o0(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strOooO0o02);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        public static boolean OooO00o(InterfaceC23645h interfaceC23645h) {
            if (OooO00o.OooO00o != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (interfaceC23645h == null) {
                return false;
            }
            OooO00o.OooO00o = interfaceC23645h;
            return true;
        }

        /* JADX INFO: renamed from: com.ubixnow.ooooo.h$OooO0O0$OooO00o */
        /* JADX INFO: compiled from: IDeviceidInterface.java */
        public static class OooO00o implements InterfaceC23645h {
            public static InterfaceC23645h OooO00o;
            private IBinder OooO0O0;

            public OooO00o(IBinder iBinder) {
                this.OooO0O0 = iBinder;
            }

            @Override // com.ubixnow.ooooo.InterfaceC23645h
            public String OooO00o() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.zui.deviceidservice.IDeviceidInterface");
                    if (!this.OooO0O0.transact(1, parcelObtain, parcelObtain2, 0) && OooO0O0.OooOOO() != null) {
                        return OooO0O0.OooOOO().OooO00o();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ubixnow.ooooo.InterfaceC23645h
            public String OooO0O0(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.zui.deviceidservice.IDeviceidInterface");
                    parcelObtain.writeString(str);
                    if (!this.OooO0O0.transact(4, parcelObtain, parcelObtain2, 0) && OooO0O0.OooOOO() != null) {
                        return OooO0O0.OooOOO().OooO0O0(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ubixnow.ooooo.InterfaceC23645h
            public boolean OooO0o() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.zui.deviceidservice.IDeviceidInterface");
                    if (!this.OooO0O0.transact(3, parcelObtain, parcelObtain2, 0) && OooO0O0.OooOOO() != null) {
                        return OooO0O0.OooOOO().OooO0o();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ubixnow.ooooo.InterfaceC23645h
            public String OooO0o0() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.zui.deviceidservice.IDeviceidInterface");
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
                return "com.zui.deviceidservice.IDeviceidInterface";
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.OooO0O0;
            }

            @Override // com.ubixnow.ooooo.InterfaceC23645h
            public String OooO00o(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.zui.deviceidservice.IDeviceidInterface");
                    parcelObtain.writeString(str);
                    if (!this.OooO0O0.transact(5, parcelObtain, parcelObtain2, 0) && OooO0O0.OooOOO() != null) {
                        return OooO0O0.OooOOO().OooO00o(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ubixnow.ooooo.InterfaceC23645h
            public String OooO0o0(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.zui.deviceidservice.IDeviceidInterface");
                    parcelObtain.writeString(str);
                    if (!this.OooO0O0.transact(6, parcelObtain, parcelObtain2, 0) && OooO0O0.OooOOO() != null) {
                        return OooO0O0.OooOOO().OooO0o0(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
