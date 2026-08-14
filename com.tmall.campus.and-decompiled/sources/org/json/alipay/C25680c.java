package org.json.alipay;

import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* JADX INFO: renamed from: org.json.alipay.c */
/* JADX INFO: loaded from: classes8.dex */
public final class C25680c {

    /* JADX INFO: renamed from: a */
    public int f78537a;

    /* JADX INFO: renamed from: b */
    public Reader f78538b;

    /* JADX INFO: renamed from: c */
    public char f78539c;

    /* JADX INFO: renamed from: d */
    public boolean f78540d;

    public C25680c(Reader reader) {
        this.f78538b = reader.markSupported() ? reader : new BufferedReader(reader);
        this.f78540d = false;
        this.f78537a = 0;
    }

    public C25680c(String str) {
        this(new StringReader(str));
    }

    /* JADX INFO: renamed from: a */
    private String m86704a(int i) throws JSONException {
        if (i == 0) {
            return "";
        }
        char[] cArr = new char[i];
        int i2 = 0;
        if (this.f78540d) {
            this.f78540d = false;
            cArr[0] = this.f78539c;
            i2 = 1;
        }
        while (i2 < i) {
            try {
                int i3 = this.f78538b.read(cArr, i2, i - i2);
                if (i3 == -1) {
                    break;
                }
                i2 += i3;
            } catch (IOException e) {
                throw new JSONException(e);
            }
        }
        this.f78537a += i2;
        if (i2 < i) {
            throw m86705a("Substring bounds error");
        }
        this.f78539c = cArr[i - 1];
        return new String(cArr);
    }

    /* JADX INFO: renamed from: a */
    public final JSONException m86705a(String str) {
        return new JSONException(str + toString());
    }

    /* JADX INFO: renamed from: a */
    public final void m86706a() {
        int i;
        if (this.f78540d || (i = this.f78537a) <= 0) {
            throw new JSONException("Stepping back two steps is not supported");
        }
        this.f78537a = i - 1;
        this.f78540d = true;
    }

    /* JADX INFO: renamed from: b */
    public final char m86707b() throws JSONException {
        if (this.f78540d) {
            this.f78540d = false;
            char c = this.f78539c;
            if (c != 0) {
                this.f78537a++;
            }
            return c;
        }
        try {
            int i = this.f78538b.read();
            if (i <= 0) {
                this.f78539c = (char) 0;
                return (char) 0;
            }
            this.f78537a++;
            char c2 = (char) i;
            this.f78539c = c2;
            return c2;
        } catch (IOException e) {
            throw new JSONException(e);
        }
    }

    /* JADX INFO: renamed from: c */
    public final char m86708c() {
        char cM86707b;
        char cM86707b2;
        char cM86707b3;
        while (true) {
            cM86707b = m86707b();
            if (cM86707b == '/') {
                char cM86707b4 = m86707b();
                if (cM86707b4 == '*') {
                    while (true) {
                        char cM86707b5 = m86707b();
                        if (cM86707b5 == 0) {
                            throw m86705a("Unclosed comment");
                        }
                        if (cM86707b5 == '*') {
                            if (m86707b() != '/') {
                                m86706a();
                            }
                        }
                    }
                } else {
                    if (cM86707b4 != '/') {
                        m86706a();
                        return DXTemplateNamePathUtil.DIR;
                    }
                    do {
                        cM86707b2 = m86707b();
                        if (cM86707b2 == '\n' || cM86707b2 == '\r') {
                            break;
                        }
                    } while (cM86707b2 != 0);
                }
            } else if (cM86707b == '#') {
                do {
                    cM86707b3 = m86707b();
                    if (cM86707b3 == '\n' || cM86707b3 == '\r') {
                        break;
                    }
                } while (cM86707b3 != 0);
            } else if (cM86707b == 0 || cM86707b > ' ') {
                break;
            }
        }
        return cM86707b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0147, code lost:
    
        throw m86705a("Unterminated string");
     */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m86709d() {
        String strM86704a;
        char cM86708c = m86708c();
        if (cM86708c != '\"') {
            if (cM86708c != '[') {
                if (cM86708c == '{') {
                    m86706a();
                    return new C25679b(this);
                }
                if (cM86708c != '\'') {
                    if (cM86708c != '(') {
                        StringBuffer stringBuffer = new StringBuffer();
                        char cM86707b = cM86708c;
                        while (cM86707b >= ' ' && ",:]}/\\\"[{;=#".indexOf(cM86707b) < 0) {
                            stringBuffer.append(cM86707b);
                            cM86707b = m86707b();
                        }
                        m86706a();
                        String strTrim = stringBuffer.toString().trim();
                        if (strTrim.equals("")) {
                            throw m86705a("Missing value");
                        }
                        if (strTrim.equalsIgnoreCase("true")) {
                            return Boolean.TRUE;
                        }
                        if (strTrim.equalsIgnoreCase("false")) {
                            return Boolean.FALSE;
                        }
                        if (strTrim.equalsIgnoreCase("null")) {
                            return C25679b.f78535a;
                        }
                        if ((cM86708c < '0' || cM86708c > '9') && cM86708c != '.' && cM86708c != '-' && cM86708c != '+') {
                            return strTrim;
                        }
                        if (cM86708c == '0') {
                            try {
                                return (strTrim.length() <= 2 || !(strTrim.charAt(1) == 'x' || strTrim.charAt(1) == 'X')) ? new Integer(Integer.parseInt(strTrim, 8)) : new Integer(Integer.parseInt(strTrim.substring(2), 16));
                            } catch (Exception unused) {
                            }
                        }
                        try {
                            try {
                                try {
                                    return new Integer(strTrim);
                                } catch (Exception unused2) {
                                    return new Double(strTrim);
                                }
                            } catch (Exception unused3) {
                                return new Long(strTrim);
                            }
                        } catch (Exception unused4) {
                            return strTrim;
                        }
                    }
                }
            }
            m86706a();
            return new C25678a(this);
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        while (true) {
            char cM86707b2 = m86707b();
            if (cM86707b2 == 0 || cM86707b2 == '\n' || cM86707b2 == '\r') {
                break;
            }
            if (cM86707b2 == '\\') {
                cM86707b2 = m86707b();
                if (cM86707b2 == 'b') {
                    stringBuffer2.append('\b');
                } else if (cM86707b2 == 'f') {
                    cM86707b2 = '\f';
                } else if (cM86707b2 == 'n') {
                    stringBuffer2.append('\n');
                } else if (cM86707b2 != 'r') {
                    if (cM86707b2 == 'x') {
                        strM86704a = m86704a(2);
                    } else if (cM86707b2 == 't') {
                        cM86707b2 = '\t';
                    } else if (cM86707b2 == 'u') {
                        strM86704a = m86704a(4);
                    }
                    cM86707b2 = (char) Integer.parseInt(strM86704a, 16);
                } else {
                    stringBuffer2.append('\r');
                }
            } else if (cM86707b2 == cM86708c) {
                return stringBuffer2.toString();
            }
            stringBuffer2.append(cM86707b2);
        }
    }

    public final String toString() {
        return " at character " + this.f78537a;
    }
}
