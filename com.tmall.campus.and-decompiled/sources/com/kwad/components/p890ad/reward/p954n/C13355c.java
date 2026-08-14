package com.kwad.components.p890ad.reward.p954n;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.p890ad.p930j.C13214a;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.components.p890ad.widget.KsAppTagsView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.download.p1111a.AbstractC15004a;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15135d;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.SlideConvertHelper;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.GestureDetectorOnGestureListenerC15649h;
import com.kwad.sdk.widget.InterfaceC15645d;
import com.kwad.sdk.widget.KSRatingBar;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.n.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13355c extends AbstractC15004a implements InterfaceC15645d {

    /* JADX INFO: renamed from: CQ */
    private View f56958CQ;

    /* JADX INFO: renamed from: CR */
    private View f56959CR;

    /* JADX INFO: renamed from: CS */
    private Button f56960CS;

    /* JADX INFO: renamed from: CU */
    private Button f56961CU;

    /* JADX INFO: renamed from: CV */
    private TextView f56962CV;

    /* JADX INFO: renamed from: CW */
    private ImageView f56963CW;

    /* JADX INFO: renamed from: CX */
    private TextView f56964CX;

    /* JADX INFO: renamed from: CY */
    private TextView f56965CY;

    /* JADX INFO: renamed from: CZ */
    private KSRatingBar f56966CZ;

    /* JADX INFO: renamed from: Da */
    private KsAppTagsView f56967Da;

    /* JADX INFO: renamed from: Db */
    private a f56968Db;

    /* JADX INFO: renamed from: Dc */
    private volatile boolean f56969Dc = false;

    /* JADX INFO: renamed from: Dd */
    private C13214a f56970Dd;

    /* JADX INFO: renamed from: De */
    private Runnable f56971De;
    private AdTemplate mAdTemplate;
    private C13609d mApkDownloadHelper;

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.n.c$a */
    public interface a {
        /* JADX INFO: renamed from: d */
        void mo61404d(boolean z, int i);
    }

    @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a, com.kwad.sdk.api.KsAppDownloadListener
    public final void onDownloadStarted() {
    }

    public C13355c(View view) {
        this.f56958CQ = view;
        initView();
        this.f56970Dd = new C13214a(view);
    }

    private void initView() {
        this.f56960CS = (Button) this.f56958CQ.findViewById(C14385R.id.ksad_reward_apk_info_install_action);
        this.f56961CU = (Button) this.f56958CQ.findViewById(C14385R.id.ksad_reward_apk_info_install_start);
        this.f56959CR = this.f56958CQ.findViewById(C14385R.id.ksad_reward_apk_info_install_container);
        this.f56963CW = (ImageView) this.f56958CQ.findViewById(C14385R.id.ksad_reward_apk_info_icon);
        this.f56962CV = (TextView) this.f56958CQ.findViewById(C14385R.id.ksad_reward_apk_info_name);
        this.f56964CX = (TextView) this.f56958CQ.findViewById(C14385R.id.ksad_reward_apk_info_desc);
        this.f56966CZ = (KSRatingBar) this.f56958CQ.findViewById(C14385R.id.ksad_reward_apk_info_score);
        this.f56967Da = (KsAppTagsView) this.f56958CQ.findViewById(C14385R.id.ksad_reward_apk_info_tags);
    }

    /* JADX INFO: renamed from: c */
    public final void m61400c(AdTemplate adTemplate, boolean z) {
        this.mAdTemplate = adTemplate;
        b bVarM61406af = b.m61406af(adTemplate);
        if (bVarM61406af == null) {
            return;
        }
        KSImageLoader.loadAppIcon(this.f56963CW, bVarM61406af.f56977tT, adTemplate, 12);
        this.f56962CV.setText(bVarM61406af.appName);
        this.f56964CX.setText(bVarM61406af.f56978tU);
        this.f56966CZ.setStar(bVarM61406af.f56973Dg);
        if (C15136e.m69193n(adTemplate, C13256b.m60913l(C15136e.m69168eO(adTemplate)))) {
            this.f56961CU.setText(C15132a.m68801aK(C15136e.m69168eO(adTemplate)));
            this.f56966CZ.setVisibility(0);
        } else {
            this.f56961CU.setText("查看详情");
            this.f56966CZ.setVisibility(8);
        }
        this.f56960CS.setText(bVarM61406af.m61411lx());
        this.f56960CS.setClickable(true);
        this.f56961CU.setClickable(true);
        this.f56959CR.setClickable(true);
        new GestureDetectorOnGestureListenerC15649h(this.f56960CS, this);
        new GestureDetectorOnGestureListenerC15649h(this.f56961CU, this);
        new GestureDetectorOnGestureListenerC15649h(this.f56959CR, this);
        List<String> list = bVarM61406af.f56974Dh;
        if (z && list.size() == 0) {
            this.f56964CX.setVisibility(8);
            TextView textView = (TextView) this.f56958CQ.findViewById(C14385R.id.ksad_reward_apk_info_desc_2);
            this.f56965CY = textView;
            textView.setVisibility(0);
            this.f56965CY.setText(bVarM61406af.f56978tU);
        }
        if (list.size() == 0) {
            this.f56967Da.setVisibility(8);
        }
        this.f56967Da.setAppTags(list);
        if (this.f56971De == null) {
            this.f56971De = new Runnable() { // from class: com.kwad.components.ad.reward.n.c.1
                @Override // java.lang.Runnable
                public final void run() {
                    C14994c.m68247d("ApkInfoCardViewHelper", hashCode() + " parentHeight: " + C13355c.this.f56959CR.getHeight());
                    if (C13355c.this.f56969Dc) {
                        return;
                    }
                    C13355c.this.f56970Dd.m60538jq();
                }
            };
        }
        this.f56959CR.postDelayed(this.f56971De, 1600L);
    }

    /* JADX INFO: renamed from: a */
    public final void m61399a(C13609d c13609d) {
        this.mApkDownloadHelper = c13609d;
        if (c13609d != null) {
            c13609d.m63299b(this);
        }
    }

    /* JADX INFO: renamed from: lv */
    public final void m61402lv() {
        Runnable runnable;
        C13609d c13609d = this.mApkDownloadHelper;
        if (c13609d != null) {
            c13609d.m63302c(this);
        }
        C13214a c13214a = this.f56970Dd;
        if (c13214a != null) {
            c13214a.m60539lv();
        }
        View view = this.f56959CR;
        if (view == null || (runnable = this.f56971De) == null) {
            return;
        }
        view.removeCallbacks(runnable);
        this.f56971De = null;
    }

    /* JADX INFO: renamed from: lw */
    public final void m61403lw() {
        this.f56970Dd.m60541ol();
    }

    /* JADX INFO: renamed from: a */
    public final void m61398a(a aVar) {
        this.f56968Db = aVar;
    }

    /* JADX INFO: renamed from: j */
    public final void m61401j(String str, int i) {
        Button button = this.f56961CU;
        if (button == null || str == null || i == 0) {
            return;
        }
        button.setText(str);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59076a(View view) {
        m61397e(view, true);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59077a(View view, float f, float f2, float f3, float f4) {
        if (SlideConvertHelper.m68772a(this.mAdTemplate, f, f2, f3, f4)) {
            m61397e(view, false);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m61397e(View view, boolean z) {
        int id = view.getId();
        if (id == C14385R.id.ksad_reward_apk_info_install_container || id == C14385R.id.ksad_reward_apk_info_install_action || id == C14385R.id.ksad_reward_apk_info_install_start) {
            C14994c.m68247d("ApkInfoCardViewHelper", "onClick install");
            this.f56969Dc = true;
            a aVar = this.f56968Db;
            if (aVar != null) {
                aVar.mo61404d(z, 1);
            }
        }
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public final void onIdle() {
        String strM68801aK;
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate == null) {
            strM68801aK = "立即下载";
        } else {
            strM68801aK = C15132a.m68801aK(C15136e.m69168eO(adTemplate));
        }
        this.f56961CU.setText(strM68801aK);
    }

    @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a
    public final void onPaused(int i) {
        super.onPaused(i);
        if (i != 0) {
            this.f56970Dd.m60541ol();
            this.f56961CU.setText(C15132a.m68988eG(i));
        }
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public final void onProgressUpdate(int i) {
        if (i != 0) {
            this.f56970Dd.m60541ol();
            this.f56961CU.setText(C15132a.m68987eF(i));
        }
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public final void onDownloadFinished() {
        AdTemplate adTemplate = this.mAdTemplate;
        this.f56961CU.setText(adTemplate == null ? "" : C15132a.m68907cK(adTemplate));
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public final void onInstalled() {
        String strM68822af;
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate == null) {
            strM68822af = "立即打开";
        } else {
            strM68822af = C15132a.m68822af(C15136e.m69168eO(adTemplate));
        }
        this.f56961CU.setText(strM68822af);
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public final void onDownloadFailed() {
        String strM68801aK;
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate == null) {
            strM68801aK = "立即下载";
        } else {
            strM68801aK = C15132a.m68801aK(C15136e.m69168eO(adTemplate));
        }
        this.f56961CU.setText(strM68801aK);
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.n.c$b */
    public static class b {

        /* JADX INFO: renamed from: Dg */
        private float f56973Dg;

        /* JADX INFO: renamed from: Dh */
        private List<String> f56974Dh;

        /* JADX INFO: renamed from: Di */
        private int f56975Di = 15;

        /* JADX INFO: renamed from: Dj */
        private String f56976Dj;
        private String appName;

        /* JADX INFO: renamed from: tT */
        private String f56977tT;

        /* JADX INFO: renamed from: tU */
        private String f56978tU;

        /* JADX INFO: renamed from: af */
        public static b m61406af(AdTemplate adTemplate) {
            if (adTemplate == null) {
                return null;
            }
            AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
            b bVar = new b();
            if (C15136e.m69156S(adTemplate)) {
                bVar.appName = C15132a.m68794aD(adInfoM69168eO);
            } else {
                bVar.appName = C15132a.m68792aB(adInfoM69168eO);
            }
            bVar.f56973Dg = C15132a.m68799aI(adInfoM69168eO);
            bVar.f56978tU = C15132a.m68791aA(adInfoM69168eO);
            if (C15136e.m69156S(adTemplate)) {
                bVar.f56977tT = C15132a.m68922cV(adInfoM69168eO);
            } else {
                bVar.f56977tT = C15132a.m68948cv(adInfoM69168eO);
            }
            if (C15136e.m69193n(adTemplate, C13256b.m60913l(C15136e.m69168eO(adTemplate)))) {
                bVar.f56975Di = C13256b.m60897hN();
                bVar.f56976Dj = "安装并体验%s秒  可领取奖励";
            } else {
                bVar.f56975Di = C14969e.m68130JY();
                bVar.f56976Dj = "浏览详情页%s秒，领取奖励";
            }
            bVar.f56974Dh = C15135d.m69154eF(adTemplate);
            return bVar;
        }

        /* JADX INFO: renamed from: lx */
        public final String m61411lx() {
            return String.format(this.f56976Dj, Integer.valueOf(this.f56975Di));
        }
    }
}
