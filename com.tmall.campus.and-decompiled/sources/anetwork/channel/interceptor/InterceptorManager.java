package anetwork.channel.interceptor;

import androidx.core.util.Pair;
import anet.channel.util.ALog;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class InterceptorManager {
    public static final CopyOnWriteArrayList<Interceptor> interceptors = new CopyOnWriteArrayList<>();
    public static Interceptor securityInterceptor = null;
    public static Interceptor privacyInterceptor = null;

    public static void addInterceptor(Interceptor interceptor) {
        CopyOnWriteArrayList<Interceptor> copyOnWriteArrayList = interceptors;
        if (copyOnWriteArrayList.contains(interceptor) || interceptor == null) {
            return;
        }
        copyOnWriteArrayList.add(interceptor);
        boolean zContains = interceptor.toString().toLowerCase().contains("security");
        boolean zContains2 = interceptor.toString().toLowerCase().contains("aliprivacyext");
        if (zContains) {
            securityInterceptor = interceptor;
        }
        if (zContains2) {
            privacyInterceptor = interceptor;
        }
        ALog.m356e("anet.InterceptorManager", "[Interceptor] addInterceptor", null, "interceptors", copyOnWriteArrayList.toString(), "securityInterceptor", securityInterceptor, "privacyInterceptor", privacyInterceptor);
    }

    public static Pair<Integer, Interceptor> getInterceptor(int i, long j) {
        Interceptor interceptor;
        while (true) {
            CopyOnWriteArrayList<Interceptor> copyOnWriteArrayList = interceptors;
            if (i < copyOnWriteArrayList.size()) {
                interceptor = copyOnWriteArrayList.get(i);
                if (((2 & j) == 0 || interceptor != privacyInterceptor) && ((1 & j) == 0 || interceptor != securityInterceptor)) {
                    break;
                }
                i++;
            } else {
                return new Pair<>(Integer.valueOf(i), null);
            }
        }
        return new Pair<>(Integer.valueOf(i), interceptor);
    }

    public static void removeInterceptor(Interceptor interceptor) {
        CopyOnWriteArrayList<Interceptor> copyOnWriteArrayList = interceptors;
        if (copyOnWriteArrayList.contains(interceptor)) {
            copyOnWriteArrayList.remove(interceptor);
        }
    }

    public static int getSize() {
        return interceptors.size();
    }
}
