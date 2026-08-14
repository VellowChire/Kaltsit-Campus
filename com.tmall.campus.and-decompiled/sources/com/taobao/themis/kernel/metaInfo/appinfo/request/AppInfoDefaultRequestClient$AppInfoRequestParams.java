package com.taobao.themis.kernel.metaInfo.appinfo.request;

import com.alibaba.fastjson.JSON;
import com.byazt.p545nl.PluginConstants;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.metaInfo.appinfo.core.requestConfig.AbsAppInfoRequestConfig;
import com.taobao.themis.kernel.network.RequestParams;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class AppInfoDefaultRequestClient$AppInfoRequestParams extends RequestParams {
    AbsAppInfoRequestConfig mParams;

    public AppInfoDefaultRequestClient$AppInfoRequestParams(AbsAppInfoRequestConfig absAppInfoRequestConfig) {
        super(null);
        this.mParams = absAppInfoRequestConfig;
        if (absAppInfoRequestConfig != null && absAppInfoRequestConfig.requestScene == AbsAppInfoRequestConfig.AppInfoRequestScene.PRELOAD) {
            this.api = "mtop.taobao.miniapp.fusion.appinfo.preload.get";
        } else {
            this.api = "mtop.taobao.miniapp.fusion.appinfo.get";
        }
        this.version = "1.0";
        TMSLogger.m78603e("AppInfoDefaultRequestClient", "AppInfoRequestParams mtop api: " + this.api);
    }

    @Override // com.taobao.themis.kernel.network.RequestParams
    public Map<String, Object> toMap() {
        HashMap map = new HashMap();
        map.put("apps", JSON.toJSONString(this.mParams.getRequest()));
        map.put(PluginConstants.KEY_SDK_VERSION, "1.2.0");
        return map;
    }
}
