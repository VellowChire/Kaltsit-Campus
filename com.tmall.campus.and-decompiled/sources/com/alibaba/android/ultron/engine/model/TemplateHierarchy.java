package com.alibaba.android.ultron.engine.model;

import com.alibaba.fastjson.JSONObject;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TemplateHierarchy implements Serializable {
    public Map<String, Node> nodes;
    public String root;
    public JSONObject structure;

    public static class Node implements Serializable {
        public JSONObject data;
        public JSONObject event;
        public String position;
        public JSONObject style;
        public String tag;
    }
}
