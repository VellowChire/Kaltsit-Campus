package com.beizi.fusion;

import android.text.TextUtils;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.pg */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6495pg {
    /* JADX INFO: renamed from: a */
    public static int m23769a(JSONObject jSONObject, String str, int i) {
        if (jSONObject != null && jSONObject.has(str)) {
            try {
                return jSONObject.getInt(str);
            } catch (JSONException unused) {
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: b */
    public static JSONObject m23791b(JSONObject jSONObject, String str) {
        if (jSONObject == null || !jSONObject.has(str)) {
            return null;
        }
        try {
            return jSONObject.getJSONObject(str);
        } catch (JSONException e) {
            AbstractC6556rm.m24193a(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static JSONObject m23793c(String str) {
        try {
            return new JSONObject(str);
        } catch (JSONException e) {
            AbstractC6556rm.m24193a(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m23794d(JSONObject jSONObject, String str) {
        if (jSONObject == null || !jSONObject.has(str)) {
            return "";
        }
        try {
            return jSONObject.getString(str);
        } catch (JSONException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m23774a(JSONArray jSONArray, int i) {
        if (jSONArray != null && jSONArray.length() > 0) {
            try {
                return jSONArray.getString(i);
            } catch (JSONException e) {
                AbstractC6556rm.m24193a(e);
                return "";
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: c */
    public static Object m23792c(JSONObject jSONObject, String str) {
        try {
            if (jSONObject.has(str)) {
                return jSONObject.get(str);
            }
            return null;
        } catch (JSONException e) {
            AbstractC6556rm.m24193a(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static JSONArray m23788b(String str) {
        try {
            return new JSONArray(str);
        } catch (JSONException e) {
            AbstractC6556rm.m24193a(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static JSONObject m23789b() {
        return new JSONObject();
    }

    /* JADX INFO: renamed from: b */
    private static JSONArray m23787b(Object obj, Type type) {
        JSONArray jSONArrayM23776a = m23776a();
        if (obj != null && obj.getClass().isArray()) {
            List list = (List) obj;
            if (!list.isEmpty()) {
                Class cls = (Class) ((ParameterizedType) type).getActualTypeArguments()[0];
                for (int i = 0; i < list.size(); i++) {
                    if (AbstractC6583sl.m24509c(cls)) {
                        jSONArrayM23776a.put(list.get(i));
                    } else if (InterfaceC6253hd.class.isAssignableFrom(cls)) {
                        jSONArrayM23776a.put(m23790b(list.get(i)));
                    }
                }
            }
        }
        return jSONArrayM23776a;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m23786a(String str) {
        JSONObject jSONObjectM23793c;
        if (TextUtils.isEmpty(str) || (jSONObjectM23793c = m23793c(str)) == null) {
            return false;
        }
        return jSONObjectM23793c.keys().hasNext();
    }

    /* JADX INFO: renamed from: a */
    public static JSONArray m23780a(JSONObject jSONObject, String str) {
        if (jSONObject == null || !jSONObject.has(str)) {
            return null;
        }
        try {
            return jSONObject.getJSONArray(str);
        } catch (JSONException e) {
            AbstractC6556rm.m24193a(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static JSONObject m23790b(Object obj) {
        if (obj != null) {
            try {
                JSONObject jSONObjectM23789b = m23789b();
                List<Field> listM24508b = AbstractC6583sl.m24508b(obj.getClass());
                if (!listM24508b.isEmpty()) {
                    for (Field field : listM24508b) {
                        InterfaceC6439ng interfaceC6439ng = (InterfaceC6439ng) field.getAnnotation(InterfaceC6439ng.class);
                        if (interfaceC6439ng != null) {
                            String strKey = interfaceC6439ng.key();
                            if (AbstractC6583sl.m24509c(field.getType())) {
                                jSONObjectM23789b.put(strKey, AbstractC6583sl.m24503a(obj, field));
                            } else if (InterfaceC6253hd.class.isAssignableFrom(field.getType())) {
                                jSONObjectM23789b.put(strKey, m23790b(AbstractC6583sl.m24503a(obj, field)));
                            } else if (List.class.isAssignableFrom(field.getType())) {
                                jSONObjectM23789b.put(strKey, m23787b(AbstractC6583sl.m24503a(obj, field), field.getGenericType()));
                            } else if (field.getType().isArray()) {
                                jSONObjectM23789b.put(strKey, m23777a(AbstractC6583sl.m24503a(obj, field), field.getGenericType()));
                            }
                        }
                    }
                }
                return jSONObjectM23789b;
            } catch (JSONException unused) {
            }
        }
        return m23789b();
    }

    /* JADX INFO: renamed from: a */
    public static String m23773a(Map map) {
        JSONObject jSONObjectM23782a = m23782a(map, false);
        if (jSONObjectM23782a != null) {
            return jSONObjectM23782a.toString();
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m23782a(Map map, boolean z) {
        if (map == null) {
            return null;
        }
        try {
            if (map.isEmpty()) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                if (entry != null) {
                    String str = (String) entry.getValue();
                    if (z && !TextUtils.isEmpty(str)) {
                        jSONObject.put((String) entry.getKey(), entry.getValue());
                    } else {
                        String str2 = (String) entry.getKey();
                        if (str == null) {
                            str = "";
                        }
                        jSONObject.put(str2, str);
                    }
                }
            }
            return jSONObject;
        } catch (JSONException e) {
            AbstractC6556rm.m24193a(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static JSONArray m23776a() {
        return new JSONArray();
    }

    /* JADX INFO: renamed from: a */
    public static JSONArray m23779a(Map map, String str, String str2) {
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry entry : map.entrySet()) {
                        JSONObject jSONObject = new JSONObject();
                        if (entry != null) {
                            jSONObject.put(str, entry.getKey());
                            jSONObject.put(str2, entry.getValue());
                        }
                        jSONArray.put(jSONObject);
                    }
                    return jSONArray;
                }
            } catch (JSONException e) {
                AbstractC6556rm.m24193a(e);
            }
        }
        return m23776a();
    }

    /* JADX INFO: renamed from: a */
    public static String m23772a(Object obj) {
        return m23781a(obj, false).toString();
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m23781a(Object obj, boolean z) {
        Class<?> cls = obj.getClass();
        List<Field> listM24508b = AbstractC6583sl.m24508b(cls);
        JSONObject jSONObjectM23789b = m23789b();
        for (Field field : listM24508b) {
            InterfaceC6439ng interfaceC6439ng = (InterfaceC6439ng) field.getAnnotation(InterfaceC6439ng.class);
            if (interfaceC6439ng != null && !interfaceC6439ng.exclude()) {
                Object objM23770a = m23770a(obj, field, z);
                if (!z) {
                    jSONObjectM23789b.put(interfaceC6439ng.key(), objM23770a);
                } else if (objM23770a != null) {
                    try {
                        if (objM23770a instanceof String) {
                            if (!TextUtils.isEmpty(objM23770a.toString())) {
                                jSONObjectM23789b.put(interfaceC6439ng.key(), objM23770a);
                            }
                        } else {
                            jSONObjectM23789b.put(interfaceC6439ng.key(), objM23770a);
                        }
                    } catch (JSONException unused) {
                        AbstractC6556rm.m24195b("JsonUtil", "转json异常..." + cls.getSimpleName() + TextNode.PADDING_TEXT + field.getName());
                    }
                }
            }
        }
        return jSONObjectM23789b;
    }

    /* JADX INFO: renamed from: a */
    private static Object m23770a(Object obj, Field field, boolean z) {
        Object objM24503a = AbstractC6583sl.m24503a(obj, field);
        if (AbstractC6583sl.m24509c(field.getType())) {
            if (objM24503a != null) {
                return objM24503a;
            }
            if (String.class.isAssignableFrom(field.getType())) {
                return "";
            }
            return 0;
        }
        if (List.class.isAssignableFrom(field.getType())) {
            if (objM24503a != null) {
                List list = (List) objM24503a;
                if (!list.isEmpty()) {
                    return m23778a(list.iterator(), z);
                }
            }
            return m23776a();
        }
        if (field.getType().isArray()) {
            if (objM24503a != null) {
                Object[] objArr = (Object[]) objM24503a;
                if (objArr.length > 0) {
                    return m23778a(Arrays.asList(objArr).iterator(), z);
                }
            }
            return m23776a();
        }
        if (objM24503a instanceof AbstractC6279ib) {
            return m23781a(objM24503a, z);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static JSONArray m23778a(Iterator it, boolean z) {
        if (it == null) {
            return null;
        }
        JSONArray jSONArrayM23776a = m23776a();
        while (it.hasNext()) {
            Object next = it.next();
            if (AbstractC6583sl.m24509c(next.getClass())) {
                jSONArrayM23776a.put(next);
            } else {
                jSONArrayM23776a.put(m23781a(next, z));
            }
        }
        return jSONArrayM23776a;
    }

    /* JADX INFO: renamed from: a */
    private static void m23784a(Object obj, Field field, JSONObject jSONObject, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (AbstractC6583sl.m24509c(field.getType())) {
                if (jSONObject.opt(str) != null) {
                    AbstractC6583sl.m24505a(obj, field, jSONObject.opt(str));
                } else if (!TextUtils.isEmpty(str2)) {
                    AbstractC6583sl.m24505a(obj, field, str2);
                }
            }
            if (jSONObject.has(str)) {
                if (AbstractC6517qa.class.isAssignableFrom(field.getType())) {
                    AbstractC6583sl.m24505a(obj, field, AbstractC6583sl.m24502a((Class) field.getType(), m23791b(jSONObject, str)));
                    return;
                } else if (List.class.isAssignableFrom(field.getType())) {
                    AbstractC6583sl.m24505a(obj, field, m23775a(m23780a(jSONObject, str), field.getType(), field.getGenericType()));
                    return;
                } else {
                    if (field.getType().isArray()) {
                        AbstractC6583sl.m24505a(obj, field, m23771a(m23780a(jSONObject, str), (Class) field.getType()));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (AbstractC6517qa.class.isAssignableFrom(field.getType())) {
            AbstractC6583sl.m24505a(obj, field, AbstractC6583sl.m24502a((Class) field.getType(), jSONObject));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m23783a(AbstractC6517qa abstractC6517qa, JSONObject jSONObject) {
        if (jSONObject != null) {
            List<Field> listM24508b = AbstractC6583sl.m24508b(abstractC6517qa.getClass());
            if (listM24508b.isEmpty()) {
                return;
            }
            for (Field field : listM24508b) {
                InterfaceC6439ng interfaceC6439ng = (InterfaceC6439ng) field.getAnnotation(InterfaceC6439ng.class);
                if (interfaceC6439ng != null) {
                    m23784a(abstractC6517qa, field, jSONObject, interfaceC6439ng.key(), interfaceC6439ng.defValue());
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static Object m23771a(JSONArray jSONArray, Class cls) {
        Object objM24502a;
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        try {
            Class<?> componentType = cls.getComponentType();
            if (componentType == null) {
                return null;
            }
            int length = jSONArray.length();
            Object objNewInstance = Array.newInstance(componentType, length);
            for (int i = 0; i < length; i++) {
                if (AbstractC6583sl.m24509c(componentType)) {
                    objM24502a = jSONArray.get(i);
                } else {
                    objM24502a = AbstractC6583sl.m24502a((Class) componentType, jSONArray.getJSONObject(i));
                }
                Array.set(objNewInstance, i, objM24502a);
            }
            return objNewInstance;
        } catch (JSONException e) {
            AbstractC6556rm.m24193a(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static List m23775a(JSONArray jSONArray, Class cls, Type type) {
        List listM24504a = null;
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0 && (type instanceof ParameterizedType)) {
                    if (cls.isInterface() || Modifier.isAbstract(cls.getModifiers())) {
                        cls = ArrayList.class;
                    }
                    listM24504a = AbstractC6583sl.m24504a(cls);
                    if (listM24504a != null) {
                        Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                        Class cls2 = (Class) actualTypeArguments[0];
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            if (AbstractC6583sl.m24509c(cls2)) {
                                listM24504a.add(jSONArray.get(i));
                            } else {
                                listM24504a.add(AbstractC6583sl.m24502a(cls2, jSONArray.getJSONObject(i)));
                            }
                        }
                    }
                    return listM24504a;
                }
            } catch (JSONException e) {
                AbstractC6556rm.m24193a(e);
            }
        }
        return listM24504a;
    }

    /* JADX INFO: renamed from: a */
    private static JSONArray m23777a(Object obj, Type type) {
        JSONArray jSONArrayM23776a = m23776a();
        if (obj != null && obj.getClass().isArray()) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                Class cls = (Class) ((ParameterizedType) type).getActualTypeArguments()[0];
                for (Object obj2 : objArr) {
                    if (AbstractC6583sl.m24509c(cls)) {
                        jSONArrayM23776a.put(obj2);
                    } else if (InterfaceC6253hd.class.isAssignableFrom(cls)) {
                        jSONArrayM23776a.put(m23790b(obj2));
                    }
                }
            }
        }
        return jSONArrayM23776a;
    }

    /* JADX INFO: renamed from: a */
    public static void m23785a(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (JSONException e) {
            AbstractC6556rm.m24193a(e);
        }
    }
}
