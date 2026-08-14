package com.anythink.network.meishu;

import android.content.Context;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.BaseAd;
import com.anythink.network.meishu.MsNativeAd;
import com.meishu.sdk.core.p1175ad.MsAdSlot;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerAdEventListener;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerMixAdLoader;
import com.meishu.sdk.core.utils.AdErrorInfo;
import com.meishu.sdk.core.utils.ResultBean;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MsNativeExpressAd extends MsNativeAd {

    /* JADX INFO: renamed from: a */
    private final MsNativeAd.AdListener f19784a;

    /* JADX INFO: renamed from: b */
    private RecyclerMixAdLoader f19785b;

    /* JADX INFO: renamed from: c */
    boolean f19786c;

    /* JADX INFO: renamed from: d */
    private final int f19787d;

    /* JADX INFO: renamed from: e */
    private final int f19788e;

    /* JADX INFO: renamed from: com.anythink.network.meishu.MsNativeExpressAd$a */
    public class C5470a implements RecyclerAdEventListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19789a;

        public C5470a(Context context) {
            this.f19789a = context;
        }

        @Override // com.meishu.sdk.core.p1175ad.IAdEventListener
        public void onAdError(AdErrorInfo adErrorInfo) {
            if (MsNativeExpressAd.this.f19784a != null) {
                MsNativeExpressAd.this.f19784a.onNativeAdFailToLoad(String.valueOf(adErrorInfo.getCode()), adErrorInfo.getMessage());
            }
        }

        @Override // com.meishu.sdk.core.p1175ad.IAdEventListener
        public void onAdReady(List<RecyclerAdData> list) {
            BaseAd msATFeedAd;
            if (list == null || list.isEmpty()) {
                if (MsNativeExpressAd.this.f19784a != null) {
                    MsNativeExpressAd.this.f19784a.onNativeAdFailToLoad("", "onAdReady list is null");
                    return;
                }
                return;
            }
            ArrayList arrayList = new ArrayList();
            double d = 0.0d;
            for (int i = 0; i < list.size(); i++) {
                RecyclerAdData recyclerAdData = list.get(i);
                if (recyclerAdData.isNativeExpress()) {
                    msATFeedAd = new MsATExpressAd(this.f19789a, recyclerAdData);
                } else {
                    if (MsNativeExpressAd.this.f19788e == 0) {
                        recyclerAdData.unmute();
                    } else {
                        recyclerAdData.mute();
                    }
                    msATFeedAd = new MsATFeedAd(this.f19789a, recyclerAdData);
                }
                arrayList.add(msATFeedAd);
                if (d == 0.0d) {
                    try {
                        ResultBean data = recyclerAdData.getData();
                        if (data != null) {
                            d = Double.parseDouble(data.getEcpm());
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            if (MsNativeExpressAd.this.f19784a != null) {
                MsNativeExpressAd.this.f19784a.onNativeAdLoadSuccess(arrayList, list.get(0), d);
            }
        }
    }

    public MsNativeExpressAd(boolean z, int i, int i2, MsNativeAd.AdListener adListener) {
        this.f19784a = adListener;
        this.f19786c = z;
        this.f19788e = i2;
        this.f19787d = i;
    }

    @Override // com.anythink.network.meishu.MsNativeAd
    public void destroy() {
        RecyclerMixAdLoader recyclerMixAdLoader = this.f19785b;
        if (recyclerMixAdLoader != null) {
            recyclerMixAdLoader.destroy();
            this.f19785b = null;
        }
    }

    @Override // com.anythink.network.meishu.MsNativeAd
    public void loadAd(Context context, String str, Map<String, Object> map, Map<String, Object> map2) {
        int i = 0;
        try {
            try {
            } catch (Throwable th) {
                th.printStackTrace();
            }
            int i2 = map2.containsKey(ATAdConst.KEY.AD_WIDTH) ? Integer.parseInt(map2.get(ATAdConst.KEY.AD_WIDTH).toString()) : 0;
            try {
                if (map2.containsKey(ATAdConst.KEY.AD_HEIGHT)) {
                    i = Integer.parseInt(map2.get(ATAdConst.KEY.AD_HEIGHT).toString());
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            MsAdSlot.Builder channel = new MsAdSlot.Builder().setPid(str).setChannel(MsATInitManager.CHANNEL);
            if (i2 != 0) {
                channel.setWidth(i2);
            }
            if (i != 0) {
                channel.setHeight(i);
            }
            if (this.f19786c) {
                channel.setFetchCount(1);
            } else {
                channel.setFetchCount(this.f19787d);
            }
            RecyclerMixAdLoader recyclerMixAdLoader = new RecyclerMixAdLoader(context, channel.build(), new C5470a(context));
            this.f19785b = recyclerMixAdLoader;
            recyclerMixAdLoader.loadAd();
        } catch (Exception e) {
            MsNativeAd.AdListener adListener = this.f19784a;
            if (adListener != null) {
                adListener.onNativeAdFailToLoad("", "loadAd with exception:" + e.getMessage());
            }
        }
    }
}
