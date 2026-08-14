package mtopsdk.mtop.intf;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import mtopsdk.mtop.intf.Mtop;

/* JADX INFO: loaded from: classes8.dex */
public class MtopAccountSiteUtils {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static ConcurrentMap<String, String> siteMap = new ConcurrentHashMap();

    public static String getInstanceId(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return siteMap.get(str);
    }

    public static boolean bindInstanceId(@NonNull String str) {
        return bindInstanceId(Mtop.InterfaceC25476Id.INNER, str);
    }

    public static boolean bindInstanceId(@NonNull String str, @NonNull String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && Mtop.getMtopInstance(str) != null && !siteMap.containsKey(str2)) {
            synchronized (MtopAccountSiteUtils.class) {
                try {
                    if (!siteMap.containsKey(str2)) {
                        siteMap.put(str2, str);
                        return true;
                    }
                } finally {
                }
            }
        }
        return false;
    }
}
