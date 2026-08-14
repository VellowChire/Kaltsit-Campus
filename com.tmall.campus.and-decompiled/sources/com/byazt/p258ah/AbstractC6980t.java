package com.byazt.p258ah;

import android.content.Context;
import android.os.Process;
import com.byazt.aze.C7138lg;
import com.byazt.aze.C7142vf;
import com.byazt.bhj.C7238vf;
import com.byazt.p348ek.C7638dt;
import com.byazt.p581pe.C9454y;
import com.byazt.p581pe.EnumC9451t;
import com.byazt.p581pe.InterfaceC9449i;
import com.byazt.p581pe.InterfaceC9452vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.p1274qq.p1275e.ads.nativ.NativeUnifiedADAppInfoImpl;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ah.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 110, 15})
public abstract class AbstractC6980t {

    /* JADX INFO: renamed from: a */
    public Context f28237a;

    /* JADX INFO: renamed from: dt */
    public C6976a f28238dt;

    /* JADX INFO: renamed from: i */
    public C6977dt f28239i;

    /* JADX INFO: renamed from: t */
    public InterfaceC9449i f28240t = C9454y.m45125vf().m33118t();

    /* JADX INFO: renamed from: vf */
    public EnumC9451t f28241vf;

    /* JADX INFO: renamed from: a */
    public boolean m26738a() {
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m26741vf() {
        return true;
    }

    public AbstractC6980t(EnumC9451t enumC9451t, Context context, C6976a c6976a, C6977dt c6977dt) {
        this.f28241vf = enumC9451t;
        this.f28237a = context;
        this.f28238dt = c6976a;
        this.f28239i = c6977dt;
    }

    /* JADX INFO: renamed from: vf */
    public C7238vf mo26735vf(C7238vf c7238vf) {
        if (c7238vf == null) {
            c7238vf = new C7238vf();
        }
        m26737a(c7238vf);
        m26736i(c7238vf);
        return c7238vf;
    }

    /* JADX INFO: renamed from: a */
    public void m26737a(C7238vf c7238vf) {
        C6976a c6976a;
        if (m26738a() && (c6976a = this.f28238dt) != null) {
            c7238vf.m29899vf(c6976a);
        }
        c7238vf.m29898vf(C9454y.m45127w());
        C6976a c6976a2 = this.f28238dt;
        c7238vf.m29906vf("is_background", Boolean.valueOf((c6976a2 == null || !c6976a2.m26725t()) && !C7142vf.m29214vf(this.f28237a)));
        c7238vf.m29906vf("pid", Integer.valueOf(Process.myPid()));
        c7238vf.m29906vf("battery", Integer.valueOf(this.f28239i.m26730vf()));
        c7238vf.m29903vf(this.f28240t.mo41353i());
        c7238vf.m29895a(C9454y.m45121g());
        c7238vf.m29897vf(C9454y.m45120fo(), C9454y.m45129z());
        c7238vf.m29902vf(this.f28240t.mo41357w());
        c7238vf.m29904vf(C7138lg.m29191vf(this.f28237a));
        if (m26741vf()) {
            m26739dt(c7238vf);
        }
        c7238vf.m29901vf(this.f28240t.mo41352dt());
        String strM45123mj = C9454y.m45123mj();
        if (strM45123mj != null) {
            c7238vf.m29906vf("business", strM45123mj);
        }
        if (C9454y.m45128y()) {
            c7238vf.m29906vf("is_mp", (Object) 1);
        }
        c7238vf.m29896t(C9454y.m45118a().m45104vf());
        c7238vf.m29906vf("crash_uuid", UUID.randomUUID().toString());
    }

    /* JADX INFO: renamed from: t */
    public void m26740t(C7238vf c7238vf) {
        Map<String, Object> mapM33119vf = C9454y.m45125vf().m33119vf();
        if (mapM33119vf == null) {
            return;
        }
        if (mapM33119vf.containsKey("app_version")) {
            c7238vf.m29906vf("crash_version", mapM33119vf.get("app_version"));
        }
        if (mapM33119vf.containsKey(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME)) {
            c7238vf.m29906vf("app_version", mapM33119vf.get(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME));
        }
        if (mapM33119vf.containsKey("version_code")) {
            try {
                c7238vf.m29906vf("crash_version_code", Integer.valueOf(Integer.parseInt(mapM33119vf.get("version_code").toString())));
            } catch (Exception unused) {
                c7238vf.m29906vf("crash_version_code", mapM33119vf.get("version_code"));
            }
        }
        if (mapM33119vf.containsKey("update_version_code")) {
            try {
                c7238vf.m29906vf("crash_update_version_code", Integer.valueOf(Integer.parseInt(mapM33119vf.get("update_version_code").toString())));
            } catch (Exception unused2) {
                c7238vf.m29906vf("crash_update_version_code", mapM33119vf.get("update_version_code"));
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m26736i(C7238vf c7238vf) {
        List<InterfaceC9452vf> listM45103vf = C9454y.m45118a().m45103vf(this.f28241vf);
        if (listM45103vf != null) {
            JSONObject jSONObject = new JSONObject();
            Iterator<InterfaceC9452vf> it = listM45103vf.iterator();
            while (it.hasNext()) {
                Map<? extends String, ? extends String> mapM45117vf = it.next().m45117vf(this.f28241vf);
                if (mapM45117vf != null) {
                    try {
                        for (String str : mapM45117vf.keySet()) {
                            jSONObject.put(str, mapM45117vf.get(str));
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
            c7238vf.m29906vf("custom", jSONObject);
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m26739dt(C7238vf c7238vf) {
        c7238vf.m29894a(C7638dt.m33095vf(C9454y.m45122i().m33089dt(), C9454y.m45122i().m33090i()));
    }
}
