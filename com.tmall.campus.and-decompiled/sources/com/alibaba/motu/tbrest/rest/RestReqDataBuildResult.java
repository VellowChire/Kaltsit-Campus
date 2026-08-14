package com.alibaba.motu.tbrest.rest;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class RestReqDataBuildResult {
    public String mPostUrl;
    public Map<String, Object> postReqData;

    public void setReqUrl(String str) {
        this.mPostUrl = str;
    }

    public String getReqUrl() {
        return this.mPostUrl;
    }

    public void setPostReqData(Map<String, Object> map) {
        this.postReqData = map;
    }

    public Map<String, Object> getPostReqData() {
        return this.postReqData;
    }
}
