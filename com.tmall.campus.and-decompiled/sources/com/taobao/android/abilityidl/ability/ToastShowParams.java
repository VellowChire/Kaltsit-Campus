package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Toast.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ToastShowParams {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @JvmField
    @NotNull
    public String content;

    @JvmField
    @Nullable
    public Double delay;

    @JvmField
    public double duration;

    @JvmField
    @Nullable
    public String iconFont;

    @JvmField
    @Nullable
    public String iconURL;

    @JvmStatic
    @Nullable
    public static final ToastShowParams createInstanceOrNull(@NotNull String str) {
        return Companion.createInstanceOrNull(str);
    }

    private ToastShowParams() {
        this.content = "";
        this.duration = 1500.0d;
    }

    public /* synthetic */ ToastShowParams(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public ToastShowParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "content", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("content 参数必传！");
        }
        this.content = stringValueOrDefault;
        Double doubleValueOrDefault = MegaUtils.getDoubleValueOrDefault(map, "duration", Double.valueOf(1500.0d));
        this.duration = doubleValueOrDefault != null ? doubleValueOrDefault.doubleValue() : 1500.0d;
        this.delay = MegaUtils.getDoubleValueOrDefault(map, "delay", null);
        this.iconFont = MegaUtils.getStringValueOrDefault(map, "iconFont", null);
        this.iconURL = MegaUtils.getStringValueOrDefault(map, "iconURL", null);
    }

    /* JADX INFO: compiled from: Toast.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final ToastShowParams createInstanceOrNull(@NotNull String content) {
            Intrinsics.checkNotNullParameter(content, "content");
            ToastShowParams toastShowParams = new ToastShowParams((DefaultConstructorMarker) null);
            toastShowParams.content = content;
            return toastShowParams;
        }
    }
}
