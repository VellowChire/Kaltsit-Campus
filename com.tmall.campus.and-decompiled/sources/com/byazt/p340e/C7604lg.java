package com.byazt.p340e;

import android.app.Notification;
import android.os.IBinder;
import android.os.RemoteException;
import com.byazt.p356et.C7700mj;
import com.byazt.p356et.C7703w;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.C9006dt;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.CSJIndependentProcessDownloadService;
import com.byazt.p532mx.Downloader;
import com.byazt.p532mx.InterfaceC9008g;
import com.byazt.p532mx.InterfaceC9009h;
import com.byazt.p532mx.InterfaceC9012ju;
import com.byazt.p532mx.InterfaceC9014lg;
import com.byazt.p535n.IDownloadFileUriProvider;
import com.byazt.p535n.IDownloadListener;
import com.byazt.p535n.InterfaceC9061n;
import com.byazt.p535n.InterfaceC9064po;
import com.byazt.p535n.InterfaceC9074ww;
import com.byazt.p645s.C9876a;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p645s.DownloadTask;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p803z.EnumC11046w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.e.lg */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU, 68})
public class C7604lg implements InterfaceC9009h, InterfaceC9012ju {

    /* JADX INFO: renamed from: vf */
    public static final String f32397vf = "lg";

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9008g f32398a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC9012ju f32399dt = new C7606qa();

    /* JADX INFO: renamed from: t */
    public InterfaceC9014lg<CSJIndependentProcessDownloadService> f32400t;

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: a */
    public void mo32845a(DownloadInfo downloadInfo) {
    }

    public C7604lg() {
        InterfaceC9014lg<CSJIndependentProcessDownloadService> interfaceC9014lgM42260td = C9018t.m42260td();
        this.f32400t = interfaceC9014lgM42260td;
        interfaceC9014lgM42260td.mo32733vf(this);
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32876vf(int i) {
        if (this.f32398a == null) {
            return;
        }
        try {
            this.f32398a.mo32817vf(i);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32887vf(int i, boolean z) {
        if (this.f32398a == null) {
            return;
        }
        try {
            this.f32398a.mo32828vf(i, z);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: a */
    public boolean mo32849a(int i) {
        if (this.f32398a == null) {
            return false;
        }
        try {
            return this.f32398a.mo32790a(i);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: t */
    public void mo32868t(int i) {
        if (this.f32398a == null) {
            return;
        }
        try {
            this.f32398a.mo32810t(i);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: dt */
    public void mo32853dt(int i) {
        if (this.f32398a == null) {
            return;
        }
        try {
            this.f32398a.mo32794dt(i);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32875vf() {
        if (this.f32398a == null) {
            return;
        }
        try {
            this.f32398a.mo32816vf();
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: i */
    public long mo32857i(int i) {
        if (this.f32398a == null) {
            return 0L;
        }
        try {
            return this.f32398a.mo32800i(i);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return 0L;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: w */
    public int mo32895w(int i) {
        if (this.f32398a == null) {
            return 0;
        }
        try {
            return this.f32398a.mo32835w(i);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return 0;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: mj */
    public boolean mo32865mj(int i) {
        if (this.f32398a == null) {
            return false;
        }
        try {
            return this.f32398a.mo32807mj(i);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: y */
    public DownloadInfo mo32897y(int i) {
        if (this.f32398a == null) {
            return this.f32399dt.mo32897y(i);
        }
        try {
            return this.f32398a.mo32837y(i);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public List<DownloadInfo> mo32874vf(String str) {
        if (this.f32398a == null) {
            return this.f32399dt.mo32874vf(str);
        }
        try {
            return this.f32398a.mo32815vf(str);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: g */
    public List<C9876a> mo32855g(int i) {
        if (this.f32398a == null) {
            return this.f32399dt.mo32855g(i);
        }
        try {
            return this.f32398a.mo32798g(i);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public int mo32873vf(String str, String str2) {
        return C9018t.m42263vf(str, str2);
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: a */
    public DownloadInfo mo32840a(String str, String str2) {
        return mo32897y(mo32873vf(str, str2));
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: a */
    public List<DownloadInfo> mo32841a(String str) {
        if (this.f32398a == null) {
            return this.f32399dt.mo32841a(str);
        }
        try {
            return this.f32398a.mo32785a(str);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: t */
    public List<DownloadInfo> mo32867t(String str) {
        if (this.f32398a == null) {
            return this.f32399dt.mo32867t(str);
        }
        try {
            return this.f32398a.mo32809t(str);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: dt */
    public List<DownloadInfo> mo32851dt() {
        if (this.f32398a == null) {
            return this.f32399dt.mo32851dt();
        }
        try {
            return this.f32398a.mo32784a();
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32892vf(List<String> list) {
        if (this.f32398a == null) {
            this.f32399dt.mo32892vf(list);
            return;
        }
        try {
            this.f32398a.mo32832vf(list);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: a */
    public void mo32847a(List<String> list) {
        if (this.f32398a == null) {
            this.f32399dt.mo32847a(list);
            return;
        }
        try {
            this.f32398a.mo32789a(list);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: a */
    public void mo32844a(int i, boolean z) {
        if (this.f32398a == null) {
            this.f32399dt.mo32844a(i, z);
            return;
        }
        try {
            this.f32398a.mo32788a(i, z);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: fo */
    public void mo32854fo(int i) {
        if (this.f32398a == null) {
            this.f32399dt.mo32854fo(i);
            return;
        }
        try {
            this.f32398a.mo32797fo(i);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32881vf(int i, int i2, IDownloadListener iDownloadListener, EnumC11046w enumC11046w, boolean z) {
        if (this.f32398a == null) {
            return;
        }
        try {
            this.f32398a.mo32786a(i, i2, C7700mj.m33369vf(iDownloadListener, enumC11046w != EnumC11046w.SUB), enumC11046w.ordinal(), z);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32882vf(int i, int i2, IDownloadListener iDownloadListener, EnumC11046w enumC11046w, boolean z, boolean z2) {
        if (this.f32398a == null) {
            return;
        }
        try {
            this.f32398a.mo32823vf(i, i2, C7700mj.m33369vf(iDownloadListener, enumC11046w != EnumC11046w.SUB), enumC11046w.ordinal(), z, z2);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: a */
    public void mo32842a(int i, int i2, IDownloadListener iDownloadListener, EnumC11046w enumC11046w, boolean z) {
        if (this.f32398a == null) {
            return;
        }
        try {
            this.f32398a.mo32822vf(i, i2, C7700mj.m33369vf(iDownloadListener, enumC11046w != EnumC11046w.SUB), enumC11046w.ordinal(), z);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public boolean mo32894vf(DownloadInfo downloadInfo) {
        if (this.f32398a == null) {
            return this.f32399dt.mo32894vf(downloadInfo);
        }
        try {
            this.f32398a.mo32834vf(downloadInfo);
            return false;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32884vf(int i, Notification notification) {
        if (this.f32398a == null) {
            C8763vf.m40736dt(f32397vf, "startForeground, aidlService is null");
            return;
        }
        C8763vf.m40739t(f32397vf, "aidlService.startForeground, id = ".concat(String.valueOf(i)));
        try {
            this.f32398a.mo32825vf(i, notification);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32893vf(boolean z, boolean z2) {
        if (this.f32398a == null) {
            C8763vf.m40736dt(f32397vf, "stopForeground, aidlService is null");
            return;
        }
        C8763vf.m40739t(f32397vf, "aidlService.stopForeground");
        try {
            this.f32398a.mo32833vf(z2);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: a */
    public boolean mo32848a() {
        if (this.f32398a == null) {
            C8763vf.m40736dt(f32397vf, "isServiceForeground, aidlService is null");
            return false;
        }
        C8763vf.m40739t(f32397vf, "aidlService.isServiceForeground");
        try {
            return this.f32398a.mo32836w();
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: t */
    public boolean mo32870t() {
        return C9018t.m42218bp();
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: dt */
    public List<DownloadInfo> mo32852dt(String str) {
        if (this.f32398a == null) {
            return this.f32399dt.mo32852dt(str);
        }
        try {
            return this.f32398a.mo32801i(str);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: i */
    public List<DownloadInfo> mo32858i(String str) {
        if (this.f32398a == null) {
            return null;
        }
        try {
            return this.f32398a.mo32793dt(str);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32890vf(DownloadTask downloadTask) {
        InterfaceC9014lg<CSJIndependentProcessDownloadService> interfaceC9014lg;
        if (downloadTask == null || (interfaceC9014lg = this.f32400t) == null) {
            return;
        }
        interfaceC9014lg.mo32729a(downloadTask);
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: a */
    public void mo32846a(DownloadTask downloadTask) {
        InterfaceC9014lg<CSJIndependentProcessDownloadService> interfaceC9014lg;
        if (downloadTask == null || (interfaceC9014lg = this.f32400t) == null) {
            return;
        }
        interfaceC9014lg.mo32730t(downloadTask);
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: l */
    public boolean mo32862l(int i) {
        if (this.f32398a == null) {
            return false;
        }
        try {
            return this.f32398a.mo32838z(i);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: z */
    public void mo32899z(int i) {
        InterfaceC9014lg<CSJIndependentProcessDownloadService> interfaceC9014lg = this.f32400t;
        if (interfaceC9014lg != null) {
            interfaceC9014lg.mo32732vf(i);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    public void startService() {
        InterfaceC9014lg<CSJIndependentProcessDownloadService> interfaceC9014lg = this.f32400t;
        if (interfaceC9014lg != null) {
            interfaceC9014lg.startService();
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: i */
    public boolean mo32859i() {
        if (this.f32398a == null) {
            return this.f32399dt.mo32859i();
        }
        try {
            return this.f32398a.mo32796dt();
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32886vf(int i, List<C9876a> list) {
        if (this.f32398a == null) {
            return;
        }
        try {
            this.f32398a.mo32787a(i, list);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: t */
    public void mo32869t(int i, boolean z) {
        if (this.f32398a == null) {
            return;
        }
        try {
            this.f32398a.mo32795dt(i, z);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: ju */
    public int mo32861ju(int i) {
        if (this.f32398a == null) {
            return C9006dt.m42128vf().m42130a(i);
        }
        try {
            return this.f32398a.mo32804ju(i);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return -1;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32891vf(C9876a c9876a) {
        if (this.f32398a == null) {
            this.f32399dt.mo32891vf(c9876a);
            return;
        }
        try {
            this.f32398a.mo32830vf(c9876a);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: t */
    public boolean mo32871t(DownloadInfo downloadInfo) {
        if (this.f32398a == null) {
            return this.f32399dt.mo32871t(downloadInfo);
        }
        try {
            return this.f32398a.mo32791a(downloadInfo);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: h */
    public boolean mo32856h(int i) {
        if (this.f32398a == null) {
            return this.f32399dt.mo32856h(i);
        }
        try {
            return this.f32398a.mo32799h(i);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: lg */
    public void mo32863lg(int i) {
        if (this.f32398a == null) {
            this.f32399dt.mo32863lg(i);
            return;
        }
        try {
            this.f32398a.mo32806lg(i);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32880vf(int i, int i2, long j) {
        if (this.f32398a == null) {
            this.f32399dt.mo32880vf(i, i2, j);
            return;
        }
        try {
            this.f32398a.mo32821vf(i, i2, j);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32879vf(int i, int i2, int i3, long j) {
        if (this.f32398a == null) {
            this.f32399dt.mo32879vf(i, i2, i3, j);
            return;
        }
        try {
            this.f32398a.mo32820vf(i, i2, i3, j);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32878vf(int i, int i2, int i3, int i4) {
        if (this.f32398a == null) {
            this.f32399dt.mo32878vf(i, i2, i3, i4);
            return;
        }
        try {
            this.f32398a.mo32819vf(i, i2, i3, i4);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: qa */
    public boolean mo32866qa(int i) {
        if (this.f32398a == null) {
            return this.f32399dt.mo32866qa(i);
        }
        try {
            return this.f32398a.mo32808qa(i);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: w */
    public void mo32896w() {
        if (this.f32398a == null) {
            this.f32399dt.mo32896w();
            return;
        }
        try {
            this.f32398a.mo32802i();
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: a */
    public void mo32843a(int i, List<C9876a> list) {
        if (this.f32398a == null) {
            this.f32399dt.mo32843a(i, list);
            return;
        }
        try {
            this.f32398a.mo32827vf(i, list);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: mj */
    public boolean mo32864mj() {
        return this.f32398a != null;
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32889vf(InterfaceC9064po interfaceC9064po) {
        if (this.f32398a != null) {
            try {
                this.f32398a.mo32829vf(C7700mj.m33367vf(interfaceC9064po));
            } catch (RemoteException e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32877vf(int i, int i2) {
        if (this.f32398a != null) {
            try {
                this.f32398a.mo32818vf(i, i2);
            } catch (RemoteException e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: cz */
    public InterfaceC9074ww mo32850cz(int i) {
        if (this.f32398a == null) {
            return null;
        }
        try {
            return C7700mj.m33386vf(this.f32398a.mo32792cz(i));
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: jq */
    public InterfaceC9061n mo32860jq(int i) {
        if (this.f32398a == null) {
            return null;
        }
        try {
            return C7700mj.m33378vf(this.f32398a.mo32803jq(i));
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32885vf(int i, InterfaceC9074ww interfaceC9074ww) {
        if (this.f32398a != null) {
            try {
                this.f32398a.mo32826vf(i, C7700mj.m33382vf(interfaceC9074ww));
            } catch (RemoteException e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: tn */
    public IDownloadFileUriProvider mo32872tn(int i) {
        if (this.f32398a == null) {
            return null;
        }
        try {
            return C7700mj.m33360vf(this.f32398a.mo32813tn(i));
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9009h
    /* JADX INFO: renamed from: vf */
    public void mo32888vf(IBinder iBinder) {
        this.f32398a = InterfaceC9008g.vf.m42178vf(iBinder);
        if (C7703w.m33548vf()) {
            mo32889vf(new InterfaceC9064po() { // from class: com.byazt.e.lg.1
                @Override // com.byazt.p535n.InterfaceC9064po
                /* JADX INFO: renamed from: vf */
                public void mo32900vf(int i, int i2) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            Downloader.getInstance(C9018t.m42238k()).cancel(i);
                        }
                    } else {
                        Downloader.getInstance(C9018t.m42238k()).pause(i);
                        List<C9876a> listMo32855g = C7603l.m32839vf(false).mo32855g(i);
                        if (listMo32855g != null) {
                            C7603l.m32839vf(true).mo32886vf(i, C7703w.m33534vf(listMo32855g));
                        }
                    }
                }
            });
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9009h
    /* JADX INFO: renamed from: y */
    public void mo32898y() {
        this.f32398a = null;
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32883vf(int i, long j) {
        if (this.f32398a == null) {
            return;
        }
        try {
            this.f32398a.mo32824vf(i, j);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }
}
