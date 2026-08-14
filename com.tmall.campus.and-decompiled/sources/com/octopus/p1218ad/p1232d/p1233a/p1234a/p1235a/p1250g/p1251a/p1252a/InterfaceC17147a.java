package com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1250g.p1251a.p1252a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.alipay.sdk.p048m.p053c.C3658b;

/* JADX INFO: renamed from: com.octopus.ad.d.a.a.a.g.a.a.a */
/* JADX INFO: compiled from: OpenDeviceIdentifierService.java */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC17147a extends IInterface {
    /* JADX INFO: renamed from: a */
    String mo74372a() throws RemoteException;

    /* JADX INFO: renamed from: b */
    boolean mo74373b() throws RemoteException;

    /* JADX INFO: renamed from: com.octopus.ad.d.a.a.a.g.a.a.a$a */
    /* JADX INFO: compiled from: OpenDeviceIdentifierService.java */
    public static abstract class a extends Binder implements InterfaceC17147a {
        /* JADX INFO: renamed from: a */
        public static InterfaceC17147a m74374a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(C3658b.f4934a);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC17147a)) {
                return (InterfaceC17147a) iInterfaceQueryLocalInterface;
            }
            return new C26218a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(C3658b.f4934a);
                String strMo74372a = mo74372a();
                parcel2.writeNoException();
                parcel2.writeString(strMo74372a);
                return true;
            }
            if (i != 2) {
                if (i == 1598968902) {
                    parcel2.writeString(C3658b.f4934a);
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(C3658b.f4934a);
            boolean zMo74373b = mo74373b();
            parcel2.writeNoException();
            parcel2.writeInt(zMo74373b ? 1 : 0);
            return true;
        }

        /* JADX INFO: renamed from: com.octopus.ad.d.a.a.a.g.a.a.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OpenDeviceIdentifierService.java */
        public static class C26218a implements InterfaceC17147a {

            /* JADX INFO: renamed from: a */
            public static InterfaceC17147a f63016a;

            /* JADX INFO: renamed from: b */
            private IBinder f63017b;

            public C26218a(IBinder iBinder) {
                this.f63017b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f63017b;
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1250g.p1251a.p1252a.InterfaceC17147a
            /* JADX INFO: renamed from: a */
            public String mo74372a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(C3658b.f4934a);
                    if (!this.f63017b.transact(1, parcelObtain, parcelObtain2, 0) && a.m74375c() != null) {
                        return a.m74375c().mo74372a();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1250g.p1251a.p1252a.InterfaceC17147a
            /* JADX INFO: renamed from: b */
            public boolean mo74373b() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(C3658b.f4934a);
                    if (!this.f63017b.transact(2, parcelObtain, parcelObtain2, 0) && a.m74375c() != null) {
                        return a.m74375c().mo74373b();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public static InterfaceC17147a m74375c() {
            return C26218a.f63016a;
        }
    }
}
