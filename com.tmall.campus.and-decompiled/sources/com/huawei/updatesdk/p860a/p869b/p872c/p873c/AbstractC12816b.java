package com.huawei.updatesdk.p860a.p869b.p872c.p873c;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.huawei.updatesdk.p860a.p861a.C12793a;
import com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a;
import com.huawei.updatesdk.p860a.p861a.p866d.AbstractC12802f;
import com.huawei.updatesdk.service.appmgr.bean.SDKNetTransmission;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.updatesdk.a.b.c.c.b */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12816b {
    private static final char COMMA = ',';
    private static final String END_FLAG = "_";
    private static final String TAG = "b";

    /* JADX INFO: renamed from: com.huawei.updatesdk.a.b.c.c.b$a */
    public static class a implements PrivilegedAction {

        /* JADX INFO: renamed from: a */
        private Field f54007a;

        public a(Field field) {
            this.f54007a = field;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            this.f54007a.setAccessible(true);
            return null;
        }
    }

    private String arrayToJson(Object obj) {
        int length = Array.getLength(obj);
        if (length <= 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < length; i++) {
            String strValueToJson = valueToJson(Array.get(obj, i));
            if (strValueToJson != null) {
                sb.append(strValueToJson);
                sb.append(',');
            }
        }
        formatJsonStr(sb);
        sb.append("]");
        return sb.toString();
    }

    private void formatJsonStr(StringBuilder sb) {
        int length = sb.length();
        if (length > 0) {
            int i = length - 1;
            if (sb.charAt(i) == ',') {
                sb.delete(i, length);
            }
        }
    }

    private boolean isPrimitiveObj(Object obj) {
        return (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Boolean) || (obj instanceof Float) || (obj instanceof Byte) || (obj instanceof Character) || (obj instanceof Double) || (obj instanceof Short);
    }

    private Object jsonBeanFromJson(Class cls, Object obj) {
        AbstractC12816b abstractC12816b = (AbstractC12816b) cls.newInstance();
        abstractC12816b.fromJson((JSONObject) obj);
        return abstractC12816b;
    }

    private String mapToJson(Map map) {
        if (map.size() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        Iterator it = map.entrySet().iterator();
        while (true) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String strValueToJson = valueToJson(entry.getValue());
            if (strValueToJson != null) {
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                sb.append(strValueToJson);
            }
            if (!it.hasNext()) {
                sb.append(C3781i.f5608d);
                return sb.toString();
            }
            if (strValueToJson != null) {
                sb.append(',');
            }
        }
    }

    private void processValueError(Field field, Object obj) {
        Object objValueOf;
        if (obj == null || !(obj instanceof String)) {
            return;
        }
        try {
            Class<?> type = field.getType();
            if (type.isPrimitive()) {
                String name = type.getName();
                if (IAdInterListener.AdProdType.PRODUCT_INTERSTITIAL.equals(name)) {
                    objValueOf = Integer.valueOf(Integer.parseInt((String) obj));
                } else if (TypedValues.Custom.S_FLOAT.equals(name)) {
                    objValueOf = Float.valueOf(Float.parseFloat((String) obj));
                } else if ("long".equals(name)) {
                    objValueOf = Long.valueOf(Long.parseLong((String) obj));
                } else if ("boolean".equals(name)) {
                    objValueOf = Boolean.valueOf(Boolean.parseBoolean((String) obj));
                } else if ("double".equals(name)) {
                    objValueOf = Double.valueOf(Double.parseDouble((String) obj));
                } else if ("short".equals(name)) {
                    objValueOf = Short.valueOf(Short.parseShort((String) obj));
                } else if ("byte".equals(name)) {
                    objValueOf = Byte.valueOf(Byte.parseByte((String) obj));
                } else if (!"char".equals(name)) {
                    return;
                } else {
                    objValueOf = Character.valueOf(((String) obj).charAt(0));
                }
                field.set(this, objValueOf);
            }
        } catch (IllegalAccessException e) {
            C12796a.m57642b(TAG, "processValueError Throwable:" + e.getMessage());
        }
    }

    private Object valueFromJson(Class cls, Class cls2, Object obj) {
        if (cls.isPrimitive() || cls.equals(String.class)) {
            return (TypedValues.Custom.S_FLOAT.equals(cls.getName()) && (obj instanceof Double)) ? Float.valueOf(((Double) obj).floatValue()) : obj;
        }
        if (List.class.isAssignableFrom(cls)) {
            return listFromJson(cls2, obj);
        }
        if (AbstractC12816b.class.isAssignableFrom(cls)) {
            if (!cls.equals(AbstractC12816b.class)) {
                return jsonBeanFromJson(cls, obj);
            }
            throw new IllegalArgumentException("error type, type:" + cls);
        }
        if (Map.class.isAssignableFrom(cls)) {
            return mapFromJson(cls2, obj);
        }
        throw new IllegalArgumentException("unsupport type, Type:" + cls);
    }

    private String valueToJson(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return JSONObject.quote(obj.toString());
        }
        if (isPrimitiveObj(obj)) {
            return String.valueOf(obj);
        }
        if (obj instanceof AbstractC12816b) {
            return ((AbstractC12816b) obj).toJson();
        }
        if (obj instanceof List) {
            return listToJson((List) obj);
        }
        if (obj instanceof Map) {
            return mapToJson((Map) obj);
        }
        if (obj.getClass().isArray()) {
            return arrayToJson(obj);
        }
        return null;
    }

    public void fromJson(JSONObject jSONObject) {
        Field[] fieldArrM57661a = AbstractC12802f.m57661a(getClass());
        Object objValueFromJson = null;
        for (int i = 0; i < fieldArrM57661a.length; i++) {
            AccessController.doPrivileged(new a(fieldArrM57661a[i]));
            String name = fieldArrM57661a[i].getName();
            if (fieldArrM57661a[i].isAnnotationPresent(SDKNetTransmission.class) || name.endsWith("_")) {
                if (name.endsWith("_")) {
                    name = name.substring(0, name.length() - 1);
                }
                if (jSONObject.has(name)) {
                    Object obj = jSONObject.get(name);
                    if (!JSONObject.NULL.equals(obj)) {
                        try {
                            objValueFromJson = valueFromJson(fieldArrM57661a[i].getType(), AbstractC12802f.m57659a(fieldArrM57661a[i]), obj);
                            fieldArrM57661a[i].set(this, objValueFromJson);
                        } catch (Exception e) {
                            C12793a.m57626a(TAG, getClass().getName() + ".fromJson error, fieldName:" + name + e.toString());
                            processValueError(fieldArrM57661a[i], objValueFromJson);
                        }
                    }
                }
            }
        }
    }

    public Object listFromJson(Class cls, Object obj) {
        if (cls == null) {
            throw new IllegalArgumentException("generic type is null");
        }
        if (!(obj instanceof JSONArray)) {
            throw new IllegalArgumentException("jsonobject is not JSONArray, jsonValue:" + obj);
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = (JSONArray) obj;
        for (int i = 0; i < jSONArray.length(); i++) {
            Object objValueFromJson = valueFromJson(cls, null, jSONArray.get(i));
            if (objValueFromJson != null) {
                if (cls.equals(objValueFromJson.getClass())) {
                    arrayList.add(objValueFromJson);
                } else {
                    C12796a.m57642b(TAG, "listFromJson error, memberClass:" + cls + ", valueClass:" + objValueFromJson.getClass());
                }
            }
        }
        return arrayList;
    }

    public String listToJson(List list) {
        if (list.size() <= 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < list.size(); i++) {
            String strValueToJson = valueToJson(list.get(i));
            if (strValueToJson != null) {
                sb.append(strValueToJson);
                sb.append(',');
            }
        }
        formatJsonStr(sb);
        sb.append("]");
        return sb.toString();
    }

    public Object mapFromJson(Class cls, Object obj) {
        if (cls == null) {
            throw new IllegalArgumentException("generic type is null");
        }
        if (!(obj instanceof JSONObject)) {
            throw new IllegalArgumentException("jsonobject is not JSONObject, jsonValue:" + obj);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObject = (JSONObject) obj;
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objValueFromJson = valueFromJson(cls, null, jSONObject.get(next));
            if (objValueFromJson != null) {
                if (cls.equals(objValueFromJson.getClass())) {
                    linkedHashMap.put(next, objValueFromJson);
                } else {
                    C12796a.m57642b(TAG, "mapFromJson error, memberClass:" + cls + ", valueClass:" + objValueFromJson.getClass());
                }
            }
        }
        return linkedHashMap;
    }

    public String toJson() {
        Field[] fieldArrM57661a = AbstractC12802f.m57661a(getClass());
        if (fieldArrM57661a.length <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        for (int i = 0; i < fieldArrM57661a.length; i++) {
            AccessController.doPrivileged(new a(fieldArrM57661a[i]));
            String name = fieldArrM57661a[i].getName();
            if (fieldArrM57661a[i].isAnnotationPresent(SDKNetTransmission.class) || (name != null && name.endsWith("_"))) {
                if (name.endsWith("_")) {
                    name = name.substring(0, name.length() - 1);
                }
                String strValueToJson = valueToJson(fieldArrM57661a[i].get(this));
                if (strValueToJson != null) {
                    sb.append("\"");
                    sb.append(name);
                    sb.append("\":");
                    sb.append(strValueToJson);
                    sb.append(',');
                }
            }
        }
        formatJsonStr(sb);
        sb.append(C3781i.f5608d);
        return sb.toString();
    }
}
