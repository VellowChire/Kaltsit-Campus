package com.byazt.p688tw;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.C10160dt;
import com.byazt.p688tw.C10166l;
import com.byazt.p688tw.C10173y;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.tw.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 845, 16})
public class C10171vf {

    /* JADX INFO: renamed from: a */
    public String f45945a;

    /* JADX INFO: renamed from: dt */
    public String f45946dt;

    /* JADX INFO: renamed from: fo */
    public Map<String, Object> f45947fo;

    /* JADX INFO: renamed from: g */
    public C10172w f45948g;

    /* JADX INFO: renamed from: h */
    public PluginValueSet f45949h;

    /* JADX INFO: renamed from: i */
    public boolean f45950i;

    /* JADX INFO: renamed from: ju */
    public Map<String, Object> f45951ju;

    /* JADX INFO: renamed from: l */
    public JSONObject f45952l;

    /* JADX INFO: renamed from: lg */
    public boolean f45953lg;

    /* JADX INFO: renamed from: mj */
    public C10173y f45954mj;

    /* JADX INFO: renamed from: t */
    public boolean f45955t;

    /* JADX INFO: renamed from: vf */
    public String f45956vf;

    /* JADX INFO: renamed from: w */
    public C10166l f45957w;

    /* JADX INFO: renamed from: y */
    public C10160dt f45958y;

    /* JADX INFO: renamed from: z */
    public boolean f45959z;

    private C10171vf(vf vfVar) {
        this.f45956vf = vfVar.f45971vf;
        this.f45945a = vfVar.f45960a;
        this.f45955t = vfVar.f45970t;
        this.f45946dt = vfVar.f45961dt;
        this.f45950i = vfVar.f45965i;
        if (vfVar.f45972w == null) {
            this.f45957w = new C10166l.vf().m49585vf();
        } else {
            this.f45957w = vfVar.f45972w;
        }
        if (vfVar.f45969mj == null) {
            this.f45954mj = new C10173y.vf().m49660vf();
        } else {
            this.f45954mj = vfVar.f45969mj;
        }
        if (vfVar.f45973y == null) {
            this.f45958y = new C10160dt.vf().m49517vf();
        } else {
            this.f45958y = vfVar.f45973y;
        }
        if (vfVar.f45963g == null) {
            this.f45948g = new C10172w();
        } else {
            this.f45948g = vfVar.f45963g;
        }
        this.f45947fo = vfVar.f45962fo;
        this.f45959z = vfVar.f45974z;
        this.f45952l = vfVar.f45967l;
        this.f45951ju = vfVar.f45966ju;
        this.f45949h = vfVar.f45964h;
        this.f45953lg = vfVar.f45968lg;
    }

    /* JADX INFO: renamed from: com.byazt.tw.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 845, 303})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f45960a;

        /* JADX INFO: renamed from: fo */
        public Map<String, Object> f45962fo;

        /* JADX INFO: renamed from: g */
        public C10172w f45963g;

        /* JADX INFO: renamed from: h */
        public PluginValueSet f45964h;

        /* JADX INFO: renamed from: ju */
        public Map<String, Object> f45966ju;

        /* JADX INFO: renamed from: l */
        public JSONObject f45967l;

        /* JADX INFO: renamed from: lg */
        public boolean f45968lg;

        /* JADX INFO: renamed from: mj */
        public C10173y f45969mj;

        /* JADX INFO: renamed from: vf */
        public String f45971vf;

        /* JADX INFO: renamed from: w */
        public C10166l f45972w;

        /* JADX INFO: renamed from: y */
        public C10160dt f45973y;

        /* JADX INFO: renamed from: t */
        public boolean f45970t = false;

        /* JADX INFO: renamed from: dt */
        public String f45961dt = "";

        /* JADX INFO: renamed from: i */
        public boolean f45965i = false;

        /* JADX INFO: renamed from: z */
        public boolean f45974z = false;

        /* JADX INFO: renamed from: vf */
        public vf m49628vf(String str) {
            this.f45971vf = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m49619a(String str) {
            this.f45960a = str;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m49631vf(boolean z) {
            this.f45970t = z;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m49622t(@NonNull String str) {
            this.f45961dt = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m49620a(boolean z) {
            this.f45965i = z;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m49624vf(@NonNull C10166l c10166l) {
            this.f45972w = c10166l;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m49626vf(@NonNull C10173y c10173y) {
            this.f45969mj = c10173y;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m49625vf(@NonNull C10172w c10172w) {
            this.f45963g = c10172w;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m49629vf(Map<String, Object> map) {
            if (map != null && !map.isEmpty()) {
                if (this.f45962fo == null) {
                    this.f45962fo = new HashMap();
                }
                this.f45962fo.putAll(map);
            }
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m49623t(boolean z) {
            this.f45974z = z;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m49630vf(JSONObject jSONObject) {
            this.f45967l = jSONObject;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m49627vf(PluginValueSet pluginValueSet) {
            this.f45964h = pluginValueSet;
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m49621dt(boolean z) {
            this.f45968lg = z;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C10171vf m49632vf() {
            return new C10171vf(this);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: vf */
    public String m49600vf() {
        return this.f45956vf;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public String m49589a() {
        return this.f45945a;
    }

    /* JADX INFO: renamed from: t */
    public boolean m49599t() {
        return this.f45955t;
    }

    @Nullable
    /* JADX INFO: renamed from: dt */
    public String m49590dt() {
        return this.f45946dt;
    }

    /* JADX INFO: renamed from: i */
    public boolean m49594i() {
        return this.f45950i;
    }

    @NonNull
    /* JADX INFO: renamed from: w */
    public C10166l m49601w() {
        return this.f45957w;
    }

    @NonNull
    /* JADX INFO: renamed from: mj */
    public C10173y m49598mj() {
        return this.f45954mj;
    }

    @Nullable
    /* JADX INFO: renamed from: y */
    public C10160dt m49602y() {
        return this.f45958y;
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public C10172w m49592g() {
        return this.f45948g;
    }

    @Nullable
    /* JADX INFO: renamed from: fo */
    public Map<String, Object> m49591fo() {
        return this.f45947fo;
    }

    /* JADX INFO: renamed from: z */
    public boolean m49603z() {
        return this.f45959z;
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public JSONObject m49596l() {
        return this.f45952l;
    }

    @Nullable
    /* JADX INFO: renamed from: ju */
    public Map<String, Object> m49595ju() {
        return this.f45951ju;
    }

    /* JADX INFO: renamed from: h */
    public PluginValueSet m49593h() {
        return this.f45949h;
    }

    /* JADX INFO: renamed from: lg */
    public boolean m49597lg() {
        return this.f45953lg;
    }
}
