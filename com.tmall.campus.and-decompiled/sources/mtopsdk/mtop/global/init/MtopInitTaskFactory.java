package mtopsdk.mtop.global.init;

import java.lang.reflect.Constructor;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: classes8.dex */
public class MtopInitTaskFactory {
    private static final String CUTE_MTOP_INIT_TASK = "qmtopsdk.mtop.global.init.QMtopInitTask";
    private static final String INNER_MTOP_INIT_TASK = "mtopsdk.mtop.global.init.InnerMtopInitTask";
    private static final String OPEN_MTOP_INIT_TASK = "mtopsdk.mtop.global.init.OpenMtopInitTask";
    private static final String PRODUCT_MTOP_INIT_TASK = "mtopsdk.mtop.global.init.ProductMtopInitTask";
    private static final String SSR_TOP_INIT_TASK = "mtopsdk.ssrcore.SsrMtopInitTask";
    private static final String TAG = "mtopsdk.MtopInitTaskFactory";

    public static IMtopInitTask getMtopInitTask(String str) {
        if (str == null) {
            return null;
        }
        str.hashCode();
        switch (str) {
            case "SSR":
                return newInstance(SSR_TOP_INIT_TASK);
            case "CUTE":
                return newInstance(CUTE_MTOP_INIT_TASK);
            case "OPEN":
                return newInstance(OPEN_MTOP_INIT_TASK);
            case "INNER":
                return newInstance(INNER_MTOP_INIT_TASK);
            case "PRODUCT":
                return newInstance(PRODUCT_MTOP_INIT_TASK);
            default:
                return newInstance(INNER_MTOP_INIT_TASK);
        }
    }

    public static IMtopInitTask getMtopInitTask(String str, int i) {
        if (str == null) {
            return null;
        }
        str.hashCode();
        switch (str) {
            case "SSR":
                return newInstance(SSR_TOP_INIT_TASK);
            case "CUTE":
                return newInstance(CUTE_MTOP_INIT_TASK);
            case "OPEN":
                return newInstance(OPEN_MTOP_INIT_TASK);
            case "INNER":
                return newInstance(INNER_MTOP_INIT_TASK);
            case "PRODUCT":
                return newInstance(PRODUCT_MTOP_INIT_TASK);
            default:
                if (i == 0) {
                    return newInstance(INNER_MTOP_INIT_TASK);
                }
                if (1 == i) {
                    return newInstance(OPEN_MTOP_INIT_TASK);
                }
                if (2 == i) {
                    return newInstance(PRODUCT_MTOP_INIT_TASK);
                }
                if (3 == i) {
                    return newInstance(CUTE_MTOP_INIT_TASK);
                }
                if (4 == i) {
                    return newInstance(SSR_TOP_INIT_TASK);
                }
                return newInstance(INNER_MTOP_INIT_TASK);
        }
    }

    private static IMtopInitTask newInstance(String str) {
        try {
            Constructor<?> declaredConstructor = Class.forName(str).getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            return (IMtopInitTask) declaredConstructor.newInstance(new Object[0]);
        } catch (Throwable unused) {
            TBSdkLog.m86610e(TAG, "reflect IMtopInitTask instance error.clazzName=" + str);
            return null;
        }
    }
}
