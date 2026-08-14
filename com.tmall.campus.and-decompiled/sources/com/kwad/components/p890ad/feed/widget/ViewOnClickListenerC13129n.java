package com.kwad.components.p890ad.feed.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13610e;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.p890ad.feed.C13112f;
import com.kwad.components.p890ad.feed.FeedDownloadActivityProxy;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15135d;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.widget.GestureDetectorOnGestureListenerC15649h;
import com.kwad.sdk.widget.InterfaceC15645d;
import com.kwad.sdk.widget.RatioFrameLayout;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.feed.widget.n */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13129n extends AbstractC13116a implements View.OnClickListener, InterfaceC15645d {

    /* JADX INFO: renamed from: hW */
    private TextView f55532hW;

    /* JADX INFO: renamed from: hX */
    private ImageView f55533hX;

    /* JADX INFO: renamed from: hY */
    private ImageView f55534hY;
    private KsLogoView mLogoView;

    public ViewOnClickListenerC13129n(@NonNull Context context) {
        super(context);
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    /* JADX INFO: renamed from: bC */
    public final void mo59625bC() {
        ((RatioFrameLayout) findViewById(C14385R.id.ksad_container)).setRatio(0.5600000023841858d);
        this.f55532hW = (TextView) findViewById(C14385R.id.ksad_ad_desc);
        this.f55533hX = (ImageView) findViewById(C14385R.id.ksad_ad_image);
        this.f55534hY = (ImageView) findViewById(C14385R.id.ksad_ad_dislike);
        this.mLogoView = (KsLogoView) findViewById(C14385R.id.ksad_feed_logo);
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    public final int getLayoutId() {
        return C14385R.layout.ksad_feed_text_immerse_image;
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    /* JADX INFO: renamed from: d */
    public final void mo59628d(@NonNull AdResultData adResultData) {
        super.mo59628d(adResultData);
        this.f55532hW.setText(C13112f.m59579p(this.mAdTemplate));
        List<String> listM68877bg = C15132a.m68877bg(this.mAdInfo);
        this.mLogoView.m65454bl(this.mAdTemplate);
        if (listM68877bg.size() > 0) {
            KSImageLoader.loadFeeImage(this.f55533hX, listM68877bg.get(0), this.mAdTemplate);
        } else {
            C14994c.m68249e("FeedTextImmerseImageView", "getImageUrlList size less than one");
        }
        C14445a.m66637a(this, this.f55532hW, this.f55533hX, this.f55534hY);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55532hW, this);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55533hX, this);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55534hY, this);
        setOnClickListener(this);
        if (C15132a.m68802aL(this.mAdInfo)) {
            m59615cq();
        }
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
            m59705d(view, 153);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        if (view == this.f55532hW) {
            i = 25;
        } else {
            i = view == this.f55533hX ? 100 : 35;
        }
        m59705d(view, i);
    }

    /* JADX INFO: renamed from: d */
    private void m59705d(View view, int i) {
        if (view == this.f55534hY) {
            m65478zO();
            return;
        }
        if (C13610e.m63328a(new C13606a.a(getContext()).m63206aJ(this.mAdTemplate), 1) == 1) {
            m65474bY(i);
        } else if (C15132a.m68802aL(this.mAdInfo)) {
            m65474bY(i);
            FeedDownloadActivityProxy.launch(this.mContext, this.mAdTemplate, this.avs);
        } else {
            m65474bY(i);
            AdWebViewActivityProxy.launch(getContext(), this.mAdTemplate);
        }
    }
}
