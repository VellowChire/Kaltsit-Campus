package com.byazt.p794yq;

import android.text.TextUtils;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p399gv.C8075y;
import com.byazt.p481ki.C8625vf;
import com.byazt.p575oy.C9420y;
import com.byazt.p616qu.C9669vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import com.byazt.tpk.InterfaceC10146vf;
import com.byazt.xjb.C10735vf;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.yq.ju */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 737, 3})
public class C10946ju implements InterfaceC10146vf {

    /* JADX INFO: renamed from: vf */
    public static final C10946ju f50029vf = new C10946ju();

    private C10946ju() {
    }

    @Override // com.byazt.tpk.InterfaceC10146vf
    /* JADX INFO: renamed from: vf */
    public void mo49490vf(final InterfaceC7545vf interfaceC7545vf, final String str, final boolean z) {
        C8075y.m36200a(new Runnable() { // from class: com.byazt.yq.ju.1
            @Override // java.lang.Runnable
            public void run() {
                if (C10945i.m53498vf(str, 1.0d) || !z) {
                    C10946ju.this.m53499vf(interfaceC7545vf, z);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m53499vf(InterfaceC7545vf interfaceC7545vf, boolean z) {
        JSONObject jSONObject;
        try {
            JSONObject jSONObjectMo53398vf = interfaceC7545vf.mo27576vf().mo53398vf();
            if (jSONObjectMo53398vf != null) {
                String strOptString = jSONObjectMo53398vf.optString("event_extra");
                if (TextUtils.isEmpty(strOptString)) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(strOptString);
                }
                int iIncrementAndGet = C10940a.f49813a.incrementAndGet();
                jSONObject.put("stats_index", iIncrementAndGet);
                jSONObject.put("sdk_session_id", C10940a.f49818vf);
                jSONObject.put("csj_type", C9420y.m44864qa().m44920mp() ? 1 : 0);
                jSONObject.put("create_ts", System.currentTimeMillis());
                if (!TextUtils.isEmpty(C11136po.f51059g)) {
                    jSONObject.put("wrong_stats_url", C11136po.f51059g);
                }
                if (!TextUtils.isEmpty(C11136po.f51058fo)) {
                    jSONObject.put("wrong_applog_url", C11136po.f51058fo);
                }
                try {
                    jSONObject.put("device_score", Double.parseDouble(C8625vf.m39967vf().m39969vf("DeviceRate", "bytebench_value", C10735vf.m52726dt())));
                } catch (Exception unused) {
                }
                try {
                    jSONObject.put("abtest_version", C9420y.m44864qa().m44882dd());
                } catch (Exception unused2) {
                }
                if (C9420y.m44864qa().m44961w()) {
                    jSONObject.putOpt("first_of_two", 1);
                }
                jSONObjectMo53398vf.put("event_extra", jSONObject.toString());
                C9669vf c9669vf = new C9669vf(UUID.randomUUID().toString(), jSONObjectMo53398vf);
                c9669vf.m46214t((byte) 0);
                if (C10940a.f49814dt.get()) {
                    c9669vf.mo34741a((byte) 3);
                    c9669vf.mo34753vf((byte) 1);
                } else {
                    c9669vf.mo34741a((byte) 2);
                    c9669vf.mo34753vf((byte) 1);
                }
                C10940a.m53415vf(c9669vf, jSONObjectMo53398vf.optString("type"), iIncrementAndGet);
            }
        } catch (Throwable unused3) {
        }
    }
}
