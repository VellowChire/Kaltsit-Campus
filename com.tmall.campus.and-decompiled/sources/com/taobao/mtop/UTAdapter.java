package com.taobao.mtop;

import java.lang.reflect.Method;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: classes6.dex */
public class UTAdapter {
    public static Class<?> cls;
    public static Method utCommitMethod;

    public static void commit(String str, int i, Object obj, Object obj2, Object obj3, String... strArr) {
        Class<?> cls2;
        try {
            if (getUtCommitMethod() == null || (cls2 = cls) == null) {
                return;
            }
            utCommitMethod.invoke(cls2, str, Integer.valueOf(i), obj, obj2, obj3, strArr);
        } catch (Exception e) {
            TBSdkLog.m86610e("MtopWVPlugin.UTAdapter", "UTAdapter commit(String pageName,int eventId, Object arg1,Object arg2,Object arg3,String ... kvs) failed ---" + e.toString());
        }
    }

    public static void commit(String str, int i, String str2, String str3, String str4, Map<String, String> map) {
        try {
            commit(str, i, str2, str3, str4, mapToArray(map));
        } catch (Throwable unused) {
        }
    }

    public static Method getUtCommitMethod() {
        Method method = utCommitMethod;
        if (method != null) {
            return method;
        }
        try {
            Class<?> clsLoadClass = UTAdapter.class.getClassLoader().loadClass("com.taobao.statistic.TBS$Ext");
            cls = clsLoadClass;
            if (clsLoadClass != null) {
                utCommitMethod = clsLoadClass.getDeclaredMethod("commitEvent", String.class, Integer.TYPE, Object.class, Object.class, Object.class, String[].class);
            }
        } catch (Exception e) {
            TBSdkLog.m86610e("MtopWVPlugin.UTAdapter", "Connot Found \"TBS.Ext.commitEvent(String, int, Object, Object, Object, String...)\" Method ---" + e.toString());
        }
        return utCommitMethod;
    }

    public static String[] mapToArray(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return new String[0];
        }
        String[] strArr = new String[map.size()];
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key == null) {
                strArr[0] = "";
            } else {
                strArr[0] = key + "=" + value;
            }
        }
        return strArr;
    }
}
