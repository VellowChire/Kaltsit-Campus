package com.byazt.p535n;

import android.net.Uri;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.n.mj */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9060mj extends IInterface {
    /* JADX INFO: renamed from: vf */
    Uri mo33443vf(String str, String str2) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.n.mj$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 48, MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD})
    public static abstract class vf extends Binder implements InterfaceC9060mj {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.ss.android.socialbase.downloader.depend.IDownloadAidlFileProvider");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9060mj m42547vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.depend.IDownloadAidlFileProvider");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9060mj)) {
                return (InterfaceC9060mj) iInterfaceQueryLocalInterface;
            }
            return new C26027vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString("com.ss.android.socialbase.downloader.depend.IDownloadAidlFileProvider");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.IDownloadAidlFileProvider");
            Uri uriMo33443vf = mo33443vf(parcel.readString(), parcel.readString());
            parcel2.writeNoException();
            if (uriMo33443vf != null) {
                parcel2.writeInt(1);
                uriMo33443vf.writeToParcel(parcel2, 1);
            } else {
                parcel2.writeInt(0);
            }
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.n.mj$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 48, 1766})
        public static class C26027vf implements InterfaceC9060mj {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC9060mj f40210vf;

            /* JADX INFO: renamed from: a */
            public IBinder f40211a;

            public C26027vf(IBinder iBinder) {
                this.f40211a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f40211a;
            }

            @Override // com.byazt.p535n.InterfaceC9060mj
            /* JADX INFO: renamed from: vf */
            public Uri mo33443vf(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.IDownloadAidlFileProvider");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.f40211a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m42546vf() != null) {
                        return vf.m42546vf().mo33443vf(str, str2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9060mj m42546vf() {
            return C26027vf.f40210vf;
        }
    }
}
