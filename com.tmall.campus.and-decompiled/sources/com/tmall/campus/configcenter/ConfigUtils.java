package com.tmall.campus.configcenter;

import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ConfigUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0007J!\u0010\u0014\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\nJ!\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\r¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/configcenter/ConfigUtils;", "", "", "value", "", "defaultValue", "readLongConfig", "(Ljava/lang/String;J)J", "", "readIntConfig", "(Ljava/lang/String;I)I", "", "readFloatConfig", "(Ljava/lang/String;F)F", "", "readBoolConfig", "(Ljava/lang/String;Z)Z", "readStringConfig", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "parseLong", AtomString.ATOM_EXT_parseInt, AtomString.ATOM_EXT_parseFloat, "<init>", "()V", "campus_configcenter_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ConfigUtils {

    @NotNull
    public static final ConfigUtils INSTANCE = new ConfigUtils();

    @JvmStatic
    public static final long readLongConfig(@NotNull String value, long defaultValue) {
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            return INSTANCE.parseLong(Configuration.INSTANCE.load(value), defaultValue);
        } catch (ConfigNotFoundException unused) {
            return defaultValue;
        }
    }

    @JvmStatic
    public static final int readIntConfig(@NotNull String value, int defaultValue) {
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            return INSTANCE.parseInt(Configuration.INSTANCE.load(value), defaultValue);
        } catch (ConfigNotFoundException unused) {
            return defaultValue;
        }
    }

    @JvmStatic
    public static final float readFloatConfig(@NotNull String value, float defaultValue) {
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            return INSTANCE.parseFloat(Configuration.INSTANCE.load(value), defaultValue);
        } catch (ConfigNotFoundException unused) {
            return defaultValue;
        }
    }

    @JvmStatic
    public static final boolean readBoolConfig(@NotNull String value, boolean defaultValue) {
        Boolean booleanStrictOrNull;
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            String strLoad = Configuration.INSTANCE.load(value);
            return (strLoad == null || (booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(strLoad)) == null) ? defaultValue : booleanStrictOrNull.booleanValue();
        } catch (ConfigNotFoundException unused) {
            return defaultValue;
        }
    }

    @JvmStatic
    @NotNull
    public static final String readStringConfig(@NotNull String value, @NotNull String defaultValue) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        try {
            return String.valueOf(Configuration.INSTANCE.load(value));
        } catch (ConfigNotFoundException unused) {
            return defaultValue;
        }
    }

    public final long parseLong(String value, long defaultValue) {
        if (value == null) {
            return defaultValue;
        }
        try {
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(value);
            return longOrNull != null ? longOrNull.longValue() : defaultValue;
        } catch (NumberFormatException unused) {
            return defaultValue;
        }
    }

    public final int parseInt(String value, int defaultValue) {
        if (value == null) {
            return defaultValue;
        }
        try {
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(value);
            return intOrNull != null ? intOrNull.intValue() : defaultValue;
        } catch (NumberFormatException unused) {
            return defaultValue;
        }
    }

    public final float parseFloat(String value, float defaultValue) {
        if (value == null) {
            return defaultValue;
        }
        try {
            Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(value);
            return floatOrNull != null ? floatOrNull.floatValue() : defaultValue;
        } catch (NumberFormatException unused) {
            return defaultValue;
        }
    }
}
