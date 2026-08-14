package com.tmall.campus.course.timetable;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.course.R$color;
import com.tmall.campus.course.R$drawable;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.timetable.TimeTableAdapter;
import com.tmall.campus.p1499ui.util.Resource;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TimeTableAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001'B\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b%\u0010&J\u001b\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0011\u001a\u00020\u00062\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR6\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R6\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!¨\u0006("}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/course/timetable/TimeTableAdapter$TimeTableViewHolder;", "", "Lcom/tmall/campus/course/timetable/TimeTableInfo;", "newList", "", "updateTimeTableList", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/tmall/campus/course/timetable/TimeTableAdapter$TimeTableViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/tmall/campus/course/timetable/TimeTableAdapter$TimeTableViewHolder;I)V", "getItemCount", "()I", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "", "timeTableList", "Ljava/util/List;", "Lkotlin/Function2;", "onItemClickListener", "Lkotlin/jvm/functions/Function2;", "getOnItemClickListener", "()Lkotlin/jvm/functions/Function2;", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function2;)V", "onUseClickListener", "getOnUseClickListener", "setOnUseClickListener", "<init>", "(Landroid/content/Context;)V", "TimeTableViewHolder", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class TimeTableAdapter extends RecyclerView.Adapter<TimeTableViewHolder> {

    @NotNull
    public final Context context;

    @Nullable
    public Function2<? super TimeTableInfo, ? super Integer, Unit> onItemClickListener;

    @Nullable
    public Function2<? super TimeTableInfo, ? super Integer, Unit> onUseClickListener;

    @NotNull
    public final List<TimeTableInfo> timeTableList;

    public TimeTableAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.timeTableList = new ArrayList();
    }

    @Nullable
    public final Function2<TimeTableInfo, Integer, Unit> getOnItemClickListener() {
        return this.onItemClickListener;
    }

    public final void setOnItemClickListener(@Nullable Function2<? super TimeTableInfo, ? super Integer, Unit> function2) {
        this.onItemClickListener = function2;
    }

    @Nullable
    public final Function2<TimeTableInfo, Integer, Unit> getOnUseClickListener() {
        return this.onUseClickListener;
    }

    public final void updateTimeTableList(@NotNull List<TimeTableInfo> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        this.timeTableList.clear();
        this.timeTableList.addAll(newList);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public TimeTableViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(this.context).inflate(R$layout.item_time_table, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new TimeTableViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull TimeTableViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.timeTableList.get(position), position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.timeTableList.size();
    }

    /* JADX INFO: compiled from: TimeTableAdapter.kt */
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0018\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableAdapter$TimeTableViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/course/timetable/TimeTableAdapter;Landroid/view/View;)V", "createTime", "Landroid/widget/TextView;", "editHint", "timeTableName", "useButton", "bind", "", "timeTable", "Lcom/tmall/campus/course/timetable/TimeTableInfo;", "position", "", "setupItemClick", "setupUseButton", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class TimeTableViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final TextView createTime;

        @NotNull
        public final TextView editHint;
        public final /* synthetic */ TimeTableAdapter this$0;

        @NotNull
        public final TextView timeTableName;

        @NotNull
        public final TextView useButton;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TimeTableViewHolder(@NotNull TimeTableAdapter timeTableAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = timeTableAdapter;
            View viewFindViewById = itemView.findViewById(R$id.tv_time_table_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.timeTableName = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_create_time);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.createTime = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.tv_edit_hint);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.editHint = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.tv_use_button);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.useButton = (TextView) viewFindViewById4;
        }

        public final void bind(@NotNull TimeTableInfo timeTable, int position) {
            Intrinsics.checkNotNullParameter(timeTable, "timeTable");
            this.timeTableName.setText(timeTable.getName());
            this.createTime.setText(Resource.getString(R$string.created_at_format, timeTable.getFormattedCreateTime()));
            this.editHint.setText(Resource.getString(R$string.click_to_edit));
            setupUseButton(timeTable, position);
            setupItemClick(timeTable, position);
        }

        public final void setupUseButton(final TimeTableInfo timeTable, final int position) {
            TextView textView = this.useButton;
            final TimeTableAdapter timeTableAdapter = this.this$0;
            if (timeTable.isUsing()) {
                textView.setText(Resource.getString(R$string.using_status));
                textView.setBackgroundResource(R$drawable.bg_button_stroke_white);
                textView.setTextColor(textView.getContext().getColor(R$color.color_999999));
                textView.setEnabled(false);
                textView.setOnClickListener(null);
                return;
            }
            textView.setText(Resource.getString(R$string.use_button));
            textView.setBackgroundResource(R$drawable.bg_use_time_table_button);
            textView.setTextColor(textView.getContext().getColor(R$color.white));
            textView.setEnabled(true);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.timetable.TimeTableAdapter$TimeTableViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TimeTableAdapter.TimeTableViewHolder.setupUseButton$lambda$1$lambda$0(timeTableAdapter, timeTable, position, view);
                }
            });
        }

        public static final void setupUseButton$lambda$1$lambda$0(TimeTableAdapter this$0, TimeTableInfo timeTable, int i, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(timeTable, "$timeTable");
            Function2<TimeTableInfo, Integer, Unit> onUseClickListener = this$0.getOnUseClickListener();
            if (onUseClickListener != null) {
                onUseClickListener.mo86887invoke(timeTable, Integer.valueOf(i));
            }
        }

        public final void setupItemClick(final TimeTableInfo timeTable, final int position) {
            View view = this.itemView;
            final TimeTableAdapter timeTableAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.timetable.TimeTableAdapter$TimeTableViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TimeTableAdapter.TimeTableViewHolder.setupItemClick$lambda$2(timeTableAdapter, timeTable, position, view2);
                }
            });
        }

        public static final void setupItemClick$lambda$2(TimeTableAdapter this$0, TimeTableInfo timeTable, int i, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(timeTable, "$timeTable");
            Function2<TimeTableInfo, Integer, Unit> onItemClickListener = this$0.getOnItemClickListener();
            if (onItemClickListener != null) {
                onItemClickListener.mo86887invoke(timeTable, Integer.valueOf(i));
            }
        }
    }
}
