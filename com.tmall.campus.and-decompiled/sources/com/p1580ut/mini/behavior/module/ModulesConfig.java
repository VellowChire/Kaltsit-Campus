package com.p1580ut.mini.behavior.module;

import com.alibaba.fastjson.annotation.JSONField;
import com.kuaishou.weapon.p887p0.C13009t;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class ModulesConfig implements Serializable {

    @JSONField(name = C13009t.f54752m)
    public List<Module> moduleList;

    @JSONField(name = "t")
    public long timestamp;

    @JSONField(name = "v")
    public int version;
}
