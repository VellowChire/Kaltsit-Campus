package com.qumeng.advlib.open.oaid.p1277qm.qmc.p1283qm.p1284qm;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qm.qmc.qm.qm.a */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC17435a extends IInterface {

    /* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qm.qmc.qm.qm.a$a */
    public static class a implements InterfaceC17435a {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.qumeng.advlib.open.oaid.p1277qm.qmc.p1283qm.p1284qm.InterfaceC17435a
        /* JADX INFO: renamed from: b */
        public boolean mo76446b() throws RemoteException {
            return false;
        }

        @Override // com.qumeng.advlib.open.oaid.p1277qm.qmc.p1283qm.p1284qm.InterfaceC17435a
        public String getOaid() throws RemoteException {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    boolean mo76446b() throws RemoteException;

    String getOaid() throws RemoteException;

    /* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qm.qmc.qm.qm.a$b */
    public static abstract class b extends Binder implements InterfaceC17435a {

        /* JADX INFO: renamed from: a */
        private static final String f64950a = "com.uodis.opendevice.aidl.OpenDeviceIdentifierService";

        /* JADX INFO: renamed from: b */
        static final int f64951b = 1;

        /* JADX INFO: renamed from: c */
        static final int f64952c = 2;

        /* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qm.qmc.qm.qm.a$b$a */
        public static class a implements InterfaceC17435a {

            /* JADX INFO: renamed from: b */
            public static InterfaceC17435a f64953b;

            /* JADX INFO: renamed from: a */
            private IBinder f64954a;

            public a(IBinder iBinder) {
                this.f64954a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f64954a;
            }

            @Override // com.qumeng.advlib.open.oaid.p1277qm.qmc.p1283qm.p1284qm.InterfaceC17435a
            /* JADX INFO: renamed from: b */
            public boolean mo76446b() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                    if (!this.f64954a.transact(2, parcelObtain, parcelObtain2, 0) && b.m76449h() != null) {
                        return b.m76449h().mo76446b();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.qumeng.advlib.open.oaid.p1277qm.qmc.p1283qm.p1284qm.InterfaceC17435a
            public String getOaid() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                    if (!this.f64954a.transact(1, parcelObtain, parcelObtain2, 0) && b.m76449h() != null) {
                        return b.m76449h().getOaid();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            /* JADX INFO: renamed from: h */
            public String m76450h() {
                return "com.uodis.opendevice.aidl.OpenDeviceIdentifierService";
            }
        }

        public b() {
            attachInterface(this, "com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC17435a m76447a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC17435a)) ? new a(iBinder) : (InterfaceC17435a) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: h */
        public static InterfaceC17435a m76449h() {
            return a.f64953b;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                String oaid = getOaid();
                parcel2.writeNoException();
                parcel2.writeString(oaid);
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
            boolean zMo76446b = mo76446b();
            parcel2.writeNoException();
            parcel2.writeInt(zMo76446b ? 1 : 0);
            return true;
        }

        /* JADX INFO: renamed from: a */
        public static boolean m76448a(InterfaceC17435a interfaceC17435a) {
            if (a.f64953b != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (interfaceC17435a == null) {
                return false;
            }
            a.f64953b = interfaceC17435a;
            return true;
        }
    }
}
