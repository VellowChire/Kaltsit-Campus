package com.alipay.android.phone.mrpc.core;

import android.text.format.Time;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.alipay.android.phone.mrpc.core.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C3551k {

    /* JADX INFO: renamed from: a */
    public static final Pattern f4722a = Pattern.compile("([0-9]{1,2})[- ]([A-Za-z]{3,9})[- ]([0-9]{2,4})[ ]([0-9]{1,2}:[0-9][0-9]:[0-9][0-9])");

    /* JADX INFO: renamed from: b */
    public static final Pattern f4723b = Pattern.compile("[ ]([A-Za-z]{3,9})[ ]+([0-9]{1,2})[ ]([0-9]{1,2}:[0-9][0-9]:[0-9][0-9])[ ]([0-9]{2,4})");

    /* JADX INFO: renamed from: com.alipay.android.phone.mrpc.core.k$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f4724a;

        /* JADX INFO: renamed from: b */
        public int f4725b;

        /* JADX INFO: renamed from: c */
        public int f4726c;

        public a(int i, int i2, int i3) {
            this.f4724a = i;
            this.f4725b = i2;
            this.f4726c = i3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m2171a(String str) {
        int iM2173c;
        int iM2174d;
        int iM2172b;
        a aVarM2175e;
        int i;
        int i2;
        int i3;
        Matcher matcher = f4722a.matcher(str);
        if (matcher.find()) {
            iM2172b = m2172b(matcher.group(1));
            iM2173c = m2173c(matcher.group(2));
            iM2174d = m2174d(matcher.group(3));
            aVarM2175e = m2175e(matcher.group(4));
        } else {
            Matcher matcher2 = f4723b.matcher(str);
            if (!matcher2.find()) {
                throw new IllegalArgumentException();
            }
            iM2173c = m2173c(matcher2.group(1));
            int iM2172b2 = m2172b(matcher2.group(2));
            a aVarM2175e2 = m2175e(matcher2.group(3));
            iM2174d = m2174d(matcher2.group(4));
            iM2172b = iM2172b2;
            aVarM2175e = aVarM2175e2;
        }
        if (iM2174d >= 2038) {
            i2 = 0;
            i3 = 2038;
            i = 1;
        } else {
            i = iM2172b;
            i2 = iM2173c;
            i3 = iM2174d;
        }
        Time time = new Time(AtomString.ATOM_EXT_UTC);
        time.set(aVarM2175e.f4726c, aVarM2175e.f4725b, aVarM2175e.f4724a, i, i2, i3);
        return time.toMillis(false);
    }

    /* JADX INFO: renamed from: b */
    public static int m2172b(String str) {
        return str.length() == 2 ? ((str.charAt(0) - '0') * 10) + (str.charAt(1) - '0') : str.charAt(0) - '0';
    }

    /* JADX INFO: renamed from: c */
    public static int m2173c(String str) {
        int lowerCase = ((Character.toLowerCase(str.charAt(0)) + Character.toLowerCase(str.charAt(1))) + Character.toLowerCase(str.charAt(2))) - 291;
        if (lowerCase == 9) {
            return 11;
        }
        if (lowerCase == 10) {
            return 1;
        }
        if (lowerCase == 22) {
            return 0;
        }
        if (lowerCase == 26) {
            return 7;
        }
        if (lowerCase == 29) {
            return 2;
        }
        if (lowerCase == 32) {
            return 3;
        }
        if (lowerCase == 40) {
            return 6;
        }
        if (lowerCase == 42) {
            return 5;
        }
        if (lowerCase == 48) {
            return 10;
        }
        switch (lowerCase) {
            case 35:
                return 9;
            case 36:
                return 4;
            case 37:
                return 8;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m2174d(String str) {
        if (str.length() == 2) {
            int iCharAt = ((str.charAt(0) - '0') * 10) + (str.charAt(1) - '0');
            return iCharAt >= 70 ? iCharAt + 1900 : iCharAt + 2000;
        }
        if (str.length() == 3) {
            return ((str.charAt(0) - '0') * 100) + ((str.charAt(1) - '0') * 10) + (str.charAt(2) - '0') + 1900;
        }
        if (str.length() == 4) {
            return ((str.charAt(0) - '0') * 1000) + ((str.charAt(1) - '0') * 100) + ((str.charAt(2) - '0') * 10) + (str.charAt(3) - '0');
        }
        return 1970;
    }

    /* JADX INFO: renamed from: e */
    public static a m2175e(String str) {
        int iCharAt = str.charAt(0) - '0';
        int i = 1;
        if (str.charAt(1) != ':') {
            iCharAt = (iCharAt * 10) + (str.charAt(1) - '0');
            i = 2;
        }
        return new a(iCharAt, ((str.charAt(i + 1) - '0') * 10) + (str.charAt(i + 2) - '0'), ((str.charAt(i + 4) - '0') * 10) + (str.charAt(i + 5) - '0'));
    }
}
