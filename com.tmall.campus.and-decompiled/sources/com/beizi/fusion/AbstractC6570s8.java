package com.beizi.fusion;

import android.text.TextUtils;
import com.beizi.fusion.asnp.common.analyse2.base.model.AnalyseBasicReceiveLog;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.beizi.fusion.s8 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6570s8 {

    /* JADX INFO: renamed from: a */
    private static final Map f26351a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static C6367lg m24467a(AbstractC6279ib abstractC6279ib, boolean z) {
        return m24472b(abstractC6279ib, z);
    }

    /* JADX INFO: renamed from: b */
    private static C6367lg m24472b(AbstractC6279ib abstractC6279ib, boolean z) {
        InterfaceC6439ng interfaceC6439ng;
        if (abstractC6279ib == null) {
            return null;
        }
        Field[] fieldArrM24471a = m24471a(abstractC6279ib.getClass());
        C6367lg c6367lg = new C6367lg();
        for (Field field : fieldArrM24471a) {
            if (field != null && (interfaceC6439ng = (InterfaceC6439ng) field.getAnnotation(InterfaceC6439ng.class)) != null && !interfaceC6439ng.exclude()) {
                Class<?> type = field.getType();
                String strKey = interfaceC6439ng.key();
                Object objM24503a = AbstractC6583sl.m24503a(abstractC6279ib, field);
                if (!z) {
                    m24469a(c6367lg, strKey, objM24503a, type, z);
                } else if (objM24503a != null) {
                    if (!(objM24503a instanceof String)) {
                        m24469a(c6367lg, strKey, objM24503a, type, z);
                    } else if (!TextUtils.isEmpty(objM24503a.toString())) {
                        m24469a(c6367lg, strKey, objM24503a, type, z);
                    }
                }
            }
        }
        return c6367lg;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m24470a(AbstractC6283ig abstractC6283ig) {
        if (abstractC6283ig != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    OutputStreamWriter outputStreamWriter = new OutputStreamWriter(byteArrayOutputStream, StandardCharsets.UTF_8);
                    try {
                        new C6542r8().m24102a(abstractC6283ig, outputStreamWriter);
                        outputStreamWriter.close();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        return byteArray;
                    } finally {
                    }
                } finally {
                }
            } catch (IOException unused) {
            }
        }
        return new byte[0];
    }

    /* JADX INFO: renamed from: a */
    private static void m24469a(C6367lg c6367lg, String str, Object obj, Class cls, boolean z) {
        if (String.class.isAssignableFrom(cls)) {
            c6367lg.m22758a(str, obj != null ? obj.toString() : "");
            return;
        }
        if (Number.class.isAssignableFrom(cls)) {
            c6367lg.m22757a(str, obj != null ? (Number) obj : 0);
            return;
        }
        if (List.class.isAssignableFrom(cls)) {
            c6367lg.m22756a(str, m24466a(obj, z));
        } else if (cls.isArray()) {
            c6367lg.m22756a(str, m24466a(obj, z));
        } else if (AbstractC6279ib.class.isAssignableFrom(cls)) {
            c6367lg.m22756a(str, ((AbstractC6279ib) obj).getAnalyseGsonObject());
        }
    }

    /* JADX INFO: renamed from: a */
    private static C6256hg m24466a(Object obj, boolean z) {
        List listAsList;
        if (obj != null) {
            if (obj instanceof List) {
                listAsList = (List) obj;
            } else {
                listAsList = obj.getClass().isArray() ? Arrays.asList((Object[]) obj) : null;
            }
            if (listAsList != null) {
                C6256hg c6256hg = new C6256hg();
                for (Object obj2 : listAsList) {
                    if (obj2 != null) {
                        m24468a(c6256hg, obj2, obj2.getClass(), z);
                    }
                }
                return c6256hg;
            }
        }
        return new C6256hg();
    }

    /* JADX INFO: renamed from: a */
    private static void m24468a(C6256hg c6256hg, Object obj, Class cls, boolean z) {
        if (String.class.isAssignableFrom(cls)) {
            c6256hg.m21827a(obj.toString());
        } else if (Number.class.isAssignableFrom(cls)) {
            c6256hg.m21826a((Number) obj);
        } else if (obj instanceof AbstractC6279ib) {
            c6256hg.m21825a(((AbstractC6279ib) obj).getAnalyseGsonObject());
        }
    }

    /* JADX INFO: renamed from: a */
    private static Field[] m24471a(Class cls) {
        Field[] fieldArr = (Field[]) f26351a.get(cls);
        if (fieldArr != null) {
            return fieldArr;
        }
        ArrayList arrayList = new ArrayList();
        for (Class superclass = cls; superclass != null && !superclass.equals(AnalyseBasicReceiveLog.class) && !superclass.equals(Object.class); superclass = superclass.getSuperclass()) {
            arrayList.addAll(Arrays.asList(superclass.getDeclaredFields()));
        }
        Field[] fieldArr2 = (Field[]) arrayList.toArray(new Field[0]);
        f26351a.put(cls, fieldArr2);
        return fieldArr2;
    }
}
