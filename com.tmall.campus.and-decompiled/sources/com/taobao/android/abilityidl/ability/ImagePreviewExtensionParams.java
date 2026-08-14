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
public final class ImagePreviewExtensionParams {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @JvmField
    @Nullable
    public Map<String, ? extends Object> content;

    @JvmField
    @Nullable
    public String url;

    @JvmStatic
    @Nullable
    public static final ImagePreviewExtensionParams createInstanceOrNull() {
        return Companion.createInstanceOrNull();
    }

    private ImagePreviewExtensionParams() {
    }

    public /* synthetic */ ImagePreviewExtensionParams(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public ImagePreviewExtensionParams(@Nullable Map<String, ? extends Object> map) {
        this();
        this.url = MegaUtils.getStringValueOrDefault(map, "url", null);
        this.content = MegaUtils.getMapValueOrDefault(map, "content");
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
        public final ImagePreviewExtensionParams createInstanceOrNull() {
            return new ImagePreviewExtensionParams((DefaultConstructorMarker) null);
        }
    }
}
