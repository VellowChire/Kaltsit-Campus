package com.byazt.p660sq;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.byazt.p378fv.C7892fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p660sq.AbstractC9988vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.vev.C10323a;
import com.byazt.vev.InterfaceC10326vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.sq.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_REND_FIRST_FRAME_TIME, 15})
public class C9987t extends AbstractC9988vf {

    /* JADX INFO: renamed from: y */
    public String f44927y;

    @Override // com.byazt.p660sq.AbstractC9988vf
    /* JADX INFO: renamed from: a */
    public void mo48176a(Context context, String str, C10323a c10323a, WebResourceResponse webResourceResponse, C7892fo c7892fo, Map<String, Object> map) {
    }

    @Override // com.byazt.p660sq.AbstractC9988vf
    /* JADX INFO: renamed from: vf */
    public void mo48181vf(Context context, String str, C10323a c10323a, WebResourceResponse webResourceResponse, C7892fo c7892fo, Map<String, Object> map) {
    }

    @Override // com.byazt.p660sq.AbstractC9988vf
    /* JADX INFO: renamed from: vf */
    public void mo48184vf(String str, String str2) {
    }

    @Override // com.byazt.p660sq.AbstractC9988vf
    /* JADX INFO: renamed from: vf */
    public void mo48186vf(JSONObject jSONObject, String str, C7892fo c7892fo, String str2, String str3, Map<String, String> map, Map<String, Object> map2) {
    }

    @Override // com.byazt.p660sq.AbstractC9988vf
    /* JADX INFO: renamed from: vf */
    public boolean mo48187vf(WebView webView) {
        return true;
    }

    @Override // com.byazt.p660sq.AbstractC9988vf
    /* JADX INFO: renamed from: vf */
    public boolean mo48188vf(C7892fo c7892fo) {
        return true;
    }

    @Override // com.byazt.p660sq.AbstractC9988vf
    /* JADX INFO: renamed from: vf */
    public void mo48180vf() {
        try {
            this.f44935w.putOpt("req_id", this.f44933t);
            this.f44935w.put(this.f44927y, new JSONArray());
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    public C9987t(InterfaceC10326vf interfaceC10326vf, String str, String str2, JSONObject jSONObject, String str3, String str4) {
        super(interfaceC10326vf, str, str2, jSONObject, str3, str4);
        this.f44927y = "inspect_data";
    }

    @Override // com.byazt.p660sq.AbstractC9988vf
    /* JADX INFO: renamed from: t */
    public void mo48179t() {
        this.f44934vf.mo50449vf(new Runnable() { // from class: com.byazt.sq.t.1
            @Override // java.lang.Runnable
            public void run() {
                C9987t.this.m48189dt();
            }
        });
    }

    /* JADX INFO: renamed from: dt */
    public void m48189dt() {
        JSONObject jSONObject = this.f44935w;
        if (jSONObject == null) {
            return;
        }
        C10944h.m53426vf().m53447dt(jSONObject.toString(), this.f44935w.optString("req_id"));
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
    @Override // com.byazt.p660sq.AbstractC9988vf
    /* JADX INFO: renamed from: vf */
    public void mo48183vf(String str) {
        int i = this.f44934vf.mo50442a().get();
        JSONArray jSONArrayOptJSONArray = this.f44935w.optJSONArray(this.f44927y);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("jump_number", i);
            jSONObject.put("jump_url", str);
            jSONArrayOptJSONArray.put(jSONObject);
            this.f44935w.put("inspect_data", jSONArrayOptJSONArray);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p660sq.AbstractC9988vf
    /* JADX INFO: renamed from: vf */
    public void mo48182vf(C10323a c10323a, WebResourceResponse webResourceResponse, C7892fo c7892fo, AbstractC9988vf.vf vfVar) {
        Uri uriM50430vf = c10323a.m50430vf();
        if (uriM50430vf != null) {
            try {
                String string = uriM50430vf.toString();
                String lowerCase = "unknown";
                if (c7892fo != null && c7892fo.m34905a() != null) {
                    lowerCase = c7892fo.m34905a().trim().toLowerCase();
                }
                JSONObject jSONObjectM48190i = m48190i();
                if (jSONObjectM48190i == null) {
                    C8826qa.m41125dt("weblp", "error pageCountJson is null");
                } else {
                    JSONArray jSONArrayOptJSONArray = jSONObjectM48190i.optJSONArray(lowerCase);
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                    }
                    jSONArrayOptJSONArray.put(string);
                    jSONObjectM48190i.putOpt(lowerCase, jSONArrayOptJSONArray);
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                C8826qa.m41128t("weblp", "error", e);
            }
        }
        vfVar.mo48192vf(false, null);
    }

    /* JADX INFO: renamed from: i */
    public JSONObject m48190i() {
        try {
            int i = this.f44934vf.mo50442a().get();
            JSONArray jSONArrayOptJSONArray = this.f44935w.optJSONArray(this.f44927y);
            if (jSONArrayOptJSONArray == null) {
                return null;
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i2);
                int iOptInt = jSONObject.optInt("jump_number", -1);
                if (iOptInt != -1 && iOptInt == i) {
                    return jSONObject;
                }
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return null;
    }
}
