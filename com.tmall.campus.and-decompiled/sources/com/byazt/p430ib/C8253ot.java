package com.byazt.p430ib;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.byazt.ib.ot */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 5})
public final class C8253ot {

    /* JADX INFO: renamed from: dt */
    public final String f36105dt;

    /* JADX INFO: renamed from: i */
    public final String f36106i;

    /* JADX INFO: renamed from: t */
    public final String f36107t;

    /* JADX INFO: renamed from: w */
    public final String f36108w;

    /* JADX INFO: renamed from: vf */
    public static final Pattern f36104vf = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* JADX INFO: renamed from: a */
    public static final Pattern f36103a = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    private C8253ot(String str, String str2, String str3, String str4) {
        this.f36107t = str;
        this.f36105dt = str2;
        this.f36106i = str3;
        this.f36108w = str4;
    }

    /* JADX INFO: renamed from: vf */
    public static C8253ot m37523vf(String str) {
        Matcher matcher = f36104vf.matcher(str);
        if (!matcher.lookingAt()) {
            return null;
        }
        String strGroup = matcher.group(1);
        Locale locale = Locale.US;
        String lowerCase = strGroup.toLowerCase(locale);
        String lowerCase2 = matcher.group(2).toLowerCase(locale);
        Matcher matcher2 = f36103a.matcher(str);
        String str2 = null;
        for (int iEnd = matcher.end(); iEnd < str.length(); iEnd = matcher2.end()) {
            matcher2.region(iEnd, str.length());
            if (!matcher2.lookingAt()) {
                return null;
            }
            if ("charset".equalsIgnoreCase(matcher2.group(1))) {
                String strGroup2 = matcher2.group(2);
                if (strGroup2 != null) {
                    if (strGroup2.startsWith(DXBindingXConstant.SINGLE_QUOTE) && strGroup2.endsWith(DXBindingXConstant.SINGLE_QUOTE) && strGroup2.length() > 2) {
                        strGroup2 = strGroup2.substring(1, strGroup2.length() - 1);
                    }
                } else {
                    strGroup2 = matcher2.group(3);
                }
                if (str2 != null && !str2.equalsIgnoreCase(strGroup2)) {
                    return null;
                }
                str2 = strGroup2;
            }
        }
        return new C8253ot(str, lowerCase, lowerCase2, str2);
    }

    /* JADX INFO: renamed from: vf */
    public String m37526vf() {
        return this.f36105dt;
    }

    /* JADX INFO: renamed from: a */
    public String m37524a() {
        return this.f36106i;
    }

    /* JADX INFO: renamed from: t */
    public Charset m37525t() {
        return m37527vf((Charset) null);
    }

    /* JADX INFO: renamed from: vf */
    public Charset m37527vf(Charset charset) {
        try {
            String str = this.f36108w;
            return str != null ? Charset.forName(str) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public String toString() {
        return this.f36107t;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C8253ot) && ((C8253ot) obj).f36107t.equals(this.f36107t);
    }

    public int hashCode() {
        return this.f36107t.hashCode();
    }
}
