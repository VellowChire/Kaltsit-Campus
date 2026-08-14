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
public final class ExecutorBatchExecute {

    @JvmField
    @NotNull
    public List<ExecutorTask> tasks;

    public ExecutorBatchExecute() {
        this.tasks = CollectionsKt__CollectionsKt.emptyList();
    }

    public ExecutorBatchExecute(@Nullable Map<String, ? extends Object> map) {
        this();
        List<Object> listValueOrDefault = MegaUtils.getListValueOrDefault(map, "tasks");
        if (listValueOrDefault == null) {
            throw new RuntimeException("tasks 参数必传！");
        }
        List<Object> list = listValueOrDefault;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (Object obj : list) {
            try {
                arrayList.add(new ExecutorTask((Map) (obj instanceof Map ? obj : null)));
            } catch (Exception e) {
                throw new RuntimeException("tasks 参数类型错误， 必须是 List<ExecutorTask> 类型！" + e.getMessage());
            }
        }
        this.tasks = arrayList;
    }
}
