package com.tmall.campus.assistant.session.history.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.assistant.R$id;
import com.tmall.campus.assistant.R$layout;
import com.tmall.campus.assistant.session.history.bean.HistoryItem;
import com.tmall.campus.assistant.session.history.bean.HistoryListItem;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HistoryAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u0000 +2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003+,-B\u0007¢\u0006\u0004\b)\u0010*J\u001b\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0010\u001a\u00020\u00062\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060\u000e¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020!2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b$\u0010#R$\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R*\u0010'\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006."}, m86443d2 = {"Lcom/tmall/campus/assistant/session/history/adapter/HistoryAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/assistant/session/history/bean/HistoryListItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "newData", "", "setData", "(Ljava/util/List;)V", "Lkotlin/Function1;", "Lcom/tmall/campus/assistant/session/history/bean/HistoryItem;", "listener", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function2;", "", "setOnDeleteClickListener", "(Lkotlin/jvm/functions/Function2;)V", "position", "list", "getItemViewType", "(ILjava/util/List;)I", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/content/Context;Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "item", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILcom/tmall/campus/assistant/session/history/bean/HistoryListItem;)V", "", "isGroupTop", "(I)Z", "isGroupBottom", "onItemClickListener", "Lkotlin/jvm/functions/Function1;", "onDeleteClickListener", "Lkotlin/jvm/functions/Function2;", "<init>", "()V", "Companion", "HeaderViewHolder", "ItemViewHolder", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class HistoryAdapter extends BaseQuickAdapter<HistoryListItem, RecyclerView.ViewHolder> {

    @Nullable
    public Function2<? super HistoryItem, ? super Integer, Unit> onDeleteClickListener;

    @Nullable
    public Function1<? super HistoryItem, Unit> onItemClickListener;

    public HistoryAdapter() {
        super(null, 1, null);
    }

    public final void setData(@NotNull List<? extends HistoryListItem> newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        submitList(newData);
    }

    public final void setOnItemClickListener(@NotNull Function1<? super HistoryItem, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onItemClickListener = listener;
    }

    public final void setOnDeleteClickListener(@NotNull Function2<? super HistoryItem, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onDeleteClickListener = listener;
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public int getItemViewType(int position, @NotNull List<? extends HistoryListItem> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        HistoryListItem item = getItem(position);
        if (item instanceof HistoryListItem.Header) {
            return 0;
        }
        boolean z = item instanceof HistoryListItem.Item;
        return 1;
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_session_history_time, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new HeaderViewHolder(this, viewInflate);
        }
        if (viewType == 1) {
            View viewInflate2 = LayoutInflater.from(context).inflate(R$layout.item_session_history, parent, false);
            Intrinsics.checkNotNull(viewInflate2);
            return new ItemViewHolder(this, viewInflate2);
        }
        throw new IllegalArgumentException("Unknown view type: " + viewType);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position, @Nullable HistoryListItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (item == null) {
            return;
        }
        if (holder instanceof HeaderViewHolder) {
            ((HeaderViewHolder) holder).bind(((HistoryListItem.Header) item).getTitle());
        } else if (holder instanceof ItemViewHolder) {
            ((ItemViewHolder) holder).bind(((HistoryListItem.Item) item).getHistoryItem(), position);
        }
    }

    /* JADX INFO: compiled from: HistoryAdapter.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/assistant/session/history/adapter/HistoryAdapter$HeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/assistant/session/history/adapter/HistoryAdapter;Landroid/view/View;)V", "tvHeaderTitle", "Landroid/widget/TextView;", "bind", "", "title", "", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class HeaderViewHolder extends RecyclerView.ViewHolder {
        public final /* synthetic */ HistoryAdapter this$0;

        @NotNull
        public final TextView tvHeaderTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeaderViewHolder(@NotNull HistoryAdapter historyAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = historyAdapter;
            View viewFindViewById = itemView.findViewById(R$id.tv_header_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.tvHeaderTitle = (TextView) viewFindViewById;
        }

        public final void bind(@NotNull String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.tvHeaderTitle.setText(title);
        }
    }

    /* JADX INFO: compiled from: HistoryAdapter.kt */
    @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/assistant/session/history/adapter/HistoryAdapter$ItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/assistant/session/history/adapter/HistoryAdapter;Landroid/view/View;)V", "llContent", "Landroid/widget/LinearLayout;", "tvDelete", "Landroid/widget/TextView;", "tvTime", "tvTitle", "bind", "", "historyItem", "Lcom/tmall/campus/assistant/session/history/bean/HistoryItem;", "position", "", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nHistoryAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HistoryAdapter.kt\ncom/tmall/campus/assistant/session/history/adapter/HistoryAdapter$ItemViewHolder\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,136:1\n441#2:137\n*S KotlinDebug\n*F\n+ 1 HistoryAdapter.kt\ncom/tmall/campus/assistant/session/history/adapter/HistoryAdapter$ItemViewHolder\n*L\n115#1:137\n*E\n"})
    public final class ItemViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final LinearLayout llContent;
        public final /* synthetic */ HistoryAdapter this$0;

        @NotNull
        public final TextView tvDelete;

        @NotNull
        public final TextView tvTime;

        @NotNull
        public final TextView tvTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(@NotNull HistoryAdapter historyAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = historyAdapter;
            View viewFindViewById = itemView.findViewById(R$id.ll_content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.llContent = (LinearLayout) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvTitle = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.tv_time);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tvTime = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.tv_delete);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.tvDelete = (TextView) viewFindViewById4;
        }

        public final void bind(@NotNull final HistoryItem historyItem, final int position) {
            Intrinsics.checkNotNullParameter(historyItem, "historyItem");
            this.tvTitle.setText(historyItem.getTitle());
            this.tvTime.setText(historyItem.getTime());
            if (!this.this$0.isGroupTop(position) || !this.this$0.isGroupBottom(position)) {
                if (!this.this$0.isGroupTop(position)) {
                    if (this.this$0.isGroupBottom(position)) {
                        this.itemView.setBackgroundResource(R$drawable.bg_white_bottom_8);
                        this.tvDelete.setBackgroundResource(com.tmall.campus.assistant.R$drawable.bg_red_r_b_8);
                    } else {
                        this.itemView.setBackgroundColor(-1);
                        this.tvDelete.setBackgroundColor(Color.parseColor("#FF2842"));
                    }
                } else {
                    this.itemView.setBackgroundResource(R$drawable.bg_white_top_8);
                    this.tvDelete.setBackgroundResource(com.tmall.campus.assistant.R$drawable.bg_red_r_t_8);
                }
            } else {
                this.itemView.setBackgroundResource(R$drawable.bg_white_8);
                this.tvDelete.setBackgroundResource(com.tmall.campus.assistant.R$drawable.bg_red_r_8);
            }
            LinearLayout linearLayout = this.llContent;
            final HistoryAdapter historyAdapter = this.this$0;
            ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.assistant.session.history.adapter.HistoryAdapter$ItemViewHolder$bind$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Function1 function1 = historyAdapter.onItemClickListener;
                    if (function1 != null) {
                        function1.invoke(historyItem);
                    }
                }
            });
            TextView textView = this.tvDelete;
            final HistoryAdapter historyAdapter2 = this.this$0;
            ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.assistant.session.history.adapter.HistoryAdapter$ItemViewHolder$bind$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Function2 function2 = historyAdapter2.onDeleteClickListener;
                    if (function2 != null) {
                        function2.mo86887invoke(historyItem, Integer.valueOf(position));
                    }
                }
            });
        }
    }

    public final boolean isGroupTop(int position) {
        return getItem(position - 1) instanceof HistoryListItem.Header;
    }

    public final boolean isGroupBottom(int position) {
        HistoryListItem item = getItem(position + 1);
        return item == null || (item instanceof HistoryListItem.Header);
    }
}
