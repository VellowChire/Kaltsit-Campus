package com.beizi.fusion;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class RewardedVideoAd {

    /* JADX INFO: renamed from: a */
    private C6345km f22696a;

    /* JADX INFO: renamed from: b */
    private String f22697b;

    /* JADX INFO: renamed from: c */
    private String f22698c;

    public RewardedVideoAd(Context context, String str, RewardedVideoAdListener rewardedVideoAdListener, long j, int i) {
        Log.d("BeiZis", " request RewardedVideoAd adUnitId:" + str);
        this.f22696a = new C6345km(context, str, rewardedVideoAdListener, j, i);
    }

    public void destroy() {
        C6345km c6345km = this.f22696a;
        if (c6345km != null) {
            c6345km.m22597Y();
        }
    }

    public String getCustomExtraData() {
        C6345km c6345km = this.f22696a;
        if (c6345km == null) {
            return null;
        }
        return c6345km.m23270r();
    }

    public String getCustomExtraJsonData() {
        C6345km c6345km = this.f22696a;
        if (c6345km == null) {
            return null;
        }
        return c6345km.m23271s();
    }

    public int getECPM() {
        C6345km c6345km = this.f22696a;
        if (c6345km != null) {
            return c6345km.m22598Z();
        }
        return -1;
    }

    public String getExtra() {
        return this.f22698c;
    }

    public String getUserId() {
        return this.f22697b;
    }

    public boolean isLoaded() {
        C6345km c6345km = this.f22696a;
        if (c6345km != null) {
            return c6345km.m22602c0();
        }
        return false;
    }

    public boolean isValid() {
        C6345km c6345km = this.f22696a;
        if (c6345km == null) {
            return false;
        }
        return c6345km.m23223J();
    }

    public void loadAd() {
        C6345km c6345km = this.f22696a;
        if (c6345km != null) {
            c6345km.m22603d0();
        }
    }

    public void sendLossNotificationWithInfo(Map map) {
        C6345km c6345km = this.f22696a;
        if (c6345km == null || map == null) {
            return;
        }
        c6345km.m23248a(map);
    }

    public void sendWinNotificationWithInfo(Map map) {
        C6345km c6345km = this.f22696a;
        if (c6345km == null || map == null) {
            return;
        }
        c6345km.m23252b(map);
    }

    public void setBidResponse(String str) {
        C6345km c6345km = this.f22696a;
        if (c6345km == null) {
            return;
        }
        c6345km.m23265m(str);
    }

    public void setExtra(String str) {
        C6345km c6345km = this.f22696a;
        if (c6345km != null) {
            c6345km.m22604n(str);
        }
    }

    public void setRewardedVideoAdListener(RewardedVideoAdListener rewardedVideoAdListener) {
        C6345km c6345km = this.f22696a;
        if (c6345km != null) {
            c6345km.m23237a(rewardedVideoAdListener);
        }
    }

    public void setSpaceParam(Map<String, Object> map) {
        C6345km c6345km = this.f22696a;
        if (c6345km == null) {
            return;
        }
        c6345km.m23255c(map);
    }

    public void setUserId(String str) {
        C6345km c6345km = this.f22696a;
        if (c6345km != null) {
            c6345km.m22605o(str);
        }
    }

    public void showAd(@NonNull Activity activity) {
        C6345km c6345km = this.f22696a;
        if (c6345km != null) {
            c6345km.m22599a(activity);
        }
    }
}
