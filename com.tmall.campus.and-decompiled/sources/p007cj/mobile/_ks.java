package p007cj.mobile;

import android.text.TextUtils;
import com.kwad.sdk.api.core.RequestParamsUtils;
import java.util.HashMap;
import java.util.List;
import p007cj.mobile.adsdk.lib.core.net.NetUtils;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _ks {
    /* JADX INFO: renamed from: _a */
    public static void m864_a(C1522_f c1522_f, List<String> list) {
        if (c1522_f == null || list == null || list.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(c1522_f.f909_r)) {
            map.put(RequestParamsUtils.USER_AGENT_KEY, c1522_f.f909_r);
            map.put("Referer", "");
        }
        NetUtils.m1157_a(list, (HashMap<String, String>) map);
        Logger.m1204d("PtgAdTrackManager", "AdTrackManager do videoImp ", list);
    }
}
