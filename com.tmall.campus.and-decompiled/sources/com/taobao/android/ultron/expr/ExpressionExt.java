package com.taobao.android.ultron.expr;

import android.util.Pair;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import java.lang.reflect.Array;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public class ExpressionExt {
    private static final Set<String> OPS;
    private static Pattern sPattern = Pattern.compile("\\$\\{[a-zA-Z()\\. _\\-\\[\\]0-9]*(?!\\$\\{[a-zA-Z()\\. \\_\\-\\[\\]0-9]*\\})[a-zA-Z()\\. \\_\\-\\[\\]0-9]*\\}");

    static {
        HashSet hashSet = new HashSet();
        OPS = hashSet;
        hashSet.add(DXRecyclerLayout.LOAD_MORE_EMPTY);
        hashSet.add(DinamicConstant.NOT_PREFIX);
        hashSet.add("deleteifnull");
    }

    public static Object evaluate(Object obj, String str) {
        return evaluate(obj, str, true);
    }

    public static Object evaluate(Object obj, String str, boolean z) {
        return evaluateContextAlternative(obj, null, str, z);
    }

    public static Object evaluateContextAlternative(Object obj, Object obj2, String str, boolean z) {
        Object value;
        if (obj == null || str == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        for (Matcher matcher = sPattern.matcher(sb); matcher.find(); matcher = sPattern.matcher(sb)) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            int length = sb.length();
            String strGroup = matcher.group();
            Pair<String, String> extendOperator = getExtendOperator(strGroup);
            Object value2 = strGroup;
            if (extendOperator == null) {
                value = Expression.getValue(obj, strGroup);
                value2 = (value != null || obj2 == null) ? value : Expression.getValue(obj2, strGroup);
            } else if (z) {
                OpsResult opsResultEvaluateOps = evaluateOps((String) extendOperator.first, extendOperator.second, obj);
                value = opsResultEvaluateOps.result;
                if (opsResultEvaluateOps.interrupt) {
                    return value;
                }
            }
            if (iStart == 0 && iEnd == length) {
                return value2;
            }
            sb.replace(iStart, iEnd, value2 == null ? "" : value2.toString());
        }
        return sb.toString();
    }

    private static OpsResult evaluateOps(String str, Object obj, Object obj2) {
        OpsResult opsResult = new OpsResult();
        if (DXRecyclerLayout.LOAD_MORE_EMPTY.equalsIgnoreCase(str)) {
            opsResult.result = Integer.valueOf(doEmpty(obj2, obj));
            return opsResult;
        }
        if (DinamicConstant.NOT_PREFIX.equalsIgnoreCase(str)) {
            opsResult.result = Integer.valueOf(doNot(obj2, obj));
            return opsResult;
        }
        if ("deleteIfNull".equalsIgnoreCase(str)) {
            doDeleteIfNull(obj2, obj, opsResult);
            return opsResult;
        }
        opsResult.result = obj;
        return opsResult;
    }

    private static int doNot(Object obj, Object obj2) {
        if (obj2 instanceof String) {
            String str = "${" + obj2 + C3781i.f5608d;
            Object objEvaluate = evaluate(obj, str);
            if (objEvaluate instanceof String) {
                String str2 = (String) objEvaluate;
                if ("true".equalsIgnoreCase(str2)) {
                    return 0;
                }
                if ("false".equalsIgnoreCase(str2)) {
                    return 1;
                }
                try {
                    return Integer.parseInt(str2) == 0 ? 1 : 0;
                } catch (Exception unused) {
                    return str.length() > 0 ? 0 : 1;
                }
            }
            return doNot(obj, objEvaluate);
        }
        if (obj2 instanceof Number) {
            return ((Number) obj2).intValue() != 0 ? 0 : 1;
        }
        if (obj2 instanceof Boolean) {
            return !((Boolean) obj2).booleanValue() ? 1 : 0;
        }
        return 0;
    }

    private static void doDeleteIfNull(Object obj, Object obj2, OpsResult opsResult) {
        opsResult.result = evaluate(obj, "${" + obj2 + C3781i.f5608d);
        opsResult.interrupt = doEmpty(obj, obj2) > 0;
    }

    private static int doEmpty(Object obj, Object obj2) {
        if (obj2 instanceof String) {
            Object objEvaluate = evaluate(obj, "${" + obj2 + C3781i.f5608d);
            if (objEvaluate instanceof String) {
                String strTrim = ((String) objEvaluate).trim();
                if ("true".equalsIgnoreCase(strTrim)) {
                    return 0;
                }
                return (!"false".equalsIgnoreCase(strTrim) && strTrim.length() > 0) ? 0 : 1;
            }
            return doEmpty(obj, objEvaluate);
        }
        if (obj2 == null) {
            return 1;
        }
        if (obj2 instanceof Number) {
            return ((Number) obj2).intValue() != 0 ? 0 : 1;
        }
        if (obj2 instanceof Boolean) {
            return !((Boolean) obj2).booleanValue() ? 1 : 0;
        }
        if (obj2 instanceof List) {
            return ((List) obj2).isEmpty() ? 1 : 0;
        }
        if (obj2.getClass().isArray()) {
            try {
                return Array.getLength(obj2) > 0 ? 0 : 1;
            } catch (Exception unused) {
                return 0;
            }
        }
        if (obj2 instanceof Map) {
            return ((Map) obj2).isEmpty() ? 1 : 0;
        }
        return 0;
    }

    private static Pair<String, String> getExtendOperator(String str) {
        String strTrim = str.substring(str.indexOf("{") + 1, str.length() - 1).trim();
        String[] strArrSplit = strTrim.split(TextNode.PADDING_TEXT);
        if (strArrSplit.length <= 0) {
            return null;
        }
        String str2 = strArrSplit[0];
        if (isOps(str2)) {
            return new Pair<>(str2, strTrim.substring(str2.length()));
        }
        return null;
    }

    private static boolean isOps(String str) {
        return OPS.contains(str.toLowerCase());
    }

    public static class OpsResult {
        public boolean interrupt;
        public Object result;

        private OpsResult() {
        }
    }
}
