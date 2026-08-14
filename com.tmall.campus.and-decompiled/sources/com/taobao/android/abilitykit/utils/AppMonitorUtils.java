package com.taobao.android.abilitykit.utils;

import com.alibaba.ability.env.AbilityEnv;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityGlobalCenter;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppMonitorUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AppMonitorUtils {

    @NotNull
    public static final AppMonitorUtils INSTANCE = new AppMonitorUtils();
    private static final String P_KEY_ABILITY_TYPE = "abilityType";
    private static final String P_KEY_BIZ_ID = "bizId";
    private static final String P_KEY_NAMESPACE = "namespace";

    @NotNull
    public static final String TYPE_COUNTER = "appMonitorCounter";

    @NotNull
    public static final String TYPE_FAIL = "appMonitorFail";

    @NotNull
    public static final String TYPE_SUCCESS = "appMonitorSuccess";
    private static boolean mCanUse;
    private static boolean mUsageChecked;

    private AppMonitorUtils() {
    }

    @JvmStatic
    public static final void alarmFail(@NotNull AKAbilityRuntimeContext akCtx, @Nullable AKBaseAbilityData aKBaseAbilityData, @NotNull AKAbilityErrorResult akErrorRet) {
        Intrinsics.checkNotNullParameter(akCtx, "akCtx");
        Intrinsics.checkNotNullParameter(akErrorRet, "akErrorRet");
        alarmFail(akCtx, aKBaseAbilityData, akErrorRet.getResult());
    }

    @JvmStatic
    public static final void alarmFail(@NotNull AKAbilityRuntimeContext akCtx, @Nullable AKBaseAbilityData aKBaseAbilityData, @Nullable AKAbilityError aKAbilityError) {
        Intrinsics.checkNotNullParameter(akCtx, "akCtx");
        AppMonitorUtils appMonitorUtils = INSTANCE;
        if (appMonitorUtils.canUse()) {
            JSONObject jSONObjectAkParams2Json = appMonitorUtils.akParams2Json(akCtx, aKBaseAbilityData);
            jSONObjectAkParams2Json.put("params", (Object) (aKBaseAbilityData != null ? aKBaseAbilityData.getParams() : null));
            String jSONString = jSONObjectAkParams2Json.toJSONString();
            AppMonitor.Alarm.commitFail("AbilityKit", "ExecuteException", jSONString, String.valueOf(aKAbilityError != null ? Integer.valueOf(aKAbilityError.getErrorId()) : null), aKAbilityError != null ? aKAbilityError.getErrorMsg() : null);
            AKAbilityGlobalCenter.getRemoteLog().loge("AbilityKitErr", jSONString);
        }
    }

    @JvmStatic
    public static final void alarmStdPopFail(@Nullable AKBaseAbilityData aKBaseAbilityData, @Nullable AKAbilityError aKAbilityError) {
        if (INSTANCE.canUse()) {
            JSONObject jSONObject = new JSONObject(2);
            jSONObject.put("params", (Object) (aKBaseAbilityData != null ? aKBaseAbilityData.getParams() : null));
            jSONObject.put("api", (Object) (aKBaseAbilityData != null ? aKBaseAbilityData.getAbilityType() : null));
            String jSONString = jSONObject.toJSONString();
            AppMonitor.Alarm.commitFail("StdPop", "apiCallFail", jSONString, String.valueOf(aKAbilityError != null ? Integer.valueOf(aKAbilityError.getErrorId()) : null), aKAbilityError != null ? aKAbilityError.getErrorMsg() : null);
            AKAbilityGlobalCenter.getRemoteLog().loge("AbilityKitErr", jSONString);
        }
    }

    @JvmStatic
    public static final void abilityCounter(@NotNull AKAbilityRuntimeContext akCtx, @Nullable AKBaseAbilityData aKBaseAbilityData, long j) {
        Intrinsics.checkNotNullParameter(akCtx, "akCtx");
        AppMonitorUtils appMonitorUtils = INSTANCE;
        if (appMonitorUtils.canUse() && OrangeUtil.enableAppMonitorCounter()) {
            AppMonitor.Counter.commit("AbilityKit", "ExecuteCount", appMonitorUtils.akParams2Json(akCtx, aKBaseAbilityData).toJSONString(), 1.0d);
        }
    }

    @JvmStatic
    public static final void commitSuccess(@NotNull String monitorPoint, @Nullable String str) {
        Intrinsics.checkNotNullParameter(monitorPoint, "monitorPoint");
        if (INSTANCE.canUse()) {
            AppMonitor.Alarm.commitSuccess("AbilityKit", monitorPoint, str);
        }
    }

    private final JSONObject akParams2Json(AKAbilityRuntimeContext aKAbilityRuntimeContext, AKBaseAbilityData aKBaseAbilityData) {
        AbilityEnv megaEnv;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.m86450to("bizId", AKAbilityGlobalCenter.getToolInterface().adjustedBizID(aKAbilityRuntimeContext.getAbilityEngine()));
        AKAbilityEngine abilityEngine = aKAbilityRuntimeContext.getAbilityEngine();
        pairArr[1] = TuplesKt.m86450to("namespace", (abilityEngine == null || (megaEnv = abilityEngine.getMegaEnv()) == null) ? null : megaEnv.getNamespace());
        pairArr[2] = TuplesKt.m86450to(P_KEY_ABILITY_TYPE, aKBaseAbilityData != null ? aKBaseAbilityData.getAbilityType() : null);
        return new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    private final boolean canUse() {
        if (!mUsageChecked) {
            mCanUse = true;
            mUsageChecked = true;
            return true;
        }
        return mCanUse;
    }
}
