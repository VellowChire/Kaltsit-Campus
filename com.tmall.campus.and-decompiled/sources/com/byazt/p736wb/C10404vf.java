package com.byazt.p736wb;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4582g;
import com.byazt.fal.InterfaceC7747a;
import com.byazt.p271az.C7088k;
import com.byazt.p500lg.C8788t;
import com.byazt.p505ln.C8805a;
import com.byazt.p505ln.C8816jq;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p575oy.C9414td;
import com.byazt.p608qk.InterfaceC9607vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11136po;
import com.byazt.uwb.InterfaceC10285y;
import com.byazt.wuu.C10555a;
import com.byazt.wuu.C10556t;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wb.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 834, 16})
public class C10404vf implements InterfaceC9607vf {

    /* JADX INFO: renamed from: a */
    public final Context f47313a;

    /* JADX INFO: renamed from: dt */
    public boolean f47314dt;

    /* JADX INFO: renamed from: fo */
    public Map<String, Object> f47315fo;

    /* JADX INFO: renamed from: g */
    public Map<String, Object> f47316g;

    /* JADX INFO: renamed from: i */
    public final String f47317i;

    /* JADX INFO: renamed from: l */
    public final JSONObject f47318l;

    /* JADX INFO: renamed from: mj */
    public String f47319mj;

    /* JADX INFO: renamed from: w */
    public final int f47322w;

    /* JADX INFO: renamed from: y */
    public InterfaceC7747a f47323y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC10285y f47324z;

    /* JADX INFO: renamed from: vf */
    public boolean f47321vf = false;

    /* JADX INFO: renamed from: t */
    public final Map<String, Object> f47320t = new HashMap();

    public C10404vf(InterfaceC10285y interfaceC10285y, Context context, String str, int i, Map<String, Object> map, Map<String, Object> map2, JSONObject jSONObject) {
        this.f47324z = interfaceC10285y;
        this.f47313a = context;
        this.f47317i = str;
        this.f47322w = i;
        this.f47316g = map;
        this.f47315fo = map2;
        this.f47318l = jSONObject;
    }

    @Override // com.byazt.p608qk.InterfaceC9607vf
    /* JADX INFO: renamed from: vf */
    public boolean mo35721vf(Map<String, Object> map) {
        InterfaceC10285y interfaceC10285y = this.f47324z;
        if (interfaceC10285y == null) {
            C10556t.m51587vf(this.f47316g, C8788t.f39000dt);
            return false;
        }
        return m50856vf(C10555a.m51551vf(this.f47321vf, C10556t.m51574vf(interfaceC10285y, this.f47316g), this.f47314dt, this.f47320t));
    }

    /* JADX INFO: renamed from: vf */
    public void m50854vf(InterfaceC7747a interfaceC7747a) {
        this.f47323y = interfaceC7747a;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m50856vf(Class cls) {
        this.f47321vf = false;
        C10944h.m53426vf().m53484vf("landing_page", "native", 0, m50852vf());
        if (this.f47324z.mo28209g() == 2) {
            return m50850a(this.f47324z.mo28513y());
        }
        InterfaceC7747a interfaceC7747a = this.f47323y;
        if (interfaceC7747a != null && new C10403a(interfaceC7747a).mo35721vf(new HashMap())) {
            return true;
        }
        Intent intent = new Intent(this.f47313a, (Class<?>) cls);
        if (!(this.f47313a instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("is_outer_click", true);
        intent.putExtra("get_phone_num_status", this.f47324z.mo28301mj());
        m50853vf(intent);
        C8805a.m40974vf(this.f47313a, intent, new C8805a.vf() { // from class: com.byazt.wb.vf.1
            @Override // com.byazt.p505ln.C8805a.vf
            /* JADX INFO: renamed from: vf */
            public void mo32160vf(Throwable th) {
            }

            @Override // com.byazt.p505ln.C8805a.vf
            /* JADX INFO: renamed from: vf */
            public void mo32159vf() {
                C10404vf.this.f47316g.put("is_open_web_page", Boolean.TRUE);
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m50852vf() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("ext", this.f47324z.mo28488w_());
            jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.f47324z.mo28235i()));
            jSONObject.putOpt("req_id", this.f47324z.mo28151cp());
            Boolean bool = Boolean.TRUE;
            jSONObject.putOpt("uchain", bool);
            jSONObject.putOpt("uchain_old", bool);
            jSONObject.putOpt("interaction_type", Integer.valueOf(this.f47324z.mo28209g()));
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private boolean m50850a(String str) {
        if (!C8816jq.m41022vf(str)) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        try {
            intent.setData(Uri.parse(str));
            if (!(this.f47313a instanceof Activity)) {
                intent.addFlags(268435456);
            }
            C8805a.m40974vf(this.f47313a, intent, null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m50855vf(String str) {
        this.f47319mj = str;
    }

    /* JADX INFO: renamed from: vf */
    private void m50853vf(Intent intent) {
        if (this.f47324z == null) {
            return;
        }
        Map<String, Object> map = this.f47316g;
        if (map != null) {
            this.f47320t.putAll(map);
        }
        Map<String, Object> map2 = this.f47315fo;
        if (map2 != null) {
            this.f47320t.putAll(map2);
        }
        this.f47320t.remove(AtomString.ATOM_EXT_context);
        if (TextUtils.isEmpty(this.f47319mj)) {
            this.f47319mj = this.f47324z.mo28513y();
        }
        this.f47320t.put("url", this.f47319mj);
        this.f47320t.put("gecko_id", this.f47324z.mo28389t());
        this.f47320t.put("web_title", this.f47324z.mo28422v_());
        this.f47320t.put(PluginConstants.KEY_SDK_VERSION, Integer.valueOf(C9414td.f41929dt));
        this.f47320t.put("adid", this.f47324z.mo28171dt());
        this.f47320t.put("log_extra", this.f47324z.mo28488w_());
        this.f47320t.put(C4582g.a.f12064p, this.f47324z.mo28117a());
        this.f47320t.put("event_tag", this.f47317i);
        int i = this.f47322w;
        int i2 = -1;
        if (i != -1) {
            this.f47320t.put("landing_page_source", Integer.valueOf(i));
        }
        this.f47320t.put("is_outer_click", Boolean.TRUE);
        InterfaceC10285y interfaceC10285y = this.f47324z;
        if (interfaceC10285y instanceof C7088k) {
            C11136po.m54566vf(this.f47320t, (C7088k) interfaceC10285y);
        } else {
            JSONObject jSONObject = this.f47318l;
            if (jSONObject != null) {
                C11136po.m54568vf(this.f47320t, jSONObject, interfaceC10285y.mo28330ot());
            }
        }
        Object objRemove = this.f47320t.remove("landing_page_source");
        if (!(objRemove == null || TextUtils.isEmpty(objRemove.toString()))) {
            try {
                i2 = Integer.parseInt(objRemove.toString());
            } catch (Exception unused) {
            }
        }
        intent.putExtra("landing_page_source", i2);
        for (Map.Entry<String, Object> entry : this.f47320t.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && !"log_extra".equals(key)) {
                intent.putExtra(key, value.toString());
            }
        }
        intent.putExtra("web_dl_factors", C10556t.m51558a(this.f47316g));
    }
}
