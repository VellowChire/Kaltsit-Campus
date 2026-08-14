package com.byazt.p286bp;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.bp.w */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC7267w extends IInterface {
    /* JADX INFO: renamed from: a */
    String mo30097a() throws RemoteException;

    /* JADX INFO: renamed from: dt */
    boolean mo30098dt() throws RemoteException;

    /* JADX INFO: renamed from: i */
    boolean mo30099i() throws RemoteException;

    /* JADX INFO: renamed from: t */
    String mo30100t() throws RemoteException;

    /* JADX INFO: renamed from: vf */
    String mo30101vf() throws RemoteException;

    /* JADX INFO: renamed from: w */
    void mo30102w() throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.bp.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 129, 480})
    public static abstract class vf extends Binder implements InterfaceC7267w {
        /* JADX INFO: renamed from: vf */
        public static InterfaceC7267w m30104vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bun.lib.MsaIdInterface");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC7267w)) {
                return (InterfaceC7267w) iInterfaceQueryLocalInterface;
            }
            return new C25962vf(iBinder);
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
                    String strMo30101vf = mo30101vf();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo30101vf);
                    return true;
                case 2:
                    parcel.enforceInterface("com.bun.lib.MsaIdInterface");
                    String strMo30097a = mo30097a();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo30097a);
                    return true;
                case 3:
                    parcel.enforceInterface("com.bun.lib.MsaIdInterface");
                    String strMo30100t = mo30100t();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo30100t);
                    return true;
                case 4:
                    parcel.enforceInterface("com.bun.lib.MsaIdInterface");
                    boolean zMo30098dt = mo30098dt();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo30098dt ? 1 : 0);
                    return true;
                case 5:
                    parcel.enforceInterface("com.bun.lib.MsaIdInterface");
                    boolean zMo30099i = mo30099i();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo30099i ? 1 : 0);
                    return true;
                case 6:
                    parcel.enforceInterface("com.bun.lib.MsaIdInterface");
                    mo30102w();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: com.byazt.bp.w$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 129, 1850})
        public static class C25962vf implements InterfaceC7267w {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC7267w f30460vf;

            /* JADX INFO: renamed from: a */
            public IBinder f30461a;

            public C25962vf(IBinder iBinder) {
                this.f30461a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f30461a;
            }

            @Override // com.byazt.p286bp.InterfaceC7267w
            /* JADX INFO: renamed from: vf */
            public String mo30101vf() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                    if (!this.f30461a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m30103mj() != null) {
                        return vf.m30103mj().mo30101vf();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p286bp.InterfaceC7267w
            /* JADX INFO: renamed from: a */
            public String mo30097a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                    if (!this.f30461a.transact(2, parcelObtain, parcelObtain2, 0) && vf.m30103mj() != null) {
                        return vf.m30103mj().mo30097a();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p286bp.InterfaceC7267w
            /* JADX INFO: renamed from: t */
            public String mo30100t() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                    if (!this.f30461a.transact(3, parcelObtain, parcelObtain2, 0) && vf.m30103mj() != null) {
                        return vf.m30103mj().mo30100t();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p286bp.InterfaceC7267w
            /* JADX INFO: renamed from: dt */
            public boolean mo30098dt() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                    if (!this.f30461a.transact(4, parcelObtain, parcelObtain2, 0) && vf.m30103mj() != null) {
                        return vf.m30103mj().mo30098dt();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p286bp.InterfaceC7267w
            /* JADX INFO: renamed from: i */
            public boolean mo30099i() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                    if (!this.f30461a.transact(5, parcelObtain, parcelObtain2, 0) && vf.m30103mj() != null) {
                        return vf.m30103mj().mo30099i();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p286bp.InterfaceC7267w
            /* JADX INFO: renamed from: w */
            public void mo30102w() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                    if (!this.f30461a.transact(6, parcelObtain, parcelObtain2, 0) && vf.m30103mj() != null) {
                        vf.m30103mj().mo30102w();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: mj */
        public static InterfaceC7267w m30103mj() {
            return C25962vf.f30460vf;
        }
    }
}
