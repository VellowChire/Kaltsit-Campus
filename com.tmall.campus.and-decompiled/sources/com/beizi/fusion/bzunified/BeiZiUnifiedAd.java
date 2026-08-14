package com.beizi.fusion.bzunified;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.C6538r4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class BeiZiUnifiedAd {
    private C6538r4 mBeiZiUnifiedManager;
    private String mSpaceId;
    private int mTimeout;

    public BeiZiUnifiedAd(Context context, BeiZiUnifiedAdRequestParameters beiZiUnifiedAdRequestParameters, BeiZiUnifiedAdListener beiZiUnifiedAdListener) {
        this.mSpaceId = null;
        this.mTimeout = 5000;
        if (beiZiUnifiedAdRequestParameters != null) {
            this.mSpaceId = beiZiUnifiedAdRequestParameters.getSpaceId();
            this.mTimeout = beiZiUnifiedAdRequestParameters.getTimeout();
        }
        this.mBeiZiUnifiedManager = new C6538r4(context, this.mSpaceId, this.mTimeout, beiZiUnifiedAdListener);
    }

    public void destroy() {
        C6538r4 c6538r4 = this.mBeiZiUnifiedManager;
        if (c6538r4 == null) {
            return;
        }
        c6538r4.m24076Y();
    }

    public String getCustomExtraData() {
        C6538r4 c6538r4 = this.mBeiZiUnifiedManager;
        if (c6538r4 == null) {
            return null;
        }
        return c6538r4.m23270r();
    }

    public String getCustomExtraJsonData() {
        C6538r4 c6538r4 = this.mBeiZiUnifiedManager;
        if (c6538r4 == null) {
            return null;
        }
        return c6538r4.m23271s();
    }

    public boolean isLoaded() {
        C6538r4 c6538r4 = this.mBeiZiUnifiedManager;
        if (c6538r4 != null) {
            return c6538r4.m24077Z();
        }
        return false;
    }

    public boolean isValid() {
        C6538r4 c6538r4 = this.mBeiZiUnifiedManager;
        if (c6538r4 == null) {
            return false;
        }
        return c6538r4.m23223J();
    }

    public void loadAd() {
        C6538r4 c6538r4 = this.mBeiZiUnifiedManager;
        if (c6538r4 != null) {
            c6538r4.m24078a0();
        }
    }

    public void sendLossNotificationWithInfo(Map map) {
        C6538r4 c6538r4 = this.mBeiZiUnifiedManager;
        if (c6538r4 == null || map == null) {
            return;
        }
        c6538r4.m23248a(map);
    }

    public void sendWinNotificationWithInfo(Map map) {
        C6538r4 c6538r4 = this.mBeiZiUnifiedManager;
        if (c6538r4 == null || map == null) {
            return;
        }
        c6538r4.m23252b(map);
    }

    public void setBidResponse(String str) {
        if (this.mBeiZiUnifiedManager == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.mBeiZiUnifiedManager.m23265m(str);
    }

    public void setSpaceParam(Map<String, Object> map) {
        C6538r4 c6538r4 = this.mBeiZiUnifiedManager;
        if (c6538r4 == null) {
            return;
        }
        c6538r4.m23255c(map);
    }
}
