package com.anythink.network.baidu;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.baidu.mobads.sdk.api.ExpressResponse;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class BaiduATNativeExpressFeedAd extends CustomNativeAd {
    public static final String TAG = "BaiduATNativeExpressFeedAd";

    /* JADX INFO: renamed from: a */
    private final Context f19149a;

    /* JADX INFO: renamed from: b */
    private final ExpressResponse f19150b;

    /* JADX INFO: renamed from: c */
    private RenderCallback f19151c;

    /* JADX INFO: renamed from: d */
    private FrameLayout f19152d;

    /* JADX INFO: renamed from: e */
    private Map<String, Object> f19153e;

    public interface RenderCallback {
        void onAdRenderFail();

        void onAdRenderSuccess(CustomNativeAd customNativeAd);
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATNativeExpressFeedAd$a */
    public class C5346a implements ExpressResponse.ExpressDislikeListener {
        public C5346a() {
        }

        @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressDislikeListener
        public void onDislikeItemClick(String str) {
            String str2 = BaiduATNativeExpressFeedAd.TAG;
            BaiduATNativeExpressFeedAd.this.notifyAdDislikeClick();
        }

        @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressDislikeListener
        public void onDislikeWindowClose() {
        }

        @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressDislikeListener
        public void onDislikeWindowShow() {
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATNativeExpressFeedAd$b */
    public class C5347b implements ExpressResponse.ExpressCloseListener {
        public C5347b() {
        }

        @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressCloseListener
        public void onAdClose(ExpressResponse expressResponse) {
            String str = BaiduATNativeExpressFeedAd.TAG;
            BaiduATNativeExpressFeedAd.this.notifyAdDislikeClick();
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATNativeExpressFeedAd$c */
    public class C5348c implements ExpressResponse.ExpressInteractionListener {
        public C5348c() {
        }

        @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressInteractionListener
        public void onAdClick() {
            BaiduATNativeExpressFeedAd.this.notifyAdClicked();
        }

        @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressInteractionListener
        public void onAdExposed() {
            BaiduATNativeExpressFeedAd.this.notifyAdImpression();
        }

        @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressInteractionListener
        public void onAdRenderFail(View view, String str, int i) {
            if (BaiduATNativeExpressFeedAd.this.f19151c != null) {
                BaiduATNativeExpressFeedAd.this.f19151c.onAdRenderFail();
            }
        }

        @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressInteractionListener
        public void onAdRenderSuccess(View view, float f, float f2) {
            if (BaiduATNativeExpressFeedAd.this.f19151c != null) {
                BaiduATNativeExpressFeedAd.this.f19151c.onAdRenderSuccess(BaiduATNativeExpressFeedAd.this);
            }
        }

        @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressInteractionListener
        public void onAdUnionClick() {
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATNativeExpressFeedAd$d */
    public class C5349d implements ExpressResponse.ExpressDislikeListener {
        public C5349d() {
        }

        @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressDislikeListener
        public void onDislikeItemClick(String str) {
            BaiduATNativeExpressFeedAd.this.notifyAdDislikeClick();
        }

        @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressDislikeListener
        public void onDislikeWindowClose() {
        }

        @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressDislikeListener
        public void onDislikeWindowShow() {
        }
    }

    public BaiduATNativeExpressFeedAd(Context context, ExpressResponse expressResponse, int i, int i2, boolean z) {
        this.f19149a = context;
        this.f19150b = expressResponse;
        if (i > 0 && i2 > 0) {
            expressResponse.setExpectedSizePixel(i, i2);
        }
        this.f19152d = new FrameLayout(context);
        int adActionType = expressResponse.getAdActionType();
        int i3 = 2;
        if (adActionType != 1) {
            if (adActionType != 2) {
                i3 = 3;
                if (adActionType != 3) {
                    i3 = 0;
                }
            } else {
                i3 = 1;
            }
        }
        setNativeInteractionType(i3);
        Map<String, Object> mapM15989a = BaiduATInitManager.getInstance().m15989a(expressResponse.getAdDataForKey("request_id"), (Map<String, Object>) null);
        this.f19153e = mapM15989a;
        if (z) {
            mapM15989a.put(BaiduATConst.EN_P_KEY, expressResponse.getPECPM());
        }
        setNetworkInfoMap(this.f19153e);
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        super.destroy();
        FrameLayout frameLayout = this.f19152d;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.f19152d = null;
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        FrameLayout frameLayout = this.f19152d;
        if (frameLayout != null) {
            return frameLayout;
        }
        return null;
    }

    @Override // com.anythink.nativead.unitgroup.AbstractC5318a
    public Object getObject() {
        return this.f19150b;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public boolean isNativeExpress() {
        return true;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void prepare(View view, ATNativePrepareInfo aTNativePrepareInfo) {
        ExpressResponse expressResponse = this.f19150b;
        if (expressResponse == null) {
            return;
        }
        expressResponse.setAdDislikeListener(new C5346a());
        this.f19150b.setAdCloseListener(new C5347b());
        View expressAdView = this.f19150b.getExpressAdView();
        if (this.f19152d == null) {
            this.f19152d = new FrameLayout(this.f19149a);
        }
        if (this.f19152d.getChildCount() > 0) {
            this.f19152d.removeAllViews();
        }
        if (expressAdView != null) {
            ViewParent parent = expressAdView.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(expressAdView);
            }
            this.f19152d.addView(expressAdView);
        }
    }

    public void setRenderCallback(RenderCallback renderCallback) {
        this.f19151c = renderCallback;
    }

    public void startRender() {
        m16044a(this.f19150b);
    }

    /* JADX INFO: renamed from: a */
    private void m16044a(ExpressResponse expressResponse) {
        if (expressResponse == null) {
            return;
        }
        expressResponse.setInteractionListener(new C5348c());
        expressResponse.setAdDislikeListener(new C5349d());
        expressResponse.render();
    }
}
