package com.byazt.p692u;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p645s.C9876a;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p692u.InterfaceC10189a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.u.t */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC10193t extends IInterface {
    /* JADX INFO: renamed from: a */
    DownloadInfo mo32683a(int i) throws RemoteException;

    /* JADX INFO: renamed from: a */
    DownloadInfo mo32684a(int i, long j) throws RemoteException;

    /* JADX INFO: renamed from: a */
    List<DownloadInfo> mo32685a() throws RemoteException;

    /* JADX INFO: renamed from: a */
    List<DownloadInfo> mo32686a(String str) throws RemoteException;

    /* JADX INFO: renamed from: a */
    void mo32687a(int i, List<C9876a> list) throws RemoteException;

    /* JADX INFO: renamed from: a */
    void mo32688a(DownloadInfo downloadInfo) throws RemoteException;

    /* JADX INFO: renamed from: a */
    void mo32689a(C9876a c9876a) throws RemoteException;

    /* JADX INFO: renamed from: dt */
    DownloadInfo mo32690dt(int i, long j) throws RemoteException;

    /* JADX INFO: renamed from: dt */
    List<DownloadInfo> mo32691dt(String str) throws RemoteException;

    /* JADX INFO: renamed from: dt */
    void mo32692dt(int i) throws RemoteException;

    /* JADX INFO: renamed from: dt */
    boolean mo32693dt() throws RemoteException;

    /* JADX INFO: renamed from: fo */
    DownloadInfo mo32694fo(int i) throws RemoteException;

    /* JADX INFO: renamed from: g */
    DownloadInfo mo32695g(int i) throws RemoteException;

    /* JADX INFO: renamed from: i */
    DownloadInfo mo49784i(int i, long j) throws RemoteException;

    /* JADX INFO: renamed from: i */
    boolean mo32698i() throws RemoteException;

    /* JADX INFO: renamed from: i */
    boolean mo32699i(int i) throws RemoteException;

    /* JADX INFO: renamed from: mj */
    DownloadInfo mo32702mj(int i) throws RemoteException;

    /* JADX INFO: renamed from: t */
    DownloadInfo mo32704t(int i, long j) throws RemoteException;

    /* JADX INFO: renamed from: t */
    List<C9876a> mo32705t(int i) throws RemoteException;

    /* JADX INFO: renamed from: t */
    List<DownloadInfo> mo32706t(String str) throws RemoteException;

    /* JADX INFO: renamed from: t */
    void mo32707t() throws RemoteException;

    /* JADX INFO: renamed from: vf */
    DownloadInfo mo32709vf(int i, int i2) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    DownloadInfo mo32710vf(int i, long j) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    DownloadInfo mo32711vf(int i, long j, String str, String str2) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    List<DownloadInfo> mo32712vf(String str) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo49785vf() throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo32713vf(int i, int i2, int i3, int i4) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo32714vf(int i, int i2, int i3, long j) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo32715vf(int i, int i2, long j) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo32716vf(int i, List<C9876a> list) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo32717vf(C9876a c9876a) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo49787vf(InterfaceC10189a interfaceC10189a) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    boolean mo49788vf(int i) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    boolean mo32719vf(DownloadInfo downloadInfo) throws RemoteException;

    /* JADX INFO: renamed from: w */
    boolean mo32721w(int i) throws RemoteException;

    /* JADX INFO: renamed from: y */
    DownloadInfo mo32722y(int i) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.u.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_OPEN_SUB_RETRY_TIMES, 77})
    public static abstract class vf extends Binder implements InterfaceC10193t {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC10193t m49794vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC10193t)) {
                return (InterfaceC10193t) iInterfaceQueryLocalInterface;
            }
            return new C26058vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    mo49785vf();
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    boolean zMo49788vf = mo49788vf(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo49788vf ? 1 : 0);
                    return true;
                case 3:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    DownloadInfo downloadInfoMo32683a = mo32683a(parcel.readInt());
                    parcel2.writeNoException();
                    if (downloadInfoMo32683a != null) {
                        parcel2.writeInt(1);
                        downloadInfoMo32683a.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 4:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    List<DownloadInfo> listMo32712vf = mo32712vf(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listMo32712vf);
                    return true;
                case 5:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    List<DownloadInfo> listMo32686a = mo32686a(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listMo32686a);
                    return true;
                case 6:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    List<DownloadInfo> listMo32706t = mo32706t(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listMo32706t);
                    return true;
                case 7:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    List<DownloadInfo> listMo32691dt = mo32691dt(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listMo32691dt);
                    return true;
                case 8:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    List<DownloadInfo> listMo32685a = mo32685a();
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listMo32685a);
                    return true;
                case 9:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    List<C9876a> listMo32705t = mo32705t(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listMo32705t);
                    return true;
                case 10:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    mo32692dt(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 11:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    mo32717vf(parcel.readInt() != 0 ? C9876a.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 12:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    mo32689a(parcel.readInt() != 0 ? C9876a.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 13:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    mo32715vf(parcel.readInt(), parcel.readInt(), parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 14:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    mo32714vf(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 15:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    mo32713vf(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 16:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    DownloadInfo downloadInfoMo32709vf = mo32709vf(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    if (downloadInfoMo32709vf != null) {
                        parcel2.writeInt(1);
                        downloadInfoMo32709vf.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 17:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    boolean zMo32719vf = mo32719vf(parcel.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo32719vf ? 1 : 0);
                    return true;
                case 18:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    boolean zMo32699i = mo32699i(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo32699i ? 1 : 0);
                    return true;
                case 19:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    boolean zMo32721w = mo32721w(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo32721w ? 1 : 0);
                    return true;
                case 20:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    mo32707t();
                    parcel2.writeNoException();
                    return true;
                case 21:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    DownloadInfo downloadInfoMo32702mj = mo32702mj(parcel.readInt());
                    parcel2.writeNoException();
                    if (downloadInfoMo32702mj != null) {
                        parcel2.writeInt(1);
                        downloadInfoMo32702mj.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 22:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    DownloadInfo downloadInfoMo32711vf = mo32711vf(parcel.readInt(), parcel.readLong(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    if (downloadInfoMo32711vf != null) {
                        parcel2.writeInt(1);
                        downloadInfoMo32711vf.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 23:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    DownloadInfo downloadInfoMo32710vf = mo32710vf(parcel.readInt(), parcel.readLong());
                    parcel2.writeNoException();
                    if (downloadInfoMo32710vf != null) {
                        parcel2.writeInt(1);
                        downloadInfoMo32710vf.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 24:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    DownloadInfo downloadInfoMo32684a = mo32684a(parcel.readInt(), parcel.readLong());
                    parcel2.writeNoException();
                    if (downloadInfoMo32684a != null) {
                        parcel2.writeInt(1);
                        downloadInfoMo32684a.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 25:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    DownloadInfo downloadInfoMo32722y = mo32722y(parcel.readInt());
                    parcel2.writeNoException();
                    if (downloadInfoMo32722y != null) {
                        parcel2.writeInt(1);
                        downloadInfoMo32722y.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 26:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    DownloadInfo downloadInfoMo32704t = mo32704t(parcel.readInt(), parcel.readLong());
                    parcel2.writeNoException();
                    if (downloadInfoMo32704t != null) {
                        parcel2.writeInt(1);
                        downloadInfoMo32704t.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 27:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    DownloadInfo downloadInfoMo32690dt = mo32690dt(parcel.readInt(), parcel.readLong());
                    parcel2.writeNoException();
                    if (downloadInfoMo32690dt != null) {
                        parcel2.writeInt(1);
                        downloadInfoMo32690dt.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 28:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    DownloadInfo downloadInfoMo49784i = mo49784i(parcel.readInt(), parcel.readLong());
                    parcel2.writeNoException();
                    if (downloadInfoMo49784i != null) {
                        parcel2.writeInt(1);
                        downloadInfoMo49784i.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 29:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    DownloadInfo downloadInfoMo32695g = mo32695g(parcel.readInt());
                    parcel2.writeNoException();
                    if (downloadInfoMo32695g != null) {
                        parcel2.writeInt(1);
                        downloadInfoMo32695g.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 30:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    DownloadInfo downloadInfoMo32694fo = mo32694fo(parcel.readInt());
                    parcel2.writeNoException();
                    if (downloadInfoMo32694fo != null) {
                        parcel2.writeInt(1);
                        downloadInfoMo32694fo.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 31:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    boolean zMo32693dt = mo32693dt();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo32693dt ? 1 : 0);
                    return true;
                case 32:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    boolean zMo32698i = mo32698i();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo32698i ? 1 : 0);
                    return true;
                case 33:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    mo32688a(parcel.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 34:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    mo32716vf(parcel.readInt(), parcel.createTypedArrayList(C9876a.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 35:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    mo32687a(parcel.readInt(), parcel.createTypedArrayList(C9876a.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 36:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    mo49787vf(InterfaceC10189a.vf.m49751vf(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: com.byazt.u.t$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_OPEN_SUB_RETRY_TIMES, 1522})
        public static class C26058vf implements InterfaceC10193t {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC10193t f46101vf;

            /* JADX INFO: renamed from: a */
            public IBinder f46102a;

            public C26058vf(IBinder iBinder) {
                this.f46102a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f46102a;
            }

            @Override // com.byazt.p692u.InterfaceC10193t
            /* JADX INFO: renamed from: vf */
            public void mo49785vf() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    if (!this.f46102a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        vf.m49795w().mo49785vf();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t
            /* JADX INFO: renamed from: vf */
            public boolean mo49788vf(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    if (!this.f46102a.transact(2, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        return vf.m49795w().mo49788vf(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: a */
            public DownloadInfo mo32683a(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    if (!this.f46102a.transact(3, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        return vf.m49795w().mo32683a(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: vf */
            public List<DownloadInfo> mo32712vf(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeString(str);
                    if (!this.f46102a.transact(4, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        return vf.m49795w().mo32712vf(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(DownloadInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: a */
            public List<DownloadInfo> mo32686a(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeString(str);
                    if (!this.f46102a.transact(5, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        return vf.m49795w().mo32686a(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(DownloadInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: t */
            public List<DownloadInfo> mo32706t(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeString(str);
                    if (!this.f46102a.transact(6, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        return vf.m49795w().mo32706t(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(DownloadInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: dt */
            public List<DownloadInfo> mo32691dt(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeString(str);
                    if (!this.f46102a.transact(7, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        return vf.m49795w().mo32691dt(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(DownloadInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: a */
            public List<DownloadInfo> mo32685a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    if (!this.f46102a.transact(8, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        return vf.m49795w().mo32685a();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(DownloadInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: t */
            public List<C9876a> mo32705t(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    if (!this.f46102a.transact(9, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        return vf.m49795w().mo32705t(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(C9876a.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: dt */
            public void mo32692dt(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    if (!this.f46102a.transact(10, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        vf.m49795w().mo32692dt(i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: vf */
            public void mo32717vf(C9876a c9876a) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    if (c9876a != null) {
                        parcelObtain.writeInt(1);
                        c9876a.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f46102a.transact(11, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        vf.m49795w().mo32717vf(c9876a);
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

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: a */
            public void mo32689a(C9876a c9876a) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    if (c9876a != null) {
                        parcelObtain.writeInt(1);
                        c9876a.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f46102a.transact(12, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        vf.m49795w().mo32689a(c9876a);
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

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: vf */
            public void mo32715vf(int i, int i2, long j) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeLong(j);
                    if (!this.f46102a.transact(13, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        vf.m49795w().mo32715vf(i, i2, j);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: vf */
            public void mo32714vf(int i, int i2, int i3, long j) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeLong(j);
                    if (!this.f46102a.transact(14, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        vf.m49795w().mo32714vf(i, i2, i3, j);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: vf */
            public void mo32713vf(int i, int i2, int i3, int i4) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    if (!this.f46102a.transact(15, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        vf.m49795w().mo32713vf(i, i2, i3, i4);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: vf */
            public DownloadInfo mo32709vf(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (!this.f46102a.transact(16, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        return vf.m49795w().mo32709vf(i, i2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: vf */
            public boolean mo32719vf(DownloadInfo downloadInfo) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    if (downloadInfo != null) {
                        parcelObtain.writeInt(1);
                        downloadInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f46102a.transact(17, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        boolean zMo32719vf = vf.m49795w().mo32719vf(downloadInfo);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return zMo32719vf;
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

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: i */
            public boolean mo32699i(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    if (!this.f46102a.transact(18, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        return vf.m49795w().mo32699i(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: w */
            public boolean mo32721w(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    if (!this.f46102a.transact(19, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        return vf.m49795w().mo32721w(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: t */
            public void mo32707t() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    if (!this.f46102a.transact(20, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        vf.m49795w().mo32707t();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: mj */
            public DownloadInfo mo32702mj(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    if (!this.f46102a.transact(21, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        return vf.m49795w().mo32702mj(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: vf */
            public DownloadInfo mo32711vf(int i, long j, String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.f46102a.transact(22, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        return vf.m49795w().mo32711vf(i, j, str, str2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: vf */
            public DownloadInfo mo32710vf(int i, long j) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j);
                    if (!this.f46102a.transact(23, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        return vf.m49795w().mo32710vf(i, j);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: a */
            public DownloadInfo mo32684a(int i, long j) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j);
                    if (!this.f46102a.transact(24, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        return vf.m49795w().mo32684a(i, j);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: y */
            public DownloadInfo mo32722y(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    if (!this.f46102a.transact(25, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        return vf.m49795w().mo32722y(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: t */
            public DownloadInfo mo32704t(int i, long j) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j);
                    if (!this.f46102a.transact(26, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        return vf.m49795w().mo32704t(i, j);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: dt */
            public DownloadInfo mo32690dt(int i, long j) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j);
                    if (!this.f46102a.transact(27, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        return vf.m49795w().mo32690dt(i, j);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t
            /* JADX INFO: renamed from: i */
            public DownloadInfo mo49784i(int i, long j) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j);
                    if (!this.f46102a.transact(28, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        return vf.m49795w().mo49784i(i, j);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: g */
            public DownloadInfo mo32695g(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    if (!this.f46102a.transact(29, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        return vf.m49795w().mo32695g(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: fo */
            public DownloadInfo mo32694fo(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    if (!this.f46102a.transact(30, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        return vf.m49795w().mo32694fo(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: dt */
            public boolean mo32693dt() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    if (!this.f46102a.transact(31, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        return vf.m49795w().mo32693dt();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: i */
            public boolean mo32698i() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    if (!this.f46102a.transact(32, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        return vf.m49795w().mo32698i();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: a */
            public void mo32688a(DownloadInfo downloadInfo) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    if (downloadInfo != null) {
                        parcelObtain.writeInt(1);
                        downloadInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f46102a.transact(33, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        vf.m49795w().mo32688a(downloadInfo);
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

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: vf */
            public void mo32716vf(int i, List<C9876a> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedList(list);
                    if (!this.f46102a.transact(34, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        vf.m49795w().mo32716vf(i, list);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
            /* JADX INFO: renamed from: a */
            public void mo32687a(int i, List<C9876a> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedList(list);
                    if (!this.f46102a.transact(35, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        vf.m49795w().mo32687a(i, list);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p692u.InterfaceC10193t
            /* JADX INFO: renamed from: vf */
            public void mo49787vf(InterfaceC10189a interfaceC10189a) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeStrongBinder(interfaceC10189a != null ? interfaceC10189a.asBinder() : null);
                    if (!this.f46102a.transact(36, parcelObtain, parcelObtain2, 0) && vf.m49795w() != null) {
                        vf.m49795w().mo49787vf(interfaceC10189a);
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

        /* JADX INFO: renamed from: w */
        public static InterfaceC10193t m49795w() {
            return C26058vf.f46101vf;
        }
    }
}
