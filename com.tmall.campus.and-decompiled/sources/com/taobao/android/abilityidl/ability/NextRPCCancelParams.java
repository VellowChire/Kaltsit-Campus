package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NextRPC.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class NextRPCCancelParams {

    @JvmField
    @Nullable
    public List<String> requestIDs;

    public NextRPCCancelParams() {
    }

    public NextRPCCancelParams(@Nullable Map<String, ? extends Object> map) {
        ArrayList arrayList;
        this();
        List<Object> listValueOrDefault = MegaUtils.getListValueOrDefault(map, "requestIDs");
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
                    throw new RuntimeException("requestIDs 参数类型错误，必须是 List<String> 类型！" + e.getMessage());
                }
                throw new RuntimeException("requestIDs 参数类型错误，必须是 List<String> 类型！" + e.getMessage());
            }
        }
        arrayList = null;
        this.requestIDs = arrayList;
    }
}
