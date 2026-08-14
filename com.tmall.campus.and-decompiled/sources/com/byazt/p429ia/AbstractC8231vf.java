package com.byazt.p429ia;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p429ia.C8224mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.component.sdk.annotation.AnyThread;
import com.bytedance.component.sdk.annotation.MainThread;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ia.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 888, 16})
public abstract class AbstractC8231vf {

    /* JADX INFO: renamed from: a */
    public InterfaceC8221ju f35961a;

    /* JADX INFO: renamed from: dt */
    public String f35962dt;

    /* JADX INFO: renamed from: mj */
    public Handler f35964mj;

    /* JADX INFO: renamed from: t */
    public C8233y f35965t;

    /* JADX INFO: renamed from: vf */
    public Context f35966vf;

    /* JADX INFO: renamed from: w */
    public C8224mj f35967w;

    /* JADX INFO: renamed from: i */
    public volatile boolean f35963i = false;

    /* JADX INFO: renamed from: y */
    public final Map<String, C8224mj> f35968y = new HashMap();

    public abstract Context getContext(C8216fo c8216fo);

    /* JADX INFO: renamed from: vf */
    public abstract String mo37344vf();

    /* JADX INFO: renamed from: vf */
    public abstract void mo37345vf(C8216fo c8216fo);

    @AnyThread
    /* JADX INFO: renamed from: vf */
    public abstract void mo37346vf(String str);

    /* JADX INFO: renamed from: a */
    public Handler m37369a() {
        if (this.f35964mj == null) {
            this.f35964mj = new Handler(Looper.getMainLooper());
        }
        return this.f35964mj;
    }

    /* JADX INFO: renamed from: vf */
    public void m37371vf(Looper looper) {
        if (looper == null) {
            return;
        }
        this.f35964mj = new Handler(looper);
    }

    public void invokeMethod(final String str) {
        if (this.f35963i) {
            return;
        }
        m37369a().post(new Runnable() { // from class: com.byazt.ia.vf.1
            @Override // java.lang.Runnable
            public void run() {
                C8228qa c8228qaM37368vf;
                if (AbstractC8231vf.this.f35963i) {
                    return;
                }
                try {
                    c8228qaM37368vf = AbstractC8231vf.this.m37368vf(new JSONObject(str));
                } catch (Exception e) {
                    C8217g.m37308a("Exception thrown while parsing function.", e);
                    c8228qaM37368vf = null;
                }
                if (C8228qa.m37350vf(c8228qaM37368vf)) {
                    C8217g.m37310vf("By pass invalid call: ".concat(String.valueOf(c8228qaM37368vf)));
                    if (c8228qaM37368vf != null) {
                        AbstractC8231vf.this.m37370a(C8215e.m37296vf(new C8220jq(c8228qaM37368vf.f35946vf, "Failed to parse invocation.")), c8228qaM37368vf);
                        return;
                    }
                    return;
                }
                AbstractC8231vf.this.m37373vf(c8228qaM37368vf);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void mo37347vf(String str, C8228qa c8228qa) {
        mo37346vf(str);
    }

    /* JADX INFO: renamed from: t */
    public void mo37343t() {
        this.f35967w.m37328vf();
        Iterator<C8224mj> it = this.f35968y.values().iterator();
        while (it.hasNext()) {
            it.next().m37328vf();
        }
        m37369a().removeCallbacksAndMessages(null);
        this.f35963i = true;
    }

    @MainThread
    /* JADX INFO: renamed from: vf */
    public final void m37373vf(C8228qa c8228qa) {
        if (this.f35963i) {
            return;
        }
        String strMo37344vf = mo37344vf();
        if (strMo37344vf == null) {
            strMo37344vf = "";
        }
        C8224mj c8224mjM37366a = m37366a(c8228qa.f35944mj);
        if (c8224mjM37366a == null) {
            C8217g.m37307a("Received call with unknown namespace, ".concat(String.valueOf(c8228qa)));
            if (this.f35961a != null) {
                mo37344vf();
            }
            m37370a(C8215e.m37296vf(new C8220jq(-4, "Namespace " + c8228qa.f35944mj + " unknown.")), c8228qa);
            return;
        }
        C8232w c8232w = new C8232w();
        c8232w.f35971a = strMo37344vf;
        c8232w.f35974vf = this.f35966vf;
        c8232w.f35973t = c8224mjM37366a;
        try {
            C8224mj.vf vfVarM37327vf = c8224mjM37366a.m37327vf(c8228qa, c8232w);
            if (vfVarM37327vf == null) {
                C8217g.m37307a("Received call but not registered, ".concat(String.valueOf(c8228qa)));
                m37370a(C8215e.m37296vf(new C8220jq(-2, "Function " + c8228qa.f35942dt + " is not registered.")), c8228qa);
                return;
            }
            if (vfVarM37327vf.f35919vf) {
                m37370a(vfVarM37327vf.f35918a, c8228qa);
            }
        } catch (Exception e) {
            C8217g.m37311vf("call finished with error, ".concat(String.valueOf(c8228qa)), e);
            m37370a(C8215e.m37296vf(e), c8228qa);
        }
    }

    /* JADX INFO: renamed from: vf */
    public final void m37372vf(C8216fo c8216fo, C8225ot c8225ot) {
        this.f35966vf = getContext(c8216fo);
        this.f35965t = c8216fo.f35885dt;
        this.f35961a = c8216fo.f35887g;
        this.f35967w = new C8224mj(c8216fo, this, c8225ot);
        this.f35962dt = c8216fo.f35899z;
        mo37345vf(c8216fo);
    }

    /* JADX INFO: renamed from: vf */
    public final <T> void m37374vf(String str, T t) {
        if (this.f35963i) {
            return;
        }
        String strM37378vf = this.f35965t.m37378vf(t);
        C8217g.m37310vf("Sending js event: ".concat(String.valueOf(str)));
        mo37346vf("{\"__msg_type\":\"event\",\"__event_id\":\"" + str + "\",\"__params\":" + strM37378vf + C3781i.f5608d);
    }

    /* JADX INFO: renamed from: a */
    public final void m37370a(String str, C8228qa c8228qa) {
        JSONObject jSONObject;
        if (this.f35963i) {
            return;
        }
        if (TextUtils.isEmpty(c8228qa.f35947w)) {
            C8217g.m37310vf("By passing js callback due to empty callback: ".concat(String.valueOf(str)));
            return;
        }
        if (!str.startsWith("{") || !str.endsWith(C3781i.f5608d)) {
            C8217g.m37309vf(new IllegalArgumentException("Illegal callback data: ".concat(str)));
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        mo37347vf(C8223lg.m37315vf().m37317vf("__msg_type", "callback").m37317vf("__callback_id", c8228qa.f35947w).m37317vf("__params", jSONObject).m37316a(), c8228qa);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public C8228qa m37368vf(JSONObject jSONObject) {
        String strOptString;
        if (this.f35963i) {
            return null;
        }
        String strOptString2 = jSONObject.optString("__callback_id");
        String strOptString3 = jSONObject.optString("func");
        try {
            String string = jSONObject.getString("__msg_type");
            String strValueOf = "";
            try {
                Object objOpt = jSONObject.opt("params");
                if (objOpt == null) {
                    strOptString = strValueOf;
                } else if (objOpt instanceof JSONObject) {
                    strOptString = String.valueOf((JSONObject) objOpt);
                } else {
                    if (objOpt instanceof String) {
                        strValueOf = (String) objOpt;
                    } else {
                        strValueOf = String.valueOf(objOpt);
                    }
                    strOptString = strValueOf;
                }
            } catch (Throwable unused) {
                strOptString = jSONObject.optString("params");
            }
            String string2 = jSONObject.getString("JSSDK");
            String strOptString4 = jSONObject.optString("namespace");
            return C8228qa.m37348vf().m37363vf(string2).m37358a(string).m37362t(strOptString3).m37359dt(strOptString).m37360i(strOptString2).m37365w(strOptString4).m37361mj(jSONObject.optString("__iframe_url")).m37364vf();
        } catch (JSONException e) {
            C8217g.m37308a("Failed to create call.", e);
            return C8228qa.m37349vf(strOptString2, -1);
        }
    }

    /* JADX INFO: renamed from: a */
    private C8224mj m37366a(String str) {
        if (TextUtils.equals(str, this.f35962dt) || TextUtils.isEmpty(str)) {
            return this.f35967w;
        }
        return this.f35968y.get(str);
    }
}
