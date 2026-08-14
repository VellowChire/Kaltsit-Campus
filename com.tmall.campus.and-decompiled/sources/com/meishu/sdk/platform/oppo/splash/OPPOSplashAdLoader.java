package com.meishu.sdk.platform.oppo.splash;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.heytap.msp.mobad.api.ad.SplashAd;
import com.heytap.msp.mobad.api.listener.ISplashAdListener;
import com.heytap.msp.mobad.api.params.SplashAdParams;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.core.p1175ad.splash.InterfaceC15938d;
import com.meishu.sdk.core.p1175ad.splash.SplashAdLoader;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.BasePlatformLoader;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class OPPOSplashAdLoader extends BasePlatformLoader<SplashAdLoader, InterfaceC15938d> {
    private static final String TAG = "OPPOSplashAdLoader";
    private ArrayList<OPPOSplashAd> oppoSplashAdList;

    public class MyISplashAdListener implements ISplashAdListener {
        private OPPOSplashAd oppoSplashAd;
        private SplashAd splashAd;

        public MyISplashAdListener() {
        }

        public void onAdClick() {
            if (OPPOSplashAdLoader.this.getSdkAdInfo() != null && !TextUtils.isEmpty(OPPOSplashAdLoader.this.getSdkAdInfo().getClk())) {
                LogUtil.m71801d(OPPOSplashAdLoader.TAG, "send onAdClick");
                C15973a.m71710a(OPPOSplashAdLoader.this.getContext(), C16078f.m71854a(OPPOSplashAdLoader.this.getSdkAdInfo().getClk(), this.oppoSplashAd));
            }
            if (this.oppoSplashAd.getInteractionListener() != null) {
                this.oppoSplashAd.getInteractionListener().onAdClicked();
            }
        }

        public void onAdDismissed() {
            if (OPPOSplashAdLoader.this.getLoaderListener() != null) {
                OPPOSplashAdLoader.this.getLoaderListener().onAdClosed();
            }
        }

        @Deprecated
        public void onAdFailed(String str) {
            this.splashAd.destroyAd();
        }

        public void onAdShow() {
            if (OPPOSplashAdLoader.this.getLoaderListener() != null) {
                OPPOSplashAdLoader.this.getLoaderListener().onAdLoaded(this.oppoSplashAd);
                OPPOSplashAdLoader.this.getLoaderListener().onAdPresent(this.oppoSplashAd);
                OPPOSplashAdLoader.this.getLoaderListener().onAdExposure();
            }
        }

        public void setOPPOSplashAd(OPPOSplashAd oPPOSplashAd) {
            this.oppoSplashAd = oPPOSplashAd;
        }

        public void setSplashAd(SplashAd splashAd) {
            this.splashAd = splashAd;
        }

        public void onAdFailed(int i, String str) {
            LogUtil.m71802e(OPPOSplashAdLoader.TAG, str + TextNode.PADDING_TEXT + i);
            C16063a0.m71819a(OPPOSplashAdLoader.this.getSdkAdInfo().getErr(), Integer.valueOf(i), str);
            if (OPPOSplashAdLoader.this.getLoaderListener() != null) {
                OPPOSplashAdLoader.this.getLoaderListener().onAdError();
            }
        }
    }

    public OPPOSplashAdLoader(SplashAdLoader splashAdLoader, SdkAdInfo sdkAdInfo) {
        super(splashAdLoader, sdkAdInfo);
        this.oppoSplashAdList = new ArrayList<>();
    }

    @Override // com.meishu.sdk.platform.BasePlatformLoader, com.meishu.sdk.core.loader.IAdLoader
    public void destroy() {
        super.destroy();
        Iterator<OPPOSplashAd> it = this.oppoSplashAdList.iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
        this.oppoSplashAdList.clear();
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        C16063a0.m71815a(getContext(), C16088i0.m71902a(getSdkAdInfo().getReq()), new C16087i());
        Object obj = getLocalParams().get(SplashAdLoader.KEY_SKIP_BUTTON);
        if (!((Boolean) getLocalParams().get(SplashAdLoader.KEY_AUTO_SHOW)).booleanValue() && getLoaderListener() != null) {
            getLoaderListener().onAdError();
            return;
        }
        SplashAdParams.Builder builder = new SplashAdParams.Builder();
        if (obj != null && (obj instanceof View)) {
            ((View) obj).setVisibility(4);
        }
        ImageView imageView = new ImageView(getContext());
        imageView.setImageAlpha(0);
        imageView.setImageDrawable(new ColorDrawable(0));
        imageView.setBackground(new ColorDrawable(0));
        SplashAdParams splashAdParamsBuild = builder.setShowPreLoadPage(false).setFetchTimeout(getAdLoader().getFetchDelay()).build();
        OPPOSplashAd oPPOSplashAd = new OPPOSplashAd(this);
        MyISplashAdListener myISplashAdListener = new MyISplashAdListener();
        myISplashAdListener.setOPPOSplashAd(oPPOSplashAd);
        SplashAd splashAd = new SplashAd((Activity) getContext(), this.sdkAdInfo.getPid(), myISplashAdListener, splashAdParamsBuild);
        oPPOSplashAd.setOPPOSplashAd(splashAd);
        myISplashAdListener.setSplashAd(splashAd);
        this.oppoSplashAdList.add(oPPOSplashAd);
    }
}
