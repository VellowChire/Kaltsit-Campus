package com.byazt.p480kh;

import android.content.Context;
import android.view.View;
import com.ali.user.mobile.login.action.LoginResActions;
import com.anythink.core.common.p119f.C4582g;
import com.byazt.p271az.C7063c;
import com.byazt.p271az.C7071dt;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7109r;
import com.byazt.p271az.C7119w;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9389a;
import com.byazt.p575oy.C9390c;
import com.byazt.p587pl.C9488fo;
import com.byazt.p662ss.InterfaceC10003mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p759wz.C10635y;
import com.byazt.p817zn.C11124i;
import com.byazt.uwb.InterfaceC10281mj;
import com.byazt.xlh.InterfaceC10751t;
import com.byazt.yej.InterfaceC10902a;
import com.byazt.yej.InterfaceC10903vf;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kh.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, LoginResActions.LoginFailCode.FORBID_BACKGROUND_EXCEPTION, 15})
public class C8613t {

    /* JADX INFO: renamed from: a */
    public Context f38202a;

    /* JADX INFO: renamed from: i */
    public InterfaceC10903vf f38205i;

    /* JADX INFO: renamed from: t */
    public AbstractC8614vf f38207t;

    /* JADX INFO: renamed from: vf */
    public C7088k f38208vf;

    /* JADX INFO: renamed from: dt */
    public boolean f38203dt = true;

    /* JADX INFO: renamed from: w */
    public boolean f38209w = false;

    /* JADX INFO: renamed from: mj */
    public int f38206mj = 0;

    /* JADX INFO: renamed from: y */
    public boolean f38210y = false;

    /* JADX INFO: renamed from: g */
    public int f38204g = -1;

    public C8613t(Context context, C7088k c7088k) {
        this.f38202a = context;
        this.f38208vf = c7088k;
    }

    /* JADX INFO: renamed from: vf */
    public void m39926vf(AbstractC8614vf abstractC8614vf) {
        m39927vf(abstractC8614vf, this.f38208vf);
    }

    /* JADX INFO: renamed from: vf */
    public void m39927vf(AbstractC8614vf abstractC8614vf, InterfaceC10281mj interfaceC10281mj) {
        this.f38207t = abstractC8614vf;
        if (abstractC8614vf == null) {
            return;
        }
        abstractC8614vf.m39936vf(this.f38202a);
        abstractC8614vf.m39937vf(interfaceC10281mj);
        abstractC8614vf.m39938vf(this.f38203dt);
    }

    /* JADX INFO: renamed from: vf */
    public void m39930vf(boolean z) {
        this.f38203dt = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m39928vf(InterfaceC10903vf interfaceC10903vf) {
        this.f38205i = interfaceC10903vf;
    }

    /* JADX INFO: renamed from: a */
    public void m39919a(boolean z) {
        this.f38209w = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m39924vf(int i) {
        this.f38206mj = i;
    }

    /* JADX INFO: renamed from: a */
    public void m39918a(int i) {
        this.f38204g = i;
    }

    /* JADX INFO: renamed from: t */
    public void m39922t(boolean z) {
        this.f38210y = z;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m39920dt(boolean z) {
        AbstractC8614vf abstractC8614vf = this.f38207t;
        if (abstractC8614vf == null) {
            return true;
        }
        abstractC8614vf.m39934a(z || this.f38210y);
        AbstractC8614vf abstractC8614vf2 = this.f38207t;
        if (abstractC8614vf2 instanceof C8610a) {
            C8610a c8610a = (C8610a) abstractC8614vf2;
            c8610a.m39898t(this.f38209w);
            c8610a.m39900vf(this.f38206mj);
        }
        int i = this.f38204g;
        if (i == 1) {
            this.f38207t.f38223dt = 4;
            return true;
        }
        if (i == 0) {
            return false;
        }
        return this.f38207t.m39939vf();
    }

    /* JADX INFO: renamed from: vf */
    public void m39929vf(String str, InterfaceC10902a interfaceC10902a) {
        if (this.f38208vf == null) {
            return;
        }
        m39910vf((C7071dt) null, str, interfaceC10902a);
    }

    /* JADX INFO: renamed from: vf */
    public void m39925vf(C7071dt c7071dt, final String str, final String str2, final InterfaceC10902a interfaceC10902a) {
        C7088k c7088k = this.f38208vf;
        if (c7088k == null) {
            return;
        }
        if (c7071dt != null || c7088k.m28541zn() != 2 || (this.f38207t instanceof C8612i)) {
            m39910vf(c7071dt, str, interfaceC10902a);
        } else {
            C10182i.m49719a(new AbstractRunnableC10183mj("tt_download_check") { // from class: com.byazt.kh.t.1
                @Override // java.lang.Runnable
                public void run() {
                    C8613t.this.m39910vf(C9390c.m44358vf().mo44450vf(C8613t.this.f38208vf, str2), str, interfaceC10902a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m39910vf(C7071dt c7071dt, String str, InterfaceC10902a interfaceC10902a) {
        String strM28360qr;
        String strM51843t;
        String strM28759vf;
        C11124i.vf vfVarM39902a = m39902a(str, interfaceC10902a);
        try {
            if (c7071dt != null) {
                C7119w c7119wMo28259jq = this.f38208vf.mo28259jq();
                if (c7119wMo28259jq != null) {
                    c7071dt.m27776vf(c7119wMo28259jq.m28927dt());
                    c7071dt.m27775vf(c7119wMo28259jq.m28940t());
                }
                strM28360qr = c7071dt.m27778y();
                strM51843t = c7071dt.m27774vf();
                strM28759vf = c7071dt.m27770dt();
            } else {
                strM28360qr = this.f38208vf.m28360qr();
                strM51843t = C10635y.m51843t(this.f38208vf);
                C7109r c7109rM28385su = this.f38208vf.m28385su();
                if (c7109rM28385su == null) {
                    strM28759vf = "";
                } else {
                    strM28759vf = c7109rM28385su.m28759vf();
                }
            }
            if (C9488fo.m45367g(this.f38208vf)) {
                if (!C9488fo.m45376vf(this.f38202a, this.f38208vf, strM51843t)) {
                    C7088k c7088k = this.f38208vf;
                    m39911vf(c7088k, str, C9488fo.m45362a(this.f38202a, c7088k, strM51843t), 0, "");
                }
            } else {
                C8567dt.m39456a(this.f38208vf, str, "pop_up", m39909vf());
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("dialog_title", strM51843t);
            jSONObject.put("dialog_icon_url", strM28759vf);
            jSONObject.put("dialog_app_description", this.f38208vf.m28345pr());
            String strM39908vf = m39908vf(strM28360qr);
            m39903a(str);
            InterfaceC10903vf interfaceC10903vf = this.f38205i;
            if (interfaceC10903vf != null) {
                interfaceC10903vf.mo29639vf();
            }
            if (C9488fo.m45376vf(this.f38202a, this.f38208vf, strM51843t)) {
                m39916vf(str, vfVarM39902a, strM39908vf, strM28759vf, jSONObject);
            } else {
                C11124i.m54378vf(this.f38202a, this.f38208vf.mo28171dt(), strM39908vf, jSONObject.toString(), vfVarM39902a, this.f38208vf);
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    private String m39908vf(String str) {
        int iM27633lg = C7063c.m27633lg(this.f38208vf);
        try {
            if (iM27633lg != 4) {
                if (iM27633lg != 3) {
                    return str;
                }
                JSONObject jSONObject = new JSONObject(str);
                jSONObject.put("hand_icon_url", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/ugeno-source/download_hand_tap.json");
                return jSONObject.toString();
            }
            JSONObject jSONObject2 = new JSONObject(str);
            jSONObject2.put("ugen_url", C7063c.m27622cz(this.f38208vf));
            jSONObject2.put("ugen_md5", C7063c.m27630jq(this.f38208vf));
            jSONObject2.put("download_num", m39917a(this.f38208vf.m28188et()));
            if (this.f38208vf.mo28284lg() == null) {
                return jSONObject2.toString();
            }
            jSONObject2.put("app_size", m39921t(r1.m28040mj()));
            jSONObject2.put("comment_num", m39923vf(r1.m28047w()));
            return jSONObject2.toString();
        } catch (JSONException unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m39903a(final String str) {
        if (C7063c.m27633lg(this.f38208vf) != 4) {
            return;
        }
        TTDelegateActivity.m55495vf(new InterfaceC10003mj() { // from class: com.byazt.kh.t.2
            @Override // com.byazt.p662ss.InterfaceC10003mj
            /* JADX INFO: renamed from: vf */
            public void mo39931vf(int i, String str2) {
                C8613t.this.m39915vf(str, 1, str2);
                TTDelegateActivity.m55495vf((InterfaceC10003mj) null);
            }

            @Override // com.byazt.p662ss.InterfaceC10003mj
            /* JADX INFO: renamed from: vf */
            public void mo39932vf(AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t) {
                C8613t.this.m39915vf(str, 0, "");
                TTDelegateActivity.m55495vf((InterfaceC10003mj) null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m39915vf(String str, int i, String str2) {
        JSONObject jSONObjectM39909vf = m39909vf();
        try {
            jSONObjectM39909vf.put("ugen_dl_render_fail_msg", str2);
            jSONObjectM39909vf.put("ugen_dl_render_fail", i);
        } catch (Exception unused) {
        }
        C8567dt.m39456a(this.f38208vf, str, "pop_up", jSONObjectM39909vf);
    }

    /* JADX INFO: renamed from: vf */
    public String m39923vf(long j) {
        if (j >= 100000000) {
            return String.format("%d亿+", Long.valueOf(j / 100000000));
        }
        if (j >= 10000) {
            return String.format("%d万+", Long.valueOf(j / 10000));
        }
        if (j > 0) {
            return String.valueOf(j);
        }
        return "-";
    }

    /* JADX INFO: renamed from: a */
    public String m39917a(long j) {
        if (j >= 100000000) {
            return String.format("%d亿+", Long.valueOf(Math.round(j / 1.0E8d)));
        }
        if (j >= 10000) {
            return String.format("%d万+", Long.valueOf(Math.round(j / 10000.0d)));
        }
        if (j > 0) {
            return String.valueOf(j);
        }
        return "-";
    }

    /* JADX INFO: renamed from: t */
    public String m39921t(long j) {
        if (j <= 0) {
            return "-";
        }
        return String.format("%.1fMB", Double.valueOf((j / 1024.0d) / 1024.0d));
    }

    /* JADX INFO: renamed from: vf */
    private void m39916vf(String str, C11124i.vf vfVar, String str2, String str3, JSONObject jSONObject) throws JSONException {
        jSONObject.put("is_easy_dl_dialog_pop_up_style", true);
        C11124i.m54379vf(this.f38202a, this.f38208vf.mo28171dt(), C9488fo.m45372vf(this.f38202a, str2, this.f38208vf, str3), jSONObject.toString(), vfVar, m39905t(str), this.f38208vf);
    }

    /* JADX INFO: renamed from: t */
    private InterfaceC10003mj m39905t(final String str) {
        return new InterfaceC10003mj() { // from class: com.byazt.kh.t.3
            @Override // com.byazt.p662ss.InterfaceC10003mj
            /* JADX INFO: renamed from: vf */
            public void mo39931vf(int i, String str2) {
                C8613t c8613t = C8613t.this;
                c8613t.m39911vf(c8613t.f38208vf, str, 6, i, str2);
                TTDelegateActivity.m55495vf((InterfaceC10003mj) null);
            }

            @Override // com.byazt.p662ss.InterfaceC10003mj
            /* JADX INFO: renamed from: vf */
            public void mo39932vf(AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t) {
                C8613t c8613t = C8613t.this;
                c8613t.m39911vf(c8613t.f38208vf, str, 5, 0, "");
                TTDelegateActivity.m55495vf((InterfaceC10003mj) null);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    private C11124i.vf m39902a(final String str, final InterfaceC10902a interfaceC10902a) {
        return new C11124i.vf() { // from class: com.byazt.kh.t.4
            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: a */
            public void mo29385a() {
            }

            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: vf */
            public void mo29387vf() {
                InterfaceC10902a interfaceC10902a2 = interfaceC10902a;
                if (interfaceC10902a2 != null) {
                    interfaceC10902a2.mo35801vf();
                }
                if (C8613t.this.f38205i != null) {
                    C8613t.this.f38205i.mo29638t();
                    C8613t.this.f38205i.mo29637a();
                }
                C8615w.f38227a = true;
                C8567dt.m39456a(C8613t.this.f38208vf, str, "pop_up_download", C8613t.this.m39909vf());
            }

            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: t */
            public void mo29386t() {
                C8567dt.m39456a(C8613t.this.f38208vf, str, "pop_up_cancel", C8613t.this.m39909vf());
                if (C8613t.this.f38205i != null) {
                    C8613t.this.f38205i.mo29637a();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m39911vf(C7088k c7088k, String str, int i, int i2, String str2) {
        JSONObject jSONObjectM39909vf = m39909vf();
        if (6 == i) {
            try {
                jSONObjectM39909vf.put("easy_dl_render_fail_code", i2);
                if (c7088k != null) {
                    String strM28741t = c7088k.m28154cw().m28741t();
                    jSONObjectM39909vf.put("easy_dl_render_fail_msg", str2);
                    jSONObjectM39909vf.put("easy_dl_render_fail_dsl", m39904dt(strM28741t));
                }
            } catch (Exception unused) {
            }
        }
        jSONObjectM39909vf.put("show_easy_dl_dialog_code", i);
        C8567dt.m39456a(this.f38208vf, str, "pop_up", jSONObjectM39909vf);
    }

    /* JADX INFO: renamed from: dt */
    private String m39904dt(String str) {
        InterfaceC10751t interfaceC10751tM44356vf = C9389a.m44356vf();
        if (interfaceC10751tM44356vf == null) {
            return null;
        }
        return interfaceC10751tM44356vf.get(str, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public JSONObject m39909vf() {
        JSONObject jSONObject = new JSONObject();
        try {
            AbstractC8614vf abstractC8614vf = this.f38207t;
            jSONObject.put(C4582g.a.f12060l, abstractC8614vf != null ? abstractC8614vf.m39933a() : -2);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject;
    }
}
