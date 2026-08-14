package com.qumeng.advlib.open.oaid.p1277qm.p1278qm.p1279qm;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qm.qm.qm.a */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC17432a extends IInterface {

    /* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qm.qm.qm.a$a */
    public static class a implements InterfaceC17432a {
        @Override // com.qumeng.advlib.open.oaid.p1277qm.p1278qm.p1279qm.InterfaceC17432a
        /* JADX INFO: renamed from: a */
        public String mo76424a() throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.qumeng.advlib.open.oaid.p1277qm.p1278qm.p1279qm.InterfaceC17432a
        /* JADX INFO: renamed from: c */
        public void mo76425c() throws RemoteException {
        }

        @Override // com.qumeng.advlib.open.oaid.p1277qm.p1278qm.p1279qm.InterfaceC17432a
        /* JADX INFO: renamed from: d */
        public String mo76426d() throws RemoteException {
            return null;
        }

        @Override // com.qumeng.advlib.open.oaid.p1277qm.p1278qm.p1279qm.InterfaceC17432a
        /* JADX INFO: renamed from: e */
        public boolean mo76427e() throws RemoteException {
            return false;
        }

        @Override // com.qumeng.advlib.open.oaid.p1277qm.p1278qm.p1279qm.InterfaceC17432a
        /* JADX INFO: renamed from: f */
        public String mo76428f() throws RemoteException {
            return null;
        }

        @Override // com.qumeng.advlib.open.oaid.p1277qm.p1278qm.p1279qm.InterfaceC17432a
        /* JADX INFO: renamed from: g */
        public boolean mo76429g() throws RemoteException {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    String mo76424a() throws RemoteException;

    /* JADX INFO: renamed from: c */
    void mo76425c() throws RemoteException;

    /* JADX INFO: renamed from: d */
    String mo76426d() throws RemoteException;

    /* JADX INFO: renamed from: e */
    boolean mo76427e() throws RemoteException;

    /* JADX INFO: renamed from: f */
    String mo76428f() throws RemoteException;

    /* JADX INFO: renamed from: g */
    boolean mo76429g() throws RemoteException;

    /* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qm.qm.qm.a$b */
    public static abstract class b extends Binder implements InterfaceC17432a {

        /* JADX INFO: renamed from: a */
        private static final String f64931a = "com.bun.lib.MsaIdInterface";

        /* JADX INFO: renamed from: b */
        static final int f64932b = 1;

        /* JADX INFO: renamed from: c */
        static final int f64933c = 2;

        /* JADX INFO: renamed from: d */
        static final int f64934d = 3;

        /* JADX INFO: renamed from: e */
        static final int f64935e = 4;

        /* JADX INFO: renamed from: f */
        static final int f64936f = 5;

        /* JADX INFO: renamed from: g */
        static final int f64937g = 6;

        /* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qm.qm.qm.a$b$a */
        public static class a implements InterfaceC17432a {

            /* JADX INFO: renamed from: b */
            public static InterfaceC17432a f64938b;

            /* JADX INFO: renamed from: a */
            private IBinder f64939a;

            public a(IBinder iBinder) {
                this.f64939a = iBinder;
            }

            @Override // com.qumeng.advlib.open.oaid.p1277qm.p1278qm.p1279qm.InterfaceC17432a
            /* JADX INFO: renamed from: a */
            public String mo76424a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f64931a);
                    if (!this.f64939a.transact(3, parcelObtain, parcelObtain2, 0) && b.m76432h() != null) {
                        return b.m76432h().mo76424a();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f64939a;
            }

            @Override // com.qumeng.advlib.open.oaid.p1277qm.p1278qm.p1279qm.InterfaceC17432a
            /* JADX INFO: renamed from: c */
            public void mo76425c() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f64931a);
                    if (this.f64939a.transact(6, parcelObtain, parcelObtain2, 0) || b.m76432h() == null) {
                        parcelObtain2.readException();
                    } else {
                        b.m76432h().mo76425c();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.qumeng.advlib.open.oaid.p1277qm.p1278qm.p1279qm.InterfaceC17432a
            /* JADX INFO: renamed from: d */
            public String mo76426d() throws RemoteException {
                return null;
            }

            @Override // com.qumeng.advlib.open.oaid.p1277qm.p1278qm.p1279qm.InterfaceC17432a
            /* JADX INFO: renamed from: e */
            public boolean mo76427e() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f64931a);
                    if (!this.f64939a.transact(1, parcelObtain, parcelObtain2, 0) && b.m76432h() != null) {
                        return b.m76432h().mo76427e();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.qumeng.advlib.open.oaid.p1277qm.p1278qm.p1279qm.InterfaceC17432a
            /* JADX INFO: renamed from: f */
            public String mo76428f() throws RemoteException {
                return null;
            }

            @Override // com.qumeng.advlib.open.oaid.p1277qm.p1278qm.p1279qm.InterfaceC17432a
            /* JADX INFO: renamed from: g */
            public boolean mo76429g() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f64931a);
                    if (!this.f64939a.transact(2, parcelObtain, parcelObtain2, 0) && b.m76432h() != null) {
                        return b.m76432h().mo76429g();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            /* JADX INFO: renamed from: h */
            public String m76433h() {
                return b.f64931a;
            }
        }

        public b() {
            attachInterface(this, f64931a);
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC17432a m76430a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f64931a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC17432a)) ? new a(iBinder) : (InterfaceC17432a) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: h */
        public static InterfaceC17432a m76432h() {
            return a.f64938b;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString(f64931a);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(f64931a);
                    boolean zMo76427e = mo76427e();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo76427e ? 1 : 0);
                    return true;
                case 2:
                    parcel.enforceInterface(f64931a);
                    boolean zMo76429g = mo76429g();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo76429g ? 1 : 0);
                    return true;
                case 3:
                    parcel.enforceInterface(f64931a);
                    String strMo76424a = mo76424a();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo76424a);
                    return true;
                case 4:
                    parcel.enforceInterface(f64931a);
                    String strMo76428f = mo76428f();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo76428f);
                    return true;
                case 5:
                    parcel.enforceInterface(f64931a);
                    String strMo76426d = mo76426d();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo76426d);
                    return true;
                case 6:
                    parcel.enforceInterface(f64931a);
                    mo76425c();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: a */
        public static boolean m76431a(InterfaceC17432a interfaceC17432a) {
            if (a.f64938b != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (interfaceC17432a == null) {
                return false;
            }
            a.f64938b = interfaceC17432a;
            return true;
        }
    }
}
