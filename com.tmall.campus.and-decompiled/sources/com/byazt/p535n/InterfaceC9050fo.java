package com.byazt.p535n;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.n.fo */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9050fo extends IInterface {
    /* JADX INFO: renamed from: a */
    int[] mo33448a() throws RemoteException;

    /* JADX INFO: renamed from: vf */
    String mo33449vf() throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo33450vf(String str) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.n.fo$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 48, MediaPlayer.MEDIA_PLAYER_OPTION_OPEN_VOICE_IN_PREPARE})
    public static abstract class vf extends Binder implements InterfaceC9050fo {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.ss.android.socialbase.downloader.depend.IDownloadAidlMonitorDepend");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9050fo m42534vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.depend.IDownloadAidlMonitorDepend");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9050fo)) {
                return (InterfaceC9050fo) iInterfaceQueryLocalInterface;
            }
            return new C26021vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.IDownloadAidlMonitorDepend");
                mo33450vf(parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.IDownloadAidlMonitorDepend");
                String strMo33449vf = mo33449vf();
                parcel2.writeNoException();
                parcel2.writeString(strMo33449vf);
                return true;
            }
            if (i != 3) {
                if (i == 1598968902) {
                    parcel2.writeString("com.ss.android.socialbase.downloader.depend.IDownloadAidlMonitorDepend");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.IDownloadAidlMonitorDepend");
            int[] iArrMo33448a = mo33448a();
            parcel2.writeNoException();
            parcel2.writeIntArray(iArrMo33448a);
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.n.fo$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 48, 1536})
        public static class C26021vf implements InterfaceC9050fo {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC9050fo f40198vf;

            /* JADX INFO: renamed from: a */
            public IBinder f40199a;

            public C26021vf(IBinder iBinder) {
                this.f40199a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f40199a;
            }

            @Override // com.byazt.p535n.InterfaceC9050fo
            /* JADX INFO: renamed from: vf */
            public void mo33450vf(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.IDownloadAidlMonitorDepend");
                    parcelObtain.writeString(str);
                    if (!this.f40199a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m42533t() != null) {
                        vf.m42533t().mo33450vf(str);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p535n.InterfaceC9050fo
            /* JADX INFO: renamed from: vf */
            public String mo33449vf() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.IDownloadAidlMonitorDepend");
                    if (!this.f40199a.transact(2, parcelObtain, parcelObtain2, 0) && vf.m42533t() != null) {
                        return vf.m42533t().mo33449vf();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p535n.InterfaceC9050fo
            /* JADX INFO: renamed from: a */
            public int[] mo33448a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.IDownloadAidlMonitorDepend");
                    if (!this.f40199a.transact(3, parcelObtain, parcelObtain2, 0) && vf.m42533t() != null) {
                        return vf.m42533t().mo33448a();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createIntArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: t */
        public static InterfaceC9050fo m42533t() {
            return C26021vf.f40198vf;
        }
    }
}
