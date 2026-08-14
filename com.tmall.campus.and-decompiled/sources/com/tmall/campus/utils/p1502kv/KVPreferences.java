package com.tmall.campus.utils.p1502kv;

import android.content.SharedPreferences;
import com.taobao.android.abilitykit.ability.EngineStorageAbility;
import com.tencent.mmkv.MMKV;
import com.tmall.campus.utils.AppInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: KVPreferences.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ!\u0010\n\u001a\u0002H\u000b\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u0002H\u000b¢\u0006\u0002\u0010\rJ\u001a\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u0007H\u0002J\u001a\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u0011H\u0002J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u0013H\u0002J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u0015H\u0002J\u001e\u0010\u0016\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0002J!\u0010\u0017\u001a\u00020\u0018\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u0002H\u000b¢\u0006\u0002\u0010\u001aJ \u0010\u001b\u001a\n \u0005*\u0004\u0018\u00010\u001c0\u001c2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0007H\u0002J \u0010\u001d\u001a\n \u0005*\u0004\u0018\u00010\u001c0\u001c2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0011H\u0002J \u0010\u001e\u001a\n \u0005*\u0004\u0018\u00010\u001c0\u001c2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0013H\u0002J \u0010\u001f\u001a\n \u0005*\u0004\u0018\u00010\u001c0\u001c2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0015H\u0002J \u0010 \u001a\n \u0005*\u0004\u0018\u00010\u001c0\u001c2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\tH\u0002J\u000e\u0010!\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\tR\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/utils/kv/KVPreferences;", "", "()V", "kv", "Lcom/tencent/mmkv/MMKV;", "kotlin.jvm.PlatformType", "containsKey", "", "key", "", "get", "T", "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "getBooleanValue", "default", "getFloatValue", "", "getIntValue", "", "getLongValue", "", "getStringValue", "put", "", "value", "(Ljava/lang/String;Ljava/lang/Object;)V", "putBoolean", "Landroid/content/SharedPreferences$Editor;", "putFloat", "putInt", "putLong", "putString", EngineStorageAbility.API_REMOVE, "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class KVPreferences {

    @NotNull
    public static final KVPreferences INSTANCE = new KVPreferences();
    public static MMKV kv = MMKV.defaultMMKV();

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void put(@NotNull String key, T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (value == 0) {
            remove(key);
            return;
        }
        if (value instanceof Integer) {
            putInt(key, ((Number) value).intValue());
            return;
        }
        if (value instanceof Long) {
            putLong(key, ((Number) value).longValue());
            return;
        }
        if (value instanceof String) {
            putString(key, (String) value);
            return;
        }
        if (value instanceof Boolean) {
            putBoolean(key, ((Boolean) value).booleanValue());
        } else if (value instanceof Float) {
            putFloat(key, ((Number) value).floatValue());
        } else {
            if (AppInfo.INSTANCE.isDebug()) {
                throw new IllegalArgumentException("This type cannot be saved to the Data Store");
            }
            remove(key);
        }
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
        if (AppInfo.INSTANCE.isDebug()) {
            throw new IllegalArgumentException("This type cannot be saved to the Data Store");
        }
        return defaultValue;
    }

    public final void remove(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        kv.remove(key);
    }

    public final boolean containsKey(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return kv.containsKey(key);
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
}
