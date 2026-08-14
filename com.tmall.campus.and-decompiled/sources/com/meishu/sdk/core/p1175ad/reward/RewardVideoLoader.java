package com.meishu.sdk.core.p1175ad.reward;

import android.content.Context;
import android.text.TextUtils;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.C15901a;
import com.meishu.sdk.core.domain.MeishuAdInfo;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.AbstractC15975c;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.p1175ad.AbstractC15903b;
import com.meishu.sdk.core.p1175ad.MsAdSlot;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.platform.p1179ms.reward.C16506b;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class RewardVideoLoader extends AbstractC15903b<InterfaceC15932a> {
    private static final String TAG = "RewardVideoLoader";
    private C15933b rewardVideoAdListenerAdapter;

    public RewardVideoLoader(Context context, MsAdSlot msAdSlot, RewardAdEventListener rewardAdEventListener) {
        if (msAdSlot == null) {
            LogUtil.m71802e(TAG, "MsAdSlot is null");
            return;
        }
        this.accept_ad_width = Integer.valueOf(msAdSlot.getWidth());
        this.accept_ad_height = Integer.valueOf(msAdSlot.getHeight());
        setVideoIsMute(msAdSlot.getIsMute());
        this.channel = msAdSlot.getChannel();
        this.rewardVideoAdListenerAdapter = new C15933b(this, rewardAdEventListener);
        init(context, msAdSlot.getPid(), this.rewardVideoAdListenerAdapter);
    }

    @Override // com.meishu.sdk.core.loader.AbstractC15975c
    public void clearErrorState() {
        C15933b c15933b = this.rewardVideoAdListenerAdapter;
        if (c15933b != null) {
            c15933b.f59795b = false;
            c15933b.f59797d = false;
        }
    }

    @Override // com.meishu.sdk.core.loader.AbstractC15975c
    public InterfaceC15986d createDelegate(SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        if (AdSdk.isTestMode) {
            setVideoIsMute(meishuAdInfo.isVideoMute());
        }
        if (sdkAdInfo != null) {
            return !TextUtils.isEmpty(sdkAdInfo.getCls()) ? C15901a.m71656a("CUSTOM").rewardLoader(this, sdkAdInfo, meishuAdInfo) : C15901a.m71656a(sdkAdInfo.getSdk()).rewardLoader(this, sdkAdInfo, meishuAdInfo);
        }
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15903b
    public InterfaceC15986d createMeishuAdDelegateInternal(C16233f c16233f) {
        if (AdSdk.isTestMode) {
            setVideoIsMute(c16233f.f60683A);
        }
        return new C16506b(this, c16233f);
    }

    public void loadAd(String str) {
        HashMap map = new HashMap();
        map.put(AbstractC15975c.KEY_TOKEN, str);
        super.loadAd(map);
    }
}
