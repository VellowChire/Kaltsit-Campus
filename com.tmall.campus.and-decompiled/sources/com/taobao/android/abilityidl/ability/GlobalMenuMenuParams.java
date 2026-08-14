package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GlobalMenu.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class GlobalMenuMenuParams {

    @JvmField
    @Nullable
    public List<GlobalMenuCustomItem> customItems;

    @JvmField
    @Nullable
    public List<String> deleteItemTypes;

    public GlobalMenuMenuParams() {
    }

    public GlobalMenuMenuParams(@Nullable Map<String, ? extends Object> map) {
        ArrayList arrayList;
        this();
        List<Object> listValueOrDefault = MegaUtils.getListValueOrDefault(map, "customItems");
        ArrayList arrayList2 = null;
        if (listValueOrDefault != null) {
            List<Object> list = listValueOrDefault;
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (Object obj : list) {
                try {
                    arrayList.add(new GlobalMenuCustomItem((Map) (obj instanceof Map ? obj : null)));
                } catch (Exception e) {
                    throw new RuntimeException("customItems 参数类型错误，必须是 List<GlobalMenuCustomItem> 类型！" + e.getMessage());
                }
            }
        } else {
            arrayList = null;
        }
        this.customItems = arrayList;
        List<Object> listValueOrDefault2 = MegaUtils.getListValueOrDefault(map, "deleteItemTypes");
        if (listValueOrDefault2 != null) {
            List<Object> list2 = listValueOrDefault2;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (Object obj2 : list2) {
                String strCast2Enum = GlobalMenuSupportModifyItemType.Companion.cast2Enum((String) (obj2 instanceof String ? obj2 : null));
                if (strCast2Enum == null) {
                    throw new RuntimeException("deleteItemTypes 参数类型错误，必须是 List<GlobalMenuSupportModifyItemType> 类型！");
                }
                arrayList3.add(strCast2Enum);
            }
            arrayList2 = arrayList3;
        }
        this.deleteItemTypes = arrayList2;
    }
}
