package com.tmall.campus.p1499ui.adapter;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseSingleItemAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u001e\n\u0002\b\u0011\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00010\u0005B\u0013\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b,\u0010+J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00028\u00012\b\u0010\u0007\u001a\u0004\u0018\u00018\u0000H$¢\u0006\u0004\b\t\u0010\nJ/\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00028\u00012\b\u0010\u0007\u001a\u0004\u0018\u00018\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0016¢\u0006\u0004\b\t\u0010\rJ)\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0004¢\u0006\u0004\b\t\u0010\u0010J7\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0004¢\u0006\u0004\b\t\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0004¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00018\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\b2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010\u001e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010 J\u0017\u0010!\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b!\u0010\"J \u0010$\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u0001H\u0096\u0002¢\u0006\u0004\b$\u0010%R\u0018\u0010&\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R(\u0010\u0007\u001a\u0004\u0018\u00018\u00002\b\u0010(\u001a\u0004\u0018\u00018\u00008F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b\u0017\u0010+¨\u0006-"}, m86443d2 = {"Lcom/tmall/campus/ui/adapter/BaseSingleItemAdapter;", "", "T", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "holder", "item", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Ljava/lang/Object;)V", "", "payloads", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Ljava/lang/Object;Ljava/util/List;)V", "", "position", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/lang/Object;)V", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/lang/Object;Ljava/util/List;)V", "items", "getItemCount", "(Ljava/util/List;)I", "t", "payload", "setItem", "(Ljava/lang/Object;Ljava/lang/Object;)V", "list", "submitList", "(Ljava/util/List;)V", "", "collection", "addAll", "(Ljava/util/Collection;)V", "(ILjava/util/Collection;)V", "removeAt", "(I)V", "data", "set", "(ILjava/lang/Object;)V", "mItem", "Ljava/lang/Object;", "value", "getItem", "()Ljava/lang/Object;", "(Ljava/lang/Object;)V", "<init>", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public abstract class BaseSingleItemAdapter<T, VH extends RecyclerView.ViewHolder> extends BaseQuickAdapter<Object, VH> {

    @Nullable
    public T mItem;

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseSingleItemAdapter() {
        DefaultConstructorMarker defaultConstructorMarker = null;
        this(defaultConstructorMarker, 1, defaultConstructorMarker);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public final int getItemCount(@NotNull List<? extends Object> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return 1;
    }

    public abstract void onBindViewHolder(@NotNull VH holder, @Nullable T item);

    public /* synthetic */ BaseSingleItemAdapter(Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : obj);
    }

    public BaseSingleItemAdapter(@Nullable T t) {
        super(null, 1, null);
        this.mItem = t;
    }

    public void onBindViewHolder(@NotNull VH holder, @Nullable T item, @NotNull List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        onBindViewHolder(holder, item);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public final void onBindViewHolder(@NotNull VH holder, int position, @Nullable Object item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        onBindViewHolder(holder, this.mItem);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public final void onBindViewHolder(@NotNull VH holder, int position, @Nullable Object item, @NotNull List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        onBindViewHolder(holder, this.mItem, payloads);
    }

    public final void setItem(@Nullable T t, @Nullable Object payload) {
        this.mItem = t;
        notifyItemChanged(0, payload);
    }

    public final void setItem(@Nullable T t) {
        this.mItem = t;
        notifyItemChanged(0);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void submitList(@Nullable List<? extends Object> list) {
        throw new RuntimeException("Please use setItem()");
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void addAll(@NotNull Collection<? extends Object> collection) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        throw new RuntimeException("Please use setItem()");
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void addAll(int position, @NotNull Collection<? extends Object> collection) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        throw new RuntimeException("Please use setItem()");
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void removeAt(int position) {
        throw new RuntimeException("Please use setItem()");
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void set(int position, @NotNull Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        throw new RuntimeException("Please use setItem()");
    }
}
