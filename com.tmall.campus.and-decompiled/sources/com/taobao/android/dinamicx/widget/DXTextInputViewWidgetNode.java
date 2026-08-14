package com.taobao.android.dinamicx.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.taobao.android.dinamic.C19660R;
import com.taobao.android.dinamic.DinamicTagKey;
import com.taobao.android.dinamicx.expression.event.DXTextInputEvent;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.widget.scroller.DXScrollableUtil;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes6.dex */
public class DXTextInputViewWidgetNode extends DXTextInputWidgetNode {
    public static final long DXORDERTEXTINPUTVIEWCHEN_CURSORCOLOR = -1990674490194665048L;
    public static final long DXTEXTINPUTVIEW_COUNTNUMCOLOR = 9071837297406208101L;
    public static final long DXTEXTINPUTVIEW_ISSHOWHINTNUM = 2472129721305181261L;
    public static final long DXTEXTINPUTVIEW_ISSINGLELINE = 9201315914461489362L;
    public static final long DXTEXTINPUTVIEW_MULTILINEMAXHEIGHT = 2175688563532828996L;
    public static final long DXTEXTINPUTVIEW_TEXTINPUTVIEW = -7398276613927103139L;
    public static final long DXTEXTINPUTVIEW_TOTALNUMCOLOR = 36296692771444064L;
    private int countNumColor;
    private int cursorColor;
    private int multiLineMaxHeight;
    private int totalNumColor;
    private boolean isSingleLine = true;
    private boolean isShowHintNum = false;

    @Override // com.taobao.android.dinamicx.widget.DXTextInputWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public int reusePoolMaxSize() {
        return 3;
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(@Nullable Object obj) {
            return new DXTextInputViewWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextInputWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(@Nullable Object obj) {
        return new DXTextInputViewWidgetNode();
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextInputWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        if (!this.isSingleLine) {
            View viewInflate = DXScrollableUtil.inflate(context, C19660R.layout.multi_line_input_view);
            ((EditText) viewInflate.findViewById(C19660R.id.dx_multi_line_input)).setBackgroundColor(0);
            if (this.isShowHintNum) {
                TextView textView = (TextView) viewInflate.findViewById(C19660R.id.tv_word_total);
                TextView textView2 = (TextView) viewInflate.findViewById(C19660R.id.tv_word_count);
                textView.setVisibility(0);
                textView2.setVisibility(0);
            }
            return viewInflate;
        }
        return super.onCreateView(context);
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextInputWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int i, int i2) {
        if (!this.isSingleLine) {
            setMeasuredDimension(i, this.multiLineMaxHeight);
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextInputWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        super.onClone(dXWidgetNode, z);
        if (dXWidgetNode instanceof DXTextInputViewWidgetNode) {
            DXTextInputViewWidgetNode dXTextInputViewWidgetNode = (DXTextInputViewWidgetNode) dXWidgetNode;
            this.multiLineMaxHeight = dXTextInputViewWidgetNode.multiLineMaxHeight;
            this.isSingleLine = dXTextInputViewWidgetNode.isSingleLine;
            this.cursorColor = dXTextInputViewWidgetNode.cursorColor;
            this.isShowHintNum = dXTextInputViewWidgetNode.isShowHintNum;
            this.countNumColor = dXTextInputViewWidgetNode.countNumColor;
            this.totalNumColor = dXTextInputViewWidgetNode.totalNumColor;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextInputWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (j == DXTEXTINPUTVIEW_MULTILINEMAXHEIGHT) {
            this.multiLineMaxHeight = i;
            return;
        }
        if (j == DXORDERTEXTINPUTVIEWCHEN_CURSORCOLOR) {
            this.cursorColor = i;
            return;
        }
        if (j == DXTEXTINPUTVIEW_COUNTNUMCOLOR) {
            this.countNumColor = i;
            return;
        }
        if (j == DXTEXTINPUTVIEW_TOTALNUMCOLOR) {
            this.totalNumColor = i;
            return;
        }
        if (j == DXTEXTINPUTVIEW_ISSINGLELINE) {
            this.isSingleLine = i != 0;
        } else if (j == DXTEXTINPUTVIEW_ISSHOWHINTNUM) {
            this.isShowHintNum = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextInputWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, final View view) {
        final EditText editText;
        if (view != null) {
            if ((view instanceof EditText) || (view instanceof RelativeLayout)) {
                if (!this.isSingleLine) {
                    editText = (EditText) view.findViewById(C19660R.id.dx_multi_line_input);
                    final TextView textView = (TextView) view.findViewById(C19660R.id.tv_word_total);
                    if (this.maxLength > 0) {
                        textView.setText("/" + this.maxLength);
                    }
                    int i = this.countNumColor;
                    if (i != 0) {
                        ((TextView) view.findViewById(C19660R.id.tv_word_count)).setTextColor(tryFetchDarkModeColor("textColor", 0, i));
                    }
                    int i2 = this.totalNumColor;
                    if (i2 != 0) {
                        textView.setTextColor(tryFetchDarkModeColor("textColor", 0, i2));
                    }
                    view.setOnClickListener(new View.OnClickListener() { // from class: com.taobao.android.dinamicx.widget.DXTextInputViewWidgetNode.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            editText.requestFocus();
                            editText.setCursorVisible(true);
                            DXTextInputViewWidgetNode.this.showSoftInput(editText);
                        }
                    });
                    if (this.isShowHintNum) {
                        view.post(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXTextInputViewWidgetNode.2
                            @Override // java.lang.Runnable
                            public void run() {
                                editText.setMaxHeight((view.getHeight() - textView.getMeasuredHeight()) - ((RelativeLayout.LayoutParams) textView.getLayoutParams()).bottomMargin);
                            }
                        });
                    }
                } else {
                    editText = (EditText) view;
                    setKeyBoardType(editText, this.keyboard);
                }
                editText.setHint(this.placeHolder);
                editText.setHintTextColor(tryFetchDarkModeColor("placeholderColor", 0, this.placeHolderColor));
                editText.setText(this.text);
                editText.setTextSize(0, this.textSize);
                editText.setTextColor(tryFetchDarkModeColor("textColor", 0, this.textColor));
                setNativeTextGravity(editText, this.textGravity);
                editText.setCursorVisible(false);
                int i3 = this.cursorColor;
                if (i3 != 0) {
                    setCursorDrawableColor(editText, i3);
                }
                editText.setOnTouchListener(new View.OnTouchListener() { // from class: com.taobao.android.dinamicx.widget.DXTextInputViewWidgetNode.3
                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view2, MotionEvent motionEvent) {
                        if (motionEvent.getActionMasked() != 1) {
                            return false;
                        }
                        editText.setCursorVisible(true);
                        return false;
                    }
                });
                if (this.maxLength <= 0) {
                    editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Integer.MAX_VALUE)});
                } else {
                    editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.maxLength)});
                }
            }
        }
    }

    public void setCursorDrawableColor(EditText editText, int i) {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
                declaredField.setAccessible(true);
                int i2 = declaredField.getInt(editText);
                Field declaredField2 = TextView.class.getDeclaredField("mEditor");
                declaredField2.setAccessible(true);
                Object obj = declaredField2.get(editText);
                Field declaredField3 = obj.getClass().getDeclaredField("mCursorDrawable");
                declaredField3.setAccessible(true);
                Drawable[] drawableArr = {editText.getContext().getResources().getDrawable(i2), editText.getContext().getResources().getDrawable(i2)};
                Drawable drawable = drawableArr[0];
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                drawable.setColorFilter(i, mode);
                drawableArr[1].setColorFilter(i, mode);
                declaredField3.set(obj, drawableArr);
            } else {
                editText.setTextCursorDrawable(new ColorDrawable(i));
            }
        } catch (Throwable unused) {
            DXLog.m78477e("DinamicX", "textInput 游标颜色设置失败");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSoftInput(EditText editText) {
        InputMethodManager inputMethodManager;
        if (editText == null || getDXRuntimeContext() == null || getDXRuntimeContext().getContext() == null) {
            return;
        }
        if (((getDXRuntimeContext().getContext() instanceof Activity) && ((Activity) getDXRuntimeContext().getContext()).isFinishing()) || (inputMethodManager = (InputMethodManager) getDXRuntimeContext().getContext().getSystemService("input_method")) == null) {
            return;
        }
        editText.requestFocus();
        editText.requestFocusFromTouch();
        inputMethodManager.showSoftInput(editText, 0);
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextInputWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBindEvent(Context context, View view, long j) {
        if (j == 5288679823228297259L) {
            if (view instanceof EditText) {
                super.onBindEvent(context, view, j);
                return;
            }
            int i = DinamicTagKey.TEXT_WATCHER;
            InputTextWatcher inputTextWatcher = (InputTextWatcher) view.getTag(i);
            EditText editText = (EditText) view.findViewById(C19660R.id.dx_multi_line_input);
            if (inputTextWatcher != null) {
                editText.removeTextChangedListener(inputTextWatcher);
            }
            InputTextWatcher inputTextWatcher2 = new InputTextWatcher(this, view);
            view.setTag(i, inputTextWatcher2);
            editText.addTextChangedListener(inputTextWatcher2);
            return;
        }
        super.onBindEvent(context, view, j);
    }

    public static class InputTextWatcher implements TextWatcher {
        DXTextInputEvent dxTextInputEvent = new DXTextInputEvent(5288679823228297259L);
        private DXTextInputViewWidgetNode textInputWidgetNode;
        private View view;

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public InputTextWatcher(DXTextInputViewWidgetNode dXTextInputViewWidgetNode, View view) {
            this.textInputWidgetNode = dXTextInputViewWidgetNode;
            this.view = view;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            View view = this.view;
            if (view instanceof RelativeLayout) {
                ((TextView) view.findViewById(C19660R.id.tv_word_count)).setText(String.valueOf(charSequence.length()));
                this.dxTextInputEvent.setText(((EditText) this.view.findViewById(C19660R.id.dx_multi_line_input)).getText());
                this.textInputWidgetNode.postEvent(this.dxTextInputEvent);
                return;
            }
            this.dxTextInputEvent.setText(((EditText) view).getText());
            this.textInputWidgetNode.postEvent(this.dxTextInputEvent);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextInputWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public boolean supportReuse() {
        return getClass() == DXTextInputViewWidgetNode.class;
    }
}
