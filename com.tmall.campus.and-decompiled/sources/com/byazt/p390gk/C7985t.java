package com.byazt.p390gk;

import android.text.TextUtils;
import android.util.Log;
import com.byazt.p295cb.C7321l;
import com.byazt.p360f.C7737w;
import com.byazt.p533my.C9031ju;
import com.byazt.p566ol.InterfaceC9312vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.util.AtomString;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.gk.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 803, 15})
public class C7985t implements InterfaceC9312vf {

    /* JADX INFO: renamed from: com.byazt.gk.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 803, 77})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static C7985t f34505vf = new C7985t();
    }

    /* JADX INFO: renamed from: vf */
    public static C7985t m35686vf() {
        return vf.f34505vf;
    }

    @Override // com.byazt.p566ol.InterfaceC9312vf
    /* JADX INFO: renamed from: vf */
    public void mo30835vf(Throwable th, String str) {
        m35692vf(true, th, str);
    }

    /* JADX INFO: renamed from: vf */
    public void m35692vf(boolean z, Throwable th, String str) {
        if (m35685a()) {
            return;
        }
        if (th == null) {
            th = new Throwable();
        }
        if (z) {
            m35684a(th);
        }
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            str = th.getMessage();
        }
        C9031ju.m42418vf(jSONObject, "msg", str);
        C9031ju.m42418vf(jSONObject, AtomString.ATOM_stack, Log.getStackTraceString(th));
        C7321l.m30831y();
    }

    /* JADX INFO: renamed from: vf */
    public void m35690vf(String str) {
        m35691vf(true, str);
    }

    /* JADX INFO: renamed from: vf */
    public void m35691vf(boolean z, String str) {
        if (m35685a()) {
            return;
        }
        if (z) {
            m35684a(new RuntimeException(str));
        }
        JSONObject jSONObject = new JSONObject();
        C9031ju.m42418vf(jSONObject, "msg", str);
        C9031ju.m42418vf(jSONObject, AtomString.ATOM_stack, m35687vf(new Throwable()));
        C7321l.m30831y();
    }

    /* JADX INFO: renamed from: a */
    public void m35688a(String str) {
        m35689a(true, str);
    }

    /* JADX INFO: renamed from: a */
    public void m35689a(boolean z, String str) {
        if (m35685a()) {
            return;
        }
        if (z) {
            m35684a(new RuntimeException(str));
        }
        JSONObject jSONObject = new JSONObject();
        C9031ju.m42418vf(jSONObject, "msg", str);
        C9031ju.m42418vf(jSONObject, AtomString.ATOM_stack, m35687vf(new Throwable()));
        C7321l.m30831y();
    }

    /* JADX INFO: renamed from: a */
    private void m35684a(Throwable th) {
        if (C7737w.m33814a(C7321l.getContext())) {
            throw new C7986vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m35687vf(Throwable th) {
        try {
            return Log.getStackTraceString(th);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m35685a() {
        return C7321l.m30801g().optInt("enable_monitor", 1) != 1;
    }
}
