package com.alibaba.ability.result;

import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExecuteResult.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B1\b\u0007\u0012\u001e\b\u0002\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0006j\u0004\u0018\u0001`\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bR*\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0006j\u0004\u0018\u0001`\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\n\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m86443d2 = {"Lcom/alibaba/ability/result/FinishResult;", "Lcom/alibaba/ability/result/ExecuteResult;", "value", "", "(Z)V", "data", "", "", "", "Lcom/alibaba/ability/AbilityData;", "type", "(Ljava/util/Map;Ljava/lang/String;)V", "getData", "()Ljava/util/Map;", "getType", "()Ljava/lang/String;", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class FinishResult extends ExecuteResult {

    @Nullable
    private final Map<String, Object> data;

    @NotNull
    private final String type;

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public FinishResult() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public FinishResult(@Nullable Map<String, ? extends Object> map) {
        this(map, null, 2, 0 == true ? 1 : 0);
    }

    @Override // com.alibaba.ability.result.ExecuteResult
    @Nullable
    public Map<String, Object> getData() {
        return this.data;
    }

    public /* synthetic */ FinishResult(Map map, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : map, (i & 2) != 0 ? "result" : str);
    }

    @Override // com.alibaba.ability.result.ExecuteResult
    @NotNull
    public String getType() {
        return this.type;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FinishResult(@Nullable Map<String, ? extends Object> map, @NotNull String type) {
        super(map, type, null);
        Intrinsics.checkNotNullParameter(type, "type");
        this.data = map;
        this.type = type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FinishResult(boolean z) {
        this(MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", Boolean.valueOf(z))), null, 2, 0 == true ? 1 : 0);
    }
}
