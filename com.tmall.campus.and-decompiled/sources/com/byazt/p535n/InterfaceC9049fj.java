package com.byazt.p535n;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.n.fj */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9049fj extends IInterface {
    /* JADX INFO: renamed from: vf */
    void mo33431vf(int i, int i2) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.n.fj$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 48, 1184})
    public static abstract class vf extends Binder implements InterfaceC9049fj {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.ss.android.socialbase.downloader.depend.ProcessAidlCallback");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9049fj m42532vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.depend.ProcessAidlCallback");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9049fj)) {
                return (InterfaceC9049fj) iInterfaceQueryLocalInterface;
            }
            return new C26020vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString("com.ss.android.socialbase.downloader.depend.ProcessAidlCallback");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.ProcessAidlCallback");
            mo33431vf(parcel.readInt(), parcel.readInt());
            parcel2.writeNoException();
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.n.fj$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 48, 2025})
        public static class C26020vf implements InterfaceC9049fj {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC9049fj f40196vf;

            /* JADX INFO: renamed from: a */
            public IBinder f40197a;

            public C26020vf(IBinder iBinder) {
                this.f40197a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f40197a;
            }

            @Override // com.byazt.p535n.InterfaceC9049fj
            /* JADX INFO: renamed from: vf */
            public void mo33431vf(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.ProcessAidlCallback");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (!this.f40197a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m42531vf() != null) {
                        vf.m42531vf().mo33431vf(i, i2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9049fj m42531vf() {
            return C26020vf.f40196vf;
        }
    }
}
