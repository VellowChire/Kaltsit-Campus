package com.alibaba.ariver.app.api.model;

import android.util.Log;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.utils.TMSJSONUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AppConfigModel implements Serializable {

    @JSONField(name = AtomString.ATOM_EXT_window)
    private JSONObject appLaunchParams;

    @JSONField(name = "includeFiles")
    private List<String> includeFiles;

    @JSONField(name = "launchParams")
    private JSONObject pageLaunchParams;

    @JSONField
    private List<String> pages;

    @JSONField
    private String useDynamicPlugins;

    @Nullable
    public static AppConfigModel parseFromJSONObject(JSONObject jSONObject) {
        return manualParseJsonObject(jSONObject);
    }

    @Nullable
    public static AppConfigModel parseFromJSON(byte[] bArr) {
        AppConfigModel appConfigModel = (AppConfigModel) TMSJSONUtils.parseObject(bArr, AppConfigModel.class);
        if (appConfigModel != null) {
            return appConfigModel;
        }
        Log.d("Res", "AppConfigModel parseFromJSON use manual parse");
        return manualParseJson(bArr);
    }

    public static AppConfigModel manualParseJson(byte[] bArr) {
        return manualParseJsonObject(TMSJSONUtils.parseObject(bArr));
    }

    public static AppConfigModel manualParseJsonObject(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        AppConfigModel appConfigModel = new AppConfigModel();
        appConfigModel.appLaunchParams = TMSJSONUtils.getJSONObject(jSONObject, AtomString.ATOM_EXT_window, new JSONObject());
        appConfigModel.pageLaunchParams = TMSJSONUtils.getJSONObject(jSONObject, "launchParams", new JSONObject());
        appConfigModel.useDynamicPlugins = TMSJSONUtils.getString(jSONObject, "useDynamicPlugins");
        JSONArray jSONArray = TMSJSONUtils.getJSONArray(jSONObject, "pages", null);
        if (jSONArray != null) {
            ArrayList arrayList = new ArrayList();
            int size = jSONArray.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(jSONArray.getString(i));
            }
            appConfigModel.pages = arrayList;
        }
        return appConfigModel;
    }

    public JSONObject getAppLaunchParams() {
        return this.appLaunchParams;
    }

    public void setAppLaunchParams(JSONObject jSONObject) {
        this.appLaunchParams = jSONObject;
    }

    public List<String> getPages() {
        return this.pages;
    }

    public void setPages(List<String> list) {
        this.pages = list;
    }

    public JSONObject getPageLaunchParams() {
        return this.pageLaunchParams;
    }

    public void setPageLaunchParams(JSONObject jSONObject) {
        this.pageLaunchParams = jSONObject;
    }

    public List<String> getIncludeFiles() {
        return this.includeFiles;
    }

    public void setIncludeFiles(List<String> list) {
        this.includeFiles = list;
    }

    public String getUseDynamicPlugins() {
        return this.useDynamicPlugins;
    }

    public void setUseDynamicPlugins(String str) {
        this.useDynamicPlugins = str;
    }
}
