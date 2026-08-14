package com.byazt.p535n;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p535n.InterfaceC9044c;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.n.ot */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9062ot extends IInterface {
    /* JADX INFO: renamed from: vf */
    boolean mo33442vf(InterfaceC9044c interfaceC9044c) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.n.ot$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 48, 1102})
    public static abstract class vf extends Binder implements InterfaceC9062ot {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.ss.android.socialbase.downloader.depend.IDownloadForbiddenAidlHandler");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9062ot m42549vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.depend.IDownloadForbiddenAidlHandler");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9062ot)) {
                return (InterfaceC9062ot) iInterfaceQueryLocalInterface;
            }
            return new C26028vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString("com.ss.android.socialbase.downloader.depend.IDownloadForbiddenAidlHandler");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.IDownloadForbiddenAidlHandler");
            boolean zMo33442vf = mo33442vf(InterfaceC9044c.vf.m42527vf(parcel.readStrongBinder()));
            parcel2.writeNoException();
            parcel2.writeInt(zMo33442vf ? 1 : 0);
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.n.ot$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 48, 1932})
        public static class C26028vf implements InterfaceC9062ot {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC9062ot f40212vf;

            /* JADX INFO: renamed from: a */
            public IBinder f40213a;

            public C26028vf(IBinder iBinder) {
                this.f40213a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f40213a;
            }

            @Override // com.byazt.p535n.InterfaceC9062ot
            /* JADX INFO: renamed from: vf */
            public boolean mo33442vf(InterfaceC9044c interfaceC9044c) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.IDownloadForbiddenAidlHandler");
                    parcelObtain.writeStrongBinder(interfaceC9044c != null ? interfaceC9044c.asBinder() : null);
                    if (!this.f40213a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m42548vf() != null) {
                        boolean zMo33442vf = vf.m42548vf().mo33442vf(interfaceC9044c);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return zMo33442vf;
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
        public static InterfaceC9062ot m42548vf() {
            return C26028vf.f40212vf;
        }
    }
}
