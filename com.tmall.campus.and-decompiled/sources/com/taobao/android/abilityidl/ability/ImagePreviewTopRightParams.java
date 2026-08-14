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
public final class ImagePreviewTopRightParams {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @JvmField
    @Nullable
    public String iconFont;

    @JvmField
    @Nullable
    public String text;

    @JvmStatic
    @Nullable
    public static final ImagePreviewTopRightParams createInstanceOrNull() {
        return Companion.createInstanceOrNull();
    }

    private ImagePreviewTopRightParams() {
    }

    public /* synthetic */ ImagePreviewTopRightParams(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public ImagePreviewTopRightParams(@Nullable Map<String, ? extends Object> map) {
        this();
        this.iconFont = MegaUtils.getStringValueOrDefault(map, "iconFont", null);
        this.text = MegaUtils.getStringValueOrDefault(map, "text", null);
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
        public final ImagePreviewTopRightParams createInstanceOrNull() {
            return new ImagePreviewTopRightParams((DefaultConstructorMarker) null);
        }
    }
}
