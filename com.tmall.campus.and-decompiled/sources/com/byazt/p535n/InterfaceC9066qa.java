package com.byazt.p535n;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p535n.InterfaceC9058lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.n.qa */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9066qa extends IInterface {
    /* JADX INFO: renamed from: vf */
    boolean mo33447vf(long j, long j2, InterfaceC9058lg interfaceC9058lg) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.n.qa$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 48, 660})
    public static abstract class vf extends Binder implements InterfaceC9066qa {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceAidlHandler");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9066qa m42553vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceAidlHandler");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9066qa)) {
                return (InterfaceC9066qa) iInterfaceQueryLocalInterface;
            }
            return new C26030vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString("com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceAidlHandler");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceAidlHandler");
            boolean zMo33447vf = mo33447vf(parcel.readLong(), parcel.readLong(), InterfaceC9058lg.vf.m42544vf(parcel.readStrongBinder()));
            parcel2.writeNoException();
            parcel2.writeInt(zMo33447vf ? 1 : 0);
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.n.qa$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 48, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DOWNLOAD_BYTES})
        public static class C26030vf implements InterfaceC9066qa {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC9066qa f40216vf;

            /* JADX INFO: renamed from: a */
            public IBinder f40217a;

            public C26030vf(IBinder iBinder) {
                this.f40217a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f40217a;
            }

            @Override // com.byazt.p535n.InterfaceC9066qa
            /* JADX INFO: renamed from: vf */
            public boolean mo33447vf(long j, long j2, InterfaceC9058lg interfaceC9058lg) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceAidlHandler");
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeStrongBinder(interfaceC9058lg != null ? interfaceC9058lg.asBinder() : null);
                    if (!this.f40217a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m42552vf() != null) {
                        boolean zMo33447vf = vf.m42552vf().mo33447vf(j, j2, interfaceC9058lg);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return zMo33447vf;
                    }
                    parcelObtain2.readException();
                    boolean z = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return z;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9066qa m42552vf() {
            return C26030vf.f40216vf;
        }
    }
}
