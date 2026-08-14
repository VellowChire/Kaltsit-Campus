package com.taobao.themis.kernel.plugininfo.storage;

import com.alibaba.ariver.resource.api.models.PluginModel;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class PluginInfoDao implements Serializable {
    public String extra;

    /* JADX INFO: renamed from: id */
    public long f71331id;
    public long lastRequestTimeStamp;
    public long lastUsedTimeStamp;
    public String pluginId;
    public PluginModel pluginInfo;
    public String type;
    public String version;
}
