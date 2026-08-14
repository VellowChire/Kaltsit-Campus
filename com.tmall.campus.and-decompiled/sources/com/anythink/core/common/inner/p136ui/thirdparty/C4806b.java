package com.anythink.core.common.inner.p136ui.thirdparty;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.anythink.core.api.BaseAd;
import com.anythink.core.common.p202v.C5202p;

/* JADX INFO: renamed from: com.anythink.core.common.inner.ui.thirdparty.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4806b {

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.thirdparty.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo11287a(View view, View view2, View view3);
    }

    /* JADX INFO: renamed from: a */
    public static void m11370a(ViewGroup viewGroup, BaseAd baseAd, a aVar) {
        if (baseAd == null || viewGroup == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(12);
        layoutParams.addRule(9);
        layoutParams.leftMargin = C5202p.m14640a(viewGroup.getContext(), 10.0f);
        String domain = baseAd.getDomain();
        String warning = baseAd.getWarning();
        String adFrom = baseAd.getAdFrom();
        if (!(TextUtils.isEmpty(domain) && TextUtils.isEmpty(warning) && TextUtils.isEmpty(adFrom)) && (viewGroup instanceof RelativeLayout)) {
            ThirdPartyNativeExtView thirdPartyNativeExtView = new ThirdPartyNativeExtView(viewGroup.getContext());
            thirdPartyNativeExtView.initView(domain, warning, adFrom);
            viewGroup.addView(thirdPartyNativeExtView, layoutParams);
            aVar.mo11287a(thirdPartyNativeExtView.getDomainView(), thirdPartyNativeExtView.getWarningView(), thirdPartyNativeExtView.getAdFromView());
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m11371a(ViewGroup viewGroup, BaseAd baseAd, a aVar, RelativeLayout.LayoutParams layoutParams) {
        String domain = baseAd.getDomain();
        String warning = baseAd.getWarning();
        String adFrom = baseAd.getAdFrom();
        if (!(TextUtils.isEmpty(domain) && TextUtils.isEmpty(warning) && TextUtils.isEmpty(adFrom)) && (viewGroup instanceof RelativeLayout)) {
            ThirdPartyNativeExtView thirdPartyNativeExtView = new ThirdPartyNativeExtView(viewGroup.getContext());
            thirdPartyNativeExtView.initView(domain, warning, adFrom);
            viewGroup.addView(thirdPartyNativeExtView, layoutParams);
            if (aVar != null) {
                aVar.mo11287a(thirdPartyNativeExtView.getDomainView(), thirdPartyNativeExtView.getWarningView(), thirdPartyNativeExtView.getAdFromView());
            }
        }
    }
}
