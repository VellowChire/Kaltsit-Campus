package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1545f;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.f.a */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC23305a extends IInterface {

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.f.a$a */
    public static abstract class a extends Binder implements InterfaceC23305a {

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.f.a$a$a, reason: collision with other inner class name */
        public static class C26313a implements InterfaceC23305a {

            /* JADX INFO: renamed from: a */
            public static InterfaceC23305a f72754a;

            /* JADX INFO: renamed from: b */
            private IBinder f72755b;

            public C26313a(IBinder iBinder) {
                this.f72755b = iBinder;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1545f.InterfaceC23305a
            /* JADX INFO: renamed from: a */
            public boolean mo79934a(boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.f72755b.transact(2, parcelObtain, parcelObtain2, 0) && a.m79937n() != null) {
                        return a.m79937n().mo79934a(z);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f72755b;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1545f.InterfaceC23305a
            /* JADX INFO: renamed from: h */
            public String mo79935h() {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    if (this.f72755b.transact(1, parcelObtain, parcelObtain2, 0) || a.m79937n() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = a.m79937n().mo79935h();
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC23305a m79936a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC23305a)) ? new C26313a(iBinder) : (InterfaceC23305a) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: n */
        public static InterfaceC23305a m79937n() {
            return C26313a.f72754a;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                String strMo79935h = mo79935h();
                parcel2.writeNoException();
                parcel2.writeString(strMo79935h);
                return true;
            }
            if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                return true;
            }
            parcel.enforceInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            boolean zMo79934a = mo79934a(parcel.readInt() != 0);
            parcel2.writeNoException();
            parcel2.writeInt(zMo79934a ? 1 : 0);
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo79934a(boolean z);

    /* JADX INFO: renamed from: h */
    String mo79935h();
}
