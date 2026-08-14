package com.tmall.campus.community.message.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PagingWrapperInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006HÆ\u0003J)\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/community/message/bean/PagingWrapperInfo;", "T", "", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "", "list", "", "(ILjava/util/List;)V", "getCount", "()I", "getList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PagingWrapperInfo<T> {
    private final int count;

    @NotNull
    private final List<T> list;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PagingWrapperInfo copy$default(PagingWrapperInfo pagingWrapperInfo, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = pagingWrapperInfo.count;
        }
        if ((i2 & 2) != 0) {
            list = pagingWrapperInfo.list;
        }
        return pagingWrapperInfo.copy(i, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final List<T> component2() {
        return this.list;
    }

    @NotNull
    public final PagingWrapperInfo<T> copy(int count, @NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return new PagingWrapperInfo<>(count, list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PagingWrapperInfo)) {
            return false;
        }
        PagingWrapperInfo pagingWrapperInfo = (PagingWrapperInfo) other;
        return this.count == pagingWrapperInfo.count && Intrinsics.areEqual(this.list, pagingWrapperInfo.list);
    }

    public int hashCode() {
        return (Integer.hashCode(this.count) * 31) + this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "PagingWrapperInfo(count=" + this.count + ", list=" + this.list + DinamicTokenizer.TokenRPR;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PagingWrapperInfo(int i, @NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.count = i;
        this.list = list;
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final List<T> getList() {
        return this.list;
    }
}
