package com.alipay.sdk.p048m.p070k0;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.alipay.sdk.m.k0.a */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC3720a extends IInterface {
    /* JADX INFO: renamed from: a */
    String mo2642a() throws RemoteException;

    /* JADX INFO: renamed from: a */
    String mo2643a(String str) throws RemoteException;

    /* JADX INFO: renamed from: b */
    String mo2644b(String str) throws RemoteException;

    /* JADX INFO: renamed from: com.alipay.sdk.m.k0.a$a */
    public static abstract class a extends Binder implements InterfaceC3720a {

        /* JADX INFO: renamed from: a */
        public static final String f5171a = "com.samsung.android.deviceidservice.IDeviceIdService";

        /* JADX INFO: renamed from: b */
        public static final int f5172b = 1;

        /* JADX INFO: renamed from: c */
        public static final int f5173c = 2;

        /* JADX INFO: renamed from: d */
        public static final int f5174d = 3;

        public a() {
            attachInterface(this, f5171a);
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC3720a m2645a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f5171a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC3720a)) ? new C25882a(iBinder) : (InterfaceC3720a) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(f5171a);
                String strMo2642a = mo2642a();
                parcel2.writeNoException();
                parcel2.writeString(strMo2642a);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(f5171a);
                String strMo2644b = mo2644b(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strMo2644b);
                return true;
            }
            if (i != 3) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString(f5171a);
                return true;
            }
            parcel.enforceInterface(f5171a);
            String strMo2643a = mo2643a(parcel.readString());
            parcel2.writeNoException();
            parcel2.writeString(strMo2643a);
            return true;
        }

        /* JADX INFO: renamed from: com.alipay.sdk.m.k0.a$a$a, reason: collision with other inner class name */
        public static class C25882a implements InterfaceC3720a {

            /* JADX INFO: renamed from: a */
            public IBinder f5175a;

            public C25882a(IBinder iBinder) {
                this.f5175a = iBinder;
            }

            @Override // com.alipay.sdk.p048m.p070k0.InterfaceC3720a
            /* JADX INFO: renamed from: a */
            public String mo2642a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f5171a);
                    this.f5175a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f5175a;
            }

            @Override // com.alipay.sdk.p048m.p070k0.InterfaceC3720a
            /* JADX INFO: renamed from: b */
            public String mo2644b(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f5171a);
                    parcelObtain.writeString(str);
                    this.f5175a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            /* JADX INFO: renamed from: d */
            public String m2646d() {
                return a.f5171a;
            }

            @Override // com.alipay.sdk.p048m.p070k0.InterfaceC3720a
            /* JADX INFO: renamed from: a */
            public String mo2643a(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f5171a);
                    parcelObtain.writeString(str);
                    this.f5175a.transact(3, parcelObtain, parcelObtain2, 0);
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
