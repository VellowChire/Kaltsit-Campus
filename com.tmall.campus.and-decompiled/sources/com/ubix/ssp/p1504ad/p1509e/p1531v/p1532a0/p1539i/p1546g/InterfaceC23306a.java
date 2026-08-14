package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1546g;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.g.a */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC23306a extends IInterface {

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.g.a$a */
    public static abstract class a extends Binder implements InterfaceC23306a {

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.g.a$a$a, reason: collision with other inner class name */
        public static class C26314a implements InterfaceC23306a {

            /* JADX INFO: renamed from: a */
            public static InterfaceC23306a f72756a;

            /* JADX INFO: renamed from: b */
            private IBinder f72757b;

            public C26314a(IBinder iBinder) {
                this.f72757b = iBinder;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1546g.InterfaceC23306a
            /* JADX INFO: renamed from: a */
            public String mo79938a() {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                    if (this.f72757b.transact(3, parcelObtain, parcelObtain2, 0) || a.m79945n() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = a.m79945n().mo79938a();
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f72757b;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1546g.InterfaceC23306a
            /* JADX INFO: renamed from: d */
            public boolean mo79941d() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                    if (!this.f72757b.transact(1, parcelObtain, parcelObtain2, 0) && a.m79945n() != null) {
                        return a.m79945n().mo79941d();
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
            attachInterface(this, "com.bun.lib.MsaIdInterface");
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC23306a m79944a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bun.lib.MsaIdInterface");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC23306a)) ? new C26314a(iBinder) : (InterfaceC23306a) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: n */
        public static InterfaceC23306a m79945n() {
            return C26314a.f72756a;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString("com.bun.lib.MsaIdInterface");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.bun.lib.MsaIdInterface");
                    boolean zMo79941d = mo79941d();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo79941d ? 1 : 0);
                    return true;
                case 2:
                    parcel.enforceInterface("com.bun.lib.MsaIdInterface");
                    boolean zM79943m = m79943m();
                    parcel2.writeNoException();
                    parcel2.writeInt(zM79943m ? 1 : 0);
                    return true;
                case 3:
                    parcel.enforceInterface("com.bun.lib.MsaIdInterface");
                    String strMo79938a = mo79938a();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo79938a);
                    return true;
                case 4:
                    parcel.enforceInterface("com.bun.lib.MsaIdInterface");
                    String strM79939b = m79939b();
                    parcel2.writeNoException();
                    parcel2.writeString(strM79939b);
                    return true;
                case 5:
                    parcel.enforceInterface("com.bun.lib.MsaIdInterface");
                    String strM79940c = m79940c();
                    parcel2.writeNoException();
                    parcel2.writeString(strM79940c);
                    return true;
                case 6:
                    parcel.enforceInterface("com.bun.lib.MsaIdInterface");
                    m79942i();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    String mo79938a();

    /* JADX INFO: renamed from: b */
    String m79939b();

    /* JADX INFO: renamed from: c */
    String m79940c();

    /* JADX INFO: renamed from: d */
    boolean mo79941d();

    /* JADX INFO: renamed from: i */
    void m79942i();

    /* JADX INFO: renamed from: m */
    boolean m79943m();
}
