package com.tmall.campus.course;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseWeekNoAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u001d\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\b\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\fH\u0016J\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\fH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/course/CourseWeekNoAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/course/CourseWeekNoAdapter$WeekViewHolder;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "courseWeekNoBeanList", "", "Lcom/tmall/campus/course/CourseWeekNoBean;", "(Landroid/content/Context;Ljava/util/List;)V", "mInflater", "Landroid/view/LayoutInflater;", "getItemCount", "", "onBindViewHolder", "", "weekViewHolder", "i", "onCreateViewHolder", "viewGroup", "Landroid/view/ViewGroup;", "WeekViewHolder", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCourseWeekNoAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CourseWeekNoAdapter.kt\ncom/tmall/campus/course/CourseWeekNoAdapter\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,38:1\n441#2:39\n441#2:40\n*S KotlinDebug\n*F\n+ 1 CourseWeekNoAdapter.kt\ncom/tmall/campus/course/CourseWeekNoAdapter\n*L\n23#1:39\n24#1:40\n*E\n"})
public final class CourseWeekNoAdapter extends RecyclerView.Adapter<WeekViewHolder> {

    @NotNull
    public final List<CourseWeekNoBean> courseWeekNoBeanList;

    @NotNull
    public final LayoutInflater mInflater;

    public CourseWeekNoAdapter(@Nullable Context context, @NotNull List<CourseWeekNoBean> courseWeekNoBeanList) {
        Intrinsics.checkNotNullParameter(courseWeekNoBeanList, "courseWeekNoBeanList");
        this.courseWeekNoBeanList = courseWeekNoBeanList;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.mInflater = layoutInflaterFrom;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public WeekViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewInflate = this.mInflater.inflate(R$layout.item_week_timeline, viewGroup, false);
        Intrinsics.checkNotNull(viewInflate);
        return new WeekViewHolder(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull WeekViewHolder weekViewHolder, int i) {
        Intrinsics.checkNotNullParameter(weekViewHolder, "weekViewHolder");
        weekViewHolder.getWeekTv().setText(this.courseWeekNoBeanList.get(i).week);
        weekViewHolder.getDateTv().setText(this.courseWeekNoBeanList.get(i).day);
        weekViewHolder.getWeekTv().setTextColor(this.courseWeekNoBeanList.get(i).isChoose ? Color.parseColor("#FFFFFF") : Color.parseColor("#191919"));
        weekViewHolder.getDateTv().setTextColor(this.courseWeekNoBeanList.get(i).isChoose ? Color.parseColor("#FFFFFF") : Color.parseColor("#999999"));
        weekViewHolder.getBgView().setVisibility(this.courseWeekNoBeanList.get(i).isChoose ? 0 : 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.courseWeekNoBeanList.size();
    }

    /* JADX INFO: compiled from: CourseWeekNoAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/course/CourseWeekNoAdapter$WeekViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/widget/TextView;", "weekTv", "Landroid/widget/TextView;", "getWeekTv", "()Landroid/widget/TextView;", "setWeekTv", "(Landroid/widget/TextView;)V", "dateTv", "getDateTv", "setDateTv", "Landroid/view/View;", "bgView", "Landroid/view/View;", "getBgView", "()Landroid/view/View;", "setBgView", "(Landroid/view/View;)V", "itemView", "<init>", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final class WeekViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public View bgView;

        @NotNull
        public TextView dateTv;

        @NotNull
        public TextView weekTv;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WeekViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.tv_week);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.weekTv = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_date);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.dateTv = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.back_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.bgView = viewFindViewById3;
        }

        @NotNull
        public final TextView getWeekTv() {
            return this.weekTv;
        }

        @NotNull
        public final TextView getDateTv() {
            return this.dateTv;
        }

        @NotNull
        public final View getBgView() {
            return this.bgView;
        }
    }
}
