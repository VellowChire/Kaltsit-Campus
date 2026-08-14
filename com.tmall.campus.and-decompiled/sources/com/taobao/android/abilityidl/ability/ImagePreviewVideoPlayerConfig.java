package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ImagePreview.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ImagePreviewVideoPlayerConfig {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @JvmField
    @Nullable
    public String bizCode;

    @JvmField
    public boolean mute;

    @JvmStatic
    @Nullable
    public static final ImagePreviewVideoPlayerConfig createInstanceOrNull() {
        return Companion.createInstanceOrNull();
    }

    private ImagePreviewVideoPlayerConfig() {
        this.mute = true;
    }

    public /* synthetic */ ImagePreviewVideoPlayerConfig(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public ImagePreviewVideoPlayerConfig(@Nullable Map<String, ? extends Object> map) {
        this();
        this.bizCode = MegaUtils.getStringValueOrDefault(map, "bizCode", null);
        Boolean booleanValueOrDefault = MegaUtils.getBooleanValueOrDefault(map, "mute", Boolean.TRUE);
        this.mute = booleanValueOrDefault != null ? booleanValueOrDefault.booleanValue() : true;
    }

    /* JADX INFO: compiled from: ImagePreview.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final ImagePreviewVideoPlayerConfig createInstanceOrNull() {
            return new ImagePreviewVideoPlayerConfig((DefaultConstructorMarker) null);
        }
    }
}
