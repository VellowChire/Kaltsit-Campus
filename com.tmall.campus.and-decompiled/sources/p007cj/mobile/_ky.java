package p007cj.mobile;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class _ky {

    /* JADX INFO: renamed from: _a */
    public final HashMap f1732_a = new HashMap();

    /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m869_a(C1522_f c1522_f, long j) {
        Map<String, List<String>> map;
        Boolean bool;
        List<String> list;
        Map<String, List<String>> map2;
        if (j != -1) {
            String strValueOf = String.valueOf(Integer.parseInt(String.valueOf(j / 1000)));
            if (c1522_f != null && (map = c1522_f.f899_h) != null && !map.isEmpty() && ((bool = (Boolean) this.f1732_a.get(strValueOf)) == null || !bool.booleanValue())) {
                this.f1732_a.put(strValueOf, Boolean.TRUE);
                list = map.get(strValueOf);
            }
        } else if (c1522_f == null || (map2 = c1522_f.f899_h) == null || map2.isEmpty()) {
            list = null;
        } else {
            String str = (String) Collections.max(new ArrayList(map2.keySet()), new _kx());
            Boolean bool2 = (Boolean) this.f1732_a.get(str);
            if (bool2 == null || !bool2.booleanValue()) {
                this.f1732_a.put(String.valueOf(str), Boolean.TRUE);
                list = map2.get(str);
            }
        }
        _ks.m864_a(c1522_f, list);
    }
}
