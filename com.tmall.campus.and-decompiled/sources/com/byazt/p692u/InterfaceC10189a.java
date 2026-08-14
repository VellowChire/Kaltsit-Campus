package com.byazt.p692u;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.u.a */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC10189a extends IInterface {
    /* JADX INFO: renamed from: vf */
    void mo49749vf(Map map, Map map2) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.u.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_OPEN_SUB_RETRY_TIMES, 108})
    public static abstract class vf extends Binder implements InterfaceC10189a {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.ss.android.socialbase.downloader.db.ISqlCacheLoadCompleteCallbackAidl");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC10189a m49751vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.db.ISqlCacheLoadCompleteCallbackAidl");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC10189a)) {
                return (InterfaceC10189a) iInterfaceQueryLocalInterface;
            }
            return new C26057vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString("com.ss.android.socialbase.downloader.db.ISqlCacheLoadCompleteCallbackAidl");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlCacheLoadCompleteCallbackAidl");
            ClassLoader classLoader = getClass().getClassLoader();
            mo49749vf(parcel.readHashMap(classLoader), parcel.readHashMap(classLoader));
            parcel2.writeNoException();
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.u.a$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_OPEN_SUB_RETRY_TIMES, 1261})
        public static class C26057vf implements InterfaceC10189a {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC10189a f46053vf;

            /* JADX INFO: renamed from: a */
            public IBinder f46054a;

            public C26057vf(IBinder iBinder) {
                this.f46054a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f46054a;
            }

            @Override // com.byazt.p692u.InterfaceC10189a
            /* JADX INFO: renamed from: vf */
            public void mo49749vf(Map map, Map map2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlCacheLoadCompleteCallbackAidl");
                    parcelObtain.writeMap(map);
                    parcelObtain.writeMap(map2);
                    if (!this.f46054a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m49750vf() != null) {
                        vf.m49750vf().mo49749vf(map, map2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC10189a m49750vf() {
            return C26057vf.f46053vf;
        }
    }
}
