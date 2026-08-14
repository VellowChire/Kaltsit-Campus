package com.byazt.p535n;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.n.i */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9054i extends IInterface {
    /* JADX INFO: renamed from: vf */
    int mo33451vf(long j) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.n.i$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 48, 304})
    public static abstract class vf extends Binder implements InterfaceC9054i {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.ss.android.socialbase.downloader.depend.IChunkCntAidlCalculator");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9054i m42540vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.depend.IChunkCntAidlCalculator");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9054i)) {
                return (InterfaceC9054i) iInterfaceQueryLocalInterface;
            }
            return new C26024vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString("com.ss.android.socialbase.downloader.depend.IChunkCntAidlCalculator");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.IChunkCntAidlCalculator");
            int iMo33451vf = mo33451vf(parcel.readLong());
            parcel2.writeNoException();
            parcel2.writeInt(iMo33451vf);
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.n.i$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 48, 130})
        public static class C26024vf implements InterfaceC9054i {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC9054i f40204vf;

            /* JADX INFO: renamed from: a */
            public IBinder f40205a;

            public C26024vf(IBinder iBinder) {
                this.f40205a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f40205a;
            }

            @Override // com.byazt.p535n.InterfaceC9054i
            /* JADX INFO: renamed from: vf */
            public int mo33451vf(long j) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.IChunkCntAidlCalculator");
                    parcelObtain.writeLong(j);
                    if (!this.f40205a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m42539vf() != null) {
                        return vf.m42539vf().mo33451vf(j);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9054i m42539vf() {
            return C26024vf.f40204vf;
        }
    }
}
