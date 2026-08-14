package com.ubixnow.ooooo;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.ubixnow.ooooo.l */
/* JADX INFO: compiled from: IOpenID.java */
/* JADX INFO: loaded from: classes8.dex */
public interface InterfaceC23649l extends IInterface {

    /* JADX INFO: renamed from: com.ubixnow.ooooo.l$OooO00o */
    /* JADX INFO: compiled from: IOpenID.java */
    public static class OooO00o implements InterfaceC23649l {
        @Override // com.ubixnow.ooooo.InterfaceC23649l
        public String OooO00o(String str, String str2, String str3) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    String OooO00o(String str, String str2, String str3) throws RemoteException;

    /* JADX INFO: renamed from: com.ubixnow.ooooo.l$OooO0O0 */
    /* JADX INFO: compiled from: IOpenID.java */
    public static abstract class OooO0O0 extends Binder implements InterfaceC23649l {
        private static final String OooO00o = "com.heytap.openid.IOpenID";
        public static final int OooO0O0 = 1;

        /* JADX INFO: renamed from: com.ubixnow.ooooo.l$OooO0O0$OooO00o */
        /* JADX INFO: compiled from: IOpenID.java */
        public static class OooO00o implements InterfaceC23649l {
            public static InterfaceC23649l OooO00o;
            private IBinder OooO0O0;

            public OooO00o(IBinder iBinder) {
                this.OooO0O0 = iBinder;
            }

            @Override // com.ubixnow.ooooo.InterfaceC23649l
            public String OooO00o(String str, String str2, String str3) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(OooO0O0.OooO00o);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    if (!this.OooO0O0.transact(1, parcelObtain, parcelObtain2, 0) && OooO0O0.OooOOO() != null) {
                        return OooO0O0.OooOOO().OooO00o(str, str2, str3);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String OooOOO() {
                return OooO0O0.OooO00o;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.OooO0O0;
            }
        }

        public OooO0O0() {
            attachInterface(this, OooO00o);
        }

        public static InterfaceC23649l OooO00o(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(OooO00o);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC23649l)) ? new OooO00o(iBinder) : (InterfaceC23649l) iInterfaceQueryLocalInterface;
        }

        public static InterfaceC23649l OooOOO() {
            return OooO00o.OooO00o;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString(OooO00o);
                return true;
            }
            parcel.enforceInterface(OooO00o);
            String strOooO00o = OooO00o(parcel.readString(), parcel.readString(), parcel.readString());
            parcel2.writeNoException();
            parcel2.writeString(strOooO00o);
            return true;
        }

        public static boolean OooO00o(InterfaceC23649l interfaceC23649l) {
            if (OooO00o.OooO00o != null || interfaceC23649l == null) {
                return false;
            }
            OooO00o.OooO00o = interfaceC23649l;
            return true;
        }
    }
}
