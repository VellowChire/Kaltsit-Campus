package com.p1580ut.mini.behavior.data;

import com.alibaba.fastjson.annotation.JSONField;
import com.kuaishou.weapon.p887p0.C13009t;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class Data implements Serializable {

    @JSONField(name = "d")
    public List<Data> dataList;

    @JSONField(name = C13009t.f54740a)
    public String key;

    @JSONField(name = "op")
    public String operator;

    @JSONField(name = "v")
    public Object value;
}
