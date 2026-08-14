package com.octopus.p1218ad.p1221c.p1225d;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.octopus.ad.c.d.a */
/* JADX INFO: compiled from: IDeviceidInterface.java */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC17109a extends IInterface {
    /* JADX INFO: renamed from: a */
    String mo74158a() throws RemoteException;

    /* JADX INFO: renamed from: a */
    String mo74159a(String str) throws RemoteException;

    /* JADX INFO: renamed from: b */
    String mo74160b() throws RemoteException;

    /* JADX INFO: renamed from: b */
    String mo74161b(String str) throws RemoteException;

    /* JADX INFO: renamed from: c */
    boolean mo74162c() throws RemoteException;

    /* JADX INFO: renamed from: c */
    boolean mo74163c(String str) throws RemoteException;

    /* JADX INFO: renamed from: com.octopus.ad.c.d.a$a */
    /* JADX INFO: compiled from: IDeviceidInterface.java */
    public static abstract class a extends Binder implements InterfaceC17109a {
        /* JADX INFO: renamed from: a */
        public static InterfaceC17109a m74164a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("org.repackage.com.zui.deviceidservice.IDeviceidInterface");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC17109a)) {
                return (InterfaceC17109a) iInterfaceQueryLocalInterface;
            }
            return new C26209a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1598968902) {
                switch (i) {
                    case 1:
                        parcel.enforceInterface("org.repackage.com.zui.deviceidservice.IDeviceidInterface");
                        String strMo74158a = mo74158a();
                        parcel2.writeNoException();
                        parcel2.writeString(strMo74158a);
                        return true;
                    case 2:
                        parcel.enforceInterface("org.repackage.com.zui.deviceidservice.IDeviceidInterface");
                        String strMo74160b = mo74160b();
                        parcel2.writeNoException();
                        parcel2.writeString(strMo74160b);
                        return true;
                    case 3:
                        parcel.enforceInterface("org.repackage.com.zui.deviceidservice.IDeviceidInterface");
                        boolean zMo74162c = mo74162c();
                        parcel2.writeNoException();
                        parcel2.writeInt(zMo74162c ? 1 : 0);
                        return true;
                    case 4:
                        parcel.enforceInterface("org.repackage.com.zui.deviceidservice.IDeviceidInterface");
                        String strMo74159a = mo74159a(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeString(strMo74159a);
                        return true;
                    case 5:
                        parcel.enforceInterface("org.repackage.com.zui.deviceidservice.IDeviceidInterface");
                        String strMo74161b = mo74161b(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeString(strMo74161b);
                        return true;
                    case 6:
                        parcel.enforceInterface("org.repackage.com.zui.deviceidservice.IDeviceidInterface");
                        boolean zMo74163c = mo74163c(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(zMo74163c ? 1 : 0);
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
            }
            parcel2.writeString("org.repackage.com.zui.deviceidservice.IDeviceidInterface");
            return true;
        }

        /* JADX INFO: renamed from: com.octopus.ad.c.d.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IDeviceidInterface.java */
        public static class C26209a implements InterfaceC17109a {

            /* JADX INFO: renamed from: a */
            private IBinder f62858a;

            public C26209a(IBinder iBinder) {
                this.f62858a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f62858a;
            }

            @Override // com.octopus.p1218ad.p1221c.p1225d.InterfaceC17109a
            /* JADX INFO: renamed from: a */
            public String mo74158a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("org.repackage.com.zui.deviceidservice.IDeviceidInterface");
                    this.f62858a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1221c.p1225d.InterfaceC17109a
            /* JADX INFO: renamed from: b */
            public String mo74160b() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("org.repackage.com.zui.deviceidservice.IDeviceidInterface");
                    this.f62858a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1221c.p1225d.InterfaceC17109a
            /* JADX INFO: renamed from: c */
            public boolean mo74162c() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("org.repackage.com.zui.deviceidservice.IDeviceidInterface");
                    this.f62858a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1221c.p1225d.InterfaceC17109a
            /* JADX INFO: renamed from: a */
            public String mo74159a(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("org.repackage.com.zui.deviceidservice.IDeviceidInterface");
                    parcelObtain.writeString(str);
                    this.f62858a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1221c.p1225d.InterfaceC17109a
            /* JADX INFO: renamed from: b */
            public String mo74161b(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("org.repackage.com.zui.deviceidservice.IDeviceidInterface");
                    parcelObtain.writeString(str);
                    this.f62858a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1221c.p1225d.InterfaceC17109a
            /* JADX INFO: renamed from: c */
            public boolean mo74163c(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("org.repackage.com.zui.deviceidservice.IDeviceidInterface");
                    parcelObtain.writeString(str);
                    this.f62858a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
