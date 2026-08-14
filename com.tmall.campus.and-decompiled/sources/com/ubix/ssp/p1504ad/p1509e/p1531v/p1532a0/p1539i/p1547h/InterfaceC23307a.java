package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1547h;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.h.a */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC23307a extends IInterface {

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.h.a$a */
    public static abstract class a extends Binder implements InterfaceC23307a {

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.h.a$a$a, reason: collision with other inner class name */
        public static class C26315a implements InterfaceC23307a {

            /* JADX INFO: renamed from: a */
            public static InterfaceC23307a f72758a;

            /* JADX INFO: renamed from: b */
            private IBinder f72759b;

            public C26315a(IBinder iBinder) {
                this.f72759b = iBinder;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1547h.InterfaceC23307a
            /* JADX INFO: renamed from: a */
            public String mo79946a(String str, String str2, String str3) {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    if (this.f72759b.transact(1, parcelObtain, parcelObtain2, 0) || a.m79948n() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = a.m79948n().mo79946a(str, str2, str3);
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f72759b;
            }
        }

        public a() {
            attachInterface(this, "com.heytap.openid.IOpenID");
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC23307a m79947a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC23307a)) ? new C26315a(iBinder) : (InterfaceC23307a) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: n */
        public static InterfaceC23307a m79948n() {
            return C26315a.f72758a;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.heytap.openid.IOpenID");
                return true;
            }
            parcel.enforceInterface("com.heytap.openid.IOpenID");
            String strMo79946a = mo79946a(parcel.readString(), parcel.readString(), parcel.readString());
            parcel2.writeNoException();
            parcel2.writeString(strMo79946a);
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    String mo79946a(String str, String str2, String str3);
}
