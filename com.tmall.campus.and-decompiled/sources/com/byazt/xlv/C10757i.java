package com.byazt.xlv;

import android.os.SystemClock;
import com.byazt.hwu.C8183dt;
import com.byazt.hwu.C8184i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ydj.C10890g;
import com.byazt.ydj.C10892ju;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.taobao.android.tbabilitykit.TAKOpenUrlAbilityImpl;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.xlv.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1009, 73})
public class C10757i {

    /* JADX INFO: renamed from: com.byazt.xlv.i$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        boolean mo52797vf(String str, int i);
    }

    /* JADX INFO: renamed from: vf */
    public static void m52800vf() {
        GlobalParam.getInstance().getReporter().mo43014vf("zeus_stage_dex_opt", "start");
        if (GlobalParam.getInstance().isCloseBgDex2oat()) {
            return;
        }
        if ((C10890g.m53137w() || C10890g.m53138y()) && C8183dt.m37065a(Zeus.getAppApplication())) {
            GlobalParam.getInstance().getReporter().mo43014vf("zeus_stage_dex_opt", TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_METHOD_POST);
            C8184i.m37069a(new Runnable() { // from class: com.byazt.xlv.i.1
                @Override // java.lang.Runnable
                public void run() {
                    GlobalParam.getInstance().getReporter().mo43014vf("zeus_stage_dex_opt", AtomString.ATOM_exec);
                    SystemClock.sleep(GlobalParam.getInstance().getDexOptDelayTime());
                    C10757i.m52798a();
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m52798a() {
        try {
            Map<String, ?> all = C10755a.m52772vf(Zeus.getAppApplication()).getAll();
            if (all.size() > 0) {
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    ZeusLogger.m55330i(ZeusLogger.TAG_LOAD, "fullDex2oat start:" + entry.getKey());
                    if (m52799t().mo52797vf(entry.getKey(), ((Integer) entry.getValue()).intValue())) {
                        C10755a.m52772vf(Zeus.getAppApplication()).edit().remove(entry.getKey()).apply();
                        ZeusLogger.m55330i(ZeusLogger.TAG_LOAD, "fullDex2oat success:" + entry.getKey());
                        C10892ju.m53141vf().m53144a(entry.getKey(), ((Integer) entry.getValue()).intValue(), true);
                        ZeusLogger.m55330i(ZeusLogger.TAG_LOAD, "fullDex2oat markDexOptState:" + entry.getKey());
                    } else {
                        ZeusLogger.m55330i(ZeusLogger.TAG_LOAD, "fullDex2oat failed:" + entry.getKey());
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: t */
    public static vf m52799t() {
        if (C10890g.m53138y()) {
            return new C10756dt();
        }
        if (C10890g.m53137w()) {
            return new C10758t();
        }
        return new vf() { // from class: com.byazt.xlv.i.2
            @Override // com.byazt.xlv.C10757i.vf
            /* JADX INFO: renamed from: vf */
            public boolean mo52797vf(String str, int i) {
                return true;
            }
        };
    }
}
