package com.byazt.gmr;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.wireless.security.securitybodysdk.BuildConfig;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.byazt.fal.InterfaceC7747a;
import com.byazt.kow.C8668vf;
import com.byazt.p271az.C7059ab;
import com.byazt.p271az.C7064cp;
import com.byazt.p271az.C7065cz;
import com.byazt.p271az.C7088k;
import com.byazt.p468js.C8567dt;
import com.byazt.p468js.C8569g;
import com.byazt.p468js.C8575y;
import com.byazt.p500lg.C8787i;
import com.byazt.p505ln.C8805a;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p575oy.C9389a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9412s;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p579pc.C9441i;
import com.byazt.p608qk.InterfaceC9607vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p736wb.C10404vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11124i;
import com.byazt.p817zn.C11132mp;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11144vf;
import com.byazt.uwb.C10284w;
import com.byazt.uwb.InterfaceC10286z;
import com.byazt.wuu.C10556t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.gmr.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_PEAK, 15})
public class C8003t implements InterfaceC9607vf {

    /* JADX INFO: renamed from: a */
    public String f34551a;

    /* JADX INFO: renamed from: dt */
    public C7065cz f34552dt;

    /* JADX INFO: renamed from: fo */
    public final InterfaceC10286z f34553fo;

    /* JADX INFO: renamed from: g */
    public InterfaceC7747a f34554g;

    /* JADX INFO: renamed from: h */
    public final boolean f34555h;

    /* JADX INFO: renamed from: ju */
    public C9441i.vf f34557ju;

    /* JADX INFO: renamed from: l */
    public boolean f34558l;

    /* JADX INFO: renamed from: mj */
    public InterfaceC8941t f34559mj;

    /* JADX INFO: renamed from: t */
    public Context f34560t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC9607vf f34561vf;

    /* JADX INFO: renamed from: y */
    public String f34563y;

    /* JADX INFO: renamed from: z */
    public final Map<String, Object> f34564z;

    /* JADX INFO: renamed from: i */
    public boolean f34556i = false;

    /* JADX INFO: renamed from: w */
    public boolean f34562w = false;

    public C8003t(InterfaceC9607vf interfaceC9607vf, InterfaceC10286z interfaceC10286z, String str, C7065cz c7065cz, Context context, Map<String, Object> map, boolean z) {
        this.f34561vf = interfaceC9607vf;
        this.f34553fo = interfaceC10286z;
        this.f34551a = str;
        this.f34560t = context;
        this.f34552dt = c7065cz;
        this.f34564z = map;
        this.f34555h = z;
    }

    @Override // com.byazt.p608qk.InterfaceC9607vf
    /* JADX INFO: renamed from: vf */
    public boolean mo35721vf(Map<String, Object> map) {
        if (this.f34555h) {
            boolean zM35748t = m35748t(map);
            if (!zM35748t) {
                this.f34557ju.mo45096vf(false);
            }
            return zM35748t;
        }
        return m35743a(map);
    }

    /* JADX INFO: renamed from: vf */
    public void m35763vf(InterfaceC7747a interfaceC7747a) {
        this.f34554g = interfaceC7747a;
    }

    /* JADX INFO: renamed from: vf */
    public void m35767vf(boolean z) {
        this.f34556i = z;
    }

    /* JADX INFO: renamed from: a */
    public void m35759a(boolean z) {
        this.f34562w = z;
    }

    /* JADX INFO: renamed from: t */
    public void m35760t(boolean z) {
        this.f34558l = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m35764vf(InterfaceC8941t interfaceC8941t) {
        this.f34559mj = interfaceC8941t;
    }

    /* JADX INFO: renamed from: vf */
    public void m35766vf(String str) {
        this.f34563y = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m35765vf(C9441i.vf vfVar) {
        this.f34557ju = vfVar;
    }

    /* JADX INFO: renamed from: vf */
    private C7065cz m35749vf() {
        C7065cz c7065cz = this.f34552dt;
        return c7065cz == null ? new C7065cz() : c7065cz;
    }

    /* JADX INFO: renamed from: vf */
    public Boolean m35761vf(Map<String, Object> map, String str, JSONObject jSONObject) {
        String strM35740a = m35740a(str);
        if (TextUtils.isEmpty(strM35740a)) {
            C10556t.m51587vf(this.f34564z, C8787i.f38993dt);
            return null;
        }
        C7065cz.m27664vf((String) null);
        Uri uri = Uri.parse(strM35740a);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        HashMap map2 = new HashMap();
        map2.put("source", "DeepLinkConverter");
        map2.put(NativeModel.JSON_KEY_SCHEME, C11136po.m54556vf(strM35740a));
        C8567dt.m39501vf(m35746t(), this.f34551a, map2, this.f34556i);
        boolean zM54579ww = C11136po.m54579ww();
        try {
            jSONObject.putOpt("is_lp", Boolean.valueOf(this.f34556i));
            jSONObject.putOpt("can_qry_pkg", Boolean.valueOf(zM54579ww));
        } catch (Exception unused) {
        }
        if (zM54579ww) {
            boolean zM54571vf = C11136po.m54571vf(intent);
            boolean zM52348pd = C9390c.m44357a().m52348pd();
            try {
                jSONObject.putOpt("installed", Boolean.valueOf(zM54571vf));
                jSONObject.putOpt("ignore", Boolean.valueOf(zM52348pd));
            } catch (Exception unused2) {
            }
            if (zM54571vf || zM52348pd) {
                return m35751vf(map, intent, true, jSONObject);
            }
            m35757vf(map, true, (Throwable) new RuntimeException("not installed"));
            m35753vf(1);
            return null;
        }
        try {
            jSONObject.putOpt("installed_douyin", Boolean.valueOf(C8668vf.m40112vf(strM35740a)));
            String strM54543td = C11136po.m54543td(m35746t());
            if (strM54543td != null && strM54543td.length() > 0) {
                jSONObject.putOpt("installed_other", Boolean.valueOf(C11136po.m54541t(strM54543td)));
            }
            jSONObject.putOpt("pkg", strM54543td);
        } catch (Throwable unused3) {
        }
        return m35751vf(map, intent, false, jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    private Boolean m35752vf(JSONObject jSONObject) {
        Boolean boolValueOf;
        try {
            jSONObject.putOpt("tag", this.f34563y);
        } catch (JSONException unused) {
        }
        if (TextUtils.isEmpty(this.f34563y) || !C7064cp.m27659vf(this.f34553fo.mo28264ju(), this.f34563y)) {
            return null;
        }
        int iM27653a = C7064cp.m27653a(this.f34553fo.mo28264ju(), this.f34563y);
        if (iM27653a == 1) {
            boolValueOf = Boolean.valueOf(m35742a());
        } else {
            boolValueOf = m35761vf(new HashMap(), C7064cp.m27656t(this.f34553fo.mo28264ju(), this.f34563y), jSONObject);
        }
        try {
            jSONObject.putOpt("convert_type", Integer.valueOf(iM27653a));
            jSONObject.putOpt("dpl_result", boolValueOf);
        } catch (JSONException unused2) {
        }
        return boolValueOf;
    }

    /* JADX INFO: renamed from: a */
    private boolean m35742a() {
        InterfaceC10286z interfaceC10286z = this.f34553fo;
        if (!(interfaceC10286z instanceof C7088k)) {
            return false;
        }
        String strM27656t = C7064cp.m27656t(interfaceC10286z.mo28264ju(), this.f34563y);
        C7088k c7088k = (C7088k) this.f34553fo;
        Context context = this.f34560t;
        String str = this.f34551a;
        C10404vf c10404vf = new C10404vf(c7088k, context, str, C11136po.m54487dt(str), new HashMap(), null, null);
        c10404vf.m50855vf(strM27656t);
        c10404vf.m50854vf(this.f34554g);
        return c10404vf.mo35721vf(new HashMap());
    }

    /* JADX INFO: renamed from: vf */
    private Boolean m35751vf(final Map<String, Object> map, Intent intent, final boolean z, JSONObject jSONObject) {
        C11136po.m54539t(intent);
        final boolean zM51558a = C10556t.m51558a(map);
        m35762vf(intent, zM51558a);
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        C8805a.m40975vf(this.f34560t, intent, new C8805a.vf() { // from class: com.byazt.gmr.t.1
            @Override // com.byazt.p505ln.C8805a.vf
            /* JADX INFO: renamed from: vf */
            public void mo32159vf() {
                atomicBoolean.set(true);
                C8567dt.m39498vf(C8003t.this.m35746t(), C8003t.this.f34551a, (Throwable) null, C8003t.this.f34556i, true);
                C8575y.m39660vf().m39662vf(C8003t.this.m35746t(), C8003t.this.f34551a, C8003t.this.f34556i, zM51558a, new C8569g.vf() { // from class: com.byazt.gmr.t.1.1
                    @Override // com.byazt.p468js.C8569g.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo35769vf(String str) {
                    }

                    @Override // com.byazt.p468js.C8569g.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo35768vf(long j) {
                        C10556t.m51587vf((Map<String, Object>) C8003t.this.f34564z, C8787i.f38995i);
                        if (C8003t.this.f34557ju != null) {
                            C8003t.this.f34557ju.mo45096vf(false);
                        }
                    }

                    @Override // com.byazt.p468js.C8569g.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo35770vf(boolean z2) {
                        if (C8003t.this.f34557ju != null) {
                            C8003t.this.f34557ju.mo45096vf(true);
                        }
                    }
                });
                C8003t.this.m35753vf(0);
            }

            @Override // com.byazt.p505ln.C8805a.vf
            /* JADX INFO: renamed from: vf */
            public void mo32160vf(Throwable th) {
                atomicBoolean.set(false);
                C8003t.this.m35757vf((Map<String, Object>) map, z, th);
                C8003t.this.m35753vf(3);
                C10556t.m51587vf((Map<String, Object>) C8003t.this.f34564z, C8787i.f38998w);
            }
        }, TextUtils.equals(C9414td.f41937y, BuildConfig.FLAVOR));
        return Boolean.valueOf(atomicBoolean.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m35753vf(int i) {
        if (m35746t() == null || m35746t().m28311mr() != 1) {
            return;
        }
        C8567dt.m39483vf(m35746t(), this.f34551a, 1, 1, i, C9414td.m44762y());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m35757vf(Map<String, Object> map, boolean z, Throwable th) {
        if (this.f34562w && !z) {
            C8567dt.m39468t(m35746t(), this.f34551a, "open_fallback_download");
        }
        C8567dt.m39498vf(m35746t(), this.f34551a, th, this.f34556i, false);
    }

    /* JADX INFO: renamed from: vf */
    public void m35762vf(final Intent intent, final boolean z) {
        final C11144vf c11144vfM44932t;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC10286z interfaceC10286z = this.f34553fo;
        if (interfaceC10286z == null || intent == null || this.f34560t == null) {
            return;
        }
        C7065cz c7065czMo28227h = interfaceC10286z.mo28227h();
        if (c7065czMo28227h != null && c7065czMo28227h.m27670t() == 2 && !c7065czMo28227h.m27676vf() && C9389a.m44356vf().get("dpl_reject_by_dialog", false)) {
            C9412s.m44725vf(m35746t(), this.f34551a, z);
        } else if (this.f34553fo.mo28157cz() && (c11144vfM44932t = C9420y.m44864qa().m44932t()) != null) {
            c11144vfM44932t.m54669vf(new C11144vf.t() { // from class: com.byazt.gmr.t.2
                @Override // com.byazt.p817zn.C11144vf.t, com.byazt.p817zn.C11144vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo29384vf() {
                    if (System.currentTimeMillis() - jCurrentTimeMillis <= C3774b.f5560a) {
                        C8003t.this.m35741a(intent, z);
                    }
                    C11144vf c11144vf = c11144vfM44932t;
                    if (c11144vf != null) {
                        c11144vf.m54663t();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m35741a(final Intent intent, final boolean z) {
        String strM28041t;
        String strConcat;
        InterfaceC10286z interfaceC10286z = this.f34553fo;
        if (interfaceC10286z == null || this.f34560t == null || intent == null) {
            return;
        }
        if (interfaceC10286z.mo28284lg() == null) {
            strM28041t = "";
        } else {
            strM28041t = this.f34553fo.mo28284lg().m28041t();
        }
        String str = strM28041t;
        if (TextUtils.isEmpty(str)) {
            strConcat = "是否立即打开应用";
        } else {
            strConcat = "是否立即打开".concat(String.valueOf(str));
        }
        String str2 = strConcat;
        C11124i.m54380vf(this.f34560t, this.f34553fo.mo28171dt(), str, str2, "立即打开", "退出", new C11124i.vf() { // from class: com.byazt.gmr.t.3
            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: a */
            public void mo29385a() {
            }

            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: t */
            public void mo29386t() {
            }

            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: vf */
            public void mo29387vf() {
                HashMap map = new HashMap();
                map.put("source", "DeepLinkConverter");
                C8567dt.m39501vf(C8003t.this.m35746t(), C8003t.this.f34551a, (Map<String, Object>) map, false);
                C8805a.m40975vf(C8003t.this.f34560t, intent, new C8805a.vf() { // from class: com.byazt.gmr.t.3.1
                    @Override // com.byazt.p505ln.C8805a.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo32159vf() {
                        C8567dt.m39498vf(C8003t.this.m35746t(), C8003t.this.f34551a, (Throwable) null, false, true);
                        C8575y.m39660vf().m39662vf(C8003t.this.m35746t(), C8003t.this.f34551a, false, z, null);
                    }

                    @Override // com.byazt.p505ln.C8805a.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo32160vf(Throwable th) {
                        C8567dt.m39498vf(C8003t.this.m35746t(), C8003t.this.f34551a, th, false, false);
                    }
                }, TextUtils.equals(C9414td.f41937y, BuildConfig.FLAVOR));
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private String m35740a(String str) {
        InterfaceC10286z interfaceC10286z;
        C7059ab c7059abMo28143c;
        if (TextUtils.isEmpty(str) || (interfaceC10286z = this.f34553fo) == null || interfaceC10286z.mo28538z_() || (c7059abMo28143c = this.f34553fo.mo28143c()) == null) {
            return str;
        }
        try {
            String strM27583t = c7059abMo28143c.m27583t();
            String strM27579dt = c7059abMo28143c.m27579dt();
            Map<String, String> mapM54440vf = C11132mp.m54440vf(str);
            mapM54440vf.put("live_short_touch_params", strM27583t);
            mapM54440vf.put("extra_pangle_scheme_params", strM27579dt);
            String strM54439vf = C11132mp.m54439vf(str, mapM54440vf);
            C9389a.m44356vf().put("is_reward_deep_link_to_live", true);
            return strM54439vf;
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m35743a(Map<String, Object> map) {
        Object objValueOf;
        JSONObject jSONObject = new JSONObject();
        try {
            Boolean boolM35752vf = m35752vf(jSONObject);
            try {
                if (boolM35752vf == null || !boolM35752vf.booleanValue()) {
                    C7065cz c7065czM35749vf = m35749vf();
                    if (c7065czM35749vf == null) {
                        c7065czM35749vf = this.f34553fo.mo28227h();
                    }
                    if (c7065czM35749vf != null && !TextUtils.isEmpty(c7065czM35749vf.m27665a())) {
                        String strM27665a = c7065czM35749vf.m27665a();
                        Boolean boolM35761vf = m35761vf(map, strM27665a, jSONObject);
                        try {
                            jSONObject.putOpt("dpl_result", boolM35761vf);
                            jSONObject.putOpt("url", strM27665a);
                        } catch (Exception unused) {
                        }
                        if ((boolM35761vf == null || !boolM35761vf.booleanValue()) && c7065czM35749vf.m27668i() == 1) {
                            C8567dt.m39517y(m35746t(), this.f34551a, "open_fallback_url", null);
                        }
                        if (boolM35761vf != null && !this.f34562w) {
                            return boolM35761vf.booleanValue();
                        }
                        if (!this.f34562w || (boolM35761vf != null && boolM35761vf.booleanValue())) {
                            try {
                                jSONObject.putOpt("uchain", Boolean.TRUE);
                                jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.f34553fo.mo28235i()));
                                jSONObject.putOpt("req_id", this.f34553fo.mo28151cp());
                                jSONObject.putOpt("web_meta", Boolean.valueOf(this.f34553fo.mo28378s_()));
                            } catch (Exception unused2) {
                            }
                            C10944h.m53426vf().m53484vf("open_detail_page", "native", 0, jSONObject);
                            return false;
                        }
                        try {
                            jSONObject.putOpt("uchain", Boolean.TRUE);
                            jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.f34553fo.mo28235i()));
                            jSONObject.putOpt("req_id", this.f34553fo.mo28151cp());
                            jSONObject.putOpt("web_meta", Boolean.valueOf(this.f34553fo.mo28378s_()));
                        } catch (Exception unused3) {
                        }
                        C10944h.m53426vf().m53484vf("open_detail_page", "native", 0, jSONObject);
                        InterfaceC9607vf interfaceC9607vf = this.f34561vf;
                        return interfaceC9607vf != null && interfaceC9607vf.mo35721vf(map);
                    }
                    try {
                        jSONObject.putOpt("dpl_null", Boolean.TRUE);
                    } catch (Exception unused4) {
                    }
                    InterfaceC9607vf interfaceC9607vf2 = this.f34561vf;
                    z = interfaceC9607vf2 != null && interfaceC9607vf2.mo35721vf(map);
                    jSONObject.putOpt("uchain", Boolean.TRUE);
                    jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.f34553fo.mo28235i()));
                    jSONObject.putOpt("req_id", this.f34553fo.mo28151cp());
                    objValueOf = Boolean.valueOf(this.f34553fo.mo28378s_());
                } else {
                    try {
                        jSONObject.putOpt("dpa_sub", Boolean.TRUE);
                    } catch (Exception unused5) {
                    }
                    jSONObject.putOpt("uchain", Boolean.TRUE);
                    jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.f34553fo.mo28235i()));
                    jSONObject.putOpt("req_id", this.f34553fo.mo28151cp());
                    objValueOf = Boolean.valueOf(this.f34553fo.mo28378s_());
                }
                jSONObject.putOpt("web_meta", objValueOf);
            } catch (Exception unused6) {
            }
            C10944h.m53426vf().m53484vf("open_detail_page", "native", 0, jSONObject);
            return z;
        } finally {
            try {
                jSONObject.putOpt("uchain", Boolean.TRUE);
                jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.f34553fo.mo28235i()));
                jSONObject.putOpt("req_id", this.f34553fo.mo28151cp());
                jSONObject.putOpt("web_meta", Boolean.valueOf(this.f34553fo.mo28378s_()));
            } catch (Exception unused7) {
            }
            C10944h.m53426vf().m53484vf("open_detail_page", "native", 0, jSONObject);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v36 */
    /* JADX WARN: Type inference failed for: r13v51 */
    /* JADX WARN: Type inference failed for: r13v52 */
    /* JADX INFO: renamed from: t */
    private boolean m35748t(Map<String, Object> map) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        JSONObject jSONObject = new JSONObject();
        try {
            InterfaceC10286z interfaceC10286z = this.f34553fo;
            try {
                if (interfaceC10286z instanceof C10284w) {
                    int iM50320y = ((C10284w) interfaceC10286z).m50320y();
                    try {
                        if (iM50320y == 4) {
                            InterfaceC9607vf interfaceC9607vf = this.f34561vf;
                            boolean z = interfaceC9607vf != null && interfaceC9607vf.mo35721vf(map);
                            if (z) {
                                this.f34557ju.mo45096vf(true);
                            }
                            jSONObject.putOpt("uchain", Boolean.TRUE);
                            jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.f34553fo.mo28235i()));
                            jSONObject.putOpt("req_id", this.f34553fo.mo28151cp());
                            boolValueOf2 = Boolean.valueOf(this.f34553fo.mo28378s_());
                            map = z;
                        } else if (iM50320y == 1) {
                            jSONObject.putOpt("uchain", Boolean.TRUE);
                            jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.f34553fo.mo28235i()));
                            jSONObject.putOpt("req_id", this.f34553fo.mo28151cp());
                            boolValueOf = Boolean.valueOf(this.f34553fo.mo28378s_());
                        } else {
                            String strM50319t = ((C10284w) this.f34553fo).m50319t();
                            Boolean boolM35761vf = m35761vf(map, strM50319t, jSONObject);
                            try {
                                if (!TextUtils.isEmpty(this.f34563y)) {
                                    jSONObject.putOpt("dpa_sub", Boolean.TRUE);
                                    jSONObject.putOpt("tag", this.f34563y);
                                }
                                jSONObject.putOpt("convert_type", Integer.valueOf(iM50320y));
                                jSONObject.putOpt("dpl_result", boolM35761vf);
                                jSONObject.putOpt("url", strM50319t);
                            } catch (Exception unused) {
                            }
                            if (boolM35761vf != null && !this.f34562w) {
                                boolean zBooleanValue = boolM35761vf.booleanValue();
                                jSONObject.putOpt("uchain", Boolean.TRUE);
                                jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.f34553fo.mo28235i()));
                                jSONObject.putOpt("req_id", this.f34553fo.mo28151cp());
                                boolValueOf2 = Boolean.valueOf(this.f34553fo.mo28378s_());
                                map = zBooleanValue;
                            } else {
                                if (this.f34562w && (boolM35761vf == null || !boolM35761vf.booleanValue())) {
                                    try {
                                        jSONObject.putOpt("uchain", Boolean.TRUE);
                                        jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.f34553fo.mo28235i()));
                                        jSONObject.putOpt("req_id", this.f34553fo.mo28151cp());
                                        jSONObject.putOpt("web_meta", Boolean.valueOf(this.f34553fo.mo28378s_()));
                                    } catch (Exception unused2) {
                                    }
                                    C10944h.m53426vf().m53484vf("open_detail_page", "native", 0, jSONObject);
                                    return false;
                                }
                                jSONObject.putOpt("uchain", Boolean.TRUE);
                                jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.f34553fo.mo28235i()));
                                jSONObject.putOpt("req_id", this.f34553fo.mo28151cp());
                                boolValueOf = Boolean.valueOf(this.f34553fo.mo28378s_());
                            }
                        }
                        jSONObject.putOpt("web_meta", boolValueOf2);
                    } catch (Exception unused3) {
                    }
                    C10944h.m53426vf().m53484vf("open_detail_page", "native", 0, jSONObject);
                    return map;
                }
                jSONObject.putOpt("uchain", Boolean.TRUE);
                jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.f34553fo.mo28235i()));
                jSONObject.putOpt("req_id", this.f34553fo.mo28151cp());
                boolValueOf = Boolean.valueOf(this.f34553fo.mo28378s_());
                jSONObject.putOpt("web_meta", boolValueOf);
            } catch (Exception unused4) {
            }
            C10944h.m53426vf().m53484vf("open_detail_page", "native", 0, jSONObject);
            return false;
        } catch (Throwable th) {
            try {
                jSONObject.putOpt("uchain", Boolean.TRUE);
                jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.f34553fo.mo28235i()));
                jSONObject.putOpt("req_id", this.f34553fo.mo28151cp());
                jSONObject.putOpt("web_meta", Boolean.valueOf(this.f34553fo.mo28378s_()));
            } catch (Exception unused5) {
            }
            C10944h.m53426vf().m53484vf("open_detail_page", "native", 0, jSONObject);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public C7088k m35746t() {
        return C10556t.m51574vf(this.f34553fo, this.f34564z);
    }
}
