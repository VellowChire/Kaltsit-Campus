package com.huawei.updatesdk.p860a.p861a.p866d;

import com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.updatesdk.a.a.d.f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12802f {

    /* JADX INFO: renamed from: a */
    private static final String f53980a = "f";

    /* JADX INFO: renamed from: a */
    public static Class m57659a(Field field) {
        int i;
        if (Map.class.isAssignableFrom(field.getType())) {
            i = 1;
        } else {
            if (!List.class.isAssignableFrom(field.getType())) {
                return null;
            }
            i = 0;
        }
        return m57660a(field, i);
    }

    /* JADX INFO: renamed from: a */
    private static Class m57660a(Field field, int i) {
        Type[] actualTypeArguments;
        Type genericType = field.getGenericType();
        if ((genericType instanceof ParameterizedType) && (actualTypeArguments = ((ParameterizedType) genericType).getActualTypeArguments()) != null && actualTypeArguments.length > i) {
            try {
                Type type = actualTypeArguments[i];
                if (type instanceof Class) {
                    return (Class) type;
                }
                String string = type.toString();
                int iIndexOf = string.indexOf("class ");
                if (iIndexOf < 0) {
                    iIndexOf = 0;
                }
                int iIndexOf2 = string.indexOf("<");
                if (iIndexOf2 < 0) {
                    iIndexOf2 = string.length();
                }
                return Class.forName(string.substring(iIndexOf, iIndexOf2));
            } catch (ClassNotFoundException e) {
                C12796a.m57642b(f53980a, "getType exception!" + e.getMessage());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static Field[] m57661a(Class cls) {
        Field[] fieldArrM57661a = cls.getSuperclass() != null ? m57661a(cls.getSuperclass()) : null;
        Field[] declaredFields = cls.getDeclaredFields();
        if (fieldArrM57661a != null && fieldArrM57661a.length > 0) {
            Field[] fieldArr = new Field[declaredFields.length + fieldArrM57661a.length];
            System.arraycopy(fieldArrM57661a, 0, fieldArr, 0, fieldArrM57661a.length);
            System.arraycopy(declaredFields, 0, fieldArr, fieldArrM57661a.length, declaredFields.length);
            declaredFields = fieldArr;
        }
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if (field.getName().indexOf("$") < 0) {
                arrayList.add(field);
            }
        }
        if (arrayList.size() == declaredFields.length) {
            return declaredFields;
        }
        Field[] fieldArr2 = new Field[arrayList.size()];
        arrayList.toArray(fieldArr2);
        return fieldArr2;
    }
}
