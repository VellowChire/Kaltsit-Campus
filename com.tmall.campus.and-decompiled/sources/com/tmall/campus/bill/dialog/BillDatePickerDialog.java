package com.tmall.campus.bill.dialog;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.TextView;
import com.anythink.core.common.p119f.C4576a;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.bill.R$id;
import com.tmall.campus.bill.R$layout;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseBottomDialog;
import com.tmall.campus.p1499ui.widget.wheelpicker.WheelPicker;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BillDatePickerDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 02\u00020\u0001:\u00010B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tH\u0002J\b\u0010 \u001a\u00020\tH\u0016J\u0018\u0010!\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0002J\u0018\u0010\"\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0002J\u0010\u0010#\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0002J\u0018\u0010$\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0002J\u0010\u0010%\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0002J\b\u0010&\u001a\u00020\u0015H\u0016J\u0010\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020)H\u0016J \u0010*\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010+\u001a\u00020\tH\u0002J\u0018\u0010,\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010-\u001a\u00020\tH\u0002J\b\u0010.\u001a\u00020\u0015H\u0002J\b\u0010/\u001a\u00020\u0015H\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000Ra\u0010\u000e\u001aI\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u00061"}, m86443d2 = {"Lcom/tmall/campus/bill/dialog/BillDatePickerDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "()V", "dayData", "", "", "dayPicker", "Lcom/tmall/campus/ui/widget/wheelpicker/WheelPicker;", "initDay", "", "initMonth", "initYear", "monthData", "monthPicker", "onDateSelected", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "year", C4576a.a.f11998j, C4576a.a.f11999k, "", "getOnDateSelected", "()Lkotlin/jvm/functions/Function3;", "setOnDateSelected", "(Lkotlin/jvm/functions/Function3;)V", "yearData", "yearPicker", "canCancelableInSide", "", "extractYearFromData", "position", "getDialogLayoutId", "getMaxDayForYearMonth", "getMaxDaysInMonth", "getMaxMonthForYear", "getMinDayForYearMonth", "getMinMonthForYear", WeexContainerFragment.KEY_INIT_DATA, "initView", "view", "Landroid/view/View;", "setupDayData", "preferredDay", "setupMonthData", "preferredMonth", "setupPickerData", "setupPickerListeners", "Companion", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class BillDatePickerDialog extends BaseBottomDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public WheelPicker dayPicker;
    public int initDay;
    public int initMonth;
    public int initYear;
    public WheelPicker monthPicker;

    @Nullable
    public Function3<? super Integer, ? super Integer, ? super Integer, Unit> onDateSelected;
    public WheelPicker yearPicker;

    @NotNull
    public final List<String> yearData = new ArrayList();

    @NotNull
    public final List<String> monthData = new ArrayList();

    @NotNull
    public final List<String> dayData = new ArrayList();

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public boolean canCancelableInSide() {
        return false;
    }

    public final int getMinDayForYearMonth(int year, int month) {
        return 1;
    }

    public final int getMinMonthForYear(int year) {
        return 1;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
    }

    @Nullable
    public final Function3<Integer, Integer, Integer, Unit> getOnDateSelected() {
        return this.onDateSelected;
    }

    public final void setOnDateSelected(@Nullable Function3<? super Integer, ? super Integer, ? super Integer, Unit> function3) {
        this.onDateSelected = function3;
    }

    /* JADX INFO: compiled from: BillDatePickerDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/bill/dialog/BillDatePickerDialog$Companion;", "", "()V", "MIN_DAY", "", "MIN_MONTH", "MIN_YEAR", "newInstance", "Lcom/tmall/campus/bill/dialog/BillDatePickerDialog;", "year", C4576a.a.f11998j, C4576a.a.f11999k, "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final BillDatePickerDialog newInstance(int year, int month, int day) {
            BillDatePickerDialog billDatePickerDialog = new BillDatePickerDialog();
            billDatePickerDialog.initYear = year;
            billDatePickerDialog.initMonth = month;
            billDatePickerDialog.initDay = day;
            return billDatePickerDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_date_picker;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        final float dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.dp_16);
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.tmall.campus.bill.dialog.BillDatePickerDialog.initView.1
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
        View viewFindViewById = view.findViewById(R$id.wp_year);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.yearPicker = (WheelPicker) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.wp_month);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.monthPicker = (WheelPicker) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R$id.wp_day);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.dayPicker = (WheelPicker) viewFindViewById3;
        TextView textView = (TextView) view.findViewById(R$id.tv_cancel);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_confirm);
        setupPickerData();
        setupPickerListeners();
        Intrinsics.checkNotNull(textView);
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.bill.dialog.BillDatePickerDialog.initView.2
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
                BillDatePickerDialog.this.dismiss();
            }
        });
        Intrinsics.checkNotNull(textView2);
        ViewExtensionsKt.setOnThrottleClickListener(textView2, new Function0<Unit>() { // from class: com.tmall.campus.bill.dialog.BillDatePickerDialog.initView.3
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
                BillDatePickerDialog billDatePickerDialog = BillDatePickerDialog.this;
                WheelPicker wheelPicker = billDatePickerDialog.yearPicker;
                WheelPicker wheelPicker2 = null;
                if (wheelPicker == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("yearPicker");
                    wheelPicker = null;
                }
                int iExtractYearFromData = billDatePickerDialog.extractYearFromData(wheelPicker.getCurrentItemPosition());
                WheelPicker wheelPicker3 = BillDatePickerDialog.this.monthPicker;
                if (wheelPicker3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("monthPicker");
                    wheelPicker3 = null;
                }
                int currentItemPosition = wheelPicker3.getCurrentItemPosition() + BillDatePickerDialog.this.getMinMonthForYear(iExtractYearFromData);
                WheelPicker wheelPicker4 = BillDatePickerDialog.this.dayPicker;
                if (wheelPicker4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dayPicker");
                } else {
                    wheelPicker2 = wheelPicker4;
                }
                int currentItemPosition2 = wheelPicker2.getCurrentItemPosition() + BillDatePickerDialog.this.getMinDayForYearMonth(iExtractYearFromData, currentItemPosition);
                Function3<Integer, Integer, Integer, Unit> onDateSelected = BillDatePickerDialog.this.getOnDateSelected();
                if (onDateSelected != null) {
                    onDateSelected.invoke(Integer.valueOf(iExtractYearFromData), Integer.valueOf(currentItemPosition), Integer.valueOf(currentItemPosition2));
                }
                BillDatePickerDialog.this.dismiss();
            }
        });
    }

    private final void setupPickerData() {
        int i = Calendar.getInstance().get(1);
        int i2 = 2025;
        final int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(this.initYear, 2025), i);
        int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(this.initMonth, 1), 12);
        int iCoerceAtMost3 = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(this.initDay, 1), getMaxDaysInMonth(iCoerceAtMost, iCoerceAtMost2));
        this.yearData.clear();
        if (2025 <= i) {
            while (true) {
                List<String> list = this.yearData;
                StringBuilder sb = new StringBuilder();
                sb.append(i2);
                sb.append((char) 24180);
                list.add(sb.toString());
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        WheelPicker wheelPicker = this.yearPicker;
        WheelPicker wheelPicker2 = null;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yearPicker");
            wheelPicker = null;
        }
        wheelPicker.setData(this.yearData);
        WheelPicker wheelPicker3 = this.yearPicker;
        if (wheelPicker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yearPicker");
        } else {
            wheelPicker2 = wheelPicker3;
        }
        wheelPicker2.post(new Runnable() { // from class: com.tmall.campus.bill.dialog.BillDatePickerDialog$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                BillDatePickerDialog.setupPickerData$lambda$0(this.f$0, iCoerceAtMost);
            }
        });
        setupMonthData(iCoerceAtMost, iCoerceAtMost2);
        setupDayData(iCoerceAtMost, iCoerceAtMost2, iCoerceAtMost3);
    }

    public static final void setupPickerData$lambda$0(BillDatePickerDialog this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        WheelPicker wheelPicker = this$0.yearPicker;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yearPicker");
            wheelPicker = null;
        }
        wheelPicker.setSelectedItemPosition(i - 2025, false);
    }

    public final void setupMonthData(int year, int preferredMonth) {
        final int minMonthForYear = getMinMonthForYear(year);
        int maxMonthForYear = getMaxMonthForYear(year);
        this.monthData.clear();
        if (minMonthForYear <= maxMonthForYear) {
            int i = minMonthForYear;
            while (true) {
                List<String> list = this.monthData;
                StringBuilder sb = new StringBuilder();
                sb.append(i);
                sb.append((char) 26376);
                list.add(sb.toString());
                if (i == maxMonthForYear) {
                    break;
                } else {
                    i++;
                }
            }
        }
        WheelPicker wheelPicker = this.monthPicker;
        WheelPicker wheelPicker2 = null;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monthPicker");
            wheelPicker = null;
        }
        wheelPicker.setData(this.monthData);
        final int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(preferredMonth, minMonthForYear), maxMonthForYear);
        WheelPicker wheelPicker3 = this.monthPicker;
        if (wheelPicker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monthPicker");
        } else {
            wheelPicker2 = wheelPicker3;
        }
        wheelPicker2.post(new Runnable() { // from class: com.tmall.campus.bill.dialog.BillDatePickerDialog$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                BillDatePickerDialog.setupMonthData$lambda$1(this.f$0, iCoerceAtMost, minMonthForYear);
            }
        });
    }

    public static final void setupMonthData$lambda$1(BillDatePickerDialog this$0, int i, int i2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        WheelPicker wheelPicker = this$0.monthPicker;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monthPicker");
            wheelPicker = null;
        }
        wheelPicker.setSelectedItemPosition(i - i2, false);
    }

    public final void setupDayData(int year, int month, int preferredDay) {
        final int minDayForYearMonth = getMinDayForYearMonth(year, month);
        int maxDayForYearMonth = getMaxDayForYearMonth(year, month);
        this.dayData.clear();
        if (minDayForYearMonth <= maxDayForYearMonth) {
            int i = minDayForYearMonth;
            while (true) {
                List<String> list = this.dayData;
                StringBuilder sb = new StringBuilder();
                sb.append(i);
                sb.append((char) 26085);
                list.add(sb.toString());
                if (i == maxDayForYearMonth) {
                    break;
                } else {
                    i++;
                }
            }
        }
        WheelPicker wheelPicker = this.dayPicker;
        WheelPicker wheelPicker2 = null;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dayPicker");
            wheelPicker = null;
        }
        wheelPicker.setData(this.dayData);
        final int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(preferredDay, minDayForYearMonth), maxDayForYearMonth);
        WheelPicker wheelPicker3 = this.dayPicker;
        if (wheelPicker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dayPicker");
        } else {
            wheelPicker2 = wheelPicker3;
        }
        wheelPicker2.post(new Runnable() { // from class: com.tmall.campus.bill.dialog.BillDatePickerDialog$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                BillDatePickerDialog.setupDayData$lambda$2(this.f$0, iCoerceAtMost, minDayForYearMonth);
            }
        });
    }

    public static final void setupDayData$lambda$2(BillDatePickerDialog this$0, int i, int i2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        WheelPicker wheelPicker = this$0.dayPicker;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dayPicker");
            wheelPicker = null;
        }
        wheelPicker.setSelectedItemPosition(i - i2, false);
    }

    private final void setupPickerListeners() {
        WheelPicker wheelPicker = this.yearPicker;
        WheelPicker wheelPicker2 = null;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yearPicker");
            wheelPicker = null;
        }
        wheelPicker.setOnItemSelectedListener(new WheelPicker.OnItemSelectedListener() { // from class: com.tmall.campus.bill.dialog.BillDatePickerDialog$$ExternalSyntheticLambda1
            @Override // com.tmall.campus.ui.widget.wheelpicker.WheelPicker.OnItemSelectedListener
            public final void onItemSelected(WheelPicker wheelPicker3, Object obj, int i) {
                BillDatePickerDialog.setupPickerListeners$lambda$3(this.f$0, wheelPicker3, obj, i);
            }
        });
        WheelPicker wheelPicker3 = this.monthPicker;
        if (wheelPicker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monthPicker");
        } else {
            wheelPicker2 = wheelPicker3;
        }
        wheelPicker2.setOnItemSelectedListener(new WheelPicker.OnItemSelectedListener() { // from class: com.tmall.campus.bill.dialog.BillDatePickerDialog$$ExternalSyntheticLambda2
            @Override // com.tmall.campus.ui.widget.wheelpicker.WheelPicker.OnItemSelectedListener
            public final void onItemSelected(WheelPicker wheelPicker4, Object obj, int i) {
                BillDatePickerDialog.setupPickerListeners$lambda$4(this.f$0, wheelPicker4, obj, i);
            }
        });
    }

    public static final void setupPickerListeners$lambda$3(BillDatePickerDialog this$0, WheelPicker wheelPicker, Object obj, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        WheelPicker wheelPicker2 = this$0.yearPicker;
        WheelPicker wheelPicker3 = null;
        if (wheelPicker2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yearPicker");
            wheelPicker2 = null;
        }
        int iExtractYearFromData = this$0.extractYearFromData(wheelPicker2.getCurrentItemPosition());
        WheelPicker wheelPicker4 = this$0.monthPicker;
        if (wheelPicker4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monthPicker");
            wheelPicker4 = null;
        }
        this$0.setupMonthData(iExtractYearFromData, wheelPicker4.getCurrentItemPosition() + this$0.getMinMonthForYear(iExtractYearFromData));
        WheelPicker wheelPicker5 = this$0.monthPicker;
        if (wheelPicker5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monthPicker");
            wheelPicker5 = null;
        }
        int currentItemPosition = wheelPicker5.getCurrentItemPosition() + this$0.getMinMonthForYear(iExtractYearFromData);
        WheelPicker wheelPicker6 = this$0.dayPicker;
        if (wheelPicker6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dayPicker");
        } else {
            wheelPicker3 = wheelPicker6;
        }
        this$0.setupDayData(iExtractYearFromData, currentItemPosition, wheelPicker3.getCurrentItemPosition() + 1);
    }

    public static final void setupPickerListeners$lambda$4(BillDatePickerDialog this$0, WheelPicker wheelPicker, Object obj, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        WheelPicker wheelPicker2 = this$0.yearPicker;
        WheelPicker wheelPicker3 = null;
        if (wheelPicker2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yearPicker");
            wheelPicker2 = null;
        }
        int iExtractYearFromData = this$0.extractYearFromData(wheelPicker2.getCurrentItemPosition());
        WheelPicker wheelPicker4 = this$0.monthPicker;
        if (wheelPicker4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monthPicker");
            wheelPicker4 = null;
        }
        int currentItemPosition = wheelPicker4.getCurrentItemPosition() + this$0.getMinMonthForYear(iExtractYearFromData);
        WheelPicker wheelPicker5 = this$0.dayPicker;
        if (wheelPicker5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dayPicker");
        } else {
            wheelPicker3 = wheelPicker5;
        }
        this$0.setupDayData(iExtractYearFromData, currentItemPosition, wheelPicker3.getCurrentItemPosition() + 1);
    }

    public final int extractYearFromData(int position) {
        String str = (String) CollectionsKt___CollectionsKt.getOrNull(this.yearData, position);
        if (str == null) {
            str = "2025年";
        }
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(StringsKt__StringsJVMKt.replace$default(str, "年", "", false, 4, (Object) null));
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return 2025;
    }

    public final int getMaxMonthForYear(int year) {
        Calendar calendar = Calendar.getInstance();
        if (year == calendar.get(1)) {
            return calendar.get(2) + 1;
        }
        return 12;
    }

    public final int getMaxDayForYearMonth(int year, int month) {
        int maxDaysInMonth = getMaxDaysInMonth(year, month);
        Calendar calendar = Calendar.getInstance();
        return (year == calendar.get(1) && month == calendar.get(2) + 1) ? RangesKt___RangesKt.coerceAtMost(calendar.get(5), maxDaysInMonth) : maxDaysInMonth;
    }

    public final int getMaxDaysInMonth(int year, int month) {
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                return 31;
            case 2:
                return ((year % 4 != 0 || year % 100 == 0) && year % 400 != 0) ? 28 : 29;
            case 4:
            case 6:
            case 9:
            case 11:
            default:
                return 30;
        }
    }
}
