package com.taobao.themis.kernel.metaInfo.appinfo.cacheConfig;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class AppInfoCacheConfig$ExpireConfig implements Serializable {
    public String appId;
    public boolean expired = true;
    public String strategy;
    public long timeStamp;
}
