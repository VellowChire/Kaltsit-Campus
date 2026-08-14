package com.taobao.analysis.p1452v3;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import anet.channel.util.ALog;
import com.ali.user.mobile.eventbus.EventBusEnum;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.baidu.mobads.sdk.internal.C5735bn;
import com.taobao.analysis.util.Switcher;
import com.taobao.analysis.util.ThreadPoolExecutorFactory;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.android.riverlogger.inspector.Inspector;
import com.taobao.falco.FalcoBatteryInfo;
import com.taobao.falco.FalcoDevicePortrait;
import com.taobao.falco.FalcoEnvironmentImpl;
import com.taobao.falco.FalcoFlowSession;
import com.taobao.falco.FalcoLaunchVisit;
import com.taobao.falco.FalcoNetworkInfo;
import com.taobao.falco.FalcoProcessVisit;
import com.taobao.opentracing.api.tag.IntTag;
import com.taobao.opentracing.api.tag.ListTag;
import com.taobao.opentracing.api.tag.LongTag;
import com.taobao.opentracing.api.tag.StringTag;
import com.taobao.opentracing.api.tag.Tag;
import com.taobao.opentracing.impl.OTSpan;
import com.taobao.opentracing.impl.Reference;
import com.taobao.opentracing.impl.Utils;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.xstate.util.XStateConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoSpanImpl extends OTSpan implements FalcoSpan {
    public boolean allowLog;
    public boolean allowMetricsReport;
    public StageList customStages;
    public volatile Runnable delayedFinishTask;
    public volatile long delayedFinishTimeMillis;
    public Tracer falcoTracer;
    public int logSize;
    public StageList standardStages;
    public String status;
    public int traceSize;
    public static final StringTag MODULE = new StringTag("_module");
    public static final IntTag STATUS = new IntTag("_status");
    public static final StringTag LAYER = new StringTag("_layer");
    public static final ListTag STAGES = new ListTag("_stages");
    public static final StringTag PARENT_STAGE = new StringTag("_pStage");
    public static final StringTag ENV_FALCO_ID = new StringTag("envFalcoId");
    public static final StringTag AFC_ID = new StringTag("afcId");
    public static final StringTag AFC_TYPE = new StringTag("afcType");
    public static final LongTag PROCESS_START = new LongTag("processStart");
    public static final IntTag PROCESS_RECOVERY = new IntTag("processRecovery");
    public static final LongTag LAUNCH_START = new LongTag("launchStart");
    public static final StringTag LAUNCH_TYPE = new StringTag("launchType");
    public static final StringTag INSTALL_TYPE = new StringTag("installation");
    public static final IntTag LAUNCH_STATUS = new IntTag("launchStatus");
    public static final IntTag LOW_POWER_MODE = new IntTag("lowPowerMode");
    public static final IntTag BATTERY_TEMPERATURE = new IntTag("temperature");
    public static final StringTag NET_TYPE = new StringTag(XStateConstants.KEY_NETTYPE);
    public static final IntTag NET_QUALITY_LEVEL = new IntTag("netQualityLevel");
    public static final StringTag DEVICE_LEVEL = new StringTag("deviceLevel");
    public static final StringTag DEVICE_TYPE = new StringTag("deviceType");
    public static final LongTag LAST_COLD_START = new LongTag("lastColdStart");
    public static CopyOnWriteArrayList<String> spanWhiteList = new CopyOnWriteArrayList<>();

    public void finishMayDelayed(long j, String str) {
    }

    public void finishOnSite(long j, String str) {
    }

    public List<String> leadingKeysForTagsOutput() {
        return null;
    }

    public boolean shouldExportSpanStartLog() {
        return true;
    }

    public List<String> trailingKeysForTagsOutput() {
        return null;
    }

    public FalcoSpanImpl(Tracer tracer, String str, String str2, long j, Map<String, Object> map, List<Reference> list, String str3) {
        super(tracer, str2, j, map, list);
        this.standardStages = new StageList();
        this.customStages = new StageList();
        boolean z = false;
        this.traceSize = 0;
        this.logSize = 0;
        this.delayedFinishTimeMillis = 0L;
        this.status = "unfinished";
        this.falcoTracer = tracer;
        setTagInternal(MODULE, str2);
        setTagInternal(STATUS, 0);
        setTagInternal(LAYER, str3);
        if (isRootSpan()) {
            if (!TextUtils.isEmpty(str)) {
                setBaggageItem("_scene", str);
            } else {
                setBaggageItem("_scene", "unknownScene");
            }
        }
        String baggageItem = getBaggageItem("_stage");
        if (!TextUtils.isEmpty(baggageItem)) {
            setTagInternal(PARENT_STAGE, baggageItem);
            setBaggageItem("_stage", null);
        }
        if (isAllowLog() && !isFinished()) {
            z = true;
        }
        this.allowLog = z;
        this.allowMetricsReport = this.falcoTracer.isAllowMetricsReport(getBaggageItem("_scene"));
        if (this.allowLog && shouldExportSpanStartLog()) {
            this.falcoTracer.logger().startSpan(this);
        }
    }

    public final boolean isAllowLog() {
        if (Switcher.isLocalFullTraceV3Enable() || this.falcoTracer.isInSceneWhiteList(getScene())) {
            return true;
        }
        if (!this.falcoTracer.isInModuleWhiteList(getModule()) || !isRootSpan()) {
            return spanWhiteList.contains(context().toTraceId());
        }
        spanWhiteList.add(context().toTraceId());
        return true;
    }

    public String getScene() {
        return getBaggageItem("_scene");
    }

    public String getModule() {
        return String.valueOf(getTagItem(MODULE.getKey()));
    }

    @Override // com.taobao.analysis.p1452v3.FalcoSpan
    public void releaseLog(String str) {
        releaseLog(str, null);
    }

    public void releaseLog(String str, Map<String, ?> map) {
        if (this.allowLog) {
            this.logSize += str.length();
            this.falcoTracer.logger().releaseLog(this, formatLog(str, map));
        }
    }

    @Override // com.taobao.analysis.p1452v3.FalcoSpan
    public void setDelayFinishTime(long j) {
        if (j > 10000) {
            j = 10000;
        }
        this.delayedFinishTimeMillis = j;
        releaseLog("delayFinishTime=" + j);
    }

    @Override // com.taobao.analysis.p1452v3.FalcoSpan
    public void cancelDelayFinish() {
        Runnable runnable = this.delayedFinishTask;
        this.delayedFinishTimeMillis = 0L;
        this.delayedFinishTask = null;
        if (runnable != null) {
            ThreadPoolExecutorFactory.submitFalcoLifecycleTask(runnable);
        }
    }

    @Override // com.taobao.opentracing.api.Span
    public FalcoSpan log(String str) {
        if (this.allowLog && !TextUtils.isEmpty(str)) {
            this.logSize += str.length();
            this.falcoTracer.logger().releaseLog(this, formatLog(str, null));
        }
        return this;
    }

    @Override // com.taobao.analysis.p1452v3.FalcoSpan
    public void finish(String str) {
        finish(OTSpan.nowMicros(), str);
    }

    @Override // com.taobao.opentracing.api.Span
    public void finish() {
        finish("succeed");
    }

    @Override // com.taobao.opentracing.impl.OTSpan, com.taobao.opentracing.api.Span
    public void finish(long j) {
        finish(j, "succeed");
    }

    public void finish(final long j, final String str) {
        if (isFinished()) {
            return;
        }
        finishOnSite(j, str);
        setupEnvArgs();
        long j2 = this.delayedFinishTimeMillis;
        if (j2 > 0) {
            Runnable runnable = new Runnable() { // from class: com.taobao.analysis.v3.FalcoSpanImpl.1
                @Override // java.lang.Runnable
                public void run() {
                    FalcoSpanImpl.this.delayedFinishTask = null;
                    if (FalcoSpanImpl.this.isFinished()) {
                        return;
                    }
                    FalcoSpanImpl.this.finishMayDelayed(j, str);
                    FalcoSpanImpl.this.finishInternal(j, str);
                }
            };
            this.delayedFinishTask = runnable;
            ThreadPoolExecutorFactory.submitFalcoLifecycleTask(runnable, j2, TimeUnit.MILLISECONDS);
        } else {
            finishMayDelayed(j, str);
            finishInternal(j, str);
        }
    }

    public void finishInternal(long j, String str) {
        Iterable<Map.Entry<String, String>> iterable;
        Map<String, ?> map;
        Map<String, ?> mapTags;
        this.status = str;
        setTagInternal(STATUS, Integer.valueOf(getStatusCodeMap(str)));
        setStages();
        super.finish(j);
        if (this.allowLog) {
            this.falcoTracer.logger().finishSpan(this);
            if (isRootSpan()) {
                spanWhiteList.remove(context().toTraceId());
            }
        }
        if (this.allowMetricsReport) {
            this.falcoTracer.metricsFactory().commit(this);
        }
        Iterable<Map.Entry<String, String>> iterableBaggageItems = null;
        try {
            String scene = getScene();
            if (Tracer.getInstance().isRiverLogEnable() && Inspector.connected() && ("tap".equals(scene) || "touch".equals(scene))) {
                Iterable<Map.Entry<String, String>> iterableBaggageItems2 = context().baggageItems();
                try {
                    mapTags = tags();
                    try {
                        RVLLog.log(RVLLevel.Debug, "FalcoLog3", toString(iterableBaggageItems2, mapTags));
                        iterableBaggageItems = iterableBaggageItems2;
                    } catch (Throwable th) {
                        iterable = iterableBaggageItems2;
                        th = th;
                        map = mapTags;
                        ALog.m355e("falco.FalcoSpanImpl", "[finishInternal] error", null, th, new Object[0]);
                        iterableBaggageItems = iterable;
                        mapTags = map;
                    }
                } catch (Throwable th2) {
                    map = null;
                    iterable = iterableBaggageItems2;
                    th = th2;
                }
            } else {
                mapTags = null;
            }
        } catch (Throwable th3) {
            th = th3;
            iterable = null;
            map = null;
        }
        TMQRealTimeReporter tMQRealTimeReporterTmqReporter = Tracer.getInstance().tmqReporter();
        if (tMQRealTimeReporterTmqReporter == null) {
            return;
        }
        String module = getModule();
        if (tMQRealTimeReporterTmqReporter.shouldReport(module, this)) {
            if (iterableBaggageItems == null) {
                iterableBaggageItems = context().baggageItems();
            }
            if (mapTags == null) {
                mapTags = tags();
            }
            tMQRealTimeReporterTmqReporter.report(module, toJsonString(iterableBaggageItems, mapTags));
        }
    }

    public final void setupEnvArgs() {
        FalcoEnvironmentImpl globalInstance = FalcoEnvironmentImpl.getGlobalInstance();
        if (globalInstance == null) {
            return;
        }
        String strFalcoId = globalInstance.falcoId();
        FalcoDevicePortrait falcoDevicePortraitDevicePortrait = globalInstance.devicePortrait();
        FalcoProcessVisit falcoProcessVisitProcessVisit = globalInstance.processVisit();
        FalcoLaunchVisit falcoLaunchVisitLaunchVisit = globalInstance.launchVisit();
        FalcoFlowSession falcoFlowSessionFlowSession = globalInstance.flowSession();
        FalcoNetworkInfo falcoNetworkInfoNetworkInfo = globalInstance.networkInfo();
        FalcoBatteryInfo falcoBatteryInfoBatteryInfo = globalInstance.batteryInfo();
        setTagIfAbsent(ENV_FALCO_ID, strFalcoId);
        setTagIfAbsent(AFC_ID, falcoFlowSessionFlowSession.afcId);
        setTagIfAbsent(AFC_TYPE, falcoFlowSessionFlowSession.afcType);
        setTagIfAbsent(PROCESS_START, Long.valueOf(falcoProcessVisitProcessVisit.processStart));
        setTagIfAbsent(PROCESS_RECOVERY, Integer.valueOf(falcoProcessVisitProcessVisit.processRecovery));
        setTagIfAbsent(LAUNCH_START, Long.valueOf(falcoLaunchVisitLaunchVisit.launchStart));
        setTagIfAbsent(LAUNCH_TYPE, falcoLaunchVisitLaunchVisit.launchType);
        setTagIfAbsent(INSTALL_TYPE, falcoLaunchVisitLaunchVisit.installation);
        setTagIfAbsent(LAUNCH_STATUS, Integer.valueOf(falcoLaunchVisitLaunchVisit.launchStatus));
        setTagIfAbsent(LOW_POWER_MODE, Integer.valueOf(falcoBatteryInfoBatteryInfo.lowPowerMode));
        setTagIfAbsent(BATTERY_TEMPERATURE, Integer.valueOf(falcoBatteryInfoBatteryInfo.temperature));
        setTagIfAbsent(NET_TYPE, falcoNetworkInfoNetworkInfo.netType);
        setTagIfAbsent(NET_QUALITY_LEVEL, Integer.valueOf(falcoNetworkInfoNetworkInfo.netQualityLevel));
        setTagIfAbsent(DEVICE_LEVEL, falcoDevicePortraitDevicePortrait.deviceLevel);
        setTagIfAbsent(DEVICE_TYPE, falcoDevicePortraitDevicePortrait.deviceType);
        long j = falcoLaunchVisitLaunchVisit.lastColdStart;
        if (j > 0) {
            setTagIfAbsent(LAST_COLD_START, Long.valueOf(j));
        }
    }

    public final <T> void setTagIfAbsent(Tag<T> tag, T t) {
        if (getTagItem(tag.getKey()) == null) {
            setTagInternal(tag, t);
        }
    }

    public final int getStatusCodeMap(String str) {
        if ("succeed".equals(str)) {
            return 1;
        }
        if ("failed".equals(str)) {
            return 2;
        }
        return EventBusEnum.ResultType.RESULT_CANCEL.equals(str) ? 3 : 0;
    }

    public String getLayer() {
        return String.valueOf(getTagItem(LAYER.getKey()));
    }

    public void finishLastStandardStage(Long l) {
        int size = this.standardStages.size();
        if (size <= 0) {
            return;
        }
        for (int i = size - 1; i >= 0; i--) {
            FalcoStageImpl falcoStageImpl = this.standardStages.get(i);
            if (falcoStageImpl.finishTime <= 0) {
                falcoStageImpl.finish(l);
                return;
            }
        }
    }

    public final void setStages() {
        finishLastStandardStage(Long.valueOf(OTSpan.nowMicros()));
        StageList stageList = this.customStages.size() > 0 ? this.customStages : this.standardStages;
        if (stageList.isEmpty()) {
            return;
        }
        setTagInternal(STAGES, stageList);
    }

    @Override // com.taobao.analysis.p1452v3.FalcoSpan
    public FalcoStage customStage(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (FalcoStageImpl falcoStageImpl : this.customStages) {
            if (str.equals(falcoStageImpl.name())) {
                return falcoStageImpl;
            }
        }
        CustomStage customStage = new CustomStage(str);
        this.customStages.add(customStage);
        setBaggageItem("_stage", str);
        return customStage;
    }

    public FalcoStageImpl standardStage(@NonNull String str) {
        for (FalcoStageImpl falcoStageImpl : this.standardStages) {
            if (str.equals(falcoStageImpl.name())) {
                return falcoStageImpl;
            }
        }
        StandardStage standardStage = new StandardStage(str);
        this.standardStages.add(standardStage);
        if (this.customStages.size() <= 0) {
            setBaggageItem("_stage", str);
        }
        return standardStage;
    }

    public final String formatLog(String str, Map<String, ?> map) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(context().toTraceId());
        sb.append(SymbolExpUtil.SYMBOL_COMMA);
        sb.append(context().toSpanId());
        sb.append(SymbolExpUtil.SYMBOL_COMMA);
        sb.append(getModule());
        Object tagItem = getTagItem(STAGES.getKey());
        if (tagItem != null) {
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
            sb.append(tagItem);
        }
        sb.append("|");
        if (map != null && !map.isEmpty()) {
            sb.append(DinamicConstant.DINAMIC_PREFIX_AT);
            sb.append("{");
            boolean z = false;
            for (Map.Entry<String, ?> entry : map.entrySet()) {
                if (z) {
                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                }
                sb.append(Utils.urlEncode(entry.getKey()));
                sb.append("=");
                sb.append(Utils.urlEncode(String.valueOf(entry.getValue())));
                z = true;
            }
            sb.append(C3781i.f5608d);
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
        }
        sb.append(str);
        return sb.toString();
    }

    public String toString() {
        return toString(context().baggageItems(), tags());
    }

    public final String toString(Iterable<Map.Entry<String, String>> iterable, Map<String, ?> map) {
        String strBasicFieldOutput = basicFieldOutput();
        String strBagsOutput = bagsOutput(iterable);
        String strTagsOutput = tagsOutput(map);
        Object tagItem = getTagItem(STAGES.getKey());
        String strValueOf = tagItem != null ? String.valueOf(tagItem) : null;
        LinkedList linkedList = new LinkedList();
        if (!TextUtils.isEmpty(strValueOf)) {
            linkedList.addFirst(strValueOf);
            linkedList.addFirst("|");
        }
        if (!TextUtils.isEmpty(strTagsOutput)) {
            linkedList.addFirst(strTagsOutput);
            linkedList.addFirst("|");
        } else if (!linkedList.isEmpty()) {
            linkedList.addFirst("|");
        }
        if (!TextUtils.isEmpty(strBagsOutput)) {
            linkedList.addFirst(strBagsOutput);
            linkedList.addFirst("|");
        } else if (!linkedList.isEmpty()) {
            linkedList.addFirst("|");
        }
        linkedList.addFirst(strBasicFieldOutput);
        StringBuilder sb = new StringBuilder();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
        }
        String string = sb.toString();
        this.traceSize += string.length();
        return string;
    }

    public String getParentStage() {
        Object tagItem = getTagItem(PARENT_STAGE.getKey());
        if (tagItem != null) {
            return String.valueOf(tagItem);
        }
        return "";
    }

    public int getLogSize() {
        return this.logSize;
    }

    public int getTraceSize() {
        return this.traceSize;
    }

    private <T> void setTagInternal(Tag<T> tag, T t) {
        super.setTag(tag, t);
    }

    public final String basicFieldOutput() {
        boolean z;
        String module = getModule();
        String strOperationName = operationName();
        String parentStage = getParentStage();
        StringBuilder sb = new StringBuilder();
        sb.append(context().toTraceId());
        sb.append(SymbolExpUtil.SYMBOL_COMMA);
        sb.append(context().toSpanId());
        sb.append(SymbolExpUtil.SYMBOL_COMMA);
        sb.append(Utils.urlEncode(module));
        sb.append(SymbolExpUtil.SYMBOL_COMMA);
        sb.append(Utils.urlEncode(getScene()));
        sb.append(SymbolExpUtil.SYMBOL_COMMA);
        sb.append(Utils.urlEncode(getLayer()));
        sb.append(SymbolExpUtil.SYMBOL_COMMA);
        sb.append(startTime());
        sb.append(SymbolExpUtil.SYMBOL_COMMA);
        sb.append(getDurationMicroseconds());
        sb.append(SymbolExpUtil.SYMBOL_COMMA);
        sb.append(getStatusCodeMap(this.status));
        if (TextUtils.isEmpty(strOperationName) || strOperationName.equals(module)) {
            z = false;
        } else {
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
            sb.append(Utils.urlEncode(strOperationName));
            z = true;
        }
        if (!TextUtils.isEmpty(parentStage)) {
            if (!z) {
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
            sb.append(Utils.urlEncode(parentStage));
        }
        return sb.toString();
    }

    public final String bagsOutput(Iterable<Map.Entry<String, String>> iterable) {
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        for (Map.Entry<String, String> entry : iterable) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value) && !"_scene".equals(key) && !"_stage".equals(key)) {
                if (z) {
                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                }
                sb.append(Utils.urlEncode(key));
                sb.append("=");
                sb.append(Utils.urlEncode(value));
                z = true;
            }
        }
        return sb.toString();
    }

    public final String tagsOutput(Map<String, ?> map) {
        boolean z;
        String strOrderedTagOutput = orderedTagOutput(map, leadingKeysForTagsOutput());
        String strOrderedTagOutput2 = orderedTagOutput(map, trailingKeysForTagsOutput());
        String strOtherTagOutput = otherTagOutput(map);
        StringBuilder sb = new StringBuilder();
        boolean z2 = true;
        if (TextUtils.isEmpty(strOrderedTagOutput)) {
            z = false;
        } else {
            sb.append(strOrderedTagOutput);
            z = true;
        }
        if (TextUtils.isEmpty(strOtherTagOutput)) {
            z2 = z;
        } else {
            if (z) {
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            sb.append(strOtherTagOutput);
        }
        if (!TextUtils.isEmpty(strOrderedTagOutput2)) {
            if (z2) {
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            sb.append(strOrderedTagOutput2);
        }
        return sb.toString();
    }

    public final String orderedTagOutput(Map<String, ?> map, List<String> list) {
        Object objRemove;
        if (list == null || list.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        for (String str : list) {
            if (!TextUtils.isEmpty(str) && (objRemove = map.remove(str)) != null) {
                if (z) {
                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                }
                sb.append(Utils.urlEncode(str));
                sb.append("=");
                sb.append(Utils.urlEncode(String.valueOf(objRemove)));
                z = true;
            }
        }
        return sb.toString();
    }

    public final String otherTagOutput(Map<String, ?> map) {
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (!TextUtils.isEmpty(key) && value != null && !LAYER.getKey().equals(key) && !MODULE.getKey().equals(key) && !STATUS.getKey().equals(key) && !STAGES.getKey().equals(key) && !PARENT_STAGE.getKey().equals(key)) {
                if (z) {
                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                }
                sb.append(Utils.urlEncode(key));
                sb.append("=");
                sb.append(Utils.urlEncode(String.valueOf(value)));
                z = true;
            }
        }
        return sb.toString();
    }

    public final String toJsonString(Iterable<Map.Entry<String, String>> iterable, Map<String, ?> map) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("finishTime", finishTime());
            JSONObject jSONObject2 = new JSONObject();
            if (iterable != null) {
                for (Map.Entry<String, String> entry : iterable) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put("baggage", jSONObject2);
            Object tagItem = getTagItem(STAGES.getKey());
            JSONArray jSONArray = new JSONArray();
            if (tagItem instanceof List) {
                Iterator it = ((List) tagItem).iterator();
                while (it.hasNext()) {
                    jSONArray.put(String.valueOf(it.next()));
                }
            }
            jSONObject.put("stages", jSONArray);
            jSONObject.put("traceID", context().toTraceId());
            jSONObject.put("scene", getScene());
            jSONObject.put(C5735bn.f21301l, new JSONObject((Map<?, ?>) map));
            jSONObject.put("spanID", context().toSpanId());
            jSONObject.put("module", getModule());
            jSONObject.put("operationName", operationName());
            jSONObject.put("layer", getLayer());
            jSONObject.put("errorCode", getTagItem("errorCode"));
            jSONObject.put("startTime", startTime());
            jSONObject.put("status", this.status);
            jSONObject.put("pStage", getParentStage());
            return jSONObject.toString();
        } catch (Exception e) {
            ALog.m355e("falco.FalcoSpanImpl", "[toJsonString] error", null, e, new Object[0]);
            return "";
        }
    }
}
