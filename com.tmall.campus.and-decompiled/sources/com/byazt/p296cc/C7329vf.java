package com.byazt.p296cc;

import com.byazt.p254ad.C6963vf;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7874dt;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p376ft.InterfaceC7882y;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p755wv.C10558a;
import com.ubixnow.ooooo.ooOOO0Oo;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cc.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2466, 16})
public class C7329vf {

    /* JADX INFO: renamed from: vf */
    public StringBuffer f30972vf = new StringBuffer();

    /* JADX INFO: renamed from: a */
    public StringBuffer f30941a = new StringBuffer();

    /* JADX INFO: renamed from: t */
    public AtomicLong f30969t = new AtomicLong(0);

    /* JADX INFO: renamed from: dt */
    public AtomicLong f30946dt = new AtomicLong(0);

    /* JADX INFO: renamed from: i */
    public AtomicLong f30953i = new AtomicLong(0);

    /* JADX INFO: renamed from: w */
    public AtomicLong f30973w = new AtomicLong(0);

    /* JADX INFO: renamed from: mj */
    public AtomicLong f30959mj = new AtomicLong(0);

    /* JADX INFO: renamed from: y */
    public AtomicLong f30976y = new AtomicLong(0);

    /* JADX INFO: renamed from: g */
    public AtomicLong f30950g = new AtomicLong(0);

    /* JADX INFO: renamed from: fo */
    public AtomicLong f30949fo = new AtomicLong(0);

    /* JADX INFO: renamed from: z */
    public AtomicLong f30978z = new AtomicLong(0);

    /* JADX INFO: renamed from: l */
    public AtomicLong f30956l = new AtomicLong(0);

    /* JADX INFO: renamed from: ju */
    public AtomicLong f30955ju = new AtomicLong(0);

    /* JADX INFO: renamed from: h */
    public AtomicLong f30952h = new AtomicLong(0);

    /* JADX INFO: renamed from: lg */
    public AtomicLong f30957lg = new AtomicLong(0);

    /* JADX INFO: renamed from: qa */
    public AtomicLong f30966qa = new AtomicLong(0);

    /* JADX INFO: renamed from: cz */
    public AtomicLong f30945cz = new AtomicLong(0);

    /* JADX INFO: renamed from: jq */
    public AtomicLong f30954jq = new AtomicLong(0);

    /* JADX INFO: renamed from: tn */
    public AtomicLong f30971tn = new AtomicLong(0);

    /* JADX INFO: renamed from: c */
    public AtomicLong f30943c = new AtomicLong(0);

    /* JADX INFO: renamed from: ot */
    public AtomicLong f30962ot = new AtomicLong(0);

    /* JADX INFO: renamed from: cp */
    public AtomicLong f30944cp = new AtomicLong(0);

    /* JADX INFO: renamed from: p */
    public AtomicLong f30963p = new AtomicLong(0);

    /* JADX INFO: renamed from: e */
    public AtomicLong f30947e = new AtomicLong(0);

    /* JADX INFO: renamed from: pw */
    public AtomicLong f30965pw = new AtomicLong(0);

    /* JADX INFO: renamed from: ww */
    public AtomicLong f30974ww = new AtomicLong(0);

    /* JADX INFO: renamed from: td */
    public AtomicLong f30970td = new AtomicLong(0);

    /* JADX INFO: renamed from: yz */
    public AtomicLong f30977yz = new AtomicLong(0);

    /* JADX INFO: renamed from: mg */
    public AtomicLong f30958mg = new AtomicLong(0);

    /* JADX INFO: renamed from: gn */
    public AtomicLong f30951gn = new AtomicLong(0);

    /* JADX INFO: renamed from: n */
    public AtomicLong f30961n = new AtomicLong(0);

    /* JADX INFO: renamed from: r */
    public AtomicLong f30967r = new AtomicLong(0);

    /* JADX INFO: renamed from: s */
    public AtomicLong f30968s = new AtomicLong(0);

    /* JADX INFO: renamed from: xj */
    public AtomicLong f30975xj = new AtomicLong(0);

    /* JADX INFO: renamed from: fj */
    public AtomicLong f30948fj = new AtomicLong(0);

    /* JADX INFO: renamed from: po */
    public AtomicLong f30964po = new AtomicLong(0);

    /* JADX INFO: renamed from: ab */
    public AtomicLong f30942ab = new AtomicLong(0);

    /* JADX INFO: renamed from: mp */
    public AtomicLong f30960mp = new AtomicLong(0);

    /* JADX INFO: renamed from: vf */
    public AtomicLong m30936vf() {
        return this.f30960mp;
    }

    /* JADX INFO: renamed from: a */
    public AtomicLong m30904a() {
        return this.f30942ab;
    }

    /* JADX INFO: renamed from: t */
    public AtomicLong m30933t() {
        return this.f30964po;
    }

    /* JADX INFO: renamed from: dt */
    public AtomicLong m30909dt() {
        return this.f30948fj;
    }

    /* JADX INFO: renamed from: i */
    public AtomicLong m30917i() {
        return this.f30970td;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m30938vf(long j, InterfaceC7873a interfaceC7873a) {
        this.f30969t.getAndAdd(j);
        this.f30946dt.incrementAndGet();
        if (C6963vf.m26576vf(interfaceC7873a)) {
            this.f30955ju.incrementAndGet();
        } else {
            if (C6963vf.m26538a(interfaceC7873a)) {
                this.f30957lg.incrementAndGet();
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m30937vf(long j, InterfaceC7877i interfaceC7877i) {
        JSONObject jSONObject = new JSONObject();
        try {
            long j2 = m30914g().get();
            long j3 = 1;
            jSONObject.put("create_save_cost_ts_avg", (m30920l().get() * 1.0f) / (j2 == 0 ? 1L : j2));
            jSONObject.put("save_success_count", j2);
            long j4 = m30942y().get();
            jSONObject.put("save_upload_cost_ts_avg", (m30919ju().get() * 1.0f) / (j4 == 0 ? 1L : j4));
            jSONObject.put("will_send_count", j4);
            jSONObject.put("sdk_event_index", j);
            jSONObject.put("sdk_send_success_count", this.f30970td.get());
            jSONObject.put("all_delete_count", m30916h().get());
            jSONObject.put("success_delete_count", m30921lg().get());
            jSONObject.put("invalid_delete_count", m30930qa().get());
            jSONObject.put("will_save_count", m30908cz().get());
            jSONObject.put("will_save_show_count", m30918jq().get());
            jSONObject.put("save_success_show_count", m30935tn().get());
            jSONObject.put("will_save_click_count", m30906c().get());
            jSONObject.put("save_success_click_count", m30926ot().get());
            jSONObject.put("did_send_count", m30913fo().get());
            jSONObject.put("did_send_distinct_count", m30927p().get());
            jSONObject.put("did_send_show_count", m30910e().get());
            jSONObject.put("did_send_show_distinct_count", m30929pw().get());
            jSONObject.put("send_show_success_valid_count", m30940ww().get());
            jSONObject.put("send_show_success_invalid_count", m30915gn().get());
            jSONObject.put("did_send_click_count", m30934td().get());
            jSONObject.put("did_send_click_distinct_count", m30943yz().get());
            jSONObject.put("send_click_success_valid_count", m30922mg().get());
            jSONObject.put("send_click_success_invalid_count", m30925n().get());
            jSONObject.put("send_success_valid_count", m30907cp().get());
            long j5 = m30923mj().get();
            jSONObject.put("send_success_invalid_count", m30931r().get());
            jSONObject.put("send_fail_count", j5);
            jSONObject.put("before_save_count", m30944z().get());
            jSONObject.put("success_tm", m30909dt().get());
            jSONObject.put("queue_timeout_tm", m30933t().get());
            jSONObject.put("after_upload_tm", m30904a().get());
            jSONObject.put("quit_tm", m30936vf().get());
            long j6 = m30941xj().get();
            long j7 = m30912fj().get();
            jSONObject.put("success_request_cost_ts_avg", (m30928po().get() * 1.0f) / (j6 == 0 ? 1L : j6));
            float f = m30905ab().get() * 1.0f;
            if (j7 != 0) {
                j3 = j7;
            }
            jSONObject.put("fail_request_cost_ts_avg", f / j3);
            jSONObject.put("request_count", m30932s().get());
            jSONObject.put("request_success_count", j6);
            jSONObject.put("request_fail_count", j7);
            jSONObject.put("is_multi_process", interfaceC7877i.mo34798z());
            jSONObject.put(ooOOO0Oo.OooO, C10558a.f48139t);
            jSONObject.put("app_first_time", C10558a.f48138dt);
            jSONObject.put("fail_code_list", this.f30972vf.toString());
            jSONObject.put("delete_msg", this.f30941a.toString());
            InterfaceC7874dt interfaceC7874dtMo34785dt = interfaceC7877i.mo34785dt();
            if (interfaceC7874dtMo34785dt != null) {
                jSONObject.put("is_debug", interfaceC7874dtMo34785dt.mo34775vf());
                InterfaceC7882y interfaceC7882yMo34768l = interfaceC7874dtMo34785dt.mo34768l();
                if (interfaceC7882yMo34768l != null) {
                    jSONObject.put("is_plugin", interfaceC7882yMo34768l.mo34857y());
                }
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: w */
    public synchronized void m30939w() {
        m30919ju().set(0L);
        m30941xj().set(0L);
        m30912fj().set(0L);
        m30932s().set(0L);
        m30905ab().set(0L);
        m30928po().set(0L);
        m30931r().set(0L);
        m30907cp().set(0L);
        m30927p().set(0L);
        m30910e().set(0L);
        m30929pw().set(0L);
        m30940ww().set(0L);
        m30915gn().set(0L);
        m30934td().set(0L);
        m30943yz().set(0L);
        m30922mg().set(0L);
        m30925n().set(0L);
        m30930qa().set(0L);
        m30920l().set(0L);
        m30916h().set(0L);
        m30908cz().set(0L);
        m30918jq().set(0L);
        m30935tn().set(0L);
        m30906c().set(0L);
        m30926ot().set(0L);
        m30921lg().set(0L);
        m30913fo().set(0L);
        m30942y().set(0L);
        m30914g().set(0L);
        m30923mj().set(0L);
        m30944z().set(0L);
        m30909dt().set(0L);
        m30933t().set(0L);
        m30904a().set(0L);
        m30936vf().set(0L);
        try {
            if (this.f30972vf.length() != 0) {
                this.f30972vf.setLength(0);
            }
        } catch (Exception unused) {
        }
        try {
            if (this.f30941a.length() != 0) {
                this.f30941a.setLength(0);
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: renamed from: mj */
    public AtomicLong m30923mj() {
        return this.f30949fo;
    }

    /* JADX INFO: renamed from: y */
    public AtomicLong m30942y() {
        return this.f30973w;
    }

    /* JADX INFO: renamed from: g */
    public AtomicLong m30914g() {
        return this.f30946dt;
    }

    /* JADX INFO: renamed from: fo */
    public AtomicLong m30913fo() {
        return this.f30966qa;
    }

    /* JADX INFO: renamed from: z */
    public AtomicLong m30944z() {
        return this.f30975xj;
    }

    /* JADX INFO: renamed from: l */
    public AtomicLong m30920l() {
        return this.f30969t;
    }

    /* JADX INFO: renamed from: ju */
    public AtomicLong m30919ju() {
        return this.f30953i;
    }

    /* JADX INFO: renamed from: h */
    public AtomicLong m30916h() {
        return this.f30959mj;
    }

    /* JADX INFO: renamed from: lg */
    public AtomicLong m30921lg() {
        return this.f30976y;
    }

    /* JADX INFO: renamed from: qa */
    public AtomicLong m30930qa() {
        return this.f30950g;
    }

    /* JADX INFO: renamed from: cz */
    public AtomicLong m30908cz() {
        return this.f30978z;
    }

    /* JADX INFO: renamed from: jq */
    public AtomicLong m30918jq() {
        return this.f30956l;
    }

    /* JADX INFO: renamed from: tn */
    public AtomicLong m30935tn() {
        return this.f30955ju;
    }

    /* JADX INFO: renamed from: c */
    public AtomicLong m30906c() {
        return this.f30952h;
    }

    /* JADX INFO: renamed from: ot */
    public AtomicLong m30926ot() {
        return this.f30957lg;
    }

    /* JADX INFO: renamed from: cp */
    public AtomicLong m30907cp() {
        return this.f30974ww;
    }

    /* JADX INFO: renamed from: p */
    public AtomicLong m30927p() {
        return this.f30945cz;
    }

    /* JADX INFO: renamed from: e */
    public AtomicLong m30910e() {
        return this.f30954jq;
    }

    /* JADX INFO: renamed from: pw */
    public AtomicLong m30929pw() {
        return this.f30971tn;
    }

    /* JADX INFO: renamed from: ww */
    public AtomicLong m30940ww() {
        return this.f30943c;
    }

    /* JADX INFO: renamed from: td */
    public AtomicLong m30934td() {
        return this.f30944cp;
    }

    /* JADX INFO: renamed from: yz */
    public AtomicLong m30943yz() {
        return this.f30963p;
    }

    /* JADX INFO: renamed from: mg */
    public AtomicLong m30922mg() {
        return this.f30947e;
    }

    /* JADX INFO: renamed from: gn */
    public AtomicLong m30915gn() {
        return this.f30962ot;
    }

    /* JADX INFO: renamed from: n */
    public AtomicLong m30925n() {
        return this.f30965pw;
    }

    /* JADX INFO: renamed from: r */
    public AtomicLong m30931r() {
        return this.f30977yz;
    }

    /* JADX INFO: renamed from: s */
    public AtomicLong m30932s() {
        return this.f30958mg;
    }

    /* JADX INFO: renamed from: xj */
    public AtomicLong m30941xj() {
        return this.f30951gn;
    }

    /* JADX INFO: renamed from: fj */
    public AtomicLong m30912fj() {
        return this.f30961n;
    }

    /* JADX INFO: renamed from: po */
    public AtomicLong m30928po() {
        return this.f30967r;
    }

    /* JADX INFO: renamed from: ab */
    public AtomicLong m30905ab() {
        return this.f30968s;
    }

    /* JADX INFO: renamed from: mp */
    public StringBuffer m30924mp() {
        return this.f30972vf;
    }

    /* JADX INFO: renamed from: f */
    public StringBuffer m30911f() {
        return this.f30941a;
    }
}
