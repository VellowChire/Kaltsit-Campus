package com.beizi.fusion;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class UnifiedCustomAd {

    /* JADX INFO: renamed from: a */
    private C6448np f22702a;

    public UnifiedCustomAd(Context context, String str, NativeAdListener nativeAdListener, long j, int i) {
        this.f22702a = new C6448np(context, str, nativeAdListener, j, i);
    }

    public void destroy() {
        C6448np c6448np = this.f22702a;
        if (c6448np != null) {
            c6448np.m23441Y();
        }
    }

    public String getCustomExtraData() {
        C6448np c6448np = this.f22702a;
        if (c6448np == null) {
            return null;
        }
        return c6448np.m23270r();
    }

    public String getCustomExtraJsonData() {
        C6448np c6448np = this.f22702a;
        if (c6448np == null) {
            return null;
        }
        return c6448np.m23271s();
    }

    public boolean isLoaded() {
        C6448np c6448np = this.f22702a;
        if (c6448np != null) {
            return c6448np.m23442Z();
        }
        return false;
    }

    public boolean isValid() {
        C6448np c6448np = this.f22702a;
        if (c6448np == null) {
            return false;
        }
        return c6448np.m23223J();
    }

    public void loadAd() {
        C6448np c6448np = this.f22702a;
        if (c6448np != null) {
            c6448np.m23444a0();
        }
    }

    public void resume() {
        C6448np c6448np = this.f22702a;
        if (c6448np != null) {
            c6448np.m23445b0();
        }
    }

    public void sendLossNotificationWithInfo(Map map) {
        C6448np c6448np = this.f22702a;
        if (c6448np == null || map == null) {
            return;
        }
        c6448np.m23248a(map);
    }

    public void sendWinNotificationWithInfo(Map map) {
        C6448np c6448np = this.f22702a;
        if (c6448np == null || map == null) {
            return;
        }
        c6448np.m23252b(map);
    }

    public void setBidResponse(String str) {
        C6448np c6448np = this.f22702a;
        if (c6448np == null) {
            return;
        }
        c6448np.m23265m(str);
    }

    public void setSpaceParam(Map<String, Object> map) {
        C6448np c6448np = this.f22702a;
        if (c6448np == null) {
            return;
        }
        c6448np.m23255c(map);
    }

    public void showAd(@NonNull Activity activity) {
        C6448np c6448np = this.f22702a;
        if (c6448np != null) {
            c6448np.m23443a(activity);
        }
    }
}
