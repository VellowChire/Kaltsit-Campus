package com.tmall.campus.bill.home.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.bill.R$id;
import com.tmall.campus.bill.R$layout;
import com.tmall.campus.bill.R$string;
import com.tmall.campus.bill.bean.BillItem;
import com.tmall.campus.bill.bean.DailyBillGroup;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.ubixnow.ooooo.oOO000o;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RecentBillAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001#B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\fH\u0002J\u001a\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0017H\u0002J\"\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0014J \u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u001eH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006$"}, m86443d2 = {"Lcom/tmall/campus/bill/home/adapter/RecentBillAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/bill/bean/DailyBillGroup;", "Lcom/tmall/campus/bill/home/adapter/RecentBillAdapter$DayGroupViewHolder;", "()V", "amountFormat", "Ljava/text/DecimalFormat;", "dateKeyFormat", "Ljava/text/SimpleDateFormat;", "displayFormat", "onItemClickListener", "Lkotlin/Function1;", "Lcom/tmall/campus/bill/bean/BillItem;", "", "getOnItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "bindBillItem", "view", "Landroid/view/View;", "item", "formatDateLabel", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", MUSConstants.DATE, "onBindViewHolder", "holder", "position", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "DayGroupViewHolder", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nRecentBillAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecentBillAdapter.kt\ncom/tmall/campus/bill/home/adapter/RecentBillAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,111:1\n1#2:112\n*E\n"})
public final class RecentBillAdapter extends BaseQuickAdapter<DailyBillGroup, DayGroupViewHolder> {

    @NotNull
    public final DecimalFormat amountFormat;

    @NotNull
    public final SimpleDateFormat dateKeyFormat;

    @NotNull
    public final SimpleDateFormat displayFormat;

    @Nullable
    public Function1<? super BillItem, Unit> onItemClickListener;

    public RecentBillAdapter() {
        super(null, 1, null);
        this.amountFormat = new DecimalFormat("#,##0.00");
        this.dateKeyFormat = new SimpleDateFormat(oOO000o.OooO00o, Locale.getDefault());
        this.displayFormat = new SimpleDateFormat("MM.dd", Locale.getDefault());
    }

    @Nullable
    public final Function1<BillItem, Unit> getOnItemClickListener() {
        return this.onItemClickListener;
    }

    public final void setOnItemClickListener(@Nullable Function1<? super BillItem, Unit> function1) {
        this.onItemClickListener = function1;
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public DayGroupViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_bill_day_group, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new DayGroupViewHolder(viewInflate);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull DayGroupViewHolder holder, int position, @Nullable DailyBillGroup item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (item == null) {
            return;
        }
        Context context = holder.itemView.getContext();
        List<BillItem> bills = item.getBills();
        if (bills == null) {
            bills = CollectionsKt__CollectionsKt.emptyList();
        }
        TextView tvDateLabel = holder.getTvDateLabel();
        Intrinsics.checkNotNull(context);
        tvDateLabel.setText(formatDateLabel(context, item.getDate()));
        holder.getTvCount().setText(context.getString(R$string.bill_count_format, Integer.valueOf(bills.size())));
        Double dayIncome = item.getDayIncome();
        double dDoubleValue = dayIncome != null ? dayIncome.doubleValue() : 0.0d;
        holder.getTvDayIncome().setVisibility(0);
        holder.getTvDayIncome().setText(context.getString(R$string.bill_day_income_format, this.amountFormat.format(dDoubleValue)));
        Double dayExpense = item.getDayExpense();
        double dDoubleValue2 = dayExpense != null ? dayExpense.doubleValue() : 0.0d;
        holder.getTvDayExpense().setVisibility(0);
        holder.getTvDayExpense().setText(context.getString(R$string.bill_day_expense_format, this.amountFormat.format(dDoubleValue2)));
        holder.getLlBills().removeAllViews();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        for (BillItem billItem : bills) {
            View viewInflate = layoutInflaterFrom.inflate(R$layout.item_bill_recent, (ViewGroup) holder.getLlBills(), false);
            Intrinsics.checkNotNull(viewInflate);
            bindBillItem(viewInflate, billItem);
            holder.getLlBills().addView(viewInflate);
        }
    }

    public final void bindBillItem(View view, final BillItem item) {
        ViewExtensionsKt.setOnThrottleClickListener(view, new Function0<Unit>() { // from class: com.tmall.campus.bill.home.adapter.RecentBillAdapter.bindBillItem.1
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
                Function1<BillItem, Unit> onItemClickListener = RecentBillAdapter.this.getOnItemClickListener();
                if (onItemClickListener != null) {
                    onItemClickListener.invoke(item);
                }
            }
        });
        ImageView imageView = (ImageView) view.findViewById(R$id.iv_category_icon);
        TextView textView = (TextView) view.findViewById(R$id.tv_category_name);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_note);
        TextView textView3 = (TextView) view.findViewById(R$id.tv_amount);
        String categoryIcon = item.getCategoryIcon();
        if (categoryIcon != null) {
            Intrinsics.checkNotNull(imageView);
            ImageViewExtensionsKt.load(imageView, categoryIcon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
        String categoryName = item.getCategoryName();
        if (categoryName == null) {
            categoryName = "";
        }
        textView.setText(categoryName);
        String remark = item.getRemark();
        if (remark == null) {
            remark = item.getTitle();
        }
        String string = remark != null ? StringsKt__StringsKt.trim((CharSequence) remark).toString() : null;
        String str = string != null ? string : "";
        if (str.length() == 0) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setText(str);
        }
        Double amount = item.getAmount();
        double dDoubleValue = amount != null ? amount.doubleValue() : 0.0d;
        if (item.isExpense()) {
            textView3.setText('-' + this.amountFormat.format(dDoubleValue));
            return;
        }
        textView3.setText('+' + this.amountFormat.format(dDoubleValue));
    }

    public final String formatDateLabel(Context context, String date) {
        String strTakeLast;
        SimpleDateFormat simpleDateFormat;
        Date date2;
        if (date == null) {
            return "";
        }
        Calendar calendar = Calendar.getInstance();
        String str = this.dateKeyFormat.format(calendar.getTime());
        calendar.add(6, -1);
        String str2 = this.dateKeyFormat.format(calendar.getTime());
        if (Intrinsics.areEqual(date, str)) {
            String string = context.getString(R$string.bill_date_today);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (Intrinsics.areEqual(date, str2)) {
            String string2 = context.getString(R$string.bill_date_yesterday);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        try {
            simpleDateFormat = this.displayFormat;
            date2 = this.dateKeyFormat.parse(date);
        } catch (Exception unused) {
            strTakeLast = StringsKt___StringsKt.takeLast(date, 5);
        }
        if (date2 == null) {
            return StringsKt___StringsKt.takeLast(date, 5);
        }
        strTakeLast = simpleDateFormat.format(date2);
        Intrinsics.checkNotNull(strTakeLast);
        return strTakeLast;
    }

    /* JADX INFO: compiled from: RecentBillAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u000f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0011\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/bill/home/adapter/RecentBillAdapter$DayGroupViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "llBills", "Landroid/widget/LinearLayout;", "getLlBills", "()Landroid/widget/LinearLayout;", "tvCount", "Landroid/widget/TextView;", "getTvCount", "()Landroid/widget/TextView;", "tvDateLabel", "getTvDateLabel", "tvDayExpense", "getTvDayExpense", "tvDayIncome", "getTvDayIncome", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class DayGroupViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final LinearLayout llBills;

        @NotNull
        public final TextView tvCount;

        @NotNull
        public final TextView tvDateLabel;

        @NotNull
        public final TextView tvDayExpense;

        @NotNull
        public final TextView tvDayIncome;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DayGroupViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View viewFindViewById = view.findViewById(R$id.tv_date_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.tvDateLabel = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.tv_count);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvCount = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R$id.tv_day_income);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tvDayIncome = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R$id.tv_day_expense);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.tvDayExpense = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R$id.ll_bills);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.llBills = (LinearLayout) viewFindViewById5;
        }

        @NotNull
        public final TextView getTvDateLabel() {
            return this.tvDateLabel;
        }

        @NotNull
        public final TextView getTvCount() {
            return this.tvCount;
        }

        @NotNull
        public final TextView getTvDayIncome() {
            return this.tvDayIncome;
        }

        @NotNull
        public final TextView getTvDayExpense() {
            return this.tvDayExpense;
        }

        @NotNull
        public final LinearLayout getLlBills() {
            return this.llBills;
        }
    }
}
