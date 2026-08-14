package com.taobao.android.weex_ability.mtop;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class MtopServerParams {
    public String api;
    public String bizTopic;
    public String dataString;
    public String dataType;
    public boolean ecode;
    public boolean isHttps;
    public String mpHost;
    public boolean post;
    public String sessionOption;
    public long timer;
    public String ttid;
    public String type;

    /* JADX INFO: renamed from: v */
    public String f71274v;
    public int wuaFlag = -1;
    private Map<String, String> dataMap = new HashMap();
    private Map<String, String> headers = null;

    public Map<String, String> getDataMap() {
        return this.dataMap;
    }

    public void addData(String str, String str2) {
        this.dataMap.put(str, str2);
    }

    public void addHeader(String str, String str2) {
        if (this.headers == null) {
            this.headers = new HashMap();
        }
        this.headers.put(str, str2);
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }
}
