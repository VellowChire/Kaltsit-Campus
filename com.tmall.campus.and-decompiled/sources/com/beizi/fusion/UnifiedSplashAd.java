package com.beizi.fusion;

import android.content.Context;
import android.util.Log;
import android.view.ViewGroup;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class UnifiedSplashAd {

    /* JADX INFO: renamed from: a */
    private C6559rp f22703a;

    public UnifiedSplashAd(Context context, String str, UnifiedSplashAdListener unifiedSplashAdListener, long j) {
        Log.d("BeiZis", " request UnifiedSplashAd adUnitId:" + str);
        this.f22703a = new C6559rp(context, str, unifiedSplashAdListener, j);
    }

    public void adsInteractiveActions(UnifiedSplashActionData unifiedSplashActionData) {
        C6559rp c6559rp = this.f22703a;
        if (c6559rp != null) {
            c6559rp.m24334a(unifiedSplashActionData);
        }
    }

    public void destroy() {
        C6559rp c6559rp = this.f22703a;
        if (c6559rp != null) {
            c6559rp.m24332Y();
        }
    }

    public String getCustomExtraData() {
        C6559rp c6559rp = this.f22703a;
        if (c6559rp == null) {
            return null;
        }
        return c6559rp.m23270r();
    }

    public String getCustomExtraJsonData() {
        C6559rp c6559rp = this.f22703a;
        if (c6559rp == null) {
            return null;
        }
        return c6559rp.m23271s();
    }

    public int getECPM() {
        C6559rp c6559rp = this.f22703a;
        if (c6559rp != null) {
            return c6559rp.m24333Z();
        }
        return -1;
    }

    public boolean isValid() {
        C6559rp c6559rp = this.f22703a;
        if (c6559rp == null) {
            return false;
        }
        return c6559rp.m23223J();
    }

    public void loadAd() {
        C6559rp c6559rp = this.f22703a;
        if (c6559rp != null) {
            c6559rp.m24335a0();
        }
    }

    public void sendLossNotificationWithInfo(Map map) {
        C6559rp c6559rp = this.f22703a;
        if (c6559rp == null || map == null) {
            return;
        }
        c6559rp.m23248a(map);
    }

    public void sendWinNotificationWithInfo(Map map) {
        C6559rp c6559rp = this.f22703a;
        if (c6559rp == null || map == null) {
            return;
        }
        c6559rp.m23252b(map);
    }

    public void setBidResponse(String str) {
        C6559rp c6559rp = this.f22703a;
        if (c6559rp == null) {
            return;
        }
        c6559rp.m23265m(str);
    }

    public void setSpaceParam(Map<String, Object> map) {
        C6559rp c6559rp = this.f22703a;
        if (c6559rp == null) {
            return;
        }
        c6559rp.m23255c(map);
    }

    public void showAd(ViewGroup viewGroup) {
        C6559rp c6559rp = this.f22703a;
        if (c6559rp != null) {
            c6559rp.m24336c(viewGroup);
        }
    }
}
