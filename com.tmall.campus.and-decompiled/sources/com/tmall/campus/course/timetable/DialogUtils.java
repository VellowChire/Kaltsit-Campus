package com.tmall.campus.course.timetable;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.google.android.material.timepicker.TimeModel;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.widget.wheelpicker.WheelPicker;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: DialogUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0014\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0012¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00182\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010 ¨\u0006#"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/DialogUtils;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "layoutResId", "Landroid/app/Dialog;", "createBottomDialog", "(Landroid/content/Context;I)Landroid/app/Dialog;", MUSConstants.ARIA_ROLE_DIALOG, "titleResId", "", "title", "", "setDialogTitle", "(Landroid/app/Dialog;ILjava/lang/String;)V", "cancelButtonId", "confirmButtonId", "Lkotlin/Function0;", "onConfirm", "setupDialogButtons", "(Landroid/app/Dialog;IILkotlin/jvm/functions/Function0;)V", "Lcom/tmall/campus/ui/widget/wheelpicker/WheelPicker;", "wheelPicker", "", "data", "selectedIndex", "setupWheelPicker", "(Lcom/tmall/campus/ui/widget/wheelpicker/WheelPicker;Ljava/util/List;I)V", "minValue", "maxValue", "createTimePickerData", "(II)Ljava/util/List;", "<init>", "()V", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nDialogUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogUtils.kt\ncom/tmall/campus/course/timetable/DialogUtils\n+ 2 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,92:1\n27#2:93\n1549#3:94\n1620#3,3:95\n1549#3:98\n1620#3,3:99\n*S KotlinDebug\n*F\n+ 1 DialogUtils.kt\ncom/tmall/campus/course/timetable/DialogUtils\n*L\n28#1:93\n83#1:94\n83#1:95,3\n90#1:98\n90#1:99,3\n*E\n"})
public final class DialogUtils {

    @NotNull
    public static final DialogUtils INSTANCE = new DialogUtils();

    @NotNull
    public final Dialog createBottomDialog(@NotNull Context context, int layoutResId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Dialog dialog = new Dialog(context);
        dialog.setContentView(layoutResId);
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
        }
        return dialog;
    }

    public final void setDialogTitle(@NotNull Dialog dialog, int titleResId, @NotNull String title) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(title, "title");
        TextView textView = (TextView) dialog.findViewById(titleResId);
        if (textView == null) {
            return;
        }
        textView.setText(title);
    }

    public final void setupDialogButtons(@NotNull final Dialog dialog, int cancelButtonId, int confirmButtonId, @NotNull final Function0<Unit> onConfirm) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        TextView textView = (TextView) dialog.findViewById(cancelButtonId);
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.timetable.DialogUtils$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DialogUtils.setupDialogButtons$lambda$2(dialog, view);
                }
            });
        }
        TextView textView2 = (TextView) dialog.findViewById(confirmButtonId);
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.timetable.DialogUtils$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DialogUtils.setupDialogButtons$lambda$3(onConfirm, dialog, view);
                }
            });
        }
    }

    public static final void setupDialogButtons$lambda$2(Dialog dialog, View view) {
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        dialog.dismiss();
    }

    public static final void setupDialogButtons$lambda$3(Function0 onConfirm, Dialog dialog, View view) {
        Intrinsics.checkNotNullParameter(onConfirm, "$onConfirm");
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        onConfirm.invoke();
        dialog.dismiss();
    }

    public static /* synthetic */ void setupWheelPicker$default(DialogUtils dialogUtils, WheelPicker wheelPicker, List list, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        dialogUtils.setupWheelPicker(wheelPicker, list, i);
    }

    public final void setupWheelPicker(@NotNull final WheelPicker wheelPicker, @NotNull final List<String> data, final int selectedIndex) {
        Intrinsics.checkNotNullParameter(wheelPicker, "wheelPicker");
        Intrinsics.checkNotNullParameter(data, "data");
        wheelPicker.setData(data);
        wheelPicker.post(new Runnable() { // from class: com.tmall.campus.course.timetable.DialogUtils$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                DialogUtils.setupWheelPicker$lambda$4(wheelPicker, selectedIndex, data);
            }
        });
    }

    public static final void setupWheelPicker$lambda$4(WheelPicker wheelPicker, int i, List data) {
        Intrinsics.checkNotNullParameter(wheelPicker, "$wheelPicker");
        Intrinsics.checkNotNullParameter(data, "$data");
        wheelPicker.setSelectedItemPosition(RangesKt___RangesKt.coerceIn(i, 0, data.size() - 1));
    }

    @NotNull
    public final List<String> createTimePickerData(int minValue, int maxValue) {
        IntRange intRange = new IntRange(minValue, maxValue);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(iNextInt)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            arrayList.add(str);
        }
        return arrayList;
    }
}
