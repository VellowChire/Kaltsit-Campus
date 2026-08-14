package com.octopus.p1218ad.p1221c.p1222a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.octopus.ad.c.a.b */
/* JADX INFO: compiled from: IDeviceIdManager.java */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC17101b extends IInterface {
    /* JADX INFO: renamed from: a */
    String mo74129a(String str) throws RemoteException;

    /* JADX INFO: renamed from: a */
    boolean mo74130a() throws RemoteException;

    /* JADX INFO: renamed from: b */
    String mo74131b() throws RemoteException;

    /* JADX INFO: renamed from: b */
    String mo74132b(String str) throws RemoteException;

    /* JADX INFO: renamed from: c */
    String mo74133c(String str) throws RemoteException;

    /* JADX INFO: renamed from: d */
    String mo74134d(String str) throws RemoteException;

    /* JADX INFO: renamed from: e */
    String mo74135e(String str) throws RemoteException;

    /* JADX INFO: renamed from: com.octopus.ad.c.a.b$a */
    /* JADX INFO: compiled from: IDeviceIdManager.java */
    public static abstract class a extends Binder implements InterfaceC17101b {
        /* JADX INFO: renamed from: a */
        public static InterfaceC17101b m74136a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC17101b)) {
                return (InterfaceC17101b) iInterfaceQueryLocalInterface;
            }
            return new C26206a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1598968902) {
                switch (i) {
                    case 1:
                        parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                        String strMo74129a = mo74129a(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeString(strMo74129a);
                        return true;
                    case 2:
                        parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                        String strMo74132b = mo74132b(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeString(strMo74132b);
                        return true;
                    case 3:
                        parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                        String strMo74133c = mo74133c(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeString(strMo74133c);
                        return true;
                    case 4:
                        parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                        String strMo74134d = mo74134d(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeString(strMo74134d);
                        return true;
                    case 5:
                        parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                        String strMo74135e = mo74135e(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeString(strMo74135e);
                        return true;
                    case 6:
                        parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                        boolean zMo74130a = mo74130a();
                        parcel2.writeNoException();
                        parcel2.writeInt(zMo74130a ? 1 : 0);
                        return true;
                    case 7:
                        parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                        String strMo74131b = mo74131b();
                        parcel2.writeNoException();
                        parcel2.writeString(strMo74131b);
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
            }
            parcel2.writeString("com.coolpad.deviceidsupport.IDeviceIdManager");
            return true;
        }

        /* JADX INFO: renamed from: com.octopus.ad.c.a.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IDeviceIdManager.java */
        public static class C26206a implements InterfaceC17101b {

            /* JADX INFO: renamed from: a */
            public static InterfaceC17101b f62846a;

            /* JADX INFO: renamed from: b */
            private IBinder f62847b;

            public C26206a(IBinder iBinder) {
                this.f62847b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f62847b;
            }

            @Override // com.octopus.p1218ad.p1221c.p1222a.InterfaceC17101b
            /* JADX INFO: renamed from: a */
            public String mo74129a(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    parcelObtain.writeString(str);
                    if (!this.f62847b.transact(1, parcelObtain, parcelObtain2, 0) && a.m74137c() != null) {
                        String strMo74129a = a.m74137c().mo74129a(str);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return strMo74129a;
                    }
                    parcelObtain2.readException();
                    String string = parcelObtain2.readString();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return string;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.octopus.p1218ad.p1221c.p1222a.InterfaceC17101b
            /* JADX INFO: renamed from: b */
            public String mo74132b(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    parcelObtain.writeString(str);
                    if (!this.f62847b.transact(2, parcelObtain, parcelObtain2, 0) && a.m74137c() != null) {
                        String strMo74132b = a.m74137c().mo74132b(str);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return strMo74132b;
                    }
                    parcelObtain2.readException();
                    String string = parcelObtain2.readString();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return string;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.octopus.p1218ad.p1221c.p1222a.InterfaceC17101b
            /* JADX INFO: renamed from: c */
            public String mo74133c(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    parcelObtain.writeString(str);
                    if (!this.f62847b.transact(3, parcelObtain, parcelObtain2, 0) && a.m74137c() != null) {
                        String strMo74133c = a.m74137c().mo74133c(str);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return strMo74133c;
                    }
                    parcelObtain2.readException();
                    String string = parcelObtain2.readString();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return string;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.octopus.p1218ad.p1221c.p1222a.InterfaceC17101b
            /* JADX INFO: renamed from: d */
            public String mo74134d(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    parcelObtain.writeString(str);
                    if (!this.f62847b.transact(4, parcelObtain, parcelObtain2, 0) && a.m74137c() != null) {
                        String strMo74134d = a.m74137c().mo74134d(str);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return strMo74134d;
                    }
                    parcelObtain2.readException();
                    String string = parcelObtain2.readString();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return string;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.octopus.p1218ad.p1221c.p1222a.InterfaceC17101b
            /* JADX INFO: renamed from: e */
            public String mo74135e(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    parcelObtain.writeString(str);
                    if (!this.f62847b.transact(5, parcelObtain, parcelObtain2, 0) && a.m74137c() != null) {
                        String strMo74135e = a.m74137c().mo74135e(str);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return strMo74135e;
                    }
                    parcelObtain2.readException();
                    String string = parcelObtain2.readString();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return string;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.octopus.p1218ad.p1221c.p1222a.InterfaceC17101b
            /* JADX INFO: renamed from: a */
            public boolean mo74130a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    if (!this.f62847b.transact(6, parcelObtain, parcelObtain2, 0) && a.m74137c() != null) {
                        boolean zMo74130a = a.m74137c().mo74130a();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return zMo74130a;
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1221c.p1222a.InterfaceC17101b
            /* JADX INFO: renamed from: b */
            public String mo74131b() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    if (!this.f62847b.transact(7, parcelObtain, parcelObtain2, 0) && a.m74137c() != null) {
                        String strMo74131b = a.m74137c().mo74131b();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return strMo74131b;
                    }
                    parcelObtain2.readException();
                    String string = parcelObtain2.readString();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return string;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public static InterfaceC17101b m74137c() {
            return C26206a.f62846a;
        }
    }
}
