package com.byazt.p791yk;

import android.content.Context;
import android.content.Intent;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.baidu.mobads.sdk.internal.C5735bn;
import com.byazt.aka.C7006w;
import com.byazt.p376ft.C7880vf;
import com.byazt.p380fy.C7918t;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8157vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p530mv.C8998vf;
import com.byazt.p548no.C9195t;
import com.byazt.p551nt.C9226e;
import com.byazt.p551nt.C9238n;
import com.byazt.p589pn.C9501vf;
import com.byazt.p616qu.C9669vf;
import com.byazt.p670ta.C10096vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p791yk.C10915a;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.yk.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1012, 15})
public class C10921t {

    /* JADX INFO: renamed from: a */
    public static final AtomicLong f49560a = new AtomicLong(0);

    /* JADX INFO: renamed from: t */
    public static long f49561t = 0;

    /* JADX INFO: renamed from: vf */
    public static volatile boolean f49562vf = false;

    /* JADX INFO: renamed from: vf */
    public static void m53275vf() {
        f49562vf = true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m53271a() {
        return f49562vf;
    }

    /* JADX INFO: renamed from: vf */
    public static void m53279vf(Context context, JSONObject jSONObject) {
        int iM41477fj = C8155a.m36855a().m41477fj();
        C7006w.m26945vf(jSONObject, "s-adlog_pre");
        C8998vf.m42107vf(new C7880vf.vf().m34832vf(new C10918g()).m34825a(C9501vf.m45437vf(iM41477fj, iM41477fj, C5735bn.f21294e)).m34826a(C8157vf.m36867l().m36887h()).m34830vf(new C10917fo()).m34831vf(C10925z.f49734vf).m34834vf("csj_mediation").m34829vf(context).m34824a(C10096vf.m49112i()).m34836vf());
        C8998vf.m42114vf("csj_mediation", true);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53277vf(Context context, C10916dt c10916dt, Map<String, Object> map) {
        if (C8155a.m36855a().m41503p()) {
            Context context2 = context == null ? C8155a.getContext() : context;
            JSONObject jSONObject = new JSONObject();
            if (map != null) {
                try {
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                } catch (JSONException unused) {
                }
            }
            jSONObject.put("eventIndex", f49560a.getAndIncrement());
            jSONObject.put("is_main_process", C9226e.m43507vf(context));
            jSONObject.put("is_cypher_v4", C8155a.m36856vf().mo41292vf());
            if (C8157vf.m36867l().m36885g()) {
                jSONObject.put("e2e_test_flag", "1");
            }
            if (c10916dt != null) {
                c10916dt.m53256vf(UTDataCollectorNodeColumn.EVENT_ID, UUID.randomUUID().toString());
            }
            if (!f49562vf) {
                C10915a.m53230vf().m53233vf(c10916dt, jSONObject);
            } else {
                m53278vf(context2, c10916dt, C10922vf.m53283vf(c10916dt, jSONObject));
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m53276vf(Context context) {
        try {
            List<C10915a.vf> listM53231a = C10915a.m53230vf().m53231a();
            if (listM53231a != null) {
                for (C10915a.vf vfVar : listM53231a) {
                    if (vfVar != null) {
                        m53278vf(context, vfVar.m53235vf(), vfVar.m53234a());
                    }
                }
            }
            C10915a.m53230vf().m53232t();
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m53278vf(Context context, C10916dt c10916dt, JSONObject jSONObject) {
        if (C8998vf.m42116vf("csj_mediation")) {
            m53279vf(context, null);
        }
        C10920mj c10920mjM53270vf = C10920mj.m53270vf(context, c10916dt, jSONObject);
        C9195t.m43277vf(c10920mjM53270vf, true);
        C9669vf c9669vf = new C9669vf(c10920mjM53270vf.f49565vf, c10920mjM53270vf);
        c9669vf.mo34753vf((byte) 3);
        c9669vf.mo34741a((byte) 2);
        C8998vf.m42109vf(c9669vf, "csj_mediation");
    }

    /* JADX INFO: renamed from: t */
    public static void m53274t() {
        C8998vf.m42106t("csj_mediation");
    }

    /* JADX INFO: renamed from: dt */
    public static void m53272dt() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f49561t >= C3774b.f5560a) {
            if (m53271a()) {
                f49561t = jCurrentTimeMillis;
                if (C9226e.m43507vf(C8155a.getContext())) {
                    m53274t();
                    return;
                } else {
                    m53273i();
                    return;
                }
            }
            return;
        }
        C8651a.m40000a(MediationConstant.TAG, "badkground too frequently ms: " + (jCurrentTimeMillis - f49561t));
    }

    /* JADX INFO: renamed from: i */
    private static void m53273i() {
        if (C8155a.getContext() != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(C9238n.m43555vf());
                intent.setAction("com.bytedance.msdk.sdkinit.EventMultiFlushReceiver");
                intent.putExtra("b_msg_id", 1);
                C8155a.getContext().sendBroadcast(intent, C7918t.a.f33985vf);
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
    }
}
