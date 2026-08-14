package com.taobao.themis.kernel.metaInfo.appinfo.core.requestConfig;

import com.alibaba.ariver.resource.api.models.AppInfoScene;
import com.alibaba.fastjson.JSONArray;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbsAppInfoRequestConfig {
    public AppInfoRequestScene requestScene;
    public AppInfoScene scene = AppInfoScene.ONLINE;
    public boolean allowCache = true;

    public abstract JSONArray getRequest();

    public static class BasicRequestParam implements Serializable {
        public String appId;
        public String templateId;
        public String url;
        public String version;

        public BasicRequestParam(String str, String str2, String str3) {
            this.templateId = "";
            this.appId = str;
            this.version = str2;
            this.url = str3;
        }

        public BasicRequestParam(String str, String str2) {
            this.templateId = "";
            this.url = "";
            this.appId = str;
            this.version = str2;
        }

        public BasicRequestParam(String str) {
            this.version = AtomString.ATOM__star_;
            this.templateId = "";
            this.url = "";
            this.appId = str;
        }

        public BasicRequestParam() {
            this.version = AtomString.ATOM__star_;
            this.templateId = "";
            this.url = "";
        }
    }

    public enum AppInfoRequestScene {
        PRELOAD(AppManifest.OfflineResource.PRELOAD_STRATEGY),
        ASYNCLOAD("asyncload"),
        SYNCLOAD("syncload");

        private String name;

        AppInfoRequestScene(String str) {
            this.name = str;
        }

        public String getName() {
            return this.name;
        }
    }
}
