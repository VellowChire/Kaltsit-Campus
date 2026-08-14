package com.byazt.p340e;

import android.app.Notification;
import com.byazt.p356et.C7702vf;
import com.byazt.p356et.C7703w;
import com.byazt.p425hx.C8187vf;
import com.byazt.p495l.C8763vf;
import com.byazt.p513m.BaseException;
import com.byazt.p532mx.C9006dt;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.InterfaceC9007fo;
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
import com.byazt.p782y.C10873vf;
import com.byazt.p803z.EnumC11046w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1574uc.webview.export.extension.UCExtension;
import com.taobao.accs.utl.BaseMonitor;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.e.qa */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU, 50})
public class C7606qa implements InterfaceC9012ju {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9007fo f32411a;

    /* JADX INFO: renamed from: dt */
    public final boolean f32412dt;

    /* JADX INFO: renamed from: t */
    public final InterfaceC9014lg f32413t;

    /* JADX INFO: renamed from: vf */
    public final AbstractC7608vf f32414vf;

    @Override // com.byazt.p532mx.InterfaceC9012ju
    public void startService() {
    }

    public C7606qa() {
        this(false);
    }

    public C7606qa(boolean z) {
        this.f32414vf = C9018t.m42230gn();
        this.f32411a = C9018t.m42251pw();
        if (!z) {
            this.f32413t = C9018t.m42298ww();
        } else {
            this.f32413t = C9018t.m42260td();
        }
        this.f32412dt = C8187vf.m37100t().m37111a(BaseMonitor.COUNT_SERVICE_ALIVE, false);
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32876vf(int i) {
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        if (abstractC7608vf != null) {
            abstractC7608vf.m32934i(i);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32887vf(int i, boolean z) {
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        if (abstractC7608vf != null) {
            abstractC7608vf.m32946vf(i, z);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: a */
    public boolean mo32849a(int i) {
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        if (abstractC7608vf != null) {
            return abstractC7608vf.m32933h(i);
        }
        return false;
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: t */
    public void mo32868t(int i) {
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        if (abstractC7608vf != null) {
            abstractC7608vf.m32947w(i);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: dt */
    public void mo32853dt(int i) {
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        if (abstractC7608vf != null) {
            abstractC7608vf.m32937mj(i);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32875vf() {
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        if (abstractC7608vf != null) {
            abstractC7608vf.m32925a();
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: a */
    public List<DownloadInfo> mo32841a(String str) {
        InterfaceC9007fo interfaceC9007fo = this.f32411a;
        if (interfaceC9007fo != null) {
            return interfaceC9007fo.mo32686a(str);
        }
        return null;
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: dt */
    public List<DownloadInfo> mo32851dt() {
        InterfaceC9007fo interfaceC9007fo = this.f32411a;
        if (interfaceC9007fo != null) {
            return interfaceC9007fo.mo32685a();
        }
        return null;
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32892vf(List<String> list) {
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        if (abstractC7608vf != null) {
            abstractC7608vf.m32945vf(list);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: a */
    public void mo32847a(List<String> list) {
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        if (abstractC7608vf != null) {
            abstractC7608vf.m32929a(list);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: i */
    public long mo32857i(int i) {
        DownloadInfo downloadInfoMo32683a;
        InterfaceC9007fo interfaceC9007fo = this.f32411a;
        if (interfaceC9007fo == null || (downloadInfoMo32683a = interfaceC9007fo.mo32683a(i)) == null) {
            return 0L;
        }
        int chunkCount = downloadInfoMo32683a.getChunkCount();
        if (chunkCount <= 1) {
            return downloadInfoMo32683a.getCurBytes();
        }
        List<C9876a> listMo32705t = this.f32411a.mo32705t(i);
        if (listMo32705t == null || listMo32705t.size() != chunkCount) {
            return 0L;
        }
        return C7703w.m33465a(listMo32705t);
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: w */
    public int mo32895w(int i) {
        DownloadInfo downloadInfoM32930dt;
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        if (abstractC7608vf == null || (downloadInfoM32930dt = abstractC7608vf.m32930dt(i)) == null) {
            return 0;
        }
        return downloadInfoM32930dt.getStatus();
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: mj */
    public boolean mo32865mj(int i) {
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        if (abstractC7608vf != null) {
            return abstractC7608vf.mo32743vf(i);
        }
        return false;
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: y */
    public DownloadInfo mo32897y(int i) {
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        if (abstractC7608vf != null) {
            return abstractC7608vf.m32930dt(i);
        }
        return null;
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public List<DownloadInfo> mo32874vf(String str) {
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        if (abstractC7608vf != null) {
            return abstractC7608vf.m32939vf(str);
        }
        return null;
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: g */
    public List<C9876a> mo32855g(int i) {
        return this.f32411a.mo32705t(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: a */
    public DownloadInfo mo32840a(String str, String str2) {
        return mo32897y(C9018t.m42263vf(str, str2));
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public int mo32873vf(String str, String str2) {
        return C9018t.m42263vf(str, str2);
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: t */
    public List<DownloadInfo> mo32867t(String str) {
        InterfaceC9007fo interfaceC9007fo = this.f32411a;
        if (interfaceC9007fo != null) {
            return interfaceC9007fo.mo32706t(str);
        }
        return null;
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: a */
    public void mo32844a(int i, boolean z) {
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        if (abstractC7608vf != null) {
            abstractC7608vf.m32928a(i, z);
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m32908dt(int i, boolean z) {
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        if (abstractC7608vf != null) {
            abstractC7608vf.m32938t(i, z);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: fo */
    public void mo32854fo(int i) {
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        if (abstractC7608vf != null) {
            abstractC7608vf.m32935ju(i);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32881vf(int i, int i2, IDownloadListener iDownloadListener, EnumC11046w enumC11046w, boolean z) {
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        if (abstractC7608vf != null) {
            abstractC7608vf.m32926a(i, i2, iDownloadListener, enumC11046w, z);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32882vf(int i, int i2, IDownloadListener iDownloadListener, EnumC11046w enumC11046w, boolean z, boolean z2) {
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        if (abstractC7608vf != null) {
            abstractC7608vf.m32942vf(i, i2, iDownloadListener, enumC11046w, z, z2);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: a */
    public void mo32842a(int i, int i2, IDownloadListener iDownloadListener, EnumC11046w enumC11046w, boolean z) {
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        if (abstractC7608vf != null) {
            abstractC7608vf.m32941vf(i, i2, iDownloadListener, enumC11046w, z);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public boolean mo32894vf(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return false;
        }
        boolean zM33551vf = C7703w.m33551vf(downloadInfo.getStatus(), downloadInfo.getSavePath(), downloadInfo.getName());
        if (zM33551vf) {
            if (C7702vf.m33461vf(UCExtension.EXTEND_INPUT_TYPE_IDCARD)) {
                mo32844a(downloadInfo.getId(), true);
            } else {
                m32908dt(downloadInfo.getId(), true);
            }
        }
        return zM33551vf;
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32884vf(int i, Notification notification) {
        InterfaceC9014lg interfaceC9014lg = this.f32413t;
        if (interfaceC9014lg != null) {
            interfaceC9014lg.mo42198vf(i, notification);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32893vf(boolean z, boolean z2) {
        InterfaceC9014lg interfaceC9014lg = this.f32413t;
        if (interfaceC9014lg != null) {
            interfaceC9014lg.mo42200vf(z2);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: a */
    public boolean mo32848a() {
        InterfaceC9014lg interfaceC9014lg = this.f32413t;
        if (interfaceC9014lg != null) {
            return interfaceC9014lg.mo42196a();
        }
        return false;
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: t */
    public boolean mo32870t() {
        return C9018t.m42218bp();
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: dt */
    public List<DownloadInfo> mo32852dt(String str) {
        InterfaceC9007fo interfaceC9007fo = this.f32411a;
        if (interfaceC9007fo != null) {
            return interfaceC9007fo.mo32691dt(str);
        }
        return null;
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: i */
    public List<DownloadInfo> mo32858i(String str) {
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        if (abstractC7608vf != null) {
            return abstractC7608vf.m32924a(str);
        }
        return null;
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32890vf(DownloadTask downloadTask) {
        InterfaceC9014lg interfaceC9014lg = this.f32413t;
        if (interfaceC9014lg != null) {
            interfaceC9014lg.mo32729a(downloadTask);
        } else if (downloadTask != null) {
            C10873vf.m53040vf(downloadTask.getMonitorDepend(), downloadTask.getDownloadInfo(), new BaseException(1003, "downloadServiceHandler is null"), downloadTask.getDownloadInfo() != null ? downloadTask.getDownloadInfo().getStatus() : 0);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: a */
    public void mo32846a(DownloadTask downloadTask) {
        InterfaceC9014lg interfaceC9014lg = this.f32413t;
        if (interfaceC9014lg != null) {
            interfaceC9014lg.mo32730t(downloadTask);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: l */
    public boolean mo32862l(int i) {
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        if (abstractC7608vf != null) {
            return abstractC7608vf.m32949z(i);
        }
        return false;
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: z */
    public void mo32899z(int i) {
        C8763vf.m40740vf(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: i */
    public boolean mo32859i() {
        return this.f32411a.mo32693dt();
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: a */
    public void mo32845a(DownloadInfo downloadInfo) {
        this.f32411a.mo32688a(downloadInfo);
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32886vf(int i, List<C9876a> list) {
        this.f32411a.mo32716vf(i, list);
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: t */
    public void mo32869t(int i, boolean z) {
        C9006dt.m42128vf().m42167vf(i, z);
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: ju */
    public int mo32861ju(int i) {
        return C9006dt.m42128vf().m42160vf(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32891vf(C9876a c9876a) {
        this.f32411a.mo32717vf(c9876a);
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: t */
    public boolean mo32871t(DownloadInfo downloadInfo) {
        return this.f32411a.mo32719vf(downloadInfo);
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: h */
    public boolean mo32856h(int i) {
        return this.f32411a.mo32699i(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: lg */
    public void mo32863lg(int i) {
        this.f32411a.mo32692dt(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32880vf(int i, int i2, long j) {
        this.f32411a.mo32715vf(i, i2, j);
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32879vf(int i, int i2, int i3, long j) {
        this.f32411a.mo32714vf(i, i2, i3, j);
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32878vf(int i, int i2, int i3, int i4) {
        this.f32411a.mo32713vf(i, i2, i3, i4);
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: qa */
    public boolean mo32866qa(int i) {
        return this.f32411a.mo32721w(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: w */
    public void mo32896w() {
        this.f32411a.mo32707t();
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: a */
    public void mo32843a(int i, List<C9876a> list) {
        this.f32411a.mo32687a(i, list);
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: mj */
    public boolean mo32864mj() {
        InterfaceC9014lg interfaceC9014lg;
        return this.f32412dt && (interfaceC9014lg = this.f32413t) != null && interfaceC9014lg.mo42201vf();
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32889vf(InterfaceC9064po interfaceC9064po) {
        C9018t.m42283vf(interfaceC9064po);
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32877vf(int i, int i2) {
        if (C9018t.m42232i() != null) {
            for (InterfaceC9064po interfaceC9064po : C9018t.m42232i()) {
                if (interfaceC9064po != null) {
                    interfaceC9064po.mo32900vf(i2, i);
                }
            }
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: cz */
    public InterfaceC9074ww mo32850cz(int i) {
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        if (abstractC7608vf != null) {
            return abstractC7608vf.m32932g(i);
        }
        return null;
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: jq */
    public InterfaceC9061n mo32860jq(int i) {
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        InterfaceC9061n interfaceC9061nM32948y = abstractC7608vf != null ? abstractC7608vf.m32948y(i) : null;
        return interfaceC9061nM32948y == null ? C9018t.m42217ab() : interfaceC9061nM32948y;
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32885vf(int i, InterfaceC9074ww interfaceC9074ww) {
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        if (abstractC7608vf != null) {
            abstractC7608vf.m32943vf(i, interfaceC9074ww);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: tn */
    public IDownloadFileUriProvider mo32872tn(int i) {
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        if (abstractC7608vf != null) {
            return abstractC7608vf.m32931fo(i);
        }
        return null;
    }

    @Override // com.byazt.p532mx.InterfaceC9012ju
    /* JADX INFO: renamed from: vf */
    public void mo32883vf(int i, long j) {
        AbstractC7608vf abstractC7608vf = this.f32414vf;
        if (abstractC7608vf != null) {
            abstractC7608vf.m32927a(i, j);
        }
    }
}
