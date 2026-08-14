package com.beizi.fusion;

import android.content.Context;
import android.util.Log;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class NativeAd {

    /* JADX INFO: renamed from: a */
    private C6469oi f22693a;

    public NativeAd(Context context, String str, NativeAdListener nativeAdListener, long j, int i) {
        Log.d("BeiZis", " request NativeAd adUnitId:" + str);
        this.f22693a = new C6469oi(context, str, nativeAdListener, j, i);
    }

    public void destroy() {
        C6469oi c6469oi = this.f22693a;
        if (c6469oi != null) {
            c6469oi.m23512Y();
        }
    }

    public String getCustomExtraData() {
        C6469oi c6469oi = this.f22693a;
        if (c6469oi == null) {
            return null;
        }
        return c6469oi.m23270r();
    }

    public String getCustomExtraJsonData() {
        C6469oi c6469oi = this.f22693a;
        if (c6469oi == null) {
            return null;
        }
        return c6469oi.m23271s();
    }

    public int getECPM() {
        C6469oi c6469oi = this.f22693a;
        if (c6469oi != null) {
            return c6469oi.m23513Z();
        }
        return -1;
    }

    public boolean isValid() {
        C6469oi c6469oi = this.f22693a;
        if (c6469oi == null) {
            return false;
        }
        return c6469oi.m23223J();
    }

    public void loadAd(float f, float f2) {
        C6469oi c6469oi = this.f22693a;
        if (c6469oi != null) {
            c6469oi.m23514a(f, f2);
        }
    }

    public void pause() {
        C6469oi c6469oi = this.f22693a;
        if (c6469oi != null) {
            c6469oi.m23515a0();
        }
    }

    public void resume() {
        C6469oi c6469oi = this.f22693a;
        if (c6469oi != null) {
            c6469oi.m23516b0();
        }
    }

    public void sendLossNotificationWithInfo(Map map) {
        C6469oi c6469oi = this.f22693a;
        if (c6469oi == null || map == null) {
            return;
        }
        c6469oi.m23248a(map);
    }

    public void sendWinNotificationWithInfo(Map map) {
        C6469oi c6469oi = this.f22693a;
        if (c6469oi == null || map == null) {
            return;
        }
        c6469oi.m23252b(map);
    }

    public void setBidResponse(String str) {
        C6469oi c6469oi = this.f22693a;
        if (c6469oi == null) {
            return;
        }
        c6469oi.m23265m(str);
    }

    public void setSpaceParam(Map<String, Object> map) {
        C6469oi c6469oi = this.f22693a;
        if (c6469oi == null) {
            return;
        }
        c6469oi.m23255c(map);
    }
}
