package com.tmall.campus.messager.session.bean;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SessionSort.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/messager/session/bean/SessionSort;", "Ljava/util/Comparator;", "Lcom/tmall/campus/messager/session/bean/SessionInfo;", "()V", "compare", "", "a", "b", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SessionSort implements Comparator<SessionInfo> {
    @Override // java.util.Comparator
    public int compare(@NotNull SessionInfo a, @NotNull SessionInfo b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        int iCompare = Intrinsics.compare(SessionExtensionsKt.localRank(b.getOrigin()), SessionExtensionsKt.localRank(a.getOrigin()));
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Intrinsics.compare(b.getOrigin().getTopRank(), a.getOrigin().getTopRank());
        return iCompare2 == 0 ? Intrinsics.compare(b.getOrigin().getModifyTime(), a.getOrigin().getModifyTime()) : iCompare2;
    }
}
