package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1543d;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.alipay.sdk.p048m.p070k0.InterfaceC3720a;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.d.a */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC23302a extends IInterface {

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.d.a$a */
    public static abstract class a extends Binder implements InterfaceC23302a {

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.d.a$a$a, reason: collision with other inner class name */
        public static class C26310a implements InterfaceC23302a {

            /* JADX INFO: renamed from: a */
            public static InterfaceC23302a f72748a;

            /* JADX INFO: renamed from: b */
            private IBinder f72749b;

            public C26310a(IBinder iBinder) {
                this.f72749b = iBinder;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1543d.InterfaceC23302a
            /* JADX INFO: renamed from: a */
            public String mo79913a() {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3720a.a.f5171a);
                    if (this.f72749b.transact(1, parcelObtain, parcelObtain2, 0) || a.m79917n() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = a.m79917n().mo79913a();
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f72749b;
            }
        }

        public a() {
            attachInterface(this, InterfaceC3720a.a.f5171a);
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC23302a m79916a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC3720a.a.f5171a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC23302a)) ? new C26310a(iBinder) : (InterfaceC23302a) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: n */
        public static InterfaceC23302a m79917n() {
            return C26310a.f72748a;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String strMo79913a;
            if (i == 1) {
                parcel.enforceInterface(InterfaceC3720a.a.f5171a);
                strMo79913a = mo79913a();
            } else if (i == 2) {
                parcel.enforceInterface(InterfaceC3720a.a.f5171a);
                strMo79913a = m79915b(parcel.readString());
            } else {
                if (i != 3) {
                    if (i != 1598968902) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel2.writeString(InterfaceC3720a.a.f5171a);
                    return true;
                }
                parcel.enforceInterface(InterfaceC3720a.a.f5171a);
                strMo79913a = m79914a(parcel.readString());
            }
            parcel2.writeNoException();
            parcel2.writeString(strMo79913a);
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    String mo79913a();

    /* JADX INFO: renamed from: a */
    String m79914a(String str);

    /* JADX INFO: renamed from: b */
    String m79915b(String str);
}
