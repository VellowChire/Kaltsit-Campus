package com.byazt.p587pl;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import com.anythink.core.common.p119f.C4582g;
import com.byazt.p271az.C7088k;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p537nb.C9093h;
import com.byazt.p537nb.C9098lg;
import com.byazt.p537nb.C9101qa;
import com.byazt.p537nb.InterfaceC9095jq;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9400jq;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p662ss.InterfaceC10003mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p703uo.C10247mj;
import com.byazt.p815zl.C11095w;
import com.byazt.p817zn.C11136po;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.pl.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_REAL_TIME, 16})
public class C9493vf implements InterfaceC9095jq, InterfaceC9804fj.vf, InterfaceC9486a {

    /* JADX INFO: renamed from: a */
    public Context f42460a;

    /* JADX INFO: renamed from: dt */
    public C9397gn f42461dt;

    /* JADX INFO: renamed from: i */
    public C7088k f42462i;

    /* JADX INFO: renamed from: mj */
    public InterfaceC10003mj f42463mj;

    /* JADX INFO: renamed from: t */
    public C10247mj.vf f42464t;

    /* JADX INFO: renamed from: vf */
    public AbstractViewOnTouchListenerC8137t<View> f42465vf;

    /* JADX INFO: renamed from: y */
    public AtomicBoolean f42467y = new AtomicBoolean(false);

    /* JADX INFO: renamed from: w */
    public final HandlerC8813gn f42466w = new HandlerC8813gn(Looper.getMainLooper(), this);

    @Override // com.byazt.p537nb.InterfaceC9095jq
    /* JADX INFO: renamed from: vf */
    public void mo27536vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
    }

    public C9493vf(Context context, C7088k c7088k) {
        this.f42460a = context;
        this.f42462i = c7088k;
    }

    /* JADX INFO: renamed from: vf */
    public void m45402vf(C10247mj.vf vfVar) {
        this.f42464t = vfVar;
    }

    @Override // com.byazt.p537nb.InterfaceC9095jq
    /* JADX INFO: renamed from: vf */
    public void mo27537vf(C9101qa c9101qa, InterfaceC9095jq.a aVar, InterfaceC9095jq.vf vfVar) {
        JSONObject jSONObjectM42687t;
        if (c9101qa == null || this.f42464t == null) {
            return;
        }
        if (c9101qa.m42684a() != 1 || (jSONObjectM42687t = c9101qa.m42687t()) == null) {
        }
        String strOptString = jSONObjectM42687t.optString("type");
        strOptString.hashCode();
        switch (strOptString) {
            case "openAppPermission":
                this.f42464t.mo50057a(null);
                break;
            case "openAppFunctionDesc":
                this.f42464t.mo50060vf();
                break;
            case "closeDialog":
                this.f42464t.mo50059t(null);
                break;
            case "downloadEvent":
                this.f42464t.mo50061vf(null);
                break;
            case "openAppPolicy":
                this.f42464t.mo50058dt(null);
                break;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m45403vf(final JSONObject jSONObject, final JSONObject jSONObject2, final InterfaceC10003mj interfaceC10003mj) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m45399a(jSONObject, jSONObject2, interfaceC10003mj);
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.pl.vf.1
                @Override // java.lang.Runnable
                public void run() {
                    C9493vf.this.m45399a(jSONObject, jSONObject2, interfaceC10003mj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m45400vf(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("easy_dl_dialog")) == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject2.put("app_name", jSONObjectOptJSONObject.opt("app_name"));
            jSONObject2.put("app_version", jSONObjectOptJSONObject.opt("app_version"));
            jSONObject2.put("developer_name", jSONObjectOptJSONObject.opt("developer_name"));
            jSONObject2.put("package_name", jSONObjectOptJSONObject.opt("package_name"));
            jSONObject2.put("score", jSONObjectOptJSONObject.opt("score"));
            jSONObject2.put(C4582g.a.f12064p, jSONObjectOptJSONObject.opt(C4582g.a.f12064p));
            jSONObject2.put("description", jSONObjectOptJSONObject.opt("description"));
            jSONObject2.put("creative_tags", jSONObjectOptJSONObject.opt("creative_tags"));
            jSONObject2.put("easy_pl_material", jSONObjectOptJSONObject.opt("easy_pl_material"));
            jSONObject3.put("ugen_download_dialog", jSONObject2);
            return jSONObject3;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m45399a(JSONObject jSONObject, JSONObject jSONObject2, InterfaceC10003mj interfaceC10003mj) {
        this.f42463mj = interfaceC10003mj;
        C9098lg c9098lg = new C9098lg(this.f42460a);
        C9093h c9093h = new C9093h();
        c9093h.m42645vf(this.f42460a);
        HashMap map = new HashMap();
        C9397gn c9397gn = new C9397gn(this.f42460a);
        this.f42461dt = c9397gn;
        c9397gn.m44612vf(this.f42464t);
        this.f42461dt.m44611vf(this);
        this.f42461dt.m44523a(m45400vf(jSONObject2));
        String strM54473a = C11136po.m54473a(this.f42462i);
        this.f42461dt.m44570t(C11136po.m54487dt(strM54473a));
        this.f42461dt.m44595vf(strM54473a);
        map.put("key_js_object", this.f42461dt);
        map.put("key_material", this.f42462i);
        c9093h.m42643a(jSONObject2);
        c9093h.m42646vf(map);
        c9098lg.m42674vf("easy_dl_dialog", c9093h);
        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137tM42662vf = c9098lg.m42662vf(jSONObject);
        this.f42465vf = abstractViewOnTouchListenerC8137tM42662vf;
        if (abstractViewOnTouchListenerC8137tM42662vf == null) {
            InterfaceC10003mj interfaceC10003mj2 = this.f42463mj;
            if (interfaceC10003mj2 != null) {
                interfaceC10003mj2.mo39931vf(-1, "UGenWidget is null");
                return;
            }
            return;
        }
        c9098lg.m42669vf(this);
        c9098lg.m42657a(jSONObject2);
        HandlerC8813gn handlerC8813gn = this.f42466w;
        if (handlerC8813gn != null) {
            handlerC8813gn.sendEmptyMessageDelayed(1, 1000L);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m45398a() {
        HandlerC8813gn handlerC8813gn = this.f42466w;
        if (handlerC8813gn == null) {
            return;
        }
        handlerC8813gn.removeMessages(1);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        if (message == null || message.what != 1 || this.f42467y.get()) {
            return;
        }
        if (this.f42463mj != null) {
            this.f42467y.set(true);
            this.f42463mj.mo39931vf(10, "load time out");
        }
        m45398a();
    }

    @Override // com.byazt.p587pl.InterfaceC9486a
    /* JADX INFO: renamed from: vf */
    public void mo45349vf() {
        m45398a();
        if (this.f42467y.get() || this.f42463mj == null) {
            return;
        }
        this.f42467y.set(true);
        this.f42463mj.mo39932vf(this.f42465vf);
    }

    @Override // com.byazt.p587pl.InterfaceC9486a
    /* JADX INFO: renamed from: vf */
    public void mo45350vf(int i, String str) {
        m45398a();
        if (this.f42467y.get() || this.f42463mj == null) {
            return;
        }
        this.f42467y.set(true);
        this.f42463mj.mo39931vf(i, str);
    }
}
