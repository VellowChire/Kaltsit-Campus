package com.anythink.core.common.inner.p136ui.thirdparty;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.anythink.core.api.ATNativeAdInfo;
import com.anythink.core.api.ATNetworkConfirmInfo;
import com.anythink.core.api.BaseAd;
import com.anythink.core.common.inner.mixad.p134e.C4725c;
import com.anythink.core.common.inner.mixad.p135f.C4727b;
import com.anythink.core.common.inner.p124b.C4691b;
import com.anythink.core.common.inner.p127e.AbstractC4704d;
import com.anythink.core.common.inner.p127e.C4705e;
import com.anythink.core.common.inner.p136ui.BaseScreenATView;
import com.anythink.core.common.inner.p136ui.CloseImageView;
import com.anythink.core.common.p117d.InterfaceC4565o;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4841e;
import com.anythink.core.common.p202v.C5180ak;
import com.anythink.core.common.p202v.C5202p;

/* JADX INFO: loaded from: classes2.dex */
public class ThirdPartySelfRenderScreenATView extends BaseScreenATView implements InterfaceC4841e {

    /* JADX INFO: renamed from: K */
    private static final String f14516K = "ThirdPartySelfRenderScreenATView";

    /* JADX INFO: renamed from: L */
    private static final int f14517L = 0;

    /* JADX INFO: renamed from: M */
    private View f14518M;

    /* JADX INFO: renamed from: N */
    private View f14519N;

    /* JADX INFO: renamed from: O */
    private BaseAd f14520O;

    /* JADX INFO: renamed from: P */
    private ATNativeAdInfo.AdPrepareInfo f14521P;

    /* JADX INFO: renamed from: Q */
    private InterfaceC4838b f14522Q;

    /* JADX INFO: renamed from: R */
    private boolean f14523R;

    /* JADX INFO: renamed from: S */
    private boolean f14524S;

    /* JADX INFO: renamed from: T */
    private FrameLayout f14525T;

    @Override // com.anythink.core.common.inner.p136ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo11027a() {
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: a */
    public final boolean mo11073a(int i) {
        return false;
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: g */
    public final int mo11079g() {
        return 0;
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: q */
    public final void mo11089q() {
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m11331b(ThirdPartySelfRenderScreenATView thirdPartySelfRenderScreenATView) {
        thirdPartySelfRenderScreenATView.f14524S = true;
        return true;
    }

    public ThirdPartySelfRenderScreenATView(Context context) {
        super(context);
        this.f14523R = true;
        this.f14524S = false;
    }

    public ThirdPartySelfRenderScreenATView(Context context, C4682x c4682x, AbstractC4681w abstractC4681w, String str, int i, int i2, BaseAd baseAd, View view, ATNativeAdInfo.AdPrepareInfo adPrepareInfo) {
        super(context, c4682x, abstractC4681w, str, i, i2);
        this.f14523R = true;
        this.f14524S = false;
        this.f14525T = new FrameLayout(getContext());
        this.f14525T.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        if (adPrepareInfo != null) {
            this.f14521P = adPrepareInfo;
        } else {
            this.f14521P = new ATNativeAdInfo.AdPrepareInfo();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C5202p.m14640a(context, 32.0f), C5202p.m14640a(context, 8.0f));
            layoutParams.gravity = 85;
            this.f14521P.setChoiceViewLayoutParams(layoutParams);
        }
        if (c4682x != null) {
            AbstractC4683y abstractC4683y = c4682x.f13661t;
            if (abstractC4683y instanceof C4725c) {
                this.f14523R = ((C4725c) abstractC4683y).m11008ah();
            }
        }
        this.f14518M = view;
        this.f14520O = baseAd;
        C5180ak.m14359a(view);
        BaseAd baseAd2 = this.f14520O;
        ViewGroup customAdContainer = baseAd2 != null ? baseAd2.getCustomAdContainer() : null;
        try {
            if (this.f14518M.getLayoutParams() == null) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
                layoutParams2.gravity = 17;
                if (customAdContainer != null) {
                    C5180ak.m14359a((View) customAdContainer);
                    customAdContainer.addView(this.f14518M);
                    this.f14525T.addView(customAdContainer, layoutParams2);
                } else {
                    this.f14525T.addView(this.f14518M, layoutParams2);
                }
            } else {
                ViewGroup.LayoutParams layoutParams3 = this.f14518M.getLayoutParams();
                if (customAdContainer != null) {
                    C5180ak.m14359a((View) customAdContainer);
                    customAdContainer.addView(this.f14518M);
                    this.f14525T.addView(customAdContainer, layoutParams3);
                } else {
                    this.f14525T.addView(this.f14518M, layoutParams3);
                }
            }
            if (customAdContainer != null) {
                customAdContainer.setBackgroundColor(0);
            }
        } catch (Throwable th) {
            Log.e(f14516K, "addAdView() >>> failed: " + th.getMessage());
        }
        mo11088p();
        setBackgroundColor(0);
        addView(this.f14525T);
    }

    /* JADX INFO: renamed from: a */
    private void m11328a(Context context, C4682x c4682x, ATNativeAdInfo.AdPrepareInfo adPrepareInfo) {
        if (adPrepareInfo != null) {
            this.f14521P = adPrepareInfo;
        } else {
            this.f14521P = new ATNativeAdInfo.AdPrepareInfo();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C5202p.m14640a(context, 32.0f), C5202p.m14640a(context, 8.0f));
            layoutParams.gravity = 85;
            this.f14521P.setChoiceViewLayoutParams(layoutParams);
        }
        if (c4682x != null) {
            AbstractC4683y abstractC4683y = c4682x.f13661t;
            if (abstractC4683y instanceof C4725c) {
                this.f14523R = ((C4725c) abstractC4683y).m11008ah();
            }
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    public void init() {
        BaseAd baseAd = this.f14520O;
        if (baseAd == null) {
            return;
        }
        baseAd.setNativeEventListener(new InterfaceC4565o() { // from class: com.anythink.core.common.inner.ui.thirdparty.ThirdPartySelfRenderScreenATView.1
            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onAdVideoProgress(int i) {
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onDownloadConfirmCallback(Context context, View view, ATNetworkConfirmInfo aTNetworkConfirmInfo) {
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onAdImpressed() {
                if (ThirdPartySelfRenderScreenATView.this.f14524S) {
                    return;
                }
                ThirdPartySelfRenderScreenATView.m11331b(ThirdPartySelfRenderScreenATView.this);
                if (((BaseScreenATView) ThirdPartySelfRenderScreenATView.this).f14117E != null) {
                    ((BaseScreenATView) ThirdPartySelfRenderScreenATView.this).f14117E.mo10899a(new C4705e());
                }
                if (ThirdPartySelfRenderScreenATView.this.f14522Q != null) {
                    ThirdPartySelfRenderScreenATView.this.f14522Q.onAdImpressed();
                }
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onAdClicked(View view) {
                if (((BaseScreenATView) ThirdPartySelfRenderScreenATView.this).f14117E != null) {
                    ((BaseScreenATView) ThirdPartySelfRenderScreenATView.this).f14117E.mo10902b(new C4705e().m10916a(C4727b.f14024g, C4727b.f14018a));
                }
                if (ThirdPartySelfRenderScreenATView.this.f14522Q != null) {
                    ThirdPartySelfRenderScreenATView.this.f14522Q.onAdClicked(view);
                }
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onAdVideoStart() {
                if (((BaseScreenATView) ThirdPartySelfRenderScreenATView.this).f14117E != null) {
                    ((BaseScreenATView) ThirdPartySelfRenderScreenATView.this).f14117E.mo10896a();
                }
                if (ThirdPartySelfRenderScreenATView.this.f14522Q != null) {
                    ThirdPartySelfRenderScreenATView.this.f14522Q.onAdVideoStart();
                }
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onAdVideoEnd() {
                if (((BaseScreenATView) ThirdPartySelfRenderScreenATView.this).f14117E != null) {
                    ((BaseScreenATView) ThirdPartySelfRenderScreenATView.this).f14117E.mo10901b();
                }
                if (ThirdPartySelfRenderScreenATView.this.f14522Q != null) {
                    ThirdPartySelfRenderScreenATView.this.f14522Q.onAdVideoEnd();
                }
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4565o
            /* JADX INFO: renamed from: a */
            public final void mo8145a(String str, String str2) {
                ThirdPartySelfRenderScreenATView.this.m11072a(C4691b.m10863a(str, str2));
                if (ThirdPartySelfRenderScreenATView.this.f14522Q != null) {
                    ThirdPartySelfRenderScreenATView.this.f14522Q.onVideoError(str, str2);
                }
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onAdDislikeButtonClick() {
                if (((BaseScreenATView) ThirdPartySelfRenderScreenATView.this).f14117E != null) {
                    ((BaseScreenATView) ThirdPartySelfRenderScreenATView.this).f14117E.mo10904d();
                }
                if (ThirdPartySelfRenderScreenATView.this.f14522Q != null) {
                    ThirdPartySelfRenderScreenATView.this.f14522Q.onClose();
                }
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onDeeplinkCallback(boolean z) {
                if (((BaseScreenATView) ThirdPartySelfRenderScreenATView.this).f14117E != null) {
                    ((BaseScreenATView) ThirdPartySelfRenderScreenATView.this).f14117E.mo10900a(z);
                }
                if (ThirdPartySelfRenderScreenATView.this.f14522Q != null) {
                    ThirdPartySelfRenderScreenATView.this.f14522Q.onDeeplinkCallback(z);
                }
            }
        });
        this.f14520O.registerListener(this.f14525T, this.f14521P);
        View view = this.f14519N;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.anythink.core.common.inner.ui.thirdparty.ThirdPartySelfRenderScreenATView.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ThirdPartySelfRenderScreenATView.this.mo11084l();
                }
            });
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: l */
    public final void mo11084l() {
        AbstractC4704d abstractC4704d = this.f14117E;
        if (abstractC4704d != null) {
            abstractC4704d.mo10904d();
        }
        InterfaceC4838b interfaceC4838b = this.f14522Q;
        if (interfaceC4838b != null) {
            interfaceC4838b.onClose();
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: p */
    public final void mo11088p() {
        ATNativeAdInfo.AdPrepareInfo adPrepareInfo = this.f14521P;
        if (adPrepareInfo == null) {
            return;
        }
        View closeView = adPrepareInfo.getCloseView();
        if (closeView == null && (!m11327A() || this.f14523R)) {
            closeView = m11345y();
        }
        this.f14519N = closeView;
    }

    /* JADX INFO: renamed from: y */
    private View m11345y() {
        try {
            Context context = getContext();
            CloseImageView closeImageView = new CloseImageView(context, null);
            closeImageView.setBackgroundResource(C5202p.m14641a(context, "myoffer_base_close_icon", "drawable"));
            int iM14640a = C5202p.m14640a(getContext(), 24.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM14640a, iM14640a);
            layoutParams.gravity = 5;
            int iM14640a2 = C5202p.m14640a(context, 5.0f);
            if (m11327A()) {
                layoutParams.topMargin = iM14640a2;
            } else {
                layoutParams.topMargin = C5202p.m14658b(context) + iM14640a2;
            }
            layoutParams.rightMargin = iM14640a2;
            this.f14525T.addView(closeImageView, layoutParams);
            return closeImageView;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: z */
    private void m11346z() {
        C5180ak.m14359a(this.f14518M);
        BaseAd baseAd = this.f14520O;
        ViewGroup customAdContainer = baseAd != null ? baseAd.getCustomAdContainer() : null;
        try {
            if (this.f14518M.getLayoutParams() == null) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                layoutParams.gravity = 17;
                if (customAdContainer != null) {
                    C5180ak.m14359a((View) customAdContainer);
                    customAdContainer.addView(this.f14518M);
                    this.f14525T.addView(customAdContainer, layoutParams);
                } else {
                    this.f14525T.addView(this.f14518M, layoutParams);
                }
            } else {
                ViewGroup.LayoutParams layoutParams2 = this.f14518M.getLayoutParams();
                if (customAdContainer != null) {
                    C5180ak.m14359a((View) customAdContainer);
                    customAdContainer.addView(this.f14518M);
                    this.f14525T.addView(customAdContainer, layoutParams2);
                } else {
                    this.f14525T.addView(this.f14518M, layoutParams2);
                }
            }
            if (customAdContainer != null) {
                customAdContainer.setBackgroundColor(0);
            }
        } catch (Throwable th) {
            Log.e(f14516K, "addAdView() >>> failed: " + th.getMessage());
        }
    }

    public void setMixNativeAdEventListener(InterfaceC4838b interfaceC4838b) {
        this.f14522Q = interfaceC4838b;
    }

    /* JADX INFO: renamed from: A */
    private boolean m11327A() {
        C4682x c4682x = this.f14086f;
        return c4682x != null && c4682x.f13643b == Integer.parseInt("2");
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView, com.anythink.core.common.inner.p136ui.BaseATView
    public void destroy() {
        super.destroy();
        BaseAd baseAd = this.f14520O;
        if (baseAd != null) {
            baseAd.setNativeEventListener(null);
            this.f14520O.clear(this);
            this.f14520O.destroy();
        }
        RelativeLayout relativeLayout = this.f14142v;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
        removeAllViews();
    }
}
