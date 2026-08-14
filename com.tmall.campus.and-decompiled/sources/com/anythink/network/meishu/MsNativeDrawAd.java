package com.anythink.network.meishu;

import android.content.Context;
import com.anythink.core.api.ATAdConst;
import com.anythink.network.meishu.MsNativeAd;
import com.meishu.sdk.core.p1175ad.MsAdSlot;
import com.meishu.sdk.core.p1175ad.draw.DrawAdEventListener;
import com.meishu.sdk.core.p1175ad.draw.DrawAdLoader;
import com.meishu.sdk.core.p1175ad.draw.IDrawAd;
import com.meishu.sdk.core.utils.AdErrorInfo;
import com.meishu.sdk.core.utils.ResultBean;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MsNativeDrawAd extends MsNativeAd {

    /* JADX INFO: renamed from: a */
    private final MsNativeAd.AdListener f19778a;

    /* JADX INFO: renamed from: b */
    private DrawAdLoader f19779b;

    /* JADX INFO: renamed from: c */
    boolean f19780c;

    /* JADX INFO: renamed from: d */
    private final int f19781d;

    /* JADX INFO: renamed from: com.anythink.network.meishu.MsNativeDrawAd$a */
    public class C5469a implements DrawAdEventListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19782a;

        public C5469a(Context context) {
            this.f19782a = context;
        }

        @Override // com.meishu.sdk.core.p1175ad.IAdEventListener
        public void onAdError(AdErrorInfo adErrorInfo) {
            if (MsNativeDrawAd.this.f19778a != null) {
                MsNativeDrawAd.this.f19778a.onNativeAdFailToLoad(String.valueOf(adErrorInfo.getCode()), adErrorInfo.getMessage());
            }
        }

        @Override // com.meishu.sdk.core.p1175ad.IAdEventListener
        public void onAdReady(IDrawAd iDrawAd) {
            ResultBean data;
            if (iDrawAd == null || iDrawAd.getDrawType() != 2) {
                if (MsNativeDrawAd.this.f19778a != null) {
                    MsNativeDrawAd.this.f19778a.onNativeAdFailToLoad("", "iDrawAd is not express");
                    return;
                }
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(new MsATDrawAd(this.f19782a, iDrawAd));
            try {
                data = iDrawAd.getData();
            } catch (Exception unused) {
            }
            double d = data != null ? Double.parseDouble(data.getEcpm()) : 0.0d;
            if (MsNativeDrawAd.this.f19778a != null) {
                MsNativeDrawAd.this.f19778a.onNativeAdLoadSuccess(arrayList, iDrawAd, d);
            }
        }
    }

    public MsNativeDrawAd(boolean z, int i, MsNativeAd.AdListener adListener) {
        this.f19778a = adListener;
        this.f19780c = z;
        this.f19781d = i;
    }

    @Override // com.anythink.network.meishu.MsNativeAd
    public void destroy() {
        DrawAdLoader drawAdLoader = this.f19779b;
        if (drawAdLoader != null) {
            drawAdLoader.destroy();
            this.f19779b = null;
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
            if (this.f19780c) {
                channel.setFetchCount(1);
            } else {
                channel.setFetchCount(this.f19781d);
            }
            DrawAdLoader drawAdLoader = new DrawAdLoader(context, channel.build(), new C5469a(context));
            this.f19779b = drawAdLoader;
            drawAdLoader.loadAd();
        } catch (Exception e) {
            MsNativeAd.AdListener adListener = this.f19778a;
            if (adListener != null) {
                adListener.onNativeAdFailToLoad("", "loadAd with exception:" + e.getMessage());
            }
        }
    }
}
