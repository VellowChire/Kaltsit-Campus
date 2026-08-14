package com.byazt.p532mx;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p535n.InterfaceC9049fj;
import com.byazt.p535n.InterfaceC9051g;
import com.byazt.p535n.InterfaceC9052gn;
import com.byazt.p535n.InterfaceC9060mj;
import com.byazt.p535n.InterfaceC9065pw;
import com.byazt.p645s.C9876a;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p645s.InterfaceC9880vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.mx.g */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9008g extends IInterface {
    /* JADX INFO: renamed from: a */
    DownloadInfo mo32783a(String str, String str2) throws RemoteException;

    /* JADX INFO: renamed from: a */
    List<DownloadInfo> mo32784a() throws RemoteException;

    /* JADX INFO: renamed from: a */
    List<DownloadInfo> mo32785a(String str) throws RemoteException;

    /* JADX INFO: renamed from: a */
    void mo32786a(int i, int i2, InterfaceC9051g interfaceC9051g, int i3, boolean z) throws RemoteException;

    /* JADX INFO: renamed from: a */
    void mo32787a(int i, List<C9876a> list) throws RemoteException;

    /* JADX INFO: renamed from: a */
    void mo32788a(int i, boolean z) throws RemoteException;

    /* JADX INFO: renamed from: a */
    void mo32789a(List<String> list) throws RemoteException;

    /* JADX INFO: renamed from: a */
    boolean mo32790a(int i) throws RemoteException;

    /* JADX INFO: renamed from: a */
    boolean mo32791a(DownloadInfo downloadInfo) throws RemoteException;

    /* JADX INFO: renamed from: cz */
    InterfaceC9065pw mo32792cz(int i) throws RemoteException;

    /* JADX INFO: renamed from: dt */
    List<DownloadInfo> mo32793dt(String str) throws RemoteException;

    /* JADX INFO: renamed from: dt */
    void mo32794dt(int i) throws RemoteException;

    /* JADX INFO: renamed from: dt */
    void mo32795dt(int i, boolean z) throws RemoteException;

    /* JADX INFO: renamed from: dt */
    boolean mo32796dt() throws RemoteException;

    /* JADX INFO: renamed from: fo */
    void mo32797fo(int i) throws RemoteException;

    /* JADX INFO: renamed from: g */
    List<C9876a> mo32798g(int i) throws RemoteException;

    /* JADX INFO: renamed from: h */
    boolean mo32799h(int i) throws RemoteException;

    /* JADX INFO: renamed from: i */
    long mo32800i(int i) throws RemoteException;

    /* JADX INFO: renamed from: i */
    List<DownloadInfo> mo32801i(String str) throws RemoteException;

    /* JADX INFO: renamed from: i */
    void mo32802i() throws RemoteException;

    /* JADX INFO: renamed from: jq */
    InterfaceC9052gn mo32803jq(int i) throws RemoteException;

    /* JADX INFO: renamed from: ju */
    int mo32804ju(int i) throws RemoteException;

    /* JADX INFO: renamed from: l */
    void mo32805l(int i) throws RemoteException;

    /* JADX INFO: renamed from: lg */
    void mo32806lg(int i) throws RemoteException;

    /* JADX INFO: renamed from: mj */
    boolean mo32807mj(int i) throws RemoteException;

    /* JADX INFO: renamed from: qa */
    boolean mo32808qa(int i) throws RemoteException;

    /* JADX INFO: renamed from: t */
    List<DownloadInfo> mo32809t(String str) throws RemoteException;

    /* JADX INFO: renamed from: t */
    void mo32810t(int i) throws RemoteException;

    /* JADX INFO: renamed from: t */
    void mo32811t(int i, boolean z) throws RemoteException;

    /* JADX INFO: renamed from: t */
    boolean mo32812t() throws RemoteException;

    /* JADX INFO: renamed from: tn */
    InterfaceC9060mj mo32813tn(int i) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    int mo32814vf(String str, String str2) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    List<DownloadInfo> mo32815vf(String str) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo32816vf() throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo32817vf(int i) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo32818vf(int i, int i2) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo32819vf(int i, int i2, int i3, int i4) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo32820vf(int i, int i2, int i3, long j) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo32821vf(int i, int i2, long j) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo32822vf(int i, int i2, InterfaceC9051g interfaceC9051g, int i3, boolean z) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo32823vf(int i, int i2, InterfaceC9051g interfaceC9051g, int i3, boolean z, boolean z2) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo32824vf(int i, long j) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo32825vf(int i, Notification notification) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo32826vf(int i, InterfaceC9065pw interfaceC9065pw) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo32827vf(int i, List<C9876a> list) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo32828vf(int i, boolean z) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo32829vf(InterfaceC9049fj interfaceC9049fj) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo32830vf(C9876a c9876a) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo32831vf(InterfaceC9880vf interfaceC9880vf) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo32832vf(List<String> list) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo32833vf(boolean z) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    boolean mo32834vf(DownloadInfo downloadInfo) throws RemoteException;

    /* JADX INFO: renamed from: w */
    int mo32835w(int i) throws RemoteException;

    /* JADX INFO: renamed from: w */
    boolean mo32836w() throws RemoteException;

    /* JADX INFO: renamed from: y */
    DownloadInfo mo32837y(int i) throws RemoteException;

    /* JADX INFO: renamed from: z */
    boolean mo32838z(int i) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.mx.g$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 69, 147})
    public static abstract class vf extends Binder implements InterfaceC9008g {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9008g m42178vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9008g)) {
                return (InterfaceC9008g) iInterfaceQueryLocalInterface;
            }
            return new C26016vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32831vf(InterfaceC9880vf.vf.m47640vf(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32817vf(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32828vf(parcel.readInt(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    boolean zMo32790a = mo32790a(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo32790a ? 1 : 0);
                    return true;
                case 5:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32810t(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32794dt(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32816vf();
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    long jMo32800i = mo32800i(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeLong(jMo32800i);
                    return true;
                case 9:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    int iMo32835w = mo32835w(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo32835w);
                    return true;
                case 10:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    boolean zMo32807mj = mo32807mj(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo32807mj ? 1 : 0);
                    return true;
                case 11:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    DownloadInfo downloadInfoMo32837y = mo32837y(parcel.readInt());
                    parcel2.writeNoException();
                    if (downloadInfoMo32837y != null) {
                        parcel2.writeInt(1);
                        downloadInfoMo32837y.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 12:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    List<DownloadInfo> listMo32815vf = mo32815vf(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listMo32815vf);
                    return true;
                case 13:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    List<C9876a> listMo32798g = mo32798g(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listMo32798g);
                    return true;
                case 14:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    int iMo32814vf = mo32814vf(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo32814vf);
                    return true;
                case 15:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    DownloadInfo downloadInfoMo32783a = mo32783a(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    if (downloadInfoMo32783a != null) {
                        parcel2.writeInt(1);
                        downloadInfoMo32783a.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 16:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    List<DownloadInfo> listMo32785a = mo32785a(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listMo32785a);
                    return true;
                case 17:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    List<DownloadInfo> listMo32809t = mo32809t(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listMo32809t);
                    return true;
                case 18:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    List<DownloadInfo> listMo32793dt = mo32793dt(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listMo32793dt);
                    return true;
                case 19:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    List<DownloadInfo> listMo32784a = mo32784a();
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listMo32784a);
                    return true;
                case 20:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32832vf(parcel.createStringArrayList());
                    parcel2.writeNoException();
                    return true;
                case 21:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32789a(parcel.createStringArrayList());
                    parcel2.writeNoException();
                    return true;
                case 22:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32788a(parcel.readInt(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 23:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32811t(parcel.readInt(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 24:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32797fo(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 25:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32822vf(parcel.readInt(), parcel.readInt(), InterfaceC9051g.vf.m42536vf(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 26:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32786a(parcel.readInt(), parcel.readInt(), InterfaceC9051g.vf.m42536vf(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 27:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32823vf(parcel.readInt(), parcel.readInt(), InterfaceC9051g.vf.m42536vf(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 28:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    boolean zMo32834vf = mo32834vf(parcel.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo32834vf ? 1 : 0);
                    return true;
                case 29:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32825vf(parcel.readInt(), parcel.readInt() != 0 ? (Notification) Notification.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 30:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32833vf(parcel.readInt() != 0);
                    return true;
                case 31:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    boolean zMo32812t = mo32812t();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo32812t ? 1 : 0);
                    return true;
                case 32:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    List<DownloadInfo> listMo32801i = mo32801i(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listMo32801i);
                    return true;
                case 33:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    boolean zMo32838z = mo32838z(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo32838z ? 1 : 0);
                    return true;
                case 34:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32805l(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 35:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    boolean zMo32796dt = mo32796dt();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo32796dt ? 1 : 0);
                    return true;
                case 36:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32795dt(parcel.readInt(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 37:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    int iMo32804ju = mo32804ju(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo32804ju);
                    return true;
                case 38:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32830vf(parcel.readInt() != 0 ? C9876a.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 39:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    boolean zMo32791a = mo32791a(parcel.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo32791a ? 1 : 0);
                    return true;
                case 40:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    boolean zMo32799h = mo32799h(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo32799h ? 1 : 0);
                    return true;
                case 41:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32806lg(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 42:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32821vf(parcel.readInt(), parcel.readInt(), parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 43:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32820vf(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 44:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32819vf(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 45:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    boolean zMo32808qa = mo32808qa(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo32808qa ? 1 : 0);
                    return true;
                case 46:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32802i();
                    parcel2.writeNoException();
                    return true;
                case 47:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32827vf(parcel.readInt(), parcel.createTypedArrayList(C9876a.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 48:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32787a(parcel.readInt(), parcel.createTypedArrayList(C9876a.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 49:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32829vf(InterfaceC9049fj.vf.m42532vf(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 50:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32818vf(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 51:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    InterfaceC9065pw interfaceC9065pwMo32792cz = mo32792cz(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(interfaceC9065pwMo32792cz != null ? interfaceC9065pwMo32792cz.asBinder() : null);
                    return true;
                case 52:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    InterfaceC9052gn interfaceC9052gnMo32803jq = mo32803jq(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(interfaceC9052gnMo32803jq != null ? interfaceC9052gnMo32803jq.asBinder() : null);
                    return true;
                case 53:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32826vf(parcel.readInt(), InterfaceC9065pw.vf.m42551vf(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 54:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    InterfaceC9060mj interfaceC9060mjMo32813tn = mo32813tn(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(interfaceC9060mjMo32813tn != null ? interfaceC9060mjMo32813tn.asBinder() : null);
                    return true;
                case 55:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    boolean zMo32836w = mo32836w();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo32836w ? 1 : 0);
                    return true;
                case 56:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    mo32824vf(parcel.readInt(), parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: com.byazt.mx.g$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 69, 49})
        public static class C26016vf implements InterfaceC9008g {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC9008g f40027vf;

            /* JADX INFO: renamed from: a */
            public IBinder f40028a;

            public C26016vf(IBinder iBinder) {
                this.f40028a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f40028a;
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: vf */
            public void mo32831vf(InterfaceC9880vf interfaceC9880vf) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeStrongBinder(interfaceC9880vf != null ? interfaceC9880vf.asBinder() : null);
                    if (!this.f40028a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32831vf(interfaceC9880vf);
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

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: vf */
            public void mo32817vf(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    if (!this.f40028a.transact(2, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32817vf(i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: vf */
            public void mo32828vf(int i, boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.f40028a.transact(3, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32828vf(i, z);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: a */
            public boolean mo32790a(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    if (!this.f40028a.transact(4, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        return vf.m42177mj().mo32790a(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: t */
            public void mo32810t(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    if (!this.f40028a.transact(5, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32810t(i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: dt */
            public void mo32794dt(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    if (!this.f40028a.transact(6, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32794dt(i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: vf */
            public void mo32816vf() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    if (!this.f40028a.transact(7, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32816vf();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: i */
            public long mo32800i(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    if (!this.f40028a.transact(8, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        return vf.m42177mj().mo32800i(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readLong();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: w */
            public int mo32835w(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    if (!this.f40028a.transact(9, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        return vf.m42177mj().mo32835w(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: mj */
            public boolean mo32807mj(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    if (!this.f40028a.transact(10, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        return vf.m42177mj().mo32807mj(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: y */
            public DownloadInfo mo32837y(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    if (!this.f40028a.transact(11, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        return vf.m42177mj().mo32837y(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: vf */
            public List<DownloadInfo> mo32815vf(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeString(str);
                    if (!this.f40028a.transact(12, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        return vf.m42177mj().mo32815vf(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(DownloadInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: g */
            public List<C9876a> mo32798g(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    if (!this.f40028a.transact(13, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        return vf.m42177mj().mo32798g(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(C9876a.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: vf */
            public int mo32814vf(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.f40028a.transact(14, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        return vf.m42177mj().mo32814vf(str, str2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: a */
            public DownloadInfo mo32783a(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.f40028a.transact(15, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        return vf.m42177mj().mo32783a(str, str2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: a */
            public List<DownloadInfo> mo32785a(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeString(str);
                    if (!this.f40028a.transact(16, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        return vf.m42177mj().mo32785a(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(DownloadInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: t */
            public List<DownloadInfo> mo32809t(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeString(str);
                    if (!this.f40028a.transact(17, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        return vf.m42177mj().mo32809t(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(DownloadInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: dt */
            public List<DownloadInfo> mo32793dt(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeString(str);
                    if (!this.f40028a.transact(18, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        return vf.m42177mj().mo32793dt(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(DownloadInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: a */
            public List<DownloadInfo> mo32784a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    if (!this.f40028a.transact(19, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        return vf.m42177mj().mo32784a();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(DownloadInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: vf */
            public void mo32832vf(List<String> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeStringList(list);
                    if (!this.f40028a.transact(20, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32832vf(list);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: a */
            public void mo32789a(List<String> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeStringList(list);
                    if (!this.f40028a.transact(21, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32789a(list);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: a */
            public void mo32788a(int i, boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.f40028a.transact(22, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32788a(i, z);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: t */
            public void mo32811t(int i, boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.f40028a.transact(23, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32811t(i, z);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: fo */
            public void mo32797fo(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    if (!this.f40028a.transact(24, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32797fo(i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: vf */
            public void mo32822vf(int i, int i2, InterfaceC9051g interfaceC9051g, int i3, boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeStrongBinder(interfaceC9051g != null ? interfaceC9051g.asBinder() : null);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.f40028a.transact(25, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32822vf(i, i2, interfaceC9051g, i3, z);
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

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: a */
            public void mo32786a(int i, int i2, InterfaceC9051g interfaceC9051g, int i3, boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeStrongBinder(interfaceC9051g != null ? interfaceC9051g.asBinder() : null);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.f40028a.transact(26, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32786a(i, i2, interfaceC9051g, i3, z);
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

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: vf */
            public void mo32823vf(int i, int i2, InterfaceC9051g interfaceC9051g, int i3, boolean z, boolean z2) throws Throwable {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeStrongBinder(interfaceC9051g != null ? interfaceC9051g.asBinder() : null);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeInt(z2 ? 1 : 0);
                    try {
                        if (!this.f40028a.transact(27, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                            vf.m42177mj().mo32823vf(i, i2, interfaceC9051g, i3, z, z2);
                        } else {
                            parcelObtain2.readException();
                        }
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    } catch (Throwable th) {
                        th = th;
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: vf */
            public boolean mo32834vf(DownloadInfo downloadInfo) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    if (downloadInfo != null) {
                        parcelObtain.writeInt(1);
                        downloadInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f40028a.transact(28, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        boolean zMo32834vf = vf.m42177mj().mo32834vf(downloadInfo);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return zMo32834vf;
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

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: vf */
            public void mo32825vf(int i, Notification notification) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    if (notification != null) {
                        parcelObtain.writeInt(1);
                        notification.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f40028a.transact(29, parcelObtain, null, 1) || vf.m42177mj() == null) {
                        parcelObtain.recycle();
                    } else {
                        vf.m42177mj().mo32825vf(i, notification);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: vf */
            public void mo32833vf(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (this.f40028a.transact(30, parcelObtain, null, 1) || vf.m42177mj() == null) {
                        return;
                    }
                    vf.m42177mj().mo32833vf(z);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: t */
            public boolean mo32812t() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    if (!this.f40028a.transact(31, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        return vf.m42177mj().mo32812t();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: i */
            public List<DownloadInfo> mo32801i(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeString(str);
                    if (!this.f40028a.transact(32, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        return vf.m42177mj().mo32801i(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(DownloadInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: z */
            public boolean mo32838z(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    if (!this.f40028a.transact(33, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        return vf.m42177mj().mo32838z(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: l */
            public void mo32805l(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    if (!this.f40028a.transact(34, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32805l(i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: dt */
            public boolean mo32796dt() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    if (!this.f40028a.transact(35, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        return vf.m42177mj().mo32796dt();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: dt */
            public void mo32795dt(int i, boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.f40028a.transact(36, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32795dt(i, z);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: ju */
            public int mo32804ju(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    if (!this.f40028a.transact(37, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        return vf.m42177mj().mo32804ju(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: vf */
            public void mo32830vf(C9876a c9876a) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    if (c9876a != null) {
                        parcelObtain.writeInt(1);
                        c9876a.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f40028a.transact(38, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32830vf(c9876a);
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

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: a */
            public boolean mo32791a(DownloadInfo downloadInfo) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    if (downloadInfo != null) {
                        parcelObtain.writeInt(1);
                        downloadInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f40028a.transact(39, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        boolean zMo32791a = vf.m42177mj().mo32791a(downloadInfo);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return zMo32791a;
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

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: h */
            public boolean mo32799h(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    if (!this.f40028a.transact(40, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        return vf.m42177mj().mo32799h(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: lg */
            public void mo32806lg(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    if (!this.f40028a.transact(41, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32806lg(i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: vf */
            public void mo32821vf(int i, int i2, long j) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeLong(j);
                    if (!this.f40028a.transact(42, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32821vf(i, i2, j);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: vf */
            public void mo32820vf(int i, int i2, int i3, long j) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeLong(j);
                    if (!this.f40028a.transact(43, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32820vf(i, i2, i3, j);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: vf */
            public void mo32819vf(int i, int i2, int i3, int i4) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    if (!this.f40028a.transact(44, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32819vf(i, i2, i3, i4);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: qa */
            public boolean mo32808qa(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    if (!this.f40028a.transact(45, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        return vf.m42177mj().mo32808qa(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: i */
            public void mo32802i() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    if (!this.f40028a.transact(46, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32802i();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: vf */
            public void mo32827vf(int i, List<C9876a> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedList(list);
                    if (!this.f40028a.transact(47, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32827vf(i, list);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: a */
            public void mo32787a(int i, List<C9876a> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedList(list);
                    if (!this.f40028a.transact(48, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32787a(i, list);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: vf */
            public void mo32829vf(InterfaceC9049fj interfaceC9049fj) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeStrongBinder(interfaceC9049fj != null ? interfaceC9049fj.asBinder() : null);
                    if (!this.f40028a.transact(49, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32829vf(interfaceC9049fj);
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

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: vf */
            public void mo32818vf(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (!this.f40028a.transact(50, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32818vf(i, i2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: cz */
            public InterfaceC9065pw mo32792cz(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    if (!this.f40028a.transact(51, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        return vf.m42177mj().mo32792cz(i);
                    }
                    parcelObtain2.readException();
                    return InterfaceC9065pw.vf.m42551vf(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: jq */
            public InterfaceC9052gn mo32803jq(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    if (!this.f40028a.transact(52, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        return vf.m42177mj().mo32803jq(i);
                    }
                    parcelObtain2.readException();
                    return InterfaceC9052gn.vf.m42538vf(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: vf */
            public void mo32826vf(int i, InterfaceC9065pw interfaceC9065pw) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongBinder(interfaceC9065pw != null ? interfaceC9065pw.asBinder() : null);
                    if (!this.f40028a.transact(53, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32826vf(i, interfaceC9065pw);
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

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: tn */
            public InterfaceC9060mj mo32813tn(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    if (!this.f40028a.transact(54, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        return vf.m42177mj().mo32813tn(i);
                    }
                    parcelObtain2.readException();
                    return InterfaceC9060mj.vf.m42547vf(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: w */
            public boolean mo32836w() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    if (!this.f40028a.transact(55, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        return vf.m42177mj().mo32836w();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p532mx.InterfaceC9008g
            /* JADX INFO: renamed from: vf */
            public void mo32824vf(int i, long j) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.downloader.IDownloadAidlService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j);
                    if (!this.f40028a.transact(56, parcelObtain, parcelObtain2, 0) && vf.m42177mj() != null) {
                        vf.m42177mj().mo32824vf(i, j);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: mj */
        public static InterfaceC9008g m42177mj() {
            return C26016vf.f40027vf;
        }
    }
}
