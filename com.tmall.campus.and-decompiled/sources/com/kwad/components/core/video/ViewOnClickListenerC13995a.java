package com.kwad.components.core.video;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.video.C14005f;
import com.kwad.components.core.video.p1038a.AbstractC13996a;
import com.kwad.components.core.video.p1038a.C13999d;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14530a;
import com.kwad.sdk.core.download.p1111a.AbstractC15004a;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.videoview.AbstractC15176b;
import com.kwad.sdk.core.video.videoview.InterfaceC15177c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15557al;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15597bw;
import com.kwad.sdk.widget.KSRelativeLayout;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.components.core.video.a */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
@Deprecated
public class ViewOnClickListenerC13995a extends AbstractC15176b implements View.OnClickListener {

    /* JADX INFO: renamed from: ED */
    protected ImageView f59400ED;

    /* JADX INFO: renamed from: EE */
    protected TextView f59401EE;
    protected boolean amb;
    private boolean amc;
    protected boolean amd;
    private int ame;
    private int amf;
    private boolean amg;
    private KSRelativeLayout amh;
    private RelativeLayout ami;
    private boolean amj;
    private boolean amk;
    private LinearLayout aml;
    private LinearLayout amm;
    private ImageView amn;
    public ViewGroup amo;
    protected TextView amp;
    private c amq;
    private a amr;
    protected AbstractC13996a ams;
    protected View amt;
    protected final AbstractC15004a amu;
    protected AdInfo mAdInfo;

    @NonNull
    protected AdTemplate mAdTemplate;
    protected C13609d mApkDownloadHelper;
    protected Context mContext;

    /* JADX INFO: renamed from: qA */
    private ProgressBar f59402qA;

    /* JADX INFO: renamed from: qP */
    private boolean f59403qP;

    /* JADX INFO: renamed from: qf */
    protected ImageView f59404qf;

    /* JADX INFO: renamed from: qg */
    protected TextView f59405qg;

    /* JADX INFO: renamed from: com.kwad.components.core.video.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo59670a(int i, C15557al.a aVar);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.video.a$b */
    public interface b extends c {
        void onVideoPlayError(int i, int i2);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.video.a$c */
    public interface c {
        /* JADX INFO: renamed from: as */
        void mo59084as();

        /* JADX INFO: renamed from: at */
        void mo59085at();

        /* JADX INFO: renamed from: d */
        void mo59086d(long j);

        void onVideoPlayStart();
    }

    /* JADX INFO: renamed from: xd */
    public void mo64802xd() {
    }

    public void setCanControlPlay(boolean z) {
        this.amd = z;
    }

    public ViewOnClickListenerC13995a(Context context, @NonNull AdTemplate adTemplate, @NonNull InterfaceC15177c interfaceC15177c) {
        super(context, interfaceC15177c);
        this.amc = true;
        this.amd = false;
        this.amk = false;
        this.amu = new AbstractC15004a() { // from class: com.kwad.components.core.video.a.1
            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
                ViewOnClickListenerC13995a viewOnClickListenerC13995a = ViewOnClickListenerC13995a.this;
                viewOnClickListenerC13995a.m64799bp(C15132a.m68801aK(viewOnClickListenerC13995a.mAdInfo));
            }

            @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a
            public final void onPaused(int i) {
                ViewOnClickListenerC13995a.this.amp.setText(C15132a.m68777Nx());
            }

            @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a, com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadStarted() {
                ViewOnClickListenerC13995a.this.amp.setText(C15132a.m68987eF(0));
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i) {
                ViewOnClickListenerC13995a.this.amp.setText(C15132a.m68987eF(i));
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
                ViewOnClickListenerC13995a viewOnClickListenerC13995a = ViewOnClickListenerC13995a.this;
                viewOnClickListenerC13995a.amp.setText(C15132a.m68907cK(viewOnClickListenerC13995a.mAdTemplate));
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                ViewOnClickListenerC13995a viewOnClickListenerC13995a = ViewOnClickListenerC13995a.this;
                viewOnClickListenerC13995a.amp.setText(C15132a.m68822af(viewOnClickListenerC13995a.mAdInfo));
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
                ViewOnClickListenerC13995a viewOnClickListenerC13995a = ViewOnClickListenerC13995a.this;
                viewOnClickListenerC13995a.amp.setText(C15132a.m68801aK(viewOnClickListenerC13995a.mAdInfo));
            }
        };
        this.mContext = context;
        this.mAdTemplate = adTemplate;
        this.mAdInfo = C15136e.m69168eO(adTemplate);
        init();
    }

    private void init() {
        this.amt = C15668m.inflate(this.mContext, C14385R.layout.ksad_feed_video_palyer_controller, this);
        this.amh = (KSRelativeLayout) findViewById(C14385R.id.ksad_video_root_container);
        this.ami = (RelativeLayout) findViewById(C14385R.id.ksad_data_flow_container);
        this.f59405qg = (TextView) findViewById(C14385R.id.ksad_data_flow_play_tip);
        ImageView imageView = (ImageView) findViewById(C14385R.id.ksad_data_flow_play_btn);
        this.f59404qf = imageView;
        imageView.setOnClickListener(this);
        this.aml = (LinearLayout) findViewById(C14385R.id.ksad_video_network_unavailable);
        this.amm = (LinearLayout) findViewById(C14385R.id.ksad_video_error_container);
        this.f59402qA = (ProgressBar) findViewById(C14385R.id.ksad_video_progress);
        this.amn = (ImageView) findViewById(C14385R.id.ksad_video_thumb_image);
        String url = C15132a.m68845bA(this.mAdInfo).getUrl();
        if (!TextUtils.isEmpty(url)) {
            this.amn.setImageDrawable(null);
            KSImageLoader.loadImage(this.amn, url, this.mAdTemplate);
            this.amn.setVisibility(0);
        } else {
            this.amn.setVisibility(8);
        }
        this.f59405qg.setText(C15597bw.m71271aw(C15132a.m68776N(this.mAdInfo) * 1000));
        this.ams = C13999d.m64811a(this.mAdTemplate, this.aZI.getMediaPlayerType(), false);
        mo64802xd();
    }

    public void setHideEnd(boolean z) {
        this.amg = z;
    }

    @Override // com.kwad.sdk.core.video.videoview.AbstractC15176b
    /* JADX INFO: renamed from: q */
    public final void mo64801q(int i, int i2) {
        this.amf = i2;
        this.ame = i;
    }

    @Override // com.kwad.sdk.core.video.videoview.AbstractC15176b
    public final void onPlayStateChanged(int i) {
        AbstractC13996a abstractC13996a;
        C14994c.m68247d("AdVideoPlayerController", "onPlayStateChanged playState=" + i);
        if (i == -1) {
            m69327xr();
            setTopBottomVisible(false);
            this.aml.setVisibility(8);
            this.amm.setVisibility(0);
            c cVar = this.amq;
            if (cVar instanceof C14005f.a) {
                ((C14005f.a) cVar).onVideoPlayError(this.ame, this.amf);
            }
            c cVar2 = this.amq;
            if (cVar2 instanceof b) {
                ((b) cVar2).onVideoPlayError(this.ame, this.amf);
            }
            C13823a.m64115vL().m64142m(this.mAdTemplate, this.ame, this.amf);
            AbstractC13996a abstractC13996a2 = this.ams;
            if (abstractC13996a2 != null) {
                abstractC13996a2.onMediaPlayError(this.ame, this.amf);
                return;
            }
            return;
        }
        if (i == 9) {
            m69327xr();
            this.mAdTemplate.setmCurPlayTime(-1L);
            setTopBottomVisible(false);
            if (!this.amg) {
                KSImageLoader.loadImage(this.amn, C15132a.m68817aa(this.mAdInfo), this.mAdTemplate);
                this.amn.setVisibility(0);
                mo64800fI();
            }
            c cVar3 = this.amq;
            if (cVar3 != null) {
                cVar3.mo59085at();
            }
            AbstractC13996a abstractC13996a3 = this.ams;
            if (abstractC13996a3 != null) {
                abstractC13996a3.onMediaPlayCompleted();
                return;
            }
            return;
        }
        if (i == 1) {
            m64797xh();
            this.aml.setVisibility(8);
            this.amm.setVisibility(8);
            this.f59402qA.setVisibility(8);
            m64796fJ();
            return;
        }
        if (i == 2) {
            c cVar4 = this.amq;
            if (cVar4 != null) {
                cVar4.onVideoPlayStart();
            }
            AbstractC13996a abstractC13996a4 = this.ams;
            if (abstractC13996a4 != null) {
                abstractC13996a4.onMediaPlayStart();
            }
            setTopBottomVisible(true);
            m69326xq();
            return;
        }
        if (i == 4) {
            c cVar5 = this.amq;
            if (cVar5 != null) {
                cVar5.mo59084as();
            }
            this.amn.setVisibility(8);
            AbstractC13996a abstractC13996a5 = this.ams;
            if (abstractC13996a5 != null) {
                abstractC13996a5.mo64810qZ();
                this.ams.onMediaPlaying();
                return;
            }
            return;
        }
        if (i == 5) {
            AbstractC13996a abstractC13996a6 = this.ams;
            if (abstractC13996a6 != null) {
                abstractC13996a6.onMediaPlayPaused();
                return;
            }
            return;
        }
        if (i != 6) {
            if (i == 7 && (abstractC13996a = this.ams) != null) {
                abstractC13996a.onVideoPlayBufferingPaused();
                return;
            }
            return;
        }
        AbstractC13996a abstractC13996a7 = this.ams;
        if (abstractC13996a7 != null) {
            abstractC13996a7.onVideoPlayBufferingPlaying();
        }
    }

    public AdTemplate getAdTemplate() {
        return this.mAdTemplate;
    }

    /* JADX INFO: renamed from: fJ */
    private void m64796fJ() {
        ViewGroup viewGroup = this.amo;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: bp */
    public final void m64799bp(String str) {
        TextView textView = (TextView) findViewById(C14385R.id.ksad_app_download);
        if (textView == null) {
            return;
        }
        textView.setText(str);
    }

    /* JADX INFO: renamed from: fI */
    public void mo64800fI() {
        try {
            if (C15132a.m68802aL(this.mAdInfo)) {
                LinearLayout linearLayout = (LinearLayout) findViewById(C14385R.id.ksad_video_complete_app_container);
                this.f59400ED = (ImageView) findViewById(C14385R.id.ksad_video_complete_app_icon);
                this.f59401EE = (TextView) findViewById(C14385R.id.ksad_app_name);
                this.amp = (TextView) findViewById(C14385R.id.ksad_app_download);
                KSImageLoader.loadAppIcon(this.f59400ED, C15136e.m69173eT(this.mAdTemplate), this.mAdTemplate, 12);
                this.f59401EE.setText(C15132a.m68945cs(this.mAdInfo));
                this.amp.setText(C15132a.m68801aK(this.mAdInfo));
                this.amo = linearLayout;
                this.f59400ED.setOnClickListener(this);
                this.f59401EE.setOnClickListener(this);
                this.amp.setOnClickListener(this);
                C13609d c13609d = new C13609d(this.mAdTemplate);
                this.mApkDownloadHelper = c13609d;
                c13609d.m63299b(this.amu);
            } else {
                LinearLayout linearLayout2 = (LinearLayout) findViewById(C14385R.id.ksad_video_complete_h5_container);
                TextView textView = (TextView) findViewById(C14385R.id.ksad_h5_open);
                this.amp = textView;
                textView.setText(C15132a.m68801aK(this.mAdInfo));
                this.amp.setOnClickListener(this);
                this.amo = linearLayout2;
            }
            this.amo.setOnClickListener(this);
            this.amo.setVisibility(0);
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
    }

    /* JADX INFO: renamed from: xe */
    public final void m64803xe() {
        this.aml.setVisibility(0);
    }

    /* JADX INFO: renamed from: xf */
    public final void m64804xf() {
        this.aml.setVisibility(8);
    }

    @Override // com.kwad.sdk.core.video.videoview.AbstractC15176b
    @UiThread
    public final void reset() {
        m69327xr();
        this.f59402qA.setProgress(0);
        this.f59402qA.setSecondaryProgress(0);
        m64797xh();
        this.aml.setVisibility(8);
        this.amm.setVisibility(8);
        this.f59402qA.setVisibility(8);
        this.amn.setVisibility(8);
        this.ami.setVisibility(8);
        this.mAdTemplate.mVideoPlayerStatus.setVideoPlayerBehavior(1);
        m64796fJ();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f59404qf) {
            this.amb = true;
            this.amc = true;
            startPlay();
        } else {
            if (view == this.f59400ED) {
                m64795bY(1);
                return;
            }
            if (view == this.f59401EE) {
                m64795bY(2);
            } else if (view == this.amp) {
                m64795bY(3);
            } else {
                m64795bY(4);
            }
        }
    }

    /* JADX INFO: renamed from: xg */
    public final void m64805xg() {
        this.ami.setVisibility(0);
        this.amn.setVisibility(0);
        this.mAdTemplate.mVideoPlayerStatus.setVideoPlayerBehavior(2);
    }

    /* JADX INFO: renamed from: xh */
    private void m64797xh() {
        this.ami.setVisibility(8);
    }

    private void setTopBottomVisible(boolean z) {
        if (this.amk) {
            return;
        }
        this.f59402qA.setVisibility(z ? 0 : 8);
        this.amj = z;
    }

    /* JADX INFO: renamed from: be */
    public final void m64798be(boolean z) {
        if (this.amk) {
            return;
        }
        if (z) {
            if (this.amj) {
                this.f59402qA.setVisibility(0);
                return;
            }
            return;
        }
        this.f59402qA.setVisibility(8);
    }

    public void startPlay() {
        if (this.aZI.isIdle()) {
            AbstractC13996a abstractC13996a = this.ams;
            if (abstractC13996a != null) {
                abstractC13996a.onStart();
            }
            if (!C15562aq.isNetworkConnected(this.mContext)) {
                m64803xe();
                return;
            }
            m64804xf();
            if (this.amd) {
                m64806xi();
                this.aZI.start();
                return;
            }
            if (this.amc && C15562aq.isWifiConnected(this.mContext)) {
                m64806xi();
                this.aZI.start();
                return;
            } else if (this.amc && (this.f59403qP || this.amb)) {
                m64806xi();
                this.aZI.start();
                return;
            } else {
                m64805xg();
                return;
            }
        }
        if (this.aZI.isPaused() || this.aZI.mo69322OO()) {
            m64806xi();
            this.aZI.restart();
        }
    }

    /* JADX INFO: renamed from: xi */
    public final void m64806xi() {
        this.aZI.setKsPlayLogParam(C14530a.m67005cm(this.mAdTemplate));
    }

    /* JADX INFO: renamed from: xj */
    public void mo64807xj() {
        this.aZI.pause();
    }

    public void release() {
        this.aZI.release();
        AbstractC13996a abstractC13996a = this.ams;
        if (abstractC13996a != null) {
            abstractC13996a.onRelease();
        }
    }

    @Override // com.kwad.sdk.core.video.videoview.AbstractC15176b
    /* JADX INFO: renamed from: xk */
    public final void mo64808xk() {
        long currentPosition = this.aZI.getCurrentPosition();
        long duration = this.aZI.getDuration();
        this.f59402qA.setSecondaryProgress(this.aZI.getBufferPercentage());
        this.mAdTemplate.setmCurPlayTime(currentPosition);
        this.f59402qA.setProgress((int) ((currentPosition * 100.0f) / duration));
        c cVar = this.amq;
        if (cVar != null) {
            cVar.mo59086d(currentPosition);
        }
    }

    public void setVideoPlayCallback(c cVar) {
        this.amq = cVar;
    }

    public void setAdClickListener(a aVar) {
        this.amr = aVar;
    }

    public void setDataFlowAutoStart(boolean z) {
        this.f59403qP = z;
    }

    public void setDataAutoStart(boolean z) {
        this.amc = z;
    }

    /* JADX INFO: renamed from: xl */
    public final void m64809xl() {
        this.amk = true;
        this.f59402qA.setVisibility(8);
    }

    /* JADX INFO: renamed from: bY */
    private void m64795bY(int i) {
        try {
            a aVar = this.amr;
            if (aVar != null) {
                aVar.mo59670a(i, this.amh.getTouchCoords());
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
