package com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1241c.p1242a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.octopus.ad.d.a.a.a.c.a.a */
/* JADX INFO: compiled from: MsaIdInterface.java */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC17143a extends IInterface {
    /* JADX INFO: renamed from: a */
    boolean mo74347a() throws RemoteException;

    /* JADX INFO: renamed from: b */
    boolean mo74348b() throws RemoteException;

    /* JADX INFO: renamed from: c */
    String mo74349c() throws RemoteException;

    /* JADX INFO: renamed from: d */
    String mo74350d() throws RemoteException;

    /* JADX INFO: renamed from: e */
    String mo74351e() throws RemoteException;

    /* JADX INFO: renamed from: f */
    void mo74352f() throws RemoteException;

    /* JADX INFO: renamed from: com.octopus.ad.d.a.a.a.c.a.a$a */
    /* JADX INFO: compiled from: MsaIdInterface.java */
    public static abstract class a extends Binder implements InterfaceC17143a {
        /* JADX INFO: renamed from: a */
        public static InterfaceC17143a m74353a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bun.lib.MsaIdInterface");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC17143a)) {
                return (InterfaceC17143a) iInterfaceQueryLocalInterface;
            }
            return new C26214a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.bun.lib.MsaIdInterface");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.bun.lib.MsaIdInterface");
                    boolean zMo74347a = mo74347a();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo74347a ? 1 : 0);
                    return true;
                case 2:
                    parcel.enforceInterface("com.bun.lib.MsaIdInterface");
                    boolean zMo74348b = mo74348b();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo74348b ? 1 : 0);
                    return true;
                case 3:
                    parcel.enforceInterface("com.bun.lib.MsaIdInterface");
                    String strMo74349c = mo74349c();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo74349c);
                    return true;
                case 4:
                    parcel.enforceInterface("com.bun.lib.MsaIdInterface");
                    String strMo74350d = mo74350d();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo74350d);
                    return true;
                case 5:
                    parcel.enforceInterface("com.bun.lib.MsaIdInterface");
                    String strMo74351e = mo74351e();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo74351e);
                    return true;
                case 6:
                    parcel.enforceInterface("com.bun.lib.MsaIdInterface");
                    mo74352f();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: com.octopus.ad.d.a.a.a.c.a.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MsaIdInterface.java */
        public static class C26214a implements InterfaceC17143a {

            /* JADX INFO: renamed from: a */
            public static InterfaceC17143a f63008a;

            /* JADX INFO: renamed from: b */
            private IBinder f63009b;

            public C26214a(IBinder iBinder) {
                this.f63009b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f63009b;
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1241c.p1242a.InterfaceC17143a
            /* JADX INFO: renamed from: a */
            public boolean mo74347a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                    if (!this.f63009b.transact(1, parcelObtain, parcelObtain2, 0) && a.m74354g() != null) {
                        return a.m74354g().mo74347a();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1241c.p1242a.InterfaceC17143a
            /* JADX INFO: renamed from: b */
            public boolean mo74348b() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                    if (!this.f63009b.transact(2, parcelObtain, parcelObtain2, 0) && a.m74354g() != null) {
                        return a.m74354g().mo74348b();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1241c.p1242a.InterfaceC17143a
            /* JADX INFO: renamed from: c */
            public String mo74349c() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                    if (!this.f63009b.transact(3, parcelObtain, parcelObtain2, 0) && a.m74354g() != null) {
                        return a.m74354g().mo74349c();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1241c.p1242a.InterfaceC17143a
            /* JADX INFO: renamed from: d */
            public String mo74350d() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                    if (!this.f63009b.transact(4, parcelObtain, parcelObtain2, 0) && a.m74354g() != null) {
                        return a.m74354g().mo74350d();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1241c.p1242a.InterfaceC17143a
            /* JADX INFO: renamed from: e */
            public String mo74351e() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                    if (!this.f63009b.transact(5, parcelObtain, parcelObtain2, 0) && a.m74354g() != null) {
                        return a.m74354g().mo74351e();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1241c.p1242a.InterfaceC17143a
            /* JADX INFO: renamed from: f */
            public void mo74352f() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                    if (!this.f63009b.transact(6, parcelObtain, parcelObtain2, 0) && a.m74354g() != null) {
                        a.m74354g().mo74352f();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public static InterfaceC17143a m74354g() {
            return C26214a.f63008a;
        }
    }
}
