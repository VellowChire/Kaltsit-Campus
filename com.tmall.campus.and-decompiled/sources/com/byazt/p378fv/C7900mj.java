package com.byazt.p378fv;

import com.alipay.sdk.p048m.p075n.C3734a;
import com.byazt.p621rb.C9701fo;
import com.byazt.p621rb.C9706vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.text.Typography;

/* JADX INFO: renamed from: com.byazt.fv.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME, 120})
public final class C7900mj {

    /* JADX INFO: renamed from: dt */
    public static final char[] f33844dt = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a */
    public final String f33845a;

    /* JADX INFO: renamed from: fo */
    public final String f33846fo;

    /* JADX INFO: renamed from: g */
    public final String f33847g;

    /* JADX INFO: renamed from: i */
    public final String f33848i;

    /* JADX INFO: renamed from: mj */
    public final List<String> f33849mj;

    /* JADX INFO: renamed from: t */
    public final int f33850t;

    /* JADX INFO: renamed from: vf */
    public final String f33851vf;

    /* JADX INFO: renamed from: w */
    public final String f33852w;

    /* JADX INFO: renamed from: y */
    public final List<String> f33853y;

    public C7900mj(vf vfVar) {
        this.f33851vf = vfVar.f33859vf;
        this.f33848i = m34957vf(vfVar.f33854a, false);
        this.f33852w = m34957vf(vfVar.f33858t, false);
        this.f33845a = vfVar.f33855dt;
        this.f33850t = vfVar.m34985vf();
        this.f33849mj = m34958vf(vfVar.f33860w, false);
        List<String> list = vfVar.f33857mj;
        this.f33853y = list != null ? m34958vf(list, true) : null;
        String str = vfVar.f33861y;
        this.f33847g = str != null ? m34957vf(str, false) : null;
        this.f33846fo = vfVar.toString();
    }

    /* JADX INFO: renamed from: vf */
    public URL m34968vf() {
        try {
            return new URL(this.f33846fo);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public String m34963a() {
        if (this.f33848i.isEmpty()) {
            return "";
        }
        int length = this.f33851vf.length() + 3;
        String str = this.f33846fo;
        return this.f33846fo.substring(length, C9701fo.m46530vf(str, length, str.length(), ":@"));
    }

    /* JADX INFO: renamed from: t */
    public String m34967t() {
        if (this.f33852w.isEmpty()) {
            return "";
        }
        return this.f33846fo.substring(this.f33846fo.indexOf(58, this.f33851vf.length() + 3) + 1, this.f33846fo.indexOf(64));
    }

    /* JADX INFO: renamed from: vf */
    public static int m34953vf(String str) {
        if ("http".equals(str)) {
            return 80;
        }
        return "https".equals(str) ? 443 : -1;
    }

    /* JADX INFO: renamed from: vf */
    public static void m34961vf(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append(DXTemplateNamePathUtil.DIR);
            sb.append(list.get(i));
        }
    }

    /* JADX INFO: renamed from: dt */
    public List<String> m34964dt() {
        int iIndexOf = this.f33846fo.indexOf(47, this.f33851vf.length() + 3);
        String str = this.f33846fo;
        int iM46530vf = C9701fo.m46530vf(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iM46530vf) {
            int i = iIndexOf + 1;
            int iM46529vf = C9701fo.m46529vf(this.f33846fo, i, iM46530vf, DXTemplateNamePathUtil.DIR);
            arrayList.add(this.f33846fo.substring(i, iM46529vf));
            iIndexOf = iM46529vf;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public String m34965i() {
        if (this.f33853y == null) {
            return null;
        }
        int iIndexOf = this.f33846fo.indexOf(63) + 1;
        String str = this.f33846fo;
        return this.f33846fo.substring(iIndexOf, C9701fo.m46529vf(str, iIndexOf, str.length(), '#'));
    }

    /* JADX INFO: renamed from: a */
    public static void m34951a(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append(Typography.amp);
            }
            sb.append(str);
            if (str2 != null) {
                sb.append(C3734a.f5362h);
                sb.append(str2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static List<String> m34950a(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iIndexOf = str.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i);
            if (iIndexOf2 == -1 || iIndexOf2 > iIndexOf) {
                arrayList.add(str.substring(i, iIndexOf));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            }
            i = iIndexOf + 1;
        }
        return arrayList;
    }

    public String query() {
        if (this.f33853y == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        m34951a(sb, this.f33853y);
        return sb.toString();
    }

    /* JADX INFO: renamed from: w */
    public String m34969w() {
        if (this.f33847g == null) {
            return null;
        }
        return this.f33846fo.substring(this.f33846fo.indexOf(35) + 1);
    }

    /* JADX INFO: renamed from: mj */
    public vf m34966mj() {
        vf vfVar = new vf();
        vfVar.f33859vf = this.f33851vf;
        vfVar.f33854a = m34963a();
        vfVar.f33858t = m34967t();
        vfVar.f33855dt = this.f33845a;
        vfVar.f33856i = this.f33850t != m34953vf(this.f33851vf) ? this.f33850t : -1;
        vfVar.f33860w.clear();
        vfVar.f33860w.addAll(m34964dt());
        vfVar.m34983dt(m34965i());
        vfVar.f33861y = m34969w();
        return vfVar;
    }

    /* JADX INFO: renamed from: t */
    public static C7900mj m34952t(String str) {
        vf vfVar = new vf();
        if (vfVar.m34986vf((C7900mj) null, str) == vf.EnumC25983vf.SUCCESS) {
            return vfVar.m34982a();
        }
        return null;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C7900mj) && ((C7900mj) obj).f33846fo.equals(this.f33846fo);
    }

    public int hashCode() {
        return this.f33846fo.hashCode();
    }

    public String toString() {
        return this.f33846fo;
    }

    /* JADX INFO: renamed from: com.byazt.fv.mj$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD})
    public static final class vf {

        /* JADX INFO: renamed from: dt */
        public String f33855dt;

        /* JADX INFO: renamed from: mj */
        public List<String> f33857mj;

        /* JADX INFO: renamed from: vf */
        public String f33859vf;

        /* JADX INFO: renamed from: w */
        public final List<String> f33860w;

        /* JADX INFO: renamed from: y */
        public String f33861y;

        /* JADX INFO: renamed from: a */
        public String f33854a = "";

        /* JADX INFO: renamed from: t */
        public String f33858t = "";

        /* JADX INFO: renamed from: i */
        public int f33856i = -1;

        /* JADX INFO: renamed from: com.byazt.fv.mj$vf$vf, reason: collision with other inner class name */
        public enum EnumC25983vf {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        public vf() {
            ArrayList arrayList = new ArrayList();
            this.f33860w = arrayList;
            arrayList.add("");
        }

        /* JADX INFO: renamed from: vf */
        public vf m34987vf(String str) {
            if (str == null) {
                throw new NullPointerException("scheme == null");
            }
            if ("http".equalsIgnoreCase(str)) {
                this.f33859vf = "http";
            } else if ("https".equalsIgnoreCase(str)) {
                this.f33859vf = "https";
            } else {
                throw new IllegalArgumentException("unexpected scheme: " + str);
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m34981a(String str) {
            if (str == null) {
                throw new NullPointerException("host == null");
            }
            String strM34972i = m34972i(str, 0, str.length());
            if (strM34972i == null) {
                throw new IllegalArgumentException("unexpected host: " + str);
            }
            this.f33855dt = strM34972i;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public int m34985vf() {
            int i = this.f33856i;
            return i != -1 ? i : C7900mj.m34953vf(this.f33859vf);
        }

        /* JADX INFO: renamed from: t */
        public vf m34984t(String str) {
            if (str == null) {
                throw new NullPointerException("encodedPathSegments == null");
            }
            return m34976vf(str, true);
        }

        /* JADX INFO: renamed from: vf */
        private vf m34976vf(String str, boolean z) {
            int i = 0;
            do {
                int iM46530vf = C9701fo.m46530vf(str, i, str.length(), "/\\");
                m34978vf(str, i, iM46530vf, iM46530vf < str.length(), z);
                i = iM46530vf + 1;
            } while (i <= str.length());
            return this;
        }

        public vf query(String str) {
            this.f33857mj = str != null ? C7900mj.m34950a(C7900mj.m34956vf(str, " \"'<>#", false, false, true, true)) : null;
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m34983dt(String str) {
            this.f33857mj = str != null ? C7900mj.m34950a(C7900mj.m34956vf(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m34988vf(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("encodedName == null");
            }
            if (this.f33857mj == null) {
                this.f33857mj = new ArrayList();
            }
            this.f33857mj.add(C7900mj.m34956vf(str, " \"'<>#&=", true, false, true, true));
            this.f33857mj.add(str2 != null ? C7900mj.m34956vf(str2, " \"'<>#&=", true, false, true, true) : null);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C7900mj m34982a() {
            if (this.f33859vf == null) {
                throw new IllegalStateException("scheme == null");
            }
            if (this.f33855dt == null) {
                throw new IllegalStateException("host == null");
            }
            return new C7900mj(this);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f33859vf);
            sb.append("://");
            if (!this.f33854a.isEmpty() || !this.f33858t.isEmpty()) {
                sb.append(this.f33854a);
                if (!this.f33858t.isEmpty()) {
                    sb.append(':');
                    sb.append(this.f33858t);
                }
                sb.append(DinamicTokenizer.TokenDLR);
            }
            if (this.f33855dt.indexOf(58) != -1) {
                sb.append('[');
                sb.append(this.f33855dt);
                sb.append(']');
            } else {
                sb.append(this.f33855dt);
            }
            int iM34985vf = m34985vf();
            if (iM34985vf != C7900mj.m34953vf(this.f33859vf)) {
                sb.append(':');
                sb.append(iM34985vf);
            }
            C7900mj.m34961vf(sb, this.f33860w);
            if (this.f33857mj != null) {
                sb.append('?');
                C7900mj.m34951a(sb, this.f33857mj);
            }
            if (this.f33861y != null) {
                sb.append('#');
                sb.append(this.f33861y);
            }
            return sb.toString();
        }

        /* JADX INFO: renamed from: vf */
        public EnumC25983vf m34986vf(C7900mj c7900mj, String str) {
            int iM46530vf;
            int i;
            int iM46528vf = C9701fo.m46528vf(str, 0, str.length());
            int iM46524a = C9701fo.m46524a(str, iM46528vf, str.length());
            if (m34970a(str, iM46528vf, iM46524a) != -1) {
                if (str.regionMatches(true, iM46528vf, "https:", 0, 6)) {
                    this.f33859vf = "https";
                    iM46528vf += 6;
                } else if (str.regionMatches(true, iM46528vf, "http:", 0, 5)) {
                    this.f33859vf = "http";
                    iM46528vf += 5;
                } else {
                    return EnumC25983vf.UNSUPPORTED_SCHEME;
                }
            } else if (c7900mj != null) {
                this.f33859vf = c7900mj.f33851vf;
            } else {
                return EnumC25983vf.MISSING_SCHEME;
            }
            int iM34974t = m34974t(str, iM46528vf, iM46524a);
            char c = '?';
            char c2 = '#';
            if (iM34974t >= 2 || c7900mj == null || !c7900mj.f33851vf.equals(this.f33859vf)) {
                boolean z = false;
                boolean z2 = false;
                int i2 = iM46528vf + iM34974t;
                while (true) {
                    iM46530vf = C9701fo.m46530vf(str, i2, iM46524a, "@/\\?#");
                    byte bCharAt = iM46530vf != iM46524a ? str.charAt(iM46530vf) : (byte) -1;
                    if (bCharAt == -1 || bCharAt == c2 || bCharAt == 47 || bCharAt == 92 || bCharAt == c) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (!z) {
                            int iM46529vf = C9701fo.m46529vf(str, i2, iM46530vf, ':');
                            i = iM46530vf;
                            String strM34954vf = C7900mj.m34954vf(str, i2, iM46529vf, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                strM34954vf = this.f33854a + "%40" + strM34954vf;
                            }
                            this.f33854a = strM34954vf;
                            if (iM46529vf != i) {
                                this.f33858t = C7900mj.m34954vf(str, iM46529vf + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            }
                            z2 = true;
                        } else {
                            i = iM46530vf;
                            this.f33858t += "%40" + C7900mj.m34954vf(str, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        }
                        i2 = i + 1;
                        c = '?';
                        c2 = '#';
                    }
                }
                int iM34971dt = m34971dt(str, i2, iM46530vf);
                int i3 = iM34971dt + 1;
                if (i3 < iM46530vf) {
                    this.f33855dt = m34972i(str, i2, iM34971dt);
                    int iM34979w = m34979w(str, i3, iM46530vf);
                    this.f33856i = iM34979w;
                    if (iM34979w == -1) {
                        return EnumC25983vf.INVALID_PORT;
                    }
                } else {
                    this.f33855dt = m34972i(str, i2, iM34971dt);
                    this.f33856i = C7900mj.m34953vf(this.f33859vf);
                }
                if (this.f33855dt == null) {
                    return EnumC25983vf.INVALID_HOST;
                }
                iM46528vf = iM46530vf;
            } else {
                this.f33854a = c7900mj.m34963a();
                this.f33858t = c7900mj.m34967t();
                this.f33855dt = c7900mj.f33845a;
                this.f33856i = c7900mj.f33850t;
                this.f33860w.clear();
                this.f33860w.addAll(c7900mj.m34964dt());
                if (iM46528vf == iM46524a || str.charAt(iM46528vf) == '#') {
                    m34983dt(c7900mj.m34965i());
                }
            }
            int iM46530vf2 = C9701fo.m46530vf(str, iM46528vf, iM46524a, "?#");
            m34977vf(str, iM46528vf, iM46530vf2);
            if (iM46530vf2 < iM46524a && str.charAt(iM46530vf2) == '?') {
                int iM46529vf2 = C9701fo.m46529vf(str, iM46530vf2, iM46524a, '#');
                this.f33857mj = C7900mj.m34950a(C7900mj.m34954vf(str, iM46530vf2 + 1, iM46529vf2, " \"'<>#", true, false, true, true, null));
                iM46530vf2 = iM46529vf2;
            }
            if (iM46530vf2 < iM46524a && str.charAt(iM46530vf2) == '#') {
                this.f33861y = C7900mj.m34954vf(str, 1 + iM46530vf2, iM46524a, "", true, false, false, false, null);
            }
            return EnumC25983vf.SUCCESS;
        }

        /* JADX INFO: renamed from: vf */
        private void m34977vf(String str, int i, int i2) {
            if (i == i2) {
                return;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.f33860w.clear();
                this.f33860w.add("");
                i++;
            } else {
                List<String> list = this.f33860w;
                list.set(list.size() - 1, "");
            }
            while (true) {
                int i3 = i;
                if (i3 >= i2) {
                    return;
                }
                i = C9701fo.m46530vf(str, i3, i2, "/\\");
                boolean z = i < i2;
                m34978vf(str, i3, i, z, true);
                if (z) {
                    i++;
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        private void m34978vf(String str, int i, int i2, boolean z, boolean z2) {
            String strM34954vf = C7900mj.m34954vf(str, i, i2, " \"<>^`{}|/\\?#", z2, false, false, true, null);
            if (m34973i(strM34954vf)) {
                return;
            }
            if (m34980w(strM34954vf)) {
                m34975t();
                return;
            }
            if (this.f33860w.get(r11.size() - 1).isEmpty()) {
                this.f33860w.set(r11.size() - 1, strM34954vf);
            } else {
                this.f33860w.add(strM34954vf);
            }
            if (z) {
                this.f33860w.add("");
            }
        }

        /* JADX INFO: renamed from: i */
        private boolean m34973i(String str) {
            return ".".equals(str) || "%2e".equalsIgnoreCase(str);
        }

        /* JADX INFO: renamed from: w */
        private boolean m34980w(String str) {
            return "..".equals(str) || "%2e.".equalsIgnoreCase(str) || ".%2e".equalsIgnoreCase(str) || "%2e%2e".equalsIgnoreCase(str);
        }

        /* JADX INFO: renamed from: t */
        private void m34975t() {
            if (this.f33860w.remove(r0.size() - 1).isEmpty() && !this.f33860w.isEmpty()) {
                this.f33860w.set(r0.size() - 1, "");
            } else {
                this.f33860w.add("");
            }
        }

        /* JADX INFO: renamed from: a */
        private static int m34970a(String str, int i, int i2) {
            if (i2 - i < 2) {
                return -1;
            }
            char cCharAt = str.charAt(i);
            if ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z')) {
                while (true) {
                    i++;
                    if (i >= i2) {
                        break;
                    }
                    char cCharAt2 = str.charAt(i);
                    if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            if (cCharAt2 < '0' || cCharAt2 > '9') {
                                if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                    if (cCharAt2 == ':') {
                                        return i;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: t */
        private static int m34974t(String str, int i, int i2) {
            int i3 = 0;
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '\\' && cCharAt != '/') {
                    break;
                }
                i3++;
                i++;
            }
            return i3;
        }

        /* JADX INFO: renamed from: dt */
        private static int m34971dt(String str, int i, int i2) {
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt == ':') {
                    return i;
                }
                if (cCharAt == '[') {
                    do {
                        i++;
                        if (i < i2) {
                        }
                    } while (str.charAt(i) != ']');
                }
                i++;
            }
            return i2;
        }

        /* JADX INFO: renamed from: i */
        private static String m34972i(String str, int i, int i2) {
            return C9701fo.m46531vf(C7900mj.m34955vf(str, i, i2, false));
        }

        /* JADX INFO: renamed from: w */
        private static int m34979w(String str, int i, int i2) {
            int i3;
            try {
                i3 = Integer.parseInt(C7900mj.m34954vf(str, i, i2, "", false, false, false, true, null));
            } catch (NumberFormatException unused) {
            }
            if (i3 <= 0 || i3 > 65535) {
                return -1;
            }
            return i3;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m34957vf(String str, boolean z) {
        return m34955vf(str, 0, str.length(), z);
    }

    /* JADX INFO: renamed from: vf */
    private List<String> m34958vf(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? m34957vf(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: vf */
    public static String m34955vf(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                C9706vf c9706vf = new C9706vf();
                c9706vf.m46552vf(str, i, i3);
                m34960vf(c9706vf, str, i3, i2, z);
                return c9706vf.m46548t();
            }
        }
        return str.substring(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m34960vf(C9706vf c9706vf, String str, int i, int i2, boolean z) {
        int i3;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (iCodePointAt == 37 && (i3 = i + 2) < i2) {
                int iM46527vf = C9701fo.m46527vf(str.charAt(i + 1));
                int iM46527vf2 = C9701fo.m46527vf(str.charAt(i3));
                if (iM46527vf != -1 && iM46527vf2 != -1) {
                    c9706vf.m46541a((iM46527vf << 4) + iM46527vf2);
                    i = i3;
                }
            } else if (iCodePointAt == 43 && z) {
                c9706vf.m46541a(32);
            } else {
                c9706vf.m46550vf(iCodePointAt);
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m34962vf(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && C9701fo.m46527vf(str.charAt(i + 1)) != -1 && C9701fo.m46527vf(str.charAt(i3)) != -1;
    }

    /* JADX INFO: renamed from: vf */
    public static String m34954vf(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt != 127 && (iCodePointAt < 128 || !z4)) {
                if (str2.indexOf(iCodePointAt) == -1 && ((iCodePointAt != 37 || (z && (!z2 || m34962vf(str, iCharCount, i2)))) && (iCodePointAt != 43 || !z3))) {
                    iCharCount += Character.charCount(iCodePointAt);
                } else {
                    C9706vf c9706vf = new C9706vf();
                    c9706vf.m46552vf(str, i, iCharCount);
                    m34959vf(c9706vf, str, iCharCount, i2, str2, z, z2, z3, z4, charset);
                    return c9706vf.m46548t();
                }
            } else {
                C9706vf c9706vf2 = new C9706vf();
                c9706vf2.m46552vf(str, i, iCharCount);
                m34959vf(c9706vf2, str, iCharCount, i2, str2, z, z2, z3, z4, charset);
                return c9706vf2.m46548t();
            }
        }
        return str.substring(i, i2);
    }

    /* JADX INFO: renamed from: vf */
    public static void m34959vf(C9706vf c9706vf, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        C9706vf c9706vf2 = null;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 43 && z3) {
                    c9706vf.m46551vf(z ? "+" : "%2B");
                } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z4) || str2.indexOf(iCodePointAt) != -1 || (iCodePointAt == 37 && (!z || (z2 && !m34962vf(str, i, i2)))))) {
                    if (c9706vf2 == null) {
                        c9706vf2 = new C9706vf();
                    }
                    if (charset == null || charset.equals(C9701fo.f43590vf)) {
                        c9706vf2.m46550vf(iCodePointAt);
                    } else {
                        c9706vf2.m46553vf(str, i, Character.charCount(iCodePointAt) + i, charset);
                    }
                    while (!c9706vf2.m46556vf()) {
                        byte bM46540a = c9706vf2.m46540a();
                        c9706vf.m46541a(37);
                        char[] cArr = f33844dt;
                        c9706vf.m46541a((int) cArr[((bM46540a & 255) >> 4) & 15]);
                        c9706vf.m46541a((int) cArr[bM46540a & 15]);
                    }
                } else {
                    c9706vf.m46550vf(iCodePointAt);
                }
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m34956vf(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return m34954vf(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }
}
