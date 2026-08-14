package com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1247f.p1248a.p1249a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.alipay.sdk.p048m.p070k0.InterfaceC3720a;

/* JADX INFO: renamed from: com.octopus.ad.d.a.a.a.f.a.a.a */
/* JADX INFO: compiled from: IDeviceIdService.java */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC17146a extends IInterface {
    /* JADX INFO: renamed from: a */
    String mo74367a() throws RemoteException;

    /* JADX INFO: renamed from: a */
    String mo74368a(String str) throws RemoteException;

    /* JADX INFO: renamed from: b */
    String mo74369b(String str) throws RemoteException;

    /* JADX INFO: renamed from: com.octopus.ad.d.a.a.a.f.a.a.a$a */
    /* JADX INFO: compiled from: IDeviceIdService.java */
    public static abstract class a extends Binder implements InterfaceC17146a {
        /* JADX INFO: renamed from: a */
        public static InterfaceC17146a m74370a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC3720a.a.f5171a);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC17146a)) {
                return (InterfaceC17146a) iInterfaceQueryLocalInterface;
            }
            return new C26217a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(InterfaceC3720a.a.f5171a);
                String strMo74367a = mo74367a();
                parcel2.writeNoException();
                parcel2.writeString(strMo74367a);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(InterfaceC3720a.a.f5171a);
                String strMo74368a = mo74368a(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strMo74368a);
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
            String strMo74369b = mo74369b(parcel.readString());
            parcel2.writeNoException();
            parcel2.writeString(strMo74369b);
            return true;
        }

        /* JADX INFO: renamed from: com.octopus.ad.d.a.a.a.f.a.a.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IDeviceIdService.java */
        public static class C26217a implements InterfaceC17146a {

            /* JADX INFO: renamed from: a */
            public static InterfaceC17146a f63014a;

            /* JADX INFO: renamed from: b */
            private IBinder f63015b;

            public C26217a(IBinder iBinder) {
                this.f63015b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f63015b;
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1247f.p1248a.p1249a.InterfaceC17146a
            /* JADX INFO: renamed from: a */
            public String mo74367a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3720a.a.f5171a);
                    if (!this.f63015b.transact(1, parcelObtain, parcelObtain2, 0) && a.m74371b() != null) {
                        return a.m74371b().mo74367a();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1247f.p1248a.p1249a.InterfaceC17146a
            /* JADX INFO: renamed from: a */
            public String mo74368a(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3720a.a.f5171a);
                    parcelObtain.writeString(str);
                    if (!this.f63015b.transact(2, parcelObtain, parcelObtain2, 0) && a.m74371b() != null) {
                        return a.m74371b().mo74368a(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1247f.p1248a.p1249a.InterfaceC17146a
            /* JADX INFO: renamed from: b */
            public String mo74369b(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3720a.a.f5171a);
                    parcelObtain.writeString(str);
                    if (!this.f63015b.transact(3, parcelObtain, parcelObtain2, 0) && a.m74371b() != null) {
                        return a.m74371b().mo74369b(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public static InterfaceC17146a m74371b() {
            return C26217a.f63014a;
        }
    }
}
