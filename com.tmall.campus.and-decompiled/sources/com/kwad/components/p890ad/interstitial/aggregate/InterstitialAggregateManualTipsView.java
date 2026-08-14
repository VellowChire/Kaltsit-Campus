package com.kwad.components.p890ad.interstitial.aggregate;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.kwad.components.p890ad.interstitial.p929h.C13206c;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: loaded from: classes5.dex */
public class InterstitialAggregateManualTipsView extends LinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: lF */
    private TransViewPager f55844lF;

    /* JADX INFO: renamed from: lL */
    private int f55845lL;

    /* JADX INFO: renamed from: lR */
    private ImageView f55846lR;

    /* JADX INFO: renamed from: lS */
    private ImageView f55847lS;

    /* JADX INFO: renamed from: lT */
    private ImageView f55848lT;

    /* JADX INFO: renamed from: lU */
    private int f55849lU;

    /* JADX INFO: renamed from: lV */
    private final ViewPager.OnPageChangeListener f55850lV;
    private AdTemplate mAdTemplate;
    private final Context mContext;

    public InterstitialAggregateManualTipsView(Context context) {
        this(context, null);
    }

    public InterstitialAggregateManualTipsView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public InterstitialAggregateManualTipsView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f55850lV = new ViewPager.SimpleOnPageChangeListener() { // from class: com.kwad.components.ad.interstitial.aggregate.InterstitialAggregateManualTipsView.1
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i2) {
                InterstitialAggregateManualTipsView.this.f55849lU = i2;
                if (InterstitialAggregateManualTipsView.this.f55849lU == InterstitialAggregateManualTipsView.this.f55845lL - 1) {
                    InterstitialAggregateManualTipsView.this.f55846lR.setAlpha(0.5f);
                    InterstitialAggregateManualTipsView.this.f55847lS.setAlpha(0.5f);
                } else {
                    InterstitialAggregateManualTipsView.this.f55846lR.setAlpha(1.0f);
                    InterstitialAggregateManualTipsView.this.f55847lS.setAlpha(1.0f);
                }
            }
        };
        this.mContext = context;
        initView();
    }

    private void initView() {
        C15668m.inflate(this.mContext, C14385R.layout.ksad_interstitial_aggregate_manual_tips, this);
        this.f55846lR = (ImageView) findViewById(C14385R.id.ksad_interstitial_aggregate_cut);
        this.f55847lS = (ImageView) findViewById(C14385R.id.ksad_interstitial_aggregate_refresh);
        ImageView imageView = (ImageView) findViewById(C14385R.id.ksad_interstitial_aggregate_convert);
        this.f55848lT = imageView;
        C14445a.m66637a(this, this.f55846lR, this.f55847lS, imageView);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C13206c c13206cM60158U;
        if (view.equals(this.f55846lR)) {
            m60156dK();
            C14552c.m67200t(this.mAdTemplate, 162);
        } else if (view.equals(this.f55847lS)) {
            m60156dK();
            C14552c.m67200t(this.mAdTemplate, 36);
        } else {
            if (!view.equals(this.f55848lT) || (c13206cM60158U = this.f55844lF.m60158U(this.f55849lU)) == null) {
                return;
            }
            c13206cM60158U.m60457fj();
        }
    }

    /* JADX INFO: renamed from: dK */
    private void m60156dK() {
        int i = this.f55849lU;
        if (i < this.f55845lL - 1) {
            this.f55844lF.setCurrentItem(i + 1, true);
        }
    }
}
