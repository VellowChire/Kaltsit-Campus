package com.smartdigimkt.p1374n4;

import android.text.TextUtils;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.anythink.core.p109c.p110a.C4502a;
import com.anythink.core.p215e.C5273l;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1274qq.p1275e.comm.managers.setting.GlobalSetting;
import com.smartdigimkt.p1290a3.C17487a;
import com.smartdigimkt.p1312d4.C17723a;
import com.smartdigimkt.p1318e3.C17795b;
import com.smartdigimkt.p1338h4.AbstractC18020a;
import com.smartdigimkt.p1344i4.C18085c;
import com.smartdigimkt.p1349j3.C18107a;
import com.smartdigimkt.p1373n3.C18345a;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1430w4.C19185e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19240d;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import com.smartdigimkt.sdk.api.SDMAdxSetting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.n4.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C18350e extends AbstractC18349d {

    /* JADX INFO: renamed from: a */
    public final String f68008a;

    /* JADX INFO: renamed from: b */
    public final C19185e f68009b;

    /* JADX INFO: renamed from: c */
    public final String f68010c;

    /* JADX INFO: renamed from: d */
    public final String f68011d;

    /* JADX INFO: renamed from: e */
    public final String f68012e;

    public C18350e(String str, C19185e c19185e, List list) {
        this.f68011d = "";
        this.f68012e = "";
        this.f68008a = str;
        this.f68009b = c19185e;
        try {
            JSONArray jSONArray = new JSONArray();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put((JSONObject) it.next());
                }
            }
            this.f68010c = AbstractC19240d.m78248a(jSONArray.toString().getBytes());
            this.f68011d = AbstractC19240d.m78248a(c19185e.f70699B.getBytes());
            JSONObject jSONObject = new JSONObject();
            try {
                C18345a.m77359a(C19229g.m78213f().m78225d()).m77360a(jSONObject);
            } catch (Throwable unused) {
            }
            this.f68012e = AbstractC19240d.m78248a(jSONObject.toString().getBytes());
        } catch (Throwable unused2) {
        }
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: c */
    public final int mo76533c() {
        return MediaPlayer.MEDIA_PLAYER_OPTION_HIJACK_EXIT;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: d */
    public final List mo77362d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C4559i.ab.f11308a);
        return arrayList;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: g */
    public final JSONObject mo77361g() {
        return AbstractC18020a.m77026a(MediaPlayer.MEDIA_PLAYER_OPTION_HIJACK_EXIT, mo77362d());
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: i */
    public final String mo76537i() {
        String string = mo76532b().toString();
        String string2 = mo77361g().toString();
        HashMap map = new HashMap();
        String strM78249b = AbstractC19240d.m78249b(string);
        String strM78249b2 = AbstractC19240d.m78249b(string2);
        map.put("p", strM78249b);
        map.put(C4902f.f15121X, strM78249b2);
        map.put(C5273l.a.f18766j, this.f68010c);
        map.put("request_id", this.f68008a);
        C19185e c19185e = this.f68009b;
        int i = c19185e != null ? c19185e.f70698A : 0;
        if (i > 0) {
            map.put("hb_size", Integer.valueOf(i));
        }
        map.put(C5273l.a.f18650S, this.f68011d);
        if (C19229g.m78213f().f70884s.f65167b != null) {
            map.put(C4502a.f10680c, AbstractC19240d.m78249b(C19229g.m78213f().f70884s.f65167b.toString()));
        }
        if (C19229g.m78213f().m78231k() && C19229g.m78213f().f70857C) {
            map.put("debug", 1);
        }
        if (!TextUtils.isEmpty(this.f68012e)) {
            map.put(C4902f.f15213bj, this.f68012e);
        }
        Set<String> setKeySet = map.keySet();
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : setKeySet) {
                jSONObject.put(str, map.get(str));
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        } catch (OutOfMemoryError unused2) {
            System.gc();
            return null;
        }
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: j */
    public final int mo76538j() {
        return 1;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: k */
    public final String mo76539k() {
        C19181a c19181aM78058a = C19111d.m78055c().m78058a();
        C18107a c18107a = c19181aM78058a != null ? c19181aM78058a.f70635F : null;
        String str = c18107a != null ? c18107a.f67137b : "";
        return TextUtils.isEmpty(str) ? "https://adx-bj.statisticslinks.com/bid" : str;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: b */
    public final JSONObject mo76532b() {
        JSONObject jSONObject;
        JSONObject jSONObjectM77025a = AbstractC18020a.m77025a(MediaPlayer.MEDIA_PLAYER_OPTION_HIJACK_EXIT);
        C19185e c19185e = this.f68009b;
        String str = c19185e != null ? c19185e.f70706e : "";
        try {
            jSONObjectM77025a.put("app_id", C19229g.m78213f().m78214a());
            jSONObjectM77025a.put(C4902f.f15217bn, str);
            jSONObjectM77025a.put("session_id", C19229g.m78213f().m78223b(str));
            String strM78228h = C19229g.m78213f().m78228h();
            if (!TextUtils.isEmpty(strM78228h)) {
                jSONObjectM77025a.put("sy_id", strM78228h);
            }
            String strM78224c = C19229g.m78213f().m78224c();
            if (TextUtils.isEmpty(strM78224c)) {
                String strM78229i = C19229g.m78213f().m78229i();
                C19229g c19229gM78213f = C19229g.m78213f();
                c19229gM78213f.f70890y = strM78229i;
                AbstractC19261y.m78365a(c19229gM78213f.f70868c, C4570t.b.f11861g, C4570t.a.f11815C, strM78229i);
                jSONObjectM77025a.put("bk_id", strM78229i);
            } else {
                jSONObjectM77025a.put("bk_id", strM78224c);
            }
            jSONObjectM77025a.put("deny", AbstractC19244h.m78295q(C19229g.m78213f().m78225d()));
            C17487a.m76478a().getClass();
            jSONObjectM77025a.put("misk_spt", -1);
            C17487a.m76478a().getClass();
            jSONObjectM77025a.put("misk_pt_det", "");
            AbstractC18020a.m77028a(jSONObjectM77025a);
            C19185e c19185e2 = this.f68009b;
            if (c19185e2 != null && (jSONObject = c19185e2.f70725x) != null) {
                jSONObjectM77025a.put(C5273l.a.f18685aa, jSONObject);
            }
            if (SDMAdxSetting.getInstance().isAdxNetworkMode(str)) {
                jSONObjectM77025a.put(C4902f.f15211bh, 1);
            }
            boolean z = false;
            try {
                C17723a c17723a = C19229g.m78213f().f70882q;
                if (c17723a != null) {
                    z = c17723a.f65609b;
                }
            } catch (Throwable unused) {
            }
            C19181a c19181aM78058a = C19111d.m78055c().m78058a();
            jSONObjectM77025a.put(GlobalSetting.COPPA, (c19181aM78058a.f70637H == 2 && z) ? 1 : 2);
            jSONObjectM77025a.put(GlobalSetting.CCPA, c19181aM78058a.f70636G == 3 ? 1 : 2);
            jSONObjectM77025a.put("bid_ver", 1);
            C17795b c17795bM78226e = C19229g.m78213f().m78226e();
            if (c17795bM78226e != null) {
                c17795bM78226e.fillRequestDataForDl(jSONObjectM77025a);
            }
        } catch (Throwable unused2) {
        }
        return jSONObjectM77025a;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: f */
    public final C18085c mo76535f() {
        C18085c c18085c = new C18085c();
        c18085c.f67094a = C4875g.f14994i;
        return c18085c;
    }
}
