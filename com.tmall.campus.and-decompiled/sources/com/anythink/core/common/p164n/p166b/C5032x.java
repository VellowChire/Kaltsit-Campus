package com.anythink.core.common.p164n.p166b;

import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.text.Typography;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C5032x {

    /* JADX INFO: renamed from: a */
    private static final String f16480a = "([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)";

    /* JADX INFO: renamed from: b */
    private static final String f16481b = "\"([^\"]*)\"";

    /* JADX INFO: renamed from: c */
    private static final Pattern f16482c = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* JADX INFO: renamed from: d */
    private static final Pattern f16483d = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* JADX INFO: renamed from: e */
    private final String f16484e;

    /* JADX INFO: renamed from: f */
    private final String f16485f;

    /* JADX INFO: renamed from: g */
    private final String f16486g;

    /* JADX INFO: renamed from: h */
    private final String f16487h;

    private C5032x(String str, String str2, String str3, String str4) {
        this.f16484e = str;
        this.f16485f = str2;
        this.f16486g = str3;
        this.f16487h = str4;
    }

    /* JADX INFO: renamed from: a */
    public static C5032x m12925a(String str) {
        Matcher matcher = f16482c.matcher(str);
        if (!matcher.lookingAt()) {
            throw new IllegalArgumentException("No subtype found for: \"" + str + Typography.quote);
        }
        String strGroup = matcher.group(1);
        Locale locale = Locale.US;
        String lowerCase = strGroup.toLowerCase(locale);
        String lowerCase2 = matcher.group(2).toLowerCase(locale);
        Matcher matcher2 = f16483d.matcher(str);
        String str2 = null;
        for (int iEnd = matcher.end(); iEnd < str.length(); iEnd = matcher2.end()) {
            matcher2.region(iEnd, str.length());
            if (!matcher2.lookingAt()) {
                throw new IllegalArgumentException("Parameter is not formatted correctly: \"" + str.substring(iEnd) + "\" for: \"" + str + Typography.quote);
            }
            String strGroup2 = matcher2.group(1);
            if (strGroup2 != null && strGroup2.equalsIgnoreCase("charset")) {
                String strGroup3 = matcher2.group(2);
                if (strGroup3 != null) {
                    if (strGroup3.startsWith(DXBindingXConstant.SINGLE_QUOTE) && strGroup3.endsWith(DXBindingXConstant.SINGLE_QUOTE) && strGroup3.length() > 2) {
                        strGroup3 = strGroup3.substring(1, strGroup3.length() - 1);
                    }
                } else {
                    strGroup3 = matcher2.group(3);
                }
                if (str2 != null && !strGroup3.equalsIgnoreCase(str2)) {
                    throw new IllegalArgumentException("Multiple charsets defined: \"" + str2 + "\" and: \"" + strGroup3 + "\" for: \"" + str + Typography.quote);
                }
                str2 = strGroup3;
            }
        }
        return new C5032x(str, lowerCase, lowerCase2, str2);
    }

    /* JADX INFO: renamed from: b */
    public static C5032x m12926b(String str) {
        try {
            return m12925a(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m12929a() {
        return this.f16485f;
    }

    /* JADX INFO: renamed from: b */
    private String m12927b() {
        return this.f16486g;
    }

    /* JADX INFO: renamed from: c */
    private Charset m12928c() {
        return m12930a((Charset) null);
    }

    /* JADX INFO: renamed from: a */
    public final Charset m12930a(Charset charset) {
        try {
            String str = this.f16487h;
            return str != null ? Charset.forName(str) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public final String toString() {
        return this.f16484e;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C5032x) && ((C5032x) obj).f16484e.equals(this.f16484e);
    }

    public final int hashCode() {
        return this.f16484e.hashCode();
    }
}
