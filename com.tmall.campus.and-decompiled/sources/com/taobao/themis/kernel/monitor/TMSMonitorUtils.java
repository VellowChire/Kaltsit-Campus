package com.taobao.themis.kernel.monitor;

import com.alibaba.fastjson.JSONObject;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.adapter.IMonitorAdapter;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.utils.TMSAppInfoExtKt;
import com.taobao.themis.kernel.utils.TMSInstanceExtKt;
import com.taobao.wireless.security.sdk.securesignature.SecureSignatureDefine;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSMonitorUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class TMSMonitorUtils {

    @NotNull
    public static final TMSMonitorUtils INSTANCE = new TMSMonitorUtils();

    @JvmStatic
    @NotNull
    public static final JSONObject getCommonDimensions(@NotNull TMSInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tmsAppId", instance.getAppId());
        jSONObject.put("uniappId", instance.getUniAppId());
        jSONObject.put("tmsAppVersion", TMSAppInfoExtKt.getAppVersion(instance));
        jSONObject.put("templateId", TMSAppInfoExtKt.getTemplateId(instance));
        jSONObject.put("url", instance.getUrl());
        jSONObject.put("solutionType", instance.getSolutionType().name());
        jSONObject.put("frameTempType", TMSAppInfoExtKt.getAppFrameType(instance));
        jSONObject.put("bizType", TMSAppInfoExtKt.getBizType(instance));
        jSONObject.put("subBizType", TMSAppInfoExtKt.getAppSubType(instance));
        jSONObject.put("openMode", TMSAppInfoExtKt.getOpenMode(instance));
        jSONObject.put("containerType", instance.getContainerType().name());
        String frameworkVersion = TMSInstanceExtKt.getFrameworkVersion(instance);
        if (frameworkVersion != null) {
            jSONObject.put("frameworkVersion", frameworkVersion);
        }
        return jSONObject;
    }

    @JvmStatic
    public static final void commitAPIMonitor(@Nullable TMSInstance tMSInstance, @NotNull String apiName, boolean z, long j, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        if (tMSInstance == null) {
            return;
        }
        JSONObject commonDimensions = getCommonDimensions(tMSInstance);
        commonDimensions.put("apiName", apiName);
        commonDimensions.put("status", Boolean.valueOf(z));
        if (str == null) {
            str = "";
        }
        commonDimensions.put("errorCode", str);
        if (str2 == null) {
            str2 = "";
        }
        commonDimensions.put(MediationConstant.KEY_ERROR_MSG, str2);
        commonDimensions.put("timeCost", Long.valueOf(j));
        IMonitorAdapter iMonitorAdapter = (IMonitorAdapter) TMSAdapterManager.get(IMonitorAdapter.class);
        if (iMonitorAdapter == null) {
            return;
        }
        iMonitorAdapter.trackStat("Themis", SecureSignatureDefine.SG_KEY_SIGN_API, commonDimensions, new JSONObject());
    }

    @JvmStatic
    public static final void commitErrorMonitor(@Nullable TMSInstance tMSInstance, @NotNull String monitorPoint, @NotNull String errorMsg, @Nullable JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(monitorPoint, "monitorPoint");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        if (tMSInstance == null) {
            return;
        }
        JSONObject commonDimensions = getCommonDimensions(tMSInstance);
        commonDimensions.put(MediationConstant.KEY_ERROR_MSG, errorMsg);
        if (jSONObject != null) {
            commonDimensions.putAll(jSONObject);
        }
        IMonitorAdapter iMonitorAdapter = (IMonitorAdapter) TMSAdapterManager.get(IMonitorAdapter.class);
        if (iMonitorAdapter == null) {
            return;
        }
        iMonitorAdapter.trackStat("Themis", monitorPoint, commonDimensions, new JSONObject());
    }

    @JvmStatic
    public static final void commitSubPageCreateViewException(@NotNull JSONObject dimensions) {
        Intrinsics.checkNotNullParameter(dimensions, "dimensions");
        IMonitorAdapter iMonitorAdapter = (IMonitorAdapter) TMSAdapterManager.get(IMonitorAdapter.class);
        if (iMonitorAdapter == null) {
            return;
        }
        iMonitorAdapter.trackStat("Themis", "commitSubPageCreateViewException", dimensions, new JSONObject());
    }
}
