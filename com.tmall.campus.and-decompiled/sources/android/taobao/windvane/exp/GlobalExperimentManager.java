package android.taobao.windvane.exp;

import android.app.Application;
import android.os.SystemClock;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.trace.TraceUtils;
import android.taobao.windvane.util.TaoLog;
import com.taobao.android.ultron.datamodel.imp.DMRequester;
import com.taobao.themis.kernel.utils.ExperimentGroupDetail;
import com.taobao.themis.kernel.utils.TMSABTestUtils;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: GlobalExperimentManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001eB\t\b\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R,\u0010\u001a\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00190\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, m86443d2 = {"Landroid/taobao/windvane/exp/GlobalExperimentManager;", "", "", DMRequester.HEADER_FEATURE_KEY, "", "isFeatureEnabled", "(Ljava/lang/String;)Z", "", "getAllFeatureDetails", "()Ljava/util/Map;", "Landroid/taobao/windvane/exp/GlobalExperimentManager$FeatureDetail;", "getFeatureDetail", "(Ljava/lang/String;)Landroid/taobao/windvane/exp/GlobalExperimentManager$FeatureDetail;", "getDetailWithinLock", "getFeatureDetailInternal", "featureName", "getDefaultExpConfig", "(Ljava/lang/String;)Ljava/lang/String;", "getDefaultCtrConfig", "", "mFeatureList", "Ljava/util/List;", "Ljava/util/concurrent/ConcurrentHashMap;", "mFeatureMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlin/Pair;", "mDefaultConfigMap", "Ljava/util/Map;", "<init>", "()V", "FeatureDetail", "windvane_core_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class GlobalExperimentManager {

    @NotNull
    public static final GlobalExperimentManager INSTANCE = new GlobalExperimentManager();
    public static final List<String> mFeatureList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"wvDisableWebViewWarmup", "wvEnableSkipSnapshot", "wvEnablePostAtFrontOfQueue"});
    public static final ConcurrentHashMap<String, FeatureDetail> mFeatureMap = new ConcurrentHashMap<>();
    public static final Map<String, Pair<String, String>> mDefaultConfigMap = MapsKt__MapsKt.emptyMap();

    /* JADX INFO: compiled from: GlobalExperimentManager.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\t¨\u0006\n"}, m86443d2 = {"Landroid/taobao/windvane/exp/GlobalExperimentManager$FeatureDetail;", "", "group", "", "isEnabled", "", "(Ljava/lang/String;Z)V", "getGroup", "()Ljava/lang/String;", "()Z", "windvane_core_release"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static final class FeatureDetail {

        @NotNull
        public final String group;
        public final boolean isEnabled;

        public FeatureDetail(@NotNull String group, boolean z) {
            Intrinsics.checkNotNullParameter(group, "group");
            this.group = group;
            this.isEnabled = z;
        }

        @NotNull
        public final String getGroup() {
            return this.group;
        }

        /* JADX INFO: renamed from: isEnabled, reason: from getter */
        public final boolean getIsEnabled() {
            return this.isEnabled;
        }
    }

    @JvmStatic
    public static final boolean isFeatureEnabled(@NotNull String feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        return getFeatureDetail(feature).getIsEnabled();
    }

    @JvmStatic
    @NotNull
    public static final Map<String, String> getAllFeatureDetails() {
        List<String> list = mFeatureList;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(obj, getFeatureDetail((String) obj).getGroup());
        }
        return linkedHashMap;
    }

    @JvmStatic
    @NotNull
    public static final FeatureDetail getFeatureDetail(@NotNull String feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        FeatureDetail featureDetail = mFeatureMap.get(feature);
        return featureDetail != null ? featureDetail : getDetailWithinLock(feature);
    }

    @JvmStatic
    public static final FeatureDetail getDetailWithinLock(String feature) {
        ConcurrentHashMap<String, FeatureDetail> concurrentHashMap = mFeatureMap;
        synchronized (concurrentHashMap) {
            FeatureDetail featureDetail = concurrentHashMap.get(feature);
            if (featureDetail != null) {
                return featureDetail;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            TraceUtils.beginSection("getFeatureDetailInternal#" + feature);
            FeatureDetail featureDetailInternal = getFeatureDetailInternal(feature);
            TraceUtils.endSection();
            TaoLog.m22i("GlobalExperimentManager", "getFeatureDetailInternal: " + feature + ", " + featureDetailInternal.getIsEnabled() + ", " + featureDetailInternal.getGroup() + ", cost: " + (SystemClock.uptimeMillis() - jUptimeMillis));
            concurrentHashMap.put(feature, featureDetailInternal);
            return featureDetailInternal;
        }
    }

    @JvmStatic
    public static final FeatureDetail getFeatureDetailInternal(String feature) {
        Application application = GlobalConfig.context;
        if (application == null) {
            return new FeatureDetail(feature + "_DEFAULT", false);
        }
        GlobalExperimentManager globalExperimentManager = INSTANCE;
        String defaultCtrConfig = globalExperimentManager.getDefaultCtrConfig(feature);
        String stringConfigLocal = TMSConfigUtils.getStringConfigLocal("windvane_common", feature + "_EXP", globalExperimentManager.getDefaultExpConfig(feature));
        String stringConfigLocal2 = TMSConfigUtils.getStringConfigLocal("windvane_common", feature + "_CTR", defaultCtrConfig);
        TaoLog.m22i("GlobalExperimentManager", "getFeatureDetailInternal: " + feature + ", " + stringConfigLocal + ", " + stringConfigLocal2);
        ExperimentGroupDetail experimentGroupDetailV3$default = TMSABTestUtils.getExperimentGroupDetailV3$default(application, feature, "", "", stringConfigLocal, stringConfigLocal2, null, 64, null);
        return new FeatureDetail(experimentGroupDetailV3$default.getGroupName(), experimentGroupDetailV3$default.getIsExperimentGroup());
    }

    public final String getDefaultExpConfig(String featureName) {
        String first;
        Pair<String, String> pair = mDefaultConfigMap.get(featureName);
        return (pair == null || (first = pair.getFirst()) == null) ? "" : first;
    }

    public final String getDefaultCtrConfig(String featureName) {
        String second;
        Pair<String, String> pair = mDefaultConfigMap.get(featureName);
        return (pair == null || (second = pair.getSecond()) == null) ? "" : second;
    }
}
