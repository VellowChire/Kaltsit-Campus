package com.p1574uc.webview.export.extension;

import android.graphics.Point;
import android.graphics.Rect;
import com.p1574uc.webview.base.IExtender;
import com.p1574uc.webview.base.annotations.Api;
import com.p1574uc.webview.internal.interfaces.ITextSelectionExtension;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public class TextSelectionExtension {
    private ITextSelectionExtension mTextSelectionExtension;

    /* JADX INFO: compiled from: U4Source */
    @Api
    public static class TextSelectionClient implements IExtender {
        @Override // com.p1574uc.webview.base.IExtender
        public Object invoke(int i, Object[] objArr) {
            return null;
        }

        public boolean needCustomMenu() {
            return false;
        }

        public boolean onSearchClicked(String str) {
            return false;
        }

        public boolean onShareClicked(String str) {
            return false;
        }

        public void onUpdateMenuPosition(Point point, Point point2, Rect rect, Rect rect2) {
        }

        public boolean shouldShowSearchItem() {
            return true;
        }

        public boolean shouldShowShareItem() {
            return true;
        }

        public void showSelectionMenu(boolean z) {
        }
    }

    public TextSelectionExtension(ITextSelectionExtension iTextSelectionExtension) {
        this.mTextSelectionExtension = iTextSelectionExtension;
    }

    public void setTextSelectionClient(TextSelectionClient textSelectionClient) {
        this.mTextSelectionExtension.setTextSelectionClient(textSelectionClient);
    }

    public boolean selectText() {
        return this.mTextSelectionExtension.selectText();
    }

    public void selectAll() {
        this.mTextSelectionExtension.selectAll();
    }

    public void expandSelection() {
        this.mTextSelectionExtension.expandSelection();
    }

    public void selectionDone() {
        this.mTextSelectionExtension.selectionDone();
    }

    public String getSelection() {
        return this.mTextSelectionExtension.getSelection();
    }

    public void paste(String str) {
        this.mTextSelectionExtension.paste(str);
    }
}
