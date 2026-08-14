package com.anythink.network.octopus;

import android.content.Context;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.octopus.p1218ad.IBidding;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ZyATNativeAd {

    public interface AdListener {
        void onNativeAdFailToLoad(String str, String str2);

        void onNativeAdLoadSuccess(List<CustomNativeAd> list, IBidding iBidding, double d);
    }

    public abstract void destroy();

    public abstract void loadAd(Context context, String str, Map<String, Object> map, Map<String, Object> map2);
}
