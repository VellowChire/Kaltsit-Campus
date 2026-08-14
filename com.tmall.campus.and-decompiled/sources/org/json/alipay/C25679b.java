package org.json.alipay;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.text.Typography;

/* JADX INFO: renamed from: org.json.alipay.b */
/* JADX INFO: loaded from: classes8.dex */
public class C25679b {

    /* JADX INFO: renamed from: a */
    public static final Object f78535a = new a(0);

    /* JADX INFO: renamed from: b */
    public Map f78536b;

    /* JADX INFO: renamed from: org.json.alipay.b$a */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }

        public final Object clone() {
            return this;
        }

        public final boolean equals(Object obj) {
            return obj == null || obj == this;
        }

        public final String toString() {
            return "null";
        }
    }

    public C25679b() {
        this.f78536b = new HashMap();
    }

    public C25679b(String str) {
        this(new C25680c(str));
    }

    public C25679b(Map map) {
        this.f78536b = map == null ? new HashMap() : map;
    }

    public C25679b(C25680c c25680c) throws JSONException {
        this();
        if (c25680c.m86708c() != '{') {
            throw c25680c.m86705a("A JSONObject text must begin with '{'");
        }
        while (true) {
            char cM86708c = c25680c.m86708c();
            if (cM86708c == 0) {
                throw c25680c.m86705a("A JSONObject text must end with '}'");
            }
            if (cM86708c == '}') {
                return;
            }
            c25680c.m86706a();
            String string = c25680c.m86709d().toString();
            char cM86708c2 = c25680c.m86708c();
            if (cM86708c2 == '=') {
                if (c25680c.m86707b() != '>') {
                    c25680c.m86706a();
                }
            } else if (cM86708c2 != ':') {
                throw c25680c.m86705a("Expected a ':' after a key");
            }
            Object objM86709d = c25680c.m86709d();
            if (string == null) {
                throw new JSONException("Null key.");
            }
            if (objM86709d != null) {
                m86699b(objM86709d);
                this.f78536b.put(string, objM86709d);
            } else {
                this.f78536b.remove(string);
            }
            char cM86708c3 = c25680c.m86708c();
            if (cM86708c3 != ',' && cM86708c3 != ';') {
                if (cM86708c3 != '}') {
                    throw c25680c.m86705a("Expected a ',' or '}'");
                }
                return;
            } else if (c25680c.m86708c() == '}') {
                return;
            } else {
                c25680c.m86706a();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m86698a(Object obj) throws JSONException {
        if (obj == null || obj.equals(null)) {
            return "null";
        }
        if (!(obj instanceof Number)) {
            return ((obj instanceof Boolean) || (obj instanceof C25679b) || (obj instanceof C25678a)) ? obj.toString() : obj instanceof Map ? new C25679b((Map) obj).toString() : obj instanceof Collection ? new C25678a((Collection) obj).toString() : obj.getClass().isArray() ? new C25678a(obj).toString() : m86700c(obj.toString());
        }
        Number number = (Number) obj;
        m86699b(number);
        String string = number.toString();
        if (string.indexOf(46) <= 0 || string.indexOf(101) >= 0 || string.indexOf(69) >= 0) {
            return string;
        }
        while (string.endsWith("0")) {
            string = string.substring(0, string.length() - 1);
        }
        return string.endsWith(".") ? string.substring(0, string.length() - 1) : string;
    }

    /* JADX INFO: renamed from: b */
    public static void m86699b(Object obj) throws JSONException {
        if (obj != null) {
            if (obj instanceof Double) {
                Double d = (Double) obj;
                if (d.isInfinite() || d.isNaN()) {
                    throw new JSONException("JSON does not allow non-finite numbers.");
                }
                return;
            }
            if (obj instanceof Float) {
                Float f = (Float) obj;
                if (f.isInfinite() || f.isNaN()) {
                    throw new JSONException("JSON does not allow non-finite numbers.");
                }
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x0034. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008b  */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m86700c(String str) {
        String str2;
        if (str == null || str.length() == 0) {
            return "\"\"";
        }
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer(length + 4);
        stringBuffer.append(Typography.quote);
        int i = 0;
        char c = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\f') {
                str2 = "\\f";
            } else if (cCharAt != '\r') {
                if (cCharAt == '\"') {
                    stringBuffer.append(DinamicTokenizer.TokenESC);
                    stringBuffer.append(cCharAt);
                } else if (cCharAt != '/') {
                    if (cCharAt != '\\') {
                        switch (cCharAt) {
                            case '\b':
                                str2 = "\\b";
                                break;
                            case '\t':
                                str2 = "\\t";
                                break;
                            case '\n':
                                str2 = "\\n";
                                break;
                            default:
                                if (cCharAt < ' ' || ((cCharAt >= 128 && cCharAt < 160) || (cCharAt >= 8192 && cCharAt < 8448))) {
                                    str2 = "\\u" + ("000" + Integer.toHexString(cCharAt)).substring(r4.length() - 4);
                                }
                                break;
                        }
                    }
                    stringBuffer.append(cCharAt);
                } else {
                    if (c == '<') {
                    }
                    stringBuffer.append(cCharAt);
                }
                i++;
                c = cCharAt;
            } else {
                str2 = "\\r";
            }
            stringBuffer.append(str2);
            i++;
            c = cCharAt;
        }
        stringBuffer.append(Typography.quote);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public final Object m86701a(String str) throws JSONException {
        Object obj = str == null ? null : this.f78536b.get(str);
        if (obj != null) {
            return obj;
        }
        throw new JSONException("JSONObject[" + m86700c(str) + "] not found.");
    }

    /* JADX INFO: renamed from: a */
    public final Iterator m86702a() {
        return this.f78536b.keySet().iterator();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m86703b(String str) {
        return this.f78536b.containsKey(str);
    }

    public String toString() {
        try {
            Iterator itM86702a = m86702a();
            StringBuffer stringBuffer = new StringBuffer("{");
            while (itM86702a.hasNext()) {
                if (stringBuffer.length() > 1) {
                    stringBuffer.append(DinamicTokenizer.TokenCMA);
                }
                Object next = itM86702a.next();
                stringBuffer.append(m86700c(next.toString()));
                stringBuffer.append(':');
                stringBuffer.append(m86698a(this.f78536b.get(next)));
            }
            stringBuffer.append(DinamicTokenizer.TokenRBR);
            return stringBuffer.toString();
        } catch (Exception unused) {
            return null;
        }
    }
}
