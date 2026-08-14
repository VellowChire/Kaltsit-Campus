package com.tmall.campus.p1499ui.widget.dialog;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IDialogInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u00020\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/IDialogInterceptor;", "", "Lcom/tmall/campus/ui/widget/dialog/DialogChain;", "chain", "", "intercept", "(Lcom/tmall/campus/ui/widget/dialog/DialogChain;)V", "", "getDismissed", "()Z", "setDismissed", "(Z)V", "dismissed", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public interface IDialogInterceptor {
    boolean getDismissed();

    void intercept(@NotNull DialogChain chain);
}
