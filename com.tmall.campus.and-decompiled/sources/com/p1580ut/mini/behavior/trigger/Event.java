package com.p1580ut.mini.behavior.trigger;

import com.alibaba.fastjson.annotation.JSONField;
import com.p1580ut.mini.behavior.data.Data;
import com.p1580ut.mini.behavior.data.DataType;
import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public class Event implements Serializable {

    @JSONField(name = "ds")
    public Data data;

    @JSONField(name = "t")
    public String type = DataType.Event.getValue();
}
