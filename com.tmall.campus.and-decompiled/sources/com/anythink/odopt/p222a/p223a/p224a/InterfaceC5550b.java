package com.anythink.odopt.p222a.p223a.p224a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.a.b */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5550b extends IInterface {

    /* JADX INFO: renamed from: com.anythink.odopt.a.a.a.b$a */
    public static class a implements InterfaceC5550b {
        @Override // com.anythink.odopt.p222a.p223a.p224a.InterfaceC5550b
        /* JADX INFO: renamed from: a */
        public final boolean mo17052a() {
            return false;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return null;
        }

        @Override // com.anythink.odopt.p222a.p223a.p224a.InterfaceC5550b
        /* JADX INFO: renamed from: b */
        public final boolean mo17053b() {
            return false;
        }

        @Override // com.anythink.odopt.p222a.p223a.p224a.InterfaceC5550b
        /* JADX INFO: renamed from: c */
        public final String mo17054c() {
            return null;
        }

        @Override // com.anythink.odopt.p222a.p223a.p224a.InterfaceC5550b
        /* JADX INFO: renamed from: d */
        public final String mo17055d() {
            return null;
        }

        @Override // com.anythink.odopt.p222a.p223a.p224a.InterfaceC5550b
        /* JADX INFO: renamed from: e */
        public final String mo17056e() {
            return null;
        }

        @Override // com.anythink.odopt.p222a.p223a.p224a.InterfaceC5550b
        /* JADX INFO: renamed from: f */
        public final void mo17057f() {
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo17052a();

    /* JADX INFO: renamed from: b */
    boolean mo17053b();

    /* JADX INFO: renamed from: c */
    String mo17054c();

    /* JADX INFO: renamed from: d */
    String mo17055d();

    /* JADX INFO: renamed from: e */
    String mo17056e();

    /* JADX INFO: renamed from: f */
    void mo17057f();

    /* JADX INFO: renamed from: com.anythink.odopt.a.a.a.b$b */
    public static abstract class b extends Binder implements InterfaceC5550b {

        /* JADX INFO: renamed from: a */
        static final int f20189a = 1;

        /* JADX INFO: renamed from: b */
        static final int f20190b = 2;

        /* JADX INFO: renamed from: c */
        static final int f20191c = 3;

        /* JADX INFO: renamed from: d */
        static final int f20192d = 4;

        /* JADX INFO: renamed from: e */
        static final int f20193e = 5;

        /* JADX INFO: renamed from: f */
        static final int f20194f = 6;

        /* JADX INFO: renamed from: g */
        private static final String f20195g = "com.bun.lib.MsaIdInterface";

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public b() {
            attachInterface(this, f20195g);
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC5550b m17058a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f20195g);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC5550b)) {
                return (InterfaceC5550b) iInterfaceQueryLocalInterface;
            }
            return new a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString(f20195g);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(f20195g);
                    boolean zMo17052a = mo17052a();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo17052a ? 1 : 0);
                    return true;
                case 2:
                    parcel.enforceInterface(f20195g);
                    boolean zMo17053b = mo17053b();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo17053b ? 1 : 0);
                    return true;
                case 3:
                    parcel.enforceInterface(f20195g);
                    String strMo17054c = mo17054c();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo17054c);
                    return true;
                case 4:
                    parcel.enforceInterface(f20195g);
                    String strMo17055d = mo17055d();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo17055d);
                    return true;
                case 5:
                    parcel.enforceInterface(f20195g);
                    String strMo17056e = mo17056e();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo17056e);
                    return true;
                case 6:
                    parcel.enforceInterface(f20195g);
                    mo17057f();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: com.anythink.odopt.a.a.a.b$b$a */
        public static class a implements InterfaceC5550b {

            /* JADX INFO: renamed from: a */
            public static InterfaceC5550b f20196a;

            /* JADX INFO: renamed from: b */
            private IBinder f20197b;

            public a(IBinder iBinder) {
                this.f20197b = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f20197b;
            }

            /* JADX INFO: renamed from: g */
            private static String m17061g() {
                return b.f20195g;
            }

            @Override // com.anythink.odopt.p222a.p223a.p224a.InterfaceC5550b
            /* JADX INFO: renamed from: a */
            public final boolean mo17052a() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f20195g);
                    if (!this.f20197b.transact(1, parcelObtain, parcelObtain2, 0) && b.m17060g() != null) {
                        return b.m17060g().mo17052a();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.anythink.odopt.p222a.p223a.p224a.InterfaceC5550b
            /* JADX INFO: renamed from: b */
            public final boolean mo17053b() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f20195g);
                    if (!this.f20197b.transact(2, parcelObtain, parcelObtain2, 0) && b.m17060g() != null) {
                        return b.m17060g().mo17053b();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.anythink.odopt.p222a.p223a.p224a.InterfaceC5550b
            /* JADX INFO: renamed from: c */
            public final String mo17054c() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f20195g);
                    if (!this.f20197b.transact(3, parcelObtain, parcelObtain2, 0) && b.m17060g() != null) {
                        return b.m17060g().mo17054c();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.anythink.odopt.p222a.p223a.p224a.InterfaceC5550b
            /* JADX INFO: renamed from: d */
            public final String mo17055d() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f20195g);
                    if (!this.f20197b.transact(4, parcelObtain, parcelObtain2, 0) && b.m17060g() != null) {
                        return b.m17060g().mo17055d();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.anythink.odopt.p222a.p223a.p224a.InterfaceC5550b
            /* JADX INFO: renamed from: e */
            public final String mo17056e() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f20195g);
                    if (!this.f20197b.transact(5, parcelObtain, parcelObtain2, 0) && b.m17060g() != null) {
                        return b.m17060g().mo17056e();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.anythink.odopt.p222a.p223a.p224a.InterfaceC5550b
            /* JADX INFO: renamed from: f */
            public final void mo17057f() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f20195g);
                    if (!this.f20197b.transact(6, parcelObtain, parcelObtain2, 0) && b.m17060g() != null) {
                        b.m17060g().mo17057f();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: a */
        private static boolean m17059a(InterfaceC5550b interfaceC5550b) {
            if (a.f20196a != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (interfaceC5550b == null) {
                return false;
            }
            a.f20196a = interfaceC5550b;
            return true;
        }

        /* JADX INFO: renamed from: g */
        public static InterfaceC5550b m17060g() {
            return a.f20196a;
        }
    }
}
