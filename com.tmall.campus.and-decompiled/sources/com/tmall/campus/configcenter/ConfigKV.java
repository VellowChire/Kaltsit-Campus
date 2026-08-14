package com.tmall.campus.configcenter;

import android.content.SharedPreferences;
import com.taobao.android.weex_framework.util.AtomString;
import com.tencent.mmkv.MMKV;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ConfigKV.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b1\u0010\u000fJ+\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00062\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0019\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001e\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010!\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\u0015H\u0002¢\u0006\u0004\b$\u0010%J!\u0010&\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\u0018H\u0002¢\u0006\u0004\b&\u0010'J%\u0010(\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b(\u0010)J!\u0010*\u001a\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\u001dH\u0002¢\u0006\u0004\b*\u0010+J!\u0010,\u001a\u00020 2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020 H\u0002¢\u0006\u0004\b,\u0010-R\u001e\u0010/\u001a\n \u0007*\u0004\u0018\u00010.0.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, m86443d2 = {"Lcom/tmall/campus/configcenter/ConfigKV;", "", "T", "", "key", "value", "Landroid/content/SharedPreferences$Editor;", "kotlin.jvm.PlatformType", "put", "(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/SharedPreferences$Editor;", "defaultValue", "get", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "", AtomString.ATOM_EXT_clear, "()V", "getVersion", "()Ljava/lang/String;", "version", "setVersion", "(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;", "", "putInt", "(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;", "", "putLong", "(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;", "putString", "(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;", "", "putBoolean", "(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;", "", "putFloat", "(Ljava/lang/String;F)Landroid/content/SharedPreferences$Editor;", "default", "getIntValue", "(Ljava/lang/String;I)I", "getLongValue", "(Ljava/lang/String;J)J", "getStringValue", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getBooleanValue", "(Ljava/lang/String;Z)Z", "getFloatValue", "(Ljava/lang/String;F)F", "Lcom/tencent/mmkv/MMKV;", "kv", "Lcom/tencent/mmkv/MMKV;", "<init>", "campus_configcenter_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ConfigKV {

    @NotNull
    public static final ConfigKV INSTANCE = new ConfigKV();
    public static MMKV kv = MMKV.mmkvWithID("ConfigCenter");

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> SharedPreferences.Editor put(@NotNull String key, T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (value instanceof Integer) {
            return putInt(key, ((Number) value).intValue());
        }
        if (value instanceof Long) {
            return putLong(key, ((Number) value).longValue());
        }
        if (value instanceof String) {
            return putString(key, (String) value);
        }
        if (value instanceof Boolean) {
            return putBoolean(key, ((Boolean) value).booleanValue());
        }
        if (value instanceof Float) {
            return putFloat(key, ((Number) value).floatValue());
        }
        throw new IllegalArgumentException("This type cannot be saved to the Data Store");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T get(@NotNull String key, T defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (defaultValue instanceof Integer) {
            return (T) Integer.valueOf(getIntValue(key, ((Number) defaultValue).intValue()));
        }
        if (defaultValue instanceof Long) {
            return (T) Long.valueOf(getLongValue(key, ((Number) defaultValue).longValue()));
        }
        if (defaultValue instanceof String) {
            return (T) getStringValue(key, (String) defaultValue);
        }
        if (defaultValue instanceof Boolean) {
            return (T) Boolean.valueOf(getBooleanValue(key, ((Boolean) defaultValue).booleanValue()));
        }
        if (defaultValue instanceof Float) {
            return (T) Float.valueOf(getFloatValue(key, ((Number) defaultValue).floatValue()));
        }
        throw new IllegalArgumentException("This type cannot be saved to the Data Store");
    }

    public final SharedPreferences.Editor putInt(String key, int value) {
        return kv.putInt(key, value);
    }

    public final SharedPreferences.Editor putLong(String key, long value) {
        return kv.putLong(key, value);
    }

    public final SharedPreferences.Editor putString(String key, String value) {
        return kv.putString(key, value);
    }

    public final SharedPreferences.Editor putBoolean(String key, boolean value) {
        return kv.putBoolean(key, value);
    }

    public final SharedPreferences.Editor putFloat(String key, float value) {
        return kv.putFloat(key, value);
    }

    public final int getIntValue(String key, int i) {
        return kv.getInt(key, i);
    }

    public final long getLongValue(String key, long j) {
        return kv.getLong(key, j);
    }

    public final String getStringValue(String key, String str) {
        return kv.getString(key, str);
    }

    public final boolean getBooleanValue(String key, boolean z) {
        return kv.getBoolean(key, z);
    }

    public final float getFloatValue(String key, float f) {
        return kv.getFloat(key, f);
    }

    public final void clear() {
        kv.clearAll();
    }

    @Nullable
    public final String getVersion() {
        return kv.getString("config-version", "");
    }

    public final SharedPreferences.Editor setVersion(@NotNull String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return kv.putString("config-version", version);
    }
}
