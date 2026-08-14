package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ImagePreview.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ImagePreviewShowParam {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @JvmField
    @Nullable
    public ImagePreviewAnimationParams animation;

    @JvmField
    @Nullable
    public ImagePreviewVideoPlayerConfig config;

    @JvmField
    @NotNull
    public String containerType;

    @JvmField
    public int index;

    @JvmField
    @Nullable
    public ImagePreviewExtensionParams lowerExtensionParams;

    @JvmField
    @NotNull
    public List<ImagePreviewSourceParam> sources;

    @JvmField
    @Nullable
    public ImagePreviewTopRightParams topRightExtensionParams;

    @JvmField
    @Nullable
    public ImagePreviewExtensionParams upperExtensionParams;

    @JvmStatic
    @Nullable
    public static final ImagePreviewShowParam createInstanceOrNull(@NotNull List<ImagePreviewSourceParam> list) {
        return Companion.createInstanceOrNull(list);
    }

    private ImagePreviewShowParam() {
        this.sources = CollectionsKt__CollectionsKt.emptyList();
        this.containerType = "PAGE";
    }

    public /* synthetic */ ImagePreviewShowParam(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public ImagePreviewShowParam(@Nullable Map<String, ? extends Object> map) {
        ImagePreviewTopRightParams imagePreviewTopRightParams;
        this();
        List<Object> listValueOrDefault = MegaUtils.getListValueOrDefault(map, "sources");
        if (listValueOrDefault == null) {
            throw new RuntimeException("sources 参数必传！");
        }
        List<Object> list = listValueOrDefault;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (true) {
            imagePreviewTopRightParams = null;
            Object obj = null;
            imagePreviewTopRightParams = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            try {
                if (next instanceof Map) {
                    obj = next;
                }
                arrayList.add(new ImagePreviewSourceParam((Map<String, ? extends Object>) obj));
            } catch (Exception e) {
                throw new RuntimeException("sources 参数类型错误， 必须是 List<ImagePreviewSourceParam> 类型！" + e.getMessage());
            }
        }
        this.sources = arrayList;
        Integer intValueOrDefault = MegaUtils.getIntValueOrDefault(map, "index", 0);
        this.index = intValueOrDefault != null ? intValueOrDefault.intValue() : 0;
        this.config = (map == null || !map.containsKey(WeexContainerFragment.KEY_CONFIG)) ? null : new ImagePreviewVideoPlayerConfig((Map<String, ? extends Object>) MegaUtils.getMapValueOrDefault(map, WeexContainerFragment.KEY_CONFIG));
        String strCast2Enum = ImagePreviewContainerType.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, "containerType", "PAGE"));
        this.containerType = strCast2Enum != null ? strCast2Enum : "PAGE";
        this.animation = (map == null || !map.containsKey("animation")) ? null : new ImagePreviewAnimationParams((Map<String, ? extends Object>) MegaUtils.getMapValueOrDefault(map, "animation"));
        this.upperExtensionParams = (map == null || !map.containsKey("upperExtensionParams")) ? null : new ImagePreviewExtensionParams((Map<String, ? extends Object>) MegaUtils.getMapValueOrDefault(map, "upperExtensionParams"));
        this.lowerExtensionParams = (map == null || !map.containsKey("lowerExtensionParams")) ? null : new ImagePreviewExtensionParams((Map<String, ? extends Object>) MegaUtils.getMapValueOrDefault(map, "lowerExtensionParams"));
        if (map != null && map.containsKey("topRightExtensionParams")) {
            imagePreviewTopRightParams = new ImagePreviewTopRightParams((Map<String, ? extends Object>) MegaUtils.getMapValueOrDefault(map, "topRightExtensionParams"));
        }
        this.topRightExtensionParams = imagePreviewTopRightParams;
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
        public final ImagePreviewShowParam createInstanceOrNull(@NotNull List<ImagePreviewSourceParam> sources) {
            Intrinsics.checkNotNullParameter(sources, "sources");
            ImagePreviewShowParam imagePreviewShowParam = new ImagePreviewShowParam((DefaultConstructorMarker) null);
            imagePreviewShowParam.sources = sources;
            return imagePreviewShowParam;
        }
    }
}
