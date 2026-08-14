package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1540a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.a.a */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC23299a extends IInterface {

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.a.a$a */
    public static abstract class a extends Binder implements InterfaceC23299a {

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.a.a$a$a, reason: collision with other inner class name */
        public static class C26307a implements InterfaceC23299a {

            /* JADX INFO: renamed from: a */
            public static InterfaceC23299a f72742a;

            /* JADX INFO: renamed from: b */
            private IBinder f72743b;

            public C26307a(IBinder iBinder) {
                this.f72743b = iBinder;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1540a.InterfaceC23299a
            /* JADX INFO: renamed from: a */
            public String mo79895a() {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                    if (this.f72743b.transact(3, parcelObtain, parcelObtain2, 0) || a.m79901n() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = a.m79901n().mo79895a();
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f72743b;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1540a.InterfaceC23299a
            /* JADX INFO: renamed from: f */
            public boolean mo79899f() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                    if (!this.f72743b.transact(1, parcelObtain, parcelObtain2, 0) && a.m79901n() != null) {
                        return a.m79901n().mo79899f();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, "com.asus.msa.SupplementaryDID.IDidAidlInterface");
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC23299a m79900a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC23299a)) ? new C26307a(iBinder) : (InterfaceC23299a) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: n */
        public static InterfaceC23299a m79901n() {
            return C26307a.f72742a;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                return true;
            }
            if (i == 1) {
                parcel.enforceInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                boolean zMo79899f = mo79899f();
                parcel2.writeNoException();
                parcel2.writeInt(zMo79899f ? 1 : 0);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                String strM79898e = m79898e();
                parcel2.writeNoException();
                parcel2.writeString(strM79898e);
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                String strMo79895a = mo79895a();
                parcel2.writeNoException();
                parcel2.writeString(strMo79895a);
                return true;
            }
            if (i == 4) {
                parcel.enforceInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                String strM79896b = m79896b();
                parcel2.writeNoException();
                parcel2.writeString(strM79896b);
                return true;
            }
            if (i != 5) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
            String strM79897c = m79897c();
            parcel2.writeNoException();
            parcel2.writeString(strM79897c);
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    String mo79895a();

    /* JADX INFO: renamed from: b */
    String m79896b();

    /* JADX INFO: renamed from: c */
    String m79897c();

    /* JADX INFO: renamed from: e */
    String m79898e();

    /* JADX INFO: renamed from: f */
    boolean mo79899f();
}
