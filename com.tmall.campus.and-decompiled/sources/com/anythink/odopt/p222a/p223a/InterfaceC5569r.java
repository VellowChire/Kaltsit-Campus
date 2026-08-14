package com.anythink.odopt.p222a.p223a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.r */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5569r extends IInterface {
    /* JADX INFO: renamed from: a */
    String mo17125a(String str, String str2, String str3);

    /* JADX INFO: renamed from: com.anythink.odopt.a.a.r$a */
    public static abstract class a extends Binder implements InterfaceC5569r {

        /* JADX INFO: renamed from: a */
        private static final String f20272a = "com.oplus.stdid.IStdID";

        /* JADX INFO: renamed from: b */
        private static final int f20273b = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public a() {
            attachInterface(this, f20272a);
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC5569r m17126a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f20272a);
            if (iInterfaceQueryLocalInterface instanceof InterfaceC5569r) {
                return (InterfaceC5569r) iInterfaceQueryLocalInterface;
            }
            return new C25912a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString("com.heytap.openid.IOpenID");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.heytap.openid.IOpenID");
            String strMo17125a = mo17125a(parcel.readString(), parcel.readString(), parcel.readString());
            parcel2.writeNoException();
            parcel2.writeString(strMo17125a);
            return true;
        }

        /* JADX INFO: renamed from: com.anythink.odopt.a.a.r$a$a, reason: collision with other inner class name */
        public static class C25912a implements InterfaceC5569r {

            /* JADX INFO: renamed from: a */
            private IBinder f20274a;

            public C25912a(IBinder iBinder) {
                this.f20274a = iBinder;
            }

            @Override // com.anythink.odopt.p222a.p223a.InterfaceC5569r
            /* JADX INFO: renamed from: a */
            public final String mo17125a(String str, String str2, String str3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f20272a);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    this.f20274a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f20274a;
            }
        }
    }
}
