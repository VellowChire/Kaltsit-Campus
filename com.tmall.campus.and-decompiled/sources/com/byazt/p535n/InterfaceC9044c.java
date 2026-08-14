package com.byazt.p535n;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.n.c */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9044c extends IInterface {
    /* JADX INFO: renamed from: vf */
    void mo33429vf(List<String> list) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    boolean mo33430vf() throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.n.c$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 48, 506})
    public static abstract class vf extends Binder implements InterfaceC9044c {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.ss.android.socialbase.downloader.depend.IDownloadForbiddenAidlCallback");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9044c m42527vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.depend.IDownloadForbiddenAidlCallback");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9044c)) {
                return (InterfaceC9044c) iInterfaceQueryLocalInterface;
            }
            return new C26019vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.IDownloadForbiddenAidlCallback");
                mo33429vf(parcel.createStringArrayList());
                parcel2.writeNoException();
                return true;
            }
            if (i != 2) {
                if (i == 1598968902) {
                    parcel2.writeString("com.ss.android.socialbase.downloader.depend.IDownloadForbiddenAidlCallback");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.IDownloadForbiddenAidlCallback");
            boolean zMo33430vf = mo33430vf();
            parcel2.writeNoException();
            parcel2.writeInt(zMo33430vf ? 1 : 0);
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.n.c$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 48, 1984})
        public static class C26019vf implements InterfaceC9044c {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC9044c f40194vf;

            /* JADX INFO: renamed from: a */
            public IBinder f40195a;

            public C26019vf(IBinder iBinder) {
                this.f40195a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f40195a;
            }

            @Override // com.byazt.p535n.InterfaceC9044c
            /* JADX INFO: renamed from: vf */
            public void mo33429vf(List<String> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.IDownloadForbiddenAidlCallback");
                    parcelObtain.writeStringList(list);
                    if (!this.f40195a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m42526a() != null) {
                        vf.m42526a().mo33429vf(list);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p535n.InterfaceC9044c
            /* JADX INFO: renamed from: vf */
            public boolean mo33430vf() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.IDownloadForbiddenAidlCallback");
                    if (!this.f40195a.transact(2, parcelObtain, parcelObtain2, 0) && vf.m42526a() != null) {
                        return vf.m42526a().mo33430vf();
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
        public static InterfaceC9044c m42526a() {
            return C26019vf.f40194vf;
        }
    }
}
