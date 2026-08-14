package com.byazt.p535n;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p513m.BaseException;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.n.w */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9073w extends IInterface {
    /* JADX INFO: renamed from: vf */
    void mo33444vf(DownloadInfo downloadInfo, BaseException baseException, int i) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.n.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 48, 480})
    public static abstract class vf extends Binder implements InterfaceC9073w {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.ss.android.socialbase.downloader.depend.IDownloadAidlDepend");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9073w m42558vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.depend.IDownloadAidlDepend");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9073w)) {
                return (InterfaceC9073w) iInterfaceQueryLocalInterface;
            }
            return new C26032vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString("com.ss.android.socialbase.downloader.depend.IDownloadAidlDepend");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.IDownloadAidlDepend");
            mo33444vf(parcel.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? BaseException.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
            parcel2.writeNoException();
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.n.w$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 48, 1850})
        public static class C26032vf implements InterfaceC9073w {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC9073w f40221vf;

            /* JADX INFO: renamed from: a */
            public IBinder f40222a;

            public C26032vf(IBinder iBinder) {
                this.f40222a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f40222a;
            }

            @Override // com.byazt.p535n.InterfaceC9073w
            /* JADX INFO: renamed from: vf */
            public void mo33444vf(DownloadInfo downloadInfo, BaseException baseException, int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.IDownloadAidlDepend");
                    if (downloadInfo != null) {
                        parcelObtain.writeInt(1);
                        downloadInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (baseException != null) {
                        parcelObtain.writeInt(1);
                        baseException.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    if (!this.f40222a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m42557vf() != null) {
                        vf.m42557vf().mo33444vf(downloadInfo, baseException, i);
                    } else {
                        parcelObtain2.readException();
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9073w m42557vf() {
            return C26032vf.f40221vf;
        }
    }
}
