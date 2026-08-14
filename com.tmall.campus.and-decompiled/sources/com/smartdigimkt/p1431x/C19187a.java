package com.smartdigimkt.p1431x;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.smartdigimkt.sdk.api.ISDMDirectlyOfferSetting;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.smartdigimkt.x.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C19187a implements ISDMDirectlyOfferSetting {

    /* JADX INFO: renamed from: a */
    public volatile String f70757a;

    /* JADX INFO: renamed from: b */
    public volatile Drawable f70758b;

    /* JADX INFO: renamed from: c */
    public WeakReference f70759c;

    /* JADX INFO: renamed from: d */
    public WeakReference f70760d;

    /* JADX INFO: renamed from: e */
    public Boolean f70761e;

    @Override // com.smartdigimkt.sdk.api.ISDMDirectlyOfferSetting
    public final Drawable getDirectlySplashAdCTAButtongBgDrawable() {
        return this.f70758b;
    }

    @Override // com.smartdigimkt.sdk.api.ISDMDirectlyOfferSetting
    public final String getDirectlySplashAdShakeIconString() {
        return this.f70757a;
    }

    @Override // com.smartdigimkt.sdk.api.ISDMDirectlyOfferSetting
    public final View getDirectlySplashCTAButton() {
        View view;
        WeakReference weakReference = this.f70759c;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return null;
        }
        return view;
    }

    @Override // com.smartdigimkt.sdk.api.ISDMDirectlyOfferSetting
    public final Boolean getDirectlySplashMuteIconVisible() {
        return this.f70761e;
    }

    @Override // com.smartdigimkt.sdk.api.ISDMDirectlyOfferSetting
    public final View getDirectlySplashShakeButton() {
        View view;
        WeakReference weakReference = this.f70760d;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return null;
        }
        return view;
    }

    @Override // com.smartdigimkt.sdk.api.ISDMDirectlyOfferSetting
    public final void setDirectlySplashAdCTAButtongBgDrawable(Drawable drawable) {
        this.f70758b = drawable;
    }

    @Override // com.smartdigimkt.sdk.api.ISDMDirectlyOfferSetting
    public final void setDirectlySplashAdShakeIconString(String str) {
        this.f70757a = str;
    }

    @Override // com.smartdigimkt.sdk.api.ISDMDirectlyOfferSetting
    public final void setDirectlySplashCTAButton(View view) {
        if (view != null) {
            this.f70759c = new WeakReference(view);
        }
    }

    @Override // com.smartdigimkt.sdk.api.ISDMDirectlyOfferSetting
    public final void setDirectlySplashMuteIconVisible(boolean z) {
        this.f70761e = Boolean.valueOf(z);
    }

    @Override // com.smartdigimkt.sdk.api.ISDMDirectlyOfferSetting
    public final void setDirectlySplashShakeButton(View view) {
        if (view != null) {
            this.f70760d = new WeakReference(view);
        }
    }
}
