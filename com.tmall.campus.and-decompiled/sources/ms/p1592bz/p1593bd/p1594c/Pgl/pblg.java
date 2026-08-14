package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.os.Build;
import com.volcengine.mobsecBiz.matrix.pgla;
import java.util.HashMap;
import kotlin.jvm.internal.ByteCompanionObject;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class pblg {
    /* JADX INFO: renamed from: a */
    private static HashMap m86522a() {
        HashMap map = new HashMap();
        map.put((String) pgla.m83695a(16777217, 0, 0L, "daf427", new byte[]{36}), Build.MODEL);
        map.put((String) pgla.m83695a(16777217, 0, 0L, "63475c", new byte[]{117}), Build.BRAND);
        map.put((String) pgla.m83695a(16777217, 0, 0L, "9b7ae4", new byte[]{123}), Build.BOARD);
        map.put((String) pgla.m83695a(16777217, 0, 0L, "9881d3", new byte[]{124}), Build.VERSION.RELEASE);
        map.put((String) pgla.m83695a(16777217, 0, 0L, "84d6f0", new byte[]{124}), Build.DISPLAY);
        map.put((String) pgla.m83695a(16777217, 0, 0L, "da352e", new byte[]{35}), Build.HARDWARE);
        map.put((String) pgla.m83695a(16777217, 0, 0L, "925f0d", new byte[]{ByteCompanionObject.MAX_VALUE}), Build.FINGERPRINT);
        return map;
    }

    /* JADX INFO: renamed from: vf */
    public static String m86523vf() {
        JSONObject jSONObject = new JSONObject();
        try {
            HashMap mapM86522a = m86522a();
            for (String str : mapM86522a.keySet()) {
                jSONObject.put(str, mapM86522a.get(str));
            }
            return jSONObject.toString();
        } catch (Throwable unused) {
            return (String) pgla.m83695a(16777217, 0, 0L, "e72018", new byte[]{111, 40});
        }
    }
}
