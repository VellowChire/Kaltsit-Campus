package com.byazt.p378fv;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.byazt.fv.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME, 88})
public final class C7892fo {

    /* JADX INFO: renamed from: dt */
    public final String f33789dt;

    /* JADX INFO: renamed from: i */
    public final String f33790i;

    /* JADX INFO: renamed from: t */
    public final String f33791t;

    /* JADX INFO: renamed from: w */
    public final String f33792w;

    /* JADX INFO: renamed from: vf */
    public static final Pattern f33788vf = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* JADX INFO: renamed from: a */
    public static final Pattern f33787a = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    public C7892fo(String str, String str2, String str3, String str4) {
        this.f33791t = str;
        this.f33789dt = str2;
        this.f33790i = str3;
        this.f33792w = str4;
    }

    /* JADX INFO: renamed from: vf */
    public static C7892fo m34904vf(String str) {
        Matcher matcher = f33788vf.matcher(str);
        if (!matcher.lookingAt()) {
            return null;
        }
        String strGroup = matcher.group(1);
        Locale locale = Locale.US;
        String lowerCase = strGroup.toLowerCase(locale);
        String lowerCase2 = matcher.group(2).toLowerCase(locale);
        Matcher matcher2 = f33787a.matcher(str);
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
        return new C7892fo(str, lowerCase, lowerCase2, str2);
    }

    /* JADX INFO: renamed from: vf */
    public String m34907vf() {
        return this.f33789dt;
    }

    /* JADX INFO: renamed from: a */
    public String m34905a() {
        return this.f33790i;
    }

    /* JADX INFO: renamed from: t */
    public Charset m34906t() {
        return m34908vf((Charset) null);
    }

    /* JADX INFO: renamed from: vf */
    public Charset m34908vf(Charset charset) {
        try {
            String str = this.f33792w;
            return str != null ? Charset.forName(str) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public String toString() {
        return this.f33791t;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C7892fo) && ((C7892fo) obj).f33791t.equals(this.f33791t);
    }

    public int hashCode() {
        return this.f33791t.hashCode();
    }
}
