package com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1245e.p1246a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.octopus.ad.d.a.a.a.e.a.a */
/* JADX INFO: compiled from: IOpenID.java */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC17145a extends IInterface {
    /* JADX INFO: renamed from: a */
    String mo74364a(String str, String str2, String str3) throws RemoteException;

    /* JADX INFO: renamed from: com.octopus.ad.d.a.a.a.e.a.a$a */
    /* JADX INFO: compiled from: IOpenID.java */
    public static abstract class a extends Binder implements InterfaceC17145a {
        /* JADX INFO: renamed from: a */
        public static InterfaceC17145a m74366a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC17145a)) {
                return (InterfaceC17145a) iInterfaceQueryLocalInterface;
            }
            return new C26216a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString("com.heytap.openid.IOpenID");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.heytap.openid.IOpenID");
            String strMo74364a = mo74364a(parcel.readString(), parcel.readString(), parcel.readString());
            parcel2.writeNoException();
            parcel2.writeString(strMo74364a);
            return true;
        }

        /* JADX INFO: renamed from: com.octopus.ad.d.a.a.a.e.a.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IOpenID.java */
        public static class C26216a implements InterfaceC17145a {

            /* JADX INFO: renamed from: a */
            public static InterfaceC17145a f63012a;

            /* JADX INFO: renamed from: b */
            private IBinder f63013b;

            public C26216a(IBinder iBinder) {
                this.f63013b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f63013b;
            }

            @Override // com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1245e.p1246a.InterfaceC17145a
            /* JADX INFO: renamed from: a */
            public String mo74364a(String str, String str2, String str3) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    if (!this.f63013b.transact(1, parcelObtain, parcelObtain2, 0) && a.m74365a() != null) {
                        return a.m74365a().mo74364a(str, str2, str3);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC17145a m74365a() {
            return C26216a.f63012a;
        }
    }
}
