package com.meishu.sdk.platform.p1177jd.recycler;

import android.text.TextUtils;
import android.view.View;
import com.jd.ad.sdk.feed.JADFeed;
import com.jd.ad.sdk.feed.JADFeedListener;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.core.p1175ad.recycler.InterfaceC15928a;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.p1177jd.JDPlatformError;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class JDFeedAdListenerImpl implements JADFeedListener {
    private static final String TAG = "JDFeedAdListenerImpl";
    private JDExpressFeedAd jdFeedAd;
    private JDFeedAdWrapper jdFeedAdWrapper;
    private InterfaceC15928a loadListener;

    public JDFeedAdListenerImpl(JDFeedAdWrapper jDFeedAdWrapper, InterfaceC15928a interfaceC15928a, JDExpressFeedAd jDExpressFeedAd) {
        this.jdFeedAdWrapper = jDFeedAdWrapper;
        this.loadListener = interfaceC15928a;
        this.jdFeedAd = jDExpressFeedAd;
    }

    public void onClick() {
        if (this.jdFeedAdWrapper.getSdkAdInfo() != null && !TextUtils.isEmpty(this.jdFeedAdWrapper.getSdkAdInfo().getClk())) {
            LogUtil.m71801d(TAG, "send onADClicked");
            C15973a.m71710a(this.jdFeedAdWrapper.getContext(), C16078f.m71854a(this.jdFeedAdWrapper.getSdkAdInfo().getClk(), this.jdFeedAd));
        }
        JDExpressFeedAd jDExpressFeedAd = this.jdFeedAd;
        if (jDExpressFeedAd == null || jDExpressFeedAd.getRecylcerAdInteractionListener() == null) {
            return;
        }
        this.jdFeedAd.getRecylcerAdInteractionListener().onAdClicked();
    }

    public void onClose() {
        InterfaceC15928a interfaceC15928a = this.loadListener;
        if (interfaceC15928a != null) {
            interfaceC15928a.onAdClosed();
        }
        JDExpressFeedAd jDExpressFeedAd = this.jdFeedAd;
        if (jDExpressFeedAd == null || jDExpressFeedAd.getRecylcerAdInteractionListener() == null) {
            return;
        }
        this.jdFeedAd.getRecylcerAdInteractionListener().onAdClosed();
    }

    public void onExposure() {
        C16088i0.m71907a(this.jdFeedAdWrapper.getSdkAdInfo(), this.jdFeedAd.getAdView());
        InterfaceC15928a interfaceC15928a = this.loadListener;
        if (interfaceC15928a != null) {
            interfaceC15928a.onAdExposure();
        }
        JDExpressFeedAd jDExpressFeedAd = this.jdFeedAd;
        if (jDExpressFeedAd == null || jDExpressFeedAd.getRecylcerAdInteractionListener() == null) {
            return;
        }
        this.jdFeedAd.getRecylcerAdInteractionListener().onAdExposure();
    }

    public void onLoadFailure(int i, String str) {
        LogUtil.m71802e(TAG, "onNoAD, code: " + i + ", msg: " + str);
        new JDPlatformError(str, Integer.valueOf(i), this.jdFeedAdWrapper.getSdkAdInfo()).post(this.loadListener);
    }

    public void onLoadSuccess() {
        JDExpressFeedAd jDExpressFeedAd = this.jdFeedAd;
        if (jDExpressFeedAd != null && jDExpressFeedAd.getFeedAd() != null) {
            this.jdFeedAdWrapper.getSdkAdInfo().getRsp();
            this.jdFeedAdWrapper.getSdkAdInfo().getImp();
            JADFeed feedAd = this.jdFeedAd.getFeedAd();
            if (feedAd.getExtra() != null) {
                this.jdFeedAdWrapper.getSdkAdInfo().setEcpm(String.valueOf(feedAd.getExtra().getPrice()));
            }
        }
        if (this.loadListener != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.jdFeedAd);
            this.loadListener.onAdLoaded(arrayList);
        }
    }

    public void onRenderFailure(int i, String str) {
        InterfaceC15928a interfaceC15928a = this.loadListener;
        if (interfaceC15928a != null) {
            interfaceC15928a.onAdRenderFail(str, i);
        }
        JDExpressFeedAd jDExpressFeedAd = this.jdFeedAd;
        if (jDExpressFeedAd != null && jDExpressFeedAd.getRecylcerAdInteractionListener() != null) {
            this.jdFeedAd.getRecylcerAdInteractionListener().onAdRenderFailed();
        }
        LogUtil.m71802e(TAG, "onAdRenderFailed, code: " + i + ", msg: " + str);
        new JDPlatformError(str, Integer.valueOf(i), this.jdFeedAdWrapper.getSdkAdInfo()).post(this.loadListener);
    }

    public void onRenderSuccess(View view) {
        if (view == null || this.loadListener == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.jdFeedAd.setAdView(view);
        arrayList.add(this.jdFeedAd);
        this.loadListener.onAdReady(arrayList);
    }
}
