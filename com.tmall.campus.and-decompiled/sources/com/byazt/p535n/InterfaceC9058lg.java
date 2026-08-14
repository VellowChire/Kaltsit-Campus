package com.byazt.p535n;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.n.lg */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9058lg extends IInterface {
    /* JADX INFO: renamed from: vf */
    void mo33434vf() throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.n.lg$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 48, MediaPlayer.MEDIA_PLAYER_OPTION_SET_RADIO_MODE})
    public static abstract class vf extends Binder implements InterfaceC9058lg {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceAidlCallback");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9058lg m42544vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceAidlCallback");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9058lg)) {
                return (InterfaceC9058lg) iInterfaceQueryLocalInterface;
            }
            return new C26026vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString("com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceAidlCallback");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceAidlCallback");
            mo33434vf();
            parcel2.writeNoException();
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.n.lg$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 48, 902})
        public static class C26026vf implements InterfaceC9058lg {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC9058lg f40208vf;

            /* JADX INFO: renamed from: a */
            public IBinder f40209a;

            public C26026vf(IBinder iBinder) {
                this.f40209a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f40209a;
            }

            @Override // com.byazt.p535n.InterfaceC9058lg
            /* JADX INFO: renamed from: vf */
            public void mo33434vf() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceAidlCallback");
                    if (!this.f40209a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m42543a() != null) {
                        vf.m42543a().mo33434vf();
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
        public static InterfaceC9058lg m42543a() {
            return C26026vf.f40208vf;
        }
    }
}
