package com.fluid.afm;

import android.text.Layout;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.fluid.afm.utils.MDLogger;
import io.noties.markwon.image.AsyncDrawableSpan;

/* JADX INFO: loaded from: classes4.dex */
public class MarkdownAwareMovementMethod implements MovementMethod {
    private static final String TAG = "MarkdownAwareMovementMethod";
    private final MovementMethod wrapped;

    @NonNull
    public static MarkdownAwareMovementMethod wrap(@NonNull MovementMethod movementMethod) {
        return new MarkdownAwareMovementMethod(movementMethod);
    }

    @NonNull
    public static MarkdownAwareMovementMethod create() {
        return new MarkdownAwareMovementMethod(LinkMovementMethod.getInstance());
    }

    public static boolean handleCodeBlockTouchEvent(@NonNull TextView textView, @NonNull Spannable spannable, @NonNull MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int totalPaddingLeft = x - textView.getTotalPaddingLeft();
        int totalPaddingTop = y - textView.getTotalPaddingTop();
        int scrollX = totalPaddingLeft + textView.getScrollX();
        int scrollY = totalPaddingTop + textView.getScrollY();
        Layout layout = textView.getLayout();
        int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
        CodeBlockTitleSpan[] codeBlockTitleSpanArr = (CodeBlockTitleSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, CodeBlockTitleSpan.class);
        if (codeBlockTitleSpanArr.length == 0) {
            return false;
        }
        return codeBlockTitleSpanArr[0].handleClickEvent(textView, spannable, scrollX, scrollY);
    }

    public static boolean handleTableRowTouchEvent(@NonNull TextView textView, @NonNull Spannable spannable, @NonNull MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int totalPaddingLeft = x - textView.getTotalPaddingLeft();
        int totalPaddingTop = y - textView.getTotalPaddingTop();
        int scrollX = totalPaddingLeft + textView.getScrollX();
        int scrollY = totalPaddingTop + textView.getScrollY();
        Layout layout = textView.getLayout();
        int lineForVertical = layout.getLineForVertical(scrollY);
        int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, scrollX);
        TableBlockTitleBlockSpan[] tableBlockTitleBlockSpanArr = (TableBlockTitleBlockSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, TableBlockTitleBlockSpan.class);
        if (tableBlockTitleBlockSpanArr.length == 0) {
            return false;
        }
        MDLogger.m55712d(TAG, "handleTableRowTouchEvent length:" + tableBlockTitleBlockSpanArr.length + ",line:" + lineForVertical + ",off:" + offsetForHorizontal + ",x:" + scrollX + ",y:" + scrollY);
        return tableBlockTitleBlockSpanArr[0].handleClickEvent(textView, spannable, scrollX, scrollY);
    }

    public MarkdownAwareMovementMethod(@NonNull MovementMethod movementMethod) {
        this.wrapped = movementMethod;
    }

    @Override // android.text.method.MovementMethod
    public void initialize(TextView textView, Spannable spannable) {
        this.wrapped.initialize(textView, spannable);
    }

    @Override // android.text.method.MovementMethod
    public boolean onKeyDown(TextView textView, Spannable spannable, int i, KeyEvent keyEvent) {
        return this.wrapped.onKeyDown(textView, spannable, i, keyEvent);
    }

    @Override // android.text.method.MovementMethod
    public boolean onKeyUp(TextView textView, Spannable spannable, int i, KeyEvent keyEvent) {
        return this.wrapped.onKeyUp(textView, spannable, i, keyEvent);
    }

    @Override // android.text.method.MovementMethod
    public boolean onKeyOther(TextView textView, Spannable spannable, KeyEvent keyEvent) {
        return this.wrapped.onKeyOther(textView, spannable, keyEvent);
    }

    @Override // android.text.method.MovementMethod
    public void onTakeFocus(TextView textView, Spannable spannable, int i) {
        this.wrapped.onTakeFocus(textView, spannable, i);
    }

    @Override // android.text.method.MovementMethod
    public boolean onTrackballEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        return this.wrapped.onTrackballEvent(textView, spannable, motionEvent);
    }

    @Override // android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        return this.wrapped.onTouchEvent(textView, spannable, motionEvent) || handleTableRowTouchEvent(textView, spannable, motionEvent) || handleCodeBlockTouchEvent(textView, spannable, motionEvent) || handleImageTouchEvent(textView, spannable, motionEvent);
    }

    private boolean handleImageTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int totalPaddingLeft = x - textView.getTotalPaddingLeft();
        int totalPaddingTop = y - textView.getTotalPaddingTop();
        int scrollX = totalPaddingLeft + textView.getScrollX();
        int scrollY = totalPaddingTop + textView.getScrollY();
        Layout layout = textView.getLayout();
        int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
        AsyncDrawableSpan[] asyncDrawableSpanArr = (AsyncDrawableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, AsyncDrawableSpan.class);
        if (asyncDrawableSpanArr.length == 0) {
            return false;
        }
        for (AsyncDrawableSpan asyncDrawableSpan : asyncDrawableSpanArr) {
            if (asyncDrawableSpan.getTop() <= scrollY && asyncDrawableSpan.getBottom() >= scrollY) {
                asyncDrawableSpan.click();
            }
        }
        return false;
    }

    @Override // android.text.method.MovementMethod
    public boolean onGenericMotionEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        return this.wrapped.onGenericMotionEvent(textView, spannable, motionEvent);
    }

    @Override // android.text.method.MovementMethod
    public boolean canSelectArbitrarily() {
        return this.wrapped.canSelectArbitrarily();
    }
}
