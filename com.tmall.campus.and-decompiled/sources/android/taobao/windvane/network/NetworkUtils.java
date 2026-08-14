package android.taobao.windvane.network;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class NetworkUtils {
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        r1 = r5.get(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isMainDocumentRequest(Map<String, String> map) {
        if (map == null) {
            return false;
        }
        String str = null;
        try {
            Iterator<String> it = map.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                if (next.equalsIgnoreCase("Accept")) {
                    break;
                }
            }
        } catch (Exception unused) {
        }
        return str != null && str.toLowerCase().contains("text/html");
    }
}
