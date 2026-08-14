package com.qumeng.advlib.open.oaid.p1277qm.qma.p1280qm;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qm.qma.qm.a */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC17433a extends IInterface {

    /* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qm.qma.qm.a$a */
    public static class a implements InterfaceC17433a {
        @Override // com.qumeng.advlib.open.oaid.p1277qm.qma.p1280qm.InterfaceC17433a
        /* JADX INFO: renamed from: a */
        public String mo76434a(String str, String str2, String str3) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    String mo76434a(String str, String str2, String str3) throws RemoteException;

    /* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qm.qma.qm.a$b */
    public static abstract class b extends Binder implements InterfaceC17433a {

        /* JADX INFO: renamed from: a */
        private static final String f64940a = "com.heytap.openid.IOpenID";

        /* JADX INFO: renamed from: b */
        static final int f64941b = 1;

        /* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qm.qma.qm.a$b$a */
        public static class a implements InterfaceC17433a {

            /* JADX INFO: renamed from: b */
            public static InterfaceC17433a f64942b;

            /* JADX INFO: renamed from: a */
            private IBinder f64943a;

            public a(IBinder iBinder) {
                this.f64943a = iBinder;
            }

            @Override // com.qumeng.advlib.open.oaid.p1277qm.qma.p1280qm.InterfaceC17433a
            /* JADX INFO: renamed from: a */
            public String mo76434a(String str, String str2, String str3) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f64940a);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    if (!this.f64943a.transact(1, parcelObtain, parcelObtain2, 0) && b.m76437h() != null) {
                        return b.m76437h().mo76434a(str, str2, str3);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f64943a;
            }

            /* JADX INFO: renamed from: h */
            public String m76438h() {
                return b.f64940a;
            }
        }

        public b() {
            attachInterface(this, f64940a);
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC17433a m76435a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f64940a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC17433a)) ? new a(iBinder) : (InterfaceC17433a) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: h */
        public static InterfaceC17433a m76437h() {
            return a.f64942b;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString(f64940a);
                return true;
            }
            parcel.enforceInterface(f64940a);
            String strMo76434a = mo76434a(parcel.readString(), parcel.readString(), parcel.readString());
            parcel2.writeNoException();
            parcel2.writeString(strMo76434a);
            return true;
        }

        /* JADX INFO: renamed from: a */
        public static boolean m76436a(InterfaceC17433a interfaceC17433a) {
            if (a.f64942b != null || interfaceC17433a == null) {
                return false;
            }
            a.f64942b = interfaceC17433a;
            return true;
        }
    }
}
