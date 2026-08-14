package com.tmall.campus.utils.p1502kv;

import com.taobao.android.abilitykit.ability.EngineStorageAbility;
import com.tencent.mmkv.MMKV;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommentKVPreferences.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0011J!\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0014\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/utils/kv/CommentKVPreferences;", "", "", "key", "value", "", "put", "(Ljava/lang/String;Ljava/lang/String;)V", "defaultValue", "get", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", EngineStorageAbility.API_REMOVE, "(Ljava/lang/String;)V", "", "containsKey", "(Ljava/lang/String;)Z", "clearAll", "()V", "Lcom/tencent/mmkv/MMKV;", "kotlin.jvm.PlatformType", "kv", "Lcom/tencent/mmkv/MMKV;", "<init>", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class CommentKVPreferences {

    @NotNull
    public static final CommentKVPreferences INSTANCE = new CommentKVPreferences();
    public static MMKV kv = MMKV.mmkvWithID("web_storage");

    public final void put(@Nullable String key, @Nullable String value) {
        if (key == null) {
            return;
        }
        kv.putString(key, value);
    }

    @Nullable
    public final String get(@NotNull String key, @Nullable String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return kv.getString(key, defaultValue);
    }

    public final void remove(@Nullable String key) {
        if (key == null) {
            return;
        }
        kv.remove(key);
    }

    public final boolean containsKey(@Nullable String key) {
        if (key == null) {
            return false;
        }
        return kv.containsKey(key);
    }

    public final void clearAll() {
        kv.clearAll();
    }
}
