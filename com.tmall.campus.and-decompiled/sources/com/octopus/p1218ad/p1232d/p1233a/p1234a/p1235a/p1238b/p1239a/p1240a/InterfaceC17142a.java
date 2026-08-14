package com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1238b.p1239a.p1240a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.octopus.ad.d.a.a.a.b.a.a.a */
/* JADX INFO: compiled from: IDidAidlInterface.java */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC17142a extends IInterface {
    /* JADX INFO: renamed from: a */
    boolean mo74340a() throws RemoteException;

    /* JADX INFO: renamed from: b */
    String mo74341b() throws RemoteException;

    /* JADX INFO: renamed from: c */
    String mo74342c() throws RemoteException;

    /* JADX INFO: renamed from: d */
    String mo74343d() throws RemoteException;

    /* JADX INFO: renamed from: e */
    String mo74344e() throws RemoteException;

    /* JADX INFO: renamed from: com.octopus.ad.d.a.a.a.b.a.a.a$a */
    /* JADX INFO: compiled from: IDidAidlInterface.java */
    public static abstract class a extends Binder implements InterfaceC17142a {
        /* JADX INFO: renamed from: a */
        public static InterfaceC17142a m74345a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC17142a)) {
                return (InterfaceC17142a) iInterfaceQueryLocalInterface;
            }
            return new C26213a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                boolean zMo74340a = mo74340a();
                parcel2.writeNoException();
                parcel2.writeInt(zMo74340a ? 1 : 0);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                String strMo74341b = mo74341b();
                parcel2.writeNoException();
                parcel2.writeString(strMo74341b);
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                String strMo74342c = mo74342c();
                parcel2.writeNoException();
                parcel2.writeString(strMo74342c);
                return true;
            }
            if (i == 4) {
                parcel.enforceInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                String strMo74343d = mo74343d();
                parcel2.writeNoException();
                parcel2.writeString(strMo74343d);
                return true;
            }
            if (i != 5) {
                if (i == 1598968902) {
                    parcel2.writeString("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
            String strMo74344e = mo74344e();
            parcel2.writeNoException();
            parcel2.writeString(strMo74344e);
            return true;
        }

        /* JADX INFO: renamed from: com.octopus.ad.d.a.a.a.b.a.a.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IDidAidlInterface.java */
        public static class C26213a implements InterfaceC17142a {

            /* JADX INFO: renamed from: a */
            public static InterfaceC17142a f63006a;

            /* JADX INFO: renamed from: b */
            private IBinder f63007b;

            public C26213a(IBinder iBinder) {
                this.f63007b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f63007b;
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1238b.p1239a.p1240a.InterfaceC17142a
            /* JADX INFO: renamed from: a */
            public boolean mo74340a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                    if (!this.f63007b.transact(1, parcelObtain, parcelObtain2, 0) && a.m74346f() != null) {
                        return a.m74346f().mo74340a();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1238b.p1239a.p1240a.InterfaceC17142a
            /* JADX INFO: renamed from: b */
            public String mo74341b() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                    if (!this.f63007b.transact(2, parcelObtain, parcelObtain2, 0) && a.m74346f() != null) {
                        return a.m74346f().mo74341b();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1238b.p1239a.p1240a.InterfaceC17142a
            /* JADX INFO: renamed from: c */
            public String mo74342c() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                    if (!this.f63007b.transact(3, parcelObtain, parcelObtain2, 0) && a.m74346f() != null) {
                        return a.m74346f().mo74342c();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1238b.p1239a.p1240a.InterfaceC17142a
            /* JADX INFO: renamed from: d */
            public String mo74343d() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                    if (!this.f63007b.transact(4, parcelObtain, parcelObtain2, 0) && a.m74346f() != null) {
                        return a.m74346f().mo74343d();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1238b.p1239a.p1240a.InterfaceC17142a
            /* JADX INFO: renamed from: e */
            public String mo74344e() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                    if (!this.f63007b.transact(5, parcelObtain, parcelObtain2, 0) && a.m74346f() != null) {
                        return a.m74346f().mo74344e();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public static InterfaceC17142a m74346f() {
            return C26213a.f63006a;
        }
    }
}
