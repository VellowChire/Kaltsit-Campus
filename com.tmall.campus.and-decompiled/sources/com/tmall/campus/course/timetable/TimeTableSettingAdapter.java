package com.tmall.campus.course.timetable;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.timetable.TimeTableSettingAdapter;
import com.tmall.campus.course.timetable.TimeTableSettingItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TimeTableSettingAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 82\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000589:;<B\u000f\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b6\u00107J\u001b\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR0\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R6\u0010(\u001a\u0016\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u0006\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R<\u00100\u001a\u001c\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u0006="}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableSettingAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "Lcom/tmall/campus/course/timetable/TimeTableSettingItem;", "newItems", "", "updateItems", "(Ljava/util/List;)V", "", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemCount", "()I", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "", "items", "Ljava/util/List;", "Lkotlin/Function1;", "Lcom/tmall/campus/course/timetable/TimeTableSettingItem$SettingType;", "onSettingClickListener", "Lkotlin/jvm/functions/Function1;", "getOnSettingClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnSettingClickListener", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function2;", "", "", "onSectionCountChangeListener", "Lkotlin/jvm/functions/Function2;", "getOnSectionCountChangeListener", "()Lkotlin/jvm/functions/Function2;", "setOnSectionCountChangeListener", "(Lkotlin/jvm/functions/Function2;)V", "Lkotlin/Function3;", "Lcom/tmall/campus/course/timetable/CourseTimeTableItem;", "onScheduleClickListener", "Lkotlin/jvm/functions/Function3;", "getOnScheduleClickListener", "()Lkotlin/jvm/functions/Function3;", "setOnScheduleClickListener", "(Lkotlin/jvm/functions/Function3;)V", "<init>", "(Landroid/content/Context;)V", "Companion", "ScheduleViewHolder", "SectionCountViewHolder", "SettingViewHolder", "SpacerViewHolder", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class TimeTableSettingAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    @NotNull
    public final Context context;

    @NotNull
    public final List<TimeTableSettingItem> items;

    @Nullable
    public Function3<? super CourseTimeTableItem, ? super String, ? super Integer, Unit> onScheduleClickListener;

    @Nullable
    public Function2<? super String, ? super Boolean, Unit> onSectionCountChangeListener;

    @Nullable
    public Function1<? super TimeTableSettingItem.SettingType, Unit> onSettingClickListener;

    public TimeTableSettingAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.items = new ArrayList();
    }

    @Nullable
    public final Function1<TimeTableSettingItem.SettingType, Unit> getOnSettingClickListener() {
        return this.onSettingClickListener;
    }

    public final void setOnSettingClickListener(@Nullable Function1<? super TimeTableSettingItem.SettingType, Unit> function1) {
        this.onSettingClickListener = function1;
    }

    @Nullable
    public final Function2<String, Boolean, Unit> getOnSectionCountChangeListener() {
        return this.onSectionCountChangeListener;
    }

    public final void setOnSectionCountChangeListener(@Nullable Function2<? super String, ? super Boolean, Unit> function2) {
        this.onSectionCountChangeListener = function2;
    }

    @Nullable
    public final Function3<CourseTimeTableItem, String, Integer, Unit> getOnScheduleClickListener() {
        return this.onScheduleClickListener;
    }

    public final void setOnScheduleClickListener(@Nullable Function3<? super CourseTimeTableItem, ? super String, ? super Integer, Unit> function3) {
        this.onScheduleClickListener = function3;
    }

    public final void updateItems(@NotNull List<? extends TimeTableSettingItem> newItems) {
        Intrinsics.checkNotNullParameter(newItems, "newItems");
        this.items.clear();
        this.items.addAll(newItems);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        TimeTableSettingItem timeTableSettingItem = this.items.get(position);
        if (timeTableSettingItem instanceof TimeTableSettingItem.SettingItem) {
            return 1;
        }
        if (timeTableSettingItem instanceof TimeTableSettingItem.SectionCountItem) {
            return 2;
        }
        if (timeTableSettingItem instanceof TimeTableSettingItem.ScheduleItem) {
            return 3;
        }
        if (timeTableSettingItem instanceof TimeTableSettingItem.SpacerItem) {
            return 4;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        if (viewType == 1) {
            View viewInflate = layoutInflaterFrom.inflate(R$layout.item_time_table_setting, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new SettingViewHolder(this, viewInflate);
        }
        if (viewType == 2) {
            View viewInflate2 = layoutInflaterFrom.inflate(R$layout.item_section_count, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
            return new SectionCountViewHolder(this, viewInflate2);
        }
        if (viewType == 3) {
            View viewInflate3 = layoutInflaterFrom.inflate(R$layout.item_course_schedule, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate3, "inflate(...)");
            return new ScheduleViewHolder(this, viewInflate3);
        }
        if (viewType == 4) {
            View viewInflate4 = layoutInflaterFrom.inflate(R$layout.item_spacer, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate4, "inflate(...)");
            return new SpacerViewHolder(this, viewInflate4);
        }
        throw new IllegalArgumentException("Unknown view type: " + viewType);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        TimeTableSettingItem timeTableSettingItem = this.items.get(position);
        if (timeTableSettingItem instanceof TimeTableSettingItem.SettingItem) {
            ((SettingViewHolder) holder).bind((TimeTableSettingItem.SettingItem) timeTableSettingItem);
            return;
        }
        if (timeTableSettingItem instanceof TimeTableSettingItem.SectionCountItem) {
            ((SectionCountViewHolder) holder).bind((TimeTableSettingItem.SectionCountItem) timeTableSettingItem);
        } else if (timeTableSettingItem instanceof TimeTableSettingItem.ScheduleItem) {
            ((ScheduleViewHolder) holder).bind((TimeTableSettingItem.ScheduleItem) timeTableSettingItem);
        } else {
            boolean z = timeTableSettingItem instanceof TimeTableSettingItem.SpacerItem;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    /* JADX INFO: compiled from: TimeTableSettingAdapter.kt */
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableSettingAdapter$SettingViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/course/timetable/TimeTableSettingAdapter;Landroid/view/View;)V", "arrowIcon", "Landroid/widget/ImageView;", "titleText", "Landroid/widget/TextView;", "valueText", "bind", "", "item", "Lcom/tmall/campus/course/timetable/TimeTableSettingItem$SettingItem;", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class SettingViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final ImageView arrowIcon;
        public final /* synthetic */ TimeTableSettingAdapter this$0;

        @NotNull
        public final TextView titleText;

        @NotNull
        public final TextView valueText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SettingViewHolder(@NotNull TimeTableSettingAdapter timeTableSettingAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = timeTableSettingAdapter;
            View viewFindViewById = itemView.findViewById(R$id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.titleText = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_value);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.valueText = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.iv_arrow);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.arrowIcon = (ImageView) viewFindViewById3;
        }

        public final void bind(@NotNull final TimeTableSettingItem.SettingItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.titleText.setText(item.getTitle());
            this.valueText.setText(item.getValue());
            View view = this.itemView;
            final TimeTableSettingAdapter timeTableSettingAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.timetable.TimeTableSettingAdapter$SettingViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TimeTableSettingAdapter.SettingViewHolder.bind$lambda$0(timeTableSettingAdapter, item, view2);
                }
            });
        }

        public static final void bind$lambda$0(TimeTableSettingAdapter this$0, TimeTableSettingItem.SettingItem item, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(item, "$item");
            Function1<TimeTableSettingItem.SettingType, Unit> onSettingClickListener = this$0.getOnSettingClickListener();
            if (onSettingClickListener != null) {
                onSettingClickListener.invoke(item.getType());
            }
        }
    }

    /* JADX INFO: compiled from: TimeTableSettingAdapter.kt */
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableSettingAdapter$SectionCountViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/course/timetable/TimeTableSettingAdapter;Landroid/view/View;)V", "countText", "Landroid/widget/TextView;", "iconView", "Landroid/widget/ImageView;", "minusButton", "plusButton", "titleText", "bind", "", "item", "Lcom/tmall/campus/course/timetable/TimeTableSettingItem$SectionCountItem;", "setupCountButtons", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class SectionCountViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final TextView countText;

        @NotNull
        public final ImageView iconView;

        @NotNull
        public final ImageView minusButton;

        @NotNull
        public final ImageView plusButton;
        public final /* synthetic */ TimeTableSettingAdapter this$0;

        @NotNull
        public final TextView titleText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SectionCountViewHolder(@NotNull TimeTableSettingAdapter timeTableSettingAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = timeTableSettingAdapter;
            View viewFindViewById = itemView.findViewById(R$id.iv_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.iconView = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.titleText = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.iv_minus);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.minusButton = (ImageView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.tv_count);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.countText = (TextView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R$id.iv_plus);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.plusButton = (ImageView) viewFindViewById5;
        }

        public final void bind(@NotNull TimeTableSettingItem.SectionCountItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.iconView.setImageResource(item.getIcon());
            this.titleText.setText(item.getTitle());
            this.countText.setText(String.valueOf(item.getCount()));
            setupCountButtons(item);
        }

        public final void setupCountButtons(final TimeTableSettingItem.SectionCountItem item) {
            ImageView imageView = this.minusButton;
            final TimeTableSettingAdapter timeTableSettingAdapter = this.this$0;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.timetable.TimeTableSettingAdapter$SectionCountViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TimeTableSettingAdapter.SectionCountViewHolder.setupCountButtons$lambda$0(timeTableSettingAdapter, item, view);
                }
            });
            ImageView imageView2 = this.plusButton;
            final TimeTableSettingAdapter timeTableSettingAdapter2 = this.this$0;
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.timetable.TimeTableSettingAdapter$SectionCountViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TimeTableSettingAdapter.SectionCountViewHolder.setupCountButtons$lambda$1(timeTableSettingAdapter2, item, view);
                }
            });
        }

        public static final void setupCountButtons$lambda$0(TimeTableSettingAdapter this$0, TimeTableSettingItem.SectionCountItem item, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(item, "$item");
            Function2<String, Boolean, Unit> onSectionCountChangeListener = this$0.getOnSectionCountChangeListener();
            if (onSectionCountChangeListener != null) {
                onSectionCountChangeListener.mo86887invoke(item.getPeriod(), Boolean.FALSE);
            }
        }

        public static final void setupCountButtons$lambda$1(TimeTableSettingAdapter this$0, TimeTableSettingItem.SectionCountItem item, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(item, "$item");
            Function2<String, Boolean, Unit> onSectionCountChangeListener = this$0.getOnSectionCountChangeListener();
            if (onSectionCountChangeListener != null) {
                onSectionCountChangeListener.mo86887invoke(item.getPeriod(), Boolean.TRUE);
            }
        }
    }

    /* JADX INFO: compiled from: TimeTableSettingAdapter.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableSettingAdapter$ScheduleViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/course/timetable/TimeTableSettingAdapter;Landroid/view/View;)V", "sectionName", "Landroid/widget/TextView;", "timeRange", "bind", "", "item", "Lcom/tmall/campus/course/timetable/TimeTableSettingItem$ScheduleItem;", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class ScheduleViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final TextView sectionName;
        public final /* synthetic */ TimeTableSettingAdapter this$0;

        @NotNull
        public final TextView timeRange;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScheduleViewHolder(@NotNull TimeTableSettingAdapter timeTableSettingAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = timeTableSettingAdapter;
            View viewFindViewById = itemView.findViewById(R$id.tv_section_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.sectionName = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_time_range);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.timeRange = (TextView) viewFindViewById2;
        }

        public final void bind(@NotNull final TimeTableSettingItem.ScheduleItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.sectionName.setText(this.this$0.context.getString(R$string.section_number_format, String.valueOf(item.getCourseItem().getSectionNO())));
            this.timeRange.setText(this.this$0.context.getString(R$string.time_range_format, item.getCourseItem().getStartTime(), item.getCourseItem().getEndTime()));
            View view = this.itemView;
            final TimeTableSettingAdapter timeTableSettingAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.timetable.TimeTableSettingAdapter$ScheduleViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TimeTableSettingAdapter.ScheduleViewHolder.bind$lambda$0(timeTableSettingAdapter, item, view2);
                }
            });
        }

        public static final void bind$lambda$0(TimeTableSettingAdapter this$0, TimeTableSettingItem.ScheduleItem item, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(item, "$item");
            Function3<CourseTimeTableItem, String, Integer, Unit> onScheduleClickListener = this$0.getOnScheduleClickListener();
            if (onScheduleClickListener != null) {
                onScheduleClickListener.invoke(item.getCourseItem(), item.getPeriod(), Integer.valueOf(item.getPosition()));
            }
        }
    }

    /* JADX INFO: compiled from: TimeTableSettingAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableSettingAdapter$SpacerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/course/timetable/TimeTableSettingAdapter;Landroid/view/View;)V", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class SpacerViewHolder extends RecyclerView.ViewHolder {
        public final /* synthetic */ TimeTableSettingAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SpacerViewHolder(@NotNull TimeTableSettingAdapter timeTableSettingAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = timeTableSettingAdapter;
        }
    }
}
