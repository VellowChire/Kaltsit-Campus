package com.huawei.hms.framework.network.grs.p851c;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.C12565a;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.p849a.C12566a;
import com.huawei.hms.framework.network.grs.p849a.C12568c;
import com.huawei.hms.framework.network.grs.p851c.p853b.C12582c;
import com.huawei.hms.framework.network.grs.p854d.C12603e;
import org.json.JSONException;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.c.c */
/* JADX INFO: loaded from: classes5.dex */
public class C12584c {

    /* JADX INFO: renamed from: a */
    private Context f53181a;

    /* JADX INFO: renamed from: b */
    private GrsBaseInfo f53182b;

    /* JADX INFO: renamed from: c */
    private C12566a f53183c;

    public C12584c(Context context, C12566a c12566a, GrsBaseInfo grsBaseInfo) {
        this.f53181a = context;
        this.f53182b = grsBaseInfo;
        this.f53183c = c12566a;
    }

    /* JADX INFO: renamed from: a */
    public String m56558a(boolean z) {
        String strM56609a;
        String strM56468a = C12565a.m56468a(this.f53183c.m56483a().m56494a("geoipCountryCode", ""), "geoip.countrycode", "ROOT");
        Logger.m56457i("GeoipCountry", "geoIpCountry is: " + strM56468a);
        String strM56494a = this.f53183c.m56483a().m56494a("geoipCountryCodetime", "0");
        long j = 0;
        if (!TextUtils.isEmpty(strM56494a) && strM56494a.matches("\\d+")) {
            try {
                j = Long.parseLong(strM56494a);
            } catch (NumberFormatException e) {
                Logger.m56462w("GeoipCountry", "convert urlParamKey from String to Long catch NumberFormatException.", e);
            }
        }
        if (TextUtils.isEmpty(strM56468a) || C12603e.m56650a(Long.valueOf(j))) {
            C12582c c12582c = new C12582c(this.f53182b, this.f53181a);
            c12582c.m56546a("geoip.countrycode");
            C12568c c12568cM56490c = this.f53183c.m56490c();
            if (c12568cM56490c != null) {
                try {
                    strM56609a = C12595n.m56609a(c12568cM56490c.m56494a("services", ""), c12582c.m56548c());
                } catch (JSONException e2) {
                    Logger.m56462w("GeoipCountry", "getGeoipCountry merge services occure jsonException.", e2);
                    strM56609a = null;
                }
                if (!TextUtils.isEmpty(strM56609a)) {
                    c12568cM56490c.m56498b("services", strM56609a);
                }
            }
            if (z) {
                C12587f c12587fM56605a = this.f53183c.m56488b().m56605a(c12582c, "geoip.countrycode", c12568cM56490c);
                if (c12587fM56605a != null) {
                    strM56468a = C12565a.m56468a(c12587fM56605a.m56593i(), "geoip.countrycode", "ROOT");
                }
                Logger.m56457i("GeoipCountry", "sync request to query geoip.countrycode is:" + strM56468a);
            } else {
                Logger.m56457i("GeoipCountry", "async request to query geoip.countrycode");
                this.f53183c.m56488b().m56607a(c12582c, null, "geoip.countrycode", c12568cM56490c);
            }
        }
        return strM56468a;
    }
}
