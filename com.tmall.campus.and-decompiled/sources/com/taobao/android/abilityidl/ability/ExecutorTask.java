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

/* JADX INFO: compiled from: Executor.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ExecutorTask {

    @JvmField
    @NotNull
    public List<ExecutorAPI> apis;

    @JvmField
    public boolean blockOnError;

    public ExecutorTask() {
        this.apis = CollectionsKt__CollectionsKt.emptyList();
    }

    public ExecutorTask(@Nullable Map<String, ? extends Object> map) {
        this();
        List<Object> listValueOrDefault = MegaUtils.getListValueOrDefault(map, "apis");
        if (listValueOrDefault == null) {
            throw new RuntimeException("apis 参数必传！");
        }
        List<Object> list = listValueOrDefault;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (Object obj : list) {
            try {
                arrayList.add(new ExecutorAPI((Map) (obj instanceof Map ? obj : null)));
            } catch (Exception e) {
                throw new RuntimeException("apis 参数类型错误， 必须是 List<ExecutorAPI> 类型！" + e.getMessage());
            }
        }
        this.apis = arrayList;
        Boolean booleanValueOrDefault = MegaUtils.getBooleanValueOrDefault(map, "blockOnError", Boolean.FALSE);
        this.blockOnError = booleanValueOrDefault != null ? booleanValueOrDefault.booleanValue() : false;
    }
}
