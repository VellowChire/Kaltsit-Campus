package com.taobao.android.dinamicx.monitor.opentracer;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.analysis.p1452v3.FalcoAbilitySpan;
import com.taobao.analysis.p1452v3.FalcoBusinessSpan;
import com.taobao.analysis.p1452v3.FalcoContainerSpan;
import com.taobao.analysis.p1452v3.FalcoGlobalTracer;
import com.taobao.analysis.p1452v3.FalcoSpan;
import com.taobao.analysis.p1452v3.FalcoStage;
import com.taobao.analysis.p1452v3.FalcoTracer;
import com.taobao.android.abilitykit.utils.JsonUtil;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.opentracing.api.SpanContext;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXOpenTracerUtil {
    private static final String STAGE = "stage";
    private static final String TAG = "DXOpenTracerUtil";

    public static FalcoContainerSpan buildContainerOpenTrackSpan(Map<String, String> map, String str, String str2) {
        FalcoTracer.FalcoSpanBuilder falcoSpanBuilderBuildSpan;
        SpanContext spanContextExtractMapToContext;
        try {
            FalcoTracer falcoTracer = FalcoGlobalTracer.get();
            if (falcoTracer == null || (falcoSpanBuilderBuildSpan = falcoTracer.buildSpan(str, str2)) == null) {
                return null;
            }
            if (map != null && (spanContextExtractMapToContext = falcoTracer.extractMapToContext(map)) != null) {
                falcoSpanBuilderBuildSpan.m87155asChildOf(spanContextExtractMapToContext);
            }
            return falcoSpanBuilderBuildSpan.startContainerSpan();
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
            return null;
        }
    }

    public static FalcoContainerSpan buildContainerOpenTrackSpan(SpanContext spanContext, String str, String str2) {
        FalcoTracer.FalcoSpanBuilder falcoSpanBuilderBuildSpan;
        try {
            FalcoTracer falcoTracer = FalcoGlobalTracer.get();
            if (falcoTracer == null || (falcoSpanBuilderBuildSpan = falcoTracer.buildSpan(str, str2)) == null) {
                return null;
            }
            if (spanContext != null) {
                falcoSpanBuilderBuildSpan.m87155asChildOf(spanContext);
            }
            return falcoSpanBuilderBuildSpan.startContainerSpan();
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
            return null;
        }
    }

    public static FalcoBusinessSpan buildBusinessOpenTrackSpan(String str, String str2) {
        FalcoTracer.FalcoSpanBuilder falcoSpanBuilderBuildSpan;
        try {
            FalcoTracer falcoTracer = FalcoGlobalTracer.get();
            if (falcoTracer == null || (falcoSpanBuilderBuildSpan = falcoTracer.buildSpan(str, str2)) == null) {
                return null;
            }
            return falcoSpanBuilderBuildSpan.startBusinessSpan();
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
            return null;
        }
    }

    public static FalcoAbilitySpan buildAbilityOpenTrackSpan(Map<String, String> map, String str, String str2) {
        FalcoTracer.FalcoSpanBuilder falcoSpanBuilderBuildSpan;
        SpanContext spanContextExtractMapToContext;
        try {
            FalcoTracer falcoTracer = FalcoGlobalTracer.get();
            if (falcoTracer == null || (falcoSpanBuilderBuildSpan = falcoTracer.buildSpan(str, str2)) == null) {
                return null;
            }
            if (map != null && (spanContextExtractMapToContext = falcoTracer.extractMapToContext(map)) != null) {
                falcoSpanBuilderBuildSpan.m87155asChildOf(spanContextExtractMapToContext);
            }
            return falcoSpanBuilderBuildSpan.startAbilitySpan();
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
            return null;
        }
    }

    public static FalcoAbilitySpan buildAbilityOpenTrackSpan(SpanContext spanContext, String str, String str2) {
        FalcoTracer.FalcoSpanBuilder falcoSpanBuilderBuildSpan;
        try {
            FalcoTracer falcoTracer = FalcoGlobalTracer.get();
            if (falcoTracer == null || (falcoSpanBuilderBuildSpan = falcoTracer.buildSpan(str, str2)) == null) {
                return null;
            }
            if (spanContext != null) {
                falcoSpanBuilderBuildSpan.m87155asChildOf(spanContext);
            }
            return falcoSpanBuilderBuildSpan.startAbilitySpan();
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
            return null;
        }
    }

    public static Map<String, String> getOpenTracerContext(FalcoSpan falcoSpan) {
        try {
            FalcoTracer falcoTracer = FalcoGlobalTracer.get();
            if (falcoTracer == null || falcoSpan == null) {
                return null;
            }
            return falcoTracer.injectContextToMap(falcoSpan.context());
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
            return null;
        }
    }

    public static void openTracerStart(FalcoContainerSpan falcoContainerSpan) {
        if (falcoContainerSpan == null) {
            return;
        }
        try {
            falcoContainerSpan.preProcessStart(Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    public static void openTracerStart(FalcoBusinessSpan falcoBusinessSpan) {
        if (falcoBusinessSpan == null) {
            return;
        }
        try {
            falcoBusinessSpan.preProcessStart(Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    public static void openTracerStart(FalcoAbilitySpan falcoAbilitySpan) {
        if (falcoAbilitySpan == null) {
            return;
        }
        try {
            falcoAbilitySpan.preProcessStart(Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    public static void setTracerTag(FalcoSpan falcoSpan, String str, String str2) {
        if (falcoSpan == null) {
            return;
        }
        try {
            falcoSpan.setTag(str, str2);
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    public static void setTracerTag(FalcoSpan falcoSpan, String str, long j) {
        if (falcoSpan == null) {
            return;
        }
        try {
            falcoSpan.setTag(str, Long.valueOf(j));
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    public static void openTracerStartTime(FalcoSpan falcoSpan) {
        if (falcoSpan == null) {
            return;
        }
        try {
            falcoSpan.startTime();
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    public static void openTracerFinish(FalcoSpan falcoSpan) {
        if (falcoSpan == null) {
            return;
        }
        try {
            falcoSpan.finish();
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    public static void releaseLog(FalcoSpan falcoSpan, String str) {
        if (falcoSpan == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            falcoSpan.releaseLog(str);
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    public static void setErrorCode(FalcoSpan falcoSpan, int i) {
        if (falcoSpan == null) {
            return;
        }
        try {
            falcoSpan.setTag("errorCode", Integer.valueOf(i));
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    public static void setErrorMsg(FalcoSpan falcoSpan, String str) {
        if (falcoSpan == null) {
            return;
        }
        try {
            falcoSpan.setTag(MediationConstant.KEY_ERROR_MSG, str);
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    public static Map<String, String> injectContextToMap(FalcoSpan falcoSpan) {
        FalcoTracer falcoTracer = FalcoGlobalTracer.get();
        if (falcoTracer == null || falcoSpan == null) {
            return null;
        }
        return falcoTracer.injectContextToMap(falcoSpan.context());
    }

    public static SpanContext extractMapToContext(Map<String, String> map) {
        FalcoTracer falcoTracer = FalcoGlobalTracer.get();
        if (falcoTracer == null || map == null) {
            return null;
        }
        return falcoTracer.extractMapToContext(map);
    }

    public static boolean isStartStageWithFTData(@Nullable JSONObject jSONObject) {
        return !TextUtils.isEmpty(JsonUtil.getString(jSONObject, "stage", ""));
    }

    @Nullable
    public static FalcoStage buildStageWithSpan(FalcoSpan falcoSpan, @Nullable JSONObject jSONObject) {
        if (falcoSpan != null) {
            try {
                if (isStartStageWithFTData(jSONObject)) {
                    return falcoSpan.customStage(JsonUtil.getString(jSONObject, "stage", ""));
                }
            } catch (Throwable th) {
                DXExceptionUtil.printStack(th);
            }
        }
        return null;
    }

    @Nullable
    public static FalcoStage buildSDefaultStageWithSpan(FalcoSpan falcoSpan) {
        if (falcoSpan == null) {
            return null;
        }
        try {
            return falcoSpan.customStage("DXAbility");
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
            return null;
        }
    }

    public static boolean hasStage(@Nullable JSONObject jSONObject) {
        return jSONObject != null && jSONObject.containsKey("stage");
    }

    public static void startStage(FalcoStage falcoStage) {
        if (falcoStage == null) {
            return;
        }
        try {
            DXLog.m78477e(TAG, "startStage： " + falcoStage.name());
            falcoStage.start(Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    public static void finishStage(FalcoStage falcoStage) {
        if (falcoStage == null) {
            return;
        }
        try {
            DXLog.m78477e(TAG, "finishStage： " + falcoStage.name());
            falcoStage.finish(Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    public static boolean optimizePerformance() {
        return DXABGlobalManager.isDxScrollHitchRateDinamicX();
    }
}
