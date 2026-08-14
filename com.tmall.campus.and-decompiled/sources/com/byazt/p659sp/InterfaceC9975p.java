package com.byazt.p659sp;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alipay.sdk.p048m.p053c.C3658b;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.sp.p */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC9975p extends IInterface {
    /* JADX INFO: renamed from: a */
    boolean mo48136a() throws RemoteException;

    /* JADX INFO: renamed from: vf */
    String mo48137vf() throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.sp.p$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 4, 2005})
    public static abstract class vf extends Binder implements InterfaceC9975p {
        /* JADX INFO: renamed from: vf */
        public static InterfaceC9975p m48138vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(C3658b.f4934a);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9975p)) {
                return (InterfaceC9975p) iInterfaceQueryLocalInterface;
            }
            return new C26054vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(C3658b.f4934a);
                String strMo48137vf = mo48137vf();
                parcel2.writeNoException();
                parcel2.writeString(strMo48137vf);
                return true;
            }
            if (i != 2) {
                if (i == 1598968902) {
                    parcel2.writeString(C3658b.f4934a);
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(C3658b.f4934a);
            boolean zMo48136a = mo48136a();
            parcel2.writeNoException();
            parcel2.writeInt(zMo48136a ? 1 : 0);
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.sp.p$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 4, SecExceptionCode.SEC_ERROR_MALDETECT_UNKNOWN_ERR})
        public static class C26054vf implements InterfaceC9975p {

            /* JADX INFO: renamed from: vf */
            public IBinder f44864vf;

            public C26054vf(IBinder iBinder) {
                this.f44864vf = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f44864vf;
            }

            @Override // com.byazt.p659sp.InterfaceC9975p
            /* JADX INFO: renamed from: vf */
            public String mo48137vf() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(C3658b.f4934a);
                    this.f44864vf.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p659sp.InterfaceC9975p
            /* JADX INFO: renamed from: a */
            public boolean mo48136a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(C3658b.f4934a);
                    this.f44864vf.transact(2, parcelObtain, parcelObtain2, 0);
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
