package com.octopus.p1218ad.internal.p1260c;

import com.alibaba.android.ultron.trade.event.OpenSimplePopupSubscriber;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.text.Typography;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.octopus.ad.internal.c.k */
/* JADX INFO: compiled from: JsonUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17243k {
    /* JADX INFO: renamed from: a */
    public static JSONArray m75123a(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return null;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray(str);
            if (jSONArray.length() > 0) {
                return jSONArray;
            }
            return null;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList<String> m75120a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        try {
            if (jSONArray.length() > 0) {
                int length = jSONArray.length();
                ArrayList<String> arrayList = new ArrayList<>(length);
                for (int i = 0; i < length; i++) {
                    arrayList.add((String) jSONArray.get(i));
                }
                return arrayList;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static HashMap<String, Object> m75122a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            HashMap<String, Object> map = new HashMap<>();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            return map;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static JSONObject m75126b(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.getJSONObject(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m75127c(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return "";
        }
        try {
            return jSONObject.getString(str);
        } catch (JSONException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m75128d(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return 0;
        }
        try {
            return jSONObject.getInt(str);
        } catch (JSONException unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: e */
    public static long m75129e(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return 0L;
        }
        try {
            return jSONObject.getLong(str);
        } catch (JSONException unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: f */
    public static double m75130f(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return 0.0d;
        }
        try {
            return jSONObject.getDouble(str);
        } catch (JSONException unused) {
            return 0.0d;
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m75131g(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return false;
        }
        try {
            return jSONObject.getBoolean(str);
        } catch (JSONException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m75124a(JSONObject jSONObject, String str, boolean z) {
        if (jSONObject == null) {
            return z;
        }
        try {
            return jSONObject.getBoolean(str);
        } catch (JSONException unused) {
            return z;
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m75115a(String str, Class<T> cls) {
        try {
            return (T) m75116a(new JSONObject(str), cls, (Object) null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static <T, V> T m75116a(JSONObject jSONObject, Class<T> cls, V v) {
        T tNewInstance;
        String name;
        try {
            if (v == null) {
                tNewInstance = cls.newInstance();
            } else {
                Constructor<?> constructor = cls.getDeclaredConstructors()[0];
                constructor.setAccessible(true);
                tNewInstance = (T) constructor.newInstance(v);
            }
        } catch (Exception unused) {
            tNewInstance = null;
        }
        for (Field field : cls.getDeclaredFields()) {
            field.setAccessible(true);
            Class<?> type = field.getType();
            String name2 = field.getName();
            if (jSONObject.has(name2)) {
                name = type.getName();
                switch (name) {
                    case "java.lang.Integer":
                    case "int":
                        field.set(tNewInstance, Integer.valueOf(jSONObject.getInt(name2)));
                        continue;
                        break;
                    case "double":
                    case "java.lang.Double":
                        field.set(tNewInstance, Double.valueOf(jSONObject.getDouble(name2)));
                        continue;
                        break;
                    case "java.util.ArrayList":
                    case "java.util.List":
                        Object obj = jSONObject.get(name2);
                        Class<?> cls2 = Class.forName(field.getGenericType().toString().replace("<", "").replace(type.getName(), "").replace(">", ""));
                        if (!(obj instanceof JSONArray)) {
                            continue;
                            break;
                        } else {
                            field.set(tNewInstance, m75121a((JSONArray) obj, cls2, tNewInstance));
                            break;
                        }
                        break;
                    case "java.lang.Float":
                    case "float":
                        field.set(tNewInstance, Float.valueOf(jSONObject.getString(name2)));
                        continue;
                        break;
                    case "long":
                    case "java.lang.Long":
                        field.set(tNewInstance, Long.valueOf(jSONObject.getLong(name2)));
                        continue;
                        break;
                    case "boolean":
                    case "java.lang.Boolean":
                        field.set(tNewInstance, Boolean.valueOf(jSONObject.getBoolean(name2)));
                        continue;
                        break;
                    case "java.lang.String":
                        try {
                            String string = jSONObject.getString(name2);
                            if (string.equals("null")) {
                                string = "";
                            }
                            field.set(tNewInstance, string);
                            continue;
                            break;
                        } catch (Exception unused2) {
                            field.set(tNewInstance, "");
                            break;
                        }
                        break;
                    default:
                        try {
                            Object obj2 = jSONObject.get(name2);
                            Class<?> cls3 = Class.forName(name);
                            if (obj2 instanceof JSONObject) {
                                field.set(tNewInstance, m75116a((JSONObject) obj2, cls3, tNewInstance));
                            } else {
                                continue;
                            }
                            break;
                        } catch (Exception unused3) {
                            break;
                        }
                        break;
                }
            }
        }
        return tNewInstance;
    }

    /* JADX INFO: renamed from: a */
    private static <T, V> ArrayList<T> m75121a(JSONArray jSONArray, Class<T> cls, V v) {
        OpenSimplePopupSubscriber.C33503 c33503 = (ArrayList<T>) new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                if (jSONArray.get(i) instanceof JSONObject) {
                    c33503.add(m75116a(jSONArray.getJSONObject(i), cls, v));
                } else {
                    c33503.add(jSONArray.get(i));
                }
            } catch (Exception unused) {
            }
        }
        return c33503;
    }

    /* JADX INFO: renamed from: a */
    public static <T> String m75117a(T t) {
        if (t == null) {
            return "{}";
        }
        return m75125b(t);
    }

    /* JADX INFO: renamed from: b */
    private static <T> String m75125b(T t) {
        Field[] declaredFields = t.getClass().getDeclaredFields();
        StringBuilder sb = new StringBuilder(declaredFields.length << 4);
        sb.append("{");
        for (Field field : declaredFields) {
            field.setAccessible(true);
            Class<?> type = field.getType();
            String name = field.getName();
            if (!name.contains("this$")) {
                switch (type.getName()) {
                    case "java.lang.Integer":
                    case "double":
                    case "java.lang.Float":
                    case "int":
                    case "long":
                    case "boolean":
                    case "float":
                    case "java.lang.Boolean":
                    case "java.lang.Long":
                    case "java.lang.Double":
                        sb.append("\"");
                        sb.append(name);
                        sb.append("\":");
                        sb.append(field.get(t));
                        sb.append(SymbolExpUtil.SYMBOL_COMMA);
                        break;
                    case "java.util.ArrayList":
                    case "java.util.List":
                        List list = (List) field.get(t);
                        if (list != null && !list.isEmpty()) {
                            sb.append("\"");
                            sb.append(name);
                            sb.append("\":");
                            sb.append("[");
                            sb.append(m75119a(list));
                            sb.setCharAt(sb.length() - 1, ']');
                            sb.append(SymbolExpUtil.SYMBOL_COMMA);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "java.lang.String":
                        try {
                            sb.append("\"");
                            sb.append(name);
                            sb.append("\":");
                            sb.append(m75118a((String) field.get(t)));
                            sb.append(SymbolExpUtil.SYMBOL_COMMA);
                            break;
                        } catch (Exception unused) {
                            break;
                        }
                        break;
                }
            }
        }
        if (sb.length() == 1) {
            sb.append(C3781i.f5608d);
        }
        sb.setCharAt(sb.length() - 1, DinamicTokenizer.TokenRBR);
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private static <T> String m75119a(List<T> list) {
        StringBuilder sb = new StringBuilder();
        for (Object obj : list) {
            if (obj instanceof String) {
                sb.append(m75118a((String) obj));
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            } else if ((obj instanceof Boolean) || (obj instanceof Integer) || (obj instanceof Float) || (obj instanceof Double)) {
                sb.append(obj);
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            } else {
                sb.append(m75125b(obj));
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private static String m75118a(String str) {
        String strValueOf;
        if (str == null || str.isEmpty()) {
            return "\"\"";
        }
        StringBuilder sb = new StringBuilder((str.length() + 2) << 4);
        sb.append(Typography.quote);
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\"') {
                strValueOf = "\\\"";
            } else if (cCharAt == '\\') {
                strValueOf = "\\\\";
            } else if (cCharAt == '/') {
                strValueOf = "\\/";
            } else if (cCharAt == '\b') {
                strValueOf = "\\b";
            } else if (cCharAt == '\f') {
                strValueOf = "\\f";
            } else if (cCharAt == '\n') {
                strValueOf = "\\n";
            } else if (cCharAt == '\r') {
                strValueOf = "\\r";
            } else {
                strValueOf = cCharAt == '\t' ? "\\t" : Character.valueOf(cCharAt);
            }
            sb.append(strValueOf);
        }
        sb.append(Typography.quote);
        return sb.toString();
    }
}
