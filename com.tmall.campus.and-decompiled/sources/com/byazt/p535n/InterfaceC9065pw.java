package com.byazt.p535n;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.n.pw */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9065pw extends IInterface {
    /* JADX INFO: renamed from: vf */
    String mo33435vf() throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo33436vf(int i, DownloadInfo downloadInfo, String str, String str2) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    boolean mo33437vf(boolean z) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.n.pw$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 48, 72})
    public static abstract class vf extends Binder implements InterfaceC9065pw {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventAidlListener");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9065pw m42551vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventAidlListener");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9065pw)) {
                return (InterfaceC9065pw) iInterfaceQueryLocalInterface;
            }
            return new C26029vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventAidlListener");
                mo33436vf(parcel.readInt(), parcel.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventAidlListener");
                boolean zMo33437vf = mo33437vf(parcel.readInt() != 0);
                parcel2.writeNoException();
                parcel2.writeInt(zMo33437vf ? 1 : 0);
                return true;
            }
            if (i != 3) {
                if (i == 1598968902) {
                    parcel2.writeString("com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventAidlListener");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventAidlListener");
            String strMo33435vf = mo33435vf();
            parcel2.writeNoException();
            parcel2.writeString(strMo33435vf);
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.n.pw$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 48, 1010})
        public static class C26029vf implements InterfaceC9065pw {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC9065pw f40214vf;

            /* JADX INFO: renamed from: a */
            public IBinder f40215a;

            public C26029vf(IBinder iBinder) {
                this.f40215a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f40215a;
            }

            @Override // com.byazt.p535n.InterfaceC9065pw
            /* JADX INFO: renamed from: vf */
            public void mo33436vf(int i, DownloadInfo downloadInfo, String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventAidlListener");
                    parcelObtain.writeInt(i);
                    if (downloadInfo != null) {
                        parcelObtain.writeInt(1);
                        downloadInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.f40215a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m42550a() != null) {
                        vf.m42550a().mo33436vf(i, downloadInfo, str, str2);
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

            @Override // com.byazt.p535n.InterfaceC9065pw
            /* JADX INFO: renamed from: vf */
            public boolean mo33437vf(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventAidlListener");
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.f40215a.transact(2, parcelObtain, parcelObtain2, 0) && vf.m42550a() != null) {
                        return vf.m42550a().mo33437vf(z);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p535n.InterfaceC9065pw
            /* JADX INFO: renamed from: vf */
            public String mo33435vf() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventAidlListener");
                    if (!this.f40215a.transact(3, parcelObtain, parcelObtain2, 0) && vf.m42550a() != null) {
                        return vf.m42550a().mo33435vf();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC9065pw m42550a() {
            return C26029vf.f40214vf;
        }
    }
}
