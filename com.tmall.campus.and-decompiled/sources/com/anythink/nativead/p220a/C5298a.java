package com.anythink.nativead.p220a;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATAdMultipleLoadedListener;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.ATAdStatusInfo;
import com.anythink.core.api.ATShowConfig;
import com.anythink.core.api.BaseAd;
import com.anythink.core.common.C4520a;
import com.anythink.core.common.C4575f;
import com.anythink.core.common.p117d.C4553c;
import com.anythink.core.common.p117d.InterfaceC4551a;
import com.anythink.core.common.p121h.C4606ae;
import com.anythink.core.common.p121h.C4619ar;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p202v.C5177ah;
import com.anythink.core.common.p202v.C5203q;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.nativead.unitgroup.api.CustomNativeAdapter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.nativead.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5298a {

    /* JADX INFO: renamed from: a */
    public static final String f18977a = "a";

    /* JADX INFO: renamed from: e */
    private static Map<String, C5298a> f18978e = new ConcurrentHashMap(3);

    /* JADX INFO: renamed from: b */
    private Context f18979b;

    /* JADX INFO: renamed from: c */
    private String f18980c;

    /* JADX INFO: renamed from: d */
    private C4575f f18981d;

    /* JADX INFO: renamed from: a */
    public static C5298a m15901a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C5298a c5298a = f18978e.get(str);
        if (c5298a == null) {
            synchronized (C5298a.class) {
                if (c5298a == null) {
                    try {
                        c5298a = new C5298a(context, str);
                        f18978e.put(str, c5298a);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return c5298a;
    }

    private C5298a(Context context, String str) {
        this.f18979b = context.getApplicationContext();
        this.f18980c = str;
        this.f18981d = C4575f.m8382a(context, str, "0");
    }

    /* JADX INFO: renamed from: a */
    public final C4655c m15905a(Map<String, Object> map) {
        C4606ae c4606aeM15902b = m15902b(map);
        C4575f c4575f = this.f18981d;
        if (c4575f != null) {
            return c4575f.m8447b(this.f18979b, false, false, c4606aeM15902b);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final C4655c m15904a(ATShowConfig aTShowConfig, Map<String, Object> map) {
        String scenarioId;
        String showCustomExt;
        final C4655c c4655cM8447b = this.f18981d.m8447b(this.f18979b, false, true, m15902b(map));
        if (c4655cM8447b == null || !(c4655cM8447b.m9860f() instanceof BaseAd) || !(c4655cM8447b.m9859e() instanceof CustomNativeAdapter)) {
            return null;
        }
        C4672n detail = c4655cM8447b.m9860f().getDetail();
        C5177ah.m14333a(this.f18981d.m8459i(), detail);
        if (aTShowConfig == null) {
            scenarioId = "";
            showCustomExt = "";
        } else {
            scenarioId = aTShowConfig.getScenarioId();
            showCustomExt = aTShowConfig.getShowCustomExt();
            C5203q.m14687a(aTShowConfig.getATCustomContentResult(), detail);
        }
        detail.f13306H = scenarioId;
        detail.m10360z(showCustomExt);
        detail.f13475z = this.f18981d.m8458h();
        c4655cM8447b.m9848a(c4655cM8447b.m9856c() + 1);
        C5185d.m14395a().m14404a(new Runnable() { // from class: com.anythink.nativead.a.a.1
            @Override // java.lang.Runnable
            public final void run() {
                C4520a.m7776a().m7799a(c4655cM8447b, 5);
            }
        });
        C5177ah.m14343a(map, detail);
        C5177ah.m14341a(this.f18980c, detail);
        return c4655cM8447b;
    }

    /* JADX INFO: renamed from: b */
    private C4606ae m15902b(Map<String, Object> map) {
        C4606ae c4606ae = new C4606ae();
        c4606ae.m8892a(map);
        C4575f c4575f = this.f18981d;
        if (c4575f != null) {
            c4606ae.m8890a(c4575f.m8459i());
        }
        return c4606ae;
    }

    /* JADX INFO: renamed from: a */
    public final void m15907a(Context context, InterfaceC4551a interfaceC4551a, C4553c c4553c, ATAdMultipleLoadedListener aTAdMultipleLoadedListener, Map<String, Object> map, ATAdRequest aTAdRequest) {
        C4619ar c4619ar = new C4619ar();
        c4619ar.m9076a(context);
        c4619ar.m9077a(aTAdRequest);
        c4619ar.f12585d = c4553c;
        c4619ar.f12587f = aTAdMultipleLoadedListener;
        c4619ar.f12584c = 0;
        if (map != null) {
            try {
                c4619ar.f12588g = new HashMap(map);
            } catch (Throwable unused) {
            }
        }
        if (aTAdRequest != null) {
            c4619ar.f12593l = aTAdRequest.getATAdxBidFloorInfo();
        }
        this.f18981d.m8450b(this.f18979b, "0", this.f18980c, c4619ar, interfaceC4551a);
    }

    /* JADX INFO: renamed from: a */
    public final List<ATAdInfo> m15906a(Context context) {
        return this.f18981d.m8435a(context);
    }

    /* JADX INFO: renamed from: a */
    public final ATAdStatusInfo m15903a(Context context, Map<String, Object> map) {
        return this.f18981d.m8432a(context, map);
    }
}
