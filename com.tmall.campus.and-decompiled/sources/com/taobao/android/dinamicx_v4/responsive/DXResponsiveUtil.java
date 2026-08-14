package com.taobao.android.dinamicx_v4.responsive;

import android.text.TextUtils;
import com.taobao.android.dinamicx.IDXDataProxy;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes6.dex */
public class DXResponsiveUtil {
    private static final String DELIMITER = ".[]";

    public static boolean dataWriteBack(String str, Object obj, Object obj2, IDXDataProxy iDXDataProxy) throws Exception {
        if (!TextUtils.isEmpty(str) && obj != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(str, DELIMITER, false);
            while (stringTokenizer.hasMoreTokens()) {
                String strNextToken = stringTokenizer.nextToken();
                if (stringTokenizer.hasMoreTokens()) {
                    obj = getValue(obj, strNextToken, iDXDataProxy);
                } else {
                    return setValue(strNextToken, obj, obj2, iDXDataProxy);
                }
            }
        }
        return false;
    }

    public static Object getValue(Object obj, String str, IDXDataProxy iDXDataProxy) {
        if (obj instanceof Map) {
            return ((Map) obj).get(str);
        }
        if (obj instanceof List) {
            return ((List) obj).get(Integer.parseInt(str));
        }
        if (iDXDataProxy != null) {
            return iDXDataProxy.getValue(obj, str);
        }
        throw new RuntimeException("getValue 不支持的类型");
    }

    public static boolean setValue(String str, Object obj, Object obj2, IDXDataProxy iDXDataProxy) {
        if (obj instanceof Map) {
            ((Map) obj).put(str, obj2);
            return true;
        }
        if (obj instanceof List) {
            ((List) obj).add(Integer.parseInt(str), obj2);
            return true;
        }
        if (iDXDataProxy != null) {
            return iDXDataProxy.setValue(obj, str, obj2);
        }
        throw new RuntimeException("setValue 不支持的类型");
    }
}
