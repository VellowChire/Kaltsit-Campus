package org.json;

import com.alipay.sdk.p048m.p075n.C3734a;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.util.Iterator;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes8.dex */
public class JSONML {
    /* JADX WARN: Code restructure failed: missing block: B:112:0x017f, code lost:
    
        throw r9.syntaxError("Reserved attribute.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0188, code lost:
    
        r7 = r9.nextToken();
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x018e, code lost:
    
        if ((r7 instanceof java.lang.String) == false) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0190, code lost:
    
        r7 = (java.lang.String) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0192, code lost:
    
        if (r12 == false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0194, code lost:
    
        r7 = org.json.XML.unescape(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0199, code lost:
    
        r7 = org.json.XML.stringToValue(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01a8, code lost:
    
        throw r9.syntaxError("Missing value");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Object parse(XMLTokener xMLTokener, boolean z, JSONArray jSONArray, boolean z2) throws JSONException {
        String str;
        Object objStringToValue;
        loop0: while (xMLTokener.more()) {
            Object objNextContent = xMLTokener.nextContent();
            if (objNextContent == XML.f78533LT) {
                Object objNextToken = xMLTokener.nextToken();
                if (objNextToken instanceof Character) {
                    if (objNextToken == XML.SLASH) {
                        Object objNextToken2 = xMLTokener.nextToken();
                        if (!(objNextToken2 instanceof String)) {
                            throw new JSONException("Expected a closing name instead of '" + objNextToken2 + "'.");
                        }
                        if (xMLTokener.nextToken() == XML.f78532GT) {
                            return objNextToken2;
                        }
                        throw xMLTokener.syntaxError("Misshaped close tag");
                    }
                    if (objNextToken == XML.BANG) {
                        char next = xMLTokener.next();
                        if (next == '-') {
                            if (xMLTokener.next() == '-') {
                                xMLTokener.skipPast("-->");
                            } else {
                                xMLTokener.back();
                            }
                        } else if (next != '[') {
                            int i = 1;
                            do {
                                Object objNextMeta = xMLTokener.nextMeta();
                                if (objNextMeta == null) {
                                    throw xMLTokener.syntaxError("Missing '>' after '<!'.");
                                }
                                if (objNextMeta == XML.f78533LT) {
                                    i++;
                                } else if (objNextMeta == XML.f78532GT) {
                                    i--;
                                }
                            } while (i > 0);
                        } else {
                            if (!xMLTokener.nextToken().equals("CDATA") || xMLTokener.next() != '[') {
                                throw xMLTokener.syntaxError("Expected 'CDATA['");
                            }
                            if (jSONArray != null) {
                                jSONArray.put(xMLTokener.nextCDATA());
                            }
                        }
                    } else if (objNextToken == XML.QUEST) {
                        xMLTokener.skipPast("?>");
                    } else {
                        throw xMLTokener.syntaxError("Misshaped tag");
                    }
                } else {
                    if (!(objNextToken instanceof String)) {
                        throw xMLTokener.syntaxError("Bad tagName '" + objNextToken + "'.");
                    }
                    String str2 = (String) objNextToken;
                    JSONArray jSONArray2 = new JSONArray();
                    JSONObject jSONObject = new JSONObject();
                    if (z) {
                        jSONArray2.put(str2);
                        if (jSONArray != null) {
                            jSONArray.put(jSONArray2);
                        }
                    } else {
                        jSONObject.put("tagName", str2);
                        if (jSONArray != null) {
                            jSONArray.put(jSONObject);
                        }
                    }
                    while (true) {
                        Object objNextToken3 = null;
                        while (true) {
                            if (objNextToken3 == null) {
                                objNextToken3 = xMLTokener.nextToken();
                            }
                            if (objNextToken3 == null) {
                                throw xMLTokener.syntaxError("Misshaped tag");
                            }
                            if (objNextToken3 instanceof String) {
                                str = (String) objNextToken3;
                                if (!z && ("tagName".equals(str) || "childNode".equals(str))) {
                                    break loop0;
                                }
                                Object objNextToken4 = xMLTokener.nextToken();
                                if (objNextToken4 == XML.f78531EQ) {
                                    break;
                                }
                                jSONObject.accumulate(str, "");
                                objNextToken3 = objNextToken4;
                            } else {
                                if (z && jSONObject.length() > 0) {
                                    jSONArray2.put(jSONObject);
                                }
                                if (objNextToken3 == XML.SLASH) {
                                    if (xMLTokener.nextToken() != XML.f78532GT) {
                                        throw xMLTokener.syntaxError("Misshaped tag");
                                    }
                                    if (jSONArray == null) {
                                        return z ? jSONArray2 : jSONObject;
                                    }
                                } else {
                                    if (objNextToken3 != XML.f78532GT) {
                                        throw xMLTokener.syntaxError("Misshaped tag");
                                    }
                                    String str3 = (String) parse(xMLTokener, z, jSONArray2, z2);
                                    if (str3 == null) {
                                        continue;
                                    } else {
                                        if (!str3.equals(str2)) {
                                            throw xMLTokener.syntaxError("Mismatched '" + str2 + "' and '" + str3 + DXBindingXConstant.SINGLE_QUOTE);
                                        }
                                        if (!z && jSONArray2.length() > 0) {
                                            jSONObject.put("childNodes", jSONArray2);
                                        }
                                        if (jSONArray == null) {
                                            return z ? jSONArray2 : jSONObject;
                                        }
                                    }
                                }
                            }
                        }
                        jSONObject.accumulate(str, objStringToValue);
                    }
                }
            } else if (jSONArray != null) {
                if (objNextContent instanceof String) {
                    objNextContent = z2 ? XML.unescape((String) objNextContent) : XML.stringToValue((String) objNextContent);
                }
                jSONArray.put(objNextContent);
            }
        }
        throw xMLTokener.syntaxError("Bad XML");
    }

    public static JSONArray toJSONArray(String str) throws JSONException {
        return (JSONArray) parse(new XMLTokener(str), true, null, false);
    }

    public static JSONArray toJSONArray(String str, boolean z) throws JSONException {
        return (JSONArray) parse(new XMLTokener(str), true, null, z);
    }

    public static JSONArray toJSONArray(XMLTokener xMLTokener, boolean z) throws JSONException {
        return (JSONArray) parse(xMLTokener, true, null, z);
    }

    public static JSONArray toJSONArray(XMLTokener xMLTokener) throws JSONException {
        return (JSONArray) parse(xMLTokener, true, null, false);
    }

    public static JSONObject toJSONObject(String str) throws JSONException {
        return (JSONObject) parse(new XMLTokener(str), false, null, false);
    }

    public static JSONObject toJSONObject(String str, boolean z) throws JSONException {
        return (JSONObject) parse(new XMLTokener(str), false, null, z);
    }

    public static JSONObject toJSONObject(XMLTokener xMLTokener) throws JSONException {
        return (JSONObject) parse(xMLTokener, false, null, false);
    }

    public static JSONObject toJSONObject(XMLTokener xMLTokener, boolean z) throws JSONException {
        return (JSONObject) parse(xMLTokener, false, null, z);
    }

    public static String toString(JSONArray jSONArray) throws JSONException {
        int i;
        StringBuilder sb = new StringBuilder();
        String string = jSONArray.getString(0);
        XML.noSpace(string);
        String strEscape = XML.escape(string);
        sb.append(Typography.less);
        sb.append(strEscape);
        Object objOpt = jSONArray.opt(1);
        if (objOpt instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) objOpt;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                XML.noSpace(next);
                String strOptString = jSONObject.optString(next);
                if (strOptString != null) {
                    sb.append(' ');
                    sb.append(XML.escape(next));
                    sb.append(C3734a.f5362h);
                    sb.append(Typography.quote);
                    sb.append(XML.escape(strOptString));
                    sb.append(Typography.quote);
                }
            }
            i = 2;
        } else {
            i = 1;
        }
        int length = jSONArray.length();
        if (i >= length) {
            sb.append(DXTemplateNamePathUtil.DIR);
            sb.append(Typography.greater);
        } else {
            sb.append(Typography.greater);
            do {
                Object obj = jSONArray.get(i);
                i++;
                if (obj != null) {
                    if (obj instanceof String) {
                        sb.append(XML.escape(obj.toString()));
                    } else if (obj instanceof JSONObject) {
                        sb.append(toString((JSONObject) obj));
                    } else if (obj instanceof JSONArray) {
                        sb.append(toString((JSONArray) obj));
                    } else {
                        sb.append(obj.toString());
                    }
                }
            } while (i < length);
            sb.append(Typography.less);
            sb.append(DXTemplateNamePathUtil.DIR);
            sb.append(strEscape);
            sb.append(Typography.greater);
        }
        return sb.toString();
    }

    public static String toString(JSONObject jSONObject) throws JSONException {
        StringBuilder sb = new StringBuilder();
        String strOptString = jSONObject.optString("tagName");
        if (strOptString == null) {
            return XML.escape(jSONObject.toString());
        }
        XML.noSpace(strOptString);
        String strEscape = XML.escape(strOptString);
        sb.append(Typography.less);
        sb.append(strEscape);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!"tagName".equals(next) && !"childNodes".equals(next)) {
                XML.noSpace(next);
                String strOptString2 = jSONObject.optString(next);
                if (strOptString2 != null) {
                    sb.append(' ');
                    sb.append(XML.escape(next));
                    sb.append(C3734a.f5362h);
                    sb.append(Typography.quote);
                    sb.append(XML.escape(strOptString2));
                    sb.append(Typography.quote);
                }
            }
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childNodes");
        if (jSONArrayOptJSONArray == null) {
            sb.append(DXTemplateNamePathUtil.DIR);
            sb.append(Typography.greater);
        } else {
            sb.append(Typography.greater);
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArrayOptJSONArray.get(i);
                if (obj != null) {
                    if (obj instanceof String) {
                        sb.append(XML.escape(obj.toString()));
                    } else if (obj instanceof JSONObject) {
                        sb.append(toString((JSONObject) obj));
                    } else if (obj instanceof JSONArray) {
                        sb.append(toString((JSONArray) obj));
                    } else {
                        sb.append(obj.toString());
                    }
                }
            }
            sb.append(Typography.less);
            sb.append(DXTemplateNamePathUtil.DIR);
            sb.append(strEscape);
            sb.append(Typography.greater);
        }
        return sb.toString();
    }
}
