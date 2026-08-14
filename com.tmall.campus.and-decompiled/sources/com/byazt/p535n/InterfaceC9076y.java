package com.byazt.p535n;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.n.y */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9076y extends IInterface {
    /* JADX INFO: renamed from: vf */
    boolean mo33452vf() throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.n.y$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 48, MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN})
    public static abstract class vf extends Binder implements InterfaceC9076y {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.ss.android.socialbase.downloader.depend.IDownloadAidlInterceptor");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9076y m42560vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.depend.IDownloadAidlInterceptor");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9076y)) {
                return (InterfaceC9076y) iInterfaceQueryLocalInterface;
            }
            return new C26033vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString("com.ss.android.socialbase.downloader.depend.IDownloadAidlInterceptor");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.IDownloadAidlInterceptor");
            boolean zMo33452vf = mo33452vf();
            parcel2.writeNoException();
            parcel2.writeInt(zMo33452vf ? 1 : 0);
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.n.y$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 48, 2000})
        public static class C26033vf implements InterfaceC9076y {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC9076y f40223vf;

            /* JADX INFO: renamed from: a */
            public IBinder f40224a;

            public C26033vf(IBinder iBinder) {
                this.f40224a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f40224a;
            }

            @Override // com.byazt.p535n.InterfaceC9076y
            /* JADX INFO: renamed from: vf */
            public boolean mo33452vf() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.IDownloadAidlInterceptor");
                    if (!this.f40224a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m42559a() != null) {
                        return vf.m42559a().mo33452vf();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC9076y m42559a() {
            return C26033vf.f40223vf;
        }
    }
}
