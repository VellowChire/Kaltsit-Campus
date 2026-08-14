package com.taobao.android.dinamicx.view.richtext.node;

import android.text.Spanned;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface RichTextNode {

    public interface OnLinkTapListener {
        void onLinkTap(String str);
    }

    public interface OnLongPressListener {
        boolean onLongPress(String str);
    }

    public interface OnLongTapListener {
        void onLongTap();
    }

    public interface OnTapListener {
        void onTap();
    }

    @NonNull
    String getText();

    Spanned toSpanned(boolean z);

    @NonNull
    List<Object> toSpans();

    @NonNull
    List<Object> toSpans(boolean z);
}
