package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ImagePreview.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ImagePreviewRemoveParams {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @JvmField
    @Nullable
    public List<Integer> indices;

    @JvmStatic
    @Nullable
    public static final ImagePreviewRemoveParams createInstanceOrNull() {
        return Companion.createInstanceOrNull();
    }

    private ImagePreviewRemoveParams() {
    }

    public /* synthetic */ ImagePreviewRemoveParams(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public ImagePreviewRemoveParams(@Nullable Map<String, ? extends Object> map) {
        ArrayList arrayList;
        this();
        List<Object> listValueOrDefault = MegaUtils.getListValueOrDefault(map, "indices");
        if (listValueOrDefault != null) {
            List<Object> list = listValueOrDefault;
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                try {
                    arrayList.add(Integer.valueOf(Integer.parseInt(String.valueOf(it.next()))));
                } catch (Exception e) {
                    throw new RuntimeException("indices 参数类型错误，必须是 List<Int> 类型！" + e.getMessage());
                }
            }
        } else {
            arrayList = null;
        }
        this.indices = arrayList;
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
        public final ImagePreviewRemoveParams createInstanceOrNull() {
            return new ImagePreviewRemoveParams((DefaultConstructorMarker) null);
        }
    }
}
