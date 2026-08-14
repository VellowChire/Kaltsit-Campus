package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1542c;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.c.a */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC23301a extends IInterface {

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.c.a$a */
    public static abstract class a extends Binder implements InterfaceC23301a {

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.c.a$a$a, reason: collision with other inner class name */
        public static class C26309a implements InterfaceC23301a {

            /* JADX INFO: renamed from: a */
            public static InterfaceC23301a f72746a;

            /* JADX INFO: renamed from: b */
            private IBinder f72747b;

            public C26309a(IBinder iBinder) {
                this.f72747b = iBinder;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1542c.InterfaceC23301a
            /* JADX INFO: renamed from: a */
            public String mo79906a() {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.android.creator.IdsSupplier");
                    if (this.f72747b.transact(3, parcelObtain, parcelObtain2, 0) || a.m79912n() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = a.m79912n().mo79906a();
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f72747b;
            }
        }

        public a() {
            attachInterface(this, "com.android.creator.IdsSupplier");
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC23301a m79911a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.creator.IdsSupplier");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC23301a)) ? new C26309a(iBinder) : (InterfaceC23301a) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: n */
        public static InterfaceC23301a m79912n() {
            return C26309a.f72746a;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString("com.android.creator.IdsSupplier");
                return true;
            }
            if (i == 1) {
                parcel.enforceInterface("com.android.creator.IdsSupplier");
                boolean zM79910d = m79910d();
                parcel2.writeNoException();
                parcel2.writeInt(zM79910d ? 1 : 0);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("com.android.creator.IdsSupplier");
                String strM79909c = m79909c(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strM79909c);
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface("com.android.creator.IdsSupplier");
                String strMo79906a = mo79906a();
                parcel2.writeNoException();
                parcel2.writeString(strMo79906a);
                return true;
            }
            if (i == 4) {
                parcel.enforceInterface("com.android.creator.IdsSupplier");
                String strM79908b = m79908b();
                parcel2.writeNoException();
                parcel2.writeString(strM79908b);
                return true;
            }
            if (i != 5) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.android.creator.IdsSupplier");
            String strM79907a = m79907a(parcel.readString());
            parcel2.writeNoException();
            parcel2.writeString(strM79907a);
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    String mo79906a();

    /* JADX INFO: renamed from: a */
    String m79907a(String str);

    /* JADX INFO: renamed from: b */
    String m79908b();

    /* JADX INFO: renamed from: c */
    String m79909c(String str);

    /* JADX INFO: renamed from: d */
    boolean m79910d();
}
