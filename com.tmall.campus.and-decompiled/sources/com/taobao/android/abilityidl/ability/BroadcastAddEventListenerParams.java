package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import java.util.Map;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Broadcast.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class BroadcastAddEventListenerParams {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @JvmField
    @Nullable
    public String bizId;

    @JvmField
    @NotNull
    public String eventName;

    @JvmField
    public boolean once;

    @JvmStatic
    @Nullable
    public static final BroadcastAddEventListenerParams createInstanceOrNull(@NotNull String str) {
        return Companion.createInstanceOrNull(str);
    }

    private BroadcastAddEventListenerParams() {
        this.eventName = "";
    }

    public /* synthetic */ BroadcastAddEventListenerParams(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public BroadcastAddEventListenerParams(@Nullable Map<String, ? extends Object> map) {
        this();
        this.bizId = MegaUtils.getStringValueOrDefault(map, "bizId", null);
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "eventName", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("eventName 参数必传！");
        }
        this.eventName = stringValueOrDefault;
        Boolean booleanValueOrDefault = MegaUtils.getBooleanValueOrDefault(map, BQCCameraParam.FOCUS_ONCE, Boolean.FALSE);
        this.once = booleanValueOrDefault != null ? booleanValueOrDefault.booleanValue() : false;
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
        public final BroadcastAddEventListenerParams createInstanceOrNull(@NotNull String eventName) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            BroadcastAddEventListenerParams broadcastAddEventListenerParams = new BroadcastAddEventListenerParams((DefaultConstructorMarker) null);
            broadcastAddEventListenerParams.eventName = eventName;
            return broadcastAddEventListenerParams;
        }
    }
}
