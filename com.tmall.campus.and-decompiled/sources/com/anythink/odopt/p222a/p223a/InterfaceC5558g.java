package com.anythink.odopt.p222a.p223a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.g */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5558g extends IInterface {
    /* JADX INFO: renamed from: a */
    String mo17077a();

    /* JADX INFO: renamed from: b */
    boolean mo17078b();

    /* JADX INFO: renamed from: com.anythink.odopt.a.a.g$a */
    public static abstract class a extends Binder implements InterfaceC5558g {

        /* JADX INFO: renamed from: a */
        static final int f20221a = 1;

        /* JADX INFO: renamed from: b */
        static final int f20222b = 2;

        /* JADX INFO: renamed from: c */
        private static final String f20223c = "com.uodis.opendevice.aidl.OpenDeviceIdentifierService";

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public a() {
            attachInterface(this, "com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC5558g m17079a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC5558g)) ? new C25908a(iBinder) : (InterfaceC5558g) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                String strMo17077a = mo17077a();
                parcel2.writeNoException();
                parcel2.writeString(strMo17077a);
                return true;
            }
            if (i != 2) {
                if (i == 1598968902) {
                    parcel2.writeString("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            boolean zMo17078b = mo17078b();
            parcel2.writeNoException();
            parcel2.writeInt(zMo17078b ? 1 : 0);
            return true;
        }

        /* JADX INFO: renamed from: com.anythink.odopt.a.a.g$a$a, reason: collision with other inner class name */
        public static class C25908a implements InterfaceC5558g {

            /* JADX INFO: renamed from: a */
            private IBinder f20224a;

            public C25908a(IBinder iBinder) {
                this.f20224a = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f20224a;
            }

            /* JADX INFO: renamed from: c */
            private static String m17080c() {
                return "com.uodis.opendevice.aidl.OpenDeviceIdentifierService";
            }

            @Override // com.anythink.odopt.p222a.p223a.InterfaceC5558g
            /* JADX INFO: renamed from: a */
            public final String mo17077a() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                    this.f20224a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.anythink.odopt.p222a.p223a.InterfaceC5558g
            /* JADX INFO: renamed from: b */
            public final boolean mo17078b() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                    this.f20224a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
