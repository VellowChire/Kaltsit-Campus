package com.ubixnow.ooooo;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.ubixnow.ooooo.g */
/* JADX INFO: compiled from: IDeviceIdService.java */
/* JADX INFO: loaded from: classes8.dex */
public interface InterfaceC23644g extends IInterface {

    /* JADX INFO: renamed from: com.ubixnow.ooooo.g$OooO00o */
    /* JADX INFO: compiled from: IDeviceIdService.java */
    public static class OooO00o implements InterfaceC23644g {
        @Override // com.ubixnow.ooooo.InterfaceC23644g
        public String OooO00o() throws RemoteException {
            return null;
        }

        @Override // com.ubixnow.ooooo.InterfaceC23644g
        public String OooO00o(String str) throws RemoteException {
            return null;
        }

        @Override // com.ubixnow.ooooo.InterfaceC23644g
        public String OooO0O0(String str) throws RemoteException {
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

    /* JADX INFO: renamed from: com.ubixnow.ooooo.g$OooO0O0 */
    /* JADX INFO: compiled from: IDeviceIdService.java */
    public static abstract class OooO0O0 extends Binder implements InterfaceC23644g {
        private static final String OooO00o = "com.samsung.android.deviceidservice.IDeviceIdService";
        public static final int OooO0O0 = 1;
        public static final int OooO0OO = 2;
        public static final int OooO0Oo = 3;

        public OooO0O0() {
            attachInterface(this, "com.samsung.android.deviceidservice.IDeviceIdService");
        }

        public static InterfaceC23644g OooO00o(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.samsung.android.deviceidservice.IDeviceIdService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC23644g)) ? new OooO00o(iBinder) : (InterfaceC23644g) iInterfaceQueryLocalInterface;
        }

        public static InterfaceC23644g OooOOO() {
            return OooO00o.OooO00o;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.samsung.android.deviceidservice.IDeviceIdService");
                String strOooO00o = OooO00o();
                parcel2.writeNoException();
                parcel2.writeString(strOooO00o);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("com.samsung.android.deviceidservice.IDeviceIdService");
                String strOooO0O0 = OooO0O0(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strOooO0O0);
                return true;
            }
            if (i != 3) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.samsung.android.deviceidservice.IDeviceIdService");
                return true;
            }
            parcel.enforceInterface("com.samsung.android.deviceidservice.IDeviceIdService");
            String strOooO00o2 = OooO00o(parcel.readString());
            parcel2.writeNoException();
            parcel2.writeString(strOooO00o2);
            return true;
        }

        public static boolean OooO00o(InterfaceC23644g interfaceC23644g) {
            if (OooO00o.OooO00o != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (interfaceC23644g == null) {
                return false;
            }
            OooO00o.OooO00o = interfaceC23644g;
            return true;
        }

        /* JADX INFO: renamed from: com.ubixnow.ooooo.g$OooO0O0$OooO00o */
        /* JADX INFO: compiled from: IDeviceIdService.java */
        public static class OooO00o implements InterfaceC23644g {
            public static InterfaceC23644g OooO00o;
            private IBinder OooO0O0;

            public OooO00o(IBinder iBinder) {
                this.OooO0O0 = iBinder;
            }

            @Override // com.ubixnow.ooooo.InterfaceC23644g
            public String OooO00o() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.samsung.android.deviceidservice.IDeviceIdService");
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

            @Override // com.ubixnow.ooooo.InterfaceC23644g
            public String OooO0O0(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.samsung.android.deviceidservice.IDeviceIdService");
                    parcelObtain.writeString(str);
                    if (!this.OooO0O0.transact(2, parcelObtain, parcelObtain2, 0) && OooO0O0.OooOOO() != null) {
                        return OooO0O0.OooOOO().OooO0O0(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String OooOOO() {
                return "com.samsung.android.deviceidservice.IDeviceIdService";
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.OooO0O0;
            }

            @Override // com.ubixnow.ooooo.InterfaceC23644g
            public String OooO00o(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.samsung.android.deviceidservice.IDeviceIdService");
                    parcelObtain.writeString(str);
                    if (!this.OooO0O0.transact(3, parcelObtain, parcelObtain2, 0) && OooO0O0.OooOOO() != null) {
                        return OooO0O0.OooOOO().OooO00o(str);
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
