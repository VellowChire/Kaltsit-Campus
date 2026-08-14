package com.byazt.p430ib;

import com.alipay.sdk.p048m.p075n.C3734a;
import com.byazt.p492kw.C8746t;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.text.Typography;

/* JADX INFO: renamed from: com.byazt.ib.tn */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 86})
public final class C8260tn {

    /* JADX INFO: renamed from: dt */
    public static final char[] f36210dt = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a */
    public final String f36211a;

    /* JADX INFO: renamed from: fo */
    public final String f36212fo;

    /* JADX INFO: renamed from: g */
    public final String f36213g;

    /* JADX INFO: renamed from: i */
    public final String f36214i;

    /* JADX INFO: renamed from: mj */
    public final List<String> f36215mj;

    /* JADX INFO: renamed from: t */
    public final int f36216t;

    /* JADX INFO: renamed from: vf */
    public final String f36217vf;

    /* JADX INFO: renamed from: w */
    public final String f36218w;

    /* JADX INFO: renamed from: y */
    public final List<String> f36219y;

    public C8260tn(vf vfVar) {
        this.f36217vf = vfVar.f36225vf;
        this.f36214i = m37600vf(vfVar.f36220a, false);
        this.f36218w = m37600vf(vfVar.f36224t, false);
        this.f36211a = vfVar.f36221dt;
        this.f36216t = vfVar.m37638vf();
        this.f36215mj = m37601vf(vfVar.f36226w, false);
        List<String> list = vfVar.f36223mj;
        this.f36219y = list != null ? m37601vf(list, true) : null;
        String str = vfVar.f36227y;
        this.f36213g = str != null ? m37600vf(str, false) : null;
        this.f36212fo = vfVar.toString();
    }

    /* JADX INFO: renamed from: vf */
    public URL m37618vf() {
        try {
            return new URL(this.f36212fo);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public URI m37606a() {
        String string = m37611h().m37632a().toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                return URI.create(string.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public String m37617t() {
        return this.f36217vf;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m37608dt() {
        return "https".equals(this.f36217vf);
    }

    /* JADX INFO: renamed from: i */
    public String m37612i() {
        if (this.f36214i.isEmpty()) {
            return "";
        }
        int length = this.f36217vf.length() + 3;
        String str = this.f36212fo;
        return this.f36212fo.substring(length, C9649t.m46145vf(str, length, str.length(), ":@"));
    }

    /* JADX INFO: renamed from: w */
    public String m37619w() {
        if (this.f36218w.isEmpty()) {
            return "";
        }
        return this.f36212fo.substring(this.f36212fo.indexOf(58, this.f36217vf.length() + 3) + 1, this.f36212fo.indexOf(64));
    }

    /* JADX INFO: renamed from: mj */
    public String m37615mj() {
        return this.f36211a;
    }

    /* JADX INFO: renamed from: y */
    public int m37620y() {
        return this.f36216t;
    }

    /* JADX INFO: renamed from: vf */
    public static int m37595vf(String str) {
        if ("http".equals(str)) {
            return 80;
        }
        return "https".equals(str) ? 443 : -1;
    }

    /* JADX INFO: renamed from: g */
    public String m37610g() {
        int iIndexOf = this.f36212fo.indexOf(47, this.f36217vf.length() + 3);
        String str = this.f36212fo;
        return this.f36212fo.substring(iIndexOf, C9649t.m46145vf(str, iIndexOf, str.length(), "?#"));
    }

    /* JADX INFO: renamed from: vf */
    public static void m37604vf(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append(DXTemplateNamePathUtil.DIR);
            sb.append(list.get(i));
        }
    }

    /* JADX INFO: renamed from: fo */
    public List<String> m37609fo() {
        int iIndexOf = this.f36212fo.indexOf(47, this.f36217vf.length() + 3);
        String str = this.f36212fo;
        int iM46145vf = C9649t.m46145vf(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iM46145vf) {
            int i = iIndexOf + 1;
            int iM46144vf = C9649t.m46144vf(this.f36212fo, i, iM46145vf, DXTemplateNamePathUtil.DIR);
            arrayList.add(this.f36212fo.substring(i, iM46144vf));
            iIndexOf = iM46144vf;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: z */
    public String m37621z() {
        if (this.f36219y == null) {
            return null;
        }
        int iIndexOf = this.f36212fo.indexOf(63) + 1;
        String str = this.f36212fo;
        return this.f36212fo.substring(iIndexOf, C9649t.m46144vf(str, iIndexOf, str.length(), '#'));
    }

    /* JADX INFO: renamed from: a */
    public static void m37593a(StringBuilder sb, List<String> list) {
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
    public static List<String> m37592a(String str) {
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
        if (this.f36219y == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        m37593a(sb, this.f36219y);
        return sb.toString();
    }

    /* JADX INFO: renamed from: l */
    public String m37614l() {
        if (this.f36213g == null) {
            return null;
        }
        return this.f36212fo.substring(this.f36212fo.indexOf(35) + 1);
    }

    /* JADX INFO: renamed from: ju */
    public String m37613ju() {
        return m37607dt("/...").m37633a("").m37636t("").m37637t().toString();
    }

    /* JADX INFO: renamed from: t */
    public C8260tn m37616t(String str) {
        vf vfVarM37607dt = m37607dt(str);
        if (vfVarM37607dt != null) {
            return vfVarM37607dt.m37637t();
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public vf m37611h() {
        vf vfVar = new vf();
        vfVar.f36225vf = this.f36217vf;
        vfVar.f36220a = m37612i();
        vfVar.f36224t = m37619w();
        vfVar.f36221dt = this.f36211a;
        vfVar.f36222i = this.f36216t != m37595vf(this.f36217vf) ? this.f36216t : -1;
        vfVar.f36226w.clear();
        vfVar.f36226w.addAll(m37609fo());
        vfVar.m37635i(m37621z());
        vfVar.f36227y = m37614l();
        return vfVar;
    }

    /* JADX INFO: renamed from: dt */
    public vf m37607dt(String str) {
        vf vfVar = new vf();
        if (vfVar.m37639vf(this, str) == vf.EnumC25992vf.SUCCESS) {
            return vfVar;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static C8260tn m37594i(String str) {
        vf vfVar = new vf();
        if (vfVar.m37639vf(null, str) == vf.EnumC25992vf.SUCCESS) {
            return vfVar.m37637t();
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static C8260tn m37596vf(URL url) {
        return m37594i(url.toString());
    }

    public boolean equals(Object obj) {
        return (obj instanceof C8260tn) && ((C8260tn) obj).f36212fo.equals(this.f36212fo);
    }

    public int hashCode() {
        return this.f36212fo.hashCode();
    }

    public String toString() {
        return this.f36212fo;
    }

    /* JADX INFO: renamed from: com.byazt.ib.tn$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 1780})
    public static final class vf {

        /* JADX INFO: renamed from: dt */
        public String f36221dt;

        /* JADX INFO: renamed from: mj */
        public List<String> f36223mj;

        /* JADX INFO: renamed from: vf */
        public String f36225vf;

        /* JADX INFO: renamed from: w */
        public final List<String> f36226w;

        /* JADX INFO: renamed from: y */
        public String f36227y;

        /* JADX INFO: renamed from: a */
        public String f36220a = "";

        /* JADX INFO: renamed from: t */
        public String f36224t = "";

        /* JADX INFO: renamed from: i */
        public int f36222i = -1;

        /* JADX INFO: renamed from: com.byazt.ib.tn$vf$vf, reason: collision with other inner class name */
        public enum EnumC25992vf {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        public vf() {
            ArrayList arrayList = new ArrayList();
            this.f36226w = arrayList;
            arrayList.add("");
        }

        /* JADX INFO: renamed from: vf */
        public vf m37641vf(String str) {
            if (str == null) {
                throw new NullPointerException("scheme == null");
            }
            if ("http".equalsIgnoreCase(str)) {
                this.f36225vf = "http";
            } else if ("https".equalsIgnoreCase(str)) {
                this.f36225vf = "https";
            } else {
                throw new IllegalArgumentException("unexpected scheme: " + str);
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m37633a(String str) {
            if (str == null) {
                throw new NullPointerException("username == null");
            }
            this.f36220a = C8260tn.m37599vf(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m37636t(String str) {
            if (str == null) {
                throw new NullPointerException("password == null");
            }
            this.f36224t = C8260tn.m37599vf(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m37634dt(String str) {
            if (str == null) {
                throw new NullPointerException("host == null");
            }
            String strM37625i = m37625i(str, 0, str.length());
            if (strM37625i == null) {
                throw new IllegalArgumentException("unexpected host: " + str);
            }
            this.f36221dt = strM37625i;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37640vf(int i) {
            if (i <= 0 || i > 65535) {
                throw new IllegalArgumentException("unexpected port: " + i);
            }
            this.f36222i = i;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public int m37638vf() {
            int i = this.f36222i;
            return i != -1 ? i : C8260tn.m37595vf(this.f36225vf);
        }

        public vf query(String str) {
            this.f36223mj = str != null ? C8260tn.m37592a(C8260tn.m37599vf(str, " \"'<>#", false, false, true, true)) : null;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public vf m37635i(String str) {
            this.f36223mj = str != null ? C8260tn.m37592a(C8260tn.m37599vf(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m37632a() {
            int size = this.f36226w.size();
            for (int i = 0; i < size; i++) {
                this.f36226w.set(i, C8260tn.m37599vf(this.f36226w.get(i), "[]", true, true, false, true));
            }
            List<String> list = this.f36223mj;
            if (list != null) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    String str = this.f36223mj.get(i2);
                    if (str != null) {
                        this.f36223mj.set(i2, C8260tn.m37599vf(str, "\\^`{|}", true, true, true, true));
                    }
                }
            }
            String str2 = this.f36227y;
            if (str2 != null) {
                this.f36227y = C8260tn.m37599vf(str2, " \"#<>\\^`{|}", true, true, false, false);
            }
            return this;
        }

        /* JADX INFO: renamed from: t */
        public C8260tn m37637t() {
            if (this.f36225vf == null) {
                throw new IllegalStateException("scheme == null");
            }
            if (this.f36221dt == null) {
                throw new IllegalStateException("host == null");
            }
            return new C8260tn(this);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f36225vf);
            sb.append("://");
            if (!this.f36220a.isEmpty() || !this.f36224t.isEmpty()) {
                sb.append(this.f36220a);
                if (!this.f36224t.isEmpty()) {
                    sb.append(':');
                    sb.append(this.f36224t);
                }
                sb.append(DinamicTokenizer.TokenDLR);
            }
            if (this.f36221dt.indexOf(58) != -1) {
                sb.append('[');
                sb.append(this.f36221dt);
                sb.append(']');
            } else {
                sb.append(this.f36221dt);
            }
            int iM37638vf = m37638vf();
            if (iM37638vf != C8260tn.m37595vf(this.f36225vf)) {
                sb.append(':');
                sb.append(iM37638vf);
            }
            C8260tn.m37604vf(sb, this.f36226w);
            if (this.f36223mj != null) {
                sb.append('?');
                C8260tn.m37593a(sb, this.f36223mj);
            }
            if (this.f36227y != null) {
                sb.append('#');
                sb.append(this.f36227y);
            }
            return sb.toString();
        }

        /* JADX INFO: renamed from: vf */
        public EnumC25992vf m37639vf(C8260tn c8260tn, String str) {
            int iM46145vf;
            int i;
            int iM46143vf = C9649t.m46143vf(str, 0, str.length());
            int iM46135a = C9649t.m46135a(str, iM46143vf, str.length());
            if (m37622a(str, iM46143vf, iM46135a) != -1) {
                if (str.regionMatches(true, iM46143vf, "https:", 0, 6)) {
                    this.f36225vf = "https";
                    iM46143vf += 6;
                } else if (str.regionMatches(true, iM46143vf, "http:", 0, 5)) {
                    this.f36225vf = "http";
                    iM46143vf += 5;
                } else {
                    return EnumC25992vf.UNSUPPORTED_SCHEME;
                }
            } else if (c8260tn != null) {
                this.f36225vf = c8260tn.f36217vf;
            } else {
                return EnumC25992vf.MISSING_SCHEME;
            }
            int iM37627t = m37627t(str, iM46143vf, iM46135a);
            char c = '?';
            char c2 = '#';
            if (iM37627t >= 2 || c8260tn == null || !c8260tn.f36217vf.equals(this.f36225vf)) {
                boolean z = false;
                boolean z2 = false;
                int i2 = iM46143vf + iM37627t;
                while (true) {
                    iM46145vf = C9649t.m46145vf(str, i2, iM46135a, "@/\\?#");
                    byte bCharAt = iM46145vf != iM46135a ? str.charAt(iM46145vf) : (byte) -1;
                    if (bCharAt == -1 || bCharAt == c2 || bCharAt == 47 || bCharAt == 92 || bCharAt == c) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (!z) {
                            int iM46144vf = C9649t.m46144vf(str, i2, iM46145vf, ':');
                            i = iM46145vf;
                            String strM37597vf = C8260tn.m37597vf(str, i2, iM46144vf, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                strM37597vf = this.f36220a + "%40" + strM37597vf;
                            }
                            this.f36220a = strM37597vf;
                            if (iM46144vf != i) {
                                this.f36224t = C8260tn.m37597vf(str, iM46144vf + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            }
                            z2 = true;
                        } else {
                            i = iM46145vf;
                            this.f36224t += "%40" + C8260tn.m37597vf(str, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        }
                        i2 = i + 1;
                        c = '?';
                        c2 = '#';
                    }
                }
                int iM37623dt = m37623dt(str, i2, iM46145vf);
                int i3 = iM37623dt + 1;
                if (i3 < iM46145vf) {
                    this.f36221dt = m37625i(str, i2, iM37623dt);
                    int iM37630w = m37630w(str, i3, iM46145vf);
                    this.f36222i = iM37630w;
                    if (iM37630w == -1) {
                        return EnumC25992vf.INVALID_PORT;
                    }
                } else {
                    this.f36221dt = m37625i(str, i2, iM37623dt);
                    this.f36222i = C8260tn.m37595vf(this.f36225vf);
                }
                if (this.f36221dt == null) {
                    return EnumC25992vf.INVALID_HOST;
                }
                iM46143vf = iM46145vf;
            } else {
                this.f36220a = c8260tn.m37612i();
                this.f36224t = c8260tn.m37619w();
                this.f36221dt = c8260tn.f36211a;
                this.f36222i = c8260tn.f36216t;
                this.f36226w.clear();
                this.f36226w.addAll(c8260tn.m37609fo());
                if (iM46143vf == iM46135a || str.charAt(iM46143vf) == '#') {
                    m37635i(c8260tn.m37621z());
                }
            }
            int iM46145vf2 = C9649t.m46145vf(str, iM46143vf, iM46135a, "?#");
            m37628vf(str, iM46143vf, iM46145vf2);
            if (iM46145vf2 < iM46135a && str.charAt(iM46145vf2) == '?') {
                int iM46144vf2 = C9649t.m46144vf(str, iM46145vf2, iM46135a, '#');
                this.f36223mj = C8260tn.m37592a(C8260tn.m37597vf(str, iM46145vf2 + 1, iM46144vf2, " \"'<>#", true, false, true, true, null));
                iM46145vf2 = iM46144vf2;
            }
            if (iM46145vf2 < iM46135a && str.charAt(iM46145vf2) == '#') {
                this.f36227y = C8260tn.m37597vf(str, 1 + iM46145vf2, iM46135a, "", true, false, false, false, null);
            }
            return EnumC25992vf.SUCCESS;
        }

        /* JADX INFO: renamed from: vf */
        private void m37628vf(String str, int i, int i2) {
            if (i == i2) {
                return;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.f36226w.clear();
                this.f36226w.add("");
                i++;
            } else {
                List<String> list = this.f36226w;
                list.set(list.size() - 1, "");
            }
            while (true) {
                int i3 = i;
                if (i3 >= i2) {
                    return;
                }
                i = C9649t.m46145vf(str, i3, i2, "/\\");
                boolean z = i < i2;
                m37629vf(str, i3, i, z, true);
                if (z) {
                    i++;
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        private void m37629vf(String str, int i, int i2, boolean z, boolean z2) {
            String strM37597vf = C8260tn.m37597vf(str, i, i2, " \"<>^`{}|/\\?#", z2, false, false, true, null);
            if (m37631w(strM37597vf)) {
                return;
            }
            if (m37626mj(strM37597vf)) {
                m37624dt();
                return;
            }
            if (this.f36226w.get(r11.size() - 1).isEmpty()) {
                this.f36226w.set(r11.size() - 1, strM37597vf);
            } else {
                this.f36226w.add(strM37597vf);
            }
            if (z) {
                this.f36226w.add("");
            }
        }

        /* JADX INFO: renamed from: w */
        private boolean m37631w(String str) {
            return ".".equals(str) || "%2e".equalsIgnoreCase(str);
        }

        /* JADX INFO: renamed from: mj */
        private boolean m37626mj(String str) {
            return "..".equals(str) || "%2e. ".equalsIgnoreCase(str) || ".%2e".equalsIgnoreCase(str) || "%2e%2e".equalsIgnoreCase(str);
        }

        /* JADX INFO: renamed from: dt */
        private void m37624dt() {
            if (this.f36226w.remove(r0.size() - 1).isEmpty() && !this.f36226w.isEmpty()) {
                this.f36226w.set(r0.size() - 1, "");
            } else {
                this.f36226w.add("");
            }
        }

        /* JADX INFO: renamed from: a */
        private static int m37622a(String str, int i, int i2) {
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
        private static int m37627t(String str, int i, int i2) {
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
        private static int m37623dt(String str, int i, int i2) {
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
        private static String m37625i(String str, int i, int i2) {
            return C9649t.m46149vf(C8260tn.m37598vf(str, i, i2, false));
        }

        /* JADX INFO: renamed from: w */
        private static int m37630w(String str, int i, int i2) {
            int i3;
            try {
                i3 = Integer.parseInt(C8260tn.m37597vf(str, i, i2, "", false, false, false, true, null));
            } catch (NumberFormatException unused) {
            }
            if (i3 <= 0 || i3 > 65535) {
                return -1;
            }
            return i3;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m37600vf(String str, boolean z) {
        return m37598vf(str, 0, str.length(), z);
    }

    /* JADX INFO: renamed from: vf */
    private List<String> m37601vf(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? m37600vf(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: vf */
    public static String m37598vf(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                C8746t c8746t = new C8746t();
                c8746t.m40628vf(str, i, i3);
                m37603vf(c8746t, str, i3, i2, z);
                return c8746t.m40617lg();
            }
        }
        return str.substring(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m37603vf(C8746t c8746t, String str, int i, int i2, boolean z) {
        int i3;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (iCodePointAt == 37 && (i3 = i + 2) < i2) {
                int iM46142vf = C9649t.m46142vf(str.charAt(i + 1));
                int iM46142vf2 = C9649t.m46142vf(str.charAt(i3));
                if (iM46142vf != -1 && iM46142vf2 != -1) {
                    c8746t.mo40534g((iM46142vf << 4) + iM46142vf2);
                    i = i3;
                }
            } else if (iCodePointAt == 43 && z) {
                c8746t.mo40534g(32);
            } else {
                c8746t.m40624vf(iCodePointAt);
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m37605vf(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && C9649t.m46142vf(str.charAt(i + 1)) != -1 && C9649t.m46142vf(str.charAt(i3)) != -1;
    }

    /* JADX INFO: renamed from: vf */
    public static String m37597vf(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt != 127 && (iCodePointAt < 128 || !z4)) {
                if (str2.indexOf(iCodePointAt) == -1 && ((iCodePointAt != 37 || (z && (!z2 || m37605vf(str, iCharCount, i2)))) && (iCodePointAt != 43 || !z3))) {
                    iCharCount += Character.charCount(iCodePointAt);
                } else {
                    C8746t c8746t = new C8746t();
                    c8746t.m40628vf(str, i, iCharCount);
                    m37602vf(c8746t, str, iCharCount, i2, str2, z, z2, z3, z4, charset);
                    return c8746t.m40617lg();
                }
            } else {
                C8746t c8746t2 = new C8746t();
                c8746t2.m40628vf(str, i, iCharCount);
                m37602vf(c8746t2, str, iCharCount, i2, str2, z, z2, z3, z4, charset);
                return c8746t2.m40617lg();
            }
        }
        return str.substring(i, i2);
    }

    /* JADX INFO: renamed from: vf */
    public static void m37602vf(C8746t c8746t, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        C8746t c8746t2 = null;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 43 && z3) {
                    c8746t.mo40533a(z ? "+" : "%2B");
                } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z4) || str2.indexOf(iCodePointAt) != -1 || (iCodePointAt == 37 && (!z || (z2 && !m37605vf(str, i, i2)))))) {
                    if (c8746t2 == null) {
                        c8746t2 = new C8746t();
                    }
                    if (charset == null || charset.equals(C9649t.f43294i)) {
                        c8746t2.m40624vf(iCodePointAt);
                    } else {
                        c8746t2.m40629vf(str, i, Character.charCount(iCodePointAt) + i, charset);
                    }
                    while (!c8746t2.mo40554i()) {
                        byte bMo40569y = c8746t2.mo40569y();
                        c8746t.mo40534g(37);
                        char[] cArr = f36210dt;
                        c8746t.mo40534g((int) cArr[((bMo40569y & 255) >> 4) & 15]);
                        c8746t.mo40534g((int) cArr[bMo40569y & 15]);
                    }
                } else {
                    c8746t.m40624vf(iCodePointAt);
                }
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m37599vf(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return m37597vf(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }
}
