package com.alipay.sdk.p048m.p082q0;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.alipay.sdk.m.q0.a */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC3765a extends IInterface {
    /* JADX INFO: renamed from: a */
    String mo2845a() throws RemoteException;

    /* JADX INFO: renamed from: a */
    String mo2846a(String str) throws RemoteException;

    /* JADX INFO: renamed from: b */
    String mo2847b() throws RemoteException;

    /* JADX INFO: renamed from: b */
    String mo2848b(String str) throws RemoteException;

    /* JADX INFO: renamed from: c */
    boolean mo2849c() throws RemoteException;

    /* JADX INFO: renamed from: c */
    boolean mo2850c(String str) throws RemoteException;

    /* JADX INFO: renamed from: com.alipay.sdk.m.q0.a$a */
    public static abstract class a extends Binder implements InterfaceC3765a {

        /* JADX INFO: renamed from: a */
        public static final String f5476a = "com.zui.deviceidservice.IDeviceidInterface";

        /* JADX INFO: renamed from: b */
        public static final int f5477b = 1;

        /* JADX INFO: renamed from: c */
        public static final int f5478c = 2;

        /* JADX INFO: renamed from: d */
        public static final int f5479d = 3;

        /* JADX INFO: renamed from: e */
        public static final int f5480e = 4;

        /* JADX INFO: renamed from: f */
        public static final int f5481f = 5;

        /* JADX INFO: renamed from: g */
        public static final int f5482g = 6;

        public a() {
            attachInterface(this, f5476a);
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC3765a m2851a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f5476a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC3765a)) ? new C25883a(iBinder) : (InterfaceC3765a) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString(f5476a);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(f5476a);
                    String strMo2845a = mo2845a();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo2845a);
                    return true;
                case 2:
                    parcel.enforceInterface(f5476a);
                    String strMo2847b = mo2847b();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo2847b);
                    return true;
                case 3:
                    parcel.enforceInterface(f5476a);
                    boolean zMo2849c = mo2849c();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo2849c ? 1 : 0);
                    return true;
                case 4:
                    parcel.enforceInterface(f5476a);
                    String strMo2848b = mo2848b(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo2848b);
                    return true;
                case 5:
                    parcel.enforceInterface(f5476a);
                    String strMo2846a = mo2846a(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo2846a);
                    return true;
                case 6:
                    parcel.enforceInterface(f5476a);
                    boolean zMo2850c = mo2850c(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo2850c ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: com.alipay.sdk.m.q0.a$a$a, reason: collision with other inner class name */
        public static class C25883a implements InterfaceC3765a {

            /* JADX INFO: renamed from: a */
            public IBinder f5483a;

            public C25883a(IBinder iBinder) {
                this.f5483a = iBinder;
            }

            @Override // com.alipay.sdk.p048m.p082q0.InterfaceC3765a
            /* JADX INFO: renamed from: a */
            public String mo2845a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f5476a);
                    this.f5483a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f5483a;
            }

            @Override // com.alipay.sdk.p048m.p082q0.InterfaceC3765a
            /* JADX INFO: renamed from: b */
            public String mo2847b() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f5476a);
                    this.f5483a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alipay.sdk.p048m.p082q0.InterfaceC3765a
            /* JADX INFO: renamed from: c */
            public boolean mo2849c() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f5476a);
                    this.f5483a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            /* JADX INFO: renamed from: d */
            public String m2852d() {
                return a.f5476a;
            }

            @Override // com.alipay.sdk.p048m.p082q0.InterfaceC3765a
            /* JADX INFO: renamed from: a */
            public String mo2846a(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f5476a);
                    parcelObtain.writeString(str);
                    this.f5483a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alipay.sdk.p048m.p082q0.InterfaceC3765a
            /* JADX INFO: renamed from: b */
            public String mo2848b(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f5476a);
                    parcelObtain.writeString(str);
                    this.f5483a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alipay.sdk.p048m.p082q0.InterfaceC3765a
            /* JADX INFO: renamed from: c */
            public boolean mo2850c(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f5476a);
                    parcelObtain.writeString(str);
                    this.f5483a.transact(6, parcelObtain, parcelObtain2, 0);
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
