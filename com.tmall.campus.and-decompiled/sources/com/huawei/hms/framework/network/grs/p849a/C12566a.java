package com.huawei.hms.framework.network.grs.p849a;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.C12565a;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.p851c.C12587f;
import com.huawei.hms.framework.network.grs.p851c.C12594m;
import com.huawei.hms.framework.network.grs.p851c.p853b.C12582c;
import com.huawei.hms.framework.network.grs.p854d.C12603e;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.a.a */
/* JADX INFO: loaded from: classes5.dex */
public class C12566a {

    /* JADX INFO: renamed from: a */
    private static final String f53135a = "a";

    /* JADX INFO: renamed from: b */
    private Map<String, Map<String, Map<String, String>>> f53136b = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: c */
    private Map<String, Long> f53137c = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: d */
    private C12568c f53138d;

    /* JADX INFO: renamed from: e */
    private C12568c f53139e;

    /* JADX INFO: renamed from: f */
    private C12594m f53140f;

    public C12566a(C12568c c12568c, C12568c c12568c2, C12594m c12594m) {
        this.f53139e = c12568c2;
        this.f53138d = c12568c;
        this.f53140f = c12594m;
        c12594m.m56606a(this);
    }

    /* JADX INFO: renamed from: a */
    private void m56481a(GrsBaseInfo grsBaseInfo, C12567b c12567b, Context context, String str) {
        Long l = this.f53137c.get(grsBaseInfo.getGrsParasKey(false, true, context));
        if (C12603e.m56650a(l)) {
            c12567b.m56491a(2);
            return;
        }
        if (C12603e.m56651a(l, 300000L)) {
            this.f53140f.m56607a(new C12582c(grsBaseInfo, context), null, str, this.f53139e);
        }
        c12567b.m56491a(1);
    }

    /* JADX INFO: renamed from: a */
    private void m56482a(GrsBaseInfo grsBaseInfo, String str, Context context) {
        if (C12603e.m56651a(this.f53137c.get(str), 300000L)) {
            this.f53140f.m56607a(new C12582c(grsBaseInfo, context), null, null, this.f53139e);
        }
    }

    /* JADX INFO: renamed from: a */
    public C12568c m56483a() {
        return this.f53138d;
    }

    /* JADX INFO: renamed from: a */
    public String m56484a(GrsBaseInfo grsBaseInfo, String str, String str2, C12567b c12567b, Context context) {
        Map<String, String> mapM56485a = m56485a(grsBaseInfo, str, c12567b, context);
        if (mapM56485a == null) {
            return null;
        }
        return mapM56485a.get(str2);
    }

    /* JADX INFO: renamed from: a */
    public Map<String, String> m56485a(GrsBaseInfo grsBaseInfo, String str, C12567b c12567b, Context context) {
        Map<String, Map<String, String>> map = this.f53136b.get(grsBaseInfo.getGrsParasKey(false, true, context));
        if (map == null || map.isEmpty()) {
            return new HashMap();
        }
        m56481a(grsBaseInfo, c12567b, context, str);
        return map.get(str);
    }

    /* JADX INFO: renamed from: a */
    public void m56486a(GrsBaseInfo grsBaseInfo, Context context) {
        String grsParasKey = grsBaseInfo.getGrsParasKey(false, true, context);
        this.f53138d.m56498b(grsParasKey + "time", "0");
        this.f53137c.remove(grsParasKey + "time");
        this.f53136b.remove(grsParasKey);
        this.f53140f.m56608a(grsParasKey);
    }

    /* JADX INFO: renamed from: a */
    public void m56487a(GrsBaseInfo grsBaseInfo, C12587f c12587f, Context context, C12582c c12582c) {
        if (c12587f.m56589e() == 2) {
            Logger.m56461w(f53135a, "update cache from server failed");
            return;
        }
        if (c12582c.m56549d().size() != 0) {
            this.f53138d.m56498b("geoipCountryCode", c12587f.m56593i());
            this.f53138d.m56498b("geoipCountryCodetime", c12587f.m56581a());
            return;
        }
        String grsParasKey = grsBaseInfo.getGrsParasKey(false, true, context);
        this.f53138d.m56498b(grsParasKey, c12587f.m56593i());
        this.f53138d.m56498b(grsParasKey + "time", c12587f.m56581a());
        this.f53136b.put(grsParasKey, C12565a.m56469a(c12587f.m56593i()));
        this.f53137c.put(grsParasKey, Long.valueOf(Long.parseLong(c12587f.m56581a())));
    }

    /* JADX INFO: renamed from: b */
    public C12594m m56488b() {
        return this.f53140f;
    }

    /* JADX INFO: renamed from: b */
    public void m56489b(GrsBaseInfo grsBaseInfo, Context context) {
        String grsParasKey = grsBaseInfo.getGrsParasKey(false, true, context);
        String strM56494a = this.f53138d.m56494a(grsParasKey, "");
        String strM56494a2 = this.f53138d.m56494a(grsParasKey + "time", "0");
        long j = 0;
        if (!TextUtils.isEmpty(strM56494a2) && strM56494a2.matches("\\d+")) {
            try {
                j = Long.parseLong(strM56494a2);
            } catch (NumberFormatException e) {
                Logger.m56462w(f53135a, "convert urlParamKey from String to Long catch NumberFormatException.", e);
            }
        }
        this.f53136b.put(grsParasKey, C12565a.m56469a(strM56494a));
        this.f53137c.put(grsParasKey, Long.valueOf(j));
        m56482a(grsBaseInfo, grsParasKey, context);
    }

    /* JADX INFO: renamed from: c */
    public C12568c m56490c() {
        return this.f53139e;
    }
}
