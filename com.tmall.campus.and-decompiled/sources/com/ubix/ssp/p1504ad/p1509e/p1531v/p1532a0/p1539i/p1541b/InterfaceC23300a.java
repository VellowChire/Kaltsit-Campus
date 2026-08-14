package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1541b;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.alipay.sdk.p048m.p053c.C3658b;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.b.a */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC23300a extends IInterface {

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.b.a$a */
    public static abstract class a extends Binder implements InterfaceC23300a {

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.b.a$a$a, reason: collision with other inner class name */
        public static class C26308a implements InterfaceC23300a {

            /* JADX INFO: renamed from: a */
            public static InterfaceC23300a f72744a;

            /* JADX INFO: renamed from: b */
            private IBinder f72745b;

            public C26308a(IBinder iBinder) {
                this.f72745b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f72745b;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1541b.InterfaceC23300a
            /* JADX INFO: renamed from: g */
            public boolean mo79902g() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(C3658b.f4934a);
                    if (!this.f72745b.transact(2, parcelObtain, parcelObtain2, 0) && a.m79905n() != null) {
                        return a.m79905n().mo79902g();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1541b.InterfaceC23300a
            /* JADX INFO: renamed from: j */
            public String mo79903j() {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(C3658b.f4934a);
                    if (this.f72745b.transact(1, parcelObtain, parcelObtain2, 0) || a.m79905n() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = a.m79905n().mo79903j();
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, C3658b.f4934a);
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC23300a m79904a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(C3658b.f4934a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC23300a)) ? new C26308a(iBinder) : (InterfaceC23300a) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: n */
        public static InterfaceC23300a m79905n() {
            return C26308a.f72744a;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface(C3658b.f4934a);
                String strMo79903j = mo79903j();
                parcel2.writeNoException();
                parcel2.writeString(strMo79903j);
                return true;
            }
            if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString(C3658b.f4934a);
                return true;
            }
            parcel.enforceInterface(C3658b.f4934a);
            boolean zMo79902g = mo79902g();
            parcel2.writeNoException();
            parcel2.writeInt(zMo79902g ? 1 : 0);
            return true;
        }
    }

    /* JADX INFO: renamed from: g */
    boolean mo79902g();

    /* JADX INFO: renamed from: j */
    String mo79903j();
}
