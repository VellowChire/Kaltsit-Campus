package com.smartdigimkt.p1374n4;

import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.smartdigimkt.p1338h4.AbstractC18020a;
import com.smartdigimkt.p1344i4.C18085c;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import com.smartdigimkt.sdk.api.SDMAdxSetting;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.n4.l */
/* JADX INFO: loaded from: classes6.dex */
public final class C18357l extends AbstractC18349d {

    /* JADX INFO: renamed from: a */
    public final String f68026a;

    /* JADX INFO: renamed from: b */
    public Map f68027b;

    public C18357l(String str) {
        this.f68026a = str;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: b */
    public final JSONObject mo76532b() {
        JSONObject jSONObjectM77025a = AbstractC18020a.m77025a(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED);
        try {
            jSONObjectM77025a.put("app_id", C19229g.m78213f().m78214a());
            jSONObjectM77025a.put(C4902f.f15217bn, this.f68026a);
            jSONObjectM77025a.put("session_id", C19229g.m78213f().m78223b(this.f68026a));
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
            Map map = this.f68027b;
            if (map != null && !map.isEmpty()) {
                jSONObjectM77025a.put("cached", new JSONObject((Map<?, ?>) this.f68027b));
            }
            if (C19229g.m78213f().f70884s.f65167b != null) {
                jSONObjectM77025a.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.EXCLUDE_OFFER, C19229g.m78213f().f70884s.f65167b);
            }
            jSONObjectM77025a.put("exclude_myofferid", new JSONArray());
            jSONObjectM77025a.put("deny", AbstractC19244h.m78295q(C19229g.m78213f().m78225d()));
            if (C19229g.m78213f().m78230j()) {
                C19229g.m78213f().f70856B.fillRequestParam(jSONObjectM77025a);
            }
            jSONObjectM77025a.put("is_mo", 1);
            if (SDMAdxSetting.getInstance().isAdxNetworkMode(this.f68026a)) {
                jSONObjectM77025a.put(C4902f.f15211bh, 1);
            }
        } catch (Throwable unused) {
        }
        return jSONObjectM77025a;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: c */
    public final int mo76533c() {
        return MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: d */
    public final List mo77362d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C4559i.ab.f11308a);
        return arrayList;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: f */
    public final C18085c mo76535f() {
        String str = this.f68026a;
        C18085c c18085c = new C18085c();
        c18085c.f67094a = C4875g.f14986a;
        c18085c.f67095b = str;
        return c18085c;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: j */
    public final int mo76538j() {
        return 1;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: k */
    public final String mo76539k() {
        String str;
        C19181a c19181aM78058a = C19111d.m78055c().m78058a();
        if (c19181aM78058a != null && !TextUtils.isEmpty(c19181aM78058a.f70663f0)) {
            str = c19181aM78058a.f70663f0;
        } else {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        C19229g.m78213f().getClass();
        return "https://adx-strategy-api-cn.statisticslinks.com/sdk/pl_strategy";
    }
}
