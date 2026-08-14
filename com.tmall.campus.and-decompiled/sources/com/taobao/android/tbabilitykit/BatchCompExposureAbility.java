package com.taobao.android.tbabilitykit;

import android.text.TextUtils;
import com.alibaba.ability.IAbility;
import com.alibaba.ability.MegaUtils;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.android.schedule.MegaScheduler;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.tbabilitykit.utils.BizUtils;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BatchCompExposureAbility.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class BatchCompExposureAbility implements IAbility {

    @NotNull
    public static final String API_BATCH_COMP_EXPOSURE = "batchCompExposure";

    @NotNull
    public static final String BATCH_COMP_EXPOSURE = "7860200037355951613";
    private static final String ENGINE_STORAGE_SET = "engineStorageSet";

    @NotNull
    public static final String ERROR_API = "errorApi";
    private static final String ERROR_API_MSG = "The ability api name is error, please check it.";

    @NotNull
    public static final String ERROR_PARAM = "errorParams";
    private static final String ERROR_PARAM_MSG = "The params is miss, please check it.";
    private static final String KEY = "key";
    private static final String PARAMS = "params";
    private static final String TYPE = "type";
    private static final String VALUE = "value";

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final Lazy exposureScheduler$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<MegaScheduler>() { // from class: com.taobao.android.tbabilitykit.BatchCompExposureAbility$Companion$exposureScheduler$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MegaScheduler invoke() {
            return new MegaScheduler("batchExposure", 3);
        }
    });

    @NotNull
    public static final MegaScheduler getExposureScheduler() {
        return Companion.getExposureScheduler();
    }

    @Override // com.alibaba.ability.IAbility
    @Nullable
    public ExecuteResult execute(@NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull AbilityCallback callback) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!Intrinsics.areEqual(api, API_BATCH_COMP_EXPOSURE)) {
            return new ErrorResult(ERROR_API, ERROR_API_MSG, (Map) null, 4, (DefaultConstructorMarker) null);
        }
        Map<String, Object> mapValue = MegaUtils.getMapValue(params, "engineStorageExposureIdentify");
        if (mapValue == null) {
            mapValue = MapsKt__MapsKt.emptyMap();
        }
        final Map<String, Object> mapValue2 = MegaUtils.getMapValue(params, "commonArgs");
        if (mapValue2 == null) {
            mapValue2 = MapsKt__MapsKt.emptyMap();
        }
        final List<Object> listValue = MegaUtils.getListValue(params, "pairs");
        if (listValue == null) {
            listValue = CollectionsKt__CollectionsKt.emptyList();
        }
        if (mapValue.isEmpty() || listValue.isEmpty()) {
            return new ErrorResult(ERROR_PARAM, ERROR_PARAM_MSG, (Map) null, 4, (DefaultConstructorMarker) null);
        }
        Object userContext = context.getUserContext();
        if (userContext instanceof AKAbilityRuntimeContext) {
            Object obj = mapValue.get("key");
            if (!(obj instanceof String)) {
                obj = null;
            }
            String str = (String) obj;
            if (str == null) {
                str = "";
            }
            if (!TextUtils.isEmpty(str)) {
                AKAbilityRuntimeContext aKAbilityRuntimeContext = (AKAbilityRuntimeContext) userContext;
                aKAbilityRuntimeContext.getAbilityEngine().executeAbility(getEngineStorageConfig(str, mapValue.get("value")), aKAbilityRuntimeContext, (AKIAbilityCallback) null);
            }
        }
        MegaScheduler.submit$default(Companion.getExposureScheduler(), new Runnable() { // from class: com.taobao.android.tbabilitykit.BatchCompExposureAbility$execute$1$1
            @Override // java.lang.Runnable
            public final void run() {
                for (Object obj2 : listValue) {
                    if (!(obj2 instanceof JSONObject)) {
                        obj2 = null;
                    }
                    JSONObject jSONObject = (JSONObject) obj2;
                    if (jSONObject != null) {
                        String string = jSONObject.getString("pageName");
                        JSONObject jsonObject = jSONObject.getJSONObject("data");
                        JSONObject jSONObject2 = jsonObject.getJSONObject("args");
                        if (jSONObject2 == null) {
                            jSONObject2 = new JSONObject();
                            Intrinsics.checkNotNullExpressionValue(jsonObject, "jsonObject");
                            jsonObject.put("args", jSONObject2);
                        }
                        if (!mapValue2.isEmpty()) {
                            for (Map.Entry entry : mapValue2.entrySet()) {
                                if (!TextUtils.isEmpty((CharSequence) entry.getKey()) && entry.getValue() != null && !jSONObject2.containsKey(entry.getKey())) {
                                    jSONObject2.put(entry.getKey(), String.valueOf(entry.getValue()));
                                }
                            }
                        }
                        BizUtils.sendUt(2201, string, jsonObject);
                    }
                }
            }
        }, 0L, null, 4, null);
        return new FinishResult(null, null, 3, null);
    }

    private final JSONObject getEngineStorageConfig(String str, Object obj) {
        return new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("type", ENGINE_STORAGE_SET), TuplesKt.m86450to("params", MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("key", str), TuplesKt.m86450to("value", obj)))));
    }

    /* JADX INFO: compiled from: BatchCompExposureAbility.kt */
    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void getExposureScheduler$annotations() {
        }

        @NotNull
        public final MegaScheduler getExposureScheduler() {
            return (MegaScheduler) BatchCompExposureAbility.exposureScheduler$delegate.getValue();
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
