package com.p1580ut.mini.behavior.config;

import com.alibaba.fastjson.annotation.JSONField;
import com.p1580ut.mini.behavior.module.ModulesConfig;
import com.p1580ut.mini.behavior.trigger.TriggerConfig;
import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public class UTBehaviorConfig implements Serializable {

    @JSONField(name = "module")
    public ModulesConfig modulesConfig;

    @JSONField(name = "t")
    public long timestamp;

    @JSONField(name = "trigger")
    public TriggerConfig triggerConfig;

    /* JADX INFO: renamed from: v */
    @JSONField(name = "v")
    public int f75505v;
}
