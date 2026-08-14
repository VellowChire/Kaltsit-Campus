package com.byazt.p535n;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.n.l */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9057l extends IInterface {
    /* JADX INFO: renamed from: a */
    boolean mo33458a(DownloadInfo downloadInfo) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo33459vf(DownloadInfo downloadInfo) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.n.l$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 48, 846})
    public static abstract class vf extends Binder implements InterfaceC9057l {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.ss.android.socialbase.downloader.depend.IDownloadCompleteAidlHandler");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9057l m42542vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.depend.IDownloadCompleteAidlHandler");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9057l)) {
                return (InterfaceC9057l) iInterfaceQueryLocalInterface;
            }
            return new C26025vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.IDownloadCompleteAidlHandler");
                mo33459vf(parcel.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            }
            if (i != 2) {
                if (i == 1598968902) {
                    parcel2.writeString("com.ss.android.socialbase.downloader.depend.IDownloadCompleteAidlHandler");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.IDownloadCompleteAidlHandler");
            boolean zMo33458a = mo33458a(parcel.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            parcel2.writeInt(zMo33458a ? 1 : 0);
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.n.l$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 48, 1687})
        public static class C26025vf implements InterfaceC9057l {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC9057l f40206vf;

            /* JADX INFO: renamed from: a */
            public IBinder f40207a;

            public C26025vf(IBinder iBinder) {
                this.f40207a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f40207a;
            }

            @Override // com.byazt.p535n.InterfaceC9057l
            /* JADX INFO: renamed from: vf */
            public void mo33459vf(DownloadInfo downloadInfo) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.IDownloadCompleteAidlHandler");
                    if (downloadInfo != null) {
                        parcelObtain.writeInt(1);
                        downloadInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f40207a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m42541vf() != null) {
                        vf.m42541vf().mo33459vf(downloadInfo);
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

            @Override // com.byazt.p535n.InterfaceC9057l
            /* JADX INFO: renamed from: a */
            public boolean mo33458a(DownloadInfo downloadInfo) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.IDownloadCompleteAidlHandler");
                    if (downloadInfo != null) {
                        parcelObtain.writeInt(1);
                        downloadInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f40207a.transact(2, parcelObtain, parcelObtain2, 0) && vf.m42541vf() != null) {
                        boolean zMo33458a = vf.m42541vf().mo33458a(downloadInfo);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return zMo33458a;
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
        public static InterfaceC9057l m42541vf() {
            return C26025vf.f40206vf;
        }
    }
}
