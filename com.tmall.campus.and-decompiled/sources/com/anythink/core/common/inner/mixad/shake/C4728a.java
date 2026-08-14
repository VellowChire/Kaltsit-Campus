package com.anythink.core.common.inner.mixad.shake;

import android.content.Context;
import android.view.View;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.api.ATShakeViewListener;
import com.anythink.core.api.BaseAd;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p145l.InterfaceC4821a;
import com.anythink.core.common.p145l.InterfaceC4824b;

/* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.shake.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4728a implements InterfaceC4824b {

    /* JADX INFO: renamed from: a */
    private final int[] f14043a = {22, 8, 15};

    /* JADX INFO: renamed from: b */
    private BaseAd f14044b;

    /* JADX INFO: renamed from: c */
    private Context f14045c;

    /* JADX INFO: renamed from: d */
    private AbstractC4683y f14046d;

    public C4728a(Context context, BaseAd baseAd, AbstractC4683y abstractC4683y) {
        this.f14045c = context;
        this.f14044b = baseAd;
        this.f14046d = abstractC4683y;
    }

    @Override // com.anythink.core.common.p145l.InterfaceC4824b
    /* JADX INFO: renamed from: a */
    public final InterfaceC4821a mo11026a(int i, int i2, ATShakeViewListener aTShakeViewListener) {
        Boolean boolIsShakeEnabled;
        BaseAd baseAd = this.f14044b;
        if (baseAd == null || this.f14045c == null) {
            return null;
        }
        C4672n detail = baseAd.getDetail();
        int iM10173Y = detail != null ? detail.m10173Y() : 0;
        if (iM10173Y != 0 && (boolIsShakeEnabled = ATSDKGlobalSetting.isShakeEnabled(iM10173Y)) != null && !boolIsShakeEnabled.booleanValue()) {
            return null;
        }
        View shakeView = this.f14044b.getShakeView(i, i2, aTShakeViewListener);
        if (shakeView != null) {
            return new MixNativeAdNetworkShakeView(this.f14045c, shakeView, i, i2);
        }
        int[] iArr = this.f14043a;
        if (iArr != null) {
            for (int i3 : iArr) {
                if (i3 == iM10173Y) {
                    return null;
                }
            }
        }
        MixNativeAdShakeView mixNativeAdShakeView = new MixNativeAdShakeView(this.f14045c, this.f14046d, this.f14044b.getNativeAdInteractionType());
        mixNativeAdShakeView.initView(i, i2, aTShakeViewListener);
        return mixNativeAdShakeView;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m11025a(int[] iArr, int i) {
        if (iArr == null) {
            return false;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }
}
