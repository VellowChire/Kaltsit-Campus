package com.taobao.themis.kernel.metaInfo.appinfo.core.callback;

import com.alibaba.ariver.resource.api.models.AppModel;
import com.alibaba.fastjson.JSONObject;
import com.taobao.themis.kernel.metaInfo.appinfo.core.AppInfoStrategy;

/* JADX INFO: loaded from: classes7.dex */
public interface AppInfoCallBack {
    void onError(String str, String str2, JSONObject jSONObject);

    void onSuccess(AppModel appModel, AppInfoStrategy appInfoStrategy);
}
