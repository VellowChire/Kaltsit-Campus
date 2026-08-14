package com.tmall.campus.community.vote;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.vote.bean.VoteDuration;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VoteDurationAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\u001c\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0005H\u0016J\u001c\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0005H\u0016J\u000e\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0004\u0018\u00010\b8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/community/vote/VoteDurationAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/community/vote/VoteDurationAdapter$ViewHolder;", "()V", "currentSelectedPosition", "", "data", "", "", "lastSelectedPosition", "selectedDuration", "getSelectedDuration", "()Ljava/lang/String;", "setSelectedDuration", "(Ljava/lang/String;)V", "getItemCount", "onBindViewHolder", "", "viewHolder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setDuration", "time", "ViewHolder", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nVoteDurationAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoteDurationAdapter.kt\ncom/tmall/campus/community/vote/VoteDurationAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"})
public final class VoteDurationAdapter extends RecyclerView.Adapter<ViewHolder> {
    public int currentSelectedPosition;

    @NotNull
    public final List<String> data = CollectionsKt__CollectionsKt.mutableListOf(Resource.getString(R$string.vote_one_day), Resource.getString(R$string.vote_three_days), Resource.getString(R$string.vote_seven_days), Resource.getString(R$string.vote_two_weeks));
    public int lastSelectedPosition;

    @Nullable
    public String selectedDuration;

    public final void setSelectedDuration(@Nullable String str) {
        this.selectedDuration = str;
    }

    @Nullable
    public final String getSelectedDuration() {
        String str = this.selectedDuration;
        if (str != null) {
            return VoteDuration.INSTANCE.findVoteDuration(str).name();
        }
        return null;
    }

    public final void setDuration(@NotNull String time) {
        Intrinsics.checkNotNullParameter(time, "time");
        VoteDuration voteDurationValueOf = VoteDuration.valueOf(time);
        this.currentSelectedPosition = voteDurationValueOf.ordinal();
        this.lastSelectedPosition = voteDurationValueOf.ordinal();
        notifyDataSetChanged();
    }

    /* JADX INFO: compiled from: VoteDurationAdapter.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/community/vote/VoteDurationAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "position", "", "bind", "(I)V", "Landroid/view/View;", "itemView", "Landroid/view/View;", "getItemView", "()Landroid/view/View;", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "tvTime", "Landroid/widget/TextView;", "<init>", "(Lcom/tmall/campus/community/vote/VoteDurationAdapter;Landroid/view/View;)V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public final class ViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final View itemView;
        public final /* synthetic */ VoteDurationAdapter this$0;
        public final TextView tvTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull VoteDurationAdapter voteDurationAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = voteDurationAdapter;
            this.itemView = itemView;
            this.tvTime = (TextView) itemView.findViewById(R$id.tv_vote_duration);
        }

        public final void bind(final int position) {
            this.tvTime.setText((CharSequence) this.this$0.data.get(position));
            this.tvTime.setSelected(position == this.this$0.currentSelectedPosition);
            VoteDurationAdapter voteDurationAdapter = this.this$0;
            voteDurationAdapter.setSelectedDuration((String) voteDurationAdapter.data.get(this.this$0.currentSelectedPosition));
            TextView tvTime = this.tvTime;
            Intrinsics.checkNotNullExpressionValue(tvTime, "tvTime");
            final VoteDurationAdapter voteDurationAdapter2 = this.this$0;
            ViewExtensionsKt.setOnThrottleClickListener(tvTime, new Function0<Unit>() { // from class: com.tmall.campus.community.vote.VoteDurationAdapter$ViewHolder$bind$1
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
                    voteDurationAdapter2.currentSelectedPosition = position;
                    if (position != voteDurationAdapter2.lastSelectedPosition) {
                        VoteDurationAdapter voteDurationAdapter3 = voteDurationAdapter2;
                        voteDurationAdapter3.notifyItemChanged(voteDurationAdapter3.lastSelectedPosition);
                        voteDurationAdapter2.notifyItemChanged(position);
                    }
                    voteDurationAdapter2.lastSelectedPosition = position;
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_vote_duration, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull ViewHolder viewHolder, int position) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        viewHolder.bind(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }
}
