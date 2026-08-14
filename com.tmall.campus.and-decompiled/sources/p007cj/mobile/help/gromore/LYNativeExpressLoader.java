package p007cj.mobile.help.gromore;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.mediation.bridge.custom.native_ad.MediationCustomNativeLoader;
import com.bytedance.sdk.openadsdk.mediation.custom.MediationCustomServiceConfig;
import java.util.ArrayList;
import p007cj.mobile.CJMobileAd;
import p007cj.mobile.CJNativeExpress;
import p007cj.mobile.listener.CJInitListener;
import p007cj.mobile.listener.CJNativeExpressListener;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.SPUtils;

/* JADX INFO: loaded from: classes.dex */
public class LYNativeExpressLoader extends MediationCustomNativeLoader {
    public CJNativeExpress cjNativeExpress = new CJNativeExpress();
    public LYNativeAd cjNativeAd = new LYNativeAd();

    @Override // com.bytedance.sdk.openadsdk.mediation.bridge.custom.MediationCustomAdBaseLoader
    public void load(Context context, AdSlot adSlot, MediationCustomServiceConfig mediationCustomServiceConfig) {
        if (Common.initState == 0 && !SPUtils.getString(context, "gm-appId").equals("")) {
            CJMobileAd.init(context, SPUtils.getString(context, "gm-appId"), new CJInitListener() { // from class: cj.mobile.help.gromore.LYNativeExpressLoader.1
                @Override // p007cj.mobile.listener.CJInitListener
                public void initFailed(String str) {
                }

                @Override // p007cj.mobile.listener.CJInitListener
                public void initSuccess() {
                }
            });
        }
        this.cjNativeExpress.loadAd(context, adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight(), mediationCustomServiceConfig.getADNNetworkSlotId(), new CJNativeExpressListener() { // from class: cj.mobile.help.gromore.LYNativeExpressLoader.2
            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void loadSuccess(View view) {
                ArrayList arrayList = new ArrayList();
                LYNativeExpressLoader.this.cjNativeAd.setExpressView(view);
                LYNativeExpressLoader.this.cjNativeAd.setExpressAd(true);
                if (LYNativeExpressLoader.this.getBiddingType() != 0) {
                    LYNativeExpressLoader.this.cjNativeAd.setBiddingPrice(LYNativeExpressLoader.this.cjNativeExpress.getEcpm());
                }
                arrayList.add(LYNativeExpressLoader.this.cjNativeAd);
                LYNativeExpressLoader.this.callLoadSuccess(arrayList);
            }

            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void onClick(View view) {
                LYNativeExpressLoader.this.cjNativeAd.callAdClick();
            }

            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void onClose(View view) {
                LYNativeExpressLoader.this.cjNativeAd.callDislikeSelected(0, "not like");
            }

            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void onError(String str, String str2) {
                LYNativeExpressLoader.this.callLoadFail(0, str2);
            }

            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void onShow(View view) {
                LYNativeExpressLoader.this.cjNativeAd.callAdShow();
            }
        });
    }
}
