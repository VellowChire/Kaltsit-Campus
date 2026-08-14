package com.beizi.fusion;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class InterstitialAd {

    /* JADX INFO: renamed from: a */
    private C6144dg f22692a;

    public InterstitialAd(Context context, String str, InterstitialAdListener interstitialAdListener, long j) {
        this.f22692a = new C6144dg(context, str, interstitialAdListener, j, 0);
    }

    public void destroy() {
        C6144dg c6144dg = this.f22692a;
        if (c6144dg != null) {
            c6144dg.m20713Y();
        }
    }

    public String getCustomExtraData() {
        C6144dg c6144dg = this.f22692a;
        if (c6144dg == null) {
            return null;
        }
        return c6144dg.m23270r();
    }

    public String getCustomExtraJsonData() {
        C6144dg c6144dg = this.f22692a;
        if (c6144dg == null) {
            return null;
        }
        return c6144dg.m23271s();
    }

    public int getECPM() {
        C6144dg c6144dg = this.f22692a;
        if (c6144dg != null) {
            return c6144dg.m20714Z();
        }
        return -1;
    }

    public boolean isLoaded() {
        C6144dg c6144dg = this.f22692a;
        if (c6144dg != null) {
            return c6144dg.m20717a0();
        }
        return false;
    }

    public boolean isValid() {
        C6144dg c6144dg = this.f22692a;
        if (c6144dg == null) {
            return false;
        }
        return c6144dg.m23223J();
    }

    public void loadAd() {
        C6144dg c6144dg = this.f22692a;
        if (c6144dg != null) {
            c6144dg.m20718b0();
        }
    }

    public void sendLossNotificationWithInfo(Map map) {
        C6144dg c6144dg = this.f22692a;
        if (c6144dg == null || map == null) {
            return;
        }
        c6144dg.m23248a(map);
    }

    public void sendWinNotificationWithInfo(Map map) {
        C6144dg c6144dg = this.f22692a;
        if (c6144dg == null || map == null) {
            return;
        }
        c6144dg.m23252b(map);
    }

    public void setAdVersion(int i) {
        C6144dg c6144dg = this.f22692a;
        if (c6144dg != null) {
            c6144dg.m20719c(i);
        }
    }

    public void setBidResponse(String str) {
        C6144dg c6144dg = this.f22692a;
        if (c6144dg == null) {
            return;
        }
        c6144dg.m23265m(str);
    }

    public void setSpaceParam(Map<String, Object> map) {
        C6144dg c6144dg = this.f22692a;
        if (c6144dg == null) {
            return;
        }
        c6144dg.m23255c(map);
    }

    public void showAd(@NonNull Activity activity) {
        C6144dg c6144dg = this.f22692a;
        if (c6144dg != null) {
            c6144dg.m20716a(activity);
        }
    }

    public InterstitialAd(Context context, String str, InterstitialAdListener interstitialAdListener, long j, int i) {
        Log.d("BeiZis", " request InterstitialAd adUnitId:" + str);
        this.f22692a = new C6144dg(context, str, interstitialAdListener, j, i);
    }
}
