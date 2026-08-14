package p007cj.mobile.help.gromore;

import android.content.Context;
import com.bytedance.sdk.openadsdk.mediation.bridge.custom.MediationCustomInitLoader;
import com.bytedance.sdk.openadsdk.mediation.custom.MediationCustomInitConfig;
import java.util.Map;
import p007cj.mobile.CJMobileAd;
import p007cj.mobile.listener.CJInitListener;
import p007cj.mobile.utils.SPUtils;

/* JADX INFO: loaded from: classes.dex */
public class LYInitLoader extends MediationCustomInitLoader {
    @Override // com.bytedance.sdk.openadsdk.mediation.bridge.custom.MediationCustomInitLoader
    public String getNetworkSdkVersion() {
        return CJMobileAd.getSdkVersion();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.bridge.custom.MediationCustomInitLoader
    public void initializeADN(Context context, MediationCustomInitConfig mediationCustomInitConfig, Map<String, Object> map) {
        if (isInit()) {
            return;
        }
        String appId = mediationCustomInitConfig.getAppId();
        SPUtils.putString(context, "gm-appId", appId);
        CJMobileAd.init(context, appId, new CJInitListener() { // from class: cj.mobile.help.gromore.LYInitLoader.1
            @Override // p007cj.mobile.listener.CJInitListener
            public void initFailed(String str) {
            }

            @Override // p007cj.mobile.listener.CJInitListener
            public void initSuccess() {
                LYInitLoader.this.callInitSuccess();
            }
        });
    }
}
