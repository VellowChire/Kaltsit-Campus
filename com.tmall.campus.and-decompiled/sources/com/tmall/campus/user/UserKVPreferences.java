package com.tmall.campus.user;

import com.tencent.mmkv.MMKV;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UserKVPreferences.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0019\u001a\n \u0018*\u0004\u0018\u00010\u00150\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/user/UserKVPreferences;", "", "T", "", "key", "value", "", "put", "(Ljava/lang/String;Ljava/lang/Object;)V", "defaultValue", "get", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "putString", "(Ljava/lang/String;Ljava/lang/String;)V", "getString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "putBoolean", "(Ljava/lang/String;Z)V", "getBoolean", "(Ljava/lang/String;Z)Z", "Lcom/tencent/mmkv/MMKV;", "getCurrentUserKV", "()Lcom/tencent/mmkv/MMKV;", "kotlin.jvm.PlatformType", "defaultKv", "Lcom/tencent/mmkv/MMKV;", "<init>", "()V", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class UserKVPreferences {

    @NotNull
    public static final UserKVPreferences INSTANCE = new UserKVPreferences();
    public static MMKV defaultKv = MMKV.defaultMMKV();

    public final MMKV getCurrentUserKV() {
        String uIDSync = UserCenter.INSTANCE.getUIDSync();
        if (uIDSync != null && uIDSync.length() != 0) {
            MMKV mmkvMmkvWithID = MMKV.mmkvWithID("user_" + uIDSync);
            Intrinsics.checkNotNull(mmkvMmkvWithID);
            return mmkvMmkvWithID;
        }
        MMKV mmkv = defaultKv;
        Intrinsics.checkNotNull(mmkv);
        return mmkv;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void put(@NotNull String key, T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        MMKV currentUserKV = getCurrentUserKV();
        if (value instanceof Integer) {
            currentUserKV.putInt(key, ((Number) value).intValue());
            return;
        }
        if (value instanceof Long) {
            currentUserKV.putLong(key, ((Number) value).longValue());
            return;
        }
        if (value instanceof String) {
            currentUserKV.putString(key, (String) value);
        } else if (value instanceof Boolean) {
            currentUserKV.putBoolean(key, ((Boolean) value).booleanValue());
        } else {
            if (!(value instanceof Float)) {
                throw new IllegalArgumentException("This type cannot be saved to the Data Store");
            }
            currentUserKV.putFloat(key, ((Number) value).floatValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T get(@NotNull String key, T defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        MMKV currentUserKV = getCurrentUserKV();
        if (defaultValue instanceof Integer) {
            return (T) Integer.valueOf(currentUserKV.getInt(key, ((Number) defaultValue).intValue()));
        }
        if (defaultValue instanceof Long) {
            return (T) Long.valueOf(currentUserKV.getLong(key, ((Number) defaultValue).longValue()));
        }
        if (defaultValue instanceof String) {
            return (T) currentUserKV.getString(key, (String) defaultValue);
        }
        if (defaultValue instanceof Boolean) {
            return (T) Boolean.valueOf(currentUserKV.getBoolean(key, ((Boolean) defaultValue).booleanValue()));
        }
        if (defaultValue instanceof Float) {
            return (T) Float.valueOf(currentUserKV.getFloat(key, ((Number) defaultValue).floatValue()));
        }
        throw new IllegalArgumentException("This type cannot be saved to the Data Store");
    }

    public final void putString(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        put(key, value);
    }

    @Nullable
    public final String getString(@NotNull String key, @Nullable String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (String) get(key, defaultValue);
    }

    public final void putBoolean(@NotNull String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        put(key, Boolean.valueOf(value));
    }

    public final boolean getBoolean(@NotNull String key, boolean defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((Boolean) get(key, Boolean.valueOf(defaultValue))).booleanValue();
    }
}
