package com.tmall.campus.course.edit.week;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.course.R$drawable;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WeekRangeAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u0019\u001aB\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u001c\u0010\u000f\u001a\u00020\u00102\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\u001c\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000eH\u0016J\u0010\u0010\u0017\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\fR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/course/edit/week/WeekRangeAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/course/edit/week/WeekRangeAdapter$WeekNumberViewHolder;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "weekRangeNoBeans", "", "Lcom/tmall/campus/course/edit/week/WeekRangeNoBean;", "(Landroid/content/Context;Ljava/util/List;)V", "mInflater", "Landroid/view/LayoutInflater;", "mListener", "Lcom/tmall/campus/course/edit/week/WeekRangeAdapter$OnItemSelectListener;", "getItemCount", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setOnItemSelectListener", "listener", "OnItemSelectListener", "WeekNumberViewHolder", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nWeekRangeAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WeekRangeAdapter.kt\ncom/tmall/campus/course/edit/week/WeekRangeAdapter\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,65:1\n441#2:66\n*S KotlinDebug\n*F\n+ 1 WeekRangeAdapter.kt\ncom/tmall/campus/course/edit/week/WeekRangeAdapter\n*L\n48#1:66\n*E\n"})
public final class WeekRangeAdapter extends RecyclerView.Adapter<WeekNumberViewHolder> {

    @NotNull
    public final LayoutInflater mInflater;

    @Nullable
    public OnItemSelectListener mListener;

    @NotNull
    public List<WeekRangeNoBean> weekRangeNoBeans;

    /* JADX INFO: compiled from: WeekRangeAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/course/edit/week/WeekRangeAdapter$OnItemSelectListener;", "", "onItemSelect", "", "position", "", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnItemSelectListener {
        void onItemSelect(int position);
    }

    public WeekRangeAdapter(@NotNull Context context, @NotNull List<WeekRangeNoBean> weekRangeNoBeans) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(weekRangeNoBeans, "weekRangeNoBeans");
        this.weekRangeNoBeans = weekRangeNoBeans;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.mInflater = layoutInflaterFrom;
    }

    public final void setOnItemSelectListener(@Nullable OnItemSelectListener listener) {
        this.mListener = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public WeekNumberViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = this.mInflater.inflate(R$layout.item_week_number, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new WeekNumberViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull WeekNumberViewHolder holder, final int position) {
        Pair pairM86450to;
        Intrinsics.checkNotNullParameter(holder, "holder");
        WeekRangeNoBean weekRangeNoBean = this.weekRangeNoBeans.get(position);
        holder.getWeekNumber().setText(weekRangeNoBean.isNowWeek() ? "本周" : String.valueOf(weekRangeNoBean.number));
        if (weekRangeNoBean.isSelect()) {
            pairM86450to = TuplesKt.m86450to(Integer.valueOf(R$drawable.bg_week_number_select), -1);
        } else {
            pairM86450to = TuplesKt.m86450to(Integer.valueOf(R$drawable.bg_week_number_unselect), Integer.valueOf(Color.parseColor("#BFBFBF")));
        }
        int iIntValue = ((Number) pairM86450to.component1()).intValue();
        int iIntValue2 = ((Number) pairM86450to.component2()).intValue();
        holder.getWeekNumber().setBackgroundResource(iIntValue);
        holder.getWeekNumber().setTextColor(iIntValue2);
        holder.getWeekNumber().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.edit.week.WeekRangeAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WeekRangeAdapter.onBindViewHolder$lambda$0(this.f$0, position, view);
            }
        });
    }

    public static final void onBindViewHolder$lambda$0(WeekRangeAdapter this$0, int i, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnItemSelectListener onItemSelectListener = this$0.mListener;
        if (onItemSelectListener != null) {
            onItemSelectListener.onItemSelect(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.weekRangeNoBeans.size();
    }

    /* JADX INFO: compiled from: WeekRangeAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/course/edit/week/WeekRangeAdapter$WeekNumberViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/course/edit/week/WeekRangeAdapter;Landroid/view/View;)V", "weekNumber", "Landroid/widget/TextView;", "getWeekNumber", "()Landroid/widget/TextView;", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class WeekNumberViewHolder extends RecyclerView.ViewHolder {
        public final /* synthetic */ WeekRangeAdapter this$0;

        @NotNull
        public final TextView weekNumber;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WeekNumberViewHolder(@NotNull WeekRangeAdapter weekRangeAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = weekRangeAdapter;
            View viewFindViewById = itemView.findViewById(R$id.tv_week_number);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.weekNumber = (TextView) viewFindViewById;
        }

        @NotNull
        public final TextView getWeekNumber() {
            return this.weekNumber;
        }
    }
}
