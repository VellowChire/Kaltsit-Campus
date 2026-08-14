package com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.text.Typography;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.c.g */
/* JADX INFO: loaded from: classes7.dex */
public final class C23260g {
    private C23260g() {
    }

    /* JADX INFO: renamed from: a */
    public static <T extends AbstractC23259f> String m79799a(T t) {
        StringBuilder sb;
        if (t == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            m79801a(null, t, new StringBuffer(), stringBuffer);
            return stringBuffer.toString();
        } catch (IllegalAccessException e) {
            e = e;
            sb = new StringBuilder();
            sb.append("Error printing proto: ");
            sb.append(e.getMessage());
            return sb.toString();
        } catch (InvocationTargetException e2) {
            e = e2;
            sb = new StringBuilder();
            sb.append("Error printing proto: ");
            sb.append(e.getMessage());
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m79800a(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (i == 0) {
                cCharAt = Character.toLowerCase(cCharAt);
            } else if (Character.isUpperCase(cCharAt)) {
                stringBuffer.append('_');
                cCharAt = Character.toLowerCase(cCharAt);
            }
            stringBuffer.append(cCharAt);
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    private static void m79801a(String str, Object obj, StringBuffer stringBuffer, StringBuffer stringBuffer2) throws IllegalAccessException {
        if (obj == null) {
            return;
        }
        if (!(obj instanceof AbstractC23259f)) {
            if (!(obj instanceof Map)) {
                String strM79800a = m79800a(str);
                stringBuffer2.append(stringBuffer);
                stringBuffer2.append(strM79800a);
                stringBuffer2.append(ResponseProtocolType.COMMENT);
                if (obj instanceof String) {
                    String strM79804c = m79804c((String) obj);
                    stringBuffer2.append("\"");
                    stringBuffer2.append(strM79804c);
                    stringBuffer2.append("\"");
                } else if (obj instanceof byte[]) {
                    m79802a((byte[]) obj, stringBuffer2);
                } else {
                    stringBuffer2.append(obj);
                }
                stringBuffer2.append("\n");
                return;
            }
            String strM79800a2 = m79800a(str);
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                stringBuffer2.append(stringBuffer);
                stringBuffer2.append(strM79800a2);
                stringBuffer2.append(" <\n");
                int length = stringBuffer.length();
                stringBuffer.append("  ");
                m79801a("key", entry.getKey(), stringBuffer, stringBuffer2);
                m79801a("value", entry.getValue(), stringBuffer, stringBuffer2);
                stringBuffer.setLength(length);
                stringBuffer2.append(stringBuffer);
                stringBuffer2.append(">\n");
            }
            return;
        }
        int length2 = stringBuffer.length();
        if (str != null) {
            stringBuffer2.append(stringBuffer);
            stringBuffer2.append(m79800a(str));
            stringBuffer2.append(" <\n");
            stringBuffer.append("  ");
        }
        Class<?> cls = obj.getClass();
        for (Field field : cls.getFields()) {
            int modifiers = field.getModifiers();
            String name = field.getName();
            if (!"cachedSize".equals(name) && (modifiers & 1) == 1 && (modifiers & 8) != 8 && !name.startsWith("_") && !name.endsWith("_")) {
                Class<?> type = field.getType();
                Object obj2 = field.get(obj);
                if (!type.isArray() || type.getComponentType() == Byte.TYPE) {
                    m79801a(name, obj2, stringBuffer, stringBuffer2);
                } else {
                    int length3 = obj2 == null ? 0 : Array.getLength(obj2);
                    for (int i = 0; i < length3; i++) {
                        m79801a(name, Array.get(obj2, i), stringBuffer, stringBuffer2);
                    }
                }
            }
        }
        for (Method method : cls.getMethods()) {
            String name2 = method.getName();
            if (name2.startsWith("set")) {
                String strSubstring = name2.substring(3);
                try {
                    if (((Boolean) cls.getMethod(AtomString.ATOM_has + strSubstring, new Class[0]).invoke(obj, new Object[0])).booleanValue()) {
                        m79801a(strSubstring, cls.getMethod("get" + strSubstring, new Class[0]).invoke(obj, new Object[0]), stringBuffer, stringBuffer2);
                    }
                } catch (NoSuchMethodException unused) {
                }
            }
        }
        if (str != null) {
            stringBuffer.setLength(length2);
            stringBuffer2.append(stringBuffer);
            stringBuffer2.append(">\n");
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m79802a(byte[] bArr, StringBuffer stringBuffer) {
        if (bArr == null) {
            stringBuffer.append("\"\"");
            return;
        }
        stringBuffer.append(Typography.quote);
        for (byte b : bArr) {
            int i = b & 255;
            if (i == 92 || i == 34) {
                stringBuffer.append(DinamicTokenizer.TokenESC);
            } else {
                if (i < 32 || i >= 127) {
                    stringBuffer.append(String.format("\\%03o", Integer.valueOf(i)));
                }
            }
            stringBuffer.append((char) i);
        }
        stringBuffer.append(Typography.quote);
    }

    /* JADX INFO: renamed from: b */
    private static String m79803b(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt < ' ' || cCharAt > '~' || cCharAt == '\"' || cCharAt == '\'') {
                sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    private static String m79804c(String str) {
        if (!str.startsWith("http") && str.length() > 200) {
            str = str.substring(0, 200) + "[...]";
        }
        return m79803b(str);
    }
}
