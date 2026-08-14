package com.p1580ut.mini.behavior.trigger;

import com.alibaba.fastjson.annotation.JSONField;
import com.anythink.core.common.p115b.C4541e;
import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public class Scene implements Serializable {

    @JSONField(name = "c")
    public String condition;

    @JSONField(name = "ena")
    public int enableSample;

    @JSONField(name = C4541e.f11120a)
    public Event event;

    @JSONField(name = "n")
    public String name;
}
