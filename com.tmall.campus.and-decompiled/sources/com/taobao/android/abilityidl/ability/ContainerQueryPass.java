package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Container.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ContainerQueryPass {

    @JvmField
    @Nullable
    public List<String> allow;

    @JvmField
    @Nullable
    public List<String> ignore;

    public ContainerQueryPass() {
    }

    public ContainerQueryPass(@Nullable Map<String, ? extends Object> map) {
        ArrayList arrayList;
        this();
        List<Object> listValueOrDefault = MegaUtils.getListValueOrDefault(map, "allow");
        ArrayList arrayList2 = null;
        if (listValueOrDefault != null) {
            List<Object> list = listValueOrDefault;
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (Object obj : list) {
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                try {
                    arrayList.add((String) obj);
                } catch (Exception e) {
                    throw new RuntimeException("allow 参数类型错误，必须是 List<String> 类型！" + e.getMessage());
                }
                throw new RuntimeException("allow 参数类型错误，必须是 List<String> 类型！" + e.getMessage());
            }
        }
        arrayList = null;
        this.allow = arrayList;
        List<Object> listValueOrDefault2 = MegaUtils.getListValueOrDefault(map, "ignore");
        if (listValueOrDefault2 != null) {
            List<Object> list2 = listValueOrDefault2;
            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (Object obj2 : list2) {
                if (obj2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                try {
                    arrayList2.add((String) obj2);
                } catch (Exception e2) {
                    throw new RuntimeException("ignore 参数类型错误，必须是 List<String> 类型！" + e2.getMessage());
                }
                throw new RuntimeException("ignore 参数类型错误，必须是 List<String> 类型！" + e2.getMessage());
            }
        }
        this.ignore = arrayList2;
    }
}
