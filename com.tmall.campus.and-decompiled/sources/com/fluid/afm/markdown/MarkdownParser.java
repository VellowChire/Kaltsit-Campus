package com.fluid.afm.markdown;

import android.content.Context;
import android.graphics.Paint;
import android.os.Build;
import android.os.SystemClock;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.fluid.afm.ContextHolder;
import com.fluid.afm.StreamOutStateObserver;
import com.fluid.afm.markdown.code.CodeBlockPlugin;
import com.fluid.afm.markdown.widget.PrinterMarkDownTextView;
import com.fluid.afm.styles.MarkdownStyles;
import com.fluid.afm.utils.MDLogger;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.Markwon;
import io.noties.markwon.core.CorePlugin;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.inlineparser.MarkwonInlineParser;
import io.noties.markwon.inlineparser.MarkwonInlineParserPlugin;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class MarkdownParser {
    public static final String TAG = "MarkdownParser";
    private Markwon mMarkwon;
    private Markwon.Builder mMarkwonBuilder;
    private MarkwonTheme mMarkwonTheme;
    private MarkdownStyles mProductStyles;
    private final List<StreamOutStateObserver> mStreamOutStateObservers = new ArrayList();
    private final PrinterMarkDownTextView mTextView;

    public MarkdownParser(Context context, List<AbstractMarkwonPlugin> list, PrinterMarkDownTextView printerMarkDownTextView, MarkdownStyles markdownStyles) {
        this.mTextView = printerMarkDownTextView;
        this.mProductStyles = markdownStyles;
        init(context, list);
    }

    public void updateMarkdownStyles(MarkdownStyles markdownStyles) {
        if (markdownStyles == null) {
            return;
        }
        this.mProductStyles = markdownStyles;
        MarkwonTheme markwonTheme = this.mMarkwonTheme;
        if (markwonTheme != null) {
            markwonTheme.updateStyles(markdownStyles);
        }
        if (this.mTextView == null) {
            return;
        }
        updateTextViewStyle(markdownStyles);
        PrinterMarkDownTextView printerMarkDownTextView = this.mTextView;
        printerMarkDownTextView.setText(printerMarkDownTextView.getText());
    }

    private void updateTextViewStyle(MarkdownStyles markdownStyles) {
        if (markdownStyles == null) {
            return;
        }
        if (markdownStyles.paragraphStyle().fontSize() > 0.0f) {
            this.mTextView.setTextSize(0, markdownStyles.paragraphStyle().fontSize());
        }
        if (markdownStyles.paragraphStyle().lineHeight() > 0) {
            this.mTextView.setLineSpacing(0.0f, 1.0f);
            if (Build.VERSION.SDK_INT >= 28) {
                this.mTextView.setFallbackLineSpacing(false);
            }
            Paint.FontMetrics fontMetrics = this.mTextView.getPaint().getFontMetrics();
            this.mTextView.setLineSpacing(markdownStyles.paragraphStyle().lineHeight() - (fontMetrics.bottom - fontMetrics.top), 1.0f);
        }
        if (markdownStyles.paragraphStyle().fontColor() != 0) {
            this.mTextView.setTextColor(markdownStyles.paragraphStyle().fontColor());
        }
    }

    public void setPrintingState(boolean z) {
        try {
            Iterator<StreamOutStateObserver> it = this.mStreamOutStateObservers.iterator();
            while (it.hasNext()) {
                it.next().onStreamOutStateChanged(z);
            }
        } catch (Exception e) {
            MDLogger.m55714e(TAG, "delieverIsAnimationFinish error", e);
        }
    }

    private void init(Context context, List<AbstractMarkwonPlugin> list) {
        if (ContextHolder.getContext() == null) {
            ContextHolder.setContext(context.getApplicationContext());
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        for (Object obj : arrayList) {
            if (obj instanceof StreamOutStateObserver) {
                this.mStreamOutStateObservers.add((StreamOutStateObserver) obj);
            }
        }
        arrayList.addAll(getDefaultPlugins(context));
        this.mMarkwonBuilder = Markwon.builderWithPlugs(context, arrayList);
        MarkwonTheme markwonThemeBuild = MarkwonTheme.emptyBuilder().setStyles(this.mProductStyles).setTextView(this.mTextView).build(arrayList);
        this.mMarkwonTheme = markwonThemeBuild;
        this.mMarkwonBuilder.setMarkdownTheme(markwonThemeBuild);
        this.mMarkwon = this.mMarkwonBuilder.build();
        updateTextViewStyle(this.mProductStyles);
    }

    private ArrayList<AbstractMarkwonPlugin> getDefaultPlugins(Context context) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList<AbstractMarkwonPlugin> arrayList = new ArrayList<>(4);
        arrayList.add(CorePlugin.create(context));
        arrayList.add(CodeBlockPlugin.create(context, true));
        arrayList.add(new AbstractMarkwonPlugin() { // from class: com.fluid.afm.markdown.MarkdownParser.1
            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            @NonNull
            public String processMarkdown(@NonNull String str) {
                Matcher matcher = Pattern.compile("\\${1,2}\\s*\\\\bm\\{([A-Za-z]{1,9})\\}\\s*\\${1,2}").matcher(str);
                StringBuffer stringBuffer = new StringBuffer();
                while (matcher.find()) {
                    matcher.appendReplacement(stringBuffer, "***" + matcher.group(1) + "***");
                }
                matcher.appendTail(stringBuffer);
                return super.processMarkdown(stringBuffer.toString());
            }
        });
        arrayList.add(MarkwonInlineParserPlugin.create(MarkwonInlineParser.factoryBuilder()));
        MDLogger.m55712d(TAG, "addPlugin costTime=" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return arrayList;
    }

    public TextView getTextView() {
        return this.mTextView;
    }

    public void setTextSetter(Markwon.TextSetter textSetter) {
        this.mMarkwonBuilder.textSetter(textSetter);
    }

    public Markwon getMarkwon() {
        return this.mMarkwon;
    }
}
