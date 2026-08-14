package com.alibaba.android.ultron.engine.model;

import com.alibaba.fastjson.JSONObject;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TemplateComponent implements Serializable {
    public List<TemplateComponent> children;
    public JSONObject data;
    public JSONObject event;
    public String filter;
    public Map<String, String> frontComponentAddress;
    public Long frontComponentId;
    public Map<String, String> frontComponentMD5;
    public String frontComponentName;
    public String frontComponentVersion;

    /* JADX INFO: renamed from: id */
    public Long f4362id;
    public String name;
    public String rule;
    public Long ruleId;
    public JSONObject style;
    public String tag;
    public Long templateId;
    public String type;
}
