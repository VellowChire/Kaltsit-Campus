package com.byazt.bhj;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.common.p117d.C4556f;
import com.anythink.core.common.p119f.C4576a;
import com.byazt.aze.C7132fo;
import com.byazt.aze.C7134h;
import com.byazt.aze.C7142vf;
import com.byazt.p258ah.C6976a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.module.builtin.WXStorageModule;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bhj.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1101, 16})
public class C7238vf {

    /* JADX INFO: renamed from: vf */
    public JSONObject f30357vf;

    public C7238vf() {
        this.f30357vf = new JSONObject();
    }

    public C7238vf(JSONObject jSONObject) {
        this.f30357vf = jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public static C7238vf m29893vf(long j, Context context, @Nullable Thread thread, @NonNull Throwable th) {
        if (j == 0) {
            j = System.currentTimeMillis();
        }
        C7238vf c7238vf = new C7238vf();
        c7238vf.m29906vf("isJava", (Object) 1);
        c7238vf.m29906vf(C4576a.a.f11990b, "java_crash");
        c7238vf.m29906vf("timestamp", Long.valueOf(System.currentTimeMillis()));
        c7238vf.m29906vf("data", C7134h.m29154vf(th));
        c7238vf.m29906vf("isOOM", Boolean.valueOf(C7134h.m29152a(th)));
        c7238vf.m29906vf("crash_time", Long.valueOf(j));
        c7238vf.m29906vf(ContentProviderManager.PLUGIN_PROCESS_NAME, C7142vf.m29205dt(context));
        if (!C7142vf.m29204a(context)) {
            c7238vf.m29906vf("remote_process", (Object) 1);
        }
        C7142vf.m29211vf(context, c7238vf.m29905vf());
        String name = thread == null ? null : thread.getName();
        if (name != null) {
            c7238vf.m29906vf("crash_thread_name", name);
        }
        c7238vf.m29906vf("all_thread_stacks", C7134h.m29157vf(name));
        return c7238vf;
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m29905vf() {
        return this.f30357vf;
    }

    /* JADX INFO: renamed from: vf */
    public C7238vf m29900vf(C7236a c7236a) {
        m29906vf(ProtocolConst.VAL_POSITION_HEADER, c7236a.m29883vf());
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7238vf m29898vf(long j) {
        try {
            m29906vf(C4556f.f11233a, Long.valueOf(j));
            m29906vf("app_start_time_readable", new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss", Locale.getDefault()).format(new Date(j)));
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7238vf m29901vf(@NonNull String str) {
        if (!TextUtils.isEmpty(str)) {
            m29906vf("session_id", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7238vf m29899vf(C6976a c6976a) {
        m29906vf("activity_trace", c6976a.m26726vf());
        m29906vf("running_tasks", c6976a.m26724a());
        return this;
    }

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
    /* JADX INFO: renamed from: vf */
    public C7238vf m29903vf(Map<String, Integer> map) {
        JSONArray jSONArray = new JSONArray();
        if (map == null) {
            this.f30357vf.put("plugin_info", jSONArray);
            return this;
        }
        for (String str : map.keySet()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("package_name", str);
            jSONObject.put("version_code", map.get(str));
            jSONArray.put(jSONObject);
        }
        this.f30357vf.put("plugin_info", jSONArray);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C7238vf m29895a(Map<Integer, String> map) {
        if (map != null && map.size() > 0) {
            JSONObject jSONObject = new JSONObject();
            for (Integer num : map.keySet()) {
                try {
                    jSONObject.put(String.valueOf(num), map.get(num));
                } catch (JSONException e) {
                    C7132fo.m29143a(e);
                }
            }
            try {
                this.f30357vf.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.SDK_INFO, jSONObject);
            } catch (JSONException e2) {
                C8826qa.m41139vf(e2);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7238vf m29897vf(int i, String str) {
        try {
            this.f30357vf.put("miniapp_id", i);
            this.f30357vf.put("miniapp_version", str);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7238vf m29902vf(List<String> list) {
        JSONArray jSONArray = new JSONArray();
        if (list == null || list.isEmpty()) {
            m29906vf("patch_info", jSONArray);
            return this;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        m29906vf("patch_info", jSONArray);
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7238vf m29904vf(JSONObject jSONObject) {
        m29906vf(WXStorageModule.NAME, jSONObject);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C7238vf m29894a(List<String> list) {
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        m29906vf("logcat", jSONArray);
        return this;
    }

    /* JADX INFO: renamed from: t */
    public C7238vf m29896t(Map<? extends String, ? extends String> map) {
        if (map != null) {
            JSONObject jSONObject = new JSONObject();
            for (String str : map.keySet()) {
                try {
                    jSONObject.put(str, map.get(str));
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
            }
            m29906vf("filters", jSONObject);
        }
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public void m29906vf(@NonNull String str, @Nullable Object obj) {
        try {
            this.f30357vf.put(str, obj);
        } catch (Exception e) {
            C7132fo.m29143a(e);
        }
    }
}
