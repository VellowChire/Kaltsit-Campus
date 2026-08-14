package com.fluid.afm.markdown.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.fluid.afm.IMarkdownLayer;
import com.fluid.afm.icon.LoadIconUtil;
import com.fluid.afm.markdown.ElementClickEventCallback;
import com.fluid.afm.markdown.MarkdownParser;
import com.fluid.afm.markdown.MarkdownParserFactory;
import com.fluid.afm.markdown.model.EventModel;
import com.fluid.afm.markdown.span.OpacitySpan;
import com.fluid.afm.span.IClickableSpan;
import com.fluid.afm.styles.MarkdownStyles;
import com.fluid.afm.utils.MDLogger;
import com.fluid.afm.utils.Utils;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import io.noties.markwon.image.AsyncDrawableSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PrinterMarkDownTextView extends AppCompatTextView implements IMarkdownLayer, LifecycleObserver, TextWatcher {
    public static final String END_MESSAGE = "(stopped）";
    private static final int GRADIANT_COUNT = 10;
    private static final Handler MAIN_HANDLER = new Handler(Looper.getMainLooper());
    private static final String TAG = "PrinterMarkDownTextView";
    private boolean initialedScrollerWatcher;
    private boolean isDestroyed;
    private boolean isPrinting;
    private boolean isStarted;
    private boolean isStopByUser;
    private int mChunkSize;
    private IClickableSpan[] mClickableSpans;
    private int mCurrentPrintIndex;
    private ElementClickEventCallback mElementClickEventCallback;
    private String mEndMessage;
    private List<EventModel> mEventModels;
    private int mExposureNodeCount;
    private OpacitySpan[] mGradiantSpans;
    private int mHeight;
    private int mInterval;
    protected MarkdownParser mMarkdownParser;
    private MarkdownStyles mMarkdownStyles;
    protected String mOriginText;
    private SpannableStringBuilder mParsedContentText;
    private MarkDownPrintData mPrintData;
    private final Runnable mPrintTask;
    private PrintingEventListener mPrintingEventListener;
    private SizeChangedListener mSizeChangedListener;
    private int maxWidth;

    public interface PrintingEventListener {
        void onPrintPaused(int i);

        void onPrintResumed();

        void onPrintStart();

        void onPrintStop(boolean z);
    }

    public interface SizeChangedListener {
        void onSizeChanged(int i, int i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$new$1(View view) {
        return true;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        printing(this.mCurrentPrintIndex, this.mChunkSize);
    }

    public PrinterMarkDownTextView(Context context) {
        this(context, null);
    }

    public PrinterMarkDownTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PrinterMarkDownTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.initialedScrollerWatcher = false;
        this.mEventModels = new ArrayList();
        this.mInterval = 25;
        this.mChunkSize = 1;
        this.mPrintTask = new Runnable() { // from class: com.fluid.afm.markdown.widget.PrinterMarkDownTextView$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$new$0();
            }
        };
        this.mEndMessage = END_MESSAGE;
        this.maxWidth = 0;
        if (Build.VERSION.SDK_INT >= 28) {
            setFallbackLineSpacing(false);
        }
        if (context instanceof LifecycleOwner) {
            ((LifecycleOwner) context).getLifecycle().addObserver(this);
        } else if (context instanceof ContextWrapper) {
            Object baseContext = ((ContextWrapper) context).getBaseContext();
            if (baseContext instanceof LifecycleOwner) {
                ((LifecycleOwner) baseContext).getLifecycle().addObserver(this);
            }
        }
        setHighlightColor(0);
        addTextChangedListener(this);
        setOnLongClickListener(new View.OnLongClickListener() { // from class: com.fluid.afm.markdown.widget.PrinterMarkDownTextView$$ExternalSyntheticLambda3
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return PrinterMarkDownTextView.lambda$new$1(view);
            }
        });
    }

    public void init(@NonNull MarkdownStyles markdownStyles, ElementClickEventCallback elementClickEventCallback) {
        this.mMarkdownStyles = markdownStyles;
        this.mElementClickEventCallback = elementClickEventCallback;
        this.mMarkdownParser = MarkdownParserFactory.create(getContext(), this, markdownStyles, elementClickEventCallback);
    }

    public void setPrintParams(int i, int i2) {
        if (this.mInterval > 0) {
            this.mInterval = i;
        }
        if (i2 > 0) {
            this.mChunkSize = i2;
        }
    }

    public void handleExposureSpm() {
        handleSpm();
    }

    public void setMarkdownText(@NonNull String str) {
        if (this.mMarkdownParser == null) {
            MDLogger.m55713e(TAG, "PrinterMarkDownTextView is not initialized. Please call init() first.");
            return;
        }
        this.mOriginText = str;
        setMinHeight(0);
        this.mMarkdownParser.getMarkwon().setMarkdown(this, str);
    }

    public void startPrinting(String str) {
        startPrinting(str, 0);
    }

    public boolean isStarted() {
        return this.isStarted;
    }

    public void startPrinting(String str, int i) {
        if (this.mMarkdownParser == null) {
            MDLogger.m55713e(TAG, "PrinterMarkDownTextView is not initialized. Please call init() first.");
            return;
        }
        if (this.isStarted) {
            MDLogger.m55713e(TAG, "appendPrinting printing has started!");
            return;
        }
        setMinHeight(0);
        this.mCurrentPrintIndex = 0;
        this.isPrinting = true;
        this.isStopByUser = false;
        this.mOriginText = str;
        this.isStarted = true;
        if (i <= 0) {
            i = 0;
        }
        this.mMarkdownParser.setPrintingState(true);
        this.mParsedContentText = new SpannableStringBuilder(this.mMarkdownParser.getMarkwon().toMarkdown(this.mOriginText));
        printing(i, this.mChunkSize);
        PrintingEventListener printingEventListener = this.mPrintingEventListener;
        if (printingEventListener != null) {
            printingEventListener.onPrintStart();
        }
        MarkDownPrintData markDownPrintData = this.mPrintData;
        if (markDownPrintData != null) {
            markDownPrintData.isStopByUser = false;
            markDownPrintData.isPrinting = this.isPrinting;
            markDownPrintData.originalText = this.mOriginText;
            markDownPrintData.parsedMarkdownText = this.mParsedContentText;
            markDownPrintData.interval = this.mInterval;
            markDownPrintData.chunkSize = this.mChunkSize;
        }
    }

    public void appendPrinting(String str) {
        appendPrinting(str, true);
    }

    public void appendPrinting(String str, boolean z) {
        if (!this.isStarted) {
            MDLogger.m55713e(TAG, "appendPrinting printing has not started!");
            return;
        }
        if (z) {
            this.mOriginText += str;
        } else {
            this.mOriginText = str;
        }
        this.mParsedContentText = new SpannableStringBuilder(this.mMarkdownParser.getMarkwon().toMarkdown(this.mOriginText));
        this.isStopByUser = false;
        this.isPrinting = true;
        printing(this.mCurrentPrintIndex, this.mChunkSize);
        MarkDownPrintData markDownPrintData = this.mPrintData;
        if (markDownPrintData != null) {
            markDownPrintData.isPrinting = this.isPrinting;
            markDownPrintData.originalText = this.mOriginText;
            markDownPrintData.parsedMarkdownText = this.mParsedContentText;
        }
    }

    public void setPrintData(MarkDownPrintData markDownPrintData) {
        this.mPrintData = markDownPrintData;
    }

    public MarkDownPrintData getPrintData() {
        return this.mPrintData;
    }

    public void stopPrinting(String str) {
        if (!this.isStarted) {
            MDLogger.m55713e(TAG, "appendPrinting printing has not started!");
            return;
        }
        this.isStarted = false;
        if (this.isPrinting) {
            this.mEndMessage = str;
            this.isStopByUser = true;
            MAIN_HANDLER.removeCallbacks(this.mPrintTask);
            this.isPrinting = false;
            this.mMarkdownParser.setPrintingState(false);
            if (!TextUtils.isEmpty(str)) {
                this.mEndMessage = str;
            }
            clearGradient();
            boolean z = this.mCurrentPrintIndex >= this.mParsedContentText.length() - 1;
            SpannableStringBuilder spannableStringBuilderHandleSpan = handleSpan(this.mParsedContentText, this.mCurrentPrintIndex, z ? null : this.mEndMessage);
            if (!z) {
                setEndMessageStyle(spannableStringBuilderHandleSpan);
            }
            setTextSafely(spannableStringBuilderHandleSpan);
            PrintingEventListener printingEventListener = this.mPrintingEventListener;
            if (printingEventListener != null) {
                printingEventListener.onPrintStop(z);
            }
            MarkDownPrintData markDownPrintData = this.mPrintData;
            if (markDownPrintData != null) {
                markDownPrintData.showingText = spannableStringBuilderHandleSpan;
                markDownPrintData.isPrinting = this.isPrinting;
                markDownPrintData.isStopByUser = this.isStopByUser;
            }
        }
    }

    public void restore(MarkDownPrintData markDownPrintData) {
        MDLogger.m55712d(TAG, "restore-markDownData:" + markDownPrintData);
        if (markDownPrintData == null || TextUtils.isEmpty(markDownPrintData.showingText) || this.mPrintData == markDownPrintData) {
            return;
        }
        this.mPrintData = markDownPrintData;
        setMinHeight(0);
        MarkDownPrintData markDownPrintData2 = this.mPrintData;
        this.mParsedContentText = markDownPrintData2.parsedMarkdownText;
        this.mCurrentPrintIndex = markDownPrintData2.currentIndex;
        this.mChunkSize = markDownPrintData2.chunkSize;
        this.mInterval = markDownPrintData2.interval;
        this.isPrinting = markDownPrintData2.isPrinting;
        this.isStopByUser = markDownPrintData2.isStopByUser;
        setTextSafely(markDownPrintData2.showingText);
        this.mOriginText = this.mPrintData.originalText;
        if (this.isPrinting && !this.isStopByUser) {
            printing(this.mCurrentPrintIndex, this.mChunkSize);
        }
        handleSpm();
    }

    public void setSizeChangedListener(SizeChangedListener sizeChangedListener) {
        this.mSizeChangedListener = sizeChangedListener;
    }

    public void setPrintingEventListener(PrintingEventListener printingEventListener) {
        this.mPrintingEventListener = printingEventListener;
    }

    public void pause() {
        if (!this.isStarted) {
            MDLogger.m55713e(TAG, "appendPrinting printing has not started!");
            return;
        }
        this.isPrinting = false;
        this.mMarkdownParser.setPrintingState(false);
        MAIN_HANDLER.removeCallbacks(this.mPrintTask);
        PrintingEventListener printingEventListener = this.mPrintingEventListener;
        if (printingEventListener != null) {
            printingEventListener.onPrintPaused(this.mCurrentPrintIndex);
        }
    }

    public void resume() {
        resume(this.mCurrentPrintIndex);
    }

    public void resume(int i) {
        if (!this.isStarted) {
            MDLogger.m55713e(TAG, "appendPrinting printing has not started!");
            return;
        }
        if (this.isPrinting) {
            return;
        }
        this.isStopByUser = false;
        this.isPrinting = true;
        if (i <= this.mParsedContentText.length()) {
            this.mMarkdownParser.setPrintingState(true);
            printing(this.mCurrentPrintIndex, this.mChunkSize);
        }
        PrintingEventListener printingEventListener = this.mPrintingEventListener;
        if (printingEventListener != null) {
            printingEventListener.onPrintResumed();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredHeight = getMeasuredHeight();
        if (measuredHeight != this.mHeight) {
            SizeChangedListener sizeChangedListener = this.mSizeChangedListener;
            if (sizeChangedListener != null) {
                sizeChangedListener.onSizeChanged(getMeasuredWidth(), measuredHeight);
            }
            if (measuredHeight > this.mHeight) {
                setMinHeight(measuredHeight);
            }
            this.mHeight = measuredHeight;
        }
    }

    private void printing(int i, int i2) {
        if (this.isDestroyed) {
            return;
        }
        int i3 = i + i2;
        if (i3 >= this.mParsedContentText.length()) {
            MDLogger.m55716i(TAG, "end >= spannablePrintText.length()");
            this.isPrinting = false;
            this.mMarkdownParser.setPrintingState(false);
            setTextSafely(this.mParsedContentText);
            onStopPrinting();
        } else {
            SpannableStringBuilder spannableStringBuilderHandleSpan = handleSpan(this.mParsedContentText, i3);
            if (spannableStringBuilderHandleSpan == null) {
                return;
            }
            this.mCurrentPrintIndex = i3;
            gradiantColorAnimateText(i3, spannableStringBuilderHandleSpan);
            setTextSafely(spannableStringBuilderHandleSpan);
            if (!this.isStopByUser) {
                Handler handler = MAIN_HANDLER;
                handler.removeCallbacks(this.mPrintTask);
                handler.postDelayed(this.mPrintTask, this.mInterval);
            } else {
                MAIN_HANDLER.removeCallbacks(this.mPrintTask);
                MDLogger.m55716i(TAG, "printing---isStopByUser==true");
                this.isPrinting = false;
                onStopPrinting();
            }
        }
        MarkDownPrintData markDownPrintData = this.mPrintData;
        if (markDownPrintData != null) {
            markDownPrintData.currentIndex = this.mCurrentPrintIndex;
        }
    }

    private void clearGradient() {
        if (this.mGradiantSpans == null) {
            return;
        }
        this.mParsedContentText.removeSpan(OpacitySpan.class);
    }

    private void gradiantColorAnimateText(int i, SpannableStringBuilder spannableStringBuilder) {
        if (i == this.mParsedContentText.length()) {
            return;
        }
        if (this.mGradiantSpans == null) {
            this.mGradiantSpans = new OpacitySpan[10];
            for (int i2 = 0; i2 < 10; i2++) {
                this.mGradiantSpans[9 - i2] = new OpacitySpan((int) ((i2 * 255.0f) / 10.0f));
            }
        }
        for (int i3 = 0; i3 < 10; i3++) {
            int i4 = i - i3;
            int i5 = i4 - 1;
            if (i5 < 0) {
                return;
            }
            spannableStringBuilder.setSpan(this.mGradiantSpans[9 - i3], i5, i4, 33);
        }
    }

    private SpannableStringBuilder handleSpan(SpannableStringBuilder spannableStringBuilder, int i) {
        return handleSpan(spannableStringBuilder, i, "");
    }

    private SpannableStringBuilder handleSpan(SpannableStringBuilder spannableStringBuilder, int i, String str) {
        SpannableStringBuilder spannableStringBuilderAppend;
        if (TextUtils.isEmpty(str)) {
            spannableStringBuilderAppend = new SpannableStringBuilder(spannableStringBuilder.subSequence(0, i));
        } else {
            spannableStringBuilderAppend = new SpannableStringBuilder(spannableStringBuilder.subSequence(0, i)).append((CharSequence) str);
        }
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannableStringBuilder.getSpans(0, i, CharacterStyle.class);
        if (characterStyleArr == null) {
            return null;
        }
        for (CharacterStyle characterStyle : characterStyleArr) {
            if (characterStyle != null) {
                spannableStringBuilderAppend.setSpan(characterStyle, spannableStringBuilder.getSpanStart(characterStyle), Math.min(spannableStringBuilder.getSpanEnd(characterStyle), i), spannableStringBuilder.getSpanFlags(characterStyle));
            }
        }
        return spannableStringBuilderAppend;
    }

    private void onStopPrinting() {
        PrintingEventListener printingEventListener = this.mPrintingEventListener;
        if (printingEventListener != null) {
            SpannableStringBuilder spannableStringBuilder = this.mParsedContentText;
            printingEventListener.onPrintStop(spannableStringBuilder == null || this.mCurrentPrintIndex == spannableStringBuilder.length());
        }
    }

    private void setEndMessageStyle(SpannableStringBuilder spannableStringBuilder) {
        if (TextUtils.isEmpty(this.mEndMessage)) {
            return;
        }
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#999999")), spannableStringBuilder.length() - this.mEndMessage.length(), spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(Utils.dpToPx(getContext(), 13.0f), false), spannableStringBuilder.length() - this.mEndMessage.length(), spannableStringBuilder.length(), 33);
    }

    public void onDestroy() {
        LoadIconUtil.check();
        this.isDestroyed = true;
        this.mPrintData = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onLifecycleDestroy() {
        onDestroy();
    }

    public void setMarkdownStyles(MarkdownStyles markdownStyles) {
        MarkdownParser markdownParser = this.mMarkdownParser;
        if (markdownParser != null) {
            this.mMarkdownStyles = markdownStyles;
            markdownParser.updateMarkdownStyles(markdownStyles);
        }
    }

    public void setTextSafely(SpannableStringBuilder spannableStringBuilder) {
        MarkdownParser markdownParser = this.mMarkdownParser;
        if (markdownParser != null) {
            markdownParser.getMarkwon().setParsedMarkdown(this, spannableStringBuilder);
        }
        MarkDownPrintData markDownPrintData = this.mPrintData;
        if (markDownPrintData == null || spannableStringBuilder == null) {
            return;
        }
        markDownPrintData.showingText = spannableStringBuilder;
    }

    public void setMaxWidthForMeasure(int i) {
        this.maxWidth = i;
    }

    @Override // com.fluid.afm.IMarkdownLayer
    public int getViewMaxWidth() {
        return this.maxWidth;
    }

    @Override // com.fluid.afm.IMarkdownLayer
    public String getOriginText() {
        return this.mOriginText;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        final IClickableSpan[] iClickableSpanArr;
        if (this.mElementClickEventCallback == null) {
            return;
        }
        CharSequence text = getText();
        if (text instanceof Spannable) {
            Spanned spanned = (Spanned) text;
            if (spanned.length() == 0 || (iClickableSpanArr = (IClickableSpan[]) spanned.getSpans(0, spanned.length(), IClickableSpan.class)) == null || iClickableSpanArr.length == this.mExposureNodeCount) {
                return;
            }
            this.mClickableSpans = iClickableSpanArr;
            handleScrollerSpm();
            this.mExposureNodeCount = iClickableSpanArr.length;
            post(new Runnable() { // from class: com.fluid.afm.markdown.widget.PrinterMarkDownTextView$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$afterTextChanged$2(iClickableSpanArr);
                }
            });
        }
    }

    private void handleScrollerSpm() {
        if (this.initialedScrollerWatcher || this.mClickableSpans == null) {
            return;
        }
        this.initialedScrollerWatcher = true;
        View viewFindScroller = findScroller(getParent());
        if (viewFindScroller instanceof RecyclerView) {
            ((RecyclerView) viewFindScroller).addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.fluid.afm.markdown.widget.PrinterMarkDownTextView.1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                    super.onScrollStateChanged(recyclerView, i);
                    if (i == 0) {
                        PrinterMarkDownTextView printerMarkDownTextView = PrinterMarkDownTextView.this;
                        printerMarkDownTextView.lambda$afterTextChanged$2(printerMarkDownTextView.mClickableSpans);
                    }
                }
            });
        } else if (viewFindScroller != null) {
            viewFindScroller.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.fluid.afm.markdown.widget.PrinterMarkDownTextView$$ExternalSyntheticLambda1
                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    this.f$0.lambda$handleScrollerSpm$3(view, i, i2, i3, i4);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleScrollerSpm$3(View view, int i, int i2, int i3, int i4) {
        lambda$afterTextChanged$2(this.mClickableSpans);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View findScroller(ViewParent viewParent) {
        ViewParent parent = viewParent.getParent();
        if ((parent instanceof View) && ((parent instanceof RecyclerView) || ((View) parent).isScrollContainer())) {
            return (View) parent;
        }
        if (parent == 0) {
            return null;
        }
        return findScroller(parent);
    }

    private void handleSpm() {
        IClickableSpan[] iClickableSpanArr = this.mClickableSpans;
        if (iClickableSpanArr == null || iClickableSpanArr.length == 0) {
            return;
        }
        lambda$afterTextChanged$2(iClickableSpanArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: handleSpm, reason: merged with bridge method [inline-methods] */
    public void lambda$afterTextChanged$2(IClickableSpan[] iClickableSpanArr) {
        int iHeight;
        int i;
        if (iClickableSpanArr == null || iClickableSpanArr.length == 0) {
            return;
        }
        Rect rect = new Rect();
        boolean globalVisibleRect = getGlobalVisibleRect(rect);
        MDLogger.m55712d(TAG, "updateEventLogList:rect:" + rect + " rect isVisible:" + globalVisibleRect);
        if (globalVisibleRect) {
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            i = rect.top - iArr[1];
            iHeight = rect.height() + i;
            MDLogger.m55712d(TAG, "updateEventLogList:location:" + Arrays.toString(iArr) + ",startY:" + i + ",endY:" + iHeight);
        } else {
            iHeight = 0;
            i = 0;
        }
        ArrayList arrayList = new ArrayList();
        for (IClickableSpan iClickableSpan : iClickableSpanArr) {
            if ((iClickableSpan instanceof AsyncDrawableSpan) && !((AsyncDrawableSpan) iClickableSpan).isClickable()) {
                return;
            }
            boolean z = (iClickableSpan.getTop() > i && iClickableSpan.getTop() < iHeight) || (iClickableSpan.getBottom() > i && iClickableSpan.getBottom() < iHeight);
            MDLogger.m55712d(TAG, "updateEventLogList:" + iClickableSpan.getClass().getSimpleName() + " span.getTop():" + iClickableSpan.getTop() + ", span.getBottom()" + iClickableSpan.getBottom() + ",visible:" + z);
            arrayList.add(new EventModel(iClickableSpan.getType(), iClickableSpan.getUrl(), iClickableSpan.getLiteral(), z));
        }
        if (arrayList.equals(this.mEventModels)) {
            return;
        }
        this.mEventModels = arrayList;
        ElementClickEventCallback elementClickEventCallback = this.mElementClickEventCallback;
        if (elementClickEventCallback != null) {
            elementClickEventCallback.exposureSpmBehavior(arrayList);
        }
    }

    public int getPrintIndex() {
        return this.mCurrentPrintIndex;
    }

    public static class MarkDownPrintData {
        public int chunkSize;
        public int currentIndex;
        public boolean hasBoundView;
        public int interval;
        public boolean isPrinting;
        public boolean isStopByUser;
        public String originalText;
        public SpannableStringBuilder parsedMarkdownText;
        public SpannableStringBuilder showingText;

        public String toString() {
            return "MarkDownPrintData{chunkSize=" + this.chunkSize + ", speed=" + this.interval + ", isPrinting=" + this.isPrinting + ", showingText='" + ((Object) this.showingText) + DinamicTokenizer.TokenSQ + ", printingText='" + ((Object) this.parsedMarkdownText) + DinamicTokenizer.TokenSQ + ", currentIndex=" + this.currentIndex + ", createdView=" + this.hasBoundView + DinamicTokenizer.TokenRBR;
        }
    }
}
