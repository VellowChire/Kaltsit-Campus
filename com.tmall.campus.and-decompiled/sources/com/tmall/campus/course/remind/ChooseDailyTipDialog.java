package com.tmall.campus.course.remind;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.anythink.core.common.p119f.C4576a;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.R$style;
import com.tmall.campus.p1499ui.widget.wheelpicker.WheelPicker;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ChooseDailyTipDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0018B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00122\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\b\u0010\u0017\u001a\u00020\u0012H\u0002R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/course/remind/ChooseDailyTipDialog;", "Landroid/app/Dialog;", "Landroid/view/View$OnClickListener;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "collageList", "", "", "collageWheel", "Lcom/tmall/campus/ui/widget/wheelpicker/WheelPicker;", "collageWheel3", "collageWheel3List", "onDialogClickListener", "Lcom/tmall/campus/course/remind/ChooseDailyTipDialog$OnDialogClickListener;", "yearList", "yearWheel", WeexContainerFragment.KEY_INIT_DATA, "", AtomString.ATOM_EXT_onClick, "view", "Landroid/view/View;", "setOnDialogClickListener", "setupWindowAttributes", "OnDialogClickListener", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ChooseDailyTipDialog extends Dialog implements View.OnClickListener {

    @NotNull
    public final List<String> collageList;

    @NotNull
    public final WheelPicker collageWheel;

    @NotNull
    public final WheelPicker collageWheel3;

    @NotNull
    public final List<String> collageWheel3List;

    @Nullable
    public OnDialogClickListener onDialogClickListener;

    @NotNull
    public final List<String> yearList;

    @NotNull
    public final WheelPicker yearWheel;

    /* JADX INFO: compiled from: ChooseDailyTipDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J \u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H&¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/course/remind/ChooseDailyTipDialog$OnDialogClickListener;", "", "onDismiss", "", "onEnsure", C4576a.a.f11999k, "", C4576a.a.f12000l, "minu", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnDialogClickListener {
        void onDismiss();

        void onEnsure(int day, int hour, int minu);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseDailyTipDialog(@NotNull Context context) {
        super(context, R$style.BottomSheetDialog);
        Intrinsics.checkNotNullParameter(context, "context");
        this.yearList = new ArrayList();
        this.collageList = new ArrayList();
        this.collageWheel3List = new ArrayList();
        setContentView(R$layout.dialog_choose_dailytip);
        setupWindowAttributes();
        findViewById(R$id.cancelTv).setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.remind.ChooseDailyTipDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChooseDailyTipDialog._init_$lambda$0(this.f$0, view);
            }
        });
        findViewById(R$id.ensureTv).setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.remind.ChooseDailyTipDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChooseDailyTipDialog._init_$lambda$1(this.f$0, view);
            }
        });
        View viewFindViewById = findViewById(R$id.yearWheel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.yearWheel = (WheelPicker) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.collageWheel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.collageWheel = (WheelPicker) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.collageWheel3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.collageWheel3 = (WheelPicker) viewFindViewById3;
        initData();
    }

    public final void setOnDialogClickListener(@Nullable OnDialogClickListener onDialogClickListener) {
        this.onDialogClickListener = onDialogClickListener;
    }

    public static final void _init_$lambda$0(ChooseDailyTipDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "view");
        this$0.onClick(view);
    }

    public static final void _init_$lambda$1(ChooseDailyTipDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "view");
        this$0.onClick(view);
    }

    public final void initData() {
        this.yearList.add("前一天");
        this.yearList.add("当天");
        this.yearWheel.setData(this.yearList);
        this.yearWheel.setItemSpace(100);
        for (int i = 0; i < 24; i++) {
            List<String> list = this.collageList;
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append((char) 26102);
            list.add(sb.toString());
        }
        this.collageWheel.setData(this.collageList);
        this.collageWheel.setItemSpace(100);
        for (int i2 = 0; i2 < 60; i2++) {
            List<String> list2 = this.collageWheel3List;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i2);
            sb2.append((char) 20998);
            list2.add(sb2.toString());
        }
        this.collageWheel3.setData(this.collageWheel3List);
        this.collageWheel3.setItemSpace(100);
    }

    public final void setupWindowAttributes() {
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setWindowAnimations(R$style.BottomDialogAnimation);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            attributes.gravity = 80;
            attributes.horizontalMargin = 0.0f;
            attributes.verticalMargin = 0.0f;
            window.setAttributes(attributes);
            window.getDecorView().setPadding(0, 0, 0, 0);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View view) {
        OnDialogClickListener onDialogClickListener;
        Intrinsics.checkNotNullParameter(view, "view");
        if (R$id.cancelTv == view.getId()) {
            OnDialogClickListener onDialogClickListener2 = this.onDialogClickListener;
            if (onDialogClickListener2 != null) {
                onDialogClickListener2.onDismiss();
                return;
            }
            return;
        }
        if (R$id.ensureTv != view.getId() || (onDialogClickListener = this.onDialogClickListener) == null) {
            return;
        }
        onDialogClickListener.onEnsure(this.yearWheel.getCurrentItemPosition(), this.collageWheel.getCurrentItemPosition(), this.collageWheel3.getCurrentItemPosition());
    }
}
