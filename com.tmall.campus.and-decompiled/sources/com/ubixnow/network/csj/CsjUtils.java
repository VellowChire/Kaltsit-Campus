package com.ubixnow.network.csj;

import com.bykv.p828vk.openvk.api.proto.Bridge;
import com.ubixnow.ooooo.o000O00O;
import com.ubixnow.ooooo.oO00o00O;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class CsjUtils {
    private static double OooO00o(Class cls, Object obj, o000O00O o000o00o) {
        double dOooO00o;
        try {
            for (Class<? super Object> superclass = obj.getClass().getSuperclass(); !(superclass instanceof Object); superclass = superclass.getSuperclass()) {
            }
        } catch (Throwable th) {
            OooO00o(th);
        }
        double d = 0.0d;
        try {
            for (Field field : cls.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj2 = field.get(obj);
                if ((obj2 instanceof List) && obj2 != null && ((List) obj2).size() > 0) {
                    for (Object obj3 : (List) obj2) {
                        if (obj3 instanceof Bridge) {
                            dOooO00o = OooO00o(obj3, o000o00o);
                            if (dOooO00o > d) {
                                d = dOooO00o;
                            }
                        } else if (obj3.getClass().getName().contains("com.bytedance.msdk")) {
                            o000o00o.csjPriceMethod = "4";
                            dOooO00o = OooO00o(obj3, o000o00o);
                            if (dOooO00o > d) {
                                d = dOooO00o;
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            o000o00o.csjPriceMethod = "3";
            OooO00o(th2);
        }
        oO00o00O.OooO0O0("---abc2:", d + "");
        return d;
    }

    private static double OooO0O0(Object obj, o000O00O o000o00o) {
        if (obj != null) {
            try {
                List<Object> listOooO0OO = OooO0OO(obj, o000o00o);
                if (listOooO0OO != null && listOooO0OO.size() != 0) {
                    for (Object obj2 : listOooO0OO) {
                        if (obj2 != null) {
                            Class<?> cls = null;
                            for (Class<?> superclass = obj2.getClass(); superclass != null && !superclass.getName().equals("java.lang.Object"); superclass = superclass.getSuperclass()) {
                                if (superclass.getSuperclass().getName().equals("java.lang.Object")) {
                                    cls = superclass;
                                }
                            }
                            if (cls != null) {
                                double dOooO00o = OooO00o(cls, obj2, o000o00o);
                                if (dOooO00o > 0.0d) {
                                    oO00o00O.OooO0O0("---abc3:", dOooO00o + "");
                                    return dOooO00o;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                return 0.0d;
            } catch (Throwable th) {
                o000o00o.csjPriceMethod = "3";
                OooO00o(th);
            }
        }
        return 0.0d;
    }

    private static List<Object> OooO0OO(Object obj, o000O00O o000o00o) {
        ArrayList arrayList = new ArrayList();
        try {
            for (Field field : obj.getClass().getDeclaredFields()) {
                field.setAccessible(true);
                Object obj2 = field.get(obj);
                if (obj2 != null) {
                    arrayList.add(obj2);
                    for (Field field2 : obj2.getClass().getDeclaredFields()) {
                        field2.setAccessible(true);
                        arrayList.add(field2.get(obj2));
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            o000o00o.csjPriceMethod = "3";
            OooO00o(th);
            return arrayList;
        }
    }

    public static double getBestPriceInCacheNew(Object obj, o000O00O o000o00o) {
        Field[] declaredFields = obj.getClass().getDeclaredFields();
        o000o00o.csjPriceMethod = "2";
        double d = 0.0d;
        for (Field field : declaredFields) {
            field.setAccessible(true);
            try {
                Object obj2 = field.get(obj);
                if (obj2 != null) {
                    double dOooO0O0 = OooO0O0(obj2, o000o00o);
                    if (dOooO0O0 > d) {
                        d = dOooO0O0;
                    }
                }
            } catch (Throwable th) {
                o000o00o.csjPriceMethod = "3";
                OooO00o(th);
            }
        }
        oO00o00O.OooO0O0("---abc4:", d + "");
        return d;
    }

    private static double OooO00o(Object obj, o000O00O o000o00o) {
        ArrayList<Field> arrayList = new ArrayList();
        OooO00o((Class) obj.getClass(), (List<Field>) arrayList, o000o00o);
        double d = 0.0d;
        for (Field field : arrayList) {
            if (field.getType() == Double.TYPE) {
                try {
                    field.setAccessible(true);
                    double dDoubleValue = ((Double) field.get(obj)).doubleValue();
                    oO00o00O.OooO0O0("---abc1:", dDoubleValue + "" + field.getName());
                    if (d <= dDoubleValue) {
                        d = dDoubleValue;
                    }
                } catch (Throwable th) {
                    o000o00o.csjPriceMethod = "3";
                    OooO00o(th);
                }
            }
        }
        return d;
    }

    private static void OooO00o(Class cls, List<Field> list, o000O00O o000o00o) {
        if (cls != null) {
            try {
                if (cls.getName().equals(Object.class.getName())) {
                    return;
                }
                Field[] declaredFields = cls.getDeclaredFields();
                if (declaredFields != null && declaredFields.length > 0) {
                    list.addAll(Arrays.asList(declaredFields));
                }
                OooO00o(cls.getSuperclass(), list, o000o00o);
            } catch (Throwable th) {
                o000o00o.csjPriceMethod = "3";
                OooO00o(th);
            }
        }
    }

    private static void OooO00o(Throwable th) {
        oO00o00O.OooO00o(th);
    }
}
