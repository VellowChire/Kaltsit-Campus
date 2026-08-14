package com.smartdigimkt.p1302c1;

import com.smartdigimkt.p1327g.AbstractC17895u;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.HashMap;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.smartdigimkt.c1.c */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17588c {

    /* JADX INFO: renamed from: a */
    public static final String[] f65241a = {"wv_hybrid:", "mraid:", "ssp:", "mvb_hybrid:"};

    /* JADX INFO: renamed from: b */
    public static final HashMap f65242b;

    static {
        Pattern.compile("hybrid://(.+?):(.+?)/(.+?)(\\?(.*?))?");
        Pattern.compile("mraid://(.+?):(.+?)/(.+?)(\\?(.*?))?");
        Pattern.compile("ssp://(.+?):(.+?)/(.+?)(\\?(.*?))?");
        Pattern.compile("mv://(.+?):(.+?)/(.+?)(\\?(.*?))?");
        f65242b = new HashMap();
        for (int i : AbstractC17895u.m76860b(9)) {
            f65242b.put(AbstractC17587b.m76565b(i), AbstractC17587b.m76564a(i));
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m76566a(String str) {
        char[] cArr = {DinamicTokenizer.TokenSQ, DinamicTokenizer.TokenESC};
        StringBuffer stringBuffer = new StringBuffer(1000);
        stringBuffer.setLength(0);
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 255) {
                int i2 = 0;
                while (true) {
                    if (i2 >= 2) {
                        stringBuffer.append(cCharAt);
                        break;
                    }
                    if (cArr[i2] == cCharAt) {
                        stringBuffer.append("\\" + cCharAt);
                        break;
                    }
                    i2++;
                }
            } else {
                stringBuffer.append("\\u");
                String upperCase = Integer.toHexString(cCharAt >>> '\b').toUpperCase();
                if (upperCase.length() == 1) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(upperCase);
                String upperCase2 = Integer.toHexString(cCharAt & 255).toUpperCase();
                if (upperCase2.length() == 1) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(upperCase2);
            }
        }
        return new String(stringBuffer);
    }
}
