package com.taobao.themis.kernel.metaInfo.appinfo.core.requestConfig;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.huawei.hms.actions.SearchIntents;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.entity.InstanceStartParams;
import com.taobao.themis.kernel.metaInfo.appinfo.core.requestConfig.AbsAppInfoRequestConfig;
import com.taobao.themis.utils.TMSUrlUtils;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class AppInfoRequestConfig extends AbsAppInfoRequestConfig {
    public static List<String> defaultParamsList = Arrays.asList("nbsn", "nbsource", "nbsv", SearchIntents.EXTRA_QUERY);
    public final AbsAppInfoRequestConfig.BasicRequestParam basicRequestParam;
    public InstanceStartParams startParams;

    public AppInfoRequestConfig(@NonNull AbsAppInfoRequestConfig.BasicRequestParam basicRequestParam) {
        this.basicRequestParam = basicRequestParam;
    }

    public String getAppId() {
        return this.basicRequestParam.appId;
    }

    public String getVersion() {
        return this.basicRequestParam.version;
    }

    public String getTemplateId() {
        return this.basicRequestParam.templateId;
    }

    @Override // com.taobao.themis.kernel.metaInfo.appinfo.core.requestConfig.AbsAppInfoRequestConfig
    @NonNull
    public JSONArray getRequest() {
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appId", (Object) this.basicRequestParam.appId);
        if (!AtomString.ATOM__star_.equals(this.basicRequestParam.version)) {
            jSONObject.put("version", (Object) this.basicRequestParam.version);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", (Object) jSONObject2);
        jSONObject2.put("url", (Object) this.basicRequestParam.url);
        if (!TextUtils.isEmpty(this.basicRequestParam.url)) {
            Uri url = TMSUrlUtils.parseUrl(this.basicRequestParam.url);
            for (String str : defaultParamsList) {
                if (!TextUtils.isEmpty(url.getQueryParameter(str))) {
                    jSONObject2.put(str, (Object) url.getQueryParameter(str));
                }
            }
        }
        AbsAppInfoRequestConfig.AppInfoRequestScene appInfoRequestScene = this.requestScene;
        if (appInfoRequestScene != null) {
            jSONObject2.put("request_scene", (Object) appInfoRequestScene.getName());
        }
        InstanceStartParams instanceStartParams = this.startParams;
        if (instanceStartParams != null) {
            String string = instanceStartParams.getExtraData().getString("sellerId");
            String string2 = this.startParams.getExtraData().getString("sceneId");
            JSONObject jSONObject3 = new JSONObject();
            if (!TextUtils.isEmpty(string)) {
                jSONObject3.put("sellerId", (Object) string);
            }
            if (!TextUtils.isEmpty(string2)) {
                jSONObject3.put("sceneId", (Object) string2);
            }
            jSONObject.put("bizContext", (Object) jSONObject3);
        }
        jSONArray.add(jSONObject);
        return jSONArray;
    }
}
