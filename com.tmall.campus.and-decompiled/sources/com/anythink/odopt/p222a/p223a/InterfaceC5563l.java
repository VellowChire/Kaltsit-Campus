package com.anythink.odopt.p222a.p223a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.l */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5563l extends IInterface {

    /* JADX INFO: renamed from: com.anythink.odopt.a.a.l$a */
    public static class a implements InterfaceC5563l {
        @Override // com.anythink.odopt.p222a.p223a.InterfaceC5563l
        /* JADX INFO: renamed from: a */
        public final String mo17102a(String str) {
            return null;
        }

        @Override // com.anythink.odopt.p222a.p223a.InterfaceC5563l
        /* JADX INFO: renamed from: a */
        public final boolean mo17103a() {
            return false;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return null;
        }

        @Override // com.anythink.odopt.p222a.p223a.InterfaceC5563l
        /* JADX INFO: renamed from: b */
        public final String mo17104b() {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    String mo17102a(String str);

    /* JADX INFO: renamed from: a */
    boolean mo17103a();

    /* JADX INFO: renamed from: b */
    String mo17104b();

    /* JADX INFO: renamed from: com.anythink.odopt.a.a.l$b */
    public static abstract class b extends Binder implements InterfaceC5563l {

        /* JADX INFO: renamed from: a */
        static final int f20244a = 1;

        /* JADX INFO: renamed from: b */
        static final int f20245b = 2;

        /* JADX INFO: renamed from: c */
        static final int f20246c = 3;

        /* JADX INFO: renamed from: d */
        static final int f20247d = 4;

        /* JADX INFO: renamed from: e */
        static final int f20248e = 5;

        /* JADX INFO: renamed from: f */
        static final int f20249f = 6;

        /* JADX INFO: renamed from: g */
        static final int f20250g = 7;

        /* JADX INFO: renamed from: h */
        private static final String f20251h = "com.coolpad.deviceidsupport.IDeviceIdManager";

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public b() {
            attachInterface(this, f20251h);
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC5563l m17105a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f20251h);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC5563l)) {
                return (InterfaceC5563l) iInterfaceQueryLocalInterface;
            }
            return new a(iBinder);
        }

        /* JADX INFO: renamed from: a */
        private static boolean m17106a(InterfaceC5563l interfaceC5563l) {
            if (a.f20252a != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (interfaceC5563l == null) {
                return false;
            }
            a.f20252a = interfaceC5563l;
            return true;
        }

        /* JADX INFO: renamed from: c */
        public static InterfaceC5563l m17107c() {
            return a.f20252a;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString(f20251h);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(f20251h);
                    parcel.readString();
                    parcel2.writeNoException();
                    parcel2.writeString("");
                    return true;
                case 2:
                    parcel.enforceInterface(f20251h);
                    String strMo17102a = mo17102a(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo17102a);
                    return true;
                case 3:
                    parcel.enforceInterface(f20251h);
                    parcel.readString();
                    parcel2.writeNoException();
                    parcel2.writeString("");
                    return true;
                case 4:
                    parcel.enforceInterface(f20251h);
                    parcel.readString();
                    parcel2.writeNoException();
                    parcel2.writeString("");
                    return true;
                case 5:
                    parcel.enforceInterface(f20251h);
                    parcel.readString();
                    parcel2.writeNoException();
                    parcel2.writeString("");
                    return true;
                case 6:
                    parcel.enforceInterface(f20251h);
                    boolean zMo17103a = mo17103a();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo17103a ? 1 : 0);
                    return true;
                case 7:
                    parcel.enforceInterface(f20251h);
                    String strMo17104b = mo17104b();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo17104b);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: com.anythink.odopt.a.a.l$b$a */
        public static class a implements InterfaceC5563l {

            /* JADX INFO: renamed from: a */
            public static InterfaceC5563l f20252a;

            /* JADX INFO: renamed from: b */
            private IBinder f20253b;

            public a(IBinder iBinder) {
                this.f20253b = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f20253b;
            }

            /* JADX INFO: renamed from: c */
            private static String m17108c() {
                return b.f20251h;
            }

            @Override // com.anythink.odopt.p222a.p223a.InterfaceC5563l
            /* JADX INFO: renamed from: a */
            public final String mo17102a(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f20251h);
                    parcelObtain.writeString(str);
                    if (!this.f20253b.transact(2, parcelObtain, parcelObtain2, 0) && b.m17107c() != null) {
                        return b.m17107c().mo17102a(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.anythink.odopt.p222a.p223a.InterfaceC5563l
            /* JADX INFO: renamed from: a */
            public final boolean mo17103a() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f20251h);
                    if (!this.f20253b.transact(6, parcelObtain, parcelObtain2, 0) && b.m17107c() != null) {
                        return b.m17107c().mo17103a();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.anythink.odopt.p222a.p223a.InterfaceC5563l
            /* JADX INFO: renamed from: b */
            public final String mo17104b() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f20251h);
                    if (!this.f20253b.transact(7, parcelObtain, parcelObtain2, 0) && b.m17107c() != null) {
                        return b.m17107c().mo17104b();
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
