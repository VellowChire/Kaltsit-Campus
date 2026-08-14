package com.taobao.themis.kernel.metaInfo.appinfo.storage;

import com.alibaba.ariver.resource.api.models.AppModel;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class AppInfoDao implements Serializable {
    public String appId;
    public AppModel appInfo;
    public String extra;

    /* JADX INFO: renamed from: id */
    public Long f71327id;
    public long lastRequestTimeStamp;
    public long lastUsedTimeStamp;
    public String templateId;
    public String type;
    public String version;
}
