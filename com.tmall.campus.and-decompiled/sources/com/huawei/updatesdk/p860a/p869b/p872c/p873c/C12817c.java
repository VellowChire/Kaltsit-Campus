package com.huawei.updatesdk.p860a.p869b.p872c.p873c;

import com.huawei.updatesdk.p860a.p861a.p866d.AbstractC12802f;
import com.huawei.updatesdk.p860a.p861a.p866d.AbstractC12803g;
import com.huawei.updatesdk.service.appmgr.bean.SDKNetTransmission;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.updatesdk.a.b.c.c.c */
/* JADX INFO: loaded from: classes5.dex */
public class C12817c {
    public static final String CLIENT_API = "clientApi";
    private static final String END_FLAG = "_";
    private static String url;

    @SDKNetTransmission
    private String method;

    @SDKNetTransmission
    private String ver = "1.1";

    /* JADX INFO: renamed from: a */
    private String m57749a(Field field) throws IllegalAccessException {
        Object obj = field.get(this);
        if (obj instanceof AbstractC12816b) {
            return ((AbstractC12816b) obj).toJson();
        }
        if (obj != null) {
            return String.valueOf(obj);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static void m57750c(String str) {
        url = str;
    }

    /* JADX INFO: renamed from: a */
    public String m57751a() throws IllegalAccessException {
        m57757e();
        Map<String, Field> mapM57755c = m57755c();
        int size = mapM57755c.size();
        String[] strArr = new String[size];
        mapM57755c.keySet().toArray(strArr);
        Arrays.sort(strArr);
        StringBuilder sb = new StringBuilder();
        int i = 0;
        do {
            String strM57749a = m57749a(mapM57755c.get(strArr[i]));
            if (strM57749a != null) {
                String strM57662a = AbstractC12803g.m57662a(strM57749a);
                sb.append(strArr[i]);
                sb.append("=");
                sb.append(strM57662a);
                sb.append("&");
            }
            i++;
        } while (i < size);
        int length = sb.length();
        if (length > 0) {
            int i2 = length - 1;
            if (sb.charAt(i2) == '&') {
                sb.deleteCharAt(i2);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m57752a(String str) {
        this.method = str;
    }

    /* JADX INFO: renamed from: b */
    public String m57753b() {
        return this.method;
    }

    /* JADX INFO: renamed from: b */
    public void m57754b(String str) {
        this.ver = str;
    }

    /* JADX INFO: renamed from: c */
    public Map<String, Field> m57755c() {
        HashMap map = new HashMap();
        for (Field field : AbstractC12802f.m57661a(getClass())) {
            field.setAccessible(true);
            String name = field.getName();
            if (name.endsWith("_") || field.isAnnotationPresent(SDKNetTransmission.class)) {
                if (name.endsWith("_")) {
                    name = name.substring(0, name.length() - 1);
                }
                map.put(name, field);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: d */
    public String m57756d() {
        return url + CLIENT_API;
    }

    /* JADX INFO: renamed from: e */
    public void m57757e() {
    }
}
