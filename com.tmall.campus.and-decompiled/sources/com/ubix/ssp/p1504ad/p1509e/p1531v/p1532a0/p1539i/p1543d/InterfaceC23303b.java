package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1543d;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.alipay.sdk.p048m.p082q0.InterfaceC3765a;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.d.b */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC23303b extends IInterface {

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.d.b$a */
    public static abstract class a extends Binder implements InterfaceC23303b {

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.i.d.b$a$a, reason: collision with other inner class name */
        public static class C26311a implements InterfaceC23303b {

            /* JADX INFO: renamed from: a */
            public static InterfaceC23303b f72750a;

            /* JADX INFO: renamed from: b */
            private IBinder f72751b;

            public C26311a(IBinder iBinder) {
                this.f72751b = iBinder;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1543d.InterfaceC23303b
            /* JADX INFO: renamed from: a */
            public String mo79918a() {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    if (this.f72751b.transact(1, parcelObtain, parcelObtain2, 0) || a.m79925n() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = a.m79925n().mo79918a();
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f72751b;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1543d.InterfaceC23303b
            /* JADX INFO: renamed from: f */
            public boolean mo79923f() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    if (!this.f72751b.transact(3, parcelObtain, parcelObtain2, 0) && a.m79925n() != null) {
                        return a.m79925n().mo79923f();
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
            attachInterface(this, InterfaceC3765a.a.f5476a);
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC23303b m79924a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC3765a.a.f5476a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC23303b)) ? new C26311a(iBinder) : (InterfaceC23303b) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: n */
        public static InterfaceC23303b m79925n() {
            return C26311a.f72750a;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString(InterfaceC3765a.a.f5476a);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(InterfaceC3765a.a.f5476a);
                    String strMo79918a = mo79918a();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo79918a);
                    return true;
                case 2:
                    parcel.enforceInterface(InterfaceC3765a.a.f5476a);
                    String strM79922e = m79922e();
                    parcel2.writeNoException();
                    parcel2.writeString(strM79922e);
                    return true;
                case 3:
                    parcel.enforceInterface(InterfaceC3765a.a.f5476a);
                    boolean zMo79923f = mo79923f();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo79923f ? 1 : 0);
                    return true;
                case 4:
                    parcel.enforceInterface(InterfaceC3765a.a.f5476a);
                    String strM79920b = m79920b(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strM79920b);
                    return true;
                case 5:
                    parcel.enforceInterface(InterfaceC3765a.a.f5476a);
                    String strM79919a = m79919a(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strM79919a);
                    return true;
                case 6:
                    parcel.enforceInterface(InterfaceC3765a.a.f5476a);
                    String strM79921d = m79921d(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strM79921d);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    String mo79918a();

    /* JADX INFO: renamed from: a */
    String m79919a(String str);

    /* JADX INFO: renamed from: b */
    String m79920b(String str);

    /* JADX INFO: renamed from: d */
    String m79921d(String str);

    /* JADX INFO: renamed from: e */
    String m79922e();

    /* JADX INFO: renamed from: f */
    boolean mo79923f();
}
