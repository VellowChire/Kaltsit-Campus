package com.byazt.p535n;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.n.s */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9068s extends IInterface {
    /* JADX INFO: renamed from: vf */
    long mo33441vf(int i, int i2) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.n.s$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 48, 1597})
    public static abstract class vf extends Binder implements InterfaceC9068s {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.ss.android.socialbase.downloader.depend.IRetryDelayTimeAidlCalculator");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9068s m42555vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.depend.IRetryDelayTimeAidlCalculator");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9068s)) {
                return (InterfaceC9068s) iInterfaceQueryLocalInterface;
            }
            return new C26031vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString("com.ss.android.socialbase.downloader.depend.IRetryDelayTimeAidlCalculator");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.IRetryDelayTimeAidlCalculator");
            long jMo33441vf = mo33441vf(parcel.readInt(), parcel.readInt());
            parcel2.writeNoException();
            parcel2.writeLong(jMo33441vf);
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.n.s$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 48, 1208})
        public static class C26031vf implements InterfaceC9068s {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC9068s f40218vf;

            /* JADX INFO: renamed from: a */
            public IBinder f40219a;

            public C26031vf(IBinder iBinder) {
                this.f40219a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f40219a;
            }

            @Override // com.byazt.p535n.InterfaceC9068s
            /* JADX INFO: renamed from: vf */
            public long mo33441vf(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.IRetryDelayTimeAidlCalculator");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (!this.f40219a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m42554vf() != null) {
                        return vf.m42554vf().mo33441vf(i, i2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readLong();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9068s m42554vf() {
            return C26031vf.f40218vf;
        }
    }
}
