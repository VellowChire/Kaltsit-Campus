package com.p1580ut.mini.behavior.module;

import com.alibaba.fastjson.annotation.JSONField;
import com.p1580ut.mini.behavior.data.Data;
import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public class Module implements Serializable {

    @JSONField(name = "ds")
    public Data data;

    @JSONField(name = "n")
    public String name;
}
