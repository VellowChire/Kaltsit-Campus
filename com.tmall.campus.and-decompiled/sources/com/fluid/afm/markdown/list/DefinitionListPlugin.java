package com.fluid.afm.markdown.list;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.fluid.afm.utils.MDLogger;
import io.noties.markwon.AbstractMarkwonPlugin;
import java.util.regex.Pattern;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes4.dex */
public class DefinitionListPlugin extends AbstractMarkwonPlugin {
    private static final Pattern TABLE_PATTERN = Pattern.compile("\\|[ \\t]*:?-+:?[ \\t]*(\\|[ \\t]*:?-+:?[ \\t]*)*(\\|$)?", 8);
    private static final String TAG = "DefinitionListPlugin";

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public String processMarkdown(@NonNull String str) {
        return (str.contains(SymbolExpUtil.SYMBOL_COLON) && !hasMarkdownTable(str) && hasDefinitionList(str)) ? processDefinitionList(str, System.currentTimeMillis()) : str;
    }

    private boolean hasDefinitionList(String str) {
        int length = str.length();
        boolean z = true;
        boolean z2 = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\n') {
                z = true;
            } else if (!z || (cCharAt != ' ' && cCharAt != '\t')) {
                if (z && cCharAt == ':') {
                    if (z2) {
                        return true;
                    }
                } else if (z) {
                    z2 = true;
                }
                z = false;
            }
        }
        return false;
    }

    private String processDefinitionList(String str, long j) {
        StringBuilder sb = new StringBuilder(str.length() + 100);
        String[] strArrSplit = str.split("\n");
        int i = 0;
        boolean z = false;
        while (true) {
            if (i >= strArrSplit.length) {
                break;
            }
            int iFindDefinitionListStart = findDefinitionListStart(strArrSplit, i);
            if (iFindDefinitionListStart == -1) {
                while (i < strArrSplit.length) {
                    sb.append(strArrSplit[i]);
                    sb.append('\n');
                    i++;
                }
            } else {
                int i2 = i;
                while (i2 < iFindDefinitionListStart) {
                    sb.append(strArrSplit[i2]);
                    sb.append('\n');
                    i2++;
                    z = false;
                }
                int iFindDefinitionListEnd = findDefinitionListEnd(strArrSplit, iFindDefinitionListStart);
                if (z && iFindDefinitionListStart > i) {
                    sb.append('\n');
                }
                processDefinitionListSection(strArrSplit, iFindDefinitionListStart, iFindDefinitionListEnd, sb);
                z = true;
                i = iFindDefinitionListEnd + 1;
                if (i < strArrSplit.length && !strArrSplit[i].trim().isEmpty()) {
                    sb.append('\n');
                }
            }
        }
        MDLogger.m55716i(TAG, "processDefinitionList cost: " + (System.currentTimeMillis() - j));
        return sb.toString();
    }

    private int findDefinitionListEnd(String[] strArr, int i) {
        int i2;
        int i3;
        boolean z = false;
        while (i < strArr.length) {
            String strTrim = strArr[i].trim();
            if (isOtherMarkdownFormat(strTrim)) {
                return i - 1;
            }
            if (strTrim.isEmpty()) {
                if (z && ((i3 = i + 1) >= strArr.length || !isDefinitionListLine(strArr[i3]))) {
                    return i - 1;
                }
            } else {
                if (!isDefinitionListLine(strTrim) && z) {
                    return i - 1;
                }
                if (strTrim.startsWith(SymbolExpUtil.SYMBOL_COLON) || ((i2 = i + 1) < strArr.length && strArr[i2].trim().startsWith(SymbolExpUtil.SYMBOL_COLON))) {
                    z = true;
                } else if (z) {
                    return i - 1;
                }
            }
            i++;
        }
        return strArr.length - 1;
    }

    private boolean isDefinitionListLine(String str) {
        if (str.trim().startsWith(SymbolExpUtil.SYMBOL_COLON)) {
            return true;
        }
        return !isOtherMarkdownFormat(r3);
    }

    private boolean isOtherMarkdownFormat(String str) {
        return isMarkdownHeader(str) || isMarkdownList(str) || isCodeBlock(str) || isHorizontalRule(str);
    }

    private int findDefinitionListStart(String[] strArr, int i) {
        while (i < strArr.length - 1) {
            String strTrim = strArr[i].trim();
            int i2 = i + 1;
            String strTrim2 = strArr[i2].trim();
            if (!strTrim.isEmpty() && strTrim2.startsWith(SymbolExpUtil.SYMBOL_COLON) && !isOtherMarkdownFormat(strTrim)) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    private void processDefinitionListSection(String[] strArr, int i, int i2, StringBuilder sb) {
        sb.append("<dl>\n");
        while (i <= i2) {
            String strTrim = strArr[i].trim();
            if (!strTrim.isEmpty()) {
                if (!strTrim.startsWith(SymbolExpUtil.SYMBOL_COLON)) {
                    int i3 = i + 1;
                    if (i3 <= i2 && strArr[i3].trim().startsWith(SymbolExpUtil.SYMBOL_COLON)) {
                        sb.append("  <dt>");
                        sb.append(strTrim);
                        sb.append("</dt>\n");
                    } else {
                        sb.append(strArr[i]);
                        sb.append('\n');
                    }
                } else {
                    String strTrim2 = strTrim.substring(1).trim();
                    if (!strTrim2.isEmpty()) {
                        sb.append("  <dd>");
                        sb.append(strTrim2);
                        sb.append("</dd>\n");
                    }
                }
            }
            i++;
        }
        sb.append("</dl>\n");
    }

    private boolean isMarkdownHeader(String str) {
        return str.startsWith("#") || str.startsWith("=====") || str.startsWith("-----");
    }

    private boolean isMarkdownList(String str) {
        return str.matches("^\\s*[-*+]\\s+.*") || str.matches("^\\s*\\d+\\.\\s+.*");
    }

    private boolean isCodeBlock(String str) {
        return str.startsWith("```") || str.startsWith("    ") || str.startsWith("\t");
    }

    private boolean isHorizontalRule(String str) {
        return str.matches("^\\s*(\\*\\s*){3,}$") || str.matches("^\\s*(-\\s*){3,}$") || str.matches("^\\s*(_\\s*){3,}$");
    }

    private boolean hasMarkdownTable(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return TABLE_PATTERN.matcher(str).find();
        } catch (Throwable th) {
            MDLogger.m55715e(TAG, th);
            return false;
        }
    }

    public static DefinitionListPlugin create() {
        return new DefinitionListPlugin();
    }
}
