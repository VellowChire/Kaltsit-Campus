package com.tmall.campus.bizwebview.openapi;

import android.taobao.windvane.jsbridge.WVJSAPIAuthCheck;
import android.taobao.windvane.jsbridge.WVJsbridgeService;
import android.taobao.windvane.jsbridge.WVPluginManager;
import androidx.annotation.Keep;
import com.alibaba.fastjson.JSON;
import com.anythink.core.p215e.C5263b;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.configcenter.Configuration;
import com.tmall.campus.configcenter.IConfigListener;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.Base64Utils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WebOpenApi.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0013\u0014B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0019\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\f\u0010\rR\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/openapi/WebOpenApi;", "Lcom/tmall/campus/configcenter/IConfigListener;", "", "initOpenApi", "()V", "", WeexContainerFragment.KEY_CONFIG, "value", "onConfigChanged", "(Ljava/lang/String;Ljava/lang/String;)V", "initOpenApiRules", "configValue", "parseConfig", "(Ljava/lang/String;)V", "", "Lcom/tmall/campus/bizwebview/openapi/WebOpenApi$OpenApiRules;", "openApiRulesList", "Ljava/util/List;", "<init>", "MyJSBridgeAuthAopHandler", "OpenApiRules", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class WebOpenApi implements IConfigListener {

    @NotNull
    public static final WebOpenApi INSTANCE = new WebOpenApi();

    @Nullable
    public static volatile List<OpenApiRules> openApiRulesList;

    public final void initOpenApiRules() {
        parseConfig(ConfigUtils.readStringConfig("open_api_rules", ""));
        Configuration.INSTANCE.observe("open_api_rules", this);
    }

    public final void initOpenApi() {
        initOpenApiRules();
        WVJsbridgeService.registerJsbridgePreprocessor(new MyJSBridgeAuthAopHandler());
        WVPluginManager.registerAlias("CampusOpenAPI", "takePhoto", "WVCamera", "takePhoto");
        WVPluginManager.registerAlias("CampusOpenAPI", "getMyLocation", "DeviceJsBridge", "getMyLocation");
        WVPluginManager.registerAlias("CampusOpenAPI", "closePage", "Navigator", "exit");
        WVPluginManager.registerAlias("CampusOpenAPI", "startPay", "Cashier", "startPay");
        WVPluginManager.registerAlias("CampusOpenAPI", "getCampus", "SchoolJsBridge", "getInfo");
        WVPluginManager.registerPlugin("CampusOpenAPI", OpenApiJsBridge.class);
    }

    /* JADX INFO: compiled from: WebOpenApi.kt */
    @Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0016J \u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0002¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/openapi/WebOpenApi$MyJSBridgeAuthAopHandler;", "Landroid/taobao/windvane/jsbridge/WVJSAPIAuthCheck;", "()V", "apiAuthCheck", "", "url", "", "obj", "methodname", "params", "isAllow", "pluginName", "methodName", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class MyJSBridgeAuthAopHandler implements WVJSAPIAuthCheck {
        @Override // android.taobao.windvane.jsbridge.WVJSAPIAuthCheck
        public boolean apiAuthCheck(@NotNull String url, @NotNull String obj, @NotNull String methodname, @Nullable String params) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(obj, "obj");
            Intrinsics.checkNotNullParameter(methodname, "methodname");
            return isAllow(url, obj, methodname);
        }

        public final boolean isAllow(String url, String pluginName, String methodName) {
            if (WebOpenApi.openApiRulesList == null) {
                return false;
            }
            String str = pluginName + '.' + methodName;
            try {
                List list = WebOpenApi.openApiRulesList;
                if (list != null) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        String domain = ((OpenApiRules) list.get(i)).getDomain();
                        String api = ((OpenApiRules) list.get(i)).getApi();
                        Regex regex = new Regex(domain);
                        Regex regex2 = new Regex(api);
                        if (regex.matches(url) && regex2.matches(str)) {
                            Logger.d$default(Logger.INSTANCE, "WebOpenApi", "url: " + url + " api: " + str + ", allow to call.", null, 4, null);
                            return true;
                        }
                    }
                }
                Logger.d$default(Logger.INSTANCE, "WebOpenApi", "url: " + url + " api: " + str + ", disallow to call.", null, 4, null);
                return false;
            } catch (Exception e) {
                Logger.d$default(Logger.INSTANCE, "WebOpenApi", "url: " + url + " api: " + str + ", disallow to call. exception: " + e.getMessage(), null, 4, null);
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: WebOpenApi.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/openapi/WebOpenApi$OpenApiRules;", "", C5263b.a.f18272H, "", "api", "(Ljava/lang/String;Ljava/lang/String;)V", "getApi", "()Ljava/lang/String;", "getDomain", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class OpenApiRules {

        @NotNull
        private final String api;

        @NotNull
        private final String domain;

        public static /* synthetic */ OpenApiRules copy$default(OpenApiRules openApiRules, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = openApiRules.domain;
            }
            if ((i & 2) != 0) {
                str2 = openApiRules.api;
            }
            return openApiRules.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDomain() {
            return this.domain;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getApi() {
            return this.api;
        }

        @NotNull
        public final OpenApiRules copy(@NotNull String domain, @NotNull String api) {
            Intrinsics.checkNotNullParameter(domain, "domain");
            Intrinsics.checkNotNullParameter(api, "api");
            return new OpenApiRules(domain, api);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenApiRules)) {
                return false;
            }
            OpenApiRules openApiRules = (OpenApiRules) other;
            return Intrinsics.areEqual(this.domain, openApiRules.domain) && Intrinsics.areEqual(this.api, openApiRules.api);
        }

        public int hashCode() {
            return (this.domain.hashCode() * 31) + this.api.hashCode();
        }

        @NotNull
        public String toString() {
            return "OpenApiRules(domain=" + this.domain + ", api=" + this.api + DinamicTokenizer.TokenRPR;
        }

        public OpenApiRules(@NotNull String domain, @NotNull String api) {
            Intrinsics.checkNotNullParameter(domain, "domain");
            Intrinsics.checkNotNullParameter(api, "api");
            this.domain = domain;
            this.api = api;
        }

        @NotNull
        public final String getApi() {
            return this.api;
        }

        @NotNull
        public final String getDomain() {
            return this.domain;
        }
    }

    @Override // com.tmall.campus.configcenter.IConfigListener
    public void onConfigChanged(@NotNull String config, @Nullable String value) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(config, "open_api_rules")) {
            parseConfig(value);
        }
    }

    public final synchronized void parseConfig(String configValue) {
        List<OpenApiRules> array = null;
        if (configValue != null) {
            if (configValue.length() != 0) {
                try {
                    array = JSON.parseArray(Base64Utils.INSTANCE.decodeToString(configValue), OpenApiRules.class);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                openApiRulesList = array;
                return;
            }
        }
        openApiRulesList = null;
    }
}
