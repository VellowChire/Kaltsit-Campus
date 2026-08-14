package com.meizu.cloud.pushsdk.p1186c.p1189c;

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.c.g */
/* JADX INFO: loaded from: classes5.dex */
public class C16595g {

    /* JADX INFO: renamed from: a */
    public static final Pattern f61757a = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* JADX INFO: renamed from: b */
    public static final Pattern f61758b = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* JADX INFO: renamed from: c */
    public final String f61759c;

    /* JADX INFO: renamed from: d */
    public final String f61760d;

    /* JADX INFO: renamed from: e */
    public final String f61761e;

    /* JADX INFO: renamed from: f */
    public final String f61762f;

    public C16595g(String str, String str2, String str3, String str4) {
        this.f61759c = str;
        this.f61760d = str2;
        this.f61761e = str3;
        this.f61762f = str4;
    }

    /* JADX INFO: renamed from: a */
    public static C16595g m72628a(String str) {
        Matcher matcher = f61757a.matcher(str);
        if (!matcher.lookingAt()) {
            return null;
        }
        String strGroup = matcher.group(1);
        Locale locale = Locale.US;
        String lowerCase = strGroup.toLowerCase(locale);
        String lowerCase2 = matcher.group(2).toLowerCase(locale);
        Matcher matcher2 = f61758b.matcher(str);
        String str2 = null;
        for (int iEnd = matcher.end(); iEnd < str.length(); iEnd = matcher2.end()) {
            matcher2.region(iEnd, str.length());
            if (!matcher2.lookingAt()) {
                return null;
            }
            if ("charset".equalsIgnoreCase(matcher2.group(1))) {
                String strGroup2 = matcher2.group(2) != null ? matcher2.group(2) : matcher2.group(3);
                if (str2 != null && !strGroup2.equalsIgnoreCase(str2)) {
                    throw new IllegalArgumentException("Multiple different charsets: " + str);
                }
                str2 = strGroup2;
            }
        }
        return new C16595g(str, lowerCase, lowerCase2, str2);
    }

    /* JADX INFO: renamed from: a */
    public String m72629a() {
        return this.f61760d;
    }

    /* JADX INFO: renamed from: b */
    public Charset m72630b() {
        String str = this.f61762f;
        if (str != null) {
            return Charset.forName(str);
        }
        return null;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C16595g) && ((C16595g) obj).f61759c.equals(this.f61759c);
    }

    public int hashCode() {
        return this.f61759c.hashCode();
    }

    public String toString() {
        return this.f61759c;
    }
}
