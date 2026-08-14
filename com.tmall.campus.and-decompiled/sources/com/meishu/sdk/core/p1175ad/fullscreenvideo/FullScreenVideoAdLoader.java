package com.meishu.sdk.core.p1175ad.fullscreenvideo;

import android.app.Activity;
import android.text.TextUtils;
import com.meishu.sdk.core.C15901a;
import com.meishu.sdk.core.domain.MeishuAdInfo;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.AbstractC15975c;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.p1175ad.AbstractC15903b;
import com.meishu.sdk.core.p1175ad.MsAdSlot;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.platform.p1179ms.fullscreenvideo.C16476a;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class FullScreenVideoAdLoader extends AbstractC15903b<InterfaceC15913c> {
    public static final String KEY_HEIGHT = "KEY_HEIGHT";
    public static final String KEY_WIDTH = "KEY_WIDTH";
    private static final String TAG = "FullScreenVideoAdLoader";
    private C15911a fullScreenAdListenerAdapter;

    public FullScreenVideoAdLoader(Activity activity, MsAdSlot msAdSlot, FullScreenAdEventListener fullScreenAdEventListener) {
        if (msAdSlot == null) {
            LogUtil.m71802e(TAG, "MsAdSlot is null");
            return;
        }
        this.accept_ad_width = Integer.valueOf(msAdSlot.getWidth());
        this.accept_ad_height = Integer.valueOf(msAdSlot.getHeight());
        this.channel = msAdSlot.getChannel();
        this.fullScreenAdListenerAdapter = new C15911a(this, fullScreenAdEventListener);
        init(activity, msAdSlot.getPid(), this.fullScreenAdListenerAdapter);
    }

    @Override // com.meishu.sdk.core.loader.AbstractC15975c
    public void clearErrorState() {
        C15911a c15911a = this.fullScreenAdListenerAdapter;
        if (c15911a != null) {
            c15911a.f59780b = false;
            c15911a.f59781c = false;
        }
    }

    @Override // com.meishu.sdk.core.loader.AbstractC15975c
    public InterfaceC15986d createDelegate(SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        if (sdkAdInfo != null) {
            return !TextUtils.isEmpty(sdkAdInfo.getCls()) ? C15901a.m71656a("CUSTOM").fullScreenVideoLoader(this, sdkAdInfo, meishuAdInfo) : C15901a.m71656a(sdkAdInfo.getSdk()).fullScreenVideoLoader(this, sdkAdInfo, meishuAdInfo);
        }
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15903b
    public InterfaceC15986d createMeishuAdDelegateInternal(C16233f c16233f) {
        return new C16476a(this, c16233f);
    }

    public void loadAd(float f, float f2) {
        HashMap map = new HashMap();
        map.put("KEY_WIDTH", Float.valueOf(f));
        map.put("KEY_HEIGHT", Float.valueOf(f2));
        loadAd(map);
    }

    public void loadAd(String str) {
        HashMap map = new HashMap();
        map.put(AbstractC15975c.KEY_TOKEN, str);
        super.loadAd(map);
    }
}
