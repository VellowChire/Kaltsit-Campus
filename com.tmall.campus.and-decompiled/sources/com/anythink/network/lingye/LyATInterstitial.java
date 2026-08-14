package com.anythink.network.lingye;

import android.app.Activity;
import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class LyATInterstitial {

    public interface AdListener {
        void onAdClicked();

        void onAdClosed();

        void onAdFailedToLoad(String str, String str2);

        void onAdFailedToPLay(String str, String str2);

        void onAdLoaded(Object obj);

        void onAdShown();

        void onAdVideoEnd();

        void onAdVideoStart();
    }

    public abstract void destroy();

    public abstract boolean isReady();

    public abstract void loadAd(Context context, String str, Map<String, Object> map);

    public abstract void showAd(Activity activity);
}
