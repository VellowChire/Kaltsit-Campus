package com.byazt.p535n;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.n.gn */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9052gn extends IInterface {
    /* JADX INFO: renamed from: a */
    boolean mo33438a(DownloadInfo downloadInfo) throws RemoteException;

    /* JADX INFO: renamed from: t */
    boolean mo33439t(DownloadInfo downloadInfo) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    boolean mo33440vf(DownloadInfo downloadInfo) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.n.gn$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 48, 734})
    public static abstract class vf extends Binder implements InterfaceC9052gn {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.ss.android.socialbase.downloader.depend.INotificationClickAidlCallback");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9052gn m42538vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.depend.INotificationClickAidlCallback");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9052gn)) {
                return (InterfaceC9052gn) iInterfaceQueryLocalInterface;
            }
            return new C26023vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.INotificationClickAidlCallback");
                boolean zMo33440vf = mo33440vf(parcel.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                parcel2.writeInt(zMo33440vf ? 1 : 0);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.INotificationClickAidlCallback");
                boolean zMo33438a = mo33438a(parcel.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                parcel2.writeInt(zMo33438a ? 1 : 0);
                return true;
            }
            if (i != 3) {
                if (i == 1598968902) {
                    parcel2.writeString("com.ss.android.socialbase.downloader.depend.INotificationClickAidlCallback");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.INotificationClickAidlCallback");
            boolean zMo33439t = mo33439t(parcel.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            parcel2.writeInt(zMo33439t ? 1 : 0);
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.n.gn$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 48, 2452})
        public static class C26023vf implements InterfaceC9052gn {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC9052gn f40202vf;

            /* JADX INFO: renamed from: a */
            public IBinder f40203a;

            public C26023vf(IBinder iBinder) {
                this.f40203a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f40203a;
            }

            @Override // com.byazt.p535n.InterfaceC9052gn
            /* JADX INFO: renamed from: vf */
            public boolean mo33440vf(DownloadInfo downloadInfo) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.INotificationClickAidlCallback");
                    if (downloadInfo != null) {
                        parcelObtain.writeInt(1);
                        downloadInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f40203a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m42537vf() != null) {
                        boolean zMo33440vf = vf.m42537vf().mo33440vf(downloadInfo);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return zMo33440vf;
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

            @Override // com.byazt.p535n.InterfaceC9052gn
            /* JADX INFO: renamed from: a */
            public boolean mo33438a(DownloadInfo downloadInfo) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.INotificationClickAidlCallback");
                    if (downloadInfo != null) {
                        parcelObtain.writeInt(1);
                        downloadInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f40203a.transact(2, parcelObtain, parcelObtain2, 0) && vf.m42537vf() != null) {
                        boolean zMo33438a = vf.m42537vf().mo33438a(downloadInfo);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return zMo33438a;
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

            @Override // com.byazt.p535n.InterfaceC9052gn
            /* JADX INFO: renamed from: t */
            public boolean mo33439t(DownloadInfo downloadInfo) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.INotificationClickAidlCallback");
                    if (downloadInfo != null) {
                        parcelObtain.writeInt(1);
                        downloadInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f40203a.transact(3, parcelObtain, parcelObtain2, 0) && vf.m42537vf() != null) {
                        boolean zMo33439t = vf.m42537vf().mo33439t(downloadInfo);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return zMo33439t;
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
        public static InterfaceC9052gn m42537vf() {
            return C26023vf.f40202vf;
        }
    }
}
