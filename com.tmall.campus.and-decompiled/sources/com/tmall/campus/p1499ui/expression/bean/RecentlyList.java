package com.tmall.campus.p1499ui.expression.bean;

import androidx.annotation.Keep;
import com.taobao.android.abilitykit.ability.EngineStorageAbility;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: RecentlyList.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0002\u0010\u000fJ\u0006\u0010\u0011\u001a\u00020\u0004J\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/ui/expression/bean/RecentlyList;", "T", "Ljava/io/Serializable;", "maxSize", "", "list", "Ljava/util/LinkedList;", "(ILjava/util/LinkedList;)V", "getList", "()Ljava/util/LinkedList;", "getMaxSize", "()I", AtomString.ATOM_add, "", DXBindingXConstant.ELEMENT, "(Ljava/lang/Object;)V", EngineStorageAbility.API_REMOVE, "size", "toList", "", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class RecentlyList<T> implements Serializable {

    @NotNull
    private final LinkedList<T> list;
    private final int maxSize;

    public RecentlyList(int i, @NotNull LinkedList<T> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.maxSize = i;
        this.list = list;
    }

    public /* synthetic */ RecentlyList(int i, LinkedList linkedList, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? new LinkedList() : linkedList);
    }

    @NotNull
    public final LinkedList<T> getList() {
        return this.list;
    }

    public final int getMaxSize() {
        return this.maxSize;
    }

    public final void add(T element) {
        if (this.list.contains(element)) {
            this.list.remove(element);
        }
        if (this.list.size() >= this.maxSize) {
            this.list.removeLast();
        }
        this.list.addFirst(element);
    }

    public final void remove(T element) {
        this.list.remove(element);
    }

    public final int size() {
        return this.list.size();
    }

    @NotNull
    public final List<T> toList() {
        return CollectionsKt___CollectionsKt.toList(this.list);
    }
}
