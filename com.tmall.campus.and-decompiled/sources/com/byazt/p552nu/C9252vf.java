package com.byazt.p552nu;

import com.byazt.eoy.InterfaceC7666a;
import com.byazt.eoy.InterfaceC7667t;
import com.byazt.eoy.InterfaceC7668vf;
import com.byazt.p462jk.C8528vf;
import com.byazt.p516mc.InterfaceC8898dt;
import com.byazt.p516mc.InterfaceC8901vf;
import com.byazt.p582pf.C9455vf;
import com.byazt.p632rn.C9785vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p678tk.C10124t;
import com.byazt.p753wt.C10552vf;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.nu.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1545, 16})
public class C9252vf {

    /* JADX INFO: renamed from: a */
    public static volatile C9252vf f41062a;

    /* JADX INFO: renamed from: vf */
    public Map<String, InterfaceC7668vf> f41063vf = new HashMap();

    private C9252vf() {
    }

    /* JADX INFO: renamed from: vf */
    public static C9252vf m43644vf() {
        if (f41062a != null) {
            return f41062a;
        }
        synchronized (C9252vf.class) {
            try {
                if (f41062a != null) {
                    return f41062a;
                }
                C9252vf c9252vf = new C9252vf();
                f41062a = c9252vf;
                return c9252vf;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m43646vf(String str, InterfaceC7668vf interfaceC7668vf) {
        this.f41063vf.put(str, interfaceC7668vf);
    }

    /* JADX INFO: renamed from: vf */
    public void m43647vf(String str, C10552vf c10552vf, InterfaceC8901vf interfaceC8901vf) {
        InterfaceC7668vf interfaceC7668vf = this.f41063vf.get(str);
        if (interfaceC7668vf == null || c10552vf == null) {
            return;
        }
        Map<String, Object> mapM51532vf = c10552vf.m51532vf();
        InterfaceC8898dt interfaceC8898dtM51529i = c10552vf.m51529i();
        if (interfaceC8898dtM51529i != null) {
            Map<String, Object> mapM45131vf = C9455vf.m45130vf().m45131vf(String.valueOf(interfaceC8898dtM51529i.hashCode()));
            mapM51532vf.putAll(mapM45131vf);
            mapM45131vf.clear();
        }
        if (c10552vf.m51540y() != null && c10552vf.m51540y().m49316dt() && !C10124t.m49307vf(c10552vf.m51540y().m49320t(), c10552vf.m51531t(), c10552vf.m51532vf())) {
            c10552vf.m51527a(mapM51532vf, new C9785vf(7599999, "条件不满足"));
            return;
        }
        C8528vf c8528vfM39106vf = C8528vf.m39106vf();
        InterfaceC7668vf interfaceC7668vfM39109vf = c8528vfM39106vf.m39109vf(interfaceC7668vf);
        HashMap map = new HashMap();
        if (m43645vf(c10552vf.m51525a())) {
            map.putAll(c10552vf.m51525a());
        }
        if (m43645vf(mapM51532vf)) {
            map.putAll(mapM51532vf);
        }
        c8528vfM39106vf.m39110vf(interfaceC7668vfM39109vf, map);
        if (interfaceC7668vfM39109vf instanceof InterfaceC7667t) {
            ((InterfaceC7667t) interfaceC7668vfM39109vf).mo33290vf(c10552vf.m51525a(), c10552vf.m51532vf(), c10552vf);
        } else if (interfaceC7668vfM39109vf instanceof InterfaceC7666a) {
            ((InterfaceC7666a) interfaceC7668vfM39109vf).mo33290vf(c10552vf.m51525a(), c10552vf.m51532vf(), c10552vf);
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m43645vf(Map map) {
        return (map == null || map.isEmpty()) ? false : true;
    }
}
