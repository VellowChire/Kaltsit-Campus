package com.tmall.campus.bill.manual.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter4.dragswipe.listener.DragAndSwipeDataCallback;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.bill.R$drawable;
import com.tmall.campus.bill.R$id;
import com.tmall.campus.bill.R$layout;
import com.tmall.campus.bill.bean.AccountCategory;
import com.tmall.campus.bill.bean.BillItem;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CategoryAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001(B\u0007¢\u0006\u0004\b&\u0010'J'\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R*\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u0018R\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006)"}, m86443d2 = {"Lcom/tmall/campus/bill/manual/adapter/CategoryAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/bill/bean/AccountCategory$CategoryItem;", "Lcom/tmall/campus/bill/manual/adapter/CategoryAdapter$VH;", "Lcom/chad/library/adapter4/dragswipe/listener/DragAndSwipeDataCallback;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/content/Context;Landroid/view/ViewGroup;I)Lcom/tmall/campus/bill/manual/adapter/CategoryAdapter$VH;", "holder", "position", "item", "", "onBindViewHolder", "(Lcom/tmall/campus/bill/manual/adapter/CategoryAdapter$VH;ILcom/tmall/campus/bill/bean/AccountCategory$CategoryItem;)V", "fromPosition", "toPosition", "dataMove", "(II)V", "dataRemoveAt", "(I)V", "value", "selectedPosition", "I", "getSelectedPosition", "()I", "setSelectedPosition", "", "categoryType", "Ljava/lang/String;", "getCategoryType", "()Ljava/lang/String;", "setCategoryType", "(Ljava/lang/String;)V", "<init>", "()V", "VH", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class CategoryAdapter extends BaseQuickAdapter<AccountCategory.CategoryItem, C21514VH> implements DragAndSwipeDataCallback {

    @NotNull
    public String categoryType;
    public int selectedPosition;

    @Override // com.chad.library.adapter4.dragswipe.listener.DragAndSwipeDataCallback
    public void dataRemoveAt(int position) {
    }

    public CategoryAdapter() {
        super(null, 1, null);
        this.selectedPosition = -1;
        this.categoryType = BillItem.TYPE_EXPENSE;
    }

    public final void setSelectedPosition(int i) {
        int i2 = this.selectedPosition;
        this.selectedPosition = i;
        if (i2 >= 0 && i2 < getItems().size()) {
            notifyItemChanged(i2);
        }
        if (i < 0 || i >= getItems().size()) {
            return;
        }
        notifyItemChanged(i);
    }

    public final void setCategoryType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.categoryType = str;
    }

    /* JADX INFO: renamed from: com.tmall.campus.bill.manual.adapter.CategoryAdapter$VH */
    /* JADX INFO: compiled from: CategoryAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/bill/manual/adapter/CategoryAdapter$VH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "ivIcon", "Landroid/widget/ImageView;", "getIvIcon", "()Landroid/widget/ImageView;", "tvName", "Landroid/widget/TextView;", "getTvName", "()Landroid/widget/TextView;", "viewRing", "getViewRing", "()Landroid/view/View;", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class C21514VH extends RecyclerView.ViewHolder {

        @NotNull
        public final ImageView ivIcon;

        @NotNull
        public final TextView tvName;

        @NotNull
        public final View viewRing;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21514VH(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View viewFindViewById = view.findViewById(R$id.iv_category_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.ivIcon = (ImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.tv_category_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvName = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R$id.view_selected_ring);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.viewRing = viewFindViewById3;
        }

        @NotNull
        public final ImageView getIvIcon() {
            return this.ivIcon;
        }

        @NotNull
        public final TextView getTvName() {
            return this.tvName;
        }

        @NotNull
        public final View getViewRing() {
            return this.viewRing;
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public C21514VH onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_bill_category, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new C21514VH(viewInflate);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull C21514VH holder, int position, @Nullable AccountCategory.CategoryItem item) {
        int i;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (item == null) {
            return;
        }
        if (item.getIcon().length() > 0) {
            Glide.with(holder.getIvIcon().getContext()).load(item.getIcon()).into(holder.getIvIcon());
        }
        holder.getTvName().setText(item.getCategoryName());
        boolean z = position == this.selectedPosition;
        holder.getViewRing().setVisibility(z ? 0 : 8);
        if (z) {
            if (Intrinsics.areEqual(this.categoryType, BillItem.TYPE_EXPENSE)) {
                i = R$drawable.bg_category_selected;
            } else {
                i = R$drawable.bg_category_income_selected;
            }
            holder.getViewRing().setBackgroundResource(i);
        }
    }

    @Override // com.chad.library.adapter4.dragswipe.listener.DragAndSwipeDataCallback
    public void dataMove(int fromPosition, int toPosition) {
        if (fromPosition < 0 || fromPosition >= getItems().size() || toPosition < 0 || toPosition >= getItems().size()) {
            return;
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) getItems());
        mutableList.add(toPosition, (AccountCategory.CategoryItem) mutableList.remove(fromPosition));
        setItems(mutableList);
        notifyItemMoved(fromPosition, toPosition);
    }
}
