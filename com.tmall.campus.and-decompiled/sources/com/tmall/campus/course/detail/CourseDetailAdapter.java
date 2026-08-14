package com.tmall.campus.course.detail;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.anythink.core.common.p119f.C4576a;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.base.utils.CourseUtils;
import com.tmall.campus.course.home.CourseInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseDetailAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B+\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u000bH\u0017J\u0018\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000bH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/course/detail/CourseDetailAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/course/detail/CourseDetailAdapter$CourseDetailViewHolder;", "courseList", "", "Lcom/tmall/campus/course/home/CourseInfo;", "onEditClick", "Lkotlin/Function1;", "", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "getItemCount", "", "getWeekStr", "", C4576a.a.f11999k, "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "CourseDetailViewHolder", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CourseDetailAdapter extends RecyclerView.Adapter<CourseDetailViewHolder> {

    @NotNull
    public final List<CourseInfo> courseList;

    @Nullable
    public final Function1<CourseInfo, Unit> onEditClick;

    /* JADX WARN: Multi-variable type inference failed */
    public CourseDetailAdapter(@NotNull List<CourseInfo> courseList, @Nullable Function1<? super CourseInfo, Unit> function1) {
        Intrinsics.checkNotNullParameter(courseList, "courseList");
        this.courseList = courseList;
        this.onEditClick = function1;
    }

    /* JADX INFO: compiled from: CourseDetailAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0016\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/course/detail/CourseDetailAdapter$CourseDetailViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "divider", "getDivider", "()Landroid/view/View;", "editBtn", "Landroid/widget/Button;", "getEditBtn", "()Landroid/widget/Button;", "locationTv", "Landroid/widget/TextView;", "getLocationTv", "()Landroid/widget/TextView;", "teacherTv", "getTeacherTv", "titleTv", "getTitleTv", "weekRangeTv", "getWeekRangeTv", "weekTimeTv", "getWeekTimeTv", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class CourseDetailViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final View divider;

        @NotNull
        public final Button editBtn;

        @NotNull
        public final TextView locationTv;

        @NotNull
        public final TextView teacherTv;

        @NotNull
        public final TextView titleTv;

        @NotNull
        public final TextView weekRangeTv;

        @NotNull
        public final TextView weekTimeTv;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CourseDetailViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.titleTv = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.week_range_tv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.weekRangeTv = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.week_time_tv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.weekTimeTv = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.location_tv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.locationTv = (TextView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R$id.teacher_tv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.teacherTv = (TextView) viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(R$id.btn_edit);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.editBtn = (Button) viewFindViewById6;
            View viewFindViewById7 = itemView.findViewById(R$id.divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.divider = viewFindViewById7;
        }

        @NotNull
        public final TextView getTitleTv() {
            return this.titleTv;
        }

        @NotNull
        public final TextView getWeekRangeTv() {
            return this.weekRangeTv;
        }

        @NotNull
        public final TextView getWeekTimeTv() {
            return this.weekTimeTv;
        }

        @NotNull
        public final TextView getLocationTv() {
            return this.locationTv;
        }

        @NotNull
        public final TextView getTeacherTv() {
            return this.teacherTv;
        }

        @NotNull
        public final Button getEditBtn() {
            return this.editBtn;
        }

        @NotNull
        public final View getDivider() {
            return this.divider;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public CourseDetailViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_course_preview, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new CourseDetailViewHolder(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"SetTextI18n"})
    public void onBindViewHolder(@NotNull CourseDetailViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final CourseInfo courseInfo = this.courseList.get(position);
        holder.getTitleTv().setText(courseInfo.getName());
        holder.getWeekRangeTv().setText(String.valueOf(CourseUtils.getWeeks(courseInfo.getWeeks())));
        holder.getWeekTimeTv().setText(getWeekStr(courseInfo.getDayOfWeek()) + " | 第" + courseInfo.getSectionStart() + '-' + courseInfo.getSectionEnd() + (char) 33410);
        TextView locationTv = holder.getLocationTv();
        StringBuilder sb = new StringBuilder();
        sb.append("教室: ");
        sb.append(courseInfo.getClassroom());
        locationTv.setText(sb.toString());
        holder.getTeacherTv().setText("老师: " + courseInfo.getTeacher());
        if (this.onEditClick == null) {
            holder.getEditBtn().setVisibility(8);
        } else {
            holder.getEditBtn().setVisibility(0);
            holder.getEditBtn().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.detail.CourseDetailAdapter$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CourseDetailAdapter.onBindViewHolder$lambda$1(this.f$0, courseInfo, view);
                }
            });
        }
        holder.getDivider().setVisibility(position == this.courseList.size() + (-1) ? 8 : 0);
    }

    public static final void onBindViewHolder$lambda$1(CourseDetailAdapter this$0, CourseInfo courseInfo, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(courseInfo, "$courseInfo");
        this$0.onEditClick.invoke(courseInfo);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.courseList.size();
    }

    public final String getWeekStr(int day) {
        switch (day) {
            case 1:
                return "星期一";
            case 2:
                return "星期二";
            case 3:
                return "星期三";
            case 4:
                return "星期四";
            case 5:
                return "星期五";
            case 6:
                return "星期六";
            default:
                return "星期日";
        }
    }
}
