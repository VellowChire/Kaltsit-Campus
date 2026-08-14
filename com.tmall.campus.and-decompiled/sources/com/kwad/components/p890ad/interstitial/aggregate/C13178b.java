package com.kwad.components.p890ad.interstitial.aggregate;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.kwad.components.core.widget.p1048a.C14205c;
import com.kwad.components.p890ad.interstitial.AlertDialogC13186d;
import com.kwad.components.p890ad.interstitial.aggregate.C13177a;
import com.kwad.components.p890ad.interstitial.aggregate.ViewPagerIndicator;
import com.kwad.components.p890ad.interstitial.p929h.AbstractC13204a;
import com.kwad.components.p890ad.interstitial.p929h.C13206c;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.p1120j.C15068d;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.model.AdGlobalConfigInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15564as;
import com.kwad.sdk.wrapper.C15668m;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.aggregate.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13178b extends AbstractC13204a {

    /* JADX INFO: renamed from: fF */
    private final InterfaceC15067c f55883fF;

    /* JADX INFO: renamed from: fx */
    private C14205c f55884fx;

    /* JADX INFO: renamed from: lF */
    private TransViewPager f55885lF;

    /* JADX INFO: renamed from: lG */
    private C13177a f55886lG;

    /* JADX INFO: renamed from: lH */
    private ViewPagerIndicator f55887lH;

    /* JADX INFO: renamed from: lI */
    private ValueAnimator f55888lI;

    /* JADX INFO: renamed from: lJ */
    private boolean f55889lJ;

    /* JADX INFO: renamed from: lK */
    private int f55890lK;

    /* JADX INFO: renamed from: lL */
    private int f55891lL;

    /* JADX INFO: renamed from: lM */
    private boolean f55892lM;

    /* JADX INFO: renamed from: lN */
    private final ViewPager.OnPageChangeListener f55893lN;

    /* JADX INFO: renamed from: ls */
    protected KsInterstitialAd.AdInteractionListener f55894ls;

    @NonNull
    protected AdResultData mAdResultData;
    private final List<AdTemplate> mAdTemplateList;
    private final View mRootView;

    @Override // com.kwad.components.p890ad.interstitial.p929h.AbstractC13204a
    /* JADX INFO: renamed from: dH */
    public final void mo60195dH() {
    }

    @Override // com.kwad.components.p890ad.interstitial.p929h.AbstractC13204a
    /* JADX INFO: renamed from: dI */
    public final void mo60196dI() {
    }

    public C13178b(@NonNull Context context) {
        this(context, null);
    }

    private C13178b(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, null);
        this.mAdTemplateList = new ArrayList();
        this.f55890lK = 10;
        this.f55891lL = 0;
        this.f55883fF = new C15068d() { // from class: com.kwad.components.ad.interstitial.aggregate.b.8
            @Override // com.kwad.sdk.core.p1120j.C15068d, com.kwad.sdk.core.p1120j.InterfaceC15067c
            /* JADX INFO: renamed from: bz */
            public final void mo59300bz() {
                super.mo59300bz();
                if (C13178b.this.f55889lJ) {
                    if (C13178b.this.f55887lH != null) {
                        C13178b.this.f55887lH.m60172dN();
                    }
                    if (C13178b.this.f55888lI != null) {
                        C13178b.this.f55888lI.resume();
                    }
                    C13178b.this.f55889lJ = false;
                }
            }

            @Override // com.kwad.sdk.core.p1120j.C15068d, com.kwad.sdk.core.p1120j.InterfaceC15067c
            /* JADX INFO: renamed from: bA */
            public final void mo59299bA() {
                super.mo59299bA();
                if (C13178b.this.f55889lJ) {
                    return;
                }
                if (C13178b.this.f55887lH != null) {
                    C13178b.this.f55887lH.m60171dM();
                }
                if (C13178b.this.f55888lI != null) {
                    C13178b.this.f55888lI.pause();
                }
                C13178b.this.f55889lJ = true;
            }
        };
        this.f55893lN = new ViewPager.SimpleOnPageChangeListener() { // from class: com.kwad.components.ad.interstitial.aggregate.b.9

            /* JADX INFO: renamed from: lQ */
            private int f55907lQ = 0;

            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                C13206c c13206cM60158U = C13178b.this.f55885lF.m60158U(i);
                if (c13206cM60158U != null) {
                    c13206cM60158U.m60455fh();
                }
                if (this.f55907lQ != i) {
                    C14552c.m67126a((AdTemplate) C13178b.this.mAdTemplateList.get(this.f55907lQ), -1L, (JSONObject) null);
                    C13206c c13206cM60158U2 = C13178b.this.f55885lF.m60158U(this.f55907lQ);
                    if (c13206cM60158U2 != null) {
                        c13206cM60158U2.m60456fi();
                    }
                }
                this.f55907lQ = i;
            }
        };
        this.mContext = context;
        this.mRootView = C15668m.inflate(context, C14385R.layout.ksad_interstitial_multi_ad, this);
        initView();
    }

    private void initView() {
        this.f55885lF = (TransViewPager) this.mRootView.findViewById(C14385R.id.ksad_multi_ad_container);
        this.f55887lH = (ViewPagerIndicator) this.mRootView.findViewById(C14385R.id.ksad_multi_ad_indicator);
        this.f55884fx = new C14205c(this.mRootView, 100);
    }

    @Override // com.kwad.components.p890ad.interstitial.p929h.AbstractC13204a
    /* JADX INFO: renamed from: a */
    public final void mo60193a(@NonNull AdResultData adResultData, AlertDialogC13186d alertDialogC13186d, @NonNull KsAdVideoPlayConfig ksAdVideoPlayConfig, KsInterstitialAd.AdInteractionListener adInteractionListener, int i) {
        this.mAdResultData = adResultData;
        this.f55890lK = m60192g(adResultData);
        this.mAdTemplateList.clear();
        this.mAdTemplateList.addAll(this.mAdResultData.getAdTemplateList());
        this.f55891lL = this.mAdTemplateList.size();
        this.f55894ls = adInteractionListener;
        C13177a c13177a = new C13177a(this.mAdResultData, alertDialogC13186d, ksAdVideoPlayConfig, adInteractionListener);
        this.f55886lG = c13177a;
        c13177a.m60177a(new C13177a.b() { // from class: com.kwad.components.ad.interstitial.aggregate.b.1
            @Override // com.kwad.components.p890ad.interstitial.aggregate.C13177a.b
            /* JADX INFO: renamed from: a */
            public final void mo60181a(C13206c c13206c, int i2) {
                C13178b.this.f55885lF.m60159a(i2, c13206c);
            }
        });
        this.f55886lG.m60176a(new C13177a.a() { // from class: com.kwad.components.ad.interstitial.aggregate.b.2
            @Override // com.kwad.components.p890ad.interstitial.aggregate.C13177a.a
            /* JADX INFO: renamed from: dG */
            public final void mo60180dG() {
                if (C13178b.this.f55888lI != null) {
                    C13178b.this.f55888lI.cancel();
                }
                C13178b.this.f55887lH.setPlayProgressListener(null);
                C13178b.this.f55887lH.setVisibility(8);
            }
        });
        this.f55885lF.setAdapter(this.f55886lG);
        this.f55885lF.setScrollable(false);
        this.f55885lF.setOffscreenPageLimit(this.mAdTemplateList.size() - 1);
        this.f55885lF.addOnPageChangeListener(this.f55893lN);
        this.f55886lG.m60178d(this.mAdTemplateList);
        this.f55886lG.notifyDataSetChanged();
        this.f55884fx.mo65466a(this.f55883fF);
        this.f55884fx.m65462Aa();
        if (this.f55887lH == null) {
            return;
        }
        m60189dJ();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f55887lH.getLayoutParams();
        if (marginLayoutParams != null) {
            boolean zM71004VM = C15564as.m71004VM();
            this.f55892lM = zM71004VM;
            marginLayoutParams.bottomMargin = C14445a.m66635a(this.mContext, zM71004VM ? 12.0f : 6.0f);
            this.f55887lH.setLayoutParams(marginLayoutParams);
        }
        this.f55887lH.setAdShowTime(this.f55890lK);
        this.f55887lH.setVisibility(0);
        this.f55887lH.setViewPager(this.f55885lF);
    }

    @Override // com.kwad.components.p890ad.interstitial.p929h.AbstractC13204a
    /* JADX INFO: renamed from: a */
    public final void mo60194a(@NonNull AdResultData adResultData, AlertDialogC13186d alertDialogC13186d, @NonNull KsAdVideoPlayConfig ksAdVideoPlayConfig, KsInterstitialAd.AdInteractionListener adInteractionListener, int i, boolean z) {
        this.mAdResultData = adResultData;
        this.f55890lK = m60192g(adResultData);
        this.mAdTemplateList.clear();
        this.mAdTemplateList.addAll(this.mAdResultData.getAdTemplateList());
        this.f55891lL = this.mAdTemplateList.size();
        this.f55894ls = adInteractionListener;
        C13177a c13177a = new C13177a(this.mAdResultData, alertDialogC13186d, ksAdVideoPlayConfig, adInteractionListener, z);
        this.f55886lG = c13177a;
        c13177a.m60177a(new C13177a.b() { // from class: com.kwad.components.ad.interstitial.aggregate.b.3
            @Override // com.kwad.components.p890ad.interstitial.aggregate.C13177a.b
            /* JADX INFO: renamed from: a */
            public final void mo60181a(C13206c c13206c, int i2) {
                C13178b.this.f55885lF.m60159a(i2, c13206c);
            }
        });
        this.f55886lG.m60176a(new C13177a.a() { // from class: com.kwad.components.ad.interstitial.aggregate.b.4
            @Override // com.kwad.components.p890ad.interstitial.aggregate.C13177a.a
            /* JADX INFO: renamed from: dG */
            public final void mo60180dG() {
                if (C13178b.this.f55888lI != null) {
                    C13178b.this.f55888lI.cancel();
                }
                C13178b.this.f55887lH.setPlayProgressListener(null);
                C13178b.this.f55887lH.setVisibility(8);
            }
        });
        this.f55885lF.setAdapter(this.f55886lG);
        this.f55885lF.setScrollable(false);
        this.f55885lF.setOffscreenPageLimit(this.mAdTemplateList.size() - 1);
        this.f55885lF.addOnPageChangeListener(this.f55893lN);
        this.f55886lG.m60178d(this.mAdTemplateList);
        this.f55886lG.notifyDataSetChanged();
        this.f55884fx.mo65466a(this.f55883fF);
        this.f55884fx.m65462Aa();
        if (this.f55887lH == null) {
            return;
        }
        m60189dJ();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f55887lH.getLayoutParams();
        if (marginLayoutParams != null) {
            boolean zM71004VM = C15564as.m71004VM();
            this.f55892lM = zM71004VM;
            marginLayoutParams.bottomMargin = C14445a.m66635a(this.mContext, zM71004VM ? 12.0f : 6.0f);
            this.f55887lH.setLayoutParams(marginLayoutParams);
        }
        this.f55887lH.setAdShowTime(this.f55890lK);
        this.f55887lH.setVisibility(0);
        this.f55887lH.setViewPager(this.f55885lF);
    }

    @Override // com.kwad.components.p890ad.interstitial.p929h.AbstractC13204a
    public final void setAdInteractionListener(KsInterstitialAd.AdInteractionListener adInteractionListener) {
        this.f55894ls = adInteractionListener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f55884fx.mo65467b(this.f55883fF);
        this.f55884fx.m65463Ab();
        this.mAdTemplateList.clear();
        this.f55885lF.clearOnPageChangeListeners();
    }

    /* JADX INFO: renamed from: dJ */
    private void m60189dJ() {
        this.f55887lH.setPlayProgressListener(new ViewPagerIndicator.InterfaceC13176a() { // from class: com.kwad.components.ad.interstitial.aggregate.b.5
            @Override // com.kwad.components.p890ad.interstitial.aggregate.ViewPagerIndicator.InterfaceC13176a
            /* JADX INFO: renamed from: T */
            public final void mo60173T(int i) {
                C13178b.this.m60182S(i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public void m60182S(final int i) {
        final int width = getWidth();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, width);
        this.f55888lI = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(800L);
        this.f55888lI.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.interstitial.aggregate.b.6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (i < C13178b.this.f55891lL - 1) {
                    int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    C13178b.this.f55885lF.scrollTo((i * width) + iIntValue, 0);
                    C13178b.this.f55885lF.onPageScrolled(i + 1, iIntValue / width, 0);
                }
            }
        });
        this.f55888lI.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.interstitial.aggregate.b.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (i < C13178b.this.f55891lL - 1) {
                    C13178b.this.f55885lF.setCurrentItem(i + 1);
                }
            }
        });
        this.f55888lI.start();
    }

    /* JADX INFO: renamed from: g */
    private static int m60192g(AdResultData adResultData) {
        AdGlobalConfigInfo.CycleAggregationInfo cycleAggregationInfoM69147t;
        if (adResultData == null || (cycleAggregationInfoM69147t = C15134c.m69147t(adResultData)) == null) {
            return 10;
        }
        return cycleAggregationInfoM69147t.cycleAggregationInterval;
    }
}
