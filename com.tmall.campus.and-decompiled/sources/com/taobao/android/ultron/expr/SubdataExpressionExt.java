package com.taobao.android.ultron.expr;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class SubdataExpressionExt {
    private static Pattern sPattern;

    static {
        String str = "(?!@subdata\\{[a-zA-Z()\\. \\_\\-\\[\\]0-9]*\\})";
        sPattern = Pattern.compile("@subdata\\{" + str + "[a-zA-Z()\\. \\_\\-\\[\\]0-9]*" + str + "\\," + str + "[a-zA-Z()\\. \\_\\-\\[\\]0-9]*" + str + "\\}");
    }

    public static Object parseExpression(JSONObject jSONObject, Object obj, String str) {
        String str2;
        String str3;
        if (jSONObject == null || obj == null) {
            return null;
        }
        if (obj instanceof String) {
            StringBuilder sb = new StringBuilder((String) obj);
            while (true) {
                Matcher matcher = sPattern.matcher(sb);
                if (matcher.find()) {
                    int iStart = matcher.start();
                    int iEnd = matcher.end();
                    sb.length();
                    String strGroup = matcher.group();
                    if (strGroup != null) {
                        String[] strArrSplit = strGroup.substring(9, strGroup.length() - 1).split(SymbolExpUtil.SYMBOL_COMMA);
                        String strTrim = (strArrSplit.length <= 0 || (str3 = strArrSplit[0]) == null) ? "" : str3.trim();
                        String strTrim2 = (strArrSplit.length <= 1 || (str2 = strArrSplit[1]) == null) ? "" : str2.trim();
                        Object value = Expression.getValue(jSONObject, "${" + (TextUtils.isEmpty(strTrim2) ? strTrim + "[" + str + "]" : strTrim + "[" + str + "]." + strTrim2) + C3781i.f5608d);
                        sb.replace(iStart, iEnd, value != null ? value.toString() : "");
                    }
                } else {
                    return sb.toString();
                }
            }
        } else {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject2 = (JSONObject) obj;
                for (Map.Entry<String, Object> entry : jSONObject2.entrySet()) {
                    entry.setValue(parseExpression(jSONObject, entry.getValue(), str));
                }
                return jSONObject2;
            }
            boolean z = obj instanceof JSONArray;
            Object obj2 = obj;
            if (z) {
                JSONArray jSONArray = (JSONArray) obj;
                ArrayList arrayList = new ArrayList();
                Iterator<Object> it = jSONArray.iterator();
                while (it.hasNext()) {
                    Object expression = parseExpression(jSONObject, it.next(), str);
                    if (expression != null) {
                        arrayList.add(expression);
                    }
                }
                jSONArray.clear();
                jSONArray.addAll(arrayList);
                obj2 = jSONArray;
            }
            return obj2;
        }
    }
}
