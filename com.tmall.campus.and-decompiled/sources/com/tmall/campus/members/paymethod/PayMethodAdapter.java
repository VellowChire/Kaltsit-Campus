package com.tmall.campus.members.paymethod;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tmall.campus.members.paymethod.PayMethodItemView;
import com.tmall.campus.p1499ui.base.BaseRecyclerAdapter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PayMethodAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u001f\u0010 J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R0\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/members/paymethod/PayMethodAdapter;", "Lcom/tmall/campus/ui/base/BaseRecyclerAdapter;", "Lcom/tmall/campus/members/paymethod/PayMethodInfo;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "parent", "", "viewType", "Landroid/view/View;", "getItemView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;I)Landroid/view/View;", "itemView", "item", "position", "", "bindData", "(Landroid/view/View;Lcom/tmall/campus/members/paymethod/PayMethodInfo;II)V", "Lcom/tmall/campus/members/paymethod/OnPayMethodChangeListener;", "listener", "setOnCheckChangeListener", "(Lcom/tmall/campus/members/paymethod/OnPayMethodChangeListener;)V", "payMethodChangeListener", "Lcom/tmall/campus/members/paymethod/OnPayMethodChangeListener;", "Lkotlin/Function1;", "emptyGuideClickListener", "Lkotlin/jvm/functions/Function1;", "getEmptyGuideClickListener", "()Lkotlin/jvm/functions/Function1;", "setEmptyGuideClickListener", "(Lkotlin/jvm/functions/Function1;)V", "<init>", "()V", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class PayMethodAdapter extends BaseRecyclerAdapter<PayMethodInfo> {

    @Nullable
    public Function1<? super PayMethodInfo, Unit> emptyGuideClickListener;

    @Nullable
    public OnPayMethodChangeListener payMethodChangeListener;

    public final void setEmptyGuideClickListener(@Nullable Function1<? super PayMethodInfo, Unit> function1) {
        this.emptyGuideClickListener = function1;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter
    @NotNull
    public View getItemView(@NotNull LayoutInflater inflater, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new PayMethodItemView(context);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter
    public void bindData(@NotNull View itemView, @NotNull PayMethodInfo item, int viewType, int position) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(item, "item");
        PayMethodItemView payMethodItemView = (PayMethodItemView) itemView;
        payMethodItemView.refresh(item);
        payMethodItemView.setOnItemClickListener(new PayMethodItemView.OnItemClickListener() { // from class: com.tmall.campus.members.paymethod.PayMethodAdapter.bindData.1
            @Override // com.tmall.campus.members.paymethod.PayMethodItemView.OnItemClickListener
            public void onItemClick(@NotNull PayMethodInfo payMethodInfo) {
                Intrinsics.checkNotNullParameter(payMethodInfo, "payMethodInfo");
                OnPayMethodChangeListener onPayMethodChangeListener = PayMethodAdapter.this.payMethodChangeListener;
                if (onPayMethodChangeListener != null) {
                    onPayMethodChangeListener.onPayMethodChange(payMethodInfo);
                }
            }
        });
        payMethodItemView.setEmptyGuideClickListener(this.emptyGuideClickListener);
    }

    public final void setOnCheckChangeListener(@Nullable OnPayMethodChangeListener listener) {
        this.payMethodChangeListener = listener;
    }
}
