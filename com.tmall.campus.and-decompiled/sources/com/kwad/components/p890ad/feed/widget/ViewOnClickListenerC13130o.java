package com.kwad.components.p890ad.feed.widget;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.p890ad.feed.C13112f;
import com.kwad.components.p890ad.widget.DownloadProgressView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.page.widget.RoundAngleImageView;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15135d;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.widget.GestureDetectorOnGestureListenerC15649h;
import com.kwad.sdk.widget.InterfaceC15645d;
import com.kwad.sdk.widget.RatioFrameLayout;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.feed.widget.o */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13130o extends AbstractC13116a implements View.OnClickListener, InterfaceC15645d {

    /* JADX INFO: renamed from: hW */
    private TextView f55535hW;

    /* JADX INFO: renamed from: hY */
    private ImageView f55536hY;

    /* JADX INFO: renamed from: iQ */
    private RoundAngleImageView f55537iQ;

    /* JADX INFO: renamed from: ie */
    private DownloadProgressView f55538ie;
    private C13609d mApkDownloadHelper;
    private KsLogoView mLogoView;

    public ViewOnClickListenerC13130o(@NonNull Context context) {
        super(context);
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    /* JADX INFO: renamed from: bC */
    public final void mo59625bC() {
        this.f55535hW = (TextView) findViewById(C14385R.id.ksad_ad_desc);
        ((RatioFrameLayout) findViewById(C14385R.id.ksad_image_container)).setRatio(0.6600000262260437d);
        RoundAngleImageView roundAngleImageView = (RoundAngleImageView) findViewById(C14385R.id.ksad_ad_image);
        this.f55537iQ = roundAngleImageView;
        roundAngleImageView.setRadius(C14445a.m66635a(getContext(), 3.0f));
        this.f55536hY = (ImageView) findViewById(C14385R.id.ksad_ad_dislike);
        this.f55538ie = (DownloadProgressView) findViewById(C14385R.id.ksad_app_download_btn);
        this.mLogoView = (KsLogoView) findViewById(C14385R.id.ksad_feed_logo);
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    public final int getLayoutId() {
        return C14385R.layout.ksad_feed_text_left_image;
    }

    /* JADX INFO: renamed from: ct */
    private void m59707ct() {
        this.mLogoView.m65454bl(this.mAdTemplate);
        this.f55538ie.m62935aA(this.mAdTemplate);
        C14445a.m66637a(this, this.f55535hW, this.f55537iQ, this.f55538ie);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55535hW, this);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55537iQ, this);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55538ie, this);
        if (C15132a.m68802aL(this.mAdInfo)) {
            C13609d c13609d = new C13609d(this.mAdTemplate, null, this.f55538ie.getAppDownloadListener());
            this.mApkDownloadHelper = c13609d;
            c13609d.m63304d(this.f55538ie.getAppDownloadListener());
            this.mApkDownloadHelper.setOnShowListener(this);
            this.mApkDownloadHelper.setOnDismissListener(this);
            m59615cq();
        }
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    /* JADX INFO: renamed from: d */
    public final void mo59628d(@NonNull AdResultData adResultData) {
        super.mo59628d(adResultData);
        this.f55535hW.setText(C13112f.m59579p(this.mAdTemplate));
        List<String> listM68877bg = C15132a.m68877bg(this.mAdInfo);
        if (listM68877bg.size() > 0) {
            this.f55432hP = SystemClock.elapsedRealtime();
            KSImageLoader.loadFeeImage(this.f55537iQ, listM68877bg.get(0), this.mAdTemplate, this.f55437hU);
        } else {
            C14994c.m68249e("FeedTextLeftImageView", "getImageUrlList size less than one");
        }
        m59707ct();
        this.f55536hY.setOnClickListener(this);
        setOnClickListener(this);
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    /* JADX INFO: renamed from: cw */
    public final void mo59627cw() {
        super.mo59627cw();
        C13609d c13609d = this.mApkDownloadHelper;
        if (c13609d != null) {
            c13609d.m63302c(this.f55538ie.getAppDownloadListener());
        }
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b, com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: ae */
    public final void mo59080ae() {
        DownloadProgressView downloadProgressView;
        super.mo59080ae();
        C13609d c13609d = this.mApkDownloadHelper;
        if (c13609d == null || (downloadProgressView = this.f55538ie) == null) {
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
            m59708d(view, 153);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        if (view == this.f55535hW) {
            i = 25;
        } else if (view == this.f55537iQ) {
            i = 100;
        } else {
            i = view == this.f55538ie ? 1 : 35;
        }
        m59708d(view, i);
    }

    /* JADX INFO: renamed from: d */
    private void m59708d(View view, final int i) {
        if (view == this.f55536hY) {
            m65478zO();
        } else {
            C13606a.m63178a(new C13606a.a(getContext()).m63208aL(5).m63209aM(i).m63206aJ(this.mAdTemplate).m63229b(this.mApkDownloadHelper).m63210aN(view == this.f55538ie ? 1 : 2).m63221as(view == this.f55538ie).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.feed.widget.o.1
                @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                public final void onAdClicked() {
                    ViewOnClickListenerC13130o.this.m65474bY(i);
                }
            }));
        }
    }
}
