package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.cache;

import androidx.annotation.Nullable;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class AdCacheModel extends ASNPJsonResponseModel {
    public static final int CACHE_DISABLE = 0;
    public static final int CACHE_ENABLE = 1;

    @InterfaceC6439ng(key = "advanceTime")
    private long advanceTime;

    @InterfaceC6439ng(key = "batchFetchCount")
    private int batchFetchCount;

    @InterfaceC6439ng(key = "cacheMaxQty")
    private int cacheMaxQty;

    @InterfaceC6439ng(key = "cacheRefreshInterval")
    private long cacheRefreshInterval;

    @InterfaceC6439ng(key = "enable")
    private int enable;

    @InterfaceC6439ng(key = HiAnalyticsConstant.HaKey.BI_KEY_WAITTIME)
    private long localWaitTime;

    @InterfaceC6439ng(key = "priorityMode")
    private int priorityMode;

    public AdCacheModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && hashCode() == ((AdCacheModel) obj).hashCode();
    }

    public long getAdvanceTime() {
        return this.advanceTime;
    }

    public int getBatchFetchCount() {
        return this.batchFetchCount;
    }

    public int getCacheMaxQty() {
        return this.cacheMaxQty;
    }

    public long getCacheRefreshInterval() {
        return this.cacheRefreshInterval;
    }

    public int getEnable() {
        return this.enable;
    }

    public long getLocalWaitTime() {
        return this.localWaitTime;
    }

    public int getPriorityMode() {
        return this.priorityMode;
    }

    public int hashCode() {
        JSONObject jSONObject = this.mJsonObject;
        if (jSONObject == null) {
            return 0;
        }
        return jSONObject.toString().hashCode();
    }
}
