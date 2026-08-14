package com.tmall.campus.course.edit.section;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.R$style;
import com.tmall.campus.p1499ui.widget.wheelpicker.WheelPicker;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SectionChooseDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 12\u00020\u00012\u00020\u0002:\u000212B)\b\u0007\u0012\u0006\u0010.\u001a\u00020-\u0012\u0006\u0010\u001c\u001a\u00020\u0012\u0012\u0006\u0010\u001e\u001a\u00020\u0012\u0012\u0006\u0010\u001f\u001a\u00020\u0012¢\u0006\u0004\b/\u00100J\u0017\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\rJ\u000f\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\rJ\u0017\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u0017\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u0015J\u000f\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\rR\u0014\u0010\u001c\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010\"R\u0016\u0010$\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010(R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u00063"}, m86443d2 = {"Lcom/tmall/campus/course/edit/section/SectionChooseDialog;", "Landroid/app/Dialog;", "Landroid/view/View$OnClickListener;", "Lcom/tmall/campus/course/edit/section/SectionChooseDialog$OnItemClickListener;", "listener", "", "setOnItemClickListener", "(Lcom/tmall/campus/course/edit/section/SectionChooseDialog$OnItemClickListener;)V", "Landroid/view/View;", "view", AtomString.ATOM_EXT_onClick, "(Landroid/view/View;)V", "initializeDialog", "()V", "initializeViews", "initializeData", "setupClickListeners", "setupWeekData", "", "maxSections", "setupSectionData", "(I)V", "setupPickerListeners", "setupAtmosphericEffect", "loadCourseTimeData", "updateMaxSections", "applyInitialSelections", "handleConfirmClick", "initialWeek", "I", "initialStartSection", "initialEndSection", "Lcom/tmall/campus/ui/widget/wheelpicker/WheelPicker;", "weekPicker", "Lcom/tmall/campus/ui/widget/wheelpicker/WheelPicker;", "startSectionPicker", "endSectionPicker", "", "", "weekData", "Ljava/util/List;", "startSectionData", "endSectionData", "itemClickListener", "Lcom/tmall/campus/course/edit/section/SectionChooseDialog$OnItemClickListener;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "<init>", "(Landroid/content/Context;III)V", "Companion", "OnItemClickListener", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class SectionChooseDialog extends Dialog implements View.OnClickListener {

    @NotNull
    public final List<String> endSectionData;
    public WheelPicker endSectionPicker;
    public final int initialEndSection;
    public final int initialStartSection;
    public final int initialWeek;

    @Nullable
    public OnItemClickListener itemClickListener;

    @NotNull
    public final List<String> startSectionData;
    public WheelPicker startSectionPicker;

    @NotNull
    public final List<String> weekData;
    public WheelPicker weekPicker;

    /* JADX INFO: compiled from: SectionChooseDialog.kt */
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH&¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/course/edit/section/SectionChooseDialog$OnItemClickListener;", "", "onItemClick", "", "weekText", "", "startSectionText", "endSectionText", "weekIndex", "", "startSectionIndex", "endSectionIndex", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnItemClickListener {
        void onItemClick(@NotNull String weekText, @NotNull String startSectionText, @NotNull String endSectionText, int weekIndex, int startSectionIndex, int endSectionIndex);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @SuppressLint({"MissingInflatedId"})
    public SectionChooseDialog(@NotNull Context context, int i, int i2, int i3) {
        super(context, R$style.BottomSheetDialog);
        Intrinsics.checkNotNullParameter(context, "context");
        this.initialWeek = i;
        this.initialStartSection = i2;
        this.initialEndSection = i3;
        this.weekData = new ArrayList();
        this.startSectionData = new ArrayList();
        this.endSectionData = new ArrayList();
        initializeDialog();
        initializeViews();
        initializeData();
        setupClickListeners();
        loadCourseTimeData();
    }

    public final void setOnItemClickListener(@Nullable OnItemClickListener listener) {
        this.itemClickListener = listener;
    }

    public final void initializeDialog() {
        setContentView(R$layout.dialog_choose_section);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
        }
    }

    public final void initializeViews() {
        View viewFindViewById = findViewById(R$id.wp_week_selector);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.weekPicker = (WheelPicker) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.wp_start_section);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.startSectionPicker = (WheelPicker) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.wp_end_section);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.endSectionPicker = (WheelPicker) viewFindViewById3;
    }

    public final void initializeData() {
        setupWeekData();
        setupSectionData(14);
        setupPickerListeners();
        setupAtmosphericEffect();
    }

    public final void setupClickListeners() {
        findViewById(R$id.tv_cancel).setOnClickListener(this);
        findViewById(R$id.tv_confirm).setOnClickListener(this);
    }

    public final void setupWeekData() {
        List<String> list = this.weekData;
        list.clear();
        list.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{getContext().getString(R$string.day_monday), getContext().getString(R$string.day_tuesday), getContext().getString(R$string.day_wednesday), getContext().getString(R$string.day_thursday), getContext().getString(R$string.day_friday), getContext().getString(R$string.day_saturday), getContext().getString(R$string.day_sunday)}));
        WheelPicker wheelPicker = this.weekPicker;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weekPicker");
            wheelPicker = null;
        }
        wheelPicker.setData(this.weekData);
    }

    public final void setupSectionData(int maxSections) {
        List<String> list = this.startSectionData;
        list.clear();
        int i = 0;
        int i2 = 0;
        while (i2 < maxSections) {
            StringBuilder sb = new StringBuilder();
            sb.append(getContext().getString(R$string.section_prefix));
            i2++;
            sb.append(i2);
            sb.append(getContext().getString(R$string.section_suffix));
            list.add(sb.toString());
        }
        WheelPicker wheelPicker = this.startSectionPicker;
        WheelPicker wheelPicker2 = null;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startSectionPicker");
            wheelPicker = null;
        }
        wheelPicker.setData(this.startSectionData);
        List<String> list2 = this.endSectionData;
        list2.clear();
        while (i < maxSections) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getContext().getString(R$string.section_prefix));
            i++;
            sb2.append(i);
            sb2.append(getContext().getString(R$string.section_suffix));
            list2.add(sb2.toString());
        }
        WheelPicker wheelPicker3 = this.endSectionPicker;
        if (wheelPicker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endSectionPicker");
        } else {
            wheelPicker2 = wheelPicker3;
        }
        wheelPicker2.setData(this.endSectionData);
    }

    public final void setupPickerListeners() {
        WheelPicker wheelPicker = this.startSectionPicker;
        WheelPicker wheelPicker2 = null;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startSectionPicker");
            wheelPicker = null;
        }
        wheelPicker.setOnItemSelectedListener(new WheelPicker.OnItemSelectedListener() { // from class: com.tmall.campus.course.edit.section.SectionChooseDialog$$ExternalSyntheticLambda0
            @Override // com.tmall.campus.ui.widget.wheelpicker.WheelPicker.OnItemSelectedListener
            public final void onItemSelected(WheelPicker wheelPicker3, Object obj, int i) {
                SectionChooseDialog.setupPickerListeners$lambda$7(this.f$0, wheelPicker3, obj, i);
            }
        });
        WheelPicker wheelPicker3 = this.endSectionPicker;
        if (wheelPicker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endSectionPicker");
        } else {
            wheelPicker2 = wheelPicker3;
        }
        wheelPicker2.setOnItemSelectedListener(new WheelPicker.OnItemSelectedListener() { // from class: com.tmall.campus.course.edit.section.SectionChooseDialog$$ExternalSyntheticLambda1
            @Override // com.tmall.campus.ui.widget.wheelpicker.WheelPicker.OnItemSelectedListener
            public final void onItemSelected(WheelPicker wheelPicker4, Object obj, int i) {
                SectionChooseDialog.setupPickerListeners$lambda$8(this.f$0, wheelPicker4, obj, i);
            }
        });
    }

    public static final void setupPickerListeners$lambda$7(SectionChooseDialog this$0, WheelPicker wheelPicker, Object obj, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        WheelPicker wheelPicker2 = this$0.endSectionPicker;
        WheelPicker wheelPicker3 = null;
        if (wheelPicker2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endSectionPicker");
            wheelPicker2 = null;
        }
        if (wheelPicker2.getCurrentItemPosition() < i) {
            WheelPicker wheelPicker4 = this$0.endSectionPicker;
            if (wheelPicker4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("endSectionPicker");
            } else {
                wheelPicker3 = wheelPicker4;
            }
            wheelPicker3.setSelectedItemPosition(i, true);
        }
    }

    public static final void setupPickerListeners$lambda$8(SectionChooseDialog this$0, WheelPicker wheelPicker, Object obj, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        WheelPicker wheelPicker2 = this$0.startSectionPicker;
        WheelPicker wheelPicker3 = null;
        if (wheelPicker2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startSectionPicker");
            wheelPicker2 = null;
        }
        if (i < wheelPicker2.getCurrentItemPosition()) {
            WheelPicker wheelPicker4 = this$0.endSectionPicker;
            if (wheelPicker4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("endSectionPicker");
                wheelPicker4 = null;
            }
            WheelPicker wheelPicker5 = this$0.startSectionPicker;
            if (wheelPicker5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("startSectionPicker");
            } else {
                wheelPicker3 = wheelPicker5;
            }
            wheelPicker4.setSelectedItemPosition(wheelPicker3.getCurrentItemPosition(), true);
        }
    }

    public final void setupAtmosphericEffect() {
        WheelPicker wheelPicker = this.weekPicker;
        WheelPicker wheelPicker2 = null;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weekPicker");
            wheelPicker = null;
        }
        wheelPicker.setAtmospheric(true);
        WheelPicker wheelPicker3 = this.startSectionPicker;
        if (wheelPicker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startSectionPicker");
            wheelPicker3 = null;
        }
        wheelPicker3.setAtmospheric(true);
        WheelPicker wheelPicker4 = this.endSectionPicker;
        if (wheelPicker4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endSectionPicker");
        } else {
            wheelPicker2 = wheelPicker4;
        }
        wheelPicker2.setAtmospheric(true);
    }

    public final void loadCourseTimeData() {
        updateMaxSections(14);
    }

    public final void updateMaxSections(int maxSections) {
        setupSectionData(maxSections);
        applyInitialSelections(maxSections);
    }

    public final void applyInitialSelections(final int maxSections) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.tmall.campus.course.edit.section.SectionChooseDialog$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                SectionChooseDialog.applyInitialSelections$lambda$9(this.f$0, maxSections);
            }
        }, 100L);
    }

    public static final void applyInitialSelections$lambda$9(SectionChooseDialog this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        WheelPicker wheelPicker = this$0.weekPicker;
        WheelPicker wheelPicker2 = null;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weekPicker");
            wheelPicker = null;
        }
        wheelPicker.setSelectedItemPosition(RangesKt___RangesKt.coerceIn(this$0.initialWeek, 0, this$0.weekData.size() - 1));
        WheelPicker wheelPicker3 = this$0.startSectionPicker;
        if (wheelPicker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startSectionPicker");
            wheelPicker3 = null;
        }
        int i2 = i - 1;
        wheelPicker3.setSelectedItemPosition(RangesKt___RangesKt.coerceIn(this$0.initialStartSection, 0, i2));
        WheelPicker wheelPicker4 = this$0.endSectionPicker;
        if (wheelPicker4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endSectionPicker");
        } else {
            wheelPicker2 = wheelPicker4;
        }
        wheelPicker2.setSelectedItemPosition(RangesKt___RangesKt.coerceIn(this$0.initialEndSection, 0, i2));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        if (id == R$id.tv_cancel) {
            dismiss();
        } else if (id == R$id.tv_confirm) {
            handleConfirmClick();
        }
    }

    public final void handleConfirmClick() {
        List<String> list = this.weekData;
        WheelPicker wheelPicker = this.weekPicker;
        WheelPicker wheelPicker2 = null;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weekPicker");
            wheelPicker = null;
        }
        String str = list.get(wheelPicker.getCurrentItemPosition());
        List<String> list2 = this.startSectionData;
        WheelPicker wheelPicker3 = this.startSectionPicker;
        if (wheelPicker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startSectionPicker");
            wheelPicker3 = null;
        }
        String str2 = list2.get(wheelPicker3.getCurrentItemPosition());
        List<String> list3 = this.endSectionData;
        WheelPicker wheelPicker4 = this.endSectionPicker;
        if (wheelPicker4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endSectionPicker");
            wheelPicker4 = null;
        }
        String str3 = list3.get(wheelPicker4.getCurrentItemPosition());
        WheelPicker wheelPicker5 = this.weekPicker;
        if (wheelPicker5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weekPicker");
            wheelPicker5 = null;
        }
        int currentItemPosition = wheelPicker5.getCurrentItemPosition();
        WheelPicker wheelPicker6 = this.startSectionPicker;
        if (wheelPicker6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startSectionPicker");
            wheelPicker6 = null;
        }
        int currentItemPosition2 = wheelPicker6.getCurrentItemPosition();
        WheelPicker wheelPicker7 = this.endSectionPicker;
        if (wheelPicker7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endSectionPicker");
        } else {
            wheelPicker2 = wheelPicker7;
        }
        int currentItemPosition3 = wheelPicker2.getCurrentItemPosition();
        OnItemClickListener onItemClickListener = this.itemClickListener;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(str, str2, str3, currentItemPosition, currentItemPosition2, currentItemPosition3);
        }
        dismiss();
    }
}
