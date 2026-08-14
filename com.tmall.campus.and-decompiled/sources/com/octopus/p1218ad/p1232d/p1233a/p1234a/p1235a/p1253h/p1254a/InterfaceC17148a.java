package com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1253h.p1254a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.alipay.sdk.p048m.p082q0.InterfaceC3765a;

/* JADX INFO: renamed from: com.octopus.ad.d.a.a.a.h.a.a */
/* JADX INFO: compiled from: IDeviceidInterface.java */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC17148a extends IInterface {
    /* JADX INFO: renamed from: a */
    String mo74376a() throws RemoteException;

    /* JADX INFO: renamed from: a */
    String mo74377a(String str) throws RemoteException;

    /* JADX INFO: renamed from: b */
    String mo74378b() throws RemoteException;

    /* JADX INFO: renamed from: b */
    String mo74379b(String str) throws RemoteException;

    /* JADX INFO: renamed from: c */
    String mo74380c(String str) throws RemoteException;

    /* JADX INFO: renamed from: c */
    boolean mo74381c() throws RemoteException;

    /* JADX INFO: renamed from: com.octopus.ad.d.a.a.a.h.a.a$a */
    /* JADX INFO: compiled from: IDeviceidInterface.java */
    public static abstract class a extends Binder implements InterfaceC17148a {
        /* JADX INFO: renamed from: a */
        public static InterfaceC17148a m74382a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC3765a.a.f5476a);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC17148a)) {
                return (InterfaceC17148a) iInterfaceQueryLocalInterface;
            }
            return new C26219a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString(InterfaceC3765a.a.f5476a);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(InterfaceC3765a.a.f5476a);
                    String strMo74376a = mo74376a();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo74376a);
                    return true;
                case 2:
                    parcel.enforceInterface(InterfaceC3765a.a.f5476a);
                    String strMo74378b = mo74378b();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo74378b);
                    return true;
                case 3:
                    parcel.enforceInterface(InterfaceC3765a.a.f5476a);
                    boolean zMo74381c = mo74381c();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo74381c ? 1 : 0);
                    return true;
                case 4:
                    parcel.enforceInterface(InterfaceC3765a.a.f5476a);
                    String strMo74377a = mo74377a(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo74377a);
                    return true;
                case 5:
                    parcel.enforceInterface(InterfaceC3765a.a.f5476a);
                    String strMo74379b = mo74379b(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo74379b);
                    return true;
                case 6:
                    parcel.enforceInterface(InterfaceC3765a.a.f5476a);
                    String strMo74380c = mo74380c(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo74380c);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: com.octopus.ad.d.a.a.a.h.a.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IDeviceidInterface.java */
        public static class C26219a implements InterfaceC17148a {

            /* JADX INFO: renamed from: a */
            public static InterfaceC17148a f63018a;

            /* JADX INFO: renamed from: b */
            private IBinder f63019b;

            public C26219a(IBinder iBinder) {
                this.f63019b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f63019b;
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1253h.p1254a.InterfaceC17148a
            /* JADX INFO: renamed from: a */
            public String mo74376a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    if (!this.f63019b.transact(1, parcelObtain, parcelObtain2, 0) && a.m74383d() != null) {
                        return a.m74383d().mo74376a();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1253h.p1254a.InterfaceC17148a
            /* JADX INFO: renamed from: b */
            public String mo74378b() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    if (!this.f63019b.transact(2, parcelObtain, parcelObtain2, 0) && a.m74383d() != null) {
                        return a.m74383d().mo74378b();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1253h.p1254a.InterfaceC17148a
            /* JADX INFO: renamed from: c */
            public boolean mo74381c() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    if (!this.f63019b.transact(3, parcelObtain, parcelObtain2, 0) && a.m74383d() != null) {
                        return a.m74383d().mo74381c();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1253h.p1254a.InterfaceC17148a
            /* JADX INFO: renamed from: a */
            public String mo74377a(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    parcelObtain.writeString(str);
                    if (!this.f63019b.transact(4, parcelObtain, parcelObtain2, 0) && a.m74383d() != null) {
                        return a.m74383d().mo74377a(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1253h.p1254a.InterfaceC17148a
            /* JADX INFO: renamed from: b */
            public String mo74379b(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    parcelObtain.writeString(str);
                    if (!this.f63019b.transact(5, parcelObtain, parcelObtain2, 0) && a.m74383d() != null) {
                        return a.m74383d().mo74379b(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1253h.p1254a.InterfaceC17148a
            /* JADX INFO: renamed from: c */
            public String mo74380c(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    parcelObtain.writeString(str);
                    if (!this.f63019b.transact(6, parcelObtain, parcelObtain2, 0) && a.m74383d() != null) {
                        return a.m74383d().mo74380c(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public static InterfaceC17148a m74383d() {
            return C26219a.f63018a;
        }
    }
}
