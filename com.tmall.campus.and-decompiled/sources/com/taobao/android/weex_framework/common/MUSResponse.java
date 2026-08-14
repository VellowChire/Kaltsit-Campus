package com.taobao.android.weex_framework.common;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class MUSResponse {
    public String errorCode;
    public String errorMsg;
    public Map<String, Object> extendParams;
    public Map<String, List<String>> headers = new HashMap();
    public byte[] originalData;
    public String statusCode;
}
