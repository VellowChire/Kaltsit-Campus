package com.byazt.p645s;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p535n.InterfaceC9050fo;
import com.byazt.p535n.InterfaceC9051g;
import com.byazt.p535n.InterfaceC9052gn;
import com.byazt.p535n.InterfaceC9054i;
import com.byazt.p535n.InterfaceC9057l;
import com.byazt.p535n.InterfaceC9060mj;
import com.byazt.p535n.InterfaceC9062ot;
import com.byazt.p535n.InterfaceC9065pw;
import com.byazt.p535n.InterfaceC9066qa;
import com.byazt.p535n.InterfaceC9068s;
import com.byazt.p535n.InterfaceC9073w;
import com.byazt.p535n.InterfaceC9076y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.p1574uc.crashsdk.export.LogType;

/* JADX INFO: renamed from: com.byazt.s.vf */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9880vf extends IInterface {
    /* JADX INFO: renamed from: a */
    InterfaceC9051g mo33392a(int i) throws RemoteException;

    /* JADX INFO: renamed from: a */
    InterfaceC9054i mo33393a() throws RemoteException;

    /* JADX INFO: renamed from: dt */
    InterfaceC9052gn mo33394dt() throws RemoteException;

    /* JADX INFO: renamed from: fo */
    InterfaceC9050fo mo33395fo() throws RemoteException;

    /* JADX INFO: renamed from: g */
    InterfaceC9066qa mo33396g() throws RemoteException;

    /* JADX INFO: renamed from: i */
    InterfaceC9076y mo33397i() throws RemoteException;

    /* JADX INFO: renamed from: l */
    int mo33398l() throws RemoteException;

    /* JADX INFO: renamed from: mj */
    InterfaceC9062ot mo33399mj() throws RemoteException;

    /* JADX INFO: renamed from: t */
    InterfaceC9057l mo33400t(int i) throws RemoteException;

    /* JADX INFO: renamed from: t */
    InterfaceC9065pw mo33401t() throws RemoteException;

    /* JADX INFO: renamed from: vf */
    int mo33402vf(int i) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    InterfaceC9051g mo33403vf(int i, int i2) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    DownloadInfo mo33404vf() throws RemoteException;

    /* JADX INFO: renamed from: w */
    InterfaceC9073w mo33405w() throws RemoteException;

    /* JADX INFO: renamed from: y */
    InterfaceC9068s mo33406y() throws RemoteException;

    /* JADX INFO: renamed from: z */
    InterfaceC9060mj mo33407z() throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.s.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, LogType.UNEXP_OTHER, 303})
    public static abstract class vf extends Binder implements InterfaceC9880vf {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.ss.android.socialbase.downloader.model.DownloadAidlTask");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9880vf m47640vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9880vf)) {
                return (InterfaceC9880vf) iInterfaceQueryLocalInterface;
            }
            return new C26052vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    DownloadInfo downloadInfoMo33404vf = mo33404vf();
                    parcel2.writeNoException();
                    if (downloadInfoMo33404vf != null) {
                        parcel2.writeInt(1);
                        downloadInfoMo33404vf.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 2:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    InterfaceC9054i interfaceC9054iMo33393a = mo33393a();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(interfaceC9054iMo33393a != null ? interfaceC9054iMo33393a.asBinder() : null);
                    return true;
                case 3:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    int iMo33402vf = mo33402vf(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo33402vf);
                    return true;
                case 4:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    InterfaceC9051g interfaceC9051gMo33403vf = mo33403vf(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(interfaceC9051gMo33403vf != null ? interfaceC9051gMo33403vf.asBinder() : null);
                    return true;
                case 5:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    InterfaceC9051g interfaceC9051gMo33392a = mo33392a(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(interfaceC9051gMo33392a != null ? interfaceC9051gMo33392a.asBinder() : null);
                    return true;
                case 6:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    InterfaceC9065pw interfaceC9065pwMo33401t = mo33401t();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(interfaceC9065pwMo33401t != null ? interfaceC9065pwMo33401t.asBinder() : null);
                    return true;
                case 7:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    InterfaceC9052gn interfaceC9052gnMo33394dt = mo33394dt();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(interfaceC9052gnMo33394dt != null ? interfaceC9052gnMo33394dt.asBinder() : null);
                    return true;
                case 8:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    InterfaceC9076y interfaceC9076yMo33397i = mo33397i();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(interfaceC9076yMo33397i != null ? interfaceC9076yMo33397i.asBinder() : null);
                    return true;
                case 9:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    InterfaceC9073w interfaceC9073wMo33405w = mo33405w();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(interfaceC9073wMo33405w != null ? interfaceC9073wMo33405w.asBinder() : null);
                    return true;
                case 10:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    InterfaceC9062ot interfaceC9062otMo33399mj = mo33399mj();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(interfaceC9062otMo33399mj != null ? interfaceC9062otMo33399mj.asBinder() : null);
                    return true;
                case 11:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    InterfaceC9068s interfaceC9068sMo33406y = mo33406y();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(interfaceC9068sMo33406y != null ? interfaceC9068sMo33406y.asBinder() : null);
                    return true;
                case 12:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    InterfaceC9066qa interfaceC9066qaMo33396g = mo33396g();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(interfaceC9066qaMo33396g != null ? interfaceC9066qaMo33396g.asBinder() : null);
                    return true;
                case 13:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    InterfaceC9050fo interfaceC9050foMo33395fo = mo33395fo();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(interfaceC9050foMo33395fo != null ? interfaceC9050foMo33395fo.asBinder() : null);
                    return true;
                case 14:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    InterfaceC9060mj interfaceC9060mjMo33407z = mo33407z();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(interfaceC9060mjMo33407z != null ? interfaceC9060mjMo33407z.asBinder() : null);
                    return true;
                case 15:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    int iMo33398l = mo33398l();
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo33398l);
                    return true;
                case 16:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    InterfaceC9057l interfaceC9057lMo33400t = mo33400t(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(interfaceC9057lMo33400t != null ? interfaceC9057lMo33400t.asBinder() : null);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: com.byazt.s.vf$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, LogType.UNEXP_OTHER, 608})
        public static class C26052vf implements InterfaceC9880vf {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC9880vf f44476vf;

            /* JADX INFO: renamed from: a */
            public IBinder f44477a;

            public C26052vf(IBinder iBinder) {
                this.f44477a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f44477a;
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: vf */
            public DownloadInfo mo33404vf() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.f44477a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m47639ju() != null) {
                        return vf.m47639ju().mo33404vf();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: a */
            public InterfaceC9054i mo33393a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.f44477a.transact(2, parcelObtain, parcelObtain2, 0) && vf.m47639ju() != null) {
                        return vf.m47639ju().mo33393a();
                    }
                    parcelObtain2.readException();
                    return InterfaceC9054i.vf.m42540vf(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: vf */
            public int mo33402vf(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    parcelObtain.writeInt(i);
                    if (!this.f44477a.transact(3, parcelObtain, parcelObtain2, 0) && vf.m47639ju() != null) {
                        return vf.m47639ju().mo33402vf(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC9051g mo33403vf(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (!this.f44477a.transact(4, parcelObtain, parcelObtain2, 0) && vf.m47639ju() != null) {
                        return vf.m47639ju().mo33403vf(i, i2);
                    }
                    parcelObtain2.readException();
                    return InterfaceC9051g.vf.m42536vf(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: a */
            public InterfaceC9051g mo33392a(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    parcelObtain.writeInt(i);
                    if (!this.f44477a.transact(5, parcelObtain, parcelObtain2, 0) && vf.m47639ju() != null) {
                        return vf.m47639ju().mo33392a(i);
                    }
                    parcelObtain2.readException();
                    return InterfaceC9051g.vf.m42536vf(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: t */
            public InterfaceC9065pw mo33401t() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.f44477a.transact(6, parcelObtain, parcelObtain2, 0) && vf.m47639ju() != null) {
                        return vf.m47639ju().mo33401t();
                    }
                    parcelObtain2.readException();
                    return InterfaceC9065pw.vf.m42551vf(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: dt */
            public InterfaceC9052gn mo33394dt() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.f44477a.transact(7, parcelObtain, parcelObtain2, 0) && vf.m47639ju() != null) {
                        return vf.m47639ju().mo33394dt();
                    }
                    parcelObtain2.readException();
                    return InterfaceC9052gn.vf.m42538vf(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: i */
            public InterfaceC9076y mo33397i() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.f44477a.transact(8, parcelObtain, parcelObtain2, 0) && vf.m47639ju() != null) {
                        return vf.m47639ju().mo33397i();
                    }
                    parcelObtain2.readException();
                    return InterfaceC9076y.vf.m42560vf(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: w */
            public InterfaceC9073w mo33405w() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.f44477a.transact(9, parcelObtain, parcelObtain2, 0) && vf.m47639ju() != null) {
                        return vf.m47639ju().mo33405w();
                    }
                    parcelObtain2.readException();
                    return InterfaceC9073w.vf.m42558vf(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: mj */
            public InterfaceC9062ot mo33399mj() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.f44477a.transact(10, parcelObtain, parcelObtain2, 0) && vf.m47639ju() != null) {
                        return vf.m47639ju().mo33399mj();
                    }
                    parcelObtain2.readException();
                    return InterfaceC9062ot.vf.m42549vf(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: y */
            public InterfaceC9068s mo33406y() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.f44477a.transact(11, parcelObtain, parcelObtain2, 0) && vf.m47639ju() != null) {
                        return vf.m47639ju().mo33406y();
                    }
                    parcelObtain2.readException();
                    return InterfaceC9068s.vf.m42555vf(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: g */
            public InterfaceC9066qa mo33396g() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.f44477a.transact(12, parcelObtain, parcelObtain2, 0) && vf.m47639ju() != null) {
                        return vf.m47639ju().mo33396g();
                    }
                    parcelObtain2.readException();
                    return InterfaceC9066qa.vf.m42553vf(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: fo */
            public InterfaceC9050fo mo33395fo() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.f44477a.transact(13, parcelObtain, parcelObtain2, 0) && vf.m47639ju() != null) {
                        return vf.m47639ju().mo33395fo();
                    }
                    parcelObtain2.readException();
                    return InterfaceC9050fo.vf.m42534vf(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: z */
            public InterfaceC9060mj mo33407z() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.f44477a.transact(14, parcelObtain, parcelObtain2, 0) && vf.m47639ju() != null) {
                        return vf.m47639ju().mo33407z();
                    }
                    parcelObtain2.readException();
                    return InterfaceC9060mj.vf.m42547vf(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: l */
            public int mo33398l() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.f44477a.transact(15, parcelObtain, parcelObtain2, 0) && vf.m47639ju() != null) {
                        return vf.m47639ju().mo33398l();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: t */
            public InterfaceC9057l mo33400t(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    parcelObtain.writeInt(i);
                    if (!this.f44477a.transact(16, parcelObtain, parcelObtain2, 0) && vf.m47639ju() != null) {
                        return vf.m47639ju().mo33400t(i);
                    }
                    parcelObtain2.readException();
                    return InterfaceC9057l.vf.m42542vf(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: ju */
        public static InterfaceC9880vf m47639ju() {
            return C26052vf.f44476vf;
        }
    }
}
