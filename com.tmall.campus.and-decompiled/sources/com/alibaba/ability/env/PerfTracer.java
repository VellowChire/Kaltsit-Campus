package com.alibaba.ability.env;

import com.ali.user.open.core.util.ParamsConstants;
import com.alibaba.ability.InterfaceInjection;
import com.alibaba.ability.env.PerfTracer;
import com.alibaba.ability.utils.LoggingUtils;
import com.alibaba.android.schedule.MegaScheduler;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alipay.sdk.p048m.p075n.C3734a;
import com.baidu.mobads.sdk.internal.C5735bn;
import com.taobao.android.dinamicx.eventchain.DXAtomicFTData;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PerfTracer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86442d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b/\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010%\n\u0002\b\u0007\u0018\u0000 V2\u00020\u0001:\u0001VB\u0007¢\u0006\u0004\bU\u0010\u001aJa\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005j\u0004\u0018\u0001`\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\nH\u0000¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u001aJ\r\u0010\u001d\u001a\u00020\u0011¢\u0006\u0004\b\u001d\u0010\u001aJ\r\u0010\u001e\u001a\u00020\u0011¢\u0006\u0004\b\u001e\u0010\u001aR.\u0010 \u001a\u0004\u0018\u00010\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010&\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010,\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b,\u0010'\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R$\u0010/\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b/\u0010'\u001a\u0004\b0\u0010)\"\u0004\b1\u0010+R$\u00102\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u0010'\u001a\u0004\b3\u0010)\"\u0004\b4\u0010+R$\u00105\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b5\u0010'\u001a\u0004\b6\u0010)\"\u0004\b7\u0010+R$\u00108\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b8\u0010'\u001a\u0004\b9\u0010)\"\u0004\b:\u0010+R$\u0010;\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b;\u0010'\u001a\u0004\b<\u0010)\"\u0004\b=\u0010+R$\u0010>\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b>\u0010'\u001a\u0004\b?\u0010)\"\u0004\b@\u0010+R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010!\u001a\u0004\bH\u0010#\"\u0004\bI\u0010%R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010!\u001a\u0004\bJ\u0010#\"\u0004\bK\u0010%R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010!\u001a\u0004\bL\u0010#\"\u0004\bM\u0010%R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010!\u001a\u0004\bN\u0010#\"\u0004\bO\u0010%R&\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020P8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T¨\u0006W"}, m86443d2 = {"Lcom/alibaba/ability/env/PerfTracer;", "", "", MUSMonitor.MODULE_DIM_ABILITY, "api", "", "Lcom/alibaba/ability/AbilityData;", "params", ProtocolConst.KEY_BIZNAME, "callType", "Ljava/util/concurrent/ConcurrentHashMap;", "logCache", "start$megability_interface_withMetaRelease", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/concurrent/ConcurrentHashMap;)Lcom/alibaba/ability/env/PerfTracer;", "start", "", "time", "", "finish$megability_interface_withMetaRelease", "(J)V", DXAtomicFTData.FT_ACTION_FINISH, "key", "value", "setTag", "(Ljava/lang/String;Ljava/lang/String;)V", "adapterFinish", "()V", "middlewareStart", "middlewareFinish", "abilityStart", "abilityFinish", "<set-?>", ParamsConstants.Key.PARAM_TRACE_ID, "Ljava/lang/String;", "getTraceId", "()Ljava/lang/String;", "setTraceId$megability_interface_withMetaRelease", "(Ljava/lang/String;)V", "startTime", "Ljava/lang/Long;", "getStartTime$megability_interface_withMetaRelease", "()Ljava/lang/Long;", "setStartTime$megability_interface_withMetaRelease", "(Ljava/lang/Long;)V", "finishTime", "getFinishTime$megability_interface_withMetaRelease", "setFinishTime$megability_interface_withMetaRelease", "adapterStartTime", "getAdapterStartTime$megability_interface_withMetaRelease", "setAdapterStartTime$megability_interface_withMetaRelease", "adapterFinishTime", "getAdapterFinishTime$megability_interface_withMetaRelease", "setAdapterFinishTime$megability_interface_withMetaRelease", "middlewareStartTime", "getMiddlewareStartTime$megability_interface_withMetaRelease", "setMiddlewareStartTime$megability_interface_withMetaRelease", "middlewareFinishTime", "getMiddlewareFinishTime$megability_interface_withMetaRelease", "setMiddlewareFinishTime$megability_interface_withMetaRelease", "abilityStartTime", "getAbilityStartTime$megability_interface_withMetaRelease", "setAbilityStartTime$megability_interface_withMetaRelease", "abilityFinishTime", "getAbilityFinishTime$megability_interface_withMetaRelease", "setAbilityFinishTime$megability_interface_withMetaRelease", "", "skipUpload", "Z", "getSkipUpload", "()Z", "setSkipUpload", "(Z)V", "getAbility$megability_interface_withMetaRelease", "setAbility$megability_interface_withMetaRelease", "getApi$megability_interface_withMetaRelease", "setApi$megability_interface_withMetaRelease", "getBizName$megability_interface_withMetaRelease", "setBizName$megability_interface_withMetaRelease", "getCallType$megability_interface_withMetaRelease", "setCallType$megability_interface_withMetaRelease", "", C5735bn.f21301l, "Ljava/util/Map;", "getTags$megability_interface_withMetaRelease", "()Ljava/util/Map;", "<init>", "Companion", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class PerfTracer {

    @Nullable
    public String ability;

    @Nullable
    public Long abilityFinishTime;

    @Nullable
    public Long abilityStartTime;

    @Nullable
    public Long adapterFinishTime;

    @Nullable
    public Long adapterStartTime;

    @Nullable
    public String api;

    @Nullable
    public String bizName;

    @Nullable
    public String callType;

    @Nullable
    public Long finishTime;

    @Nullable
    public Long middlewareFinishTime;

    @Nullable
    public Long middlewareStartTime;
    public boolean skipUpload;

    @Nullable
    public Long startTime;

    @NotNull
    public final Map<String, String> tags = new LinkedHashMap();

    @Nullable
    public String traceId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final MegaScheduler scheduler = new MegaScheduler("mega_perf_stat", 1);
    public static String deviceLevel = "";
    public static final long stampOffset = System.currentTimeMillis() - (System.nanoTime() / ((long) 1000000));
    public static final Lazy doubleFormat$delegate = LazyKt__LazyJVMKt.lazy(new Function0<DecimalFormat>() { // from class: com.alibaba.ability.env.PerfTracer$Companion$doubleFormat$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final DecimalFormat invoke() {
            return new DecimalFormat("0.##");
        }
    });

    @Nullable
    public final String getTraceId() {
        return this.traceId;
    }

    @Nullable
    /* JADX INFO: renamed from: getStartTime$megability_interface_withMetaRelease, reason: from getter */
    public final Long getStartTime() {
        return this.startTime;
    }

    public final void setStartTime$megability_interface_withMetaRelease(@Nullable Long l) {
        this.startTime = l;
    }

    @Nullable
    /* JADX INFO: renamed from: getFinishTime$megability_interface_withMetaRelease, reason: from getter */
    public final Long getFinishTime() {
        return this.finishTime;
    }

    public final void setFinishTime$megability_interface_withMetaRelease(@Nullable Long l) {
        this.finishTime = l;
    }

    @Nullable
    /* JADX INFO: renamed from: getAdapterStartTime$megability_interface_withMetaRelease, reason: from getter */
    public final Long getAdapterStartTime() {
        return this.adapterStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: getAdapterFinishTime$megability_interface_withMetaRelease, reason: from getter */
    public final Long getAdapterFinishTime() {
        return this.adapterFinishTime;
    }

    @Nullable
    /* JADX INFO: renamed from: getMiddlewareStartTime$megability_interface_withMetaRelease, reason: from getter */
    public final Long getMiddlewareStartTime() {
        return this.middlewareStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: getMiddlewareFinishTime$megability_interface_withMetaRelease, reason: from getter */
    public final Long getMiddlewareFinishTime() {
        return this.middlewareFinishTime;
    }

    @Nullable
    /* JADX INFO: renamed from: getAbilityStartTime$megability_interface_withMetaRelease, reason: from getter */
    public final Long getAbilityStartTime() {
        return this.abilityStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: getAbilityFinishTime$megability_interface_withMetaRelease, reason: from getter */
    public final Long getAbilityFinishTime() {
        return this.abilityFinishTime;
    }

    public final boolean getSkipUpload() {
        return this.skipUpload;
    }

    public final void setSkipUpload(boolean z) {
        this.skipUpload = z;
    }

    @Nullable
    /* JADX INFO: renamed from: getAbility$megability_interface_withMetaRelease, reason: from getter */
    public final String getAbility() {
        return this.ability;
    }

    @Nullable
    /* JADX INFO: renamed from: getApi$megability_interface_withMetaRelease, reason: from getter */
    public final String getApi() {
        return this.api;
    }

    @Nullable
    /* JADX INFO: renamed from: getBizName$megability_interface_withMetaRelease, reason: from getter */
    public final String getBizName() {
        return this.bizName;
    }

    @Nullable
    /* JADX INFO: renamed from: getCallType$megability_interface_withMetaRelease, reason: from getter */
    public final String getCallType() {
        return this.callType;
    }

    @NotNull
    public final Map<String, String> getTags$megability_interface_withMetaRelease() {
        return this.tags;
    }

    /* JADX INFO: compiled from: PerfTracer.kt */
    @Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m86443d2 = {"Lcom/alibaba/ability/env/PerfTracer$Companion;", "", "Lcom/alibaba/fastjson/JSONArray;", "tracerList", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/alibaba/ability/env/PerfTracer;", "tracerCache", "", "batchUpload", "(Lcom/alibaba/fastjson/JSONArray;Ljava/util/concurrent/ConcurrentHashMap;)V", "tracer", "upload", "(Lcom/alibaba/ability/env/PerfTracer;)V", "Ljava/text/DecimalFormat;", "doubleFormat$delegate", "Lkotlin/Lazy;", "getDoubleFormat", "()Ljava/text/DecimalFormat;", "doubleFormat", "deviceLevel", "Ljava/lang/String;", "Lcom/alibaba/android/schedule/MegaScheduler;", "scheduler", "Lcom/alibaba/android/schedule/MegaScheduler;", "", "stampOffset", "J", "<init>", "()V", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static final class Companion {
        public final DecimalFormat getDoubleFormat() {
            return (DecimalFormat) PerfTracer.doubleFormat$delegate.getValue();
        }

        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x0189  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x01d1  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void upload(PerfTracer tracer) {
            double dLongValue;
            double dLongValue2;
            int i;
            boolean z;
            String str;
            String str2;
            String str3;
            boolean z2;
            String ability = tracer.getAbility();
            String api = tracer.getApi();
            String callType = tracer.getCallType();
            if (ability == null || api == null || callType == null) {
                return;
            }
            Long startTime = tracer.getStartTime();
            Long finishTime = tracer.getFinishTime();
            Long adapterStartTime = tracer.getAdapterStartTime();
            Long adapterFinishTime = tracer.getAdapterFinishTime();
            if (startTime != null && finishTime != null && startTime.longValue() > 0 && finishTime.longValue() > startTime.longValue()) {
                dLongValue = startTime.longValue();
                dLongValue2 = finishTime.longValue() - startTime.longValue();
                i = 0;
                z = true;
            } else if (adapterStartTime == null || adapterFinishTime == null || adapterStartTime.longValue() <= 0 || adapterFinishTime.longValue() <= adapterStartTime.longValue()) {
                dLongValue = -1.0d;
                dLongValue2 = -1.0d;
                i = 0;
                z = false;
            } else {
                long j = 10000;
                dLongValue2 = ((adapterFinishTime.longValue() - adapterStartTime.longValue()) / j) / 100.0d;
                z = false;
                dLongValue = ((adapterStartTime.longValue() / j) / 100.0d) + PerfTracer.stampOffset;
                i = 0;
            }
            if (dLongValue2 < i) {
                LoggingUtils.INSTANCE.logI("Megability/Internal", "PerfTracer total(" + dLongValue2 + ") < 0, startTime(" + tracer.getStartTime() + "),finishTime((" + tracer.getFinishTime() + "), adapterStartTime(" + tracer + ".adapterStartTime),adapterFinishTime(" + tracer + ".adapterFinishTime)");
                return;
            }
            MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to("duration", Double.valueOf(dLongValue2)));
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Pair("total", new Pair(Double.valueOf(dLongValue), Double.valueOf(dLongValue2))));
            if (adapterStartTime != null && adapterFinishTime != null) {
                long j2 = 10000;
                arrayList.add(new Pair("adapter", new Pair(Double.valueOf(((adapterStartTime.longValue() / j2) / 100.0d) + PerfTracer.stampOffset), Double.valueOf(((adapterFinishTime.longValue() - adapterStartTime.longValue()) / j2) / 100.0d))));
            }
            Long middlewareStartTime = tracer.getMiddlewareStartTime();
            if (middlewareStartTime != null) {
                long jLongValue = middlewareStartTime.longValue();
                Long middlewareFinishTime = tracer.getMiddlewareFinishTime();
                if (middlewareFinishTime != null) {
                    long jLongValue2 = middlewareFinishTime.longValue();
                    MegaScheduler megaScheduler = PerfTracer.scheduler;
                    long j3 = 10000;
                    str = ability;
                    str2 = api;
                    str3 = callType;
                    arrayList.add(new Pair("middleware", new Pair(Double.valueOf(((jLongValue / j3) / 100.0d) + PerfTracer.stampOffset), Double.valueOf(((jLongValue2 - jLongValue) / j3) / 100.0d))));
                } else {
                    str = ability;
                    str2 = api;
                    str3 = callType;
                }
            }
            Long abilityStartTime = tracer.getAbilityStartTime();
            if (abilityStartTime != null) {
                long jLongValue3 = abilityStartTime.longValue();
                Long abilityFinishTime = tracer.getAbilityFinishTime();
                if (abilityFinishTime != null) {
                    long jLongValue4 = abilityFinishTime.longValue();
                    MegaScheduler megaScheduler2 = PerfTracer.scheduler;
                    long j4 = 10000;
                    z2 = z;
                    arrayList.add(new Pair(MUSMonitor.MODULE_DIM_ABILITY, new Pair(Double.valueOf(((jLongValue3 / j4) / 100.0d) + PerfTracer.stampOffset), Double.valueOf(((jLongValue4 - jLongValue3) / j4) / 100.0d))));
                } else {
                    z2 = z;
                }
            }
            if (PerfTracer.deviceLevel.length() == 0 || Intrinsics.areEqual(PerfTracer.deviceLevel, "UNKNOWN")) {
                InterfaceInjection.INSTANCE.getDeviceInfo();
                PerfTracer.deviceLevel = "UNKNOWN";
            }
            Pair[] pairArr = new Pair[8];
            String bizName = tracer.getBizName();
            if (bizName == null) {
                bizName = "unknown";
            }
            pairArr[0] = TuplesKt.m86450to("namespace", bizName);
            pairArr[1] = TuplesKt.m86450to("callType", str3);
            pairArr[2] = TuplesKt.m86450to(MUSMonitor.MODULE_DIM_ABILITY, str);
            pairArr[3] = TuplesKt.m86450to("api", str2);
            pairArr[4] = TuplesKt.m86450to("isFullTrace", String.valueOf(tracer.getTraceId() != null && z2));
            pairArr[5] = TuplesKt.m86450to("deviceLevel", PerfTracer.deviceLevel);
            Map<String, String> tags$megability_interface_withMetaRelease = tracer.getTags$megability_interface_withMetaRelease();
            ArrayList arrayList2 = new ArrayList(tags$megability_interface_withMetaRelease.size());
            for (Map.Entry<String, String> entry : tags$megability_interface_withMetaRelease.entrySet()) {
                arrayList2.add(entry.getKey() + C3734a.f5362h + entry.getValue());
            }
            pairArr[6] = TuplesKt.m86450to(C5735bn.f21301l, CollectionsKt___CollectionsKt.joinToString$default(arrayList2, SymbolExpUtil.SYMBOL_COMMA, null, null, 0, null, null, 62, null));
            pairArr[7] = TuplesKt.m86450to("stages", CollectionsKt___CollectionsKt.joinToString$default(arrayList, SymbolExpUtil.SYMBOL_COMMA, null, null, 0, null, new Function1<Pair<? extends String, ? extends Pair<? extends Double, ? extends Double>>, CharSequence>() { // from class: com.alibaba.ability.env.PerfTracer$Companion$upload$dimensions$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ CharSequence invoke(Pair<? extends String, ? extends Pair<? extends Double, ? extends Double>> pair) {
                    return invoke2((Pair<String, Pair<Double, Double>>) pair);
                }

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final CharSequence invoke2(@NotNull Pair<String, Pair<Double, Double>> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    StringBuilder sb = new StringBuilder();
                    sb.append(it.getFirst());
                    sb.append("=start:");
                    PerfTracer.Companion companion = PerfTracer.INSTANCE;
                    sb.append(companion.getDoubleFormat().format(it.getSecond().getFirst().doubleValue()));
                    sb.append("duration:");
                    sb.append(companion.getDoubleFormat().format(it.getSecond().getSecond().doubleValue()));
                    return sb.toString();
                }
            }, 30, null));
            MapsKt__MapsKt.mutableMapOf(pairArr);
            InterfaceInjection.INSTANCE.getMonitor();
        }

        public final void batchUpload(@NotNull final JSONArray tracerList, @NotNull final ConcurrentHashMap<String, PerfTracer> tracerCache) {
            Intrinsics.checkNotNullParameter(tracerList, "tracerList");
            Intrinsics.checkNotNullParameter(tracerCache, "tracerCache");
            MegaScheduler.submit$default(PerfTracer.scheduler, new Runnable() { // from class: com.alibaba.ability.env.PerfTracer$Companion$batchUpload$1
                @Override // java.lang.Runnable
                public final void run() {
                    JSONObject jSONObject;
                    String string;
                    for (Object obj : tracerList) {
                        if ((obj instanceof JSONObject) && (string = (jSONObject = (JSONObject) obj).getString("traceID")) != null) {
                            PerfTracer perfTracer = (PerfTracer) tracerCache.remove(string);
                            Long l = jSONObject.getLong("startTime");
                            Long l2 = jSONObject.getLong("endTime");
                            if (perfTracer != null && l != null && l2 != null && !perfTracer.getSkipUpload()) {
                                perfTracer.setStartTime$megability_interface_withMetaRelease(l);
                                perfTracer.setFinishTime$megability_interface_withMetaRelease(l2);
                                PerfTracer.INSTANCE.upload(perfTracer);
                            }
                        }
                    }
                }
            }, 0L, null, 6, null);
        }
    }

    @NotNull
    public final PerfTracer start$megability_interface_withMetaRelease(@NotNull String ability, @NotNull String api, @Nullable Map<String, ? extends Object> params, @NotNull String bizName, @NotNull String callType, @NotNull ConcurrentHashMap<String, PerfTracer> logCache) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(bizName, "bizName");
        Intrinsics.checkNotNullParameter(callType, "callType");
        Intrinsics.checkNotNullParameter(logCache, "logCache");
        this.adapterStartTime = Long.valueOf(System.nanoTime());
        this.ability = ability;
        this.api = api;
        this.callType = callType;
        this.bizName = bizName;
        if (params != null) {
            try {
                Object obj = params.get("__mega_context__");
                Object obj2 = null;
                if (!(obj instanceof JSONObject)) {
                    obj = null;
                }
                JSONObject jSONObject = (JSONObject) obj;
                Object obj3 = jSONObject != null ? jSONObject.get(AgooConstants.MESSAGE_TRACE) : null;
                if (obj3 instanceof JSONObject) {
                    obj2 = obj3;
                }
                JSONObject jSONObject2 = (JSONObject) obj2;
                if (jSONObject2 != null) {
                    String string = jSONObject2.getString("traceID");
                    if (string == null) {
                        string = jSONObject2.getString(ParamsConstants.Key.PARAM_TRACE_ID);
                    }
                    this.traceId = string;
                    this.startTime = jSONObject2.getLong("startTime");
                }
            } catch (Exception unused) {
                LoggingUtils.INSTANCE.logE("Megability/Internal", "PerfTracer traceID parse err: " + params);
            }
        }
        String str = this.traceId;
        if (str != null) {
            logCache.put(str, this);
        }
        return this;
    }

    public final void finish$megability_interface_withMetaRelease(long time) {
        this.finishTime = Long.valueOf(time);
        if (this.adapterStartTime == null || this.skipUpload) {
            return;
        }
        MegaScheduler.submit$default(scheduler, new Runnable() { // from class: com.alibaba.ability.env.PerfTracer$finish$1
            @Override // java.lang.Runnable
            public final void run() {
                PerfTracer.INSTANCE.upload(this.this$0);
            }
        }, 0L, null, 6, null);
    }

    public final void setTag(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.tags.put(key, value);
    }

    public final void adapterFinish() {
        this.adapterFinishTime = Long.valueOf(System.nanoTime());
        if (this.traceId == null) {
            finish$megability_interface_withMetaRelease(0L);
        }
    }

    public final void middlewareStart() {
        this.middlewareStartTime = Long.valueOf(System.nanoTime());
    }

    public final void middlewareFinish() {
        this.middlewareFinishTime = Long.valueOf(System.nanoTime());
    }

    public final void abilityStart() {
        this.abilityStartTime = Long.valueOf(System.nanoTime());
    }

    public final void abilityFinish() {
        this.abilityFinishTime = Long.valueOf(System.nanoTime());
    }
}
