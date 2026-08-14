package com.p1580ut.mini.mtop;

import com.alibaba.fastjson.annotation.JSONField;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.kuaishou.weapon.p887p0.C13009t;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
class UTMtopConfig implements Serializable {

    @JSONField(name = C13009t.f54740a)
    public String key;

    @JSONField(name = LiveConfigKey.MEDIUM)
    public String method;

    @JSONField(name = "n")
    public String name;

    @JSONField(name = "c")
    public List<UTMtopPageValue> pageValueList;

    @JSONField(name = "sp")
    public String separator;

    @JSONField(name = "t")
    public List<Integer> targetList;
}
