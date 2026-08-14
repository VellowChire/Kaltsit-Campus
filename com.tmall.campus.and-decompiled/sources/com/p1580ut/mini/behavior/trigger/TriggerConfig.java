package com.p1580ut.mini.behavior.trigger;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class TriggerConfig implements Serializable {

    @JSONField(name = "ena")
    public int enableSample;

    @JSONField(name = "s")
    public List<Scene> sceneList;

    @JSONField(name = "t")
    public long timestamp;

    @JSONField(name = "v")
    public int version;
}
