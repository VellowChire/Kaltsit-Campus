package com.meishu.sdk.core.p1175ad.banner;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.meishu.sdk.core.C15901a;
import com.meishu.sdk.core.domain.MeishuAdInfo;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.AbstractC15975c;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.p1175ad.MsAdSlot;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.meishu_ad.banner.C16188a;
import com.meishu.sdk.platform.p1179ms.banner.C16463b;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class BannerAdLoader extends AbstractC15975c<InterfaceC15905b> {
    private static final String TAG = "BannerAdLoader";
    private Integer acceptHeight;
    private Integer acceptWidth;
    private C15906c bannerAdListenerAdapter;

    public BannerAdLoader(Activity activity, MsAdSlot msAdSlot, BannerAdEventListener bannerAdEventListener) {
        if (msAdSlot == null) {
            LogUtil.m71802e(TAG, "MsAdSlot is null");
            return;
        }
        this.acceptWidth = Integer.valueOf(msAdSlot.getWidth());
        this.acceptHeight = Integer.valueOf(msAdSlot.getHeight());
        this.accept_ad_width = Integer.valueOf(msAdSlot.getWidth());
        this.accept_ad_height = Integer.valueOf(msAdSlot.getHeight());
        this.channel = msAdSlot.getChannel();
        this.bannerAdListenerAdapter = new C15906c(this, bannerAdEventListener);
        init(activity, msAdSlot.getPid(), this.bannerAdListenerAdapter);
    }

    @Override // com.meishu.sdk.core.loader.AbstractC15975c
    public void clearErrorState() {
        C15906c c15906c = this.bannerAdListenerAdapter;
        if (c15906c != null) {
            c15906c.f59774b = false;
            c15906c.f59775c = false;
        }
    }

    @Override // com.meishu.sdk.core.loader.AbstractC15975c
    public InterfaceC15986d createDelegate(SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        if (sdkAdInfo != null) {
            return !TextUtils.isEmpty(sdkAdInfo.getCls()) ? C15901a.m71656a("CUSTOM").bannerLoader(this, sdkAdInfo, meishuAdInfo) : C15901a.m71656a(sdkAdInfo.getSdk()).bannerLoader(this, sdkAdInfo, meishuAdInfo);
        }
        return null;
    }

    @Override // com.meishu.sdk.core.loader.AbstractC15975c
    public InterfaceC15986d createMeishuAdDelegate(Context context, MeishuAdInfo meishuAdInfo) {
        return new C16463b(this, C16188a.this);
    }

    public Integer getAcceptHeight() {
        return this.acceptHeight;
    }

    public Integer getAcceptWidth() {
        return this.acceptWidth;
    }

    public void loadAd(String str) {
        HashMap map = new HashMap();
        map.put(AbstractC15975c.KEY_TOKEN, str);
        super.loadAd(map);
    }
}
