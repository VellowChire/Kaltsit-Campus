package com.byazt.p286bp;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.alipay.sdk.p048m.p070k0.InterfaceC3720a;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.bp.a */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC7262a extends IInterface {
    /* JADX INFO: renamed from: a */
    String mo30070a(String str) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    String mo30071vf() throws RemoteException;

    /* JADX INFO: renamed from: vf */
    String mo30072vf(String str) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.bp.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 129, 108})
    public static abstract class vf extends Binder implements InterfaceC7262a {
        /* JADX INFO: renamed from: vf */
        public static InterfaceC7262a m30073vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC3720a.a.f5171a);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC7262a)) {
                return (InterfaceC7262a) iInterfaceQueryLocalInterface;
            }
            return new C25957vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(InterfaceC3720a.a.f5171a);
                String strMo30071vf = mo30071vf();
                parcel2.writeNoException();
                parcel2.writeString(strMo30071vf);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(InterfaceC3720a.a.f5171a);
                String strMo30072vf = mo30072vf(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strMo30072vf);
                return true;
            }
            if (i != 3) {
                if (i == 1598968902) {
                    parcel2.writeString(InterfaceC3720a.a.f5171a);
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(InterfaceC3720a.a.f5171a);
            String strMo30070a = mo30070a(parcel.readString());
            parcel2.writeNoException();
            parcel2.writeString(strMo30070a);
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.bp.a$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 129, 1261})
        public static class C25957vf implements InterfaceC7262a {

            /* JADX INFO: renamed from: vf */
            public IBinder f30454vf;

            public C25957vf(IBinder iBinder) {
                this.f30454vf = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f30454vf;
            }

            @Override // com.byazt.p286bp.InterfaceC7262a
            /* JADX INFO: renamed from: vf */
            public String mo30071vf() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3720a.a.f5171a);
                    this.f30454vf.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p286bp.InterfaceC7262a
            /* JADX INFO: renamed from: vf */
            public String mo30072vf(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3720a.a.f5171a);
                    parcelObtain.writeString(str);
                    this.f30454vf.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p286bp.InterfaceC7262a
            /* JADX INFO: renamed from: a */
            public String mo30070a(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3720a.a.f5171a);
                    parcelObtain.writeString(str);
                    this.f30454vf.transact(3, parcelObtain, parcelObtain2, 0);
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
