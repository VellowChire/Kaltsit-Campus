package com.alibaba.ability.map;

import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IMapBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002J\u0014\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004H&¨\u0006\u0006"}, m86443d2 = {"Lcom/alibaba/ability/map/IMapBuilder;", "T", "", "buildMap", "", "", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public interface IMapBuilder<T> {
    @NotNull
    Map<String, T> buildMap();
}
