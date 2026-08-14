package com.tmall.campus.course.semester;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.R$style;
import com.tmall.campus.p1499ui.widget.wheelpicker.WheelPicker;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SemesterManageDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0015\u001a\u00020\u000eH\u0002J\b\u0010\u0016\u001a\u00020\u000eH\u0002J\b\u0010\u0017\u001a\u00020\u000eH\u0002J\b\u0010\u0018\u001a\u00020\u000eH\u0002J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u000eH\u0002J>\u0010\u001d\u001a\u00020\u000e26\u0010\u001e\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\u0007J\b\u0010\u001f\u001a\u00020\u000eH\u0002J\b\u0010 \u001a\u00020\u000eH\u0002R@\u0010\u0006\u001a4\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/course/semester/SemesterManageDialog;", "Landroid/app/Dialog;", "Landroid/view/View$OnClickListener;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "onChooseListener", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "year", "", "term", "", "termData", "", "termPicker", "Lcom/tmall/campus/ui/widget/wheelpicker/WheelPicker;", "yearData", "yearPicker", "handleConfirmClick", "initializeData", "initializeDialog", "initializeViews", AtomString.ATOM_EXT_onClick, "view", "Landroid/view/View;", "setDefaultValues", "setOnChooseListener", "listener", "setupClickListeners", "setupPicker", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SemesterManageDialog extends Dialog implements View.OnClickListener {

    @Nullable
    public Function2<? super String, ? super Integer, Unit> onChooseListener;

    @NotNull
    public final List<String> termData;
    public WheelPicker termPicker;

    @NotNull
    public final List<String> yearData;
    public WheelPicker yearPicker;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SemesterManageDialog(@NotNull Context context) {
        super(context, R$style.BottomSheetDialog);
        Intrinsics.checkNotNullParameter(context, "context");
        this.yearData = CollectionsKt__CollectionsKt.mutableListOf("2018-2019", "2019-2020", "2020-2021", "2021-2022", "2022-2023", "2023-2024", "2024-2025", "2025-2026", "2026-2027", "2027-2028", "2028-2029", "2029-2030", "2030-2031");
        this.termData = CollectionsKt__CollectionsKt.mutableListOf("第1学期", "第2学期", "第3学期");
        initializeDialog();
        initializeViews();
        initializeData();
        setupClickListeners();
    }

    public final void initializeDialog() {
        setContentView(R$layout.dialog_semester_create);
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
        View viewFindViewById = findViewById(R$id.year_wp);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.yearPicker = (WheelPicker) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.term_wp);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.termPicker = (WheelPicker) viewFindViewById2;
    }

    public final void initializeData() {
        setupPicker();
        WheelPicker wheelPicker = this.yearPicker;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yearPicker");
            wheelPicker = null;
        }
        wheelPicker.post(new Runnable() { // from class: com.tmall.campus.course.semester.SemesterManageDialog$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SemesterManageDialog.initializeData$lambda$2(this.f$0);
            }
        });
    }

    public static final void initializeData$lambda$2(SemesterManageDialog this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setDefaultValues();
    }

    public final void setupClickListeners() {
        findViewById(R$id.tv_cancel).setOnClickListener(this);
        findViewById(R$id.tv_confirm).setOnClickListener(this);
    }

    public final void setupPicker() {
        WheelPicker wheelPicker = this.yearPicker;
        WheelPicker wheelPicker2 = null;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yearPicker");
            wheelPicker = null;
        }
        wheelPicker.setData(this.yearData);
        WheelPicker wheelPicker3 = this.termPicker;
        if (wheelPicker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("termPicker");
            wheelPicker3 = null;
        }
        wheelPicker3.setData(this.termData);
        WheelPicker wheelPicker4 = this.yearPicker;
        if (wheelPicker4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yearPicker");
            wheelPicker4 = null;
        }
        wheelPicker4.setAtmospheric(true);
        WheelPicker wheelPicker5 = this.termPicker;
        if (wheelPicker5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("termPicker");
        } else {
            wheelPicker2 = wheelPicker5;
        }
        wheelPicker2.setAtmospheric(true);
    }

    public final void setDefaultValues() {
        String string;
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2) + 1;
        int i3 = (i2 < 7 || (i2 == 7 && calendar.get(5) < 1)) ? 1 : 0;
        if (i3 != 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(i - 1);
            sb.append('-');
            sb.append(i);
            string = sb.toString();
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i);
            sb2.append('-');
            sb2.append(i + 1);
            string = sb2.toString();
        }
        int iIndexOf = this.yearData.indexOf(string);
        WheelPicker wheelPicker = null;
        if (iIndexOf >= 0) {
            WheelPicker wheelPicker2 = this.yearPicker;
            if (wheelPicker2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("yearPicker");
                wheelPicker2 = null;
            }
            wheelPicker2.setSelectedItemPosition(iIndexOf);
        }
        WheelPicker wheelPicker3 = this.termPicker;
        if (wheelPicker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("termPicker");
        } else {
            wheelPicker = wheelPicker3;
        }
        wheelPicker.setSelectedItemPosition(i3);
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
        List<String> list = this.yearData;
        WheelPicker wheelPicker = this.yearPicker;
        WheelPicker wheelPicker2 = null;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yearPicker");
            wheelPicker = null;
        }
        String str = list.get(wheelPicker.getCurrentItemPosition());
        Function2<? super String, ? super Integer, Unit> function2 = this.onChooseListener;
        if (function2 != null) {
            WheelPicker wheelPicker3 = this.termPicker;
            if (wheelPicker3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("termPicker");
            } else {
                wheelPicker2 = wheelPicker3;
            }
            function2.mo86887invoke(str, Integer.valueOf(wheelPicker2.getCurrentItemPosition() + 1));
        }
        dismiss();
    }

    public final void setOnChooseListener(@NotNull Function2<? super String, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onChooseListener = listener;
    }
}
