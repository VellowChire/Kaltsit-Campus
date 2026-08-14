package com.alibaba.android.ultron.engine.protocol;

import com.alibaba.fastjson.JSONObject;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Component extends BaseProtocol {
    public Map<String, List<Event>> events;
    public JSONObject fields;

    /* JADX INFO: renamed from: id */
    public String f4363id;
    public String position;
    public String status;
    public Boolean submit;
    public String tag;
    public String type;
}
