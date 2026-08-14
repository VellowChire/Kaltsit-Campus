package com.fluid.afm.markdown.html;

import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.fluid.afm.utils.MDLogger;
import io.noties.markwon.html.HtmlPlugin;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class CustomHtmlPlugin extends HtmlPlugin {
    private static final String TAG = "CustomHtmlPlugin";

    public static CustomHtmlPlugin create() {
        return new CustomHtmlPlugin();
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    @NonNull
    public String processMarkdown(@NonNull String str) {
        return handleFormulaCompat(appendPoiAndRelatedEntityData(modifyHighlightData(super.processMarkdown(str))));
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void beforeSetText(@NonNull TextView textView, @NonNull Spanned spanned) {
        super.beforeSetText(textView, spanned);
        try {
            if (spanned instanceof SpannableStringBuilder) {
                int iIndexOf = spanned.toString().indexOf("| |-");
                if (iIndexOf == -1) {
                    iIndexOf = spanned.toString().indexOf("||-");
                }
                if (iIndexOf == -1) {
                    iIndexOf = spanned.toString().indexOf("| |:");
                }
                if (iIndexOf != -1) {
                    ((SpannableStringBuilder) spanned).insert(iIndexOf + 2, (CharSequence) "\n");
                }
            }
        } catch (Throwable th) {
            MDLogger.m55713e(TAG, "beforeSetText...e:" + th);
        }
    }

    private String modifyHighlightData(String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            Matcher matcher = Pattern.compile("<span\\s+[^>]*class=[\"|']highlight[\"|'][^>]*>(.*?)</span>").matcher(str);
            while (matcher.find()) {
                String strGroup = matcher.group();
                if (TextUtils.isEmpty(strGroup)) {
                    MDLogger.m55712d(TAG, "span is null");
                } else {
                    String strSubstring = strGroup.substring(strGroup.indexOf(62) + 1, strGroup.lastIndexOf(60));
                    if (!TextUtils.isEmpty(strSubstring) && strSubstring.length() > 1) {
                        StringBuilder sb = new StringBuilder();
                        for (char c : strSubstring.toCharArray()) {
                            sb.append(strGroup.replace(strSubstring, String.valueOf(c)));
                        }
                        MDLogger.m55712d(TAG, "modifyHighlightData afterSpan=" + ((Object) sb));
                        str = str.replace(strGroup, sb);
                    }
                }
            }
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            if (jElapsedRealtime2 > 5) {
                MDLogger.m55712d(TAG, "modifyHighlightData end cost:" + jElapsedRealtime2);
            }
        } catch (Throwable th) {
            MDLogger.m55713e(TAG, "modifyHighlightData...e:" + th);
        }
        return str;
    }

    private String appendPoiAndRelatedEntityData(String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            Matcher matcher = Pattern.compile("<span\\s+[^>]*class=\"(poi|related-entity)\"[^>]*>(.*?)</span>").matcher(str);
            while (matcher.find()) {
                String strGroup = matcher.group();
                if (TextUtils.isEmpty(strGroup)) {
                    MDLogger.m55712d(TAG, "append span is null");
                } else {
                    String strSubstring = strGroup.substring(strGroup.indexOf(62) + 1, strGroup.lastIndexOf(60));
                    MDLogger.m55712d(TAG, "appendPoiAndRelatedEntityData spanContent=" + strSubstring + ", span=" + strGroup);
                    if (!TextUtils.isEmpty(strSubstring)) {
                        str = str.replace(strGroup, strGroup.replace("</span>", " </span>"));
                    }
                }
            }
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            if (jElapsedRealtime2 > 5) {
                MDLogger.m55712d(TAG, "appendPoiAndRelatedEntityData end cost:" + jElapsedRealtime2);
            }
        } catch (Throwable th) {
            MDLogger.m55713e(TAG, "appendPoiAndRelatedEntityData...e:" + th);
        }
        return str;
    }

    private String handleFormulaCompat(String str) {
        String strReplace;
        String strSubstring;
        try {
            Matcher matcher = Pattern.compile("(\\\\\\(.*?\\\\\\)|\\\\\\[[\\s\\S]*?\\\\\\])", 32).matcher(str);
            while (matcher.find()) {
                String strGroup = matcher.group();
                if (TextUtils.isEmpty(strGroup)) {
                    MDLogger.m55712d(TAG, "formula is null");
                } else {
                    try {
                        strSubstring = strGroup.substring(2, strGroup.length() - 2);
                    } catch (Throwable th) {
                        MDLogger.m55713e(TAG, "handleFormulaCompat e=" + th);
                    }
                    if (!TextUtils.isEmpty(strSubstring) && !TextUtils.isEmpty(strSubstring.trim())) {
                        if (strGroup.startsWith("\\[")) {
                            strReplace = strGroup.replace("\\[", "$$").replace("\\]", "$$");
                            str = str.replace(strGroup, strReplace);
                        } else {
                            strReplace = strGroup.replace("\\(", "$").replace("\\)", "$");
                            str = str.replace(strGroup, strReplace);
                        }
                        MDLogger.m55712d(TAG, "handleFormulaCompat afterFormula:" + strReplace);
                    }
                    MDLogger.m55712d(TAG, "handleFormulaCompat do not handle formula=" + strGroup);
                }
            }
        } catch (Throwable th2) {
            MDLogger.m55713e(TAG, "handleFormulaCompat...e:" + th2);
        }
        return str;
    }
}
