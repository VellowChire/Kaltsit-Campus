package com.alibaba.ability.result;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExecuteResult.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001e\b\u0002\u0010\u0004\u001a\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0005j\u0004\u0018\u0001`\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0002\u0010\nR*\u0010\u0004\u001a\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0005j\u0004\u0018\u0001`\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\t\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m86443d2 = {"Lcom/alibaba/ability/result/InternalResult;", "Lcom/alibaba/ability/result/ExecuteResult;", "statusCode", "", "data", "", "", "", "Lcom/alibaba/ability/AbilityData;", "type", "(ILjava/util/Map;Ljava/lang/String;)V", "getData", "()Ljava/util/Map;", "getType", "()Ljava/lang/String;", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class InternalResult extends ExecuteResult {

    @Nullable
    private final Map<String, Object> data;

    @NotNull
    private final String type;

    @Override // com.alibaba.ability.result.ExecuteResult
    @Nullable
    public Map<String, Object> getData() {
        return this.data;
    }

    public /* synthetic */ InternalResult(int i, Map map, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : map, (i2 & 4) != 0 ? "result" : str);
    }

    @Override // com.alibaba.ability.result.ExecuteResult
    @NotNull
    public String getType() {
        return this.type;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternalResult(int i, @Nullable Map<String, ? extends Object> map, @NotNull String type) {
        super(map, type, null);
        Intrinsics.checkNotNullParameter(type, "type");
        this.data = map;
        this.type = type;
        this.mStatusCode = i;
    }
}
