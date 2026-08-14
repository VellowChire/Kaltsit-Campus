package com.byazt.p325di;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4589n;
import com.byazt.p312cu.InterfaceC7428a;
import com.byazt.p312cu.InterfaceC7430i;
import com.byazt.p376ft.InterfaceC7874dt;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p655sk.AbstractRunnableC9942a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.taobao.android.weex_framework.MUSAppMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.di.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.IMAGE_LIST_SIZE_CODE, 15})
public class C7514t implements InterfaceC7511a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7513i f31852a;

    /* JADX INFO: renamed from: t */
    public InterfaceC7877i f31853t;

    /* JADX INFO: renamed from: vf */
    public final Context f31854vf;

    public C7514t(InterfaceC7513i interfaceC7513i, InterfaceC7877i interfaceC7877i) {
        this.f31854vf = interfaceC7877i.getContext();
        this.f31852a = interfaceC7513i;
        this.f31853t = interfaceC7877i;
    }

    public Context getContext() {
        Context context = this.f31854vf;
        return context == null ? this.f31853t.getContext() : context;
    }

    @Override // com.byazt.p325di.InterfaceC7511a
    /* JADX INFO: renamed from: vf */
    public void mo32125vf(String str, List<String> list, boolean z, Map<String, String> map, JSONObject jSONObject) {
        InterfaceC7874dt interfaceC7874dtMo34785dt = this.f31853t.mo34785dt();
        if (interfaceC7874dtMo34785dt == null || this.f31853t.getContext() == null || interfaceC7874dtMo34785dt.mo34778y() == null || !interfaceC7874dtMo34785dt.mo34762dt() || list == null || list.size() == 0) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            interfaceC7874dtMo34785dt.mo34778y().execute(new vf(new C7512dt(UUID.randomUUID().toString() + "_" + System.currentTimeMillis(), it.next(), z, 5, jSONObject, 1), str, map));
        }
    }

    @Override // com.byazt.p325di.InterfaceC7511a
    /* JADX INFO: renamed from: vf */
    public void mo32124vf(final String str) {
        InterfaceC7874dt interfaceC7874dtMo34785dt = this.f31853t.mo34785dt();
        if (interfaceC7874dtMo34785dt == null || this.f31853t.getContext() == null || !interfaceC7874dtMo34785dt.mo34762dt()) {
            return;
        }
        AbstractRunnableC9942a abstractRunnableC9942a = new AbstractRunnableC9942a("trackFailedUrls") { // from class: com.byazt.di.t.1
            @Override // java.lang.Runnable
            public void run() {
                C7514t.this.m32138vf(C7514t.this.f31852a.mo32132vf(), str);
            }
        };
        abstractRunnableC9942a.m47985vf(1);
        if (interfaceC7874dtMo34785dt.mo34778y() != null) {
            interfaceC7874dtMo34785dt.mo34778y().execute(abstractRunnableC9942a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m32138vf(List<C7512dt> list, String str) {
        if (list == null || list.size() == 0) {
            return;
        }
        InterfaceC7874dt interfaceC7874dtMo34785dt = this.f31853t.mo34785dt();
        for (C7512dt c7512dt : list) {
            if (interfaceC7874dtMo34785dt != null && interfaceC7874dtMo34785dt.mo34778y() != null) {
                interfaceC7874dtMo34785dt.mo34778y().execute(new vf(c7512dt, str, null));
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.di.t$vf */
    @SuppressLint({"StaticFieldLeak"})
    @InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.IMAGE_LIST_SIZE_CODE, 77})
    public class vf extends AbstractRunnableC9942a {

        /* JADX INFO: renamed from: a */
        public final C7512dt f31857a;

        /* JADX INFO: renamed from: dt */
        public final Map<String, String> f31858dt;

        /* JADX INFO: renamed from: t */
        public final String f31859t;

        private vf(C7512dt c7512dt, String str, Map<String, String> map) {
            super("AdsStats");
            this.f31857a = c7512dt;
            this.f31859t = str;
            this.f31858dt = map;
        }

        /* JADX INFO: renamed from: t */
        private String m32139t(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            if (str.contains("{TS}") || str.contains("__TS__")) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                str = str.replace("{TS}", String.valueOf(jCurrentTimeMillis)).replace("__TS__", String.valueOf(jCurrentTimeMillis));
            }
            return ((str.contains("{UID}") || str.contains("__UID__")) && !TextUtils.isEmpty(this.f31859t)) ? str.replace("{UID}", this.f31859t).replace("__UID__", this.f31859t) : str;
        }

        /* JADX INFO: renamed from: vf */
        public boolean m32143vf(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return str.startsWith("http://") || str.startsWith("https://");
        }

        /* JADX INFO: renamed from: a */
        public String m32142a(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            try {
                return str.replace("[ss_random]", String.valueOf(C7514t.m32134a().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                return str;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC7430i interfaceC7430iMo31328vf;
            InterfaceC7874dt interfaceC7874dtMo34785dt = C7514t.this.f31853t.mo34785dt();
            if (interfaceC7874dtMo34785dt == null || C7514t.this.f31853t.getContext() == null || !interfaceC7874dtMo34785dt.mo34762dt()) {
                return;
            }
            if (!m32143vf(this.f31857a.m32129t())) {
                C7512dt c7512dt = this.f31857a;
                m32141vf(null, interfaceC7874dtMo34785dt, c7512dt, c7512dt.m32129t(), "not http url");
                return;
            }
            if (this.f31857a.m32128i() == 0) {
                C7514t.this.f31852a.delete(this.f31857a);
                C7512dt c7512dt2 = this.f31857a;
                m32141vf(null, interfaceC7874dtMo34785dt, c7512dt2, c7512dt2.m32129t(), "retry max");
                return;
            }
            try {
                if (this.f31857a.m32128i() == 5) {
                    C7514t.this.f31852a.insert(this.f31857a);
                }
                if (!interfaceC7874dtMo34785dt.mo34776vf(C7514t.this.getContext())) {
                    C7512dt c7512dt3 = this.f31857a;
                    m32141vf(null, interfaceC7874dtMo34785dt, c7512dt3, c7512dt3.m32129t(), "no net");
                    return;
                }
                System.currentTimeMillis();
                String strM32129t = this.f31857a.m32129t();
                if (interfaceC7874dtMo34785dt.mo34763fo() == 0) {
                    strM32129t = m32139t(this.f31857a.m32129t());
                    if (this.f31857a.m32127dt()) {
                        strM32129t = m32142a(strM32129t);
                    }
                }
                String str = strM32129t;
                InterfaceC7428a interfaceC7428aMo34770mj = interfaceC7874dtMo34785dt.mo34770mj();
                if (interfaceC7428aMo34770mj == null) {
                    m32140vf(null, this.f31857a, str, "no executor");
                    return;
                }
                interfaceC7428aMo34770mj.mo31330vf(RequestParamsUtils.USER_AGENT_KEY, interfaceC7874dtMo34785dt.mo34766i());
                interfaceC7428aMo34770mj.mo31330vf("csj_client_source_from", "1");
                if (this.f31858dt != null) {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry<String, String> entry : this.f31858dt.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                    interfaceC7428aMo34770mj.mo31330vf("csj_extra_info", jSONObject.toString());
                }
                interfaceC7428aMo34770mj.mo31329vf(str);
                try {
                    interfaceC7430iMo31328vf = interfaceC7428aMo34770mj.mo31328vf();
                } catch (Throwable unused) {
                    interfaceC7430iMo31328vf = null;
                }
                if (interfaceC7430iMo31328vf != null && interfaceC7430iMo31328vf.mo31335vf()) {
                    C7514t.this.f31852a.delete(this.f31857a);
                    InterfaceC7877i unused2 = C7514t.this.f31853t;
                    System.currentTimeMillis();
                } else {
                    if (interfaceC7430iMo31328vf != null && interfaceC7430iMo31328vf.mo31334t() == 8848) {
                        interfaceC7430iMo31328vf.mo31332dt();
                        C7514t.this.f31852a.delete(this.f31857a);
                    }
                    InterfaceC7877i unused3 = C7514t.this.f31853t;
                    this.f31857a.m32131vf(r0.m32128i() - 1);
                    if (this.f31857a.m32128i() == 0) {
                        C7514t.this.f31852a.delete(this.f31857a);
                        InterfaceC7877i unused4 = C7514t.this.f31853t;
                    } else {
                        C7514t.this.f31852a.update(this.f31857a);
                    }
                    if (interfaceC7430iMo31328vf != null) {
                        interfaceC7430iMo31328vf.mo31332dt();
                        System.currentTimeMillis();
                    } else {
                        System.currentTimeMillis();
                    }
                }
                m32141vf(interfaceC7430iMo31328vf, interfaceC7874dtMo34785dt, this.f31857a, str, null);
            } catch (Throwable unused5) {
            }
        }

        /* JADX INFO: renamed from: vf */
        private void m32141vf(InterfaceC7430i interfaceC7430i, InterfaceC7874dt interfaceC7874dt, C7512dt c7512dt, String str, String str2) {
            try {
                interfaceC7874dt.mo34774vf(this.f31857a.m32130vf(), m32140vf(interfaceC7430i, c7512dt, str, str2));
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }

        /* JADX INFO: renamed from: vf */
        private JSONObject m32140vf(InterfaceC7430i interfaceC7430i, C7512dt c7512dt, String str, String str2) {
            JSONObject jSONObject = new JSONObject();
            if (c7512dt == null) {
                return jSONObject;
            }
            try {
                jSONObject.put(C4589n.b.f12144h, 5 - c7512dt.m32128i());
                JSONObject jSONObjectM32130vf = c7512dt.m32130vf();
                if (jSONObjectM32130vf != null) {
                    jSONObject.put("track_type", jSONObjectM32130vf.optString("track_type", ""));
                }
                jSONObject.put("url", str);
                jSONObject.put(AtomString.ATOM_EXT_current, System.currentTimeMillis());
                jSONObject.put(MUSAppMonitor.ERROR_MSG, str2);
                if (interfaceC7430i != null) {
                    jSONObject.put("http_code", interfaceC7430i.mo31334t());
                    String strMo31331a = interfaceC7430i.mo31331a();
                    if (!TextUtils.isEmpty(strMo31331a)) {
                        if (strMo31331a.length() > 5000) {
                            strMo31331a = strMo31331a.substring(0, 5000);
                        }
                        jSONObject.put("http_response", strMo31331a);
                    }
                    jSONObject.put("success", interfaceC7430i.mo31335vf() ? 1 : 0);
                }
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static Random m32134a() {
        try {
            return SecureRandom.getInstanceStrong();
        } catch (Throwable unused) {
            return new SecureRandom();
        }
    }
}
