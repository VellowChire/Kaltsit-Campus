package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PopCenter.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class PopCenterCheckParams {

    @JvmField
    @NotNull
    public List<String> codes;

    public PopCenterCheckParams() {
        this.codes = CollectionsKt__CollectionsKt.emptyList();
    }

    public PopCenterCheckParams(@Nullable Map<String, ? extends Object> map) {
        this();
        List<Object> listValueOrDefault = MegaUtils.getListValueOrDefault(map, "codes");
        if (listValueOrDefault == null) {
            throw new RuntimeException("codes 参数必传！");
        }
        List<Object> list = listValueOrDefault;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (Object obj : list) {
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            try {
                arrayList.add((String) obj);
            } catch (Exception e) {
                throw new RuntimeException("codes 参数类型错误， 必须是 List<String> 类型！" + e.getMessage());
            }
            throw new RuntimeException("codes 参数类型错误， 必须是 List<String> 类型！" + e.getMessage());
        }
        this.codes = arrayList;
    }
}
