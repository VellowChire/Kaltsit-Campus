package com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1243d.p1244a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.octopus.ad.d.a.a.a.d.a.a */
/* JADX INFO: compiled from: IDeviceIdManager.java */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC17144a extends IInterface {
    /* JADX INFO: renamed from: a */
    String mo74355a(String str) throws RemoteException;

    /* JADX INFO: renamed from: a */
    boolean mo74356a() throws RemoteException;

    /* JADX INFO: renamed from: b */
    String mo74357b() throws RemoteException;

    /* JADX INFO: renamed from: b */
    String mo74358b(String str) throws RemoteException;

    /* JADX INFO: renamed from: c */
    String mo74359c(String str) throws RemoteException;

    /* JADX INFO: renamed from: d */
    String mo74360d(String str) throws RemoteException;

    /* JADX INFO: renamed from: e */
    String mo74361e(String str) throws RemoteException;

    /* JADX INFO: renamed from: com.octopus.ad.d.a.a.a.d.a.a$a */
    /* JADX INFO: compiled from: IDeviceIdManager.java */
    public static abstract class a extends Binder implements InterfaceC17144a {
        /* JADX INFO: renamed from: a */
        public static InterfaceC17144a m74362a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC17144a)) {
                return (InterfaceC17144a) iInterfaceQueryLocalInterface;
            }
            return new C26215a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.coolpad.deviceidsupport.IDeviceIdManager");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                    String strMo74355a = mo74355a(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo74355a);
                    return true;
                case 2:
                    parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                    String strMo74358b = mo74358b(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo74358b);
                    return true;
                case 3:
                    parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                    String strMo74359c = mo74359c(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo74359c);
                    return true;
                case 4:
                    parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                    String strMo74360d = mo74360d(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo74360d);
                    return true;
                case 5:
                    parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                    String strMo74361e = mo74361e(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo74361e);
                    return true;
                case 6:
                    parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                    boolean zMo74356a = mo74356a();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo74356a ? 1 : 0);
                    return true;
                case 7:
                    parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                    String strMo74357b = mo74357b();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo74357b);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: com.octopus.ad.d.a.a.a.d.a.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IDeviceIdManager.java */
        public static class C26215a implements InterfaceC17144a {

            /* JADX INFO: renamed from: a */
            public static InterfaceC17144a f63010a;

            /* JADX INFO: renamed from: b */
            private IBinder f63011b;

            public C26215a(IBinder iBinder) {
                this.f63011b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f63011b;
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1243d.p1244a.InterfaceC17144a
            /* JADX INFO: renamed from: a */
            public String mo74355a(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    parcelObtain.writeString(str);
                    if (!this.f63011b.transact(1, parcelObtain, parcelObtain2, 0) && a.m74363c() != null) {
                        return a.m74363c().mo74355a(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1243d.p1244a.InterfaceC17144a
            /* JADX INFO: renamed from: b */
            public String mo74358b(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    parcelObtain.writeString(str);
                    if (!this.f63011b.transact(2, parcelObtain, parcelObtain2, 0) && a.m74363c() != null) {
                        return a.m74363c().mo74358b(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1243d.p1244a.InterfaceC17144a
            /* JADX INFO: renamed from: c */
            public String mo74359c(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    parcelObtain.writeString(str);
                    if (!this.f63011b.transact(3, parcelObtain, parcelObtain2, 0) && a.m74363c() != null) {
                        return a.m74363c().mo74359c(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1243d.p1244a.InterfaceC17144a
            /* JADX INFO: renamed from: d */
            public String mo74360d(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    parcelObtain.writeString(str);
                    if (!this.f63011b.transact(4, parcelObtain, parcelObtain2, 0) && a.m74363c() != null) {
                        return a.m74363c().mo74360d(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1243d.p1244a.InterfaceC17144a
            /* JADX INFO: renamed from: e */
            public String mo74361e(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    parcelObtain.writeString(str);
                    if (!this.f63011b.transact(5, parcelObtain, parcelObtain2, 0) && a.m74363c() != null) {
                        return a.m74363c().mo74361e(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1243d.p1244a.InterfaceC17144a
            /* JADX INFO: renamed from: a */
            public boolean mo74356a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    if (!this.f63011b.transact(6, parcelObtain, parcelObtain2, 0) && a.m74363c() != null) {
                        return a.m74363c().mo74356a();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1243d.p1244a.InterfaceC17144a
            /* JADX INFO: renamed from: b */
            public String mo74357b() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    if (!this.f63011b.transact(7, parcelObtain, parcelObtain2, 0) && a.m74363c() != null) {
                        return a.m74363c().mo74357b();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public static InterfaceC17144a m74363c() {
            return C26215a.f63010a;
        }
    }
}
