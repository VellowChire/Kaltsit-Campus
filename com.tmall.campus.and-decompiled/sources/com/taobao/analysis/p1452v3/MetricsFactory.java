package com.taobao.analysis.p1452v3;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import anet.channel.util.ALog;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.MonitorItemConstants;
import com.baidu.mobads.sdk.internal.C5735bn;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.internal.UTOriginalCustomHitBuilder;
import com.taobao.analysis.fulltrace.FullTraceAnalysis;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.analysis.util.ThreadPoolExecutorFactory;
import com.taobao.opentracing.impl.Utils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: loaded from: classes6.dex */
public class MetricsFactory {
    public final FalcoTracer falcoTracer;
    public volatile List<HighSamplingRule> highSamplingNameList;
    public volatile String nameListConfig;
    public volatile boolean reportLaunchUt;
    public final List<String> moduleList = new ArrayList();
    public final Map<String, String> spanMetricMap = new HashMap();
    public final Set<String> dimensionKeys = new HashSet();
    public final Set<String> measureKeys = new HashSet();

    public MetricsFactory(FalcoTracer falcoTracer) {
        this.falcoTracer = falcoTracer;
        initSpanMetricMap();
        fillDimension();
        fillMeasure();
    }

    public void init(boolean z, String str) {
        this.reportLaunchUt = z;
        if (z) {
            ALog.m356e("falco.Metrics", "[init] report launch span to ut enabled", null, new Object[0]);
        }
        if (!TextUtils.isEmpty(str)) {
            this.nameListConfig = str;
            return;
        }
        if (SceneIdentifier.isGrayVersion()) {
            ArrayList arrayList = new ArrayList(2);
            HighSamplingRule highSamplingRule = new HighSamplingRule();
            highSamplingRule.addCondition("_module", "falco_load");
            highSamplingRule.addCondition("techStack", "canvas");
            arrayList.add(highSamplingRule);
            HighSamplingRule highSamplingRule2 = new HighSamplingRule();
            highSamplingRule2.addCondition("_module", "themis_load");
            highSamplingRule2.addCondition("techStack", "canvas");
            arrayList.add(highSamplingRule2);
            this.highSamplingNameList = arrayList;
        }
    }

    public final void initSpanMetricMap() {
        this.spanMetricMap.put(FalcoSpanImpl.MODULE.getKey(), "module");
        this.spanMetricMap.put(FalcoSpanImpl.LAYER.getKey(), "layer");
        this.spanMetricMap.put(FalcoSpanImpl.STATUS.getKey(), "status");
        this.spanMetricMap.put(FalcoSpanImpl.STAGES.getKey(), "stages");
        this.spanMetricMap.put(FalcoSpanImpl.PARENT_STAGE.getKey(), "pStage");
        this.spanMetricMap.put("_scene", "scene");
    }

    public final String convertToMetricFiled(String str) {
        String str2 = this.spanMetricMap.get(str);
        return TextUtils.isEmpty(str2) ? str : str2;
    }

    public final void fillDimension() {
        this.dimensionKeys.add("traceID");
        this.dimensionKeys.add("spanID");
        this.dimensionKeys.add("operationName");
        this.dimensionKeys.add("startTime");
        this.dimensionKeys.add("finishTime");
        this.dimensionKeys.add(C5735bn.f21301l);
        this.dimensionKeys.add("baggage");
        this.dimensionKeys.add("traceSize");
        this.dimensionKeys.add("logSize");
        this.dimensionKeys.add(convertToMetricFiled(FalcoSpanImpl.MODULE.getKey()));
        this.dimensionKeys.add(convertToMetricFiled(FalcoSpanImpl.LAYER.getKey()));
        this.dimensionKeys.add(convertToMetricFiled(FalcoSpanImpl.STATUS.getKey()));
        this.dimensionKeys.add(convertToMetricFiled(FalcoSpanImpl.STAGES.getKey()));
        this.dimensionKeys.add(convertToMetricFiled(FalcoSpanImpl.PARENT_STAGE.getKey()));
        this.dimensionKeys.add(convertToMetricFiled("_scene"));
        this.dimensionKeys.add(FalcoSpan.ERROR_CODE.getKey());
    }

    public final void fillMeasure() {
        this.measureKeys.add(FalcoNetworkAbilitySpan.REQ_INFLATE_SIZE.getKey());
        this.measureKeys.add(FalcoNetworkAbilitySpan.REQ_DEFLATE_SIZE.getKey());
        this.measureKeys.add(FalcoNetworkAbilitySpan.RSP_INFLATE_SIZE.getKey());
        this.measureKeys.add(FalcoNetworkAbilitySpan.RSP_DEFLATE_SIZE.getKey());
        this.measureKeys.add(FalcoNetworkAbilitySpan.DESERIALIZE_TIME.getKey());
        this.measureKeys.add(FalcoNetworkAbilitySpan.MTOP_SIGN_TIME.getKey());
        this.measureKeys.add(FalcoNetworkAbilitySpan.FIRST_DATA_TIME.getKey());
        this.measureKeys.add(FalcoNetworkAbilitySpan.SEND_DATA_TIME.getKey());
        this.measureKeys.add(FalcoNetworkAbilitySpan.DISK_CACHE_LOOKUP_TIME.getKey());
    }

    public void commit(@NonNull final FalcoSpanImpl falcoSpanImpl) {
        ThreadPoolExecutorFactory.submitFullTraceTask(new Runnable() { // from class: com.taobao.analysis.v3.MetricsFactory.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    MetricsFactory.this.commitSpanToFullSamplingTable(falcoSpanImpl, MetricsFactory.this.commitSpanToSamplingTable(falcoSpanImpl));
                } catch (Exception unused) {
                }
            }
        });
    }

    public final Pair<Map<String, String>, Map<String, Double>> commitSpanToSamplingTable(FalcoSpanImpl falcoSpanImpl) {
        String module = falcoSpanImpl.getModule();
        if (TextUtils.isEmpty(module)) {
            return null;
        }
        String strTrim = module.trim();
        if (!this.moduleList.contains(strTrim)) {
            this.moduleList.add(strTrim);
            if (this.falcoTracer.metrics() != null) {
                this.falcoTracer.metrics().onRegister("falco", strTrim, this.measureKeys, this.dimensionKeys);
            }
        }
        try {
            Pair<Map<String, String>, Map<String, Double>> pairExtractMonitorInfo = extractMonitorInfo(falcoSpanImpl);
            commitMetrics(strTrim, (Map) pairExtractMonitorInfo.first, (Map) pairExtractMonitorInfo.second);
            return pairExtractMonitorInfo;
        } catch (Exception e) {
            ALog.m355e("falco.Metrics", "[commitSpanToSamplingTable] error.", null, e, new Object[0]);
            return null;
        }
    }

    public final void commitSpanToFullSamplingTable(FalcoSpanImpl falcoSpanImpl, Pair<Map<String, String>, Map<String, Double>> pair) {
        if (pair == null || pair.first == null || pair.second == null) {
            return;
        }
        String module = falcoSpanImpl.getModule();
        if (TextUtils.isEmpty(module)) {
            return;
        }
        try {
            if (isImportant(module, falcoSpanImpl)) {
                ALog.m356e("falco.Metrics", "[commitSpanToFullSamplingTable] is important mtop api or user", null, new Object[0]);
                commitSpanToFullSamplingTable(module, "_monitor", (Map) pair.first, (Map) pair.second);
            }
            if (isHighSampling(module, falcoSpanImpl)) {
                ALog.m356e("falco.Metrics", "[commitSpanToFullSamplingTable] is high sampling module", null, new Object[0]);
                commitSpanToFullSamplingTable(module, "_high_sample", (Map) pair.first, (Map) pair.second);
            }
            if (this.reportLaunchUt) {
                commitLaunchSpanToUt(module, falcoSpanImpl, (Map) pair.first, (Map) pair.second);
            }
        } catch (Exception e) {
            ALog.m355e("falco.Metrics", "[commitSpanToSamplingTable] error.", null, e, new Object[0]);
        }
    }

    public final void commitSpanToFullSamplingTable(String str, String str2, Map<String, String> map, Map<String, Double> map2) throws Exception {
        String str3 = str.trim() + str2;
        if (!this.moduleList.contains(str3)) {
            this.moduleList.add(str3);
            if (this.falcoTracer.metrics() != null) {
                this.falcoTracer.metrics().onRegister("falco", str3, this.measureKeys, this.dimensionKeys);
            }
        }
        commitMetrics(str3, map, map2);
    }

    public final void commitLaunchSpanToUt(String str, FalcoSpanImpl falcoSpanImpl, Map<String, String> map, Map<String, Double> map2) {
        Object tagItem;
        if ("falco_load".equals(str)) {
            tagItem = falcoSpanImpl.getTagItem("touchCategory");
        } else {
            tagItem = "falco_touch".equals(str) ? falcoSpanImpl.getTagItem("category") : null;
        }
        if ("launch".equals(tagItem)) {
            HashMap map3 = new HashMap(map);
            for (Map.Entry<String, Double> entry : map2.entrySet()) {
                map3.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
            UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder("Falco_UT", 19997, str + "_launch", "arg2", "arg3", map3).build());
        }
    }

    public final void commitMetrics(String str, Map<String, String> map, Map<String, Double> map2) throws Exception {
        if (ALog.isPrintLog(1)) {
            ALog.m354d("falco.Metrics", "[commitMetrics]", null, "point", str, TypedValues.Custom.S_DIMENSION, map, "measure", map2);
        }
        if (this.falcoTracer.metrics() != null) {
            this.falcoTracer.metrics().onCommit("falco", str, map2, map);
        }
    }

    public final Pair<Map<String, String>, Map<String, Double>> extractMonitorInfo(FalcoSpanImpl falcoSpanImpl) {
        double dDoubleValue;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put("traceSize", Double.valueOf(falcoSpanImpl.getTraceSize()));
        map2.put("logSize", Double.valueOf(falcoSpanImpl.getLogSize()));
        map.put("traceID", falcoSpanImpl.context().toTraceId());
        map.put("spanID", falcoSpanImpl.context().toSpanId());
        map.put("operationName", falcoSpanImpl.operationName());
        map.put("startTime", String.valueOf(falcoSpanImpl.startTime()));
        map.put("finishTime", String.valueOf(falcoSpanImpl.finishTime()));
        map.put(convertToMetricFiled("_scene"), falcoSpanImpl.getScene());
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, ?> entry : falcoSpanImpl.tags().entrySet()) {
            String strConvertToMetricFiled = convertToMetricFiled(entry.getKey());
            String strValueOf = String.valueOf(entry.getValue() != null ? entry.getValue() : "");
            if (this.dimensionKeys.contains(strConvertToMetricFiled)) {
                map.put(strConvertToMetricFiled, strValueOf);
            } else if (this.measureKeys.contains(strConvertToMetricFiled)) {
                try {
                    dDoubleValue = Double.valueOf(strValueOf).doubleValue();
                } catch (Exception unused) {
                    dDoubleValue = 0.0d;
                }
                map2.put(strConvertToMetricFiled, Double.valueOf(dDoubleValue));
            } else {
                if (sb.length() > 0) {
                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                }
                sb.append(Utils.urlEncode(strConvertToMetricFiled));
                sb.append("=");
                sb.append(Utils.urlEncode(strValueOf));
            }
        }
        if (sb.length() > 0) {
            map.put(C5735bn.f21301l, sb.toString());
        }
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, String> entry2 : falcoSpanImpl.context().baggageItems()) {
            String key = entry2.getKey();
            String value = entry2.getValue();
            if (!"_scene".equals(key)) {
                if (sb2.length() > 0) {
                    sb2.append(SymbolExpUtil.SYMBOL_COMMA);
                }
                sb2.append(Utils.urlEncode(key));
                sb2.append("=");
                sb2.append(Utils.urlEncode(value));
            }
        }
        if (sb2.length() > 0) {
            map.put("baggage", sb2.toString());
        }
        return new Pair<>(map, map2);
    }

    public final boolean isImportant(String str, FalcoSpanImpl falcoSpanImpl) {
        return FullTraceAnalysis.getInstance().isImportantMtopApi("mtop".equals(str) ? (String) falcoSpanImpl.getTagItem(FalcoNetworkAbilitySpan.API_NAME.getKey()) : null) || FullTraceAnalysis.getInstance().isImportantUser();
    }

    public final boolean isHighSampling(String str, FalcoSpanImpl falcoSpanImpl) {
        if (this.highSamplingNameList == null) {
            this.highSamplingNameList = new ArrayList();
            if (!TextUtils.isEmpty(this.nameListConfig)) {
                try {
                    JSONArray jSONArray = new JSONArray(this.nameListConfig);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        this.highSamplingNameList.add(new HighSamplingRule(jSONArray.getJSONObject(i)));
                    }
                } catch (Exception e) {
                    ALog.m355e("falco.Metrics", "[isHighSampling] error", null, e, new Object[0]);
                }
            }
        }
        try {
            if (this.highSamplingNameList.isEmpty()) {
                return false;
            }
            HashMap map = new HashMap(2);
            Iterator<HighSamplingRule> it = this.highSamplingNameList.iterator();
            while (it.hasNext()) {
                if (it.next().matched(falcoSpanImpl, map)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e2) {
            ALog.m355e("falco.Metrics", "[isHighSampling] error", null, e2, new Object[0]);
            return false;
        }
    }

    public static final class HighSamplingRule {
        public final List<HighSamplingCondition> mConditions = new ArrayList(2);

        public HighSamplingRule() {
        }

        public HighSamplingRule(JSONObject jSONObject) {
            if (jSONObject == null || jSONObject.length() == 0) {
                return;
            }
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.mConditions.add(new HighSamplingCondition(next, jSONObject.get(next)));
                }
            } catch (Exception e) {
                ALog.m355e("falco.Metrics", "[HighSamplingRule] error", null, e, new Object[0]);
            }
        }

        public boolean matched(FalcoSpanImpl falcoSpanImpl, Map<String, Object> map) {
            if (this.mConditions.isEmpty()) {
                return false;
            }
            Iterator<HighSamplingCondition> it = this.mConditions.iterator();
            while (it.hasNext()) {
                if (!it.next().matched(falcoSpanImpl, map)) {
                    return false;
                }
            }
            return true;
        }

        public void addCondition(String str, Object obj) {
            this.mConditions.add(new HighSamplingCondition(str, obj));
        }
    }

    public static final class HighSamplingCondition {
        public String mHost;
        public final boolean mIsUrlPattern;
        public final String mKey;
        public String mPath;
        public boolean mUrlPatternParsed;
        public final Object mVal;

        public HighSamplingCondition(String str, Object obj) {
            this.mKey = str;
            this.mVal = obj;
            this.mIsUrlPattern = !TextUtils.isEmpty(str) && str.endsWith(MonitorItemConstants.KEY_URL);
        }

        public boolean matched(FalcoSpanImpl falcoSpanImpl, Map<String, Object> map) {
            Object tagItem;
            try {
                if (map.containsKey(this.mKey)) {
                    tagItem = map.get(this.mKey);
                } else {
                    tagItem = falcoSpanImpl.getTagItem(this.mKey);
                    map.put(this.mKey, tagItem);
                }
                if (this.mIsUrlPattern) {
                    return matchedUrlPattern(tagItem);
                }
                return tagItem != null && tagItem.equals(this.mVal);
            } catch (Exception e) {
                ALog.m355e("falco.Metrics", "[matched] error", null, e, new Object[0]);
                return false;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x0093  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean matchedUrlPattern(Object obj) {
            boolean z;
            if (!this.mUrlPatternParsed) {
                this.mUrlPatternParsed = true;
                Object obj2 = this.mVal;
                if (obj2 instanceof String) {
                    for (String str : ((String) obj2).split(SymbolExpUtil.SYMBOL_COMMA)) {
                        String[] strArrSplit = str.split("=");
                        if (strArrSplit.length == 2) {
                            if ("host".equals(strArrSplit[0])) {
                                this.mHost = strArrSplit[1];
                            } else if (FileProvider.ATTR_PATH.equals(strArrSplit[0])) {
                                this.mPath = strArrSplit[1];
                            }
                        }
                    }
                }
            }
            if ((TextUtils.isEmpty(this.mHost) && TextUtils.isEmpty(this.mPath)) || !(obj instanceof String)) {
                return false;
            }
            try {
                Uri uri = Uri.parse((String) obj);
                boolean z2 = TextUtils.isEmpty(this.mHost) || this.mHost.equals(uri.getHost());
                if (!TextUtils.isEmpty(this.mPath)) {
                    z = this.mPath.equals(uri.getPath());
                }
                return z2 && z;
            } catch (Exception e) {
                ALog.m355e("falco.Metrics", "[matchedUrlPattern] error", null, e, new Object[0]);
                return false;
            }
        }
    }
}
