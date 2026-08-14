package com.qumeng.advlib.open.oaid.p1277qm.qmb.p1281qm.p1282qm;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qm.qmb.qm.qm.a */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC17434a extends IInterface {

    /* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qm.qmb.qm.qm.a$a */
    public static class a implements InterfaceC17434a {
        @Override // com.qumeng.advlib.open.oaid.p1277qm.qmb.p1281qm.p1282qm.InterfaceC17434a
        /* JADX INFO: renamed from: a */
        public String mo76439a() throws RemoteException {
            return null;
        }

        @Override // com.qumeng.advlib.open.oaid.p1277qm.qmb.p1281qm.p1282qm.InterfaceC17434a
        /* JADX INFO: renamed from: a */
        public String mo76440a(String str) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.qumeng.advlib.open.oaid.p1277qm.qmb.p1281qm.p1282qm.InterfaceC17434a
        /* JADX INFO: renamed from: b */
        public String mo76441b(String str) throws RemoteException {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    String mo76439a() throws RemoteException;

    /* JADX INFO: renamed from: a */
    String mo76440a(String str) throws RemoteException;

    /* JADX INFO: renamed from: b */
    String mo76441b(String str) throws RemoteException;

    /* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qm.qmb.qm.qm.a$b */
    public static abstract class b extends Binder implements InterfaceC17434a {

        /* JADX INFO: renamed from: a */
        private static final String f64944a = "com.samsung.android.deviceidservice.IDeviceIdService";

        /* JADX INFO: renamed from: b */
        static final int f64945b = 1;

        /* JADX INFO: renamed from: c */
        static final int f64946c = 2;

        /* JADX INFO: renamed from: d */
        static final int f64947d = 3;

        /* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qm.qmb.qm.qm.a$b$a */
        public static class a implements InterfaceC17434a {

            /* JADX INFO: renamed from: b */
            public static InterfaceC17434a f64948b;

            /* JADX INFO: renamed from: a */
            private IBinder f64949a;

            public a(IBinder iBinder) {
                this.f64949a = iBinder;
            }

            @Override // com.qumeng.advlib.open.oaid.p1277qm.qmb.p1281qm.p1282qm.InterfaceC17434a
            /* JADX INFO: renamed from: a */
            public String mo76439a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.samsung.android.deviceidservice.IDeviceIdService");
                    if (!this.f64949a.transact(1, parcelObtain, parcelObtain2, 0) && b.m76444h() != null) {
                        return b.m76444h().mo76439a();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.qumeng.advlib.open.oaid.p1277qm.qmb.p1281qm.p1282qm.InterfaceC17434a
            /* JADX INFO: renamed from: a */
            public String mo76440a(String str) throws RemoteException {
                return null;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f64949a;
            }

            @Override // com.qumeng.advlib.open.oaid.p1277qm.qmb.p1281qm.p1282qm.InterfaceC17434a
            /* JADX INFO: renamed from: b */
            public String mo76441b(String str) throws RemoteException {
                return null;
            }

            /* JADX INFO: renamed from: h */
            public String m76445h() {
                return "com.samsung.android.deviceidservice.IDeviceIdService";
            }
        }

        public b() {
            attachInterface(this, "com.samsung.android.deviceidservice.IDeviceIdService");
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC17434a m76442a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.samsung.android.deviceidservice.IDeviceIdService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC17434a)) ? new a(iBinder) : (InterfaceC17434a) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: h */
        public static InterfaceC17434a m76444h() {
            return a.f64948b;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.samsung.android.deviceidservice.IDeviceIdService");
                String strMo76439a = mo76439a();
                parcel2.writeNoException();
                parcel2.writeString(strMo76439a);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("com.samsung.android.deviceidservice.IDeviceIdService");
                String strMo76441b = mo76441b(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strMo76441b);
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
            String strMo76440a = mo76440a(parcel.readString());
            parcel2.writeNoException();
            parcel2.writeString(strMo76440a);
            return true;
        }

        /* JADX INFO: renamed from: a */
        public static boolean m76443a(InterfaceC17434a interfaceC17434a) {
            if (a.f64948b != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (interfaceC17434a == null) {
                return false;
            }
            a.f64948b = interfaceC17434a;
            return true;
        }
    }
}
