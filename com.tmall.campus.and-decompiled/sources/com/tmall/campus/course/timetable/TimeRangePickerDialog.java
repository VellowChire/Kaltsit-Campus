package com.tmall.campus.course.timetable;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.base.utils.CourseToast;
import com.tmall.campus.course.timetable.TimeTableUtils;
import com.tmall.campus.p1499ui.widget.wheelpicker.WheelPicker;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TimeRangePickerDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u00126\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\u000e¢\u0006\u0002\u0010\u0014J\n\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010\u001d\u001a\u00020\u0013H\u0002J\u0010\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020 H\u0002J\u001c\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\"2\u0006\u0010#\u001a\u00020\u0005H\u0002J\b\u0010$\u001a\u00020\u0013H\u0002J\b\u0010%\u001a\u00020\u0013H\u0002J\b\u0010&\u001a\u00020\u0013H\u0002J\b\u0010'\u001a\u00020\u0013H\u0002J\u0006\u0010(\u001a\u00020\u0013J\b\u0010)\u001a\u00020\u0013H\u0002J\u0018\u0010*\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\tH\u0002J\u0010\u0010-\u001a\u00020.2\u0006\u0010+\u001a\u00020\tH\u0002R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000¨\u0006/"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeRangePickerDialog;", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "sectionTitle", "", "initialStartTime", "initialEndTime", "currentSectionNO", "", "allScheduleList", "", "Lcom/tmall/campus/course/timetable/CourseTimeTableItem;", "onConfirm", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "startTime", "endTime", "", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lkotlin/jvm/functions/Function2;)V", "endHourPicker", "Lcom/tmall/campus/ui/widget/wheelpicker/WheelPicker;", "endMinutePicker", "hourList", "minuteList", "startHourPicker", "startMinutePicker", "getPreviousClassEndTime", "handleConfirm", "initTimePickers", MUSConstants.ARIA_ROLE_DIALOG, "Landroid/app/Dialog;", "parseTime", "Lkotlin/Pair;", "timeStr", "resetToInitialEndTime", "resetToInitialTime", "setInitialTime", "setupTimeValidation", "show", "validateAndResetTime", "validateEndTime", "startTotalMinutes", "endTotalMinutes", "validateStartTimeConflict", "", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nTimeRangePickerDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeRangePickerDialog.kt\ncom/tmall/campus/course/timetable/TimeRangePickerDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,238:1\n1#2:239\n*E\n"})
public final class TimeRangePickerDialog {

    @NotNull
    public final List<CourseTimeTableItem> allScheduleList;

    @NotNull
    public final Context context;
    public final int currentSectionNO;
    public WheelPicker endHourPicker;
    public WheelPicker endMinutePicker;

    @NotNull
    public final List<String> hourList;

    @NotNull
    public final String initialEndTime;

    @NotNull
    public final String initialStartTime;

    @NotNull
    public final List<String> minuteList;

    @NotNull
    public final Function2<String, String, Unit> onConfirm;

    @NotNull
    public final String sectionTitle;
    public WheelPicker startHourPicker;
    public WheelPicker startMinutePicker;

    /* JADX INFO: compiled from: TimeRangePickerDialog.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TimeTableUtils.TimeValidationResult.values().length];
            try {
                iArr[TimeTableUtils.TimeValidationResult.END_TIME_NOT_LATER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimeTableUtils.TimeValidationResult.DURATION_TOO_SHORT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TimeRangePickerDialog(@NotNull Context context, @NotNull String sectionTitle, @NotNull String initialStartTime, @NotNull String initialEndTime, int i, @NotNull List<CourseTimeTableItem> allScheduleList, @NotNull Function2<? super String, ? super String, Unit> onConfirm) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sectionTitle, "sectionTitle");
        Intrinsics.checkNotNullParameter(initialStartTime, "initialStartTime");
        Intrinsics.checkNotNullParameter(initialEndTime, "initialEndTime");
        Intrinsics.checkNotNullParameter(allScheduleList, "allScheduleList");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        this.context = context;
        this.sectionTitle = sectionTitle;
        this.initialStartTime = initialStartTime;
        this.initialEndTime = initialEndTime;
        this.currentSectionNO = i;
        this.allScheduleList = allScheduleList;
        this.onConfirm = onConfirm;
        DialogUtils dialogUtils = DialogUtils.INSTANCE;
        this.hourList = dialogUtils.createTimePickerData(6, 23);
        this.minuteList = dialogUtils.createTimePickerData(0, 59);
    }

    public final void show() {
        DialogUtils dialogUtils = DialogUtils.INSTANCE;
        Dialog dialogCreateBottomDialog = dialogUtils.createBottomDialog(this.context, R$layout.dialog_time_range_picker);
        dialogUtils.setDialogTitle(dialogCreateBottomDialog, R$id.tv_title, this.sectionTitle);
        initTimePickers(dialogCreateBottomDialog);
        setInitialTime();
        setupTimeValidation();
        dialogUtils.setupDialogButtons(dialogCreateBottomDialog, R$id.tv_cancel, R$id.tv_confirm, new Function0<Unit>() { // from class: com.tmall.campus.course.timetable.TimeRangePickerDialog.show.1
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
                TimeRangePickerDialog.this.handleConfirm();
            }
        });
        dialogCreateBottomDialog.show();
    }

    public final void initTimePickers(Dialog dialog) {
        WheelPicker wheelPicker;
        WheelPicker wheelPicker2;
        WheelPicker wheelPicker3;
        WheelPicker wheelPicker4;
        View viewFindViewById = dialog.findViewById(R$id.wp_start_hour);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.startHourPicker = (WheelPicker) viewFindViewById;
        View viewFindViewById2 = dialog.findViewById(R$id.wp_start_minute);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.startMinutePicker = (WheelPicker) viewFindViewById2;
        View viewFindViewById3 = dialog.findViewById(R$id.wp_end_hour);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.endHourPicker = (WheelPicker) viewFindViewById3;
        View viewFindViewById4 = dialog.findViewById(R$id.wp_end_minute);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.endMinutePicker = (WheelPicker) viewFindViewById4;
        DialogUtils dialogUtils = DialogUtils.INSTANCE;
        WheelPicker wheelPicker5 = this.startHourPicker;
        if (wheelPicker5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startHourPicker");
            wheelPicker = null;
        } else {
            wheelPicker = wheelPicker5;
        }
        DialogUtils.setupWheelPicker$default(dialogUtils, wheelPicker, this.hourList, 0, 4, null);
        WheelPicker wheelPicker6 = this.endHourPicker;
        if (wheelPicker6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endHourPicker");
            wheelPicker2 = null;
        } else {
            wheelPicker2 = wheelPicker6;
        }
        DialogUtils.setupWheelPicker$default(dialogUtils, wheelPicker2, this.hourList, 0, 4, null);
        WheelPicker wheelPicker7 = this.startMinutePicker;
        if (wheelPicker7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startMinutePicker");
            wheelPicker3 = null;
        } else {
            wheelPicker3 = wheelPicker7;
        }
        DialogUtils.setupWheelPicker$default(dialogUtils, wheelPicker3, this.minuteList, 0, 4, null);
        WheelPicker wheelPicker8 = this.endMinutePicker;
        if (wheelPicker8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endMinutePicker");
            wheelPicker4 = null;
        } else {
            wheelPicker4 = wheelPicker8;
        }
        DialogUtils.setupWheelPicker$default(dialogUtils, wheelPicker4, this.minuteList, 0, 4, null);
    }

    public final void setInitialTime() {
        Pair<Integer, Integer> time = parseTime(this.initialStartTime);
        final int iIntValue = time.component1().intValue();
        final int iIntValue2 = time.component2().intValue();
        Pair<Integer, Integer> time2 = parseTime(this.initialEndTime);
        final int iIntValue3 = time2.component1().intValue();
        final int iIntValue4 = time2.component2().intValue();
        WheelPicker wheelPicker = this.startHourPicker;
        WheelPicker wheelPicker2 = null;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startHourPicker");
            wheelPicker = null;
        }
        wheelPicker.post(new Runnable() { // from class: com.tmall.campus.course.timetable.TimeRangePickerDialog$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                TimeRangePickerDialog.setInitialTime$lambda$0(this.f$0, iIntValue);
            }
        });
        WheelPicker wheelPicker3 = this.startMinutePicker;
        if (wheelPicker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startMinutePicker");
            wheelPicker3 = null;
        }
        wheelPicker3.post(new Runnable() { // from class: com.tmall.campus.course.timetable.TimeRangePickerDialog$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                TimeRangePickerDialog.setInitialTime$lambda$1(this.f$0, iIntValue2);
            }
        });
        WheelPicker wheelPicker4 = this.endHourPicker;
        if (wheelPicker4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endHourPicker");
            wheelPicker4 = null;
        }
        wheelPicker4.post(new Runnable() { // from class: com.tmall.campus.course.timetable.TimeRangePickerDialog$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                TimeRangePickerDialog.setInitialTime$lambda$2(this.f$0, iIntValue3);
            }
        });
        WheelPicker wheelPicker5 = this.endMinutePicker;
        if (wheelPicker5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endMinutePicker");
        } else {
            wheelPicker2 = wheelPicker5;
        }
        wheelPicker2.post(new Runnable() { // from class: com.tmall.campus.course.timetable.TimeRangePickerDialog$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                TimeRangePickerDialog.setInitialTime$lambda$3(this.f$0, iIntValue4);
            }
        });
    }

    public static final void setInitialTime$lambda$0(TimeRangePickerDialog this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        WheelPicker wheelPicker = this$0.startHourPicker;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startHourPicker");
            wheelPicker = null;
        }
        wheelPicker.setSelectedItemPosition(RangesKt___RangesKt.coerceIn(i - 6, 0, this$0.hourList.size() - 1));
    }

    public static final void setInitialTime$lambda$1(TimeRangePickerDialog this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        WheelPicker wheelPicker = this$0.startMinutePicker;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startMinutePicker");
            wheelPicker = null;
        }
        wheelPicker.setSelectedItemPosition(RangesKt___RangesKt.coerceIn(i, 0, 59));
    }

    public static final void setInitialTime$lambda$2(TimeRangePickerDialog this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        WheelPicker wheelPicker = this$0.endHourPicker;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endHourPicker");
            wheelPicker = null;
        }
        wheelPicker.setSelectedItemPosition(RangesKt___RangesKt.coerceIn(i - 6, 0, this$0.hourList.size() - 1));
    }

    public static final void setInitialTime$lambda$3(TimeRangePickerDialog this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        WheelPicker wheelPicker = this$0.endMinutePicker;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endMinutePicker");
            wheelPicker = null;
        }
        wheelPicker.setSelectedItemPosition(RangesKt___RangesKt.coerceIn(i, 0, 59));
    }

    public final Pair<Integer, Integer> parseTime(String timeStr) {
        Integer intOrNull;
        Integer intOrNull2;
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) timeStr, new String[]{SymbolExpUtil.SYMBOL_COLON}, false, 0, 6, (Object) null);
        int iIntValue = 0;
        String str = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0);
        int iIntValue2 = (str == null || (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null) ? 8 : intOrNull2.intValue();
        String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1);
        if (str2 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
            iIntValue = intOrNull.intValue();
        }
        return new Pair<>(Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue));
    }

    public final void setupTimeValidation() {
        final Function3<WheelPicker, Object, Integer, Unit> function3 = new Function3<WheelPicker, Object, Integer, Unit>() { // from class: com.tmall.campus.course.timetable.TimeRangePickerDialog$setupTimeValidation$validationListener$1
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(WheelPicker wheelPicker, Object obj, Integer num) {
                invoke(wheelPicker, obj, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull WheelPicker wheelPicker, @NotNull Object obj, int i) {
                Intrinsics.checkNotNullParameter(wheelPicker, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(obj, "<anonymous parameter 1>");
                this.this$0.validateAndResetTime();
            }
        };
        WheelPicker wheelPicker = this.startHourPicker;
        WheelPicker wheelPicker2 = null;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startHourPicker");
            wheelPicker = null;
        }
        wheelPicker.setOnItemSelectedListener(new WheelPicker.OnItemSelectedListener() { // from class: com.tmall.campus.course.timetable.TimeRangePickerDialog$$ExternalSyntheticLambda4
            @Override // com.tmall.campus.ui.widget.wheelpicker.WheelPicker.OnItemSelectedListener
            public final void onItemSelected(WheelPicker wheelPicker3, Object obj, int i) {
                TimeRangePickerDialog.setupTimeValidation$lambda$4(function3, wheelPicker3, obj, i);
            }
        });
        WheelPicker wheelPicker3 = this.startMinutePicker;
        if (wheelPicker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startMinutePicker");
            wheelPicker3 = null;
        }
        wheelPicker3.setOnItemSelectedListener(new WheelPicker.OnItemSelectedListener() { // from class: com.tmall.campus.course.timetable.TimeRangePickerDialog$$ExternalSyntheticLambda5
            @Override // com.tmall.campus.ui.widget.wheelpicker.WheelPicker.OnItemSelectedListener
            public final void onItemSelected(WheelPicker wheelPicker4, Object obj, int i) {
                TimeRangePickerDialog.setupTimeValidation$lambda$5(function3, wheelPicker4, obj, i);
            }
        });
        WheelPicker wheelPicker4 = this.endHourPicker;
        if (wheelPicker4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endHourPicker");
            wheelPicker4 = null;
        }
        wheelPicker4.setOnItemSelectedListener(new WheelPicker.OnItemSelectedListener() { // from class: com.tmall.campus.course.timetable.TimeRangePickerDialog$$ExternalSyntheticLambda6
            @Override // com.tmall.campus.ui.widget.wheelpicker.WheelPicker.OnItemSelectedListener
            public final void onItemSelected(WheelPicker wheelPicker5, Object obj, int i) {
                TimeRangePickerDialog.setupTimeValidation$lambda$6(function3, wheelPicker5, obj, i);
            }
        });
        WheelPicker wheelPicker5 = this.endMinutePicker;
        if (wheelPicker5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endMinutePicker");
        } else {
            wheelPicker2 = wheelPicker5;
        }
        wheelPicker2.setOnItemSelectedListener(new WheelPicker.OnItemSelectedListener() { // from class: com.tmall.campus.course.timetable.TimeRangePickerDialog$$ExternalSyntheticLambda7
            @Override // com.tmall.campus.ui.widget.wheelpicker.WheelPicker.OnItemSelectedListener
            public final void onItemSelected(WheelPicker wheelPicker6, Object obj, int i) {
                TimeRangePickerDialog.setupTimeValidation$lambda$7(function3, wheelPicker6, obj, i);
            }
        });
    }

    public static final void setupTimeValidation$lambda$4(Function3 tmp0, WheelPicker wheelPicker, Object obj, int i) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(wheelPicker, obj, Integer.valueOf(i));
    }

    public static final void setupTimeValidation$lambda$5(Function3 tmp0, WheelPicker wheelPicker, Object obj, int i) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(wheelPicker, obj, Integer.valueOf(i));
    }

    public static final void setupTimeValidation$lambda$6(Function3 tmp0, WheelPicker wheelPicker, Object obj, int i) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(wheelPicker, obj, Integer.valueOf(i));
    }

    public static final void setupTimeValidation$lambda$7(Function3 tmp0, WheelPicker wheelPicker, Object obj, int i) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(wheelPicker, obj, Integer.valueOf(i));
    }

    public final void validateAndResetTime() {
        WheelPicker wheelPicker = this.startHourPicker;
        WheelPicker wheelPicker2 = null;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startHourPicker");
            wheelPicker = null;
        }
        int currentItemPosition = wheelPicker.getCurrentItemPosition() + 6;
        WheelPicker wheelPicker3 = this.startMinutePicker;
        if (wheelPicker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startMinutePicker");
            wheelPicker3 = null;
        }
        int currentItemPosition2 = wheelPicker3.getCurrentItemPosition();
        WheelPicker wheelPicker4 = this.endHourPicker;
        if (wheelPicker4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endHourPicker");
            wheelPicker4 = null;
        }
        int currentItemPosition3 = wheelPicker4.getCurrentItemPosition() + 6;
        WheelPicker wheelPicker5 = this.endMinutePicker;
        if (wheelPicker5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endMinutePicker");
        } else {
            wheelPicker2 = wheelPicker5;
        }
        int i = (currentItemPosition * 60) + currentItemPosition2;
        int currentItemPosition4 = (currentItemPosition3 * 60) + wheelPicker2.getCurrentItemPosition();
        if (validateStartTimeConflict(i)) {
            return;
        }
        validateEndTime(i, currentItemPosition4);
    }

    public final boolean validateStartTimeConflict(int startTotalMinutes) {
        String previousClassEndTime = getPreviousClassEndTime();
        if (previousClassEndTime == null || startTotalMinutes >= TimeTableUtils.INSTANCE.timeToMinutes(previousClassEndTime)) {
            return false;
        }
        resetToInitialTime();
        return true;
    }

    public final String getPreviousClassEndTime() {
        Object next;
        int i = this.currentSectionNO;
        if (i <= 1) {
            return null;
        }
        int i2 = i - 1;
        Iterator<T> it = this.allScheduleList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((CourseTimeTableItem) next).getSectionNO() == i2) {
                break;
            }
        }
        CourseTimeTableItem courseTimeTableItem = (CourseTimeTableItem) next;
        if (courseTimeTableItem != null) {
            return courseTimeTableItem.getEndTime();
        }
        return null;
    }

    public final void validateEndTime(int startTotalMinutes, int endTotalMinutes) {
        if (endTotalMinutes <= startTotalMinutes) {
            resetToInitialEndTime();
        }
    }

    public final void resetToInitialTime() {
        Pair<Integer, Integer> time = parseTime(this.initialStartTime);
        int iIntValue = time.component1().intValue();
        int iIntValue2 = time.component2().intValue();
        Pair<Integer, Integer> time2 = parseTime(this.initialEndTime);
        int iIntValue3 = time2.component1().intValue();
        int iIntValue4 = time2.component2().intValue();
        WheelPicker wheelPicker = this.startHourPicker;
        WheelPicker wheelPicker2 = null;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startHourPicker");
            wheelPicker = null;
        }
        wheelPicker.setSelectedItemPosition(RangesKt___RangesKt.coerceIn(iIntValue - 6, 0, this.hourList.size() - 1));
        WheelPicker wheelPicker3 = this.startMinutePicker;
        if (wheelPicker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startMinutePicker");
            wheelPicker3 = null;
        }
        wheelPicker3.setSelectedItemPosition(RangesKt___RangesKt.coerceIn(iIntValue2, 0, 59));
        WheelPicker wheelPicker4 = this.endHourPicker;
        if (wheelPicker4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endHourPicker");
            wheelPicker4 = null;
        }
        wheelPicker4.setSelectedItemPosition(RangesKt___RangesKt.coerceIn(iIntValue3 - 6, 0, this.hourList.size() - 1));
        WheelPicker wheelPicker5 = this.endMinutePicker;
        if (wheelPicker5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endMinutePicker");
        } else {
            wheelPicker2 = wheelPicker5;
        }
        wheelPicker2.setSelectedItemPosition(RangesKt___RangesKt.coerceIn(iIntValue4, 0, 59));
    }

    public final void resetToInitialEndTime() {
        Pair<Integer, Integer> time = parseTime(this.initialEndTime);
        int iIntValue = time.component1().intValue();
        int iIntValue2 = time.component2().intValue();
        WheelPicker wheelPicker = this.endHourPicker;
        WheelPicker wheelPicker2 = null;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endHourPicker");
            wheelPicker = null;
        }
        wheelPicker.setSelectedItemPosition(RangesKt___RangesKt.coerceIn(iIntValue - 6, 0, this.hourList.size() - 1));
        WheelPicker wheelPicker3 = this.endMinutePicker;
        if (wheelPicker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endMinutePicker");
        } else {
            wheelPicker2 = wheelPicker3;
        }
        wheelPicker2.setSelectedItemPosition(RangesKt___RangesKt.coerceIn(iIntValue2, 0, 59));
    }

    public final void handleConfirm() {
        String string;
        WheelPicker wheelPicker = this.startHourPicker;
        WheelPicker wheelPicker2 = null;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startHourPicker");
            wheelPicker = null;
        }
        int currentItemPosition = wheelPicker.getCurrentItemPosition() + 6;
        WheelPicker wheelPicker3 = this.startMinutePicker;
        if (wheelPicker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startMinutePicker");
            wheelPicker3 = null;
        }
        int currentItemPosition2 = wheelPicker3.getCurrentItemPosition();
        WheelPicker wheelPicker4 = this.endHourPicker;
        if (wheelPicker4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endHourPicker");
            wheelPicker4 = null;
        }
        int currentItemPosition3 = wheelPicker4.getCurrentItemPosition() + 6;
        WheelPicker wheelPicker5 = this.endMinutePicker;
        if (wheelPicker5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endMinutePicker");
        } else {
            wheelPicker2 = wheelPicker5;
        }
        int currentItemPosition4 = wheelPicker2.getCurrentItemPosition();
        TimeTableUtils timeTableUtils = TimeTableUtils.INSTANCE;
        String time = timeTableUtils.formatTime(currentItemPosition, currentItemPosition2);
        String time2 = timeTableUtils.formatTime(currentItemPosition3, currentItemPosition4);
        TimeTableUtils.TimeValidationResult timeValidationResultValidateTimeRange$default = TimeTableUtils.validateTimeRange$default(timeTableUtils, time, time2, 0, 4, null);
        if (timeValidationResultValidateTimeRange$default != TimeTableUtils.TimeValidationResult.VALID) {
            int i = WhenMappings.$EnumSwitchMapping$0[timeValidationResultValidateTimeRange$default.ordinal()];
            if (i == 1) {
                string = this.context.getString(R$string.end_time_must_be_later);
            } else if (i == 2) {
                string = this.context.getString(R$string.class_duration_minimum_format, "10");
            } else {
                string = this.context.getString(R$string.time_setting_unreasonable);
            }
            Intrinsics.checkNotNull(string);
            CourseToast.showToast(string);
            return;
        }
        this.onConfirm.mo86887invoke(time, time2);
    }
}
