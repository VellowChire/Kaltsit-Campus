package com.ubix.ssp.p1504ad.p1509e.p1531v;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.e */
/* JADX INFO: loaded from: classes7.dex */
public class C23314e {

    /* JADX INFO: renamed from: a */
    private static final List<?> f72806a = Arrays.asList(Boolean.class, Character.class, Byte.class, Short.class, Integer.TYPE, Integer.class, Long.class, Long.TYPE, Float.class, Double.class, Void.class, String.class, Date.class, HashMap.class, Map.class);

    /* JADX INFO: renamed from: a */
    public static String m80062a(Object obj) {
        String strM80062a;
        if (obj == null) {
            return "null";
        }
        try {
            if (f72806a.contains(obj.getClass())) {
                return obj.toString();
            }
            if (obj instanceof Enum) {
                return ((Enum) obj).name();
            }
            int i = 0;
            if (obj.getClass().isArray() && !(obj instanceof int[])) {
                Object[] objArr = (Object[]) obj;
                StringBuffer stringBuffer = new StringBuffer();
                if (!(objArr instanceof String[]) || objArr.length <= 0) {
                    stringBuffer.append("[");
                } else {
                    stringBuffer.append("[\"");
                }
                while (i < objArr.length) {
                    stringBuffer.append(m80062a(objArr[i]));
                    i++;
                }
                if (!(objArr instanceof String[]) || objArr.length <= 0) {
                    stringBuffer.append("]");
                } else {
                    stringBuffer.append("\"]");
                }
                return stringBuffer.toString();
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("[");
                while (it.hasNext()) {
                    if (i > 0) {
                        stringBuffer2.append(SymbolExpUtil.SYMBOL_COMMA);
                    }
                    stringBuffer2.append(m80062a(it.next()));
                    i++;
                }
                stringBuffer2.append("]");
                return stringBuffer2.toString();
            }
            if (obj instanceof Class) {
                return obj.getClass().getName();
            }
            StringBuilder sb = new StringBuilder();
            sb.append(":{");
            Field[] declaredFields = obj.getClass().getDeclaredFields();
            int length = declaredFields.length;
            while (i < length) {
                Field field = declaredFields[i];
                if (!Modifier.isStatic(field.getModifiers())) {
                    field.setAccessible(true);
                    sb.append("\"" + field.getName() + "\"");
                    sb.append(SymbolExpUtil.SYMBOL_COLON);
                    try {
                        if (field.get(obj) instanceof String) {
                            strM80062a = "\"" + m80062a(field.get(obj)) + "\"";
                        } else {
                            strM80062a = m80062a(field.get(obj));
                        }
                        sb.append(strM80062a);
                        sb.append(SymbolExpUtil.SYMBOL_COMMA);
                    } catch (IllegalAccessException e) {
                        e = e;
                        e.printStackTrace();
                    } catch (IllegalArgumentException e2) {
                        e = e2;
                        e.printStackTrace();
                    }
                }
                i++;
            }
            sb.append(C3781i.f5608d);
            return sb.toString().replaceFirst(":\\{", "{").replaceAll(",\\}", C3781i.f5608d).replaceAll(",:", SymbolExpUtil.SYMBOL_COMMA).replaceAll("::", SymbolExpUtil.SYMBOL_COLON).replaceAll("\\[:\\{", "[{");
        } catch (SecurityException e3) {
            e3.printStackTrace();
            return "";
        }
    }
}
