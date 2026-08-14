package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1544e;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.e.a */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC23304a extends IInterface {

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.e.a$a */
    public static abstract class a extends Binder implements InterfaceC23304a {

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.e.a$a$a, reason: collision with other inner class name */
        public static class C26312a implements InterfaceC23304a {

            /* JADX INFO: renamed from: a */
            public static InterfaceC23304a f72752a;

            /* JADX INFO: renamed from: b */
            private IBinder f72753b;

            public C26312a(IBinder iBinder) {
                this.f72753b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f72753b;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1544e.InterfaceC23304a
            /* JADX INFO: renamed from: e */
            public String mo79929e(String str) {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    parcelObtain.writeString(str);
                    if (this.f72753b.transact(2, parcelObtain, parcelObtain2, 0) || a.m79933n() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = a.m79933n().mo79929e(str);
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, "com.coolpad.deviceidsupport.IDeviceIdManager");
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC23304a m79932a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC23304a)) ? new C26312a(iBinder) : (InterfaceC23304a) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: n */
        public static InterfaceC23304a m79933n() {
            return C26312a.f72752a;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString("com.coolpad.deviceidsupport.IDeviceIdManager");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                    String strM79928c = m79928c(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strM79928c);
                    return true;
                case 2:
                    parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                    String strMo79929e = mo79929e(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo79929e);
                    return true;
                case 3:
                    parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                    String strM79927b = m79927b(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strM79927b);
                    return true;
                case 4:
                    parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                    String strM79926a = m79926a(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strM79926a);
                    return true;
                case 5:
                    parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                    parcel.readString();
                    parcel2.writeNoException();
                    parcel2.writeString("");
                    return true;
                case 6:
                    parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                    boolean zM79930k = m79930k();
                    parcel2.writeNoException();
                    parcel2.writeInt(zM79930k ? 1 : 0);
                    return true;
                case 7:
                    parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                    String strM79931l = m79931l();
                    parcel2.writeNoException();
                    parcel2.writeString(strM79931l);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    String m79926a(String str);

    /* JADX INFO: renamed from: b */
    String m79927b(String str);

    /* JADX INFO: renamed from: c */
    String m79928c(String str);

    /* JADX INFO: renamed from: e */
    String mo79929e(String str);

    /* JADX INFO: renamed from: k */
    boolean m79930k();

    /* JADX INFO: renamed from: l */
    String m79931l();
}
