package com.taobao.android;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class AliUserTrackerServiceFetcher {
    private static AliUserTrackerInterface _serviceIMP;

    private static <T> T getDefaultServiceIMP(Class<T> cls) {
        String strReplace;
        String name = cls.getName();
        if (name.endsWith("Interface")) {
            strReplace = name.replace("Interface", "Imp");
        } else {
            strReplace = name + "Imp";
        }
        try {
            Class<?> cls2 = Class.forName(strReplace);
            try {
                Method declaredMethod = cls2.getDeclaredMethod("getInstance", new Class[0]);
                if (declaredMethod != null) {
                    return (T) declaredMethod.invoke(null, new Object[0]);
                }
                return null;
            } catch (Exception e) {
                e.printStackTrace();
                try {
                    return (T) cls2.newInstance();
                } catch (Exception unused) {
                    e.printStackTrace();
                    return null;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static <T> T getAliInfrastructureService(Class<T> cls) {
        T t = (T) _serviceIMP;
        if (t != null) {
            return t;
        }
        T t2 = (T) getDefaultServiceIMP(cls);
        if (t2 != null) {
            _serviceIMP = (AliUserTrackerInterface) t2;
        }
        return t2;
    }

    public static AliUserTrackerInterface getUserTrackerService() {
        Object aliInfrastructureService = getAliInfrastructureService(AliUserTrackerInterface.class);
        if (aliInfrastructureService instanceof AliUserTrackerInterface) {
            return (AliUserTrackerInterface) aliInfrastructureService;
        }
        return null;
    }

    public static void setTrackerService(AliUserTrackerInterface aliServiceInterface) {
        _serviceIMP = aliServiceInterface;
    }
}
