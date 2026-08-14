package com.taobao.android.dinamic.event;

import android.graphics.Rect;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.taobao.android.dinamic.DinamicTagKey;
import com.taobao.android.dinamic.model.DinamicParams;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.dinamic.property.DinamicEventHandlerWorker;
import com.taobao.android.dinamic.property.DinamicProperty;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class InputEventHandlerWorker extends DinamicEventHandlerWorker {
    @Override // com.taobao.android.dinamic.property.DinamicEventHandlerWorker
    public void bindEventHandler(View view, DinamicParams dinamicParams) {
        super.bindEventHandler(view, dinamicParams);
        bindEvent(view, dinamicParams);
    }

    public void bindEvent(final View view, final DinamicParams dinamicParams) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.setFocusable(true);
            viewGroup.setFocusableInTouchMode(true);
        }
        final DinamicProperty dinamicProperty = (DinamicProperty) view.getTag(DinamicTagKey.PROPERTY_KEY);
        if (dinamicProperty == null) {
            return;
        }
        final Map<String, String> map = dinamicProperty.eventProperty;
        if (map.isEmpty()) {
            return;
        }
        if (view.isFocusable()) {
            if (map.containsKey(DAttrConstant.VIEW_EVENT_CHANGE)) {
                int i = DinamicTagKey.TEXT_WATCHER;
                InputTextWatcher inputTextWatcher = (InputTextWatcher) view.getTag(i);
                if (inputTextWatcher != null) {
                    ((EditText) view).removeTextChangedListener(inputTextWatcher);
                }
                InputTextWatcher inputTextWatcher2 = new InputTextWatcher(view, dinamicProperty);
                inputTextWatcher2.setDinamicParams(dinamicParams);
                view.setTag(i, inputTextWatcher2);
                ((EditText) view).addTextChangedListener(inputTextWatcher2);
            }
            if (map.containsKey(DAttrConstant.VIEW_EVENT_FINISH) || map.containsKey(DAttrConstant.VIEW_EVENT_BEGIN)) {
                view.setOnTouchListener(new View.OnTouchListener() { // from class: com.taobao.android.dinamic.event.InputEventHandlerWorker.1
                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view2, MotionEvent motionEvent) {
                        if (motionEvent.getActionMasked() == 1) {
                            View view3 = view;
                            int i2 = DinamicTagKey.KEY_BOARD_LISTENER;
                            if (((KeyboardListener) view3.getTag(i2)) == null) {
                                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                                if (map.containsKey(DAttrConstant.VIEW_EVENT_BEGIN)) {
                                    String str = (String) map.get(DAttrConstant.VIEW_EVENT_BEGIN);
                                    if (!TextUtils.isEmpty(str)) {
                                        ArrayList arrayList = new ArrayList(5);
                                        arrayList.add(((EditText) view).getText());
                                        view.setTag(DinamicTagKey.VIEW_PARAMS, arrayList);
                                        DinamicEventHandlerWorker.handleEvent(view, dinamicParams, dinamicProperty, str);
                                    }
                                }
                                KeyboardListener keyboardListener = InputEventHandlerWorker.this.new KeyboardListener(view, dinamicProperty);
                                keyboardListener.setDinamicParams(dinamicParams);
                                view.getViewTreeObserver().addOnGlobalLayoutListener(keyboardListener);
                                view.setTag(i2, keyboardListener);
                            }
                        }
                        return false;
                    }
                });
                return;
            }
            return;
        }
        view.setOnTouchListener(null);
        InputTextWatcher inputTextWatcher3 = (InputTextWatcher) view.getTag(DinamicTagKey.TEXT_WATCHER);
        if (inputTextWatcher3 != null) {
            ((EditText) view).removeTextChangedListener(inputTextWatcher3);
        }
        view.setOnFocusChangeListener(null);
    }

    public class KeyboardListener implements ViewTreeObserver.OnGlobalLayoutListener {
        private DinamicParams dinamicParams;
        private boolean isRemoved;
        private String onFinishEventExp;
        private DinamicProperty property;
        private View view;

        private void onShowKeyBoard() {
        }

        public KeyboardListener(View view, DinamicProperty dinamicProperty) {
            this.property = dinamicProperty;
            this.view = view;
            Map<String, String> map = dinamicProperty.eventProperty;
            if (map.isEmpty()) {
                return;
            }
            this.onFinishEventExp = map.get(DAttrConstant.VIEW_EVENT_FINISH);
        }

        public void setDinamicParams(DinamicParams dinamicParams) {
            this.dinamicParams = dinamicParams;
            this.view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.taobao.android.dinamic.event.InputEventHandlerWorker.KeyboardListener.1
                @Override // android.view.View.OnFocusChangeListener
                public void onFocusChange(View view, boolean z) {
                    if (z || KeyboardListener.this.isRemoved) {
                        return;
                    }
                    KeyboardListener.this.onHideKeyBoard();
                }
            });
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            Rect rect = new Rect();
            View rootView = this.view.getRootView();
            rootView.getWindowVisibleDisplayFrame(rect);
            int height = rootView.getHeight();
            if (height - rect.bottom > height / 3) {
                onShowKeyBoard();
            } else {
                onHideKeyBoard();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onHideKeyBoard() {
            if (!TextUtils.isEmpty(this.onFinishEventExp)) {
                ArrayList arrayList = new ArrayList(5);
                arrayList.add(((EditText) this.view).getText());
                this.view.setTag(DinamicTagKey.VIEW_PARAMS, arrayList);
                DinamicEventHandlerWorker.handleEvent(this.view, this.dinamicParams, this.property, this.onFinishEventExp);
            }
            this.view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.view.setTag(DinamicTagKey.KEY_BOARD_LISTENER, null);
            this.isRemoved = true;
        }
    }

    public class InputTextWatcher implements TextWatcher {
        private DinamicParams dinamicParams;
        private String onBeginEventExp;
        private String onChangeEventExp;
        private DinamicProperty property;
        private View view;

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public InputTextWatcher(View view, DinamicProperty dinamicProperty) {
            this.property = dinamicProperty;
            this.view = view;
            Map<String, String> map = dinamicProperty.eventProperty;
            if (map.isEmpty()) {
                return;
            }
            this.onChangeEventExp = map.get(DAttrConstant.VIEW_EVENT_CHANGE);
            this.onBeginEventExp = map.get(DAttrConstant.VIEW_EVENT_BEGIN);
        }

        public void setDinamicParams(DinamicParams dinamicParams) {
            this.dinamicParams = dinamicParams;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (TextUtils.isEmpty(this.onChangeEventExp)) {
                return;
            }
            ArrayList arrayList = new ArrayList(5);
            arrayList.add(((EditText) this.view).getText());
            this.view.setTag(DinamicTagKey.VIEW_PARAMS, arrayList);
            DinamicEventHandlerWorker.handleEvent(this.view, this.dinamicParams, this.property, this.onChangeEventExp);
        }
    }
}
