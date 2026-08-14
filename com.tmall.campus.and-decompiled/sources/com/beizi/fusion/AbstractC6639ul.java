package com.beizi.fusion;

import android.text.TextUtils;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.beizi.fusion.ul */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6639ul {
    /* JADX INFO: renamed from: a */
    public static String m24778a(String str, Map map) {
        if (map != null && !map.isEmpty()) {
            Pattern patternCompile = Pattern.compile("__[A-Z_^\\d]+__");
            Matcher matcher = patternCompile.matcher(str);
            while (matcher.find()) {
                String strGroup = matcher.group();
                if (!map.containsKey(strGroup) || TextUtils.isEmpty((CharSequence) map.get(strGroup))) {
                    str = matcher.replaceFirst(strGroup.replace("_", "~"));
                } else {
                    String strReplaceAll = (String) map.get(strGroup);
                    if (strReplaceAll != null && strReplaceAll.contains("\"")) {
                        strReplaceAll = strReplaceAll.replaceAll("\"", "\\\\\"");
                    }
                    String strQuoteReplacement = Matcher.quoteReplacement(strReplaceAll);
                    if (strQuoteReplacement.contains("\\\"")) {
                        strQuoteReplacement = strQuoteReplacement.replaceAll("\\\"", "\\\\\"");
                    }
                    str = matcher.replaceFirst(strQuoteReplacement);
                }
                matcher = patternCompile.matcher(str);
            }
        }
        return str.replace("~", "_");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m24779a(String str, String str2) {
        return Pattern.compile(str2).matcher(str).matches();
    }
}
