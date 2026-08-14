package com.tmall.campus.p1499ui.widget;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.inputfilter.LengthFilter;
import com.tmall.campus.p1499ui.util.Resource;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CleanableEditText.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001(B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u001b\u001a\u00020\u000fH\u0002J\u000e\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u0016J\u0010\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u001f\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020!2\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010#¢\u0006\u0002\u0010$J\u000e\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020#J\u000e\u0010'\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R(\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006)"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/CleanableEditText;", "Landroid/widget/LinearLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "etSearch", "Landroid/widget/EditText;", "ivClean", "Landroid/widget/ImageView;", "listener", "Lcom/tmall/campus/ui/widget/CleanableEditText$EditTextChangeListener;", "onKeyboardSearchListener", "Lkotlin/Function0;", "", "getOnKeyboardSearchListener", "()Lkotlin/jvm/functions/Function0;", "setOnKeyboardSearchListener", "(Lkotlin/jvm/functions/Function0;)V", "onTextEmptyListener", "Lkotlin/Function1;", "", "getOnTextEmptyListener", "()Lkotlin/jvm/functions/Function1;", "setOnTextEmptyListener", "(Lkotlin/jvm/functions/Function1;)V", "cleanText", "enableCleanBtn", "show", "initView", "setHint", "hint", "", "hintColor", "", "(Ljava/lang/String;Ljava/lang/Integer;)V", "setMaxLen", "maxLen", "setTextChangeListener", "EditTextChangeListener", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCleanableEditText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CleanableEditText.kt\ncom/tmall/campus/ui/widget/CleanableEditText\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,109:1\n1#2:110\n37#3,2:111\n*S KotlinDebug\n*F\n+ 1 CleanableEditText.kt\ncom/tmall/campus/ui/widget/CleanableEditText\n*L\n54#1:111,2\n*E\n"})
public final class CleanableEditText extends LinearLayout {
    public EditText etSearch;
    public ImageView ivClean;

    @Nullable
    public EditTextChangeListener listener;

    @Nullable
    public Function0<Unit> onKeyboardSearchListener;

    @Nullable
    public Function1<? super Boolean, Unit> onTextEmptyListener;

    /* JADX INFO: compiled from: CleanableEditText.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u001a\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/CleanableEditText$EditTextChangeListener;", "", "afterTextChanged", "", "s", "", "beforeTextChanged", "onTextChanged", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface EditTextChangeListener {
        void afterTextChanged(@Nullable String s);

        void beforeTextChanged(@Nullable String s);

        void onTextChanged(@Nullable String s, int count);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanableEditText(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    @Nullable
    public final Function1<Boolean, Unit> getOnTextEmptyListener() {
        return this.onTextEmptyListener;
    }

    public final void setOnTextEmptyListener(@Nullable Function1<? super Boolean, Unit> function1) {
        this.onTextEmptyListener = function1;
    }

    @Nullable
    public final Function0<Unit> getOnKeyboardSearchListener() {
        return this.onKeyboardSearchListener;
    }

    public final void setOnKeyboardSearchListener(@Nullable Function0<Unit> function0) {
        this.onKeyboardSearchListener = function0;
    }

    public final void setTextChangeListener(@NotNull EditTextChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void cleanText() {
        EditText editText = this.etSearch;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            editText = null;
        }
        editText.setText("");
    }

    public final void setHint(@NotNull String hint, @ColorRes @Nullable Integer hintColor) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        EditText editText = this.etSearch;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            editText = null;
        }
        editText.setHint(hint);
        if (hintColor != null) {
            int iIntValue = hintColor.intValue();
            EditText editText3 = this.etSearch;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            } else {
                editText2 = editText3;
            }
            editText2.setHintTextColor(Resource.INSTANCE.getColor(iIntValue));
        }
    }

    public final void setMaxLen(int maxLen) {
        LengthFilter lengthFilter = new LengthFilter(maxLen);
        EditText editText = this.etSearch;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            editText = null;
        }
        InputFilter[] filters = editText.getFilters();
        Intrinsics.checkNotNull(filters);
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) ArraysKt___ArraysJvmKt.asList(filters));
        mutableList.add(lengthFilter);
        EditText editText3 = this.etSearch;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
        } else {
            editText2 = editText3;
        }
        editText2.setFilters((InputFilter[]) mutableList.toArray(new InputFilter[0]));
    }

    public final void enableCleanBtn(boolean show) {
        ImageView imageView = null;
        if (show) {
            ImageView imageView2 = this.ivClean;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivClean");
            } else {
                imageView = imageView2;
            }
            ViewExtensionsKt.visible(imageView);
            return;
        }
        ImageView imageView3 = this.ivClean;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClean");
        } else {
            imageView = imageView3;
        }
        ViewExtensionsKt.gone(imageView);
    }

    public final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_cleanable_edittext, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.et_search);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.etSearch = (EditText) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.iv_clean);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById2;
        this.ivClean = imageView;
        EditText editText = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClean");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.ui.widget.CleanableEditText$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CleanableEditText.initView$lambda$1(this.f$0, view);
            }
        });
        EditText editText2 = this.etSearch;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            editText2 = null;
        }
        editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.tmall.campus.ui.widget.CleanableEditText$$ExternalSyntheticLambda1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                CleanableEditText.initView$lambda$2(this.f$0, view, z);
            }
        });
        EditText editText3 = this.etSearch;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            editText3 = null;
        }
        editText3.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.tmall.campus.ui.widget.CleanableEditText$$ExternalSyntheticLambda2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return CleanableEditText.initView$lambda$3(this.f$0, textView, i, keyEvent);
            }
        });
        EditText editText4 = this.etSearch;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
        } else {
            editText = editText4;
        }
        editText.addTextChangedListener(new TextWatcher() { // from class: com.tmall.campus.ui.widget.CleanableEditText.initView.4
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence s, int start, int count, int after) {
                EditTextChangeListener editTextChangeListener = CleanableEditText.this.listener;
                if (editTextChangeListener != null) {
                    editTextChangeListener.beforeTextChanged(String.valueOf(s));
                }
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence s, int start, int before, int count) {
                EditTextChangeListener editTextChangeListener = CleanableEditText.this.listener;
                if (editTextChangeListener != null) {
                    editTextChangeListener.onTextChanged(String.valueOf(s), count);
                }
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                ImageView imageView2 = null;
                if (String.valueOf(s).length() == 0) {
                    Function1<Boolean, Unit> onTextEmptyListener = CleanableEditText.this.getOnTextEmptyListener();
                    if (onTextEmptyListener != null) {
                        onTextEmptyListener.invoke(Boolean.TRUE);
                    }
                    ImageView imageView3 = CleanableEditText.this.ivClean;
                    if (imageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivClean");
                    } else {
                        imageView2 = imageView3;
                    }
                    ViewExtensionsKt.gone(imageView2);
                } else {
                    Function1<Boolean, Unit> onTextEmptyListener2 = CleanableEditText.this.getOnTextEmptyListener();
                    if (onTextEmptyListener2 != null) {
                        onTextEmptyListener2.invoke(Boolean.FALSE);
                    }
                    ImageView imageView4 = CleanableEditText.this.ivClean;
                    if (imageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivClean");
                    } else {
                        imageView2 = imageView4;
                    }
                    ViewExtensionsKt.visible(imageView2);
                }
                EditTextChangeListener editTextChangeListener = CleanableEditText.this.listener;
                if (editTextChangeListener != null) {
                    editTextChangeListener.afterTextChanged(String.valueOf(s));
                }
            }
        });
    }

    public static final void initView$lambda$1(CleanableEditText this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.cleanText();
    }

    public static final void initView$lambda$2(CleanableEditText this$0, View view, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z) {
            EditText editText = this$0.etSearch;
            ImageView imageView = null;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSearch");
                editText = null;
            }
            Editable text = editText.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            int length = text.length();
            ImageView imageView2 = this$0.ivClean;
            if (length > 0) {
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivClean");
                } else {
                    imageView = imageView2;
                }
                ViewExtensionsKt.visible(imageView);
                return;
            }
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivClean");
            } else {
                imageView = imageView2;
            }
            ViewExtensionsKt.gone(imageView);
        }
    }

    public static final boolean initView$lambda$3(CleanableEditText this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        EditText editText = this$0.etSearch;
        ImageView imageView = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            editText = null;
        }
        editText.clearFocus();
        ImageView imageView2 = this$0.ivClean;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClean");
        } else {
            imageView = imageView2;
        }
        ViewExtensionsKt.gone(imageView);
        Function0<Unit> function0 = this$0.onKeyboardSearchListener;
        if (function0 != null) {
            function0.invoke();
        }
        return true;
    }
}
