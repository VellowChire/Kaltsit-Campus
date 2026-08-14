package com.byazt.p286bp;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.alipay.sdk.p048m.p082q0.InterfaceC3765a;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.bp.t */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC7265t extends IInterface {
    /* JADX INFO: renamed from: a */
    String mo30082a() throws RemoteException;

    /* JADX INFO: renamed from: a */
    String mo30083a(String str) throws RemoteException;

    /* JADX INFO: renamed from: t */
    boolean mo30084t() throws RemoteException;

    /* JADX INFO: renamed from: vf */
    String mo30085vf() throws RemoteException;

    /* JADX INFO: renamed from: vf */
    String mo30086vf(String str) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.bp.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 129, 77})
    public static abstract class vf extends Binder implements InterfaceC7265t {
        /* JADX INFO: renamed from: vf */
        public static InterfaceC7265t m30087vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC3765a.a.f5476a);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC7265t)) {
                return (InterfaceC7265t) iInterfaceQueryLocalInterface;
            }
            return new C25960vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(InterfaceC3765a.a.f5476a);
                String strMo30085vf = mo30085vf();
                parcel2.writeNoException();
                parcel2.writeString(strMo30085vf);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(InterfaceC3765a.a.f5476a);
                String strMo30082a = mo30082a();
                parcel2.writeNoException();
                parcel2.writeString(strMo30082a);
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface(InterfaceC3765a.a.f5476a);
                boolean zMo30084t = mo30084t();
                parcel2.writeNoException();
                parcel2.writeInt(zMo30084t ? 1 : 0);
                return true;
            }
            if (i == 4) {
                parcel.enforceInterface(InterfaceC3765a.a.f5476a);
                String strMo30086vf = mo30086vf(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strMo30086vf);
                return true;
            }
            if (i != 5) {
                if (i == 1598968902) {
                    parcel2.writeString(InterfaceC3765a.a.f5476a);
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(InterfaceC3765a.a.f5476a);
            String strMo30083a = mo30083a(parcel.readString());
            parcel2.writeNoException();
            parcel2.writeString(strMo30083a);
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.bp.t$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 129, 1522})
        public static class C25960vf implements InterfaceC7265t {

            /* JADX INFO: renamed from: vf */
            public IBinder f30457vf;

            public C25960vf(IBinder iBinder) {
                this.f30457vf = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f30457vf;
            }

            @Override // com.byazt.p286bp.InterfaceC7265t
            /* JADX INFO: renamed from: vf */
            public String mo30085vf() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    this.f30457vf.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p286bp.InterfaceC7265t
            /* JADX INFO: renamed from: a */
            public String mo30082a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    this.f30457vf.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p286bp.InterfaceC7265t
            /* JADX INFO: renamed from: t */
            public boolean mo30084t() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    this.f30457vf.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p286bp.InterfaceC7265t
            /* JADX INFO: renamed from: vf */
            public String mo30086vf(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    parcelObtain.writeString(str);
                    this.f30457vf.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p286bp.InterfaceC7265t
            /* JADX INFO: renamed from: a */
            public String mo30083a(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    parcelObtain.writeString(str);
                    this.f30457vf.transact(5, parcelObtain, parcelObtain2, 0);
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
