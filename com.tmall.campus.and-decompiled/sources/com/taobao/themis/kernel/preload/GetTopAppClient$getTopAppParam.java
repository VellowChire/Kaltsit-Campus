package com.taobao.themis.kernel.preload;

import com.taobao.themis.kernel.network.RequestParams;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class GetTopAppClient$getTopAppParam extends RequestParams {
    public GetTopAppClient$getTopAppParam(String str) {
        super(str);
        this.api = "mtop.taobao.miniapp.top.get";
        this.version = "1.0";
    }

    @Override // com.taobao.themis.kernel.network.RequestParams
    public Map<String, Object> toMap() {
        HashMap map = new HashMap();
        map.put("client_code", "taobao");
        return map;
    }
}
