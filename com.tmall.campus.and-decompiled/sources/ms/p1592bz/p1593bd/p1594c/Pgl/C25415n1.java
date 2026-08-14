package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import com.taobao.accs.utl.UtilityImpl;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.n1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C25415n1 {

    /* JADX INFO: renamed from: ms.bz.bd.c.Pgl.n1$pgla */
    public static class pgla implements Comparator<Object> {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int iAbs = Math.abs(((ScanResult) obj).level);
            int iAbs2 = Math.abs(((ScanResult) obj2).level);
            if (iAbs > iAbs2) {
                return 1;
            }
            return iAbs == iAbs2 ? 0 : -1;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m86494vf(Context context) {
        int i;
        List list;
        JSONArray jSONArray = new JSONArray();
        if (context == null) {
            return jSONArray.toString();
        }
        String string = null;
        try {
            WifiManager wifiManager = (WifiManager) context.getSystemService(UtilityImpl.NET_TYPE_WIFI);
            Method declaredMethod = wifiManager.getClass().getDeclaredMethod(new String(pblr.m86547vf("6765745363616e526573756c7473")), new Class[0]);
            list = declaredMethod != null ? (List) declaredMethod.invoke(wifiManager, new Object[0]) : null;
        } catch (Throwable unused) {
        }
        if (list == null || list.size() <= 0) {
            return jSONArray.toString();
        }
        Collections.sort(list, new pgla());
        for (i = 0; i < list.size() && i < 10; i++) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("ss", C25439v1.m86599vf(((ScanResult) list.get(i)).SSID));
                jSONObject.put("bs", C25439v1.m86599vf(((ScanResult) list.get(i)).BSSID));
                jSONArray.put(jSONObject);
            } catch (JSONException unused2) {
            }
        }
        string = jSONArray.toString();
        return string == null ? "[]" : string.trim();
    }
}
