package com.anythink.odopt.p222a.p223a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.e */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5556e extends IInterface {

    /* JADX INFO: renamed from: com.anythink.odopt.a.a.e$a */
    public static class a implements InterfaceC5556e {
        @Override // com.anythink.odopt.p222a.p223a.InterfaceC5556e
        /* JADX INFO: renamed from: a */
        public final boolean mo17070a() {
            return false;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return null;
        }

        @Override // com.anythink.odopt.p222a.p223a.InterfaceC5556e
        /* JADX INFO: renamed from: b */
        public final String mo17071b() {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo17070a();

    /* JADX INFO: renamed from: b */
    String mo17071b();

    /* JADX INFO: renamed from: com.anythink.odopt.a.a.e$b */
    public static abstract class b extends Binder implements InterfaceC5556e {

        /* JADX INFO: renamed from: a */
        static final int f20211a = 1;

        /* JADX INFO: renamed from: b */
        static final int f20212b = 2;

        /* JADX INFO: renamed from: c */
        static final int f20213c = 3;

        /* JADX INFO: renamed from: d */
        static final int f20214d = 4;

        /* JADX INFO: renamed from: e */
        static final int f20215e = 5;

        /* JADX INFO: renamed from: f */
        private static final String f20216f = "com.android.creator.FreemeIdsSupplier";

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public b() {
            attachInterface(this, f20216f);
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC5556e m17072a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f20216f);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC5556e)) {
                return (InterfaceC5556e) iInterfaceQueryLocalInterface;
            }
            return new a(iBinder);
        }

        /* JADX INFO: renamed from: a */
        private static boolean m17073a(InterfaceC5556e interfaceC5556e) {
            if (a.f20217a != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (interfaceC5556e == null) {
                return false;
            }
            a.f20217a = interfaceC5556e;
            return true;
        }

        /* JADX INFO: renamed from: c */
        public static InterfaceC5556e m17074c() {
            return a.f20217a;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface(f20216f);
                boolean zMo17070a = mo17070a();
                parcel2.writeNoException();
                parcel2.writeInt(zMo17070a ? 1 : 0);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(f20216f);
                parcel.readString();
                parcel2.writeNoException();
                parcel2.writeString("");
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface(f20216f);
                String strMo17071b = mo17071b();
                parcel2.writeNoException();
                parcel2.writeString(strMo17071b);
                return true;
            }
            if (i == 4) {
                parcel.enforceInterface(f20216f);
                parcel2.writeNoException();
                parcel2.writeString("");
                return true;
            }
            if (i != 5) {
                if (i == 1598968902) {
                    parcel2.writeString(f20216f);
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(f20216f);
            parcel.readString();
            parcel2.writeNoException();
            parcel2.writeString("");
            return true;
        }

        /* JADX INFO: renamed from: com.anythink.odopt.a.a.e$b$a */
        public static class a implements InterfaceC5556e {

            /* JADX INFO: renamed from: a */
            public static InterfaceC5556e f20217a;

            /* JADX INFO: renamed from: b */
            private IBinder f20218b;

            public a(IBinder iBinder) {
                this.f20218b = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f20218b;
            }

            /* JADX INFO: renamed from: c */
            private static String m17075c() {
                return b.f20216f;
            }

            @Override // com.anythink.odopt.p222a.p223a.InterfaceC5556e
            /* JADX INFO: renamed from: a */
            public final boolean mo17070a() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f20216f);
                    if (!this.f20218b.transact(1, parcelObtain, parcelObtain2, 0) && b.m17074c() != null) {
                        return b.m17074c().mo17070a();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.anythink.odopt.p222a.p223a.InterfaceC5556e
            /* JADX INFO: renamed from: b */
            public final String mo17071b() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f20216f);
                    if (!this.f20218b.transact(3, parcelObtain, parcelObtain2, 0) && b.m17074c() != null) {
                        return b.m17074c().mo17071b();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
