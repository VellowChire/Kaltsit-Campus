package com.meishu.sdk.platform.huawei.paster;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.ads.AdParam;
import com.huawei.hms.ads.MediaMuteListener;
import com.huawei.hms.ads.instreamad.InstreamAd;
import com.huawei.hms.ads.instreamad.InstreamAdLoadListener;
import com.huawei.hms.ads.instreamad.InstreamAdLoader;
import com.huawei.hms.ads.instreamad.InstreamMediaStateListener;
import com.huawei.hms.ads.instreamad.InstreamView;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.core.p1175ad.paster.InterfaceC15925b;
import com.meishu.sdk.core.p1175ad.paster.PasterAdLoader;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.BasePlatformLoader;
import com.meishu.sdk.platform.huawei.HWPlatformError;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class HWPasterAdWrapper extends BasePlatformLoader<PasterAdLoader, InterfaceC15925b> {
    private static final String TAG = "HWPasterAdWrapper";
    private HWPasterAd hwPasterAd;

    public HWPasterAdWrapper(PasterAdLoader pasterAdLoader, SdkAdInfo sdkAdInfo) {
        super(pasterAdLoader, sdkAdInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initAd(List<InstreamAd> list) {
        ViewGroup containerView = getAdLoader().getContainerView();
        View viewInflate = View.inflate(getContext(), C15841R.layout.ms_layout_hw_paster, null);
        containerView.addView(viewInflate);
        InstreamView instreamViewFindViewById = viewInflate.findViewById(C15841R.id.ms_instream_view);
        instreamViewFindViewById.setInstreamAds(list);
        instreamViewFindViewById.setOnInstreamAdClickListener(new InstreamView.OnInstreamAdClickListener() { // from class: com.meishu.sdk.platform.huawei.paster.HWPasterAdWrapper.2
            public void onClick() {
                if (HWPasterAdWrapper.this.getSdkAdInfo() == null || TextUtils.isEmpty(HWPasterAdWrapper.this.getSdkAdInfo().getClk()) || HWPasterAdWrapper.this.hwPasterAd == null) {
                    return;
                }
                LogUtil.m71801d(HWPasterAdWrapper.TAG, "send onADClicked");
                C15973a.m71710a(HWPasterAdWrapper.this.getContext(), C16078f.m71854a(HWPasterAdWrapper.this.getSdkAdInfo().getClk(), HWPasterAdWrapper.this.hwPasterAd));
                if (HWPasterAdWrapper.this.hwPasterAd.getInteractionListener() != null) {
                    HWPasterAdWrapper.this.hwPasterAd.getInteractionListener().onAdClicked();
                }
            }
        });
        instreamViewFindViewById.setInstreamMediaStateListener(new InstreamMediaStateListener() { // from class: com.meishu.sdk.platform.huawei.paster.HWPasterAdWrapper.3
            public void onMediaCompletion(int i) {
                if (HWPasterAdWrapper.this.getLoaderListener() != null) {
                    HWPasterAdWrapper.this.getLoaderListener().onVideoComplete();
                }
            }

            public void onMediaError(int i, int i2, int i3) {
                if (HWPasterAdWrapper.this.getLoaderListener() != null) {
                    HWPasterAdWrapper.this.getLoaderListener().onVideoError();
                }
            }

            public void onMediaPause(int i) {
            }

            public void onMediaProgress(int i, int i2) {
            }

            public void onMediaStart(int i) {
                if (HWPasterAdWrapper.this.getLoaderListener() != null) {
                    HWPasterAdWrapper.this.getLoaderListener().onAdExposure();
                }
                if (HWPasterAdWrapper.this.hwPasterAd.getInteractionListener() != null) {
                    HWPasterAdWrapper.this.hwPasterAd.getInteractionListener().onAdExposure();
                }
            }

            public void onMediaStop(int i) {
            }
        });
        instreamViewFindViewById.setMediaMuteListener(new MediaMuteListener() { // from class: com.meishu.sdk.platform.huawei.paster.HWPasterAdWrapper.4
            public void onMute() {
            }

            public void onUnmute() {
            }
        });
        this.hwPasterAd = new HWPasterAd(this, instreamViewFindViewById);
        if (getLoaderListener() != null) {
            getLoaderListener().onAdLoaded(this.hwPasterAd);
            getLoaderListener().onAdReady(this.hwPasterAd);
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        C16063a0.m71815a(((PasterAdLoader) this.adLoader).getContext().getApplicationContext(), C16088i0.m71902a(getSdkAdInfo().getReq()), new C16087i());
        new InstreamAdLoader.Builder(this.context, getSdkAdInfo().getPid()).setTotalDuration(30).setMaxCount(1).setInstreamAdLoadListener(new InstreamAdLoadListener() { // from class: com.meishu.sdk.platform.huawei.paster.HWPasterAdWrapper.1
            public void onAdFailed(int i) {
                new HWPlatformError("加载出错", i, HWPasterAdWrapper.this.getSdkAdInfo()).post(HWPasterAdWrapper.this.loadListener);
            }

            public void onAdLoaded(List<InstreamAd> list) {
                HWPasterAdWrapper.this.initAd(list);
            }
        }).build().loadAd(new AdParam.Builder().build());
    }
}
