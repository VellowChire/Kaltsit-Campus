package com.byazt.p802yz;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p815zl.C11086fo;
import com.byazt.p815zl.C11092mj;
import com.byazt.p815zl.C11095w;
import com.byazt.p815zl.InterfaceC11097z;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.yz.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 434, 63})
public abstract class AbstractC11027a {

    /* JADX INFO: renamed from: a */
    public AbstractViewOnTouchListenerC8137t f50509a;

    /* JADX INFO: renamed from: dt */
    public C11095w.vf f50510dt;

    /* JADX INFO: renamed from: fo */
    public Context f50511fo;

    /* JADX INFO: renamed from: g */
    public String f50512g;

    /* JADX INFO: renamed from: i */
    public Map<String, Object> f50513i;

    /* JADX INFO: renamed from: mj */
    public String f50514mj;

    /* JADX INFO: renamed from: t */
    public C11095w f50515t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC11097z f50516vf;

    /* JADX INFO: renamed from: w */
    public String f50517w;

    /* JADX INFO: renamed from: y */
    public String f50518y;

    /* JADX INFO: renamed from: vf */
    public abstract boolean mo36952vf(Object... objArr);

    public AbstractC11027a(Context context) {
        this.f50511fo = context;
    }

    /* JADX INFO: renamed from: w */
    public void mo53825w() {
        this.f50510dt = this.f50515t.m54129vf();
        C11095w c11095w = this.f50515t;
        if (c11095w == null) {
            return;
        }
        C11095w.vf vfVarM54129vf = c11095w.m54129vf();
        this.f50510dt = vfVarM54129vf;
        if (vfVarM54129vf == null) {
            return;
        }
        this.f50513i = vfVarM54129vf.m54135t();
        this.f50517w = this.f50510dt.m54130a();
        this.f50514mj = this.f50510dt.m54137vf();
        this.f50518y = this.f50510dt.m54132dt();
        this.f50512g = this.f50510dt.m54134i();
    }

    /* JADX INFO: renamed from: mj */
    public String m53821mj() {
        return this.f50517w;
    }

    /* JADX INFO: renamed from: y */
    public String m53826y() {
        return this.f50518y;
    }

    /* JADX INFO: renamed from: g */
    public String m53820g() {
        return this.f50512g;
    }

    /* JADX INFO: renamed from: vf */
    public void m53822vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        this.f50509a = abstractViewOnTouchListenerC8137t;
    }

    /* JADX INFO: renamed from: vf */
    public void m53823vf(C11095w c11095w) {
        this.f50515t = c11095w;
    }

    /* JADX INFO: renamed from: fo */
    public C11095w m53819fo() {
        return this.f50515t;
    }

    /* JADX INFO: renamed from: vf */
    public void m53824vf(InterfaceC11097z interfaceC11097z) {
        this.f50516vf = interfaceC11097z;
    }

    /* JADX INFO: renamed from: com.byazt.yz.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 434, 108})
    public static class vf {
        /* JADX INFO: renamed from: vf */
        public static AbstractC11027a m53827vf(Context context, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, JSONObject jSONObject, JSONObject jSONObject2) {
            C11095w c11095wM54125vf;
            C11095w.vf vfVarM54129vf;
            C11092mj c11092mjM54097vf;
            if (abstractViewOnTouchListenerC8137t == null || jSONObject == null || (c11095wM54125vf = C11095w.m54125vf(jSONObject, jSONObject2)) == null || (vfVarM54129vf = c11095wM54125vf.m54129vf()) == null) {
                return null;
            }
            String strM54137vf = vfVarM54129vf.m54137vf();
            if (TextUtils.equals(strM54137vf, "custom")) {
                C11033t c11033t = new C11033t(context);
                c11033t.m53822vf(abstractViewOnTouchListenerC8137t);
                c11033t.m53823vf(c11095wM54125vf);
                c11033t.mo53825w();
                return c11033t;
            }
            if (TextUtils.isEmpty(strM54137vf) || TextUtils.equals(strM54137vf, "global")) {
                c11092mjM54097vf = C11086fo.m54097vf(vfVarM54129vf.m54130a());
            } else {
                c11092mjM54097vf = C11086fo.m54097vf(vfVarM54129vf.m54134i());
            }
            if (c11092mjM54097vf == null) {
                return null;
            }
            AbstractC11027a abstractC11027aMo45391vf = c11092mjM54097vf.mo45391vf(context);
            abstractC11027aMo45391vf.m53822vf(abstractViewOnTouchListenerC8137t);
            abstractC11027aMo45391vf.m53823vf(c11095wM54125vf);
            abstractC11027aMo45391vf.mo53825w();
            return abstractC11027aMo45391vf;
        }
    }
}
