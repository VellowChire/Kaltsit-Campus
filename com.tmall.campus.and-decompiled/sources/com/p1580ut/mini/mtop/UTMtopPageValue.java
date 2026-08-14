package com.p1580ut.mini.mtop;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
class UTMtopPageValue implements Serializable {

    @JSONField(name = "pg")
    public String page;

    @JSONField(name = "v")
    public List<String> valueList;
}
