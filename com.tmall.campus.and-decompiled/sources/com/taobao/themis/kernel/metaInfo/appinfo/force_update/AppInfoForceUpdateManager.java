package com.taobao.themis.kernel.metaInfo.appinfo.force_update;

import android.content.SharedPreferences;
import com.alibaba.ariver.resource.api.models.AppModel;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.themis.kernel.adapter.IConfigAdapter;
import com.taobao.themis.kernel.adapter.IEnvironmentService;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.metaInfo.appinfo.storage.AppInfoDao;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppInfoForceUpdateManager.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class AppInfoForceUpdateManager {

    @NotNull
    public static final AppInfoForceUpdateManager INSTANCE = new AppInfoForceUpdateManager();

    @NotNull
    public static final SharedPreferences mSp;

    static {
        SharedPreferences sharedPreferences = ((IEnvironmentService) TMSAdapterManager.getNotNull(IEnvironmentService.class)).getApplicationContext().getSharedPreferences("tms_local_force_update_app_info_config", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getNotNull(\n            …xt.MODE_PRIVATE\n        )");
        mSp = sharedPreferences;
    }

    @JvmStatic
    public static final boolean needForceUpdateAppInfo(@NotNull AppInfoDao appInfo) {
        JSONObject extendInfos;
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        if (!TMSConfigUtils.enableAppInfoForceUpdate()) {
            return false;
        }
        String appId = appInfo.appId;
        AppModel appModel = appInfo.appInfo;
        String string = (appModel == null || (extendInfos = appModel.getExtendInfos()) == null) ? null : extendInfos.getString("categoryCode");
        if (string == null) {
            return false;
        }
        IConfigAdapter iConfigAdapter = (IConfigAdapter) TMSAdapterManager.get(IConfigAdapter.class);
        Map<String, String> configs = iConfigAdapter == null ? null : iConfigAdapter.getConfigs("miniapp_cache_update_config_new");
        if (configs == null || configs.isEmpty()) {
            return false;
        }
        AppInfoForceUpdateManager appInfoForceUpdateManager = INSTANCE;
        Intrinsics.checkNotNullExpressionValue(appId, "appId");
        AppInfoForceUpdateConfig orangeConfig = appInfoForceUpdateManager.parseOrangeConfig(appId, string, configs);
        TMSLogger.m78606i("AppInfoForceUpdateManager", Intrinsics.stringPlus("orangeConfig: ", orangeConfig));
        if (orangeConfig == null) {
            appInfoForceUpdateManager.updateLocalConfig(appId, null);
            return false;
        }
        AppInfoForceUpdateConfig localConfig = appInfoForceUpdateManager.parseLocalConfig(appId);
        if (Intrinsics.areEqual(localConfig == null ? null : localConfig.getAppIdVersion(), orangeConfig.getAppIdVersion())) {
            if (Intrinsics.areEqual(localConfig != null ? localConfig.getCategoryVersion() : null, orangeConfig.getCategoryVersion())) {
                return false;
            }
        }
        TMSLogger.m78606i("AppInfoForceUpdateManager", "needForceUpdateAppInfo: appId:" + ((Object) appId) + ", categoryId:" + string);
        return true;
    }

    @JvmStatic
    public static final void updateLocalForceUpdateConfig(@NotNull AppModel appModel) {
        Intrinsics.checkNotNullParameter(appModel, "appModel");
        if (TMSConfigUtils.enableAppInfoForceUpdate()) {
            String appId = appModel.getAppId();
            JSONObject extendInfos = appModel.getExtendInfos();
            String string = extendInfos == null ? null : extendInfos.getString("categoryCode");
            if (appId == null || appId.length() == 0 || string == null || string.length() == 0) {
                return;
            }
            IConfigAdapter iConfigAdapter = (IConfigAdapter) TMSAdapterManager.get(IConfigAdapter.class);
            Map<String, String> configs = iConfigAdapter != null ? iConfigAdapter.getConfigs("miniapp_cache_update_config_new") : null;
            if (configs == null || configs.isEmpty()) {
                return;
            }
            AppInfoForceUpdateManager appInfoForceUpdateManager = INSTANCE;
            Intrinsics.checkNotNullExpressionValue(appId, "appId");
            AppInfoForceUpdateConfig orangeConfig = appInfoForceUpdateManager.parseOrangeConfig(appId, string, configs);
            TMSLogger.m78606i("AppInfoForceUpdateManager", Intrinsics.stringPlus("updateLocalForceUpdateConfig: ", orangeConfig));
            appInfoForceUpdateManager.updateLocalConfig(appId, orangeConfig);
        }
    }

    public final AppInfoForceUpdateConfig parseOrangeConfig(String str, String str2, Map<String, String> map) {
        String str3 = map.get(Intrinsics.stringPlus("appId_", str));
        String str4 = map.get(Intrinsics.stringPlus("categoryCode_", str2));
        if (str3 == null && str4 == null) {
            return null;
        }
        return new AppInfoForceUpdateConfig(str3, str4);
    }

    public final AppInfoForceUpdateConfig parseLocalConfig(String str) {
        String string = mSp.getString(str, null);
        if (string == null) {
            return null;
        }
        try {
            JSONObject object = JSON.parseObject(string);
            return new AppInfoForceUpdateConfig(object.getString("appIdVersion"), object.getString("categoryVersion"));
        } catch (Exception e) {
            TMSLogger.m78604e("AppInfoForceUpdateManager", "parse local config error", e);
            return null;
        }
    }

    public final void updateLocalConfig(String str, AppInfoForceUpdateConfig appInfoForceUpdateConfig) {
        if (appInfoForceUpdateConfig == null) {
            SharedPreferences sharedPreferences = mSp;
            if (sharedPreferences.contains(str)) {
                sharedPreferences.edit().remove(str).commit();
                return;
            }
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appIdVersion", appInfoForceUpdateConfig.getAppIdVersion());
        jSONObject.put("categoryVersion", appInfoForceUpdateConfig.getCategoryVersion());
        mSp.edit().putString(str, jSONObject.toJSONString()).commit();
    }

    /* JADX INFO: compiled from: AppInfoForceUpdateManager.kt */
    public static final class AppInfoForceUpdateConfig {

        @Nullable
        public final String appIdVersion;

        @Nullable
        public final String categoryVersion;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AppInfoForceUpdateConfig)) {
                return false;
            }
            AppInfoForceUpdateConfig appInfoForceUpdateConfig = (AppInfoForceUpdateConfig) obj;
            return Intrinsics.areEqual(this.appIdVersion, appInfoForceUpdateConfig.appIdVersion) && Intrinsics.areEqual(this.categoryVersion, appInfoForceUpdateConfig.categoryVersion);
        }

        public int hashCode() {
            String str = this.appIdVersion;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.categoryVersion;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AppInfoForceUpdateConfig(appIdVersion=" + ((Object) this.appIdVersion) + ", categoryVersion=" + ((Object) this.categoryVersion) + DinamicTokenizer.TokenRPR;
        }

        public AppInfoForceUpdateConfig(@Nullable String str, @Nullable String str2) {
            this.appIdVersion = str;
            this.categoryVersion = str2;
        }

        @Nullable
        public final String getAppIdVersion() {
            return this.appIdVersion;
        }

        @Nullable
        public final String getCategoryVersion() {
            return this.categoryVersion;
        }
    }
}
