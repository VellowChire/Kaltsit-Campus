package com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db;

import com.beizi.fusion.AbstractC6389ma;
import com.beizi.fusion.InterfaceC6357l6;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class AdvertCacheDBModel extends AbstractC6389ma {
    public static final String COLUMN_CACHE_DATA = "cacheData";
    public static final String COLUMN_CACHE_ECPM = "ecpm";
    public static final String COLUMN_CACHE_KEY = "cacheKey";
    public static final String COLUMN_CACHE_STATUS = "status";
    public static final String COLUMN_CACHE_TIME = "cacheTime";
    public static final String COLUMN_EXPIRE_TIME = "expireTime";

    @InterfaceC6357l6(column = COLUMN_CACHE_DATA)
    private String cacheData;

    @InterfaceC6357l6(column = "ecpm", encode = false)
    private String cacheEcpm;

    @InterfaceC6357l6(column = COLUMN_CACHE_KEY, encode = false)
    private String cacheKey;

    @InterfaceC6357l6(column = "status", encode = false)
    private String cacheStatus;

    @InterfaceC6357l6(column = COLUMN_CACHE_TIME, encode = false)
    private String cacheTime;

    @InterfaceC6357l6(column = COLUMN_EXPIRE_TIME, encode = false)
    private String expireTime;

    public String getCacheData() {
        return this.cacheData;
    }

    public void setCacheData(String str) {
        this.cacheData = str;
    }

    public void setCacheEcpm(String str) {
        this.cacheEcpm = str;
    }

    public void setCacheKey(String str) {
        this.cacheKey = str;
    }

    public void setCacheStatus(String str) {
        this.cacheStatus = str;
    }

    public void setCacheTime(String str) {
        this.cacheTime = str;
    }

    public void setExpireTime(String str) {
        this.expireTime = str;
    }
}
