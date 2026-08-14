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
public final class ImagePreviewAnimationParams {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @JvmField
    @Nullable
    public Double cornerRadius;

    @JvmField
    @Nullable
    public Double height;

    @JvmField
    @Nullable
    public Double width;

    /* JADX INFO: renamed from: x */
    @JvmField
    @Nullable
    public Double f71194x;

    /* JADX INFO: renamed from: y */
    @JvmField
    @Nullable
    public Double f71195y;

    @JvmStatic
    @Nullable
    public static final ImagePreviewAnimationParams createInstanceOrNull() {
        return Companion.createInstanceOrNull();
    }

    private ImagePreviewAnimationParams() {
    }

    public /* synthetic */ ImagePreviewAnimationParams(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public ImagePreviewAnimationParams(@Nullable Map<String, ? extends Object> map) {
        this();
        this.f71194x = MegaUtils.getDoubleValueOrDefault(map, "x", null);
        this.f71195y = MegaUtils.getDoubleValueOrDefault(map, "y", null);
        this.width = MegaUtils.getDoubleValueOrDefault(map, "width", null);
        this.height = MegaUtils.getDoubleValueOrDefault(map, "height", null);
        this.cornerRadius = MegaUtils.getDoubleValueOrDefault(map, "cornerRadius", null);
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
        public final ImagePreviewAnimationParams createInstanceOrNull() {
            return new ImagePreviewAnimationParams((DefaultConstructorMarker) null);
        }
    }
}
