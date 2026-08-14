package com.taobao.themis.kernel.plugininfo.request;

import com.alibaba.fastjson.JSONObject;
import com.taobao.themis.kernel.network.RequestParams;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class PluginDefaultSyncRequestClient$PluginRequestParam extends RequestParams {
    private String loadType;
    private String params;
    private String scene;
    private Map<String, String> templateParam;

    public PluginDefaultSyncRequestClient$PluginRequestParam(String str, String str2, Map<String, String> map, JSONObject jSONObject) {
        String string;
        super(str);
        this.scene = "default";
        this.loadType = "default";
        this.params = str2;
        this.api = "mtop.taobao.miniapp.dynamic.plugin.get";
        this.needLogin = false;
        this.version = "1.0";
        this.templateParam = map;
        if (jSONObject == null) {
            string = "default";
        } else {
            string = jSONObject.getString("scene");
        }
        this.scene = string;
        this.loadType = jSONObject != null ? jSONObject.getString("loadType") : "default";
    }

    @Override // com.taobao.themis.kernel.network.RequestParams
    public Map<String, Object> toMap() {
        HashMap map = new HashMap();
        map.put("params", this.params);
        map.putAll(this.templateParam);
        map.put("scene", this.scene);
        map.put("loadType", this.loadType);
        return map;
    }
}
