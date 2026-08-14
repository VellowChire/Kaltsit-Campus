package com.tmall.campus.ainote;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GroupFilterAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0001%B\u0007¢\u0006\u0004\b#\u0010$J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0013\u001a\u00020\u00062\n\u0010\u0010\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019RT\u0010\u001d\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006&"}, m86443d2 = {"Lcom/tmall/campus/ainote/GroupFilterAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "", "Lcom/tmall/campus/ainote/GroupFilterAdapter$TagHolder;", "", "index", "", "setSelectedIndex", "(I)V", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/content/Context;Landroid/view/ViewGroup;I)Lcom/tmall/campus/ainote/GroupFilterAdapter$TagHolder;", "holder", "position", "item", "onBindViewHolder", "(Lcom/tmall/campus/ainote/GroupFilterAdapter$TagHolder;ILjava/lang/String;)V", "<set-?>", "selectedIndex", "I", "getSelectedIndex", "()I", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "onSelectChanged", "Lkotlin/jvm/functions/Function2;", "getOnSelectChanged", "()Lkotlin/jvm/functions/Function2;", "setOnSelectChanged", "(Lkotlin/jvm/functions/Function2;)V", "<init>", "()V", "TagHolder", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nGroupFilterAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupFilterAdapter.kt\ncom/tmall/campus/ainote/GroupFilterAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1#2:54\n*E\n"})
public final class GroupFilterAdapter extends BaseQuickAdapter<String, TagHolder> {

    @Nullable
    public Function2<? super Integer, ? super String, Unit> onSelectChanged;
    public int selectedIndex;

    public GroupFilterAdapter() {
        super(null, 1, null);
    }

    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    @Nullable
    public final Function2<Integer, String, Unit> getOnSelectChanged() {
        return this.onSelectChanged;
    }

    public final void setSelectedIndex(int index) {
        if (index == this.selectedIndex || index < 0 || index >= getItemCount()) {
            return;
        }
        int i = this.selectedIndex;
        this.selectedIndex = index;
        notifyItemChanged(i);
        notifyItemChanged(index);
    }

    /* JADX INFO: compiled from: GroupFilterAdapter.kt */
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/ainote/GroupFilterAdapter$TagHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/ainote/GroupFilterAdapter;Landroid/view/View;)V", "tvTag", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "bind", "", "item", "", "position", "", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class TagHolder extends RecyclerView.ViewHolder {
        public final /* synthetic */ GroupFilterAdapter this$0;
        public final TextView tvTag;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TagHolder(@NotNull GroupFilterAdapter groupFilterAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = groupFilterAdapter;
            this.tvTag = (TextView) itemView.findViewById(R$id.tv_tag);
        }

        public final void bind(@NotNull final String item, final int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.tvTag.setText(item);
            this.tvTag.setSelected(position == this.this$0.getSelectedIndex());
            TextView tvTag = this.tvTag;
            Intrinsics.checkNotNullExpressionValue(tvTag, "tvTag");
            final GroupFilterAdapter groupFilterAdapter = this.this$0;
            ViewExtensionsKt.setOnThrottleClickListener(tvTag, new Function0<Unit>() { // from class: com.tmall.campus.ainote.GroupFilterAdapter$TagHolder$bind$1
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
                    if (position == groupFilterAdapter.getSelectedIndex()) {
                        return;
                    }
                    int selectedIndex = groupFilterAdapter.getSelectedIndex();
                    groupFilterAdapter.selectedIndex = position;
                    groupFilterAdapter.notifyItemChanged(selectedIndex);
                    groupFilterAdapter.notifyItemChanged(position);
                    Function2<Integer, String, Unit> onSelectChanged = groupFilterAdapter.getOnSelectChanged();
                    if (onSelectChanged != null) {
                        onSelectChanged.mo86887invoke(Integer.valueOf(position), item);
                    }
                }
            });
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public TagHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_course_filter, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new TagHolder(this, viewInflate);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull TagHolder holder, int position, @Nullable String item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (item != null) {
            holder.bind(item, position);
        }
    }
}
