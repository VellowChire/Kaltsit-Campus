package p007cj.mobile.help.beizi;

import p007cj.mobile.CJMobileAd;
import p007cj.mobile.listener.CJInitListener;
import p007cj.mobile.utils.SPUtils;
import xyz.adscope.amps.AMPSSDK;
import xyz.adscope.amps.common.AMPSError;
import xyz.adscope.amps.init.AMPSInitAdapterConfig;
import xyz.adscope.amps.init.inter.AMPSChannelInitMediation;
import xyz.adscope.amps.init.inter.IAMPSChannelInitCallBack;

/* JADX INFO: loaded from: classes.dex */
public class LYInitAdapter extends AMPSChannelInitMediation {
    public static LYInitAdapter instance;
    public boolean isInit = false;

    public static synchronized LYInitAdapter getInstance() {
        try {
            if (instance == null) {
                synchronized (LYInitAdapter.class) {
                    instance = new LYInitAdapter();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public void initSDK(AMPSInitAdapterConfig aMPSInitAdapterConfig, final IAMPSChannelInitCallBack iAMPSChannelInitCallBack) {
        String appId = aMPSInitAdapterConfig.getAppId();
        SPUtils.putString(AMPSSDK.getContext().getApplicationContext(), "bz-appId", appId);
        CJMobileAd.init(AMPSSDK.getContext().getApplicationContext(), appId, new CJInitListener() { // from class: cj.mobile.help.beizi.LYInitAdapter.1
            @Override // p007cj.mobile.listener.CJInitListener
            public void initFailed(String str) {
                LYInitAdapter.this.initSDKFail(iAMPSChannelInitCallBack, new AMPSError("0", str));
            }

            @Override // p007cj.mobile.listener.CJInitListener
            public void initSuccess() {
                LYInitAdapter.this.isInit = true;
                LYInitAdapter.this.initSDKSuccess(iAMPSChannelInitCallBack);
            }
        });
    }
}
