package com.kwad.components.p890ad.reward.widget.tailframe;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.page.widget.TextProgressBar;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.widget.tailframe.appbar.AbstractC13566a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.download.p1111a.AbstractC15004a;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.SlideConvertHelper;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.GestureDetectorOnGestureListenerC15649h;
import com.kwad.sdk.widget.InterfaceC15645d;
import com.kwad.sdk.wrapper.C15668m;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.widget.tailframe.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13481a implements InterfaceC15645d {

    /* JADX INFO: renamed from: FW */
    protected View f57799FW;

    /* JADX INFO: renamed from: FX */
    protected ImageView f57800FX;

    /* JADX INFO: renamed from: FY */
    private AbstractC13566a f57801FY;

    /* JADX INFO: renamed from: FZ */
    private TailFrameBarH5View f57802FZ;

    /* JADX INFO: renamed from: Ga */
    private InterfaceC13482b f57803Ga;

    /* JADX INFO: renamed from: Gb */
    private TextProgressBar f57804Gb;

    /* JADX INFO: renamed from: Gc */
    private View f57805Gc;

    /* JADX INFO: renamed from: Gd */
    private int f57806Gd;

    /* JADX INFO: renamed from: gX */
    private TextView f57807gX;
    protected AdInfo mAdInfo;
    protected AdTemplate mAdTemplate;
    private C13609d mApkDownloadHelper;
    protected KsLogoView mLogoView;
    private JSONObject mReportExtData;

    /* JADX INFO: renamed from: uj */
    private C13290g f57808uj;

    public AbstractC13481a(int i) {
        this.f57806Gd = i;
    }

    public final void setCallerContext(C13290g c13290g) {
        this.f57808uj = c13290g;
    }

    /* JADX INFO: renamed from: B */
    public void mo62228B(Context context) {
        View viewM71590a = C15668m.m71590a(context, this.f57806Gd, null, false);
        this.f57799FW = viewM71590a;
        this.f57800FX = (ImageView) viewM71590a.findViewById(C14385R.id.ksad_video_thumb_img);
        this.mLogoView = (KsLogoView) this.f57799FW.findViewById(C14385R.id.ksad_video_tf_logo);
        this.f57801FY = (AbstractC13566a) this.f57799FW.findViewById(C14385R.id.ksad_video_app_tail_frame);
        this.f57802FZ = (TailFrameBarH5View) this.f57799FW.findViewById(C14385R.id.ksad_video_h5_tail_frame);
    }

    /* JADX INFO: renamed from: g */
    public final void m62236g(boolean z, boolean z2) {
        this.f57802FZ.m62219h(z, z2);
    }

    /* JADX INFO: renamed from: a */
    public void mo62226a(@NonNull AdTemplate adTemplate, JSONObject jSONObject, InterfaceC13482b interfaceC13482b) {
        this.mAdTemplate = adTemplate;
        this.mAdInfo = C15136e.m69168eO(adTemplate);
        this.mReportExtData = jSONObject;
        this.f57803Ga = interfaceC13482b;
        this.mLogoView.m65454bl(this.mAdTemplate);
        m62235lP();
        this.f57799FW.setClickable(true);
        new GestureDetectorOnGestureListenerC15649h(this.f57799FW, this);
    }

    private void bindDownloadListener() {
        this.mApkDownloadHelper = new C13609d(this.mAdTemplate, this.mReportExtData, new AbstractC15004a() { // from class: com.kwad.components.ad.reward.widget.tailframe.a.1
            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
                AbstractC13481a.this.f57801FY.m62959E(AbstractC13481a.this.mAdInfo);
                AbstractC13481a.this.f57804Gb.m64365e(C15132a.m68801aK(AbstractC13481a.this.mAdInfo), 0);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i) {
                AbstractC13481a.this.f57801FY.m62959E(AbstractC13481a.this.mAdInfo);
                AbstractC13481a.this.f57804Gb.m64365e(C15132a.m68987eF(i), i);
            }

            @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a
            public final void onPaused(int i) {
                AbstractC13481a.this.f57801FY.m62959E(AbstractC13481a.this.mAdInfo);
                AbstractC13481a.this.f57804Gb.m64365e(C15132a.m68988eG(i), i);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
                AbstractC13481a.this.f57801FY.m62959E(AbstractC13481a.this.mAdInfo);
                AbstractC13481a.this.f57804Gb.m64365e(C15132a.m68907cK(AbstractC13481a.this.mAdTemplate), 0);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
                AbstractC13481a.this.f57801FY.m62959E(AbstractC13481a.this.mAdInfo);
                AbstractC13481a.this.f57804Gb.m64365e(C15132a.m68801aK(AbstractC13481a.this.mAdInfo), 0);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                AbstractC13481a.this.f57801FY.m62959E(AbstractC13481a.this.mAdInfo);
                AbstractC13481a.this.f57804Gb.m64365e(C15132a.m68822af(AbstractC13481a.this.mAdInfo), 0);
            }
        });
    }

    /* JADX INFO: renamed from: lN */
    private void m62234lN() {
        this.f57799FW.setOnClickListener(null);
        this.mApkDownloadHelper = null;
    }

    /* JADX INFO: renamed from: lO */
    public final View m62237lO() {
        return this.f57799FW;
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59076a(View view) {
        m62233d(view, true);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59077a(View view, float f, float f2, float f3, float f4) {
        if (SlideConvertHelper.m68772a(this.mAdTemplate, f, f2, f3, f4)) {
            m62233d(view, false);
        }
    }

    public final void destroy() {
        AbstractC13566a abstractC13566a = this.f57801FY;
        if (abstractC13566a != null) {
            abstractC13566a.m62960lR();
            this.f57801FY.setVisibility(8);
        }
        TailFrameBarH5View tailFrameBarH5View = this.f57802FZ;
        if (tailFrameBarH5View != null) {
            tailFrameBarH5View.m62220lR();
            this.f57802FZ.setVisibility(8);
        }
        m62234lN();
    }

    /* JADX INFO: renamed from: lw */
    public final void m62238lw() {
        AbstractC13566a abstractC13566a = this.f57801FY;
        if (abstractC13566a != null) {
            abstractC13566a.m62960lR();
        }
        TailFrameBarH5View tailFrameBarH5View = this.f57802FZ;
        if (tailFrameBarH5View != null) {
            tailFrameBarH5View.m62220lR();
        }
    }

    /* JADX INFO: renamed from: lP */
    private void m62235lP() {
        if (C15132a.m68802aL(this.mAdInfo) || C15136e.m69156S(this.mAdTemplate)) {
            this.f57801FY.mo62957n(this.mAdTemplate);
            this.f57801FY.setVisibility(0);
            this.f57804Gb = this.f57801FY.getTextProgressBar();
            if (!C15136e.m69156S(this.mAdTemplate)) {
                this.f57804Gb.setClickable(true);
                new GestureDetectorOnGestureListenerC15649h(this.f57804Gb, this);
                bindDownloadListener();
                return;
            } else {
                View btnInstallContainer = this.f57801FY.getBtnInstallContainer();
                this.f57805Gc = btnInstallContainer;
                btnInstallContainer.setClickable(true);
                new GestureDetectorOnGestureListenerC15649h(this.f57805Gc, this);
                return;
            }
        }
        this.f57802FZ.m62221n(this.mAdTemplate);
        TextView h5OpenBtn = this.f57802FZ.getH5OpenBtn();
        this.f57807gX = h5OpenBtn;
        h5OpenBtn.setClickable(true);
        this.f57802FZ.setVisibility(0);
        new GestureDetectorOnGestureListenerC15649h(this.f57807gX, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        r1 = 1;
     */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m62233d(View view, final boolean z) {
        if (C15136e.m69156S(this.mAdTemplate)) {
            this.f57808uj.m61046a(1, this.f57799FW.getContext(), z ? 1 : 153, view == this.f57805Gc ? 1 : 2);
        } else {
            if (C15132a.m68802aL(this.mAdInfo)) {
            }
            C13606a.m63178a(new C13606a.a(view.getContext()).m63206aJ(this.mAdTemplate).m63229b(this.mApkDownloadHelper).m63209aM(i == 1 ? 1 : 0).m63208aL(1).m63221as(view == this.f57804Gb).m63210aN(i).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.reward.widget.tailframe.a.2
                @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                public final void onAdClicked() {
                    if (AbstractC13481a.this.f57803Ga != null) {
                        AbstractC13481a.this.f57803Ga.mo61646P(z);
                    }
                }
            }));
        }
    }
}
