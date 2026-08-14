package com.kwad.components.p890ad.feed.widget;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.model.FeedType;
import com.kwad.components.p890ad.feed.C13112f;
import com.kwad.components.p890ad.widget.DownloadProgressView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15135d;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.widget.GestureDetectorOnGestureListenerC15649h;
import com.kwad.sdk.widget.InterfaceC15645d;
import com.kwad.sdk.widget.RatioFrameLayout;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.feed.widget.b */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractViewOnClickListenerC13117b extends AbstractC13116a implements View.OnClickListener, InterfaceC15645d {

    /* JADX INFO: renamed from: ev */
    protected TextView f55439ev;

    /* JADX INFO: renamed from: gQ */
    protected ImageView f55440gQ;

    /* JADX INFO: renamed from: gX */
    protected TextView f55441gX;

    /* JADX INFO: renamed from: hW */
    protected TextView f55442hW;

    /* JADX INFO: renamed from: hX */
    protected ImageView f55443hX;

    /* JADX INFO: renamed from: hY */
    protected ImageView f55444hY;

    /* JADX INFO: renamed from: hZ */
    protected RatioFrameLayout f55445hZ;

    /* JADX INFO: renamed from: ia */
    protected TextView f55446ia;

    /* JADX INFO: renamed from: ib */
    protected TextView f55447ib;

    /* JADX INFO: renamed from: ic */
    protected View f55448ic;

    /* JADX INFO: renamed from: ie */
    protected DownloadProgressView f55449ie;

    /* JADX INFO: renamed from: if */
    protected boolean f55450if;

    /* JADX INFO: renamed from: ig */
    protected int f55451ig;
    protected C13609d mApkDownloadHelper;
    protected KsLogoView mLogoView;

    public int getDefaultClickArea() {
        return 2;
    }

    public AbstractViewOnClickListenerC13117b(@NonNull Context context) {
        super(context);
        this.f55450if = true;
        this.f55451ig = 8;
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    /* JADX INFO: renamed from: bC */
    public void mo59625bC() {
        this.f55442hW = (TextView) findViewById(C14385R.id.ksad_ad_desc);
        RatioFrameLayout ratioFrameLayout = (RatioFrameLayout) findViewById(C14385R.id.ksad_image_container);
        this.f55445hZ = ratioFrameLayout;
        ratioFrameLayout.setRatio(0.5600000023841858d);
        this.f55443hX = (ImageView) findViewById(C14385R.id.ksad_ad_image);
        this.f55444hY = (ImageView) findViewById(C14385R.id.ksad_ad_dislike);
        this.mLogoView = (KsLogoView) findViewById(C14385R.id.ksad_ad_dislike_logo);
        this.f55449ie = (DownloadProgressView) findViewById(C14385R.id.ksad_app_download_btn);
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    /* JADX INFO: renamed from: d */
    public final void mo59628d(@NonNull AdResultData adResultData) {
        super.mo59628d(adResultData);
        this.f55442hW.setText(C13112f.m59579p(this.mAdTemplate));
        this.mLogoView.m65454bl(this.mAdTemplate);
        mo59626cr();
        if (C15132a.m68802aL(this.mAdInfo)) {
            findViewById(C14385R.id.ksad_ad_download_container).setVisibility(0);
            findViewById(C14385R.id.ksad_ad_h5_container).setVisibility(8);
            m59622ct();
            m59624cv();
        } else {
            findViewById(C14385R.id.ksad_ad_h5_container).setVisibility(0);
            findViewById(C14385R.id.ksad_ad_download_container).setVisibility(8);
            if (m59623cu()) {
                m59622ct();
            }
            m59621cs();
        }
        C14445a.m66637a(this, this.f55442hW, this.f55443hX, this.f55444hY);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55442hW, this);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55443hX, this);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55444hY, this);
        setOnClickListener(this);
    }

    /* JADX INFO: renamed from: cr */
    public void mo59626cr() {
        this.f55443hX.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.feed.widget.b.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                AdInfo adInfoM69168eO = C15136e.m69168eO(AbstractViewOnClickListenerC13117b.this.mAdTemplate);
                if (C15132a.m68871ba(adInfoM69168eO).height > C15132a.m68871ba(adInfoM69168eO).width) {
                    ViewGroup.LayoutParams layoutParams = AbstractViewOnClickListenerC13117b.this.f55445hZ.getLayoutParams();
                    layoutParams.width = AbstractViewOnClickListenerC13117b.this.getWidth() / 2;
                    AbstractViewOnClickListenerC13117b.this.f55445hZ.setRatio(1.7857142686843872d);
                    AbstractViewOnClickListenerC13117b.this.f55445hZ.setLayoutParams(layoutParams);
                }
                List<String> listM68877bg = C15132a.m68877bg(AbstractViewOnClickListenerC13117b.this.mAdInfo);
                if (listM68877bg.size() > 0) {
                    AbstractViewOnClickListenerC13117b.this.f55432hP = SystemClock.elapsedRealtime();
                    KSImageLoader.loadFeeImage(AbstractViewOnClickListenerC13117b.this.f55443hX, listM68877bg.get(0), AbstractViewOnClickListenerC13117b.this.mAdTemplate, AbstractViewOnClickListenerC13117b.this.f55437hU);
                    return;
                }
                C14994c.m68249e("BaseFeedTextImageView", "getImageUrlList size less than one");
            }
        });
    }

    /* JADX INFO: renamed from: cs */
    private void m59621cs() {
        this.f55447ib = (TextView) findViewById(C14385R.id.ksad_h5_desc);
        this.f55441gX = (TextView) findViewById(C14385R.id.ksad_h5_open_btn);
        this.f55448ic = findViewById(C14385R.id.ksad_h5_open_cover);
        this.f55447ib.setText(C13112f.m59579p(this.mAdTemplate));
        this.f55441gX.setText(C15132a.m68801aK(this.mAdInfo));
        this.f55448ic.setOnClickListener(this);
        this.f55447ib.setOnClickListener(this);
        this.f55441gX.setOnClickListener(this);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55448ic, this);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55447ib, this);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55441gX, this);
    }

    /* JADX INFO: renamed from: ct */
    private void m59622ct() {
        this.f55440gQ = (ImageView) findViewById(C14385R.id.ksad_app_icon);
        this.f55439ev = (TextView) findViewById(C14385R.id.ksad_app_title);
        TextView textView = (TextView) findViewById(C14385R.id.ksad_app_desc);
        this.f55446ia = textView;
        C14445a.m66637a(this, this.f55440gQ, this.f55439ev, textView);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55440gQ, this);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55439ev, this);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55446ia, this);
        if (m59623cu()) {
            this.f55439ev.setText(C15132a.m68945cs(this.mAdInfo));
        } else {
            this.f55439ev.setText(C15132a.m68792aB(this.mAdInfo));
        }
        this.f55440gQ.setImageResource(C14385R.drawable.ksad_default_app_icon);
        KSImageLoader.loadAppIcon(this.f55440gQ, C15132a.m68948cv(this.mAdInfo), this.mAdTemplate, this.f55451ig);
        this.f55446ia.setText(C13112f.m59579p(this.mAdTemplate));
        if (this.f55450if) {
            m59615cq();
        }
    }

    /* JADX INFO: renamed from: cu */
    private boolean m59623cu() {
        if (FeedType.isNewVerticalType(C15136e.m69189fj(this.mAdTemplate))) {
            return C15136e.m69190fk(this.mAdTemplate) == FeedType.FeedDefaultType.FEED_VERTICAL_NOVEL_DEFAULT.getDefaultType() || C15136e.m69190fk(this.mAdTemplate) == FeedType.FeedDefaultType.FEED_VERTICAL_BISERIAL_DEFAULT.getDefaultType();
        }
        return false;
    }

    /* JADX INFO: renamed from: cv */
    private void m59624cv() {
        this.f55449ie.m62935aA(this.mAdTemplate);
        this.f55449ie.setOnClickListener(this);
        C13609d c13609d = new C13609d(this.mAdTemplate, null, this.f55449ie.getAppDownloadListener());
        this.mApkDownloadHelper = c13609d;
        c13609d.m63304d(this.f55449ie.getAppDownloadListener());
        this.mApkDownloadHelper.setOnShowListener(this);
        this.mApkDownloadHelper.setOnDismissListener(this);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55449ie, this);
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    /* JADX INFO: renamed from: cw */
    public final void mo59627cw() {
        super.mo59627cw();
        C13609d c13609d = this.mApkDownloadHelper;
        if (c13609d != null) {
            c13609d.m63302c(this.f55449ie.getAppDownloadListener());
        }
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b, com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: ae */
    public final void mo59080ae() {
        DownloadProgressView downloadProgressView;
        super.mo59080ae();
        C13609d c13609d = this.mApkDownloadHelper;
        if (c13609d == null || (downloadProgressView = this.f55449ie) == null) {
            return;
        }
        c13609d.m63299b(downloadProgressView.getAppDownloadListener());
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59076a(View view) {
        onClick(view);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59077a(View view, float f, float f2, float f3, float f4) {
        if (C15135d.m69152eD(this.mAdTemplate)) {
            m59619b(view, 153);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        if (view == this.f55442hW) {
            i = 25;
        } else if (view == this.f55443hX) {
            i = 100;
        } else if (view == this.f55449ie || view == this.f55441gX || view == this.f55448ic) {
            i = 1;
        } else if (view == this.f55440gQ) {
            i = 13;
        } else if (view == this.f55439ev) {
            i = 14;
        } else {
            i = (view == this.f55446ia || view == this.f55447ib) ? 101 : 35;
        }
        m59619b(view, i);
    }

    /* JADX INFO: renamed from: b */
    private void m59619b(View view, final int i) {
        if (view == this.f55444hY) {
            m65478zO();
        } else {
            m59614cp();
            C13606a.m63178a(new C13606a.a(getContext()).m63206aJ(this.mAdTemplate).m63208aL(5).m63209aM(i).m63229b(this.mApkDownloadHelper).m63210aN((view == this.f55449ie || view == this.f55441gX || view == this.f55448ic) ? 1 : getDefaultClickArea()).m63221as(view == this.f55449ie).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.feed.widget.b.2
                @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                public final void onAdClicked() {
                    AbstractViewOnClickListenerC13117b.this.m65474bY(i);
                }
            }));
        }
    }

    public void setmIsShowComplianceView(boolean z) {
        this.f55450if = z;
    }

    public void setRadiusDp(int i) {
        this.f55451ig = i;
    }
}
