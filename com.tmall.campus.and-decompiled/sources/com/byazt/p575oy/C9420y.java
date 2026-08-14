package com.byazt.p575oy;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.cxp.C7461dt;
import com.byazt.cxp.C7462i;
import com.byazt.cxp.C7463t;
import com.byazt.mad.C8892t;
import com.byazt.p271az.C7088k;
import com.byazt.p278bf.C7172g;
import com.byazt.p353ep.C7669a;
import com.byazt.p364fe.C7763dt;
import com.byazt.p364fe.C7764t;
import com.byazt.p399gv.C8069ju;
import com.byazt.p411hi.C8130dt;
import com.byazt.p443ip.C8391vf;
import com.byazt.p505ln.C8809dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8830tn;
import com.byazt.p524mk.C8957vf;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p562oh.C9289dt;
import com.byazt.p610qo.C9619dt;
import com.byazt.p615qt.C9665i;
import com.byazt.p623rd.C9729qa;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p670ta.C10096vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p763xd.C10673y;
import com.byazt.p763xd.InterfaceC10667i;
import com.byazt.p767xh.C10726dt;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11144vf;
import com.byazt.p817zn.DeviceUtils;
import com.byazt.wbk.C10407i;
import com.byazt.wft.C10438t;
import com.byazt.xlh.InterfaceC10751t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kuaishou.weapon.p887p0.C12930bg;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.oy.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C9420y {

    /* JADX INFO: renamed from: vf */
    public static final C7763dt f42017vf = new vf();

    /* JADX INFO: renamed from: a */
    public volatile String f42018a;

    /* JADX INFO: renamed from: ab */
    public boolean f42019ab;

    /* JADX INFO: renamed from: c */
    public Function<SparseArray<Object>, Object> f42020c;

    /* JADX INFO: renamed from: cp */
    public volatile int f42021cp;

    /* JADX INFO: renamed from: cz */
    public String f42022cz;

    /* JADX INFO: renamed from: dt */
    public volatile boolean f42023dt;

    /* JADX INFO: renamed from: e */
    public HashMap<String, Object> f42024e;

    /* JADX INFO: renamed from: f */
    public volatile InterfaceC10751t f42025f;

    /* JADX INFO: renamed from: fj */
    public t f42026fj;

    /* JADX INFO: renamed from: fo */
    public volatile boolean f42027fo;

    /* JADX INFO: renamed from: g */
    public volatile int f42028g;

    /* JADX INFO: renamed from: gn */
    public int f42029gn;

    /* JADX INFO: renamed from: h */
    public volatile C11144vf f42030h;

    /* JADX INFO: renamed from: i */
    public volatile String f42031i;

    /* JADX INFO: renamed from: jq */
    public volatile boolean f42032jq;

    /* JADX INFO: renamed from: ju */
    public Bitmap f42033ju;

    /* JADX INFO: renamed from: k */
    public String f42034k;

    /* JADX INFO: renamed from: l */
    public volatile boolean f42035l;

    /* JADX INFO: renamed from: lg */
    public volatile C7763dt f42036lg;

    /* JADX INFO: renamed from: m */
    public C8130dt f42037m;

    /* JADX INFO: renamed from: mg */
    public int f42038mg;

    /* JADX INFO: renamed from: mj */
    public volatile String f42039mj;

    /* JADX INFO: renamed from: mp */
    public boolean f42040mp;

    /* JADX INFO: renamed from: n */
    public long f42041n;

    /* JADX INFO: renamed from: ot */
    public volatile boolean f42042ot;

    /* JADX INFO: renamed from: p */
    public volatile JSONObject f42043p;

    /* JADX INFO: renamed from: po */
    public volatile boolean f42044po;

    /* JADX INFO: renamed from: pw */
    public boolean f42045pw;

    /* JADX INFO: renamed from: qa */
    public String f42046qa;

    /* JADX INFO: renamed from: r */
    public C9399i f42047r;

    /* JADX INFO: renamed from: s */
    public boolean f42048s;

    /* JADX INFO: renamed from: t */
    public volatile String f42049t;

    /* JADX INFO: renamed from: td */
    public volatile Function<SparseArray<Object>, Object> f42050td;

    /* JADX INFO: renamed from: tn */
    public volatile boolean f42051tn;

    /* JADX INFO: renamed from: w */
    public volatile String f42052w;

    /* JADX INFO: renamed from: ww */
    public boolean f42053ww;

    /* JADX INFO: renamed from: xj */
    public volatile String f42054xj;

    /* JADX INFO: renamed from: y */
    public volatile C8957vf f42055y;

    /* JADX INFO: renamed from: yz */
    public int f42056yz;

    /* JADX INFO: renamed from: z */
    public final Set<Integer> f42057z;

    /* JADX INFO: renamed from: vf */
    public boolean m44954vf() {
        return this.f42030h != null && this.f42030h.m54660a();
    }

    /* JADX INFO: renamed from: vf */
    public boolean m44957vf(boolean z) {
        return this.f42030h != null && this.f42030h.m54672vf(z);
    }

    /* JADX INFO: renamed from: vf */
    public void m44948vf(String str) {
        this.f42054xj = str;
    }

    /* JADX INFO: renamed from: vf */
    public String m44940vf(C7088k c7088k) {
        if (TextUtils.isEmpty(this.f42054xj)) {
            this.f42054xj = C7172g.m29373vf(c7088k, false);
        }
        return this.f42054xj;
    }

    /* JADX INFO: renamed from: a */
    public boolean m44872a() {
        if (!this.f42053ww) {
            this.f42053ww = true;
            try {
                ShortcutManager shortcutManager = (ShortcutManager) C9390c.getContext().getSystemService(ShortcutManager.class);
                if (shortcutManager != null) {
                    this.f42045pw = shortcutManager.isRequestPinShortcutSupported();
                }
            } catch (Throwable unused) {
            }
        }
        return this.f42045pw;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m44955vf(Activity activity) {
        return this.f42030h != null && this.f42030h.m54670vf(activity);
    }

    /* JADX INFO: renamed from: t */
    public C11144vf m44932t() {
        if (this.f42030h == null) {
            m44866t(C9390c.getContext());
        }
        return this.f42030h;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m44888dt() {
        return C8892t.m41322vf().m41332w();
    }

    /* JADX INFO: renamed from: i */
    public String m44901i() {
        return C8892t.m41322vf().m41326a();
    }

    /* JADX INFO: renamed from: w */
    public boolean m44961w() {
        return this.f42044po;
    }

    /* JADX INFO: renamed from: mj */
    public boolean m44919mj() {
        return C8892t.m41322vf().m41330mj();
    }

    /* JADX INFO: renamed from: y */
    public boolean m44968y() {
        return m44898g() && C10096vf.m49114t();
    }

    /* JADX INFO: renamed from: g */
    public boolean m44898g() {
        return !m44895fo() && m44919mj();
    }

    /* JADX INFO: renamed from: fo */
    public boolean m44895fo() {
        return C8892t.m41322vf().m41333y();
    }

    /* JADX INFO: renamed from: z */
    public boolean m44974z() {
        return C8892t.m41322vf().m41328g();
    }

    /* JADX INFO: renamed from: l */
    public void m44910l() {
        C8892t.m41322vf().m41329i();
    }

    /* JADX INFO: renamed from: ju */
    public boolean m44908ju() {
        return C8892t.m41322vf().m41331t();
    }

    private C9420y() {
        this.f42055y = new C8957vf(2);
        this.f42028g = 0;
        this.f42027fo = true;
        this.f42057z = Collections.synchronizedSet(new HashSet());
        this.f42035l = false;
        this.f42033ju = null;
        this.f42032jq = false;
        this.f42051tn = true;
        this.f42042ot = true;
        this.f42021cp = 0;
        this.f42043p = new JSONObject();
        this.f42024e = new HashMap<>();
        this.f42045pw = false;
        this.f42053ww = false;
        this.f42050td = null;
        this.f42056yz = -1;
        this.f42038mg = -1;
        this.f42029gn = -1;
        this.f42041n = -1L;
        this.f42019ab = false;
        this.f42040mp = false;
        this.f42034k = null;
    }

    /* JADX INFO: renamed from: h */
    public void m44900h() {
        m44912lg();
        Context context = C9390c.getContext();
        this.f42057z.add(4);
        m44866t(context);
    }

    /* JADX INFO: renamed from: lg */
    public void m44912lg() {
        this.f42044po = C10096vf.m49110a();
    }

    /* JADX INFO: renamed from: t */
    private void m44866t(Context context) {
        if (this.f42030h != null) {
            return;
        }
        this.f42030h = new C11144vf();
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this.f42030h);
        } else {
            if (context == null || context.getApplicationContext() == null) {
                return;
            }
            ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(this.f42030h);
        }
    }

    /* JADX INFO: renamed from: com.byazt.oy.y$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 37, 2109})
    public static class a {

        /* JADX INFO: renamed from: vf */
        public static C9420y f42061vf = new C9420y();
    }

    /* JADX INFO: renamed from: qa */
    public static C9420y m44864qa() {
        return a.f42061vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m44945vf(C7763dt c7763dt) {
        this.f42036lg = c7763dt;
    }

    /* JADX INFO: renamed from: cz */
    public C7763dt m44880cz() {
        return new C9409pw(m44938tn());
    }

    /* JADX INFO: renamed from: jq */
    public String m44906jq() {
        return this.f42034k;
    }

    /* JADX INFO: renamed from: a */
    public void m44870a(String str) {
        this.f42034k = str;
    }

    /* JADX INFO: renamed from: tn */
    public C7763dt m44938tn() {
        if (this.f42036lg == null || this.f42036lg.isDefaultController()) {
            this.f42036lg = m44877bp() ? f42017vf : m44856gq();
        }
        return this.f42036lg;
    }

    /* JADX INFO: renamed from: gt */
    private InterfaceC10751t m44857gt() {
        if (this.f42025f == null) {
            synchronized (this) {
                try {
                    if (this.f42025f == null) {
                        this.f42025f = C10726dt.m52709vf(this.f42018a, "sp_global_info");
                    }
                } finally {
                }
            }
        }
        return this.f42025f;
    }

    /* JADX INFO: renamed from: c */
    public boolean m44878c() {
        return m44857gt().get("sdk_activate_init", true);
    }

    /* JADX INFO: renamed from: a */
    public void m44871a(boolean z) {
        m44857gt().put("sdk_activate_init", z);
    }

    /* JADX INFO: renamed from: ot */
    public String m44925ot() {
        return this.f42018a;
    }

    /* JADX INFO: renamed from: t */
    public void m44933t(String str) {
        m44863lg(str);
        this.f42018a = str;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_id", str);
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.6.1.1");
            jSONObject.put(PluginConstants.KEY_SDK_VERSION, C9414td.f41932i);
            this.f42043p.put("com.byted.pangle", jSONObject);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: cp */
    public String m44879cp() {
        return this.f42049t;
    }

    /* JADX INFO: renamed from: dt */
    public void m44886dt(String str) {
        m44865qa(str);
        this.f42049t = str;
    }

    /* JADX INFO: renamed from: p */
    public boolean m44926p() {
        return this.f42023dt;
    }

    /* JADX INFO: renamed from: t */
    public void m44934t(boolean z) {
        this.f42023dt = z;
    }

    /* JADX INFO: renamed from: e */
    public String m44889e() {
        if (!TextUtils.isEmpty(this.f42031i)) {
            return this.f42031i;
        }
        return C7461dt.m31667vf().m31679dt("");
    }

    /* JADX INFO: renamed from: i */
    public void m44903i(String str) {
        m44855cz(str);
        this.f42031i = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m44941vf(int i) {
        this.f42055y = new C8957vf(i, true);
    }

    /* JADX INFO: renamed from: pw */
    public C8957vf m44928pw() {
        return this.f42055y;
    }

    /* JADX INFO: renamed from: ww */
    public String m44962ww() {
        if (!TextUtils.isEmpty(this.f42052w)) {
            return this.f42052w;
        }
        return C7461dt.m31667vf().m31711w("");
    }

    /* JADX INFO: renamed from: td */
    public Map<String, Object> m44937td() {
        if (!this.f42024e.isEmpty()) {
            return this.f42024e;
        }
        String strM31714y = C7461dt.m31667vf().m31714y("");
        this.f42024e.putAll(TextUtils.isEmpty(strM31714y) ? m44858h(strM31714y) : new HashMap<>());
        return this.f42024e;
    }

    /* JADX INFO: renamed from: w */
    public void m44959w(final String str) {
        m44860jq(str);
        ((InterfaceC9804fj) C9619dt.getService("thread_service")).executeFastTask(new Runnable() { // from class: com.byazt.oy.y.1
            @Override // java.lang.Runnable
            public void run() {
                C9420y.this.m44861ju(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ju */
    public void m44861ju(String str) {
        JSONArray jSONArray;
        try {
            jSONArray = TextUtils.isEmpty(str) ? new JSONArray() : new JSONArray(str);
        } catch (Exception unused) {
            jSONArray = new JSONArray();
        }
        HashMap map = new HashMap();
        JSONArray jSONArray2 = new JSONArray();
        boolean z = false;
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                if (!jSONObjectOptJSONObject.isNull("__name__")) {
                    String strOptString = jSONObjectOptJSONObject.optString("__name__");
                    String strOptString2 = jSONObjectOptJSONObject.optString("value");
                    if (!TextUtils.isEmpty(strOptString)) {
                        map.put(strOptString, strOptString2);
                    }
                } else if ("csj_rit_list".equals(jSONObjectOptJSONObject.optString("name"))) {
                    m44896g(jSONObjectOptJSONObject.optString("value"));
                    jSONArray.remove(i);
                    z = true;
                } else {
                    jSONArray2.put(jSONObjectOptJSONObject);
                }
            }
        }
        if (z) {
            this.f42052w = jSONArray.toString();
        } else {
            this.f42052w = str;
        }
        if ((jSONArray2.length() == 0 && map.isEmpty()) || jSONArray2.length() != 0) {
            this.f42052w = jSONArray2.toString();
        }
        if (map.isEmpty()) {
            return;
        }
        this.f42024e.putAll(map);
    }

    /* JADX INFO: renamed from: a */
    public void m44869a(int i) {
        this.f42028g = i;
    }

    /* JADX INFO: renamed from: yz */
    public int m44971yz() {
        if (C7669a.m33293vf()) {
            return m44857gt().get("title_bar_theme", 0);
        }
        return this.f42028g;
    }

    /* JADX INFO: renamed from: dt */
    public void m44887dt(boolean z) {
        this.f42027fo = z;
    }

    /* JADX INFO: renamed from: mg */
    public boolean m44915mg() {
        if (C7669a.m33293vf()) {
            return m44857gt().get("allow_show_notify", true);
        }
        return this.f42027fo;
    }

    /* JADX INFO: renamed from: i */
    public void m44904i(boolean z) {
        m44934t(z);
    }

    /* JADX INFO: renamed from: mj */
    public void m44917mj(String str) {
        m44959w(str);
        if (C7669a.m33293vf()) {
            C7461dt.m31667vf().m31687i(str);
            C7461dt.m31667vf().m31693mj(m44867vf(this.f42024e));
        }
    }

    /* JADX INFO: renamed from: y */
    public void m44966y(String str) {
        m44903i(str);
        C7461dt.m31667vf().m31699t(str);
    }

    /* JADX INFO: renamed from: vf */
    public void m44952vf(boolean z, SparseArray<Object> sparseArray) {
        C8826qa.m41125dt("bstsdk", "bst(true) stat-quit, run new pl");
        this.f42032jq = z;
        C10096vf.m49115vf(true);
        C8826qa.m41136vf("bstsdk", "setQuitWork, resultValues: " + sparseArray);
        ((InterfaceC9804fj) C9619dt.getService("thread_service")).postIOTask(new Runnable() { // from class: com.byazt.oy.y.2
            @Override // java.lang.Runnable
            public void run() {
                C9420y.unregisterReceiver();
                C9665i.m46183vf().m46186a();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void unregisterReceiver() {
        DeviceUtils.m54198z();
        DeviceUtils.m54182l();
    }

    /* JADX INFO: renamed from: gn */
    public boolean m44899gn() {
        return this.f42032jq;
    }

    /* JADX INFO: renamed from: n */
    public void m44921n() {
        C7461dt.m31667vf().m31672a(this.f42021cp);
        C7461dt.m31667vf().m31699t(this.f42031i);
        C7461dt.m31667vf().m31687i(this.f42052w);
        C7461dt.m31667vf().m31693mj(m44867vf(this.f42024e));
        m44857gt().put("title_bar_theme", this.f42028g);
        m44857gt().put("allow_show_notify", this.f42027fo);
        C7461dt.m31667vf().m31674a(this.f42035l);
        Set<Integer> set = this.f42057z;
        if (set != null && !set.isEmpty()) {
            Iterator<Integer> it = this.f42057z.iterator();
            StringBuilder sb = new StringBuilder();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            m44857gt().put("network_state", sb.toString());
            return;
        }
        m44857gt().remove("network_state");
    }

    /* JADX INFO: renamed from: w */
    public void m44960w(boolean z) {
        this.f42019ab = z;
    }

    /* JADX INFO: renamed from: r */
    public boolean m44929r() {
        return this.f42019ab;
    }

    /* JADX INFO: renamed from: s */
    public boolean m44930s() {
        return this.f42040mp;
    }

    /* JADX INFO: renamed from: mj */
    public void m44918mj(boolean z) {
        this.f42040mp = z;
    }

    /* JADX INFO: renamed from: xj */
    public JSONObject m44964xj() {
        return this.f42043p;
    }

    /* JADX INFO: renamed from: vf */
    public void m44949vf(String str, String str2) {
        try {
            JSONObject jSONObjectOptJSONObject = this.f42043p.optJSONObject(str);
            if (jSONObjectOptJSONObject != null) {
                jSONObjectOptJSONObject.putOpt(PluginConstants.KEY_PLUGIN_VERSION, str2);
            }
        } catch (JSONException unused) {
            C8826qa.m41125dt("GlobalInfo", "JSONObject not found for name " + str + " when update plugin config.");
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m44950vf(String str, String str2, String str3, String str4) {
        try {
            JSONObject jSONObjectOptJSONObject = this.f42043p.optJSONObject(str);
            if (TextUtils.isEmpty(str4)) {
                str4 = this.f42018a;
            }
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            jSONObjectOptJSONObject.put("app_id", str4);
            jSONObjectOptJSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, str3);
            jSONObjectOptJSONObject.put(PluginConstants.KEY_SDK_VERSION, str2);
            this.f42043p.put(str, jSONObjectOptJSONObject);
        } catch (JSONException e) {
            C8826qa.m41121a("GlobalInfo", "addPluginConfig for " + str + " failed: " + e.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: fj */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m44892fj() {
        String string;
        JSONObject jSONObject = new JSONObject();
        try {
            String strM50862mj = C10407i.m50862mj();
            if (TextUtils.isEmpty(strM50862mj)) {
                strM50862mj = "2.0.0";
            }
            jSONObject.put("gdt_version", strM50862mj);
        } catch (JSONException unused) {
        }
        C8069ju.m36170vf();
        int iM50860g = C10407i.m50860g();
        if (iM50860g != 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(iM50860g);
            String string2 = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            for (int i = 0; i < string2.length(); i++) {
                sb2.append(string2.charAt(i));
                if (i != string2.length() - 1) {
                    sb2.append(".");
                }
            }
            if (!TextUtils.isEmpty(sb2.toString())) {
                string = sb2.toString();
            } else {
                string = "0.0.0.0";
            }
        }
        if (jSONObject.has("gdt_version")) {
            try {
                C10407i.m50866vf("dex_status", 1);
                jSONObject.put("app_id", this.f42018a);
                jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, string);
                jSONObject.put(PluginConstants.KEY_SDK_VERSION, "2.0.0.0");
                jSONObject.put("plugin_update_network", "2");
                this.f42043p.put("com.byted.mixed", jSONObject);
            } catch (JSONException unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m44944vf(Bundle bundle) {
        if (bundle == null || bundle.keySet().size() <= 0) {
            return;
        }
        for (String str : bundle.keySet()) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    Bundle bundle2 = bundle.getBundle(str);
                    if (bundle2 == null) {
                        return;
                    }
                    String string = bundle2.getString("app_id", this.f42018a);
                    m44950vf(str, bundle2.getString(PluginConstants.KEY_SDK_VERSION), bundle2.getString(PluginConstants.KEY_PLUGIN_VERSION), string);
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                }
            }
        }
    }

    /* JADX INFO: renamed from: po */
    public Function<SparseArray<Object>, Object> m44927po() {
        Function<SparseArray<Object>, Object> function = this.f42020c;
        if (function != null) {
            return function;
        }
        C9729qa c9729qaInstance = C9729qa.instance(C9390c.getContext());
        this.f42020c = c9729qaInstance;
        return c9729qaInstance;
    }

    /* JADX INFO: renamed from: t */
    public boolean m44935t(int i) {
        if (C7669a.m33293vf()) {
            String str = m44857gt().get("network_state", "");
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split(SymbolExpUtil.SYMBOL_COMMA);
                if (strArrSplit.length > 0) {
                    for (String str2 : strArrSplit) {
                        if (!TextUtils.isEmpty(str2) && String.valueOf(i).equals(str2)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        Set<Integer> set = this.f42057z;
        return set != null && set.contains(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: vf */
    public void m44953vf(int... iArr) {
        if (iArr == null) {
            return;
        }
        try {
            this.f42057z.clear();
            for (int i : iArr) {
                this.f42057z.add(Integer.valueOf(i));
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static final String m44867vf(Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (!TextUtils.isEmpty(entry.getKey())) {
                try {
                    jSONObject.putOpt(entry.getKey(), entry.getValue());
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                }
            }
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: h */
    private static final HashMap<String, Object> m44858h(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap<>();
        }
        HashMap<String, Object> map = new HashMap<>();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!TextUtils.isEmpty(next)) {
                    map.put(next, jSONObject.opt(next));
                }
            }
            return map;
        } catch (Exception unused) {
            return new HashMap<>();
        }
    }

    /* JADX INFO: renamed from: lg */
    private static void m44863lg(String str) {
        C8830tn.m41157vf(str, "appid不能为空");
    }

    /* JADX INFO: renamed from: qa */
    private static void m44865qa(String str) {
        C8830tn.m41157vf(str, "name不能为空");
    }

    /* JADX INFO: renamed from: cz */
    private static void m44855cz(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C8830tn.m41158vf(str.length() <= 1000, "keyword超长, 最长为1000");
    }

    /* JADX INFO: renamed from: jq */
    private static void m44860jq(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C8830tn.m41158vf(str.length() <= 20000, "data超长, 最长为20000");
    }

    /* JADX INFO: renamed from: ab */
    public C8130dt m44874ab() {
        if (this.f42037m == null) {
            this.f42037m = new C8130dt(10, 8);
        }
        return this.f42037m;
    }

    /* JADX INFO: renamed from: mp */
    public boolean m44920mp() {
        if (C7463t.m31802vf().m31809a()) {
            return C7461dt.m31667vf().m31709vf(false);
        }
        return this.f42035l;
    }

    /* JADX INFO: renamed from: y */
    public void m44967y(boolean z) {
        C9414td.f41931g = z;
        this.f42035l = z;
    }

    /* JADX INFO: renamed from: f */
    public Bitmap m44891f() {
        if (C7669a.m33293vf()) {
            return C8809dt.m40986vf(m44857gt().get("pause_icon", ""));
        }
        return this.f42033ju;
    }

    /* JADX INFO: renamed from: vf */
    public void m44943vf(Bitmap bitmap) {
        if (C7669a.m33293vf()) {
            String strM40987vf = C8809dt.m40987vf(bitmap);
            if (!TextUtils.isEmpty(strM40987vf)) {
                m44857gt().put("pause_icon", strM40987vf);
            }
        }
        this.f42033ju = bitmap;
    }

    /* JADX INFO: renamed from: m */
    public int m44914m() {
        if (C7463t.m31802vf().m31809a()) {
            int iM31677dt = C7461dt.m31667vf().m31677dt();
            return iM31677dt == Integer.MIN_VALUE ? this.f42021cp : iM31677dt;
        }
        return this.f42021cp;
    }

    /* JADX INFO: renamed from: dt */
    public void m44885dt(int i) {
        if (i < 0 || i > 2) {
            i = 0;
        }
        try {
            this.f42021cp = i;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: k */
    public String m44909k() {
        if (!C7463t.m31802vf().m31809a()) {
            return TextUtils.isEmpty(this.f42046qa) ? "" : this.f42046qa;
        }
        String str = m44857gt().get("tob_ab_sdk_version", "");
        return TextUtils.isEmpty(str) ? "" : str;
    }

    /* JADX INFO: renamed from: gq */
    private static C7763dt m44856gq() {
        return new C7763dt.vf().m34147a(true).m34156vf(true).m34154vf((C7764t) null).m34153t(true).m34155vf((String) null).m34149dt(true).m34146a((String) null).m34150i(true).m34152t((String) null).m34158w(true).m34148dt((String) null).m34151mj(false).m34157vf();
    }

    /* JADX INFO: renamed from: com.byazt.oy.y$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 37, MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN})
    public static final class vf extends C7763dt {
        @Override // com.byazt.p364fe.C7763dt
        public boolean isCanUsePermissionRecordAudio() {
            return false;
        }

        @Override // com.byazt.p364fe.C7763dt
        public boolean isDefaultController() {
            return true;
        }

        public vf() {
            super(null);
        }

        @Override // com.byazt.p364fe.C7763dt
        public boolean isCanUseLocation() {
            return "1".equals(C10438t.m50958vf(7, "1"));
        }

        @Override // com.byazt.p364fe.C7763dt
        public boolean alist() {
            return "1".equals(C10438t.m50958vf(17, "1"));
        }

        @Override // com.byazt.p364fe.C7763dt
        public boolean isCanUsePhoneState() {
            return "1".equals(C10438t.m50958vf(9, "1"));
        }

        @Override // com.byazt.p364fe.C7763dt
        public boolean isCanUseWifiState() {
            return "1".equals(C10438t.m50958vf(11, "1"));
        }

        @Override // com.byazt.p364fe.C7763dt
        public boolean isCanUseWriteExternal() {
            return "1".equals(C10438t.m50958vf(12, "1"));
        }

        @Override // com.byazt.p364fe.C7763dt
        public boolean isCanUseAndroidId() {
            return "1".equals(C10438t.m50958vf(22, "1"));
        }

        @Override // com.byazt.p364fe.C7763dt
        public boolean isCanUseMessage() {
            return "1".equals(C10438t.m50958vf(24, "1"));
        }

        @Override // com.byazt.p364fe.C7763dt
        public C7764t getTTLocation() {
            String[] strArrSplit;
            String strM50958vf = C10438t.m50958vf(8, "");
            if (TextUtils.isEmpty(strM50958vf) || (strArrSplit = strM50958vf.split(SymbolExpUtil.SYMBOL_COMMA)) == null) {
                return null;
            }
            String str = strArrSplit.length > 0 ? strArrSplit[0] : "";
            String str2 = strArrSplit.length > 1 ? strArrSplit[1] : "";
            if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                return null;
            }
            return new C7764t.vf().m34162vf(Double.valueOf(str).doubleValue()).m34161a(Double.valueOf(str2).doubleValue()).m34163vf();
        }

        @Override // com.byazt.p364fe.C7763dt
        public String getDevImei() {
            return C10438t.m50958vf(10, "");
        }

        @Override // com.byazt.p364fe.C7763dt
        public String getMacAddress() {
            return C10438t.m50958vf(18, "");
        }

        @Override // com.byazt.p364fe.C7763dt
        public String getDevOaid() {
            return C10438t.m50958vf(13, "");
        }
    }

    /* JADX INFO: renamed from: bp */
    public boolean m44877bp() {
        return "5001121".equals(this.f42018a) && "com.union_test.toutiao".equals(C11136po.m54582y());
    }

    /* JADX INFO: renamed from: oi */
    public boolean m44923oi() {
        return "5001121".equals(this.f42018a);
    }

    /* JADX INFO: renamed from: sh */
    public boolean m44931sh() {
        try {
            if ("com.union_test.toutiao".equals(C9390c.getContext().getPackageName()) && "5001121".equals(this.f42018a)) {
                return true;
            }
            if ("com.pangolin_demo.toutiao".equals(C9390c.getContext().getPackageName()) && "5001121".equals(this.f42018a)) {
                return true;
            }
            if ("com.bytedance.mediation_demo".equals(C9390c.getContext().getPackageName()) && "5001121".equals(this.f42018a)) {
                return true;
            }
            if ("com.msdk.qa.monkey".equals(C9390c.getContext().getPackageName()) && "5001121".equals(this.f42018a)) {
                return true;
            }
            if (C9390c.getContext().getPackageName().contains("com.bytedance.mediation_demo_csj")) {
                return "5001121".equals(this.f42018a);
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: yq */
    public String m44970yq() {
        if (!TextUtils.isEmpty(this.f42022cz)) {
            return this.f42022cz;
        }
        InterfaceC10751t interfaceC10751tM44356vf = C9389a.m44356vf();
        String str = interfaceC10751tM44356vf.get("any_door_id", (String) null);
        this.f42022cz = str;
        if (!TextUtils.isEmpty(str)) {
            return this.f42022cz;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        interfaceC10751tM44356vf.put("any_door_id", strValueOf);
        this.f42022cz = strValueOf;
        return strValueOf;
    }

    /* JADX INFO: renamed from: em */
    public boolean m44890em() {
        return this.f42051tn;
    }

    /* JADX INFO: renamed from: g */
    public void m44897g(boolean z) {
        this.f42051tn = z;
    }

    /* JADX INFO: renamed from: i */
    public void m44902i(int i) {
        C7461dt.m31667vf().m31698t(i);
    }

    /* JADX INFO: renamed from: if */
    public int m44905if() {
        return C7461dt.m31667vf().m31678dt(0);
    }

    /* JADX INFO: renamed from: jr */
    public Function<SparseArray<Object>, Object> m44907jr() {
        return this.f42050td;
    }

    /* JADX INFO: renamed from: w */
    public Function<SparseArray<Object>, Object> m44958w(int i) {
        if (this.f42050td == null) {
            return null;
        }
        return (Function) this.f42050td.apply(C9289dt.m43885vf().m43888vf(10).m43890vf(Object.class).m43889vf(0, Integer.valueOf(i)).m43887a());
    }

    /* JADX INFO: renamed from: vf */
    public void m44951vf(Function<SparseArray<Object>, Object> function) {
        if (this.f42050td != null) {
            return;
        }
        this.f42050td = function;
    }

    /* JADX INFO: renamed from: b */
    public boolean m44876b() {
        return this.f42048s;
    }

    /* JADX INFO: renamed from: fo */
    public void m44894fo(boolean z) {
        this.f42048s = z;
    }

    /* JADX INFO: renamed from: o */
    public String m44922o() {
        return this.f42039mj;
    }

    /* JADX INFO: renamed from: g */
    public void m44896g(String str) {
        this.f42039mj = str;
        C10673y.m52179vf((InterfaceC10667i) null).m52189vf(true);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m44956vf(Context context) {
        if (C8391vf.m38418vf().m38422i()) {
            this.f42056yz = 2;
        } else {
            this.f42056yz = 1;
        }
        return this.f42056yz == 1;
    }

    /* JADX INFO: renamed from: a */
    public boolean m44873a(Context context) {
        if (C8391vf.m38418vf().m38422i()) {
            this.f42038mg = 2;
        } else {
            this.f42038mg = 1;
        }
        return this.f42038mg == 1;
    }

    /* JADX INFO: renamed from: mj */
    public void m44916mj(int i) {
        this.f42029gn = i;
    }

    /* JADX INFO: renamed from: u */
    public int m44939u() {
        return this.f42029gn;
    }

    /* JADX INFO: renamed from: vf */
    public void m44942vf(long j) {
        this.f42041n = j;
    }

    /* JADX INFO: renamed from: au */
    public long m44875au() {
        return this.f42041n;
    }

    /* JADX INFO: renamed from: vf */
    public void m44947vf(C11144vf.a aVar) {
        if (this.f42050td != null) {
            if (this.f42047r == null) {
                C9399i c9399i = new C9399i();
                this.f42047r = c9399i;
                c9399i.m44649vf(this.f42050td);
            }
            this.f42047r.m44648vf(aVar);
        }
    }

    /* JADX INFO: renamed from: dd */
    public String m44882dd() {
        try {
            if ((C9390c.m44357a().m52332mv() & 1) == 1) {
                return C7462i.m31753vf().m31765i();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: xp */
    public Object m44965xp() {
        WeakReference<Activity> weakReferenceM54665vf = this.f42030h.m54665vf();
        if (weakReferenceM54665vf != null) {
            return weakReferenceM54665vf.get();
        }
        Object objApply = this.f42050td != null ? this.f42050td.apply(C9289dt.m43885vf().m43888vf(14).m43890vf(Activity.class).m43887a()) : null;
        return objApply == null ? m44862kn() : objApply;
    }

    /* JADX INFO: renamed from: z */
    public void m44973z(boolean z) {
        m44857gt().put("update_advance_preview_mode", z);
        m44857gt().put("update_advance_preview_mode_time", System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: tc */
    public boolean m44936tc() {
        if (m44857gt().get("update_advance_preview_mode", false)) {
            long j = m44857gt().get("update_advance_preview_mode_time", -1L);
            if (j != -1) {
                if (System.currentTimeMillis() - j <= C12930bg.f54279s) {
                    return true;
                }
                m44973z(false);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: fo */
    public void m44893fo(String str) {
        m44857gt().put("toolsQueryHost", str);
    }

    /* JADX INFO: renamed from: dg */
    public String m44883dg() {
        return m44857gt().get("toolsQueryHost", "api-access.pangolin-sdk-toutiao.com");
    }

    /* JADX INFO: renamed from: z */
    public void m44972z(String str) {
        m44857gt().put("toolsAdPreviewUrl", str);
    }

    /* JADX INFO: renamed from: ls */
    public String m44913ls() {
        return m44857gt().get("toolsAdPreviewUrl", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/test-tool/0.0.4/html/ad_preview.html");
    }

    /* JADX INFO: renamed from: l */
    public void m44911l(String str) {
        m44857gt().put("toolsBasicInfUrl", str);
    }

    /* JADX INFO: renamed from: x */
    public String m44963x() {
        return m44857gt().get("toolsBasicInfUrl", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/test-tool/0.0.4/html/basic_info.html");
    }

    /* JADX INFO: renamed from: yf */
    public String m44969yf() {
        return m44857gt().get("adnDetailUrl", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/test-tool/0.0.4/html/adn_detail.html");
    }

    /* JADX INFO: renamed from: d */
    public String m44881d() {
        return m44857gt().get("ritDetailUrl", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/test-tool/0.0.4/html/rit_detail.html");
    }

    /* JADX INFO: renamed from: or */
    public String m44924or() {
        return m44857gt().get("codeidDetailUrl", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/test-tool/0.0.4/html/codeid_detail.html");
    }

    /* JADX INFO: renamed from: dh */
    public t m44884dh() {
        return this.f42026fj;
    }

    /* JADX INFO: renamed from: vf */
    public void m44946vf(t tVar) {
        this.f42026fj = tVar;
    }

    /* JADX INFO: renamed from: kn */
    public static Object m44862kn() {
        Map map;
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            map = (Map) declaredField.get(objInvoke);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        if (map != null && !map.isEmpty()) {
            for (Object obj : map.values()) {
                Class<?> cls2 = obj.getClass();
                Field declaredField2 = cls2.getDeclaredField("isTopResumedActivity");
                declaredField2.setAccessible(true);
                if (declaredField2.getBoolean(obj)) {
                    Field declaredField3 = cls2.getDeclaredField("activity");
                    declaredField3.setAccessible(true);
                    return declaredField3.get(obj);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: renamed from: com.byazt.oy.y$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 37, 2111})
    public static class t {

        /* JADX INFO: renamed from: a */
        public String f42062a;

        /* JADX INFO: renamed from: vf */
        public Map<String, Object> f42063vf;

        public t(Map<String, Object> map, String str) {
            this.f42063vf = map;
            this.f42062a = str;
        }

        /* JADX INFO: renamed from: vf */
        public void m44976vf(JSONObject jSONObject) throws JSONException {
            Map<String, Object> map;
            if (jSONObject == null || (map = this.f42063vf) == null || map.size() == 0 || TextUtils.isEmpty(this.f42062a)) {
                return;
            }
            for (Map.Entry<String, Object> entry : this.f42063vf.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            jSONObject.put("preview_ads", new JSONObject(this.f42062a));
        }
    }
}
