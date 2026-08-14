package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ImagePreview.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ImagePreviewSourceParam {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @JvmField
    @Nullable
    public String imageURL;

    @JvmField
    @NotNull
    public String type;

    @JvmField
    @Nullable
    public String videoURL;

    @JvmStatic
    @Nullable
    public static final ImagePreviewSourceParam createInstanceOrNull(@NotNull String str) {
        return Companion.createInstanceOrNull(str);
    }

    private ImagePreviewSourceParam() {
        this.type = "";
    }

    public /* synthetic */ ImagePreviewSourceParam(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public ImagePreviewSourceParam(@Nullable Map<String, ? extends Object> map) {
        this();
        String strCast2Enum = ImagePreviewType.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, "type", null));
        if (strCast2Enum == null) {
            throw new RuntimeException("type 参数必传！");
        }
        this.type = strCast2Enum;
        this.imageURL = MegaUtils.getStringValueOrDefault(map, "imageURL", null);
        this.videoURL = MegaUtils.getStringValueOrDefault(map, "videoURL", null);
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
        public final ImagePreviewSourceParam createInstanceOrNull(@NotNull String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            ImagePreviewSourceParam imagePreviewSourceParam = new ImagePreviewSourceParam((DefaultConstructorMarker) null);
            try {
                String strCast2Enum = ImagePreviewType.Companion.cast2Enum(type);
                if (strCast2Enum == null) {
                    throw new RuntimeException("type 参数类型错误！");
                }
                imagePreviewSourceParam.type = strCast2Enum;
                return imagePreviewSourceParam;
            } catch (Throwable unused) {
                return null;
            }
        }
    }
}
