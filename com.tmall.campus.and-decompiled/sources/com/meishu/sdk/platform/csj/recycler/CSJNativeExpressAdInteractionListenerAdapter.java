package com.meishu.sdk.platform.csj.recycler;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class CSJNativeExpressAdInteractionListenerAdapter implements TTNativeExpressAd.ExpressAdInteractionListener {
    private static final String TAG = "CSJNativeExpressAdInteractionListenerAdapter";
    private CSJNativeExpressAdDataAdapter adData;
    private TTNativeExpressAd ttNativeExpressAd;

    public CSJNativeExpressAdInteractionListenerAdapter(CSJNativeExpressAdDataAdapter cSJNativeExpressAdDataAdapter, TTNativeExpressAd tTNativeExpressAd) {
        this.ttNativeExpressAd = tTNativeExpressAd;
        this.adData = cSJNativeExpressAdDataAdapter;
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
    public void onAdClicked(View view, int i) {
        try {
            if (this.adData.getAdWrapper() != null && !TextUtils.isEmpty(this.adData.getAdWrapper().getSdkAdInfo().getClk())) {
                LogUtil.m71801d(TAG, "send onAdClicked");
                C16063a0.m71815a(AdSdk.getContext(), C16078f.m71854a(this.adData.getAdWrapper().getSdkAdInfo().getClk(), this.adData), new C16087i());
            }
            if (this.adData.getRecylcerAdInteractionListener() != null) {
                this.adData.getRecylcerAdInteractionListener().onAdClicked();
            }
            if (this.adData.getAdWrapper() != null) {
                this.adData.getAdWrapper().getSdkAdInfo().getMsLoadedTime();
                this.adData.getAdWrapper().getAdLoader().getPosId();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
    public void onAdShow(View view, int i) {
        try {
            if (this.adData.getAdWrapper() != null) {
                C16088i0.m71907a(this.adData.getAdWrapper().getSdkAdInfo(), view);
            }
            if (this.adData.getAdListener() == null || this.adData.isHasExposed()) {
                return;
            }
            this.adData.setHasExposed(true);
            this.adData.getAdListener().onAdExposure();
            if (this.adData.getRecylcerAdInteractionListener() != null) {
                this.adData.getRecylcerAdInteractionListener().onAdExposure();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
    public void onRenderFail(View view, String str, int i) {
        try {
            LogUtil.m71802e(TAG, "onRenderFail: " + str + TextNode.PADDING_TEXT + i);
            if (this.adData.getAdListener() != null) {
                this.adData.getAdListener().onAdError();
                this.adData.getAdListener().onAdRenderFail(str, i);
            }
            if (this.adData.getRecylcerAdInteractionListener() != null) {
                this.adData.getRecylcerAdInteractionListener().onAdRenderFailed();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
    public void onRenderSuccess(View view, float f, float f2) {
        try {
            LogUtil.m71802e(TAG, "onRenderSuccess");
            if (this.adData.getAdListener() != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.adData);
                this.adData.getAdListener().onAdReady(arrayList);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
