package com.tmall.campus.utils;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BaseMapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00012\b\b\u0002\u0010\u0007\u001a\u00020\bH&¢\u0006\u0002\u0010\tJ\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\n¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/utils/BaseMapper;", "T", "O", "", "()V", "transform", "data", "index", "", "(Ljava/lang/Object;I)Ljava/lang/Object;", "", "objList", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nBaseMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseMapper.kt\ncom/tmall/campus/utils/BaseMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,14:1\n1864#2,3:15\n*S KotlinDebug\n*F\n+ 1 BaseMapper.kt\ncom/tmall/campus/utils/BaseMapper\n*L\n9#1:15,3\n*E\n"})
public abstract class BaseMapper<T, O> {
    public abstract T transform(O data, int index);

    public static /* synthetic */ Object transform$default(BaseMapper baseMapper, Object obj, int i, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: transform");
        }
        if ((i2 & 2) != 0) {
            i = 1;
        }
        return baseMapper.transform(obj, i);
    }

    @NotNull
    public final List<T> transform(@NotNull List<? extends O> objList) {
        Intrinsics.checkNotNullParameter(objList, "objList");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (T t : objList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(transform(t, i + 10000));
            i = i2;
        }
        return arrayList;
    }
}
