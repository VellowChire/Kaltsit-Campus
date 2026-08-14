package com.tmall.campus.p1499ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.widget.CleanableEditText;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CleanableSearchEditText.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00152\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010\u0018J\u000e\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0017J\u0018\u0010\u001b\u001a\u00020\u000b2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nJ\u000e\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001eR\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/CleanableSearchEditText;", "Landroid/widget/LinearLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "cetInput", "Lcom/tmall/campus/ui/widget/CleanableEditText;", "onKeyboardSearchListener", "Lkotlin/Function0;", "", "getOnKeyboardSearchListener", "()Lkotlin/jvm/functions/Function0;", "setOnKeyboardSearchListener", "(Lkotlin/jvm/functions/Function0;)V", "tvSearch", "Landroid/widget/TextView;", "initView", "setHint", "hint", "", "hintColor", "", "(Ljava/lang/String;Ljava/lang/Integer;)V", "setMaxLen", "maxLen", "setSearchButtonOnClick", "listener", "setTextChangeListener", "Lcom/tmall/campus/ui/widget/CleanableEditText$EditTextChangeListener;", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CleanableSearchEditText extends LinearLayout {
    public CleanableEditText cetInput;

    @Nullable
    public Function0<Unit> onKeyboardSearchListener;
    public TextView tvSearch;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanableSearchEditText(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    @Nullable
    public final Function0<Unit> getOnKeyboardSearchListener() {
        return this.onKeyboardSearchListener;
    }

    public final void setOnKeyboardSearchListener(@Nullable Function0<Unit> function0) {
        this.onKeyboardSearchListener = function0;
    }

    public final void setTextChangeListener(@NotNull CleanableEditText.EditTextChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CleanableEditText cleanableEditText = this.cetInput;
        if (cleanableEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cetInput");
            cleanableEditText = null;
        }
        cleanableEditText.setTextChangeListener(listener);
    }

    public final void setHint(@NotNull String hint, @ColorRes @Nullable Integer hintColor) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        CleanableEditText cleanableEditText = this.cetInput;
        if (cleanableEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cetInput");
            cleanableEditText = null;
        }
        cleanableEditText.setHint(hint, hintColor);
    }

    public final void setMaxLen(int maxLen) {
        CleanableEditText cleanableEditText = this.cetInput;
        if (cleanableEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cetInput");
            cleanableEditText = null;
        }
        cleanableEditText.setMaxLen(maxLen);
    }

    public final void setSearchButtonOnClick(@Nullable final Function0<Unit> listener) {
        TextView textView = null;
        if (listener == null) {
            TextView textView2 = this.tvSearch;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSearch");
            } else {
                textView = textView2;
            }
            ViewExtensionsKt.gone(textView);
            return;
        }
        TextView textView3 = this.tvSearch;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSearch");
            textView3 = null;
        }
        ViewExtensionsKt.visible(textView3);
        TextView textView4 = this.tvSearch;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSearch");
        } else {
            textView = textView4;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.CleanableSearchEditText.setSearchButtonOnClick.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                CleanableEditText cleanableEditText = CleanableSearchEditText.this.cetInput;
                if (cleanableEditText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cetInput");
                    cleanableEditText = null;
                }
                cleanableEditText.enableCleanBtn(false);
                listener.invoke();
            }
        });
    }

    public final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_cleanable_search_edittext, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.cet_input);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.cetInput = (CleanableEditText) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_search);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.tvSearch = textView;
        CleanableEditText cleanableEditText = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSearch");
            textView = null;
        }
        textView.setEnabled(false);
        CleanableEditText cleanableEditText2 = this.cetInput;
        if (cleanableEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cetInput");
            cleanableEditText2 = null;
        }
        cleanableEditText2.setOnTextEmptyListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.ui.widget.CleanableSearchEditText$initView$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                TextView textView2 = this.this$0.tvSearch;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvSearch");
                    textView2 = null;
                }
                textView2.setEnabled(!z);
            }
        });
        CleanableEditText cleanableEditText3 = this.cetInput;
        if (cleanableEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cetInput");
        } else {
            cleanableEditText = cleanableEditText3;
        }
        cleanableEditText.setOnKeyboardSearchListener(new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.CleanableSearchEditText$initView$1$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Function0<Unit> onKeyboardSearchListener = this.this$0.getOnKeyboardSearchListener();
                if (onKeyboardSearchListener != null) {
                    onKeyboardSearchListener.invoke();
                }
            }
        });
    }
}
