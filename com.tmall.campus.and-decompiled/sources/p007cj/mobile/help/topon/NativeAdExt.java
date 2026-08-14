package p007cj.mobile.help.topon;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import p007cj.mobile.CJRenderNative;

/* JADX INFO: loaded from: classes.dex */
public class NativeAdExt extends CustomNativeAd {

    /* JADX INFO: renamed from: ad */
    public View f3008ad;
    public CJRenderNative cjRenderNative;
    public FrameLayout content;
    public FrameLayout flMedia;
    public boolean isNativeExpress = true;
    public Context mContext;

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        super.destroy();
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        return this.isNativeExpress ? this.f3008ad : this.flMedia;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public ViewGroup getCustomAdContainer() {
        if (this.content == null) {
            this.content = new FrameLayout(this.mContext);
        }
        return this.content;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public boolean isNativeExpress() {
        return this.isNativeExpress;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void prepare(View view, ATNativePrepareInfo aTNativePrepareInfo) {
        super.prepare(view, aTNativePrepareInfo);
        CJRenderNative cJRenderNative = this.cjRenderNative;
        if (cJRenderNative != null) {
            cJRenderNative.transformView(this.mContext, (ViewGroup) view, aTNativePrepareInfo.getClickViewList());
        }
    }

    public void setCjRenderNative(CJRenderNative cJRenderNative) {
        this.cjRenderNative = cJRenderNative;
    }

    public void setContext(Context context) {
        this.mContext = context;
    }

    public void setFlMedia(FrameLayout frameLayout) {
        this.flMedia = frameLayout;
    }

    public void setIsNativeExpress(boolean z) {
        this.isNativeExpress = z;
    }

    public void setView(View view) {
        this.f3008ad = view;
    }
}
