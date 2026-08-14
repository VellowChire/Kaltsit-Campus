package com.byazt.p286bp;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.bp.i */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC7264i extends IInterface {
    /* JADX INFO: renamed from: vf */
    String mo30080vf(String str, String str2, String str3) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.bp.i$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 129, 304})
    public static abstract class vf extends Binder implements InterfaceC7264i {
        /* JADX INFO: renamed from: vf */
        public static InterfaceC7264i m30081vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC7264i)) {
                return (InterfaceC7264i) iInterfaceQueryLocalInterface;
            }
            return new C25959vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString("com.heytap.openid.IOpenID");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.heytap.openid.IOpenID");
            String strMo30080vf = mo30080vf(parcel.readString(), parcel.readString(), parcel.readString());
            parcel2.writeNoException();
            parcel2.writeString(strMo30080vf);
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.bp.i$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 129, 130})
        public static class C25959vf implements InterfaceC7264i {

            /* JADX INFO: renamed from: vf */
            public IBinder f30456vf;

            public C25959vf(IBinder iBinder) {
                this.f30456vf = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f30456vf;
            }

            @Override // com.byazt.p286bp.InterfaceC7264i
            /* JADX INFO: renamed from: vf */
            public String mo30080vf(String str, String str2, String str3) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    this.f30456vf.transact(1, parcelObtain, parcelObtain2, 0);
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
