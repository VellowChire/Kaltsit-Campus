package com.tmall.campus.p1499ui.widget.dialog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.R$style;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DialogExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001ab\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¨\u0006\r"}, m86443d2 = {"showAlertDialog", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "title", "", "content", "", "positiveText", "negativeText", "positiveCallback", "Lkotlin/Function0;", "negativeCallback", "campus_ui_release"}, m86444k = 2, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class DialogExtensionsKt {
    public static /* synthetic */ void showAlertDialog$default(Context context, String str, CharSequence charSequence, String str2, String str3, Function0 function0, Function0 function02, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            charSequence = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        if ((i & 32) != 0) {
            function0 = null;
        }
        if ((i & 64) != 0) {
            function02 = null;
        }
        showAlertDialog(context, str, charSequence, str2, str3, function0, function02);
    }

    public static final void showAlertDialog(@NotNull Context context, @Nullable String str, @Nullable CharSequence charSequence, @Nullable String str2, @Nullable String str3, @Nullable final Function0<Unit> function0, @Nullable final Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(context, "context");
        AlertDialog.Builder builder = new AlertDialog.Builder(context, R$style.Dialog);
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.dialog_base_confirm, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_dialog_title);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.tv_dialog_content);
        TextView textView3 = (TextView) viewInflate.findViewById(R$id.tv_positive);
        TextView textView4 = (TextView) viewInflate.findViewById(R$id.tv_negative);
        if (str != null && !StringsKt__StringsJVMKt.isBlank(str)) {
            textView.setText(str);
        } else {
            Intrinsics.checkNotNull(textView);
            ViewExtensionsKt.gone(textView);
        }
        if (charSequence != null && !StringsKt__StringsJVMKt.isBlank(charSequence)) {
            textView2.setText(charSequence);
        } else {
            Intrinsics.checkNotNull(textView2);
            ViewExtensionsKt.gone(textView2);
        }
        if (str2 != null && !StringsKt__StringsJVMKt.isBlank(str2)) {
            textView3.setText(str2);
        } else {
            Intrinsics.checkNotNull(textView3);
            ViewExtensionsKt.gone(textView3);
        }
        if (str3 != null && !StringsKt__StringsJVMKt.isBlank(str3)) {
            textView4.setText(str3);
        } else {
            Intrinsics.checkNotNull(textView4);
            ViewExtensionsKt.gone(textView4);
        }
        builder.setView(viewInflate);
        builder.setCancelable(true);
        final AlertDialog alertDialogCreate = builder.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.ui.widget.dialog.DialogExtensionsKt$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogExtensionsKt.showAlertDialog$lambda$0(function0, alertDialogCreate, view);
            }
        });
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.ui.widget.dialog.DialogExtensionsKt$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogExtensionsKt.showAlertDialog$lambda$1(function02, alertDialogCreate, view);
            }
        });
        alertDialogCreate.show();
    }

    public static final void showAlertDialog$lambda$0(Function0 function0, AlertDialog alertDialog, View view) {
        Intrinsics.checkNotNullParameter(alertDialog, "$alertDialog");
        if (function0 != null) {
            function0.invoke();
        }
        alertDialog.dismiss();
    }

    public static final void showAlertDialog$lambda$1(Function0 function0, AlertDialog alertDialog, View view) {
        Intrinsics.checkNotNullParameter(alertDialog, "$alertDialog");
        if (function0 != null) {
            function0.invoke();
        }
        alertDialog.dismiss();
    }
}
