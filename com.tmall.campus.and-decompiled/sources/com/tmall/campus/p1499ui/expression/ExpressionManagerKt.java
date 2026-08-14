package com.tmall.campus.p1499ui.expression;

import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExpressionManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¨\u0006\u0005"}, m86443d2 = {"setExpressionText", "", "Landroid/widget/TextView;", "text", "", "campus_ui_release"}, m86444k = 2, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ExpressionManagerKt {
    public static final void setExpressionText(@NotNull TextView textView, @Nullable CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        ExpressionManager expressionManager = ExpressionManager.INSTANCE;
        expressionManager.replaceText(textView, expressionManager.filterInvisibleText(charSequence));
    }
}
