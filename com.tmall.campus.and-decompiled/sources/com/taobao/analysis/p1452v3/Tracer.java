package com.taobao.analysis.p1452v3;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import anet.channel.util.ALog;
import com.taobao.analysis.p1452v3.FalcoTracer;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.analysis.util.Switcher;
import com.taobao.falco.FalcoEnvironmentImpl;
import com.taobao.falco.FalcoExceptionReporterImpl;
import com.taobao.falco.FalcoGcActionMonitor;
import com.taobao.falco.FalcoLifecycleActionMonitor;
import com.taobao.falco.FalcoLifecycleActionSpanImpl;
import com.taobao.falco.FalcoLoadActionMonitor;
import com.taobao.falco.FalcoLoadActionSpan;
import com.taobao.falco.FalcoLoadActionSpanImpl;
import com.taobao.falco.FalcoLocalTool;
import com.taobao.falco.FalcoNativePageLifecycleCallbacks;
import com.taobao.falco.FalcoScreenshotMonitor;
import com.taobao.falco.FalcoScreenshotMonitorImpl;
import com.taobao.falco.FalcoTouchActionSpan;
import com.taobao.falco.FalcoViewNavigator;
import com.taobao.falco.FalcoWiFiLowLatency;
import com.taobao.opentracing.api.Span;
import com.taobao.opentracing.api.SpanContext;
import com.taobao.opentracing.api.propagation.Format;
import com.taobao.opentracing.api.propagation.TextMapAdapter;
import com.taobao.opentracing.impl.OTSpan;
import com.taobao.opentracing.impl.OTTracer;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.log.logger.SpanLogger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import mtopsdk.security.util.SignConstants;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes6.dex */
public class Tracer extends OTTracer implements FalcoTracer {
    public CopyOnWriteArrayList<String> allowEnvReportList;
    public CopyOnWriteArrayList<String> allowMetricsList;
    public final List<String> boolTypeConfigKeys;
    public long diagnosisTriggerPeriod;
    public long diagnosisTriggerThreshold;
    public boolean isDiagnosisReportEnable;
    public boolean isEnvEnable;
    public boolean isEnvInjectEnable;
    public boolean isFullTraceV3Enable;
    public volatile boolean isInitialized;
    public boolean isLoadEnable;
    public boolean isRiverLogEnable;
    public FalcoLifecycleActionMonitor lifeCycleMonitor;
    public FalcoLoadActionMonitor loadActionMonitor;
    public final List<String> longTypeConfigKeys;
    public FalcoMetrics metrics;
    public MetricsFactory metricsFactory;
    public CopyOnWriteArrayList<String> moduleWhiteList;
    public CopyOnWriteArrayList<String> sceneWhiteList;
    public FalcoScreenshotMonitorImpl screenshotMonitor;
    public SharedPreferences sharedPreferences;
    public TMQRealTimeReporter tmqReporter;

    public static class Holder {
        public static final Tracer INSTANCE = new Tracer();
    }

    public Tracer() {
        super(new FalcoScopeManagerImpl());
        this.isFullTraceV3Enable = true;
        this.isLoadEnable = true;
        this.isEnvEnable = true;
        this.isEnvInjectEnable = true;
        this.isRiverLogEnable = true;
        this.isDiagnosisReportEnable = false;
        this.diagnosisTriggerThreshold = 6000L;
        this.diagnosisTriggerPeriod = 600000L;
        this.isInitialized = false;
        this.moduleWhiteList = new CopyOnWriteArrayList<>();
        this.sceneWhiteList = new CopyOnWriteArrayList<>();
        this.allowMetricsList = new CopyOnWriteArrayList<>();
        this.allowEnvReportList = new CopyOnWriteArrayList<>();
        ArrayList arrayList = new ArrayList(17);
        this.boolTypeConfigKeys = arrayList;
        arrayList.add("falco_enable");
        arrayList.add("falco_load_enable");
        arrayList.add("load_hook_activity_enable");
        arrayList.add("falco_lifecycle_enable");
        arrayList.add("load_hook_window_enable");
        arrayList.add("falco_env_enable");
        arrayList.add("env_inject_enable");
        arrayList.add("env_cpu_report_v2_enable");
        arrayList.add("falco_exception_reporter_enable");
        arrayList.add("falco_gc_monitor_enable");
        arrayList.add("falco_scroll_gc_enable");
        arrayList.add("falco_weak_gc_enable");
        arrayList.add("falco_diagnose_report_enable");
        arrayList.add("load_hook_window_global_enable");
        arrayList.add("falco_report_tmq_enable");
        arrayList.add("falco_report_launch_ut");
        ArrayList arrayList2 = new ArrayList(3);
        this.longTypeConfigKeys = arrayList2;
        arrayList2.add("falco_diagnose_trigger_threshold");
        arrayList2.add("falco_diagnose_trigger_period");
        arrayList2.add("falco_rage_click_distance");
    }

    public static Tracer getInstance() {
        return Holder.INSTANCE;
    }

    public void updateRemoteConfig(String str) {
        Iterator<String> it = this.boolTypeConfigKeys.iterator();
        while (it.hasNext()) {
            updateBoolConfig(str, it.next());
        }
        Iterator<String> it2 = this.longTypeConfigKeys.iterator();
        while (it2.hasNext()) {
            updateLongConfig(str, it2.next());
        }
        updateStringConfig(str, "ut_high_sample_rules");
        updateStringConfig(str, "report_tmq_name_list");
        Boolean boolUpdateBoolConfig = updateBoolConfig(str, "falco_riverlog_enable");
        if (boolUpdateBoolConfig != null) {
            this.isRiverLogEnable = boolUpdateBoolConfig.booleanValue();
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayListUpdateStringListConfig = updateStringListConfig(str, "env_report_whitelist");
        if (copyOnWriteArrayListUpdateStringListConfig != null) {
            this.allowEnvReportList = copyOnWriteArrayListUpdateStringListConfig;
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayListUpdateStringListConfig2 = updateStringListConfig(str, "log_module_whitelist");
        if (copyOnWriteArrayListUpdateStringListConfig2 != null) {
            this.moduleWhiteList = copyOnWriteArrayListUpdateStringListConfig2;
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayListUpdateStringListConfig3 = updateStringListConfig(str, "log_scene_whitelist");
        if (copyOnWriteArrayListUpdateStringListConfig3 != null) {
            this.sceneWhiteList = copyOnWriteArrayListUpdateStringListConfig3;
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayListUpdateStringListConfig4 = updateStringListConfig(str, "ut_scene_whitelist");
        if (copyOnWriteArrayListUpdateStringListConfig4 != null) {
            this.allowMetricsList = copyOnWriteArrayListUpdateStringListConfig4;
        }
    }

    public final Boolean updateBoolConfig(String str, String str2) {
        String config;
        try {
            config = OrangeConfig.getInstance().getConfig(str, str2, null);
        } catch (Exception e) {
            ALog.m355e("falco.Tracer", "[updateBoolConfig] error for key " + str2, null, e, new Object[0]);
        }
        if (!TextUtils.isEmpty(config)) {
            Boolean boolValueOf = Boolean.valueOf(config);
            SharedPreferences sharedPreferences = this.sharedPreferences;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putBoolean(str2, boolValueOf.booleanValue()).apply();
            }
            return boolValueOf;
        }
        removeRemoteConfig(str2);
        return null;
    }

    public final Long updateLongConfig(String str, String str2) {
        String config;
        try {
            config = OrangeConfig.getInstance().getConfig(str, str2, null);
        } catch (Exception e) {
            ALog.m355e("falco.Tracer", "[updateLongConfig] error for key " + str2, null, e, new Object[0]);
        }
        if (!TextUtils.isEmpty(config)) {
            Long lValueOf = Long.valueOf(config);
            SharedPreferences sharedPreferences = this.sharedPreferences;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putLong(str2, lValueOf.longValue()).apply();
            }
            return lValueOf;
        }
        removeRemoteConfig(str2);
        return null;
    }

    public final String updateStringConfig(String str, String str2) {
        try {
            String config = OrangeConfig.getInstance().getConfig(str, str2, null);
            updateWhiteListConfig(str2, config);
            return config;
        } catch (Exception e) {
            ALog.m355e("falco.Tracer", "[updateStringConfig] error for key " + str2, null, e, new Object[0]);
            return null;
        }
    }

    public final CopyOnWriteArrayList<String> updateStringListConfig(String str, String str2) {
        try {
            String config = OrangeConfig.getInstance().getConfig(str, str2, null);
            updateWhiteListConfig(str2, config);
            if (!TextUtils.isEmpty(config)) {
                return parseString(config, new String[0]);
            }
        } catch (Exception e) {
            ALog.m355e("falco.Tracer", "[updateStringListConfig] error for key " + str2, null, e, new Object[0]);
        }
        return null;
    }

    public final void removeRemoteConfig(String str) {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove(str).apply();
        }
    }

    public void updateWhiteListConfig(String str, String str2) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str) || (sharedPreferences = this.sharedPreferences) == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (!TextUtils.isEmpty(str2)) {
            editorEdit.putString(str, str2).apply();
        } else {
            editorEdit.remove(str).apply();
        }
    }

    public boolean isInSceneWhiteList(String str) {
        if (TextUtils.isEmpty(str) || this.sceneWhiteList.size() <= 0) {
            return false;
        }
        return this.sceneWhiteList.contains(str);
    }

    public boolean isInModuleWhiteList(String str) {
        if (TextUtils.isEmpty(str) || this.moduleWhiteList.size() <= 0) {
            return false;
        }
        return this.moduleWhiteList.contains(str);
    }

    public final CopyOnWriteArrayList<String> parseString(String str, String... strArr) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        if (TextUtils.isEmpty(str)) {
            if (strArr != null && strArr.length > 0) {
                copyOnWriteArrayList.addAll(Arrays.asList(strArr));
            }
            return copyOnWriteArrayList;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String string = jSONArray.getString(i);
                if (!string.isEmpty()) {
                    copyOnWriteArrayList.add(string);
                }
            }
        } catch (Exception e) {
            ALog.m355e("falco.Tracer", "parse failed", null, e, new Object[0]);
        }
        return copyOnWriteArrayList;
    }

    public void init() {
        init(FalcoGlobal.retrieveContext());
    }

    public synchronized void init(Context context) {
        if (this.isInitialized) {
            return;
        }
        if (context == null) {
            return;
        }
        FalcoGlobal.setContext(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences("falco", 0);
        this.sharedPreferences = sharedPreferences;
        boolean z = sharedPreferences.getBoolean("falco_enable", true);
        this.isFullTraceV3Enable = z;
        if (!z && !Switcher.isLocalFullTraceV3Enable()) {
            ALog.m356e("falco.Tracer", "full trace v3 close.", null, new Object[0]);
            return;
        }
        FalcoGlobalTracer.setTracerDelegate(this);
        FalcoNativePageLifecycleCallbacks.getInstance().init(context);
        try {
            registerLogger(new SpanLogger());
        } catch (Throwable unused) {
            ALog.m356e("falco.Tracer", "[registerLogger]error", null, new Object[0]);
        }
        String string = this.sharedPreferences.getString("ut_high_sample_rules", null);
        boolean z2 = this.sharedPreferences.getBoolean("falco_report_launch_ut", SceneIdentifier.isGrayVersion());
        MetricsFactory metricsFactory = new MetricsFactory(this);
        this.metricsFactory = metricsFactory;
        metricsFactory.init(z2, string);
        registerMetrics(new DefaultFalcoMetricsImpl());
        this.moduleWhiteList = parseString(this.sharedPreferences.getString("log_module_whitelist", null), new String[0]);
        this.sceneWhiteList = parseString(this.sharedPreferences.getString("log_scene_whitelist", null), "Network_App_Status", "tap", "touch", SignConstants.MIDDLE_PARAM_ENV, "gc", "lifecycle");
        this.allowMetricsList = parseString(this.sharedPreferences.getString("ut_scene_whitelist", null), "tap", "touch", "lifecycle");
        this.allowEnvReportList = parseString(this.sharedPreferences.getString("env_report_whitelist", null), "visit", "network", "sysload");
        boolean z3 = this.sharedPreferences.getBoolean("falco_load_enable", true);
        this.isLoadEnable = z3;
        if (z3 || Switcher.isLocalFullTraceV3Enable()) {
            ALog.m356e("falco.Tracer", "full trace load action enable.", null, new Object[0]);
            boolean z4 = this.sharedPreferences.getBoolean("load_hook_activity_enable", true);
            boolean z5 = this.sharedPreferences.getBoolean("load_hook_window_enable", true);
            boolean z6 = this.sharedPreferences.getBoolean("load_hook_window_global_enable", true);
            long j = this.sharedPreferences.getLong("falco_rage_click_distance", 1000L);
            this.isRiverLogEnable = this.sharedPreferences.getBoolean("falco_riverlog_enable", true);
            this.isDiagnosisReportEnable = this.sharedPreferences.getBoolean("falco_diagnose_report_enable", false);
            this.diagnosisTriggerThreshold = this.sharedPreferences.getLong("falco_diagnose_trigger_threshold", 6000L);
            this.diagnosisTriggerPeriod = this.sharedPreferences.getLong("falco_diagnose_trigger_period", 600000L);
            FalcoLoadActionMonitor falcoLoadActionMonitor = new FalcoLoadActionMonitor();
            this.loadActionMonitor = falcoLoadActionMonitor;
            falcoLoadActionMonitor.register(z4, z5, z6, j);
        }
        if (this.sharedPreferences.getBoolean("falco_lifecycle_enable", true)) {
            ALog.m356e("falco.Tracer", "full trace lifecycle action enable.", null, new Object[0]);
            FalcoLifecycleActionMonitor falcoLifecycleActionMonitor = new FalcoLifecycleActionMonitor();
            this.lifeCycleMonitor = falcoLifecycleActionMonitor;
            falcoLifecycleActionMonitor.init(this.loadActionMonitor);
        }
        boolean z7 = this.sharedPreferences.getBoolean("falco_env_enable", true) || Switcher.isLocalEnvEnable();
        this.isEnvEnable = z7;
        if (z7) {
            ALog.m356e("falco.Tracer", "full trace env enable.", null, new Object[0]);
            this.isEnvInjectEnable = this.sharedPreferences.getBoolean("env_inject_enable", true) || Switcher.isLocalEnvEnable();
            boolean z8 = isAllowEnvironmentReport("visit") || Switcher.isLocalEnvEnable();
            boolean z9 = isAllowEnvironmentReport("network") || Switcher.isLocalEnvEnable();
            boolean z10 = isAllowEnvironmentReport("sysload") || Switcher.isLocalEnvEnable();
            boolean z11 = this.sharedPreferences.getBoolean("env_cpu_report_v2_enable", true);
            FalcoEnvironmentImpl falcoEnvironmentImpl = new FalcoEnvironmentImpl(this.sharedPreferences);
            falcoEnvironmentImpl.init(this.isEnvInjectEnable, z8, z9, z10, z11);
            FalcoEnvironmentImpl.setGlobalInstance(falcoEnvironmentImpl);
        }
        FalcoExceptionReporterImpl.init(this.sharedPreferences.getBoolean("falco_exception_reporter_enable", false));
        FalcoGcActionMonitor.init(this.sharedPreferences.getBoolean("falco_gc_monitor_enable", true), this.sharedPreferences.getBoolean("falco_scroll_gc_enable", true), this.sharedPreferences.getBoolean("falco_weak_gc_enable", true));
        this.screenshotMonitor = new FalcoScreenshotMonitorImpl();
        FalcoWiFiLowLatency.getInstance().init(context);
        FalcoLocalTool.register(context);
        if (this.sharedPreferences.getBoolean("falco_report_tmq_enable", true)) {
            this.tmqReporter = new TMQRealTimeReporter(this.sharedPreferences.getString("report_tmq_name_list", null));
        }
        this.isInitialized = true;
    }

    public MetricsFactory metricsFactory() {
        return this.metricsFactory;
    }

    @Override // com.taobao.analysis.p1452v3.FalcoTracer
    public FalcoTracer.FalcoSpanBuilder buildSpan(String str, String str2) {
        return new OTSpanBuilder(str, str2);
    }

    @Override // com.taobao.analysis.p1452v3.FalcoTracer
    public Map<String, String> injectContextToMap(SpanContext spanContext) {
        HashMap map = new HashMap();
        inject(spanContext, Format.Builtin.TEXT_MAP, new TextMapAdapter(map));
        return map;
    }

    @Override // com.taobao.analysis.p1452v3.FalcoTracer
    public SpanContext extractMapToContext(Map<String, String> map) {
        return extract(Format.Builtin.TEXT_MAP, new TextMapAdapter(map));
    }

    @Override // com.taobao.opentracing.impl.OTTracer
    public FalcoScopeManager scopeManager() {
        return (FalcoScopeManager) super.scopeManager();
    }

    public void registerMetrics(FalcoMetrics falcoMetrics) {
        this.metrics = falcoMetrics;
    }

    @Override // com.taobao.analysis.p1452v3.FalcoTracer
    public FalcoMetrics metrics() {
        return this.metrics;
    }

    @Override // com.taobao.analysis.p1452v3.FalcoTracer
    public FalcoLoadActionSpan getRecentLoadActionRootSpan() {
        FalcoLoadActionMonitor falcoLoadActionMonitor = this.loadActionMonitor;
        if (falcoLoadActionMonitor != null) {
            return falcoLoadActionMonitor.getActiveLoadActionSpan();
        }
        return null;
    }

    @Override // com.taobao.analysis.p1452v3.FalcoTracer
    public void getLoadActionRootSpanAsync(FalcoLoadActionSpan.SpanCallback spanCallback) {
        FalcoLoadActionMonitor falcoLoadActionMonitor = this.loadActionMonitor;
        if (falcoLoadActionMonitor != null) {
            falcoLoadActionMonitor.getActiveLoadActionSpanAsync(spanCallback);
        }
    }

    @Override // com.taobao.analysis.p1452v3.FalcoTracer
    public void getTouchActionSpanAsync(FalcoTouchActionSpan.SpanCallback spanCallback) {
        FalcoLoadActionMonitor falcoLoadActionMonitor = this.loadActionMonitor;
        if (falcoLoadActionMonitor != null) {
            falcoLoadActionMonitor.getTouchActionSpanAsync(spanCallback);
        }
    }

    @Override // com.taobao.analysis.p1452v3.FalcoTracer
    public FalcoTouchActionSpan getRecentTouchActionSpan() {
        FalcoLoadActionMonitor falcoLoadActionMonitor = this.loadActionMonitor;
        if (falcoLoadActionMonitor != null) {
            return falcoLoadActionMonitor.getTouchActionSpan();
        }
        return null;
    }

    public FalcoScreenshotMonitor getScreenshotMonitor() {
        return this.screenshotMonitor;
    }

    @Override // com.taobao.analysis.p1452v3.FalcoTracer
    public FalcoViewNavigator getViewNavigator() {
        return this.loadActionMonitor;
    }

    public boolean isAllowEnvironmentReport(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.allowEnvReportList.contains(str);
    }

    public boolean isAllowMetricsReport(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.allowMetricsList.contains(str);
    }

    public boolean isRiverLogEnable() {
        return this.isRiverLogEnable;
    }

    public boolean isDiagnosisReportEnable() {
        return this.isDiagnosisReportEnable;
    }

    public long diagnosisTriggerThreshold() {
        return this.diagnosisTriggerThreshold;
    }

    public long diagnosisTriggerPeriod() {
        return this.diagnosisTriggerPeriod;
    }

    public TMQRealTimeReporter tmqReporter() {
        return this.tmqReporter;
    }

    public class OTSpanBuilder extends OTTracer.OTSpanBuilder implements FalcoTracer.FalcoSpanBuilder {
        public String module;
        public String scene;

        public OTSpanBuilder(String str, String str2) {
            super(str2);
            this.scene = str2;
            this.module = str;
        }

        @Override // com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        public FalcoAbilitySpan startAbilitySpan() {
            long startTimeMicroseconds = getStartTimeMicroseconds();
            if (getStartTimeMicroseconds() <= 0) {
                startTimeMicroseconds = OTSpan.nowMicros();
            }
            checkScopeActiveSpan();
            return new AbilitySpanImpl(Tracer.this, this.scene, this.module, startTimeMicroseconds, getTags(), getReferences());
        }

        @Override // com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        public FalcoContainerSpan startContainerSpan() {
            long startTimeMicroseconds = getStartTimeMicroseconds();
            if (getStartTimeMicroseconds() <= 0) {
                startTimeMicroseconds = OTSpan.nowMicros();
            }
            checkScopeActiveSpan();
            return new ContainerSpanImpl(Tracer.this, this.scene, this.module, startTimeMicroseconds, getTags(), getReferences());
        }

        @Override // com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        public FalcoBusinessSpan startBusinessSpan() {
            long startTimeMicroseconds = getStartTimeMicroseconds();
            if (getStartTimeMicroseconds() <= 0) {
                startTimeMicroseconds = OTSpan.nowMicros();
            }
            checkScopeActiveSpan();
            return new BusinessSpanImpl(Tracer.this, this.scene, this.module, startTimeMicroseconds, getTags(), getReferences());
        }

        @Override // com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        public FalcoNetworkAbilitySpan startNetworkAbilitySpan() {
            long startTimeMicroseconds = getStartTimeMicroseconds();
            if (getStartTimeMicroseconds() <= 0) {
                startTimeMicroseconds = OTSpan.nowMicros();
            }
            checkScopeActiveSpan();
            return new NetworkAbilitySpanImpl(Tracer.this, this.scene, this.module, startTimeMicroseconds, getTags(), getReferences());
        }

        @Override // com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        public FalcoLoadActionSpan startLoadActionSpan() {
            long startTimeMicroseconds = getStartTimeMicroseconds();
            if (getStartTimeMicroseconds() <= 0) {
                startTimeMicroseconds = OTSpan.nowMicros();
            }
            checkScopeActiveSpan();
            return new FalcoLoadActionSpanImpl(Tracer.this, this.scene, this.module, startTimeMicroseconds, getTags(), getReferences());
        }

        @Override // com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        public FalcoTouchActionSpan startTouchActionSpan() {
            long startTimeMicroseconds = getStartTimeMicroseconds();
            if (getStartTimeMicroseconds() <= 0) {
                startTimeMicroseconds = OTSpan.nowMicros();
            }
            checkScopeActiveSpan();
            return new FalcoLifecycleActionSpanImpl(Tracer.this, this.scene, this.module, startTimeMicroseconds, getTags(), getReferences());
        }

        @Override // com.taobao.opentracing.impl.OTTracer.OTSpanBuilder
        public FalcoTracer.FalcoSpanBuilder addReference(String str, SpanContext spanContext) {
            return (FalcoTracer.FalcoSpanBuilder) super.addReference(str, spanContext);
        }

        @Override // com.taobao.opentracing.impl.OTTracer.OTSpanBuilder, com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        public FalcoTracer.FalcoSpanBuilder asChildOf(Span span) {
            return (FalcoTracer.FalcoSpanBuilder) super.asChildOf(span);
        }

        @Override // com.taobao.opentracing.impl.OTTracer.OTSpanBuilder, com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        /* JADX INFO: renamed from: asChildOf */
        public FalcoTracer.FalcoSpanBuilder m87155asChildOf(SpanContext spanContext) {
            return (FalcoTracer.FalcoSpanBuilder) super.m87155asChildOf(spanContext);
        }

        @Override // com.taobao.opentracing.impl.OTTracer.OTSpanBuilder, com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        public FalcoTracer.FalcoSpanBuilder withStartTimestamp(long j) {
            return (FalcoTracer.FalcoSpanBuilder) super.withStartTimestamp(j);
        }

        @Override // com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        public FalcoSpan start() {
            return start("");
        }

        @Override // com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        public FalcoSpan start(String str) {
            long startTimeMicroseconds = getStartTimeMicroseconds();
            if (getStartTimeMicroseconds() <= 0) {
                startTimeMicroseconds = OTSpan.nowMicros();
            }
            checkScopeActiveSpan();
            return new FalcoSpanImpl(Tracer.this, this.scene, this.module, startTimeMicroseconds, getTags(), getReferences(), str);
        }

        public final void checkScopeActiveSpan() {
            if (!getReferences().isEmpty() || isIgnoreActiveSpan() || Tracer.this.scopeManager().activeSpan() == null) {
                return;
            }
            asChildOf((Span) Tracer.this.scopeManager().activeSpan());
        }
    }
}
