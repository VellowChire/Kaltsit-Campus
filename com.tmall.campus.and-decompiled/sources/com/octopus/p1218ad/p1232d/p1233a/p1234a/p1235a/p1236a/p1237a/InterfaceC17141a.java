package com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1236a.p1237a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.octopus.ad.d.a.a.a.a.a.a */
/* JADX INFO: compiled from: IdsSupplier.java */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC17141a extends IInterface {
    /* JADX INFO: renamed from: a */
    String mo74333a(String str) throws RemoteException;

    /* JADX INFO: renamed from: a */
    boolean mo74334a() throws RemoteException;

    /* JADX INFO: renamed from: b */
    String mo74335b() throws RemoteException;

    /* JADX INFO: renamed from: b */
    String mo74336b(String str) throws RemoteException;

    /* JADX INFO: renamed from: c */
    String mo74337c() throws RemoteException;

    /* JADX INFO: renamed from: com.octopus.ad.d.a.a.a.a.a.a$a */
    /* JADX INFO: compiled from: IdsSupplier.java */
    public static abstract class a extends Binder implements InterfaceC17141a {
        /* JADX INFO: renamed from: a */
        public static InterfaceC17141a m74338a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.creator.IdsSupplier");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC17141a)) {
                return (InterfaceC17141a) iInterfaceQueryLocalInterface;
            }
            return new C26212a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.android.creator.IdsSupplier");
                boolean zMo74334a = mo74334a();
                parcel2.writeNoException();
                parcel2.writeInt(zMo74334a ? 1 : 0);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("com.android.creator.IdsSupplier");
                String strMo74333a = mo74333a(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strMo74333a);
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface("com.android.creator.IdsSupplier");
                String strMo74335b = mo74335b();
                parcel2.writeNoException();
                parcel2.writeString(strMo74335b);
                return true;
            }
            if (i == 4) {
                parcel.enforceInterface("com.android.creator.IdsSupplier");
                String strMo74337c = mo74337c();
                parcel2.writeNoException();
                parcel2.writeString(strMo74337c);
                return true;
            }
            if (i != 5) {
                if (i == 1598968902) {
                    parcel2.writeString("com.android.creator.IdsSupplier");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.android.creator.IdsSupplier");
            String strMo74336b = mo74336b(parcel.readString());
            parcel2.writeNoException();
            parcel2.writeString(strMo74336b);
            return true;
        }

        /* JADX INFO: renamed from: com.octopus.ad.d.a.a.a.a.a.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IdsSupplier.java */
        public static class C26212a implements InterfaceC17141a {

            /* JADX INFO: renamed from: a */
            public static InterfaceC17141a f63004a;

            /* JADX INFO: renamed from: b */
            private IBinder f63005b;

            public C26212a(IBinder iBinder) {
                this.f63005b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f63005b;
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1236a.p1237a.InterfaceC17141a
            /* JADX INFO: renamed from: a */
            public boolean mo74334a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.android.creator.IdsSupplier");
                    if (!this.f63005b.transact(1, parcelObtain, parcelObtain2, 0) && a.m74339d() != null) {
                        return a.m74339d().mo74334a();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1236a.p1237a.InterfaceC17141a
            /* JADX INFO: renamed from: a */
            public String mo74333a(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.android.creator.IdsSupplier");
                    parcelObtain.writeString(str);
                    if (!this.f63005b.transact(2, parcelObtain, parcelObtain2, 0) && a.m74339d() != null) {
                        return a.m74339d().mo74333a(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1236a.p1237a.InterfaceC17141a
            /* JADX INFO: renamed from: b */
            public String mo74335b() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.android.creator.IdsSupplier");
                    if (!this.f63005b.transact(3, parcelObtain, parcelObtain2, 0) && a.m74339d() != null) {
                        return a.m74339d().mo74335b();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1236a.p1237a.InterfaceC17141a
            /* JADX INFO: renamed from: c */
            public String mo74337c() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.android.creator.IdsSupplier");
                    if (!this.f63005b.transact(4, parcelObtain, parcelObtain2, 0) && a.m74339d() != null) {
                        return a.m74339d().mo74337c();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1236a.p1237a.InterfaceC17141a
            /* JADX INFO: renamed from: b */
            public String mo74336b(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.android.creator.IdsSupplier");
                    parcelObtain.writeString(str);
                    if (!this.f63005b.transact(5, parcelObtain, parcelObtain2, 0) && a.m74339d() != null) {
                        return a.m74339d().mo74336b(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public static InterfaceC17141a m74339d() {
            return C26212a.f63004a;
        }
    }
}
