package com.tmall.campus.bill.dialog;

import android.content.Context;
import android.graphics.Outline;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.anythink.core.common.p119f.C4576a;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.widget.viewpager.tab.DXTabItemWidgetNode;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.bill.R$drawable;
import com.tmall.campus.bill.R$id;
import com.tmall.campus.bill.R$layout;
import com.tmall.campus.bill.R$string;
import com.tmall.campus.bill.dialog.MonthPickerDialog;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.base.BaseBottomDialog;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MonthPickerDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000  2\u00020\u0001:\u0004 !\"#B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0002J\u0010\u0010\u0018\u001a\u00020\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u0016\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006J\u0018\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002R\u0012\u0010\u0003\u001a\u00060\u0004R\u00020\u0000X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006$"}, m86443d2 = {"Lcom/tmall/campus/bill/dialog/MonthPickerDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "()V", "adapter", "Lcom/tmall/campus/bill/dialog/MonthPickerDialog$MonthAdapter;", "displayYear", "", "listener", "Lcom/tmall/campus/bill/dialog/MonthPickerDialog$OnMonthSelectedListener;", "nowMonth", "nowYear", "selectedMonth", "selectedYear", "tvYear", "Landroid/widget/TextView;", "canCancelableInSide", "", "getDialogLayoutId", WeexContainerFragment.KEY_INIT_DATA, "", "initView", "view", "Landroid/view/View;", "refreshMonths", "setOnMonthSelectedListener", "setSelectedDate", "year", C4576a.a.f11998j, "updateYearArrows", "ivPrev", "Landroid/widget/ImageView;", "ivNext", "Companion", "MonthAdapter", "MonthItem", "OnMonthSelectedListener", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nMonthPickerDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MonthPickerDialog.kt\ncom/tmall/campus/bill/dialog/MonthPickerDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,171:1\n1549#2:172\n1620#2,3:173\n*S KotlinDebug\n*F\n+ 1 MonthPickerDialog.kt\ncom/tmall/campus/bill/dialog/MonthPickerDialog\n*L\n104#1:172\n104#1:173,3\n*E\n"})
public final class MonthPickerDialog extends BaseBottomDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public MonthAdapter adapter;
    public int displayYear;

    @Nullable
    public OnMonthSelectedListener listener;
    public final int nowMonth;
    public final int nowYear;
    public int selectedMonth;
    public int selectedYear;
    public TextView tvYear;

    /* JADX INFO: compiled from: MonthPickerDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/bill/dialog/MonthPickerDialog$OnMonthSelectedListener;", "", "onMonthSelected", "", "year", "", C4576a.a.f11998j, "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnMonthSelectedListener {
        void onMonthSelected(int year, int month);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public boolean canCancelableInSide() {
        return false;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
    }

    public MonthPickerDialog() {
        int i = Calendar.getInstance().get(1);
        this.nowYear = i;
        int i2 = Calendar.getInstance().get(2) + 1;
        this.nowMonth = i2;
        this.displayYear = i;
        this.selectedYear = i;
        this.selectedMonth = i2;
    }

    public final void setOnMonthSelectedListener(@Nullable OnMonthSelectedListener listener) {
        this.listener = listener;
    }

    public final void setSelectedDate(int year, int month) {
        this.selectedYear = year;
        this.selectedMonth = month;
        this.displayYear = year;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_month_picker;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        final float dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.dp_16);
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.tmall.campus.bill.dialog.MonthPickerDialog.initView.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(@NotNull View v, @NotNull Outline outline) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(outline, "outline");
                int width = v.getWidth();
                int height = v.getHeight();
                float f = dimensionPixelSize;
                outline.setRoundRect(0, 0, width, height + ((int) f), f);
            }
        });
        view.setClipToOutline(true);
        View viewFindViewById = view.findViewById(R$id.tv_year);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvYear = (TextView) viewFindViewById;
        ImageView imageView = (ImageView) view.findViewById(R$id.iv_close);
        final ImageView imageView2 = (ImageView) view.findViewById(R$id.iv_year_prev);
        final ImageView imageView3 = (ImageView) view.findViewById(R$id.iv_year_next);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.rv_months);
        TextView textView = this.tvYear;
        MonthAdapter monthAdapter = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvYear");
            textView = null;
        }
        textView.setText(String.valueOf(this.displayYear));
        this.adapter = new MonthAdapter();
        recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 4));
        MonthAdapter monthAdapter2 = this.adapter;
        if (monthAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            monthAdapter = monthAdapter2;
        }
        recyclerView.setAdapter(monthAdapter);
        refreshMonths();
        Intrinsics.checkNotNull(imageView2);
        Intrinsics.checkNotNull(imageView3);
        updateYearArrows(imageView2, imageView3);
        Intrinsics.checkNotNull(imageView);
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.bill.dialog.MonthPickerDialog.initView.2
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
                MonthPickerDialog.this.dismiss();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(imageView2, new Function0<Unit>() { // from class: com.tmall.campus.bill.dialog.MonthPickerDialog.initView.3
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
                if (MonthPickerDialog.this.displayYear > 2025) {
                    MonthPickerDialog monthPickerDialog = MonthPickerDialog.this;
                    monthPickerDialog.displayYear--;
                    TextView textView2 = MonthPickerDialog.this.tvYear;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvYear");
                        textView2 = null;
                    }
                    textView2.setText(String.valueOf(MonthPickerDialog.this.displayYear));
                    MonthPickerDialog.this.refreshMonths();
                    MonthPickerDialog monthPickerDialog2 = MonthPickerDialog.this;
                    ImageView ivPrev = imageView2;
                    Intrinsics.checkNotNullExpressionValue(ivPrev, "$ivPrev");
                    ImageView ivNext = imageView3;
                    Intrinsics.checkNotNullExpressionValue(ivNext, "$ivNext");
                    monthPickerDialog2.updateYearArrows(ivPrev, ivNext);
                }
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(imageView3, new Function0<Unit>() { // from class: com.tmall.campus.bill.dialog.MonthPickerDialog.initView.4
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
                if (MonthPickerDialog.this.displayYear < MonthPickerDialog.this.nowYear) {
                    MonthPickerDialog.this.displayYear++;
                    TextView textView2 = MonthPickerDialog.this.tvYear;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvYear");
                        textView2 = null;
                    }
                    textView2.setText(String.valueOf(MonthPickerDialog.this.displayYear));
                    MonthPickerDialog.this.refreshMonths();
                    MonthPickerDialog monthPickerDialog = MonthPickerDialog.this;
                    ImageView ivPrev = imageView2;
                    Intrinsics.checkNotNullExpressionValue(ivPrev, "$ivPrev");
                    ImageView ivNext = imageView3;
                    Intrinsics.checkNotNullExpressionValue(ivNext, "$ivNext");
                    monthPickerDialog.updateYearArrows(ivPrev, ivNext);
                }
            }
        });
    }

    public final void updateYearArrows(ImageView ivPrev, ImageView ivNext) {
        ivPrev.setImageResource(this.displayYear <= 2025 ? R$drawable.ic_bill_month_prev_dis : R$drawable.ic_bill_month_prev);
        ivNext.setImageResource(this.displayYear >= this.nowYear ? R$drawable.ic_bill_month_next_dis : R$drawable.ic_bill_month_next);
    }

    public final void refreshMonths() {
        IntRange intRange = new IntRange(1, 12);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            int i = this.displayYear;
            boolean z = false;
            boolean z2 = i > 2025 || (i == 2025 && iNextInt >= 1);
            int i2 = this.nowYear;
            boolean z3 = z2 && (i < i2 || (i == i2 && iNextInt <= this.nowMonth));
            if (i == this.selectedYear && iNextInt == this.selectedMonth && z3) {
                z = true;
            }
            arrayList.add(new MonthItem(iNextInt, z, z3));
        }
        MonthAdapter monthAdapter = this.adapter;
        if (monthAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            monthAdapter = null;
        }
        monthAdapter.submitList(arrayList);
    }

    /* JADX INFO: compiled from: MonthPickerDialog.kt */
    @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0014J \u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0014¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/bill/dialog/MonthPickerDialog$MonthAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/bill/dialog/MonthPickerDialog$MonthItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "(Lcom/tmall/campus/bill/dialog/MonthPickerDialog;)V", "onBindViewHolder", "", "holder", "position", "", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class MonthAdapter extends BaseQuickAdapter<MonthItem, RecyclerView.ViewHolder> {
        public MonthAdapter() {
            super(null, 1, null);
        }

        @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
        @NotNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(parent, "parent");
            final View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_month_cell, parent, false);
            return new RecyclerView.ViewHolder(viewInflate) { // from class: com.tmall.campus.bill.dialog.MonthPickerDialog$MonthAdapter$onCreateViewHolder$1
            };
        }

        @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
        public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position, @Nullable final MonthItem item) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (item == null) {
                return;
            }
            TextView textView = (TextView) holder.itemView.findViewById(R$id.tv_month);
            textView.setText(MonthPickerDialog.this.getString(R$string.bill_month_format, Integer.valueOf(item.getMonth())));
            if (item.getSelected()) {
                textView.setBackgroundResource(R$drawable.bg_rec_fc3239_fc3294_corner_8);
                textView.setTextColor(-1);
                textView.getPaint().setFakeBoldText(true);
            } else if (item.getEnabled()) {
                textView.setBackgroundResource(R$drawable.bg_white_e7e7e7_corner_8);
                textView.setTextColor(-10066330);
                textView.getPaint().setFakeBoldText(false);
            } else {
                textView.setBackgroundResource(R$drawable.bg_f0f0f0_e7e7e7_corner_8);
                textView.setTextColor(-10066330);
                textView.getPaint().setFakeBoldText(false);
            }
            View view = holder.itemView;
            final MonthPickerDialog monthPickerDialog = MonthPickerDialog.this;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.bill.dialog.MonthPickerDialog$MonthAdapter$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MonthPickerDialog.MonthAdapter.onBindViewHolder$lambda$0(item, monthPickerDialog, view2);
                }
            });
        }

        public static final void onBindViewHolder$lambda$0(MonthItem monthItem, MonthPickerDialog this$0, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (monthItem.getEnabled()) {
                this$0.selectedYear = this$0.displayYear;
                this$0.selectedMonth = monthItem.getMonth();
                OnMonthSelectedListener onMonthSelectedListener = this$0.listener;
                if (onMonthSelectedListener != null) {
                    onMonthSelectedListener.onMonthSelected(this$0.displayYear, monthItem.getMonth());
                }
                this$0.dismiss();
            }
        }
    }

    /* JADX INFO: compiled from: MonthPickerDialog.kt */
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0007R\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/bill/dialog/MonthPickerDialog$MonthItem;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", C4576a.a.f11998j, "I", AtomString.ATOM_EXT_getMonth, DXTabItemWidgetNode.TYPE_SELECTED, "Z", "getSelected", "()Z", "enabled", "getEnabled", "<init>", "(IZZ)V", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final /* data */ class MonthItem {
        public final boolean enabled;
        public final int month;
        public final boolean selected;

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MonthItem)) {
                return false;
            }
            MonthItem monthItem = (MonthItem) other;
            return this.month == monthItem.month && this.selected == monthItem.selected && this.enabled == monthItem.enabled;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.month) * 31) + Boolean.hashCode(this.selected)) * 31) + Boolean.hashCode(this.enabled);
        }

        @NotNull
        public String toString() {
            return "MonthItem(month=" + this.month + ", selected=" + this.selected + ", enabled=" + this.enabled + DinamicTokenizer.TokenRPR;
        }

        public MonthItem(int i, boolean z, boolean z2) {
            this.month = i;
            this.selected = z;
            this.enabled = z2;
        }

        public final int getMonth() {
            return this.month;
        }

        public final boolean getSelected() {
            return this.selected;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }
    }

    /* JADX INFO: compiled from: MonthPickerDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/bill/dialog/MonthPickerDialog$Companion;", "", "()V", "MIN_MONTH", "", "MIN_YEAR", "newInstance", "Lcom/tmall/campus/bill/dialog/MonthPickerDialog;", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final MonthPickerDialog newInstance() {
            return new MonthPickerDialog();
        }
    }
}
