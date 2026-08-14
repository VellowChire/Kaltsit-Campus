package org.json;

import com.alipay.sdk.p048m.p075n.C3734a;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.util.Iterator;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes8.dex */
public class XML {
    public static final Character AMP = Character.valueOf(Typography.amp);
    public static final Character APOS = Character.valueOf(DinamicTokenizer.TokenSQ);
    public static final Character BANG = '!';

    /* JADX INFO: renamed from: EQ */
    public static final Character f78531EQ = Character.valueOf(C3734a.f5362h);

    /* JADX INFO: renamed from: GT */
    public static final Character f78532GT = Character.valueOf(Typography.greater);

    /* JADX INFO: renamed from: LT */
    public static final Character f78533LT = Character.valueOf(Typography.less);
    public static final Character QUEST = '?';
    public static final Character QUOT = Character.valueOf(Typography.quote);
    public static final Character SLASH = Character.valueOf(DXTemplateNamePathUtil.DIR);

    private static Iterable<Integer> codePointIterator(final String str) {
        return new Iterable<Integer>() { // from class: org.json.XML.1
            @Override // java.lang.Iterable
            public Iterator<Integer> iterator() {
                return new Iterator<Integer>() { // from class: org.json.XML.1.1
                    private int length;
                    private int nextIndex = 0;

                    {
                        this.length = str.length();
                    }

                    @Override // java.util.Iterator
                    public boolean hasNext() {
                        return this.nextIndex < this.length;
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // java.util.Iterator
                    public Integer next() {
                        int iCodePointAt = str.codePointAt(this.nextIndex);
                        this.nextIndex += Character.charCount(iCodePointAt);
                        return Integer.valueOf(iCodePointAt);
                    }

                    @Override // java.util.Iterator
                    public void remove() {
                        throw new UnsupportedOperationException();
                    }
                };
            }
        };
    }

    public static String escape(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        Iterator<Integer> it = codePointIterator(str).iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (iIntValue == 34) {
                sb.append("&quot;");
            } else if (iIntValue == 60) {
                sb.append("&lt;");
            } else if (iIntValue == 62) {
                sb.append("&gt;");
            } else if (iIntValue == 38) {
                sb.append("&amp;");
            } else if (iIntValue == 39) {
                sb.append("&apos;");
            } else if (mustEscape(iIntValue)) {
                sb.append("&#x");
                sb.append(Integer.toHexString(iIntValue));
                sb.append(";");
            } else {
                sb.appendCodePoint(iIntValue);
            }
        }
        return sb.toString();
    }

    private static boolean mustEscape(int i) {
        return !(!Character.isISOControl(i) || i == 9 || i == 10 || i == 13) || ((i < 32 || i > 55295) && ((i < 57344 || i > 65533) && (i < 65536 || i > 1114111)));
    }

    public static String unescape(String str) {
        int i;
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        int length2 = 0;
        while (length2 < length) {
            char cCharAt = str.charAt(length2);
            if (cCharAt == '&') {
                int iIndexOf = str.indexOf(59, length2);
                if (iIndexOf > length2) {
                    String strSubstring = str.substring(length2 + 1, iIndexOf);
                    if (strSubstring.charAt(0) == '#') {
                        if (strSubstring.charAt(1) == 'x') {
                            i = Integer.parseInt(strSubstring.substring(2), 16);
                        } else {
                            i = Integer.parseInt(strSubstring.substring(1));
                        }
                        sb.appendCodePoint(i);
                    } else if ("quot".equalsIgnoreCase(strSubstring)) {
                        sb.append(Typography.quote);
                    } else if ("amp".equalsIgnoreCase(strSubstring)) {
                        sb.append(Typography.amp);
                    } else if ("apos".equalsIgnoreCase(strSubstring)) {
                        sb.append(DinamicTokenizer.TokenSQ);
                    } else if ("lt".equalsIgnoreCase(strSubstring)) {
                        sb.append(Typography.less);
                    } else if ("gt".equalsIgnoreCase(strSubstring)) {
                        sb.append(Typography.greater);
                    } else {
                        sb.append(Typography.amp);
                        sb.append(strSubstring);
                        sb.append(DinamicTokenizer.TokenSEM);
                    }
                    length2 += strSubstring.length() + 1;
                } else {
                    sb.append(cCharAt);
                }
            } else {
                sb.append(cCharAt);
            }
            length2++;
        }
        return sb.toString();
    }

    public static void noSpace(String str) throws JSONException {
        int length = str.length();
        if (length == 0) {
            throw new JSONException("Empty string.");
        }
        for (int i = 0; i < length; i++) {
            if (Character.isWhitespace(str.charAt(i))) {
                throw new JSONException(DXBindingXConstant.SINGLE_QUOTE + str + "' contains a space character.");
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ef, code lost:
    
        r7 = r10.nextToken();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00f5, code lost:
    
        if ((r7 instanceof java.lang.String) == false) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f7, code lost:
    
        if (r13 == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f9, code lost:
    
        r7 = unescape((java.lang.String) r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0100, code lost:
    
        r7 = stringToValue((java.lang.String) r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0110, code lost:
    
        throw r10.syntaxError("Missing value");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean parse(XMLTokener xMLTokener, JSONObject jSONObject, String str, boolean z) throws JSONException {
        String str2;
        Object objStringToValue;
        Object objNextToken = xMLTokener.nextToken();
        int i = 1;
        if (objNextToken == BANG) {
            char next = xMLTokener.next();
            if (next == '-') {
                if (xMLTokener.next() == '-') {
                    xMLTokener.skipPast("-->");
                    return false;
                }
                xMLTokener.back();
            } else if (next == '[') {
                if ("CDATA".equals(xMLTokener.nextToken()) && xMLTokener.next() == '[') {
                    String strNextCDATA = xMLTokener.nextCDATA();
                    if (strNextCDATA.length() > 0) {
                        jSONObject.accumulate("content", strNextCDATA);
                    }
                    return false;
                }
                throw xMLTokener.syntaxError("Expected 'CDATA['");
            }
            do {
                Object objNextMeta = xMLTokener.nextMeta();
                if (objNextMeta == null) {
                    throw xMLTokener.syntaxError("Missing '>' after '<!'.");
                }
                if (objNextMeta == f78533LT) {
                    i++;
                } else if (objNextMeta == f78532GT) {
                    i--;
                }
            } while (i > 0);
            return false;
        }
        if (objNextToken == QUEST) {
            xMLTokener.skipPast("?>");
            return false;
        }
        if (objNextToken == SLASH) {
            Object objNextToken2 = xMLTokener.nextToken();
            if (str == null) {
                throw xMLTokener.syntaxError("Mismatched close tag " + objNextToken2);
            }
            if (!objNextToken2.equals(str)) {
                throw xMLTokener.syntaxError("Mismatched " + str + " and " + objNextToken2);
            }
            if (xMLTokener.nextToken() == f78532GT) {
                return true;
            }
            throw xMLTokener.syntaxError("Misshaped close tag");
        }
        if (objNextToken instanceof Character) {
            throw xMLTokener.syntaxError("Misshaped tag");
        }
        String str3 = (String) objNextToken;
        JSONObject jSONObject2 = new JSONObject();
        while (true) {
            Object objNextToken3 = null;
            while (true) {
                if (objNextToken3 == null) {
                    objNextToken3 = xMLTokener.nextToken();
                }
                if (objNextToken3 instanceof String) {
                    str2 = (String) objNextToken3;
                    Object objNextToken4 = xMLTokener.nextToken();
                    if (objNextToken4 == f78531EQ) {
                        break;
                    }
                    jSONObject2.accumulate(str2, "");
                    objNextToken3 = objNextToken4;
                } else {
                    if (objNextToken3 == SLASH) {
                        if (xMLTokener.nextToken() != f78532GT) {
                            throw xMLTokener.syntaxError("Misshaped tag");
                        }
                        if (jSONObject2.length() > 0) {
                            jSONObject.accumulate(str3, jSONObject2);
                        } else {
                            jSONObject.accumulate(str3, "");
                        }
                        return false;
                    }
                    if (objNextToken3 != f78532GT) {
                        throw xMLTokener.syntaxError("Misshaped tag");
                    }
                    while (true) {
                        Object objNextContent = xMLTokener.nextContent();
                        if (objNextContent == null) {
                            if (str3 == null) {
                                return false;
                            }
                            throw xMLTokener.syntaxError("Unclosed tag " + str3);
                        }
                        if (objNextContent instanceof String) {
                            String str4 = (String) objNextContent;
                            if (str4.length() > 0) {
                                jSONObject2.accumulate("content", z ? unescape(str4) : stringToValue(str4));
                            }
                        } else if (objNextContent == f78533LT && parse(xMLTokener, jSONObject2, str3, z)) {
                            if (jSONObject2.length() == 0) {
                                jSONObject.accumulate(str3, "");
                            } else if (jSONObject2.length() == 1 && jSONObject2.opt("content") != null) {
                                jSONObject.accumulate(str3, jSONObject2.opt("content"));
                            } else {
                                jSONObject.accumulate(str3, jSONObject2);
                            }
                            return false;
                        }
                    }
                }
            }
            jSONObject2.accumulate(str2, objStringToValue);
        }
    }

    public static Object stringToValue(String str) {
        Object objStringToValue = JSONObject.stringToValue(str);
        return objStringToValue instanceof String ? unescape((String) objStringToValue) : objStringToValue;
    }

    public static JSONObject toJSONObject(String str) throws JSONException {
        return toJSONObject(str, false);
    }

    public static JSONObject toJSONObject(String str, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        XMLTokener xMLTokener = new XMLTokener(str);
        while (xMLTokener.more() && xMLTokener.skipPast("<")) {
            parse(xMLTokener, jSONObject, null, z);
        }
        return jSONObject;
    }

    public static String toString(Object obj) throws JSONException {
        return toString(obj, null);
    }

    public static String toString(Object obj, String str) throws JSONException {
        StringBuilder sb = new StringBuilder();
        if (obj instanceof JSONObject) {
            if (str != null) {
                sb.append(Typography.less);
                sb.append(str);
                sb.append(Typography.greater);
            }
            JSONObject jSONObject = (JSONObject) obj;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                if (objOpt == null) {
                    objOpt = "";
                } else if (objOpt.getClass().isArray()) {
                    objOpt = new JSONArray(objOpt);
                }
                if (objOpt instanceof String) {
                }
                if ("content".equals(next)) {
                    if (objOpt instanceof JSONArray) {
                        int i = 0;
                        for (Object obj2 : (JSONArray) objOpt) {
                            if (i > 0) {
                                sb.append('\n');
                            }
                            sb.append(escape(obj2.toString()));
                            i++;
                        }
                    } else {
                        sb.append(escape(objOpt.toString()));
                    }
                } else if (objOpt instanceof JSONArray) {
                    for (Object obj3 : (JSONArray) objOpt) {
                        if (obj3 instanceof JSONArray) {
                            sb.append(Typography.less);
                            sb.append(next);
                            sb.append(Typography.greater);
                            sb.append(toString(obj3));
                            sb.append("</");
                            sb.append(next);
                            sb.append(Typography.greater);
                        } else {
                            sb.append(toString(obj3, next));
                        }
                    }
                } else if ("".equals(objOpt)) {
                    sb.append(Typography.less);
                    sb.append(next);
                    sb.append("/>");
                } else {
                    sb.append(toString(objOpt, next));
                }
            }
            if (str != null) {
                sb.append("</");
                sb.append(str);
                sb.append(Typography.greater);
            }
            return sb.toString();
        }
        if (obj != null) {
            if (obj.getClass().isArray()) {
                obj = new JSONArray(obj);
            }
            if (obj instanceof JSONArray) {
                Iterator<Object> it = ((JSONArray) obj).iterator();
                while (it.hasNext()) {
                    sb.append(toString(it.next(), str == null ? "array" : str));
                }
                return sb.toString();
            }
        }
        String strEscape = obj == null ? "null" : escape(obj.toString());
        if (str == null) {
            return "\"" + strEscape + "\"";
        }
        if (strEscape.length() == 0) {
            return "<" + str + "/>";
        }
        return "<" + str + ">" + strEscape + "</" + str + ">";
    }
}
