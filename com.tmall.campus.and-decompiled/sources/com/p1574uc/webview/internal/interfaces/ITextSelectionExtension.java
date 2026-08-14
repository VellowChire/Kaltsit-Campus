package com.p1574uc.webview.internal.interfaces;

import com.p1574uc.webview.base.IExtender;
import com.p1574uc.webview.base.annotations.Interface;
import com.p1574uc.webview.export.extension.TextSelectionExtension;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Interface
public interface ITextSelectionExtension extends IExtender {
    void expandSelection();

    String getSelection();

    void paste(String str);

    void selectAll();

    boolean selectText();

    void selectionDone();

    void setTextSelectionClient(TextSelectionExtension.TextSelectionClient textSelectionClient);
}
