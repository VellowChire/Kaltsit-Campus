package io.unicorn.plugin.platformview;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.inputmethod.InputMethodManager;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.annotation.NonNull;
import com.taobao.android.tbabilitykit.TAKOpenUrlAbilityImpl;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.taobao.android.weex_framework.platform.JSGetter;
import com.taobao.android.weex_framework.platform.JSMethod;
import com.taobao.android.weex_framework.platform.JSSetter;
import com.taobao.android.weex_framework.platform.WXComponentProp;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.RunnableEx;
import com.taobao.android.weex_framework.util.WeexConfigUtil;
import com.ubixnow.ooooo.oOO000o;
import io.unicorn.embedding.android.UnicornView;
import io.unicorn.plugin.platform.WeexPlatformView;
import java.lang.reflect.Field;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class PlatformViewInput extends WeexPlatformView {
    private static final String BUTTON = "button";
    private static final String CHECKBOX = "checkbox";
    private static final String DATE = "date";
    private static final String DATETIME = "datetime";
    private static final String DEFAULT = "default";
    private static final int DEFAULT_END_YEAR = 2100;
    private static final int DEFAULT_START_YEAR = 1900;
    private static final float DEFAULT_TEXT_SIZE = 14.0f;
    private static final String DONE = "done";
    private static final String EMAIL = "email";
    private static final String FILE = "file";

    /* JADX INFO: renamed from: GO */
    private static final String f78242GO = "go";
    private static final String HIDDEN = "hidden";
    private static final String IMAGE = "image";
    private static final String MONTH = "month";
    private static final String NEXT = "next";
    private static final String NUMBER = "number";
    private static final String PASSWORD = "password";
    private static final String RADIO = "radio";
    private static final String RANGE = "range";
    private static final String RESET = "reset";
    private static final String SEARCH = "search";
    private static final String SEND = "send";
    private static final String SUBMIT = "submit";
    private static final String TEL = "tel";
    private static final String TEXT = "text";
    private static final String TIME = "time";
    private static final String URL = "url";
    private static final String WEEK = "week";
    private static SimpleDateFormat dateFormatter;
    private static final Map<String, Integer> mTypeToInputTypeMap;
    private static SimpleDateFormat timeFormatter;
    private boolean mAutofocus;
    private Context mContext;
    private int mCurrentInputHeight;
    private int mCurrentViewHeight;
    private String mEditTextContent;
    private boolean mEnableFixInputBlur;
    private boolean mFirstAttatched;
    private boolean mFixOnReturnEventEnable;
    private boolean mIsChangeInputEventSwitch;
    private boolean mIsInputCanScroll;
    private boolean mIsInputFilterKeyboardEvent;
    private boolean mIsInputFireScrollEventSwitch;
    private boolean mIsInputFixInputSelection;
    private boolean mIsSendInputEvent;
    private boolean mIsSupportShow;
    private int mKeyboardHeight;
    private String mLastChangeText;
    private String mMax;
    private int mMaxHeight;
    private int mMaxLength;
    private int mMaxLine;
    private String mMin;
    private int mMinKeyboardHeightDetected;
    private View.OnClickListener mOnClickListener;
    private TextView.OnEditorActionListener mOnEditorActionListener;
    private View.OnFocusChangeListener mOnFocusChangeListener;
    private ViewTreeObserver.OnGlobalLayoutListener mOnGlobalLayoutListener;
    private String mReturnKeyType;
    private VideoRootView mRootView;
    private boolean mSingleLine;
    private boolean mSupportInputMaxLinesSwitch;
    private TextWatcher mTextWatcher;
    private String mType;
    private UnicornView mUnicornView;
    private EditText mView;
    private Rect mVisibleViewArea;

    public interface OnDetachedFromWindowListener {
        void onDetachedFromWindow();
    }

    public interface OnSizeChangedListener {
        void onSizeChanged(int i, int i2, int i3, int i4);
    }

    public interface OnVisibilityChangedListener {
        void onVisibilityChanged(int i);
    }

    static {
        HashMap map = new HashMap(9);
        mTypeToInputTypeMap = map;
        map.put("email", 33);
        map.put("datetime", 4);
        map.put("number", 8194);
        map.put("password", 129);
        map.put("tel", 193);
        map.put("text", 1);
        map.put("url", 17);
        map.put("date", 0);
        map.put("time", 0);
        dateFormatter = null;
        timeFormatter = null;
    }

    public PlatformViewInput(Context context, int i) {
        super(context, i);
        this.mMax = null;
        this.mMin = null;
        this.mMaxLength = 0;
        this.mReturnKeyType = "default";
        this.mType = "text";
        this.mFirstAttatched = true;
        this.mSingleLine = true;
        this.mEditTextContent = "";
        this.mLastChangeText = "";
        this.mIsSupportShow = false;
        this.mVisibleViewArea = new Rect();
        this.mKeyboardHeight = 0;
        this.mFixOnReturnEventEnable = false;
        this.mSupportInputMaxLinesSwitch = true;
        this.mIsInputFilterKeyboardEvent = true;
        this.mIsInputCanScroll = false;
        this.mIsInputFixInputSelection = true;
        this.mIsInputFireScrollEventSwitch = true;
        this.mEnableFixInputBlur = true;
        this.mIsChangeInputEventSwitch = true;
        this.mIsSendInputEvent = true;
        this.mTextWatcher = new TextWatcher() { // from class: io.unicorn.plugin.platformview.PlatformViewInput.5
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                String strSubstring;
                if (PlatformViewInput.this.mIsSendInputEvent || !PlatformViewInput.this.mIsChangeInputEventSwitch) {
                    HashMap map = null;
                    if (i4 > i3) {
                        String.valueOf(charSequence);
                        strSubstring = String.valueOf(charSequence).substring(i2, i4 + i2);
                    } else {
                        strSubstring = null;
                    }
                    if (!TextUtils.isEmpty(strSubstring)) {
                        map = new HashMap();
                        map.put("value", strSubstring);
                    }
                    PlatformViewInput.this.fireEvent("input", map);
                    PlatformViewInput.this.mEditTextContent = String.valueOf(charSequence);
                }
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (PlatformViewInput.this.mIsInputFireScrollEventSwitch) {
                    boolean z = true;
                    if (!PlatformViewInput.this.mView.canScrollVertically(1) && !PlatformViewInput.this.mView.canScrollVertically(-1) && !PlatformViewInput.this.mView.canScrollHorizontally(1) && !PlatformViewInput.this.mView.canScrollHorizontally(-1)) {
                        z = false;
                    }
                    if (PlatformViewInput.this.mIsInputCanScroll != z) {
                        PlatformViewInput.this.mIsInputCanScroll = z;
                        HashMap map = new HashMap();
                        map.put("scrollable", Boolean.valueOf(z));
                        PlatformViewInput.this.fireEvent("setScrollable", map);
                    }
                }
            }
        };
        this.mOnFocusChangeListener = new View.OnFocusChangeListener() { // from class: io.unicorn.plugin.platformview.PlatformViewInput.6
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (z) {
                    if (PlatformViewInput.this.mUnicornView != null) {
                        PlatformViewInput.this.mUnicornView.registerEditTextFocusView(PlatformViewInput.this.getEditText());
                    }
                    PlatformViewInput.this.fireEvent(MUSEvent.ON_FOCUS);
                    PlatformViewInput.this.fireEvent("focusin");
                    return;
                }
                if (PlatformViewInput.this.mUnicornView != null) {
                    PlatformViewInput.this.mUnicornView.clearCurEditTextFocusView(PlatformViewInput.this.getEditText());
                }
                PlatformViewInput.this.fireEvent(MUSEvent.ON_BLUR);
                PlatformViewInput.this.fireEvent("focusout");
                PlatformViewInput.this.fireChangeContent();
                PlatformViewInput.this.hideSoftKeyboard(!r1.mEnableFixInputBlur);
            }
        };
        this.mOnEditorActionListener = new TextView.OnEditorActionListener() { // from class: io.unicorn.plugin.platformview.PlatformViewInput.7
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                if (i2 == 5) {
                    return false;
                }
                HashMap map = new HashMap();
                map.put("value", PlatformViewInput.this.getEditText().getText().toString());
                map.put("returnKeyType", PlatformViewInput.this.mReturnKeyType);
                PlatformViewInput.this.fireEvent("return", map);
                if (i2 == 2 || i2 == 3 || i2 == 4) {
                    PlatformViewInput.this.fireChangeContent();
                }
                if (i2 == 6 && PlatformViewInput.this.mSingleLine) {
                    PlatformViewInput.this.hideSoftKeyboard(true);
                }
                return PlatformViewInput.this.mFixOnReturnEventEnable && PlatformViewInput.this.mSingleLine && (i2 == 2 || i2 == 3 || i2 == 4);
            }
        };
        this.mOnClickListener = new View.OnClickListener() { // from class: io.unicorn.plugin.platformview.PlatformViewInput.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String str = PlatformViewInput.this.mType;
                str.hashCode();
                if (str.equals("date")) {
                    PlatformViewInput.this.processTypeDate();
                } else if (str.equals("time")) {
                    PlatformViewInput.this.processTypeTime();
                }
            }
        };
        this.mContext = context;
        VideoRootView videoRootView = new VideoRootView(context);
        this.mRootView = videoRootView;
        videoRootView.whenVisibilityChanged(new OnVisibilityChangedListener() { // from class: io.unicorn.plugin.platformview.PlatformViewInput.1
            @Override // io.unicorn.plugin.platformview.PlatformViewInput.OnVisibilityChangedListener
            public void onVisibilityChanged(int i2) {
                PlatformViewInput.this.onVisibilityChanged(i2);
            }
        });
        EditText editText = new EditText(context);
        this.mView = editText;
        editText.setPadding(0, 0, 0, 0);
        this.mView.setBackground(null);
        this.mView.setInputType(1);
        this.mView.setImeOptions(0);
        this.mView.setTextSize(1, DEFAULT_TEXT_SIZE);
        this.mView.setOnEditorActionListener(this.mOnEditorActionListener);
        this.mView.addTextChangedListener(this.mTextWatcher);
        this.mView.setOnFocusChangeListener(this.mOnFocusChangeListener);
        String rawStringByKey = WeexConfigUtil.getRawStringByKey("weex_input_show_with_size");
        boolean z = rawStringByKey == null || "true".equals(rawStringByKey);
        this.mIsSupportShow = z;
        if (z) {
            this.mMinKeyboardHeightDetected = (int) dpToPX(this.mContext, 60.0f);
            this.mOnGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: io.unicorn.plugin.platformview.PlatformViewInput.2
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    PlatformViewInput.this.checkForKeyboardEventsLegacy();
                }
            };
            this.mView.getViewTreeObserver().addOnGlobalLayoutListener(this.mOnGlobalLayoutListener);
        }
        String rawStringByKey2 = WeexConfigUtil.getRawStringByKey("weex_input_fix_on_return");
        this.mFixOnReturnEventEnable = rawStringByKey2 == null || "true".equals(rawStringByKey2);
        String rawStringByKey3 = WeexConfigUtil.getRawStringByKey("weex_input_support_max_lines");
        this.mSupportInputMaxLinesSwitch = rawStringByKey3 == null || "true".equals(rawStringByKey3);
        String rawStringByKey4 = WeexConfigUtil.getRawStringByKey("input_filter_keyboard_event");
        this.mIsInputFilterKeyboardEvent = rawStringByKey4 == null || "true".equals(rawStringByKey4);
        String rawStringByKey5 = WeexConfigUtil.getRawStringByKey("input_filter_fix_selection");
        this.mIsInputFixInputSelection = rawStringByKey5 == null || "true".equals(rawStringByKey5);
        this.mIsInputFireScrollEventSwitch = WeexConfigUtil.getRawBoolSwitch("input_fire_scroll_event", true, false);
        this.mEnableFixInputBlur = WeexConfigUtil.enableFixInputBlur();
        this.mIsChangeInputEventSwitch = WeexConfigUtil.getRawBoolSwitch("send_input_change_event", true, true);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // io.unicorn.plugin.platform.WeexPlatformView
    public void onCreated() {
        super.onCreated();
        if (this.mSupportInputMaxLinesSwitch && !this.mSingleLine && this.mMaxLine > 0) {
            int maxLines = this.mView.getMaxLines();
            int i = this.mMaxLine;
            if (maxLines != i) {
                this.mView.setMaxLines(i);
            }
            ScrollView scrollView = new ScrollView(this.mContext);
            LinearLayout linearLayout = new LinearLayout(this.mContext);
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            linearLayout.addView(this.mView, new LinearLayout.LayoutParams(-1, -2));
            this.mRootView.addView(scrollView, new FrameLayout.LayoutParams(-1, -2));
            this.mView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: io.unicorn.plugin.platformview.PlatformViewInput.3
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    if (!PlatformViewInput.this.mSupportInputMaxLinesSwitch || PlatformViewInput.this.mSingleLine || PlatformViewInput.this.mMaxLine <= 0) {
                        return;
                    }
                    PlatformViewInput.this.mCurrentInputHeight = i5 - i3;
                    PlatformViewInput platformViewInput = PlatformViewInput.this;
                    platformViewInput.mCurrentViewHeight = platformViewInput.mRootView.getMeasuredHeight();
                    int measuredWidth = PlatformViewInput.this.mView.getMeasuredWidth();
                    int lineCount = PlatformViewInput.this.mView.getLineCount();
                    if (lineCount <= PlatformViewInput.this.mMaxLine) {
                        if (lineCount == PlatformViewInput.this.mMaxLine) {
                            PlatformViewInput platformViewInput2 = PlatformViewInput.this;
                            platformViewInput2.mMaxHeight = platformViewInput2.mCurrentInputHeight;
                        }
                        PlatformViewInput platformViewInput3 = PlatformViewInput.this;
                        platformViewInput3.fireResizeEvent(measuredWidth, platformViewInput3.mCurrentInputHeight);
                        return;
                    }
                    PlatformViewInput platformViewInput4 = PlatformViewInput.this;
                    platformViewInput4.fireResizeEvent(measuredWidth, platformViewInput4.mCurrentInputHeight);
                }
            });
            return;
        }
        this.mRootView.addView(this.mView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireResizeEvent(int i, int i2) {
        if (this.mCurrentViewHeight == i2) {
            return;
        }
        HashMap map = new HashMap();
        map.put("width", Float.valueOf(px2dipf(this.mView.getContext(), i)));
        map.put("height", Float.valueOf(px2dipf(this.mView.getContext(), i2)));
        fireEvent(MUSEvent.ON_RESIZE, map);
    }

    public float dpToPX(Context context, float f) {
        return f * context.getResources().getDisplayMetrics().density;
    }

    public float px2dipf(Context context, int i) {
        return i / context.getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkForKeyboardEventsLegacy() {
        EditText editText;
        WindowInsets rootWindowInsets;
        DisplayCutout displayCutout;
        this.mView.getRootView().getWindowVisibleDisplayFrame(this.mVisibleViewArea);
        int safeInsetTop = (this.mContext.getResources().getDisplayMetrics().heightPixels - this.mVisibleViewArea.bottom) + ((Build.VERSION.SDK_INT < 28 || (rootWindowInsets = this.mView.getRootView().getRootWindowInsets()) == null || (displayCutout = rootWindowInsets.getDisplayCutout()) == null) ? 0 : displayCutout.getSafeInsetTop());
        int i = this.mKeyboardHeight;
        if (i != safeInsetTop && safeInsetTop > this.mMinKeyboardHeightDetected) {
            if (!this.mIsInputFilterKeyboardEvent || (editText = this.mView) == null || editText.isFocused()) {
                this.mKeyboardHeight = safeInsetTop;
                HashMap map = new HashMap();
                map.put("isShow", Boolean.TRUE);
                map.put("keyboardSize", Integer.valueOf(this.mKeyboardHeight));
                map.put("size", Integer.valueOf((int) px2dipf(this.mContext, this.mKeyboardHeight)));
                fireEvent(MUSEvent.ON_KEYBOARD, map);
                return;
            }
            return;
        }
        if (i == 0 || safeInsetTop > this.mMinKeyboardHeightDetected) {
            return;
        }
        this.mKeyboardHeight = 0;
        HashMap map2 = new HashMap();
        map2.put("isShow", Boolean.FALSE);
        map2.put("keyboardSize", Integer.valueOf(this.mKeyboardHeight));
        fireEvent(MUSEvent.ON_KEYBOARD, map2);
    }

    @Override // io.unicorn.plugin.platform.WeexPlatformView, io.unicorn.plugin.platform.PlatformView
    public View getView() {
        return this.mRootView;
    }

    @Override // io.unicorn.plugin.platform.WeexPlatformView, io.unicorn.plugin.platform.PlatformView
    public void onFlutterViewAttached(View view) {
        if (view instanceof UnicornView) {
            this.mUnicornView = (UnicornView) view;
        }
    }

    @Override // io.unicorn.plugin.platform.WeexPlatformView, io.unicorn.plugin.platform.PlatformView
    public void dispose() {
        EditText editText;
        dateFormatter = null;
        timeFormatter = null;
        this.mMin = null;
        this.mMax = null;
        UnicornView unicornView = this.mUnicornView;
        if (unicornView != null) {
            unicornView.clearCurEditTextFocusView(getEditText());
        }
        if (!this.mIsSupportShow || this.mOnGlobalLayoutListener == null || (editText = this.mView) == null || editText.getViewTreeObserver() == null) {
            return;
        }
        this.mView.getViewTreeObserver().removeOnGlobalLayoutListener(this.mOnGlobalLayoutListener);
    }

    @WXComponentProp(name = "max")
    public void setMax(String str) {
        this.mMax = str;
    }

    @WXComponentProp(name = "min")
    public void setMin(String str) {
        this.mMin = str;
    }

    @WXComponentProp(name = "type")
    public void setInputType(String str) {
        if (this.mType.equals(str)) {
            return;
        }
        Map<String, Integer> map = mTypeToInputTypeMap;
        if (map.containsKey(str)) {
            this.mView.setInputType(map.get(str).intValue());
        }
        this.mType = str;
        if (str.equals("date") || this.mType.equals("time")) {
            this.mView.setOnClickListener(this.mOnClickListener);
        }
    }

    @WXComponentProp(name = "disabled")
    public void setInputDisabled(boolean z) {
        this.mView.setEnabled(!z);
    }

    @WXComponentProp(name = "readonly")
    public void setInputReadOnly(boolean z) {
        if (z) {
            getEditText().setInputType(0);
            getEditText().setTextIsSelectable(true);
            getEditText().setFocusable(false);
            getEditText().setLongClickable(false);
        }
    }

    @WXComponentProp(name = "value")
    public void setInputValue(String str) {
        String string = getEditText().getText().toString();
        if (string.equals(str)) {
            return;
        }
        this.mIsSendInputEvent = false;
        getEditText().setText(str);
        this.mIsSendInputEvent = true;
        if (this.mIsInputFixInputSelection && TextUtils.isEmpty(string) && !this.mView.isFocused()) {
            return;
        }
        getEditText().setSelection(getEditText().getText().length());
    }

    @WXComponentProp(name = MUSConstants.PLACE_HOLDER)
    public void setInputHint(String str) {
        getEditText().setHint(str);
    }

    @WXComponentProp(name = "placeholderColor")
    public void setInputHintColor(long j) {
        getEditText().setHintTextColor((int) j);
    }

    @WXComponentProp(name = "autofocus")
    public void setAutoFocus(boolean z) {
        if (this.mAutofocus == z) {
            return;
        }
        this.mAutofocus = z;
        if (z) {
            this.mView.setFocusable(true);
            this.mView.setFocusableInTouchMode(true);
            this.mView.requestFocus();
            this.mView.requestFocusFromTouch();
        }
    }

    @WXComponentProp(name = "backgroundColor")
    public void setPlaygroundColor(long j) {
        getEditText().setBackgroundColor(Long.valueOf(j).intValue());
    }

    @WXComponentProp(name = "background-color")
    public void setPlaygroundColor2(long j) {
        getEditText().setBackgroundColor(Long.valueOf(j).intValue());
    }

    @WXComponentProp(name = "caret-color")
    public void setCursorDrawableColor(long j) {
        try {
            int iIntValue = Long.valueOf(j).intValue();
            if (Build.VERSION.SDK_INT <= 28) {
                Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
                declaredField.setAccessible(true);
                int i = declaredField.getInt(getEditText());
                Field declaredField2 = TextView.class.getDeclaredField("mEditor");
                declaredField2.setAccessible(true);
                Object obj = declaredField2.get(getEditText());
                Field declaredField3 = obj.getClass().getDeclaredField("mCursorDrawable");
                declaredField3.setAccessible(true);
                Drawable[] drawableArr = {getEditText().getContext().getResources().getDrawable(i), getEditText().getContext().getResources().getDrawable(i)};
                Drawable drawable = drawableArr[0];
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                drawable.setColorFilter(iIntValue, mode);
                drawableArr[1].setColorFilter(iIntValue, mode);
                declaredField3.set(obj, drawableArr);
            } else {
                getEditText().setTextCursorDrawable(new ColorDrawable(iIntValue));
            }
        } catch (Throwable th) {
            MUSLog.m78526e(TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_WEEX, "textInput 游标颜色设置失败", th);
        }
    }

    @WXComponentProp(name = "maxlength")
    public void setMaxLength(int i) {
        if (i != this.mMaxLength) {
            this.mMaxLength = i;
            getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        }
    }

    @WXComponentProp(name = "maxLength")
    public void setMaxLengthStandard(int i) {
        setMaxLength(i);
    }

    @WXComponentProp(name = "singleline")
    public void setSingleLine(boolean z) {
        this.mSingleLine = z;
        this.mIsSendInputEvent = false;
        getEditText().setSingleLine(z);
        this.mIsSendInputEvent = true;
        getEditText().setGravity(48);
        getEditText().setImeOptions(5);
    }

    @WXComponentProp(name = "maxline")
    public void setMaxline(int i) {
        this.mMaxLine = i;
        EditText editText = this.mView;
        if (editText != null) {
            editText.setMaxLines(i);
        }
    }

    @WXComponentProp(name = "returnkeytype")
    public void setReturnKeyType(String str) {
        setInnerReturnKeyType(str);
    }

    @WXComponentProp(name = "returnKeyType")
    public void setReturnKeyType1(String str) {
        setInnerReturnKeyType(str);
    }

    private void setInnerReturnKeyType(String str) {
        if (this.mReturnKeyType.equals(str)) {
            return;
        }
        this.mReturnKeyType = str;
        if ("default".equals(str)) {
            getEditText().setImeOptions(0);
        } else if ("go".equals(str)) {
            getEditText().setImeOptions(2);
        } else if ("next".equals(str)) {
            getEditText().setImeOptions(5);
        } else if ("search".equals(str)) {
            getEditText().setImeOptions(3);
        } else if ("send".equals(str)) {
            getEditText().setImeOptions(4);
        } else if ("done".equals(str)) {
            getEditText().setImeOptions(6);
        }
        ((InputMethodManager) this.mContext.getSystemService("input_method")).restartInput(this.mView);
    }

    @WXComponentProp(name = AtomString.ATOM_EXT_UDL_font_size)
    public void setFontSize(float f) {
        if (f > 0.0f) {
            getEditText().setTextSize(1, f);
        }
    }

    @WXComponentProp(name = "color")
    public void setFontColor(long j) {
        getEditText().setTextColor((int) j);
    }

    @WXComponentProp(name = AtomString.ATOM_EXT_UDL_text_align)
    public void setTextAlign(String str) {
        if (TextUtils.equals(str, "left")) {
            getEditText().setTextAlignment(2);
            getEditText().setGravity(19);
        } else if (TextUtils.equals(str, "center")) {
            getEditText().setTextAlignment(4);
            getEditText().setGravity(17);
        } else if (TextUtils.equals(str, "right")) {
            getEditText().setTextAlignment(3);
            getEditText().setGravity(21);
        }
    }

    @WXComponentProp(name = AtomString.ATOM_EXT_UDL_vertical_align)
    public void setVerticalAlign(String str) {
        if (TextUtils.equals(str, "top")) {
            getEditText().setGravity(48);
        } else if (TextUtils.equals(str, "middle")) {
            getEditText().setGravity(17);
        } else if (TextUtils.equals(str, "bottom")) {
            getEditText().setGravity(80);
        }
    }

    @JSMethod
    public void blur() {
        hideSoftKeyboard(true);
    }

    @JSMethod
    public void unfocus() {
        hideSoftKeyboard(false);
    }

    @JSMethod
    public void clear() {
        getEditText().setText("");
    }

    @JSMethod
    public void focus() {
        showSoftKeyboard();
    }

    @JSSetter(name = "value")
    public void setValue(String str) {
        setInputValue(str);
    }

    @JSGetter(name = "value")
    public String getValue() {
        return getEditText().getText().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onVisibilityChanged(int i) {
        if (this.mFirstAttatched && i == 0 && this.mAutofocus) {
            this.mFirstAttatched = false;
            this.mRootView.postDelayed(new Runnable() { // from class: io.unicorn.plugin.platformview.PlatformViewInput.4
                @Override // java.lang.Runnable
                public void run() {
                    PlatformViewInput.this.showSoftKeyboard();
                }
            }, 100L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireChangeContent() {
        HashMap map;
        if (this.mLastChangeText.equals(this.mEditTextContent)) {
            return;
        }
        if (TextUtils.isEmpty(this.mEditTextContent)) {
            map = null;
        } else {
            map = new HashMap();
            map.put("value", this.mEditTextContent);
            this.mLastChangeText = this.mEditTextContent;
        }
        fireEvent(MUSEvent.ON_CHANGE, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processTypeDate() {
        hideSoftKeyboard(true);
        pickDate(null, this.mMax, this.mMin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processTypeTime() {
        hideSoftKeyboard(true);
        pickTime(null);
    }

    private void pickDate(String str, String str2, String str3) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(parseDate(str));
        DatePickerDialog datePickerDialog = new DatePickerDialog(this.mView.getContext(), new DatePickerDialog.OnDateSetListener() { // from class: io.unicorn.plugin.platformview.PlatformViewInput.9
            @Override // android.app.DatePickerDialog.OnDateSetListener
            public void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
                String strValueOf;
                String strValueOf2;
                int i4 = i2 + 1;
                if (i4 < 10) {
                    strValueOf = "0" + i4;
                } else {
                    strValueOf = String.valueOf(i4);
                }
                if (i3 < 10) {
                    strValueOf2 = "0" + i3;
                } else {
                    strValueOf2 = String.valueOf(i3);
                }
                PlatformViewInput.this.getEditText().setText(i + "-" + strValueOf + "-" + strValueOf2);
            }
        }, calendar.get(1), calendar.get(2), calendar.get(5));
        DatePicker datePicker = datePickerDialog.getDatePicker();
        Calendar calendar2 = Calendar.getInstance(Locale.getDefault());
        Calendar calendar3 = Calendar.getInstance(Locale.getDefault());
        calendar2.set(1900, 0, 1);
        calendar3.set(2100, 11, 31);
        if (!TextUtils.isEmpty(str3)) {
            if (datePicker.getMaxDate() >= parseDate(str3).getTime()) {
                datePicker.setMinDate(parseDate(str3).getTime());
            } else {
                datePicker.setMinDate(calendar2.getTimeInMillis());
                datePicker.setMaxDate(calendar3.getTimeInMillis());
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            if (datePicker.getMinDate() <= parseDate(str2).getTime()) {
                datePicker.setMaxDate(parseDate(str2).getTime());
            } else {
                datePicker.setMinDate(calendar2.getTimeInMillis());
                datePicker.setMaxDate(calendar3.getTimeInMillis());
            }
        }
        datePickerDialog.show();
    }

    private static Date parseDate(String str) {
        if (dateFormatter == null) {
            dateFormatter = new SimpleDateFormat(oOO000o.OooO00o, Locale.getDefault());
        }
        if (str != null) {
            try {
                return dateFormatter.parse(str);
            } catch (ParseException unused) {
            }
        }
        return new Date();
    }

    private void pickTime(String str) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(parseTime(str));
        new TimePickerDialog(this.mView.getContext(), new TimePickerDialog.OnTimeSetListener() { // from class: io.unicorn.plugin.platformview.PlatformViewInput.10
            @Override // android.app.TimePickerDialog.OnTimeSetListener
            public void onTimeSet(TimePicker timePicker, int i, int i2) {
                String strValueOf;
                String strValueOf2;
                if (i < 10) {
                    strValueOf = "0" + i;
                } else {
                    strValueOf = String.valueOf(i);
                }
                if (i2 < 10) {
                    strValueOf2 = "0" + i2;
                } else {
                    strValueOf2 = String.valueOf(i2);
                }
                PlatformViewInput.this.getEditText().setText(strValueOf + SymbolExpUtil.SYMBOL_COLON + strValueOf2);
            }
        }, calendar.get(11), calendar.get(12), false).show();
    }

    private static Date parseTime(String str) {
        if (timeFormatter == null) {
            timeFormatter = new SimpleDateFormat("HH:mm", Locale.getDefault());
        }
        if (str != null) {
            try {
                return timeFormatter.parse(str);
            } catch (ParseException unused) {
            }
        }
        return new Date();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSoftKeyboard() {
        this.mView.post(new RunnableEx() { // from class: io.unicorn.plugin.platformview.PlatformViewInput.11
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() {
                PlatformViewInput.this.mView.requestFocus();
                ((InputMethodManager) PlatformViewInput.this.mContext.getSystemService("input_method")).showSoftInput(PlatformViewInput.this.mView, 1);
                if (PlatformViewInput.this.mIsInputFixInputSelection && PlatformViewInput.this.mView.getSelectionStart() == 0 && PlatformViewInput.this.mView.getSelectionEnd() == 0) {
                    PlatformViewInput.this.getEditText().setSelection(PlatformViewInput.this.getEditText().getText().length());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideSoftKeyboard(boolean z) {
        this.mView.clearFocus();
        if (z) {
            ((InputMethodManager) this.mContext.getSystemService("input_method")).hideSoftInputFromWindow(this.mView.getWindowToken(), 0);
        }
        fireChangeContent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EditText getEditText() {
        return this.mView;
    }

    public static class VideoRootView extends FrameLayout {
        private OnDetachedFromWindowListener mDetachedFromWindowListener;
        private OnSizeChangedListener mSizeChangedListener;
        private OnVisibilityChangedListener mVisibilityChangedListener;

        public VideoRootView(@NonNull Context context) {
            super(context);
        }

        @Override // android.view.View
        public void onSizeChanged(int i, int i2, int i3, int i4) {
            super.onSizeChanged(i, i2, i3, i4);
            OnSizeChangedListener onSizeChangedListener = this.mSizeChangedListener;
            if (onSizeChangedListener != null) {
                onSizeChangedListener.onSizeChanged(i, i2, i3, i4);
            }
        }

        @Override // android.view.View
        public void onVisibilityChanged(@NonNull View view, int i) {
            super.onVisibilityChanged(view, i);
            OnVisibilityChangedListener onVisibilityChangedListener = this.mVisibilityChangedListener;
            if (onVisibilityChangedListener != null) {
                onVisibilityChangedListener.onVisibilityChanged(i);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            OnDetachedFromWindowListener onDetachedFromWindowListener = this.mDetachedFromWindowListener;
            if (onDetachedFromWindowListener != null) {
                onDetachedFromWindowListener.onDetachedFromWindow();
            }
        }

        public VideoRootView whenSizeChanged(OnSizeChangedListener onSizeChangedListener) {
            this.mSizeChangedListener = onSizeChangedListener;
            return this;
        }

        public VideoRootView whenVisibilityChanged(OnVisibilityChangedListener onVisibilityChangedListener) {
            this.mVisibilityChangedListener = onVisibilityChangedListener;
            return this;
        }

        public VideoRootView whenDetachedFromWindow(OnDetachedFromWindowListener onDetachedFromWindowListener) {
            this.mDetachedFromWindowListener = onDetachedFromWindowListener;
            return this;
        }
    }
}
