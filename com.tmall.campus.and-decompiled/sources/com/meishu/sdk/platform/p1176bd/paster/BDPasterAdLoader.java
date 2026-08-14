package com.meishu.sdk.platform.p1176bd.paster;

import com.baidu.mobads.sdk.api.PatchVideoNative;
import com.baidu.mobads.sdk.api.RequestParameters;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.p1175ad.paster.InterfaceC15925b;
import com.meishu.sdk.core.p1175ad.paster.PasterAdLoader;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.BasePlatformLoader;
import com.meishu.sdk.platform.p1176bd.BDPlatformError;

/* JADX INFO: loaded from: classes5.dex */
public class BDPasterAdLoader extends BasePlatformLoader<PasterAdLoader, InterfaceC15925b> {
    private static final String TAG = "BDPasterAdLoader";
    private PatchVideoNative.IPatchVideoNativeListener listener;
    private PatchVideoNative patchVideoNative;

    public BDPasterAdLoader(PasterAdLoader pasterAdLoader, SdkAdInfo sdkAdInfo) {
        super(pasterAdLoader, sdkAdInfo);
        this.listener = new PatchVideoNative.IPatchVideoNativeListener() { // from class: com.meishu.sdk.platform.bd.paster.BDPasterAdLoader.1
            @Override // com.baidu.mobads.sdk.api.PatchVideoNative.IPatchVideoNativeListener
            public void onAdClick() {
            }

            @Override // com.baidu.mobads.sdk.api.PatchVideoNative.IPatchVideoNativeListener
            public void onAdFailed(int i, String str) {
                LogUtil.m71802e(BDPasterAdLoader.TAG, "onAdFailed: code=" + i + ", msg=" + str);
                new BDPlatformError(str, BDPasterAdLoader.this.getSdkAdInfo()).post(BDPasterAdLoader.this.getAdLoader().getLoaderListener());
            }

            @Override // com.baidu.mobads.sdk.api.PatchVideoNative.IPatchVideoNativeListener
            public void onAdLoad(String str) {
                if (BDPasterAdLoader.this.getAdLoader().getLoaderListener() != null) {
                    BDPasterAdLoader.this.getAdLoader().getLoaderListener().onAdLoaded(null);
                    BDPasterAdLoader.this.getAdLoader().getLoaderListener().onAdReady(null);
                }
            }

            @Override // com.baidu.mobads.sdk.api.PatchVideoNative.IPatchVideoNativeListener
            public void onAdShow() {
                if (BDPasterAdLoader.this.getAdLoader().getLoaderListener() != null) {
                    BDPasterAdLoader.this.getAdLoader().getLoaderListener().onAdExposure();
                }
            }

            @Override // com.baidu.mobads.sdk.api.PatchVideoNative.IPatchVideoNativeListener
            public void playCompletion() {
            }

            @Override // com.baidu.mobads.sdk.api.PatchVideoNative.IPatchVideoNativeListener
            public void playError() {
                if (BDPasterAdLoader.this.getAdLoader().getLoaderListener() != null) {
                    BDPasterAdLoader.this.getAdLoader().getLoaderListener().onAdError();
                }
            }
        };
        PatchVideoNative patchVideoNative = new PatchVideoNative(getContext(), sdkAdInfo.getPid(), null, this.listener);
        this.patchVideoNative = patchVideoNative;
        patchVideoNative.setAppSid(sdkAdInfo.getApp_id());
    }

    @Override // com.meishu.sdk.platform.BasePlatformLoader, com.meishu.sdk.core.loader.IAdLoader
    public void destroy() {
        super.destroy();
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        C16063a0.m71815a(((PasterAdLoader) this.adLoader).getContext(), C16088i0.m71902a(getSdkAdInfo().getReq()), new C16087i());
        this.patchVideoNative.requestAd(new RequestParameters.Builder().downloadAppConfirmPolicy(3).build());
    }
}
