package com.kwad.components.p890ad.draw.view.playcard;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1037t.C13981x;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15626n;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: loaded from: classes5.dex */
public class DrawCardH5 extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: gG */
    private ValueAnimator f55337gG;

    /* JADX INFO: renamed from: gI */
    private InterfaceC13097a f55338gI;

    /* JADX INFO: renamed from: gJ */
    private ImageView f55339gJ;

    /* JADX INFO: renamed from: gK */
    private TextView f55340gK;

    /* JADX INFO: renamed from: gL */
    private TextView f55341gL;
    private AdTemplate mAdTemplate;
    private Context mContext;
    private int mHeight;
    private KsLogoView mLogoView;

    /* JADX INFO: renamed from: com.kwad.components.ad.draw.view.playcard.DrawCardH5$a */
    public interface InterfaceC13097a {
        /* JADX INFO: renamed from: bg */
        void mo59340bg();

        /* JADX INFO: renamed from: bh */
        void mo59341bh();
    }

    public DrawCardH5(Context context) {
        super(context);
        m59511B(context);
    }

    public DrawCardH5(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m59511B(context);
    }

    public DrawCardH5(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m59511B(context);
    }

    /* JADX INFO: renamed from: B */
    private void m59511B(Context context) {
        this.mContext = context;
        C15668m.inflate(context, C14385R.layout.ksad_draw_card_h5, this);
        this.f55339gJ = (ImageView) findViewById(C14385R.id.ksad_card_close);
        this.f55340gK = (TextView) findViewById(C14385R.id.ksad_card_ad_desc);
        this.f55341gL = (TextView) findViewById(C14385R.id.ksad_card_h5_open_btn);
        this.mLogoView = (KsLogoView) findViewById(C14385R.id.ksad_draw_h5_logo);
    }

    /* JADX INFO: renamed from: a */
    public final void m59516a(@NonNull AdTemplate adTemplate, InterfaceC13097a interfaceC13097a) {
        this.mAdTemplate = adTemplate;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        this.f55338gI = interfaceC13097a;
        this.f55340gK.setText(C15132a.m68791aA(adInfoM69168eO));
        this.f55341gL.setText(C15132a.m68801aK(adInfoM69168eO));
        this.f55339gJ.setOnClickListener(this);
        this.f55341gL.setOnClickListener(this);
        this.mLogoView.m65454bl(adTemplate);
        setOnClickListener(this);
        this.f55340gK.measure(View.MeasureSpec.makeMeasureSpec((C15626n.getScreenWidth(this.mContext) - (C14445a.m66635a(this.mContext, 16.0f) * 2)) - (C14445a.m66635a(this.mContext, 10.0f) * 2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.mHeight = C14445a.m66635a(this.mContext, 100.0f) + this.f55340gK.getMeasuredHeight();
    }

    public final void release() {
        m59513br();
    }

    /* JADX INFO: renamed from: bZ */
    public final void m59517bZ() {
        m59515d(0, this.mHeight);
    }

    /* JADX INFO: renamed from: cb */
    private void m59514cb() {
        m59515d(this.mHeight, 0);
    }

    /* JADX INFO: renamed from: d */
    private void m59515d(int i, int i2) {
        m59513br();
        ValueAnimator valueAnimatorM64765b = C13981x.m64765b(this, i, i2);
        this.f55337gG = valueAnimatorM64765b;
        valueAnimatorM64765b.setInterpolator(new DecelerateInterpolator(2.0f));
        this.f55337gG.setDuration(300L);
        this.f55337gG.start();
    }

    /* JADX INFO: renamed from: br */
    private void m59513br() {
        ValueAnimator valueAnimator = this.f55337gG;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f55337gG.cancel();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f55339gJ) {
            m59514cb();
            InterfaceC13097a interfaceC13097a = this.f55338gI;
            if (interfaceC13097a != null) {
                interfaceC13097a.mo59340bg();
                return;
            }
            return;
        }
        C13606a.m63178a(new C13606a.a(getContext()).m63206aJ(this.mAdTemplate).m63210aN(view == this.f55341gL ? 1 : 2).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.draw.view.playcard.DrawCardH5.1
            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
            public final void onAdClicked() {
                if (DrawCardH5.this.f55338gI != null) {
                    DrawCardH5.this.f55338gI.mo59341bh();
                }
            }
        }));
    }
}
