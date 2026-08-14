package com.anythink.network.toutiao;

import android.util.Log;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TTATNativeExpressHandler {

    /* JADX INFO: renamed from: c */
    static final String f20135c = "TTATNativeExpressHandler";

    /* JADX INFO: renamed from: a */
    final List<TTNativeExpressAd> f20136a;

    /* JADX INFO: renamed from: b */
    final List<TTNativeExpressAdWrapper> f20137b = new ArrayList();

    public interface RenderCallback {
        void onRenderFail(String str, int i);

        void onRenderSuccess(List<TTNativeExpressAdWrapper> list);
    }

    public class TTNativeExpressAdWrapper {
        public float expressHeight;
        public float expressWidth;
        public TTNativeExpressAd ttNativeExpressAd;

        public TTNativeExpressAdWrapper(TTNativeExpressAd tTNativeExpressAd, float f, float f2) {
            this.ttNativeExpressAd = tTNativeExpressAd;
            this.expressWidth = f;
            this.expressHeight = f2;
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATNativeExpressHandler$a */
    public class C5538a implements TTNativeExpressAd.ExpressAdInteractionListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int[] f20139a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ RenderCallback f20140b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ TTNativeExpressAd f20141c;

        public C5538a(int[] iArr, RenderCallback renderCallback, TTNativeExpressAd tTNativeExpressAd) {
            this.f20139a = iArr;
            this.f20140b = renderCallback;
            this.f20141c = tTNativeExpressAd;
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
        public void onAdClicked(View view, int i) {
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
        public void onAdShow(View view, int i) {
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
        public void onRenderFail(View view, String str, int i) {
            Log.e(TTATNativeExpressHandler.f20135c, String.format("onRenderFail, errorCode: %d, errorMsg: %s", Integer.valueOf(i), str));
            int[] iArr = this.f20139a;
            int i2 = iArr[0] - 1;
            iArr[0] = i2;
            if (i2 == 0) {
                if (TTATNativeExpressHandler.this.f20137b.size() == 0) {
                    RenderCallback renderCallback = this.f20140b;
                    if (renderCallback != null) {
                        renderCallback.onRenderFail(str, i);
                        return;
                    }
                    return;
                }
                RenderCallback renderCallback2 = this.f20140b;
                if (renderCallback2 != null) {
                    renderCallback2.onRenderSuccess(TTATNativeExpressHandler.this.f20137b);
                }
                TTATNativeExpressHandler.this.f20137b.clear();
                TTATNativeExpressHandler.this.f20136a.clear();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
        public void onRenderSuccess(View view, float f, float f2) {
            Log.i(TTATNativeExpressHandler.f20135c, "onRenderSuccess()");
            TTATNativeExpressHandler tTATNativeExpressHandler = TTATNativeExpressHandler.this;
            tTATNativeExpressHandler.f20137b.add(tTATNativeExpressHandler.new TTNativeExpressAdWrapper(this.f20141c, f, f2));
            int[] iArr = this.f20139a;
            int i = iArr[0] - 1;
            iArr[0] = i;
            if (i == 0) {
                RenderCallback renderCallback = this.f20140b;
                if (renderCallback != null) {
                    renderCallback.onRenderSuccess(TTATNativeExpressHandler.this.f20137b);
                }
                TTATNativeExpressHandler.this.f20137b.clear();
                TTATNativeExpressHandler.this.f20136a.clear();
            }
        }
    }

    public TTATNativeExpressHandler(List<TTNativeExpressAd> list) {
        this.f20136a = list;
    }

    public void startRender(RenderCallback renderCallback) {
        int[] iArr = {this.f20136a.size()};
        for (TTNativeExpressAd tTNativeExpressAd : this.f20136a) {
            tTNativeExpressAd.setExpressInteractionListener(new C5538a(iArr, renderCallback, tTNativeExpressAd));
            tTNativeExpressAd.render();
        }
    }
}
