package com.byazt.p286bp;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.bp.vf */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC7266vf extends IInterface {
    /* JADX INFO: renamed from: a */
    String mo30088a() throws RemoteException;

    /* JADX INFO: renamed from: a */
    String mo30089a(String str) throws RemoteException;

    /* JADX INFO: renamed from: dt */
    String mo30090dt(String str) throws RemoteException;

    /* JADX INFO: renamed from: i */
    String mo30091i(String str) throws RemoteException;

    /* JADX INFO: renamed from: t */
    String mo30092t(String str) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    String mo30093vf(String str) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    boolean mo30094vf() throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.bp.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 129, 303})
    public static abstract class vf extends Binder implements InterfaceC7266vf {
        /* JADX INFO: renamed from: vf */
        public static InterfaceC7266vf m30096vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC7266vf)) {
                return (InterfaceC7266vf) iInterfaceQueryLocalInterface;
            }
            return new C25961vf(iBinder);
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
                    String strMo30093vf = mo30093vf(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo30093vf);
                    return true;
                case 2:
                    parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                    String strMo30089a = mo30089a(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo30089a);
                    return true;
                case 3:
                    parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                    String strMo30092t = mo30092t(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo30092t);
                    return true;
                case 4:
                    parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                    String strMo30090dt = mo30090dt(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo30090dt);
                    return true;
                case 5:
                    parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                    String strMo30091i = mo30091i(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo30091i);
                    return true;
                case 6:
                    parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                    boolean zMo30094vf = mo30094vf();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo30094vf ? 1 : 0);
                    return true;
                case 7:
                    parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                    String strMo30088a = mo30088a();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo30088a);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: com.byazt.bp.vf$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 129, 608})
        public static class C25961vf implements InterfaceC7266vf {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC7266vf f30458vf;

            /* JADX INFO: renamed from: a */
            public IBinder f30459a;

            public C25961vf(IBinder iBinder) {
                this.f30459a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f30459a;
            }

            @Override // com.byazt.p286bp.InterfaceC7266vf
            /* JADX INFO: renamed from: vf */
            public String mo30093vf(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    parcelObtain.writeString(str);
                    if (!this.f30459a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m30095t() != null) {
                        return vf.m30095t().mo30093vf(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p286bp.InterfaceC7266vf
            /* JADX INFO: renamed from: a */
            public String mo30089a(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    parcelObtain.writeString(str);
                    if (!this.f30459a.transact(2, parcelObtain, parcelObtain2, 0) && vf.m30095t() != null) {
                        return vf.m30095t().mo30089a(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p286bp.InterfaceC7266vf
            /* JADX INFO: renamed from: t */
            public String mo30092t(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    parcelObtain.writeString(str);
                    if (!this.f30459a.transact(3, parcelObtain, parcelObtain2, 0) && vf.m30095t() != null) {
                        return vf.m30095t().mo30092t(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p286bp.InterfaceC7266vf
            /* JADX INFO: renamed from: dt */
            public String mo30090dt(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    parcelObtain.writeString(str);
                    if (!this.f30459a.transact(4, parcelObtain, parcelObtain2, 0) && vf.m30095t() != null) {
                        return vf.m30095t().mo30090dt(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p286bp.InterfaceC7266vf
            /* JADX INFO: renamed from: i */
            public String mo30091i(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    parcelObtain.writeString(str);
                    if (!this.f30459a.transact(5, parcelObtain, parcelObtain2, 0) && vf.m30095t() != null) {
                        return vf.m30095t().mo30091i(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p286bp.InterfaceC7266vf
            /* JADX INFO: renamed from: vf */
            public boolean mo30094vf() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    if (!this.f30459a.transact(6, parcelObtain, parcelObtain2, 0) && vf.m30095t() != null) {
                        return vf.m30095t().mo30094vf();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p286bp.InterfaceC7266vf
            /* JADX INFO: renamed from: a */
            public String mo30088a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    if (!this.f30459a.transact(7, parcelObtain, parcelObtain2, 0) && vf.m30095t() != null) {
                        return vf.m30095t().mo30088a();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: t */
        public static InterfaceC7266vf m30095t() {
            return C25961vf.f30458vf;
        }
    }
}
