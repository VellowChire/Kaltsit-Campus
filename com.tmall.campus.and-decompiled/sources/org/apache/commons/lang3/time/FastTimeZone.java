package org.apache.commons.lang3.time;

import com.taobao.android.weex_framework.util.AtomString;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes8.dex */
public class FastTimeZone {
    public static final Pattern GMT_PATTERN = Pattern.compile("^(?:(?i)GMT)?([+-])?(\\d\\d?)?(:?(\\d\\d?))?$");
    public static final TimeZone GREENWICH = new GmtTimeZone(false, 0, 0);

    public static TimeZone getGmtTimeZone(String str) {
        if ("Z".equals(str) || AtomString.ATOM_EXT_UTC.equals(str)) {
            return GREENWICH;
        }
        Matcher matcher = GMT_PATTERN.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        int i = parseInt(matcher.group(2));
        int i2 = parseInt(matcher.group(4));
        if (i == 0 && i2 == 0) {
            return GREENWICH;
        }
        return new GmtTimeZone(parseSign(matcher.group(1)), i, i2);
    }

    public static int parseInt(String str) {
        if (str != null) {
            return Integer.parseInt(str);
        }
        return 0;
    }

    public static boolean parseSign(String str) {
        return str != null && str.charAt(0) == '-';
    }
}
