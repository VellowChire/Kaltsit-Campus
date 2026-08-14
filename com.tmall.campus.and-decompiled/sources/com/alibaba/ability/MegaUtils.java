package com.alibaba.ability;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.alibaba.android.schedule.MegaScheduler;
import com.kuaishou.weapon.p887p0.C13009t;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MegaUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86442d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bR\u0010SJK\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002j\u0004\u0018\u0001`\u00042\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002j\u0004\u0018\u0001`\u00042\u0006\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\bJK\u0010\t\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002j\u0004\u0018\u0001`\u00042\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002j\u0004\u0018\u0001`\u00042\u0006\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\t\u0010\bJ?\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\n2\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002j\u0004\u0018\u0001`\u00042\u0006\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\n2\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002j\u0004\u0018\u0001`\u00042\u0006\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\r\u0010\fJA\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002j\u0004\u0018\u0001`\u00042\u0006\u0010\u0006\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011JA\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002j\u0004\u0018\u0001`\u00042\u0006\u0010\u0006\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0011JA\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002j\u0004\u0018\u0001`\u00042\u0006\u0010\u0006\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015JA\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002j\u0004\u0018\u0001`\u00042\u0006\u0010\u0006\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0015JA\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002j\u0004\u0018\u0001`\u00042\u0006\u0010\u0006\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0017H\u0007¢\u0006\u0004\b\u0018\u0010\u0019JA\u0010\u001a\u001a\u0004\u0018\u00010\u00172\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002j\u0004\u0018\u0001`\u00042\u0006\u0010\u0006\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u0019JA\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002j\u0004\u0018\u0001`\u00042\u0006\u0010\u0006\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJA\u0010\u001e\u001a\u0004\u0018\u00010\u001b2\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002j\u0004\u0018\u0001`\u00042\u0006\u0010\u0006\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u001e\u0010\u001dJA\u0010\u001f\u001a\u0004\u0018\u00010\u00032\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002j\u0004\u0018\u0001`\u00042\u0006\u0010\u0006\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0004\b\u001f\u0010 JA\u0010!\u001a\u0004\u0018\u00010\u00032\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002j\u0004\u0018\u0001`\u00042\u0006\u0010\u0006\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0004\b!\u0010 J\u001b\u0010\"\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\"\u0010#J\u001b\u0010$\u001a\u0004\u0018\u00010\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b$\u0010%J\u001b\u0010&\u001a\u0004\u0018\u00010\u00172\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b&\u0010'J\u001b\u0010(\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0005\u001a\u00020\u0003H\u0003¢\u0006\u0004\b*\u0010+J\u0017\u00101\u001a\u00020.2\u0006\u0010-\u001a\u00020,H\u0001¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020.2\u0006\u0010-\u001a\u00020,H\u0001¢\u0006\u0004\b2\u00100J\u0017\u00104\u001a\u00020.2\u0006\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b4\u00100J!\u00107\u001a\u00020.2\u0006\u00105\u001a\u00020,2\b\b\u0002\u00106\u001a\u00020\u0017H\u0007¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020.2\u0006\u0010:\u001a\u000209H\u0007¢\u0006\u0004\b;\u0010<J\u0011\u0010=\u001a\u0004\u0018\u000109H\u0007¢\u0006\u0004\b=\u0010>J\u0011\u0010@\u001a\u0004\u0018\u00010?H\u0002¢\u0006\u0004\b@\u0010AR\u0018\u0010B\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u001b\u0010I\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001b\u0010L\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010F\u001a\u0004\bK\u0010HR\u001b\u0010Q\u001a\u00020M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010F\u001a\u0004\bO\u0010P¨\u0006T"}, m86443d2 = {"Lcom/alibaba/ability/MegaUtils;", "", "", "", "Lcom/alibaba/ability/AbilityData;", "data", "key", "getMapValue", "(Ljava/util/Map;Ljava/lang/String;)Ljava/util/Map;", "getMapValueOrDefault", "", "getListValue", "(Ljava/util/Map;Ljava/lang/String;)Ljava/util/List;", "getListValueOrDefault", "", "default", "getBooleanValue", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Boolean;", "getBooleanValueOrDefault", "", "getIntValue", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Integer;)Ljava/lang/Integer;", "getIntValueOrDefault", "", "getLongValue", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Long;)Ljava/lang/Long;", "getLongValueOrDefault", "", "getDoubleValue", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Double;)Ljava/lang/Double;", "getDoubleValueOrDefault", "getStringValue", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getStringValueOrDefault", "cast2Boolean", "(Ljava/lang/Object;)Ljava/lang/Boolean;", "cast2Int", "(Ljava/lang/Object;)Ljava/lang/Integer;", "cast2Long", "(Ljava/lang/Object;)Ljava/lang/Long;", "cast2Double", "(Ljava/lang/Object;)Ljava/lang/Double;", "string2DoubleOrNull", "(Ljava/lang/String;)Ljava/lang/Double;", "Ljava/lang/Runnable;", C13009t.f54750k, "", "runOnNonMainAbility$megability_interface_withMetaRelease", "(Ljava/lang/Runnable;)V", "runOnNonMainAbility", "runOnMegaAbility$megability_interface_withMetaRelease", "runOnMegaAbility", "runOnNonMain", "run", "delay", "runOnMain", "(Ljava/lang/Runnable;J)V", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "setAppContext", "(Landroid/content/Context;)V", "getAppContext", "()Landroid/content/Context;", "Landroid/app/Application;", "getSystemApp", "()Landroid/app/Application;", "sAppContext", "Landroid/content/Context;", "Lcom/alibaba/android/schedule/MegaScheduler;", "sMegaSchedule$delegate", "Lkotlin/Lazy;", "getSMegaSchedule", "()Lcom/alibaba/android/schedule/MegaScheduler;", "sMegaSchedule", "sAbilitySchedule$delegate", "getSAbilitySchedule", "sAbilitySchedule", "Landroid/os/Handler;", "sHandler$delegate", "getSHandler", "()Landroid/os/Handler;", "sHandler", "<init>", "()V", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class MegaUtils {
    public static Context sAppContext;

    @NotNull
    public static final MegaUtils INSTANCE = new MegaUtils();

    /* JADX INFO: renamed from: sMegaSchedule$delegate, reason: from kotlin metadata */
    public static final Lazy sMegaSchedule = LazyKt__LazyJVMKt.lazy(new Function0<MegaScheduler>() { // from class: com.alibaba.ability.MegaUtils$sMegaSchedule$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MegaScheduler invoke() {
            return new MegaScheduler("MegaKit", 3);
        }
    });

    /* JADX INFO: renamed from: sAbilitySchedule$delegate, reason: from kotlin metadata */
    public static final Lazy sAbilitySchedule = LazyKt__LazyJVMKt.lazy(new Function0<MegaScheduler>() { // from class: com.alibaba.ability.MegaUtils$sAbilitySchedule$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MegaScheduler invoke() {
            return new MegaScheduler("MegaAbility", 3);
        }
    });

    /* JADX INFO: renamed from: sHandler$delegate, reason: from kotlin metadata */
    public static final Lazy sHandler = LazyKt__LazyJVMKt.lazy(new Function0<Handler>() { // from class: com.alibaba.ability.MegaUtils$sHandler$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    });

    public final MegaScheduler getSAbilitySchedule() {
        return (MegaScheduler) sAbilitySchedule.getValue();
    }

    public final Handler getSHandler() {
        return (Handler) sHandler.getValue();
    }

    public final MegaScheduler getSMegaSchedule() {
        return (MegaScheduler) sMegaSchedule.getValue();
    }

    @JvmStatic
    @Nullable
    public static final Map<String, Object> getMapValue(@Nullable Map<String, ? extends Object> data, @NotNull String key) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        if (data == null || (obj = data.get(key)) == null) {
            return null;
        }
        return (Map) obj;
    }

    @JvmStatic
    @Nullable
    public static final Map<String, Object> getMapValueOrDefault(@Nullable Map<String, ? extends Object> data, @NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return getMapValue(data, key);
        } catch (Throwable unused) {
            return MapsKt__MapsKt.emptyMap();
        }
    }

    @JvmStatic
    @Nullable
    public static final List<Object> getListValue(@Nullable Map<String, ? extends Object> data, @NotNull String key) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        if (data == null || (obj = data.get(key)) == null) {
            return null;
        }
        return (List) obj;
    }

    @JvmStatic
    @Nullable
    public static final List<Object> getListValueOrDefault(@Nullable Map<String, ? extends Object> data, @NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return getListValue(data, key);
        } catch (Throwable unused) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    @JvmStatic
    @Nullable
    public static final Boolean getBooleanValue(@Nullable Map<String, ? extends Object> data, @NotNull String key, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(key, "key");
        Boolean boolCast2Boolean = cast2Boolean(data != null ? data.get(key) : null);
        return boolCast2Boolean != null ? boolCast2Boolean : bool;
    }

    @JvmStatic
    @Nullable
    public static final Boolean getBooleanValueOrDefault(@Nullable Map<String, ? extends Object> data, @NotNull String key, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return getBooleanValue(data, key, bool);
        } catch (Throwable unused) {
            return bool;
        }
    }

    @JvmStatic
    @Nullable
    public static final Integer getIntValue(@Nullable Map<String, ? extends Object> data, @NotNull String key, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(key, "key");
        Integer numCast2Int = cast2Int(data != null ? data.get(key) : null);
        return numCast2Int != null ? numCast2Int : num;
    }

    @JvmStatic
    @Nullable
    public static final Integer getIntValueOrDefault(@Nullable Map<String, ? extends Object> data, @NotNull String key, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return getIntValue(data, key, num);
        } catch (Throwable unused) {
            return num;
        }
    }

    @JvmStatic
    @Nullable
    public static final Long getLongValue(@Nullable Map<String, ? extends Object> data, @NotNull String key, @Nullable Long l) {
        Intrinsics.checkNotNullParameter(key, "key");
        Long lCast2Long = cast2Long(data != null ? data.get(key) : null);
        return lCast2Long != null ? lCast2Long : l;
    }

    @JvmStatic
    @Nullable
    public static final Long getLongValueOrDefault(@Nullable Map<String, ? extends Object> data, @NotNull String key, @Nullable Long l) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return getLongValue(data, key, l);
        } catch (Throwable unused) {
            return l;
        }
    }

    @JvmStatic
    @Nullable
    public static final Double getDoubleValue(@Nullable Map<String, ? extends Object> data, @NotNull String key, @Nullable Double d) {
        Intrinsics.checkNotNullParameter(key, "key");
        Double dCast2Double = cast2Double(data != null ? data.get(key) : null);
        return dCast2Double != null ? dCast2Double : d;
    }

    @JvmStatic
    @Nullable
    public static final Double getDoubleValueOrDefault(@Nullable Map<String, ? extends Object> data, @NotNull String key, @Nullable Double d) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return getDoubleValue(data, key, d);
        } catch (Throwable unused) {
            return d;
        }
    }

    @JvmStatic
    @Nullable
    public static final String getStringValue(@Nullable Map<String, ? extends Object> data, @NotNull String key, @Nullable String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        return (data == null || (obj = data.get(key)) == null) ? str : obj.toString();
    }

    @JvmStatic
    @Nullable
    public static final String getStringValueOrDefault(@Nullable Map<String, ? extends Object> data, @NotNull String key, @Nullable String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getStringValue(data, key, str);
    }

    @JvmStatic
    @Nullable
    public static final Boolean cast2Boolean(@Nullable Object data) {
        if (data == null) {
            return null;
        }
        if (data instanceof Boolean) {
            return (Boolean) data;
        }
        if (data instanceof Number) {
            return Boolean.valueOf(((Number) data).intValue() != 0);
        }
        if (data instanceof String) {
            if ((!Intrinsics.areEqual("False", data)) && (!Intrinsics.areEqual("false", data)) && (!Intrinsics.areEqual("0", data)) && (!Intrinsics.areEqual("null", data)) && (!Intrinsics.areEqual(AtomString.ATOM_EXT_Null, data)) && (!Intrinsics.areEqual("nil", data))) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        throw new RuntimeException("parse boolean fail, data = [" + data + ']');
    }

    @JvmStatic
    @Nullable
    public static final Integer cast2Int(@Nullable Object data) {
        if (data == null) {
            return null;
        }
        if (data instanceof Boolean) {
            return Integer.valueOf(((Boolean) data).booleanValue() ? 1 : 0);
        }
        if (data instanceof Number) {
            return Integer.valueOf(((Number) data).intValue());
        }
        if (data instanceof String) {
            Double dString2DoubleOrNull = string2DoubleOrNull((String) data);
            if (dString2DoubleOrNull != null) {
                return Integer.valueOf((int) dString2DoubleOrNull.doubleValue());
            }
            throw new RuntimeException("parse int fail, data = [" + data + ']');
        }
        throw new RuntimeException("parse int fail, data = [" + data + ']');
    }

    @JvmStatic
    @Nullable
    public static final Long cast2Long(@Nullable Object data) {
        if (data == null) {
            return null;
        }
        if (data instanceof Boolean) {
            return 0L;
        }
        if (data instanceof Number) {
            return Long.valueOf(((Number) data).longValue());
        }
        if (data instanceof String) {
            return Long.valueOf(Long.parseLong((String) data));
        }
        throw new RuntimeException("parse long fail, data = [" + data + ']');
    }

    @JvmStatic
    @Nullable
    public static final Double cast2Double(@Nullable Object data) {
        if (data == null) {
            return null;
        }
        if (data instanceof Boolean) {
            return Double.valueOf(((Boolean) data).booleanValue() ? 1.0d : 0.0d);
        }
        if (data instanceof Number) {
            return Double.valueOf(((Number) data).doubleValue());
        }
        if (data instanceof String) {
            Double dString2DoubleOrNull = string2DoubleOrNull((String) data);
            if (dString2DoubleOrNull != null) {
                return dString2DoubleOrNull;
            }
            throw new RuntimeException("parse double fail, data = [" + data + ']');
        }
        throw new RuntimeException("parse double fail, data = [" + data + ']');
    }

    @JvmStatic
    public static final Double string2DoubleOrNull(String data) {
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(data, SymbolExpUtil.SYMBOL_COMMA, "", false, 4, (Object) null);
        if (StringsKt__StringsJVMKt.startsWith$default(strReplace$default, "0x", false, 2, null) | StringsKt__StringsJVMKt.startsWith$default(strReplace$default, "-0x", false, 2, null)) {
            if (StringsKt__StringNumberConversionsKt.toIntOrNull(StringsKt__StringsJVMKt.replaceFirst$default(strReplace$default, "0x", "", false, 4, (Object) null), 16) != null) {
                return Double.valueOf(r12.intValue());
            }
            return null;
        }
        return StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(strReplace$default);
    }

    @JvmStatic
    public static final void runOnNonMainAbility$megability_interface_withMetaRelease(@NotNull Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        Thread threadCurrentThread = Thread.currentThread();
        Looper mainLooper = Looper.getMainLooper();
        Intrinsics.checkNotNullExpressionValue(mainLooper, "Looper.getMainLooper()");
        if (threadCurrentThread != mainLooper.getThread()) {
            r.run();
        } else {
            runOnMegaAbility$megability_interface_withMetaRelease(r);
        }
    }

    @JvmStatic
    public static final void runOnMegaAbility$megability_interface_withMetaRelease(@NotNull Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        MegaScheduler.submit$default(INSTANCE.getSAbilitySchedule(), r, 0L, null, 6, null);
    }

    @JvmStatic
    public static final void runOnNonMain(@NotNull Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        Thread threadCurrentThread = Thread.currentThread();
        Looper mainLooper = Looper.getMainLooper();
        Intrinsics.checkNotNullExpressionValue(mainLooper, "Looper.getMainLooper()");
        if (threadCurrentThread != mainLooper.getThread()) {
            r.run();
        } else {
            MegaScheduler.submit$default(INSTANCE.getSMegaSchedule(), r, 0L, null, 6, null);
        }
    }

    public static /* synthetic */ void runOnMain$default(Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        runOnMain(runnable, j);
    }

    @JvmStatic
    public static final void runOnMain(@NotNull Runnable run, long delay) {
        Intrinsics.checkNotNullParameter(run, "run");
        Thread threadCurrentThread = Thread.currentThread();
        Looper mainLooper = Looper.getMainLooper();
        Intrinsics.checkNotNullExpressionValue(mainLooper, "Looper.getMainLooper()");
        if (threadCurrentThread == mainLooper.getThread() && delay == 0) {
            run.run();
        } else {
            INSTANCE.getSHandler().postDelayed(run, delay);
        }
    }

    @JvmStatic
    public static final void setAppContext(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        sAppContext = context;
    }

    @JvmStatic
    @Nullable
    public static final Context getAppContext() {
        Context context = sAppContext;
        if (context != null) {
            return context;
        }
        Application systemApp = INSTANCE.getSystemApp();
        if (systemApp == null) {
            return null;
        }
        sAppContext = systemApp;
        return systemApp;
    }

    public final Application getSystemApp() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", new Class[0]);
            Intrinsics.checkNotNullExpressionValue(declaredMethod, "activityThread.getDeclar…(\"currentActivityThread\")");
            Field declaredField = cls.getDeclaredField("mInitialApplication");
            Intrinsics.checkNotNullExpressionValue(declaredField, "activityThread.getDeclar…ld(\"mInitialApplication\")");
            declaredField.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, new Object[0]);
            Intrinsics.checkNotNullExpressionValue(objInvoke, "currentActivityThread.invoke(null)");
            Object obj = declaredField.get(objInvoke);
            Intrinsics.checkNotNullExpressionValue(obj, "mInitialApplication.get(current)");
            if (obj != null) {
                return (Application) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.app.Application");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
