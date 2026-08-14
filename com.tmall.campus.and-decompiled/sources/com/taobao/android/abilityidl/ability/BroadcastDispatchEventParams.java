package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Broadcast.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class BroadcastDispatchEventParams {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @JvmField
    @Nullable
    public String bizId;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> detail;

    @JvmField
    @NotNull
    public String eventName;

    @JvmStatic
    @Nullable
    public static final BroadcastDispatchEventParams createInstanceOrNull(@NotNull String str) {
        return Companion.createInstanceOrNull(str);
    }

    private BroadcastDispatchEventParams() {
        this.eventName = "";
    }

    public /* synthetic */ BroadcastDispatchEventParams(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public BroadcastDispatchEventParams(@Nullable Map<String, ? extends Object> map) {
        this();
        this.bizId = MegaUtils.getStringValueOrDefault(map, "bizId", null);
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "eventName", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("eventName 参数必传！");
        }
        this.eventName = stringValueOrDefault;
        this.detail = MegaUtils.getMapValueOrDefault(map, "detail");
    }

    /* JADX INFO: compiled from: Broadcast.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final BroadcastDispatchEventParams createInstanceOrNull(@NotNull String eventName) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            BroadcastDispatchEventParams broadcastDispatchEventParams = new BroadcastDispatchEventParams((DefaultConstructorMarker) null);
            broadcastDispatchEventParams.eventName = eventName;
            return broadcastDispatchEventParams;
        }
    }
}
