package com.byazt.p286bp;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.bp.dt */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC7263dt extends IInterface {
    /* JADX INFO: renamed from: a */
    String mo30074a() throws RemoteException;

    /* JADX INFO: renamed from: dt */
    String mo30075dt() throws RemoteException;

    /* JADX INFO: renamed from: i */
    String mo30076i() throws RemoteException;

    /* JADX INFO: renamed from: t */
    String mo30077t() throws RemoteException;

    /* JADX INFO: renamed from: vf */
    boolean mo30078vf() throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.bp.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 129, 111})
    public static abstract class vf extends Binder implements InterfaceC7263dt {
        /* JADX INFO: renamed from: vf */
        public static InterfaceC7263dt m30079vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC7263dt)) {
                return (InterfaceC7263dt) iInterfaceQueryLocalInterface;
            }
            return new C25958vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                boolean zMo30078vf = mo30078vf();
                parcel2.writeNoException();
                parcel2.writeInt(zMo30078vf ? 1 : 0);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                String strMo30074a = mo30074a();
                parcel2.writeNoException();
                parcel2.writeString(strMo30074a);
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                String strMo30077t = mo30077t();
                parcel2.writeNoException();
                parcel2.writeString(strMo30077t);
                return true;
            }
            if (i == 4) {
                parcel.enforceInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                String strMo30075dt = mo30075dt();
                parcel2.writeNoException();
                parcel2.writeString(strMo30075dt);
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
            String strMo30076i = mo30076i();
            parcel2.writeNoException();
            parcel2.writeString(strMo30076i);
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.bp.dt$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 129, 1320})
        public static class C25958vf implements InterfaceC7263dt {

            /* JADX INFO: renamed from: vf */
            public IBinder f30455vf;

            public C25958vf(IBinder iBinder) {
                this.f30455vf = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f30455vf;
            }

            @Override // com.byazt.p286bp.InterfaceC7263dt
            /* JADX INFO: renamed from: vf */
            public boolean mo30078vf() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                    this.f30455vf.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p286bp.InterfaceC7263dt
            /* JADX INFO: renamed from: a */
            public String mo30074a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                    this.f30455vf.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p286bp.InterfaceC7263dt
            /* JADX INFO: renamed from: t */
            public String mo30077t() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                    this.f30455vf.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p286bp.InterfaceC7263dt
            /* JADX INFO: renamed from: dt */
            public String mo30075dt() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                    this.f30455vf.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p286bp.InterfaceC7263dt
            /* JADX INFO: renamed from: i */
            public String mo30076i() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                    this.f30455vf.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
