package com.beizi.fusion;

import android.content.Context;
import android.util.Log;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class NativeUnifiedAd {

    /* JADX INFO: renamed from: a */
    private C6664vi f22694a;

    public NativeUnifiedAd(Context context, String str, NativeUnifiedAdListener nativeUnifiedAdListener, long j, int i) {
        Log.d("BeiZis", " request NativeUnifiedAd adUnitId:" + str);
        this.f22694a = new C6664vi(context, str, nativeUnifiedAdListener, j, i);
    }

    public void destroy() {
        C6664vi c6664vi = this.f22694a;
        if (c6664vi != null) {
            c6664vi.m25024Y();
        }
    }

    public String getCustomExtraData() {
        C6664vi c6664vi = this.f22694a;
        if (c6664vi == null) {
            return null;
        }
        return c6664vi.m23270r();
    }

    public String getCustomExtraJsonData() {
        C6664vi c6664vi = this.f22694a;
        if (c6664vi == null) {
            return null;
        }
        return c6664vi.m23271s();
    }

    public int getECPM() {
        C6664vi c6664vi = this.f22694a;
        if (c6664vi != null) {
            return c6664vi.m25025Z();
        }
        return -1;
    }

    public boolean isLoaded() {
        C6664vi c6664vi = this.f22694a;
        if (c6664vi != null) {
            return c6664vi.m25026a0();
        }
        return false;
    }

    public boolean isValid() {
        C6664vi c6664vi = this.f22694a;
        if (c6664vi == null) {
            return false;
        }
        return c6664vi.m23223J();
    }

    public void loadAd() {
        C6664vi c6664vi = this.f22694a;
        if (c6664vi != null) {
            c6664vi.m25028b0();
        }
    }

    public void resume() {
        C6664vi c6664vi = this.f22694a;
        if (c6664vi != null) {
            c6664vi.m25030c0();
        }
    }

    public void sendLossNotificationWithInfo(Map map) {
        C6664vi c6664vi = this.f22694a;
        if (c6664vi == null || map == null) {
            return;
        }
        c6664vi.m23248a(map);
    }

    public void sendWinNotificationWithInfo(Map map) {
        C6664vi c6664vi = this.f22694a;
        if (c6664vi == null || map == null) {
            return;
        }
        c6664vi.m23252b(map);
    }

    public void setBidResponse(String str) {
        C6664vi c6664vi = this.f22694a;
        if (c6664vi == null) {
            return;
        }
        c6664vi.m23265m(str);
    }

    public void setHideAdLogo(boolean z) {
        C6664vi c6664vi = this.f22694a;
        if (c6664vi != null) {
            c6664vi.m25027b(z);
        }
    }

    public void setHideDownloadInfo(boolean z) {
        C6664vi c6664vi = this.f22694a;
        if (c6664vi != null) {
            c6664vi.m25029c(z);
        }
    }

    public void setSpaceParam(Map<String, Object> map) {
        C6664vi c6664vi = this.f22694a;
        if (c6664vi == null) {
            return;
        }
        c6664vi.m23255c(map);
    }
}
