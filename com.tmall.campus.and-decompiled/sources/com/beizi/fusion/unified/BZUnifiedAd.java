package com.beizi.fusion.unified;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.beizi.fusion.C6187f3;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class BZUnifiedAd {
    private int mAdType;
    private C6187f3 mBZUnifiedManager;
    private String mSpaceId;
    private int mTimeout;

    public BZUnifiedAd(Context context, BZBZUnifiedAdRequestParameters bZBZUnifiedAdRequestParameters, BZUnifiedAdListener bZUnifiedAdListener) {
        this.mSpaceId = null;
        this.mTimeout = 5000;
        this.mAdType = 0;
        if (bZBZUnifiedAdRequestParameters != null) {
            this.mSpaceId = bZBZUnifiedAdRequestParameters.getSpaceId();
            this.mTimeout = bZBZUnifiedAdRequestParameters.getTimeout();
            this.mAdType = bZBZUnifiedAdRequestParameters.getAdType();
        }
        this.mBZUnifiedManager = new C6187f3(context, this.mSpaceId, this.mTimeout, this.mAdType, bZUnifiedAdListener);
    }

    public void adsInteractiveActions(BZUnifiedAdActionData bZUnifiedAdActionData) {
        C6187f3 c6187f3 = this.mBZUnifiedManager;
        if (c6187f3 == null) {
            return;
        }
        c6187f3.m21137a(bZUnifiedAdActionData);
    }

    public void destroy() {
        C6187f3 c6187f3 = this.mBZUnifiedManager;
        if (c6187f3 == null) {
            return;
        }
        c6187f3.m21134Y();
    }

    public String getCustomExtraJsonData() {
        C6187f3 c6187f3 = this.mBZUnifiedManager;
        if (c6187f3 == null) {
            return null;
        }
        return c6187f3.m23271s();
    }

    public boolean isValid() {
        C6187f3 c6187f3 = this.mBZUnifiedManager;
        if (c6187f3 == null) {
            return false;
        }
        return c6187f3.m23223J();
    }

    public void loadAd() {
        C6187f3 c6187f3 = this.mBZUnifiedManager;
        if (c6187f3 != null) {
            c6187f3.m21135Z();
        }
    }

    public void notifyVideoPlayProgress(int i) {
        C6187f3 c6187f3 = this.mBZUnifiedManager;
        if (c6187f3 == null) {
            return;
        }
        c6187f3.m21138c(i);
    }

    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list) {
        C6187f3 c6187f3 = this.mBZUnifiedManager;
        if (c6187f3 == null) {
            return;
        }
        c6187f3.m21136a(viewGroup, list);
    }

    public void sendLossNotificationWithInfo(Map map) {
        C6187f3 c6187f3 = this.mBZUnifiedManager;
        if (c6187f3 == null || map == null) {
            return;
        }
        c6187f3.m23248a(map);
    }

    public void sendWinNotificationWithInfo(Map map) {
        C6187f3 c6187f3 = this.mBZUnifiedManager;
        if (c6187f3 == null || map == null) {
            return;
        }
        c6187f3.m23252b(map);
    }

    public void setBidResponse(String str) {
        if (this.mBZUnifiedManager == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.mBZUnifiedManager.m23265m(str);
    }

    public void setSpaceParam(Map<String, Object> map) {
        C6187f3 c6187f3 = this.mBZUnifiedManager;
        if (c6187f3 == null) {
            return;
        }
        c6187f3.m23255c(map);
    }
}
