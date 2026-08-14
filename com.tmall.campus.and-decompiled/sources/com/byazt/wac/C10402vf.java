package com.byazt.wac;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.byazt.p271az.C7071dt;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7119w;
import com.byazt.p278bf.C7178y;
import com.byazt.p365ff.C7767a;
import com.byazt.p386gf.C7966vf;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p468js.C8571mj;
import com.byazt.p468js.C8573vf;
import com.byazt.p505ln.C8819lg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p521mh.InterfaceC8942vf;
import com.byazt.p537nb.C9101qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.InterfaceC9408p;
import com.byazt.p595pw.C9528a;
import com.byazt.p658so.C9957vf;
import com.byazt.p662ss.C10002i;
import com.byazt.p662ss.InterfaceC10003mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p759wz.C10631mj;
import com.byazt.p759wz.C10635y;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11124i;
import com.byazt.p817zn.C11136po;
import com.byazt.sto.C10012vf;
import com.byazt.vdc.C10319a;
import com.byazt.wac.C10400a;
import com.byazt.ymt.InterfaceC10937vf;
import com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wac.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1151, 16})
public class C10402vf implements C10400a.vf {

    /* JADX INFO: renamed from: a */
    public C10400a f47284a;

    /* JADX INFO: renamed from: cz */
    public InterfaceC8942vf f47285cz = new InterfaceC8942vf() { // from class: com.byazt.wac.vf.1
        @Override // com.byazt.p521mh.InterfaceC8942vf
        /* JADX INFO: renamed from: a */
        public void mo29631a(long j, long j2, String str, String str2) {
        }

        @Override // com.byazt.p521mh.InterfaceC8942vf
        /* JADX INFO: renamed from: t */
        public void mo29632t(long j, long j2, String str, String str2) {
        }

        @Override // com.byazt.p521mh.InterfaceC8942vf
        /* JADX INFO: renamed from: vf */
        public void mo29633vf() {
        }

        @Override // com.byazt.p521mh.InterfaceC8942vf
        /* JADX INFO: renamed from: vf */
        public void mo29634vf(long j, long j2, String str, String str2) {
        }

        @Override // com.byazt.p521mh.InterfaceC8942vf
        /* JADX INFO: renamed from: vf */
        public void mo29635vf(long j, String str, String str2) {
        }

        @Override // com.byazt.p521mh.InterfaceC8942vf
        /* JADX INFO: renamed from: vf */
        public void mo29636vf(String str, String str2) {
        }
    };

    /* JADX INFO: renamed from: dt */
    public String f47286dt;

    /* JADX INFO: renamed from: fo */
    public InterfaceC8941t f47287fo;

    /* JADX INFO: renamed from: g */
    public AbstractViewOnTouchListenerC8137t f47288g;

    /* JADX INFO: renamed from: h */
    public C10319a f47289h;

    /* JADX INFO: renamed from: i */
    public int f47290i;

    /* JADX INFO: renamed from: ju */
    public String f47291ju;

    /* JADX INFO: renamed from: l */
    public C7071dt f47292l;

    /* JADX INFO: renamed from: lg */
    public C7767a f47293lg;

    /* JADX INFO: renamed from: mj */
    public Activity f47294mj;

    /* JADX INFO: renamed from: qa */
    public C7966vf f47295qa;

    /* JADX INFO: renamed from: t */
    public InterfaceC10937vf f47296t;

    /* JADX INFO: renamed from: vf */
    public C7088k f47297vf;

    /* JADX INFO: renamed from: w */
    public C8571mj f47298w;

    /* JADX INFO: renamed from: y */
    public ViewGroup f47299y;

    /* JADX INFO: renamed from: z */
    public JSONObject f47300z;

    /* JADX INFO: renamed from: vf */
    public void mo50815vf(AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t) {
    }

    /* JADX INFO: renamed from: vf */
    public void mo50816vf(JSONObject jSONObject) {
    }

    public C10402vf(Activity activity, ViewGroup viewGroup, C8571mj c8571mj, C7088k c7088k, String str, int i, C7966vf c7966vf) {
        this.f47297vf = c7088k;
        this.f47294mj = activity;
        this.f47298w = c8571mj;
        this.f47299y = viewGroup;
        this.f47286dt = str;
        this.f47290i = i;
        this.f47295qa = c7966vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m50849vf(InterfaceC10937vf interfaceC10937vf) {
        this.f47296t = interfaceC10937vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m50848vf() {
        this.f47284a = new C10400a(this.f47294mj, this.f47298w, this.f47286dt, this.f47290i);
        if (this.f47297vf.m28412u() != null) {
            try {
                m50820a(new JSONObject(this.f47297vf.m28412u().toString()));
                return;
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
                return;
            }
        }
        int iM28244if = this.f47297vf.m28244if();
        if (iM28244if == 5 || iM28244if == 4) {
            m50820a(new JSONObject());
        } else {
            C9528a.m45667vf(this.f47297vf.m28185em(), new C9528a.vf() { // from class: com.byazt.wac.vf.2
                @Override // com.byazt.p595pw.C9528a.vf
                /* JADX INFO: renamed from: vf */
                public void mo44835vf(JSONObject jSONObject) {
                    C10402vf.this.m50820a(jSONObject);
                }

                @Override // com.byazt.p595pw.C9528a.vf
                /* JADX INFO: renamed from: vf */
                public void mo44834vf(int i, String str) {
                    C10402vf.this.f47298w.m39598vf(-3, "ad meta info load fail");
                    InterfaceC10937vf interfaceC10937vf = C10402vf.this.f47296t;
                    if (interfaceC10937vf != null) {
                        interfaceC10937vf.mo40237vf(-3);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m50820a(JSONObject jSONObject) {
        this.f47300z = jSONObject;
        m50824dt(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m50832t(final JSONObject jSONObject) {
        C10002i.m48296vf(this.f47297vf.m28262jr(), "lp_" + this.f47297vf.m28244if(), this.f47297vf.m28135b(), new C10002i.vf() { // from class: com.byazt.wac.vf.3
            @Override // com.byazt.p662ss.C10002i.vf
            /* JADX INFO: renamed from: vf */
            public void mo48229vf(JSONObject jSONObject2) {
                if (jSONObject2 == null) {
                    C10402vf.this.f47298w.m39598vf(-1, "template info load fail");
                    InterfaceC10937vf interfaceC10937vf = C10402vf.this.f47296t;
                    if (interfaceC10937vf != null) {
                        interfaceC10937vf.mo40237vf(-1);
                        return;
                    }
                    return;
                }
                try {
                    jSONObject.put("creative", C10402vf.this.f47297vf.m28288ll());
                    C10402vf.this.mo50816vf(jSONObject);
                    C10402vf.this.m50841vf(jSONObject2, jSONObject);
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m50841vf(JSONObject jSONObject, JSONObject jSONObject2) {
        this.f47298w.m39592a();
        this.f47284a.m50808vf(this);
        this.f47284a.m50809vf(jSONObject, jSONObject2, new InterfaceC10003mj() { // from class: com.byazt.wac.vf.4
            @Override // com.byazt.p662ss.InterfaceC10003mj
            /* JADX INFO: renamed from: vf */
            public void mo39931vf(int i, String str) {
                InterfaceC10937vf interfaceC10937vf = C10402vf.this.f47296t;
                if (interfaceC10937vf != null) {
                    interfaceC10937vf.mo40237vf(i);
                }
            }

            @Override // com.byazt.p662ss.InterfaceC10003mj
            /* JADX INFO: renamed from: vf */
            public void mo39932vf(AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t) {
                C10402vf.this.f47288g = abstractViewOnTouchListenerC8137t;
                C10402vf.this.f47299y.addView(abstractViewOnTouchListenerC8137t.m36677g(), new FrameLayout.LayoutParams(abstractViewOnTouchListenerC8137t.m36702s(), abstractViewOnTouchListenerC8137t.m36734xj()));
                InterfaceC10937vf interfaceC10937vf = C10402vf.this.f47296t;
                if (interfaceC10937vf != null) {
                    interfaceC10937vf.mo40238vf(abstractViewOnTouchListenerC8137t.m36677g());
                }
                C10402vf.this.m50828i();
                C10402vf.this.mo50815vf(abstractViewOnTouchListenerC8137t);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m50828i() {
        C7088k c7088k = this.f47297vf;
        if (c7088k == null || C7104ox.m28712fo(c7088k) != 200) {
            return;
        }
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36670dt = this.f47288g.m36670dt("video");
        if (abstractViewOnTouchListenerC8137tM36670dt instanceof C10319a) {
            C10319a c10319a = (C10319a) abstractViewOnTouchListenerC8137tM36670dt;
            this.f47289h = c10319a;
            c10319a.m50417i(true);
            m50826g();
        }
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36670dt2 = this.f47288g.m36670dt("mute");
        if (abstractViewOnTouchListenerC8137tM36670dt2 instanceof C7767a) {
            this.f47293lg = (C7767a) abstractViewOnTouchListenerC8137tM36670dt2;
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            shapeDrawable.getPaint().setColor(Color.parseColor("#99333333"));
            shapeDrawable.setIntrinsicWidth(C11112ab.m54256t(this.f47294mj, 28.0f));
            shapeDrawable.setIntrinsicHeight(C11112ab.m54256t(this.f47294mj, 28.0f));
            this.f47293lg.m36677g().setBackground(shapeDrawable);
        }
        C7966vf c7966vf = this.f47295qa;
        if (c7966vf != null) {
            m50842vf(c7966vf.f34342y);
        } else {
            m50842vf(true);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m50842vf(boolean z) {
        C10319a c10319a = this.f47289h;
        if (c10319a != null) {
            c10319a.m50416dt(z);
        }
        C7767a c7767a = this.f47293lg;
        if (c7767a == null || c7767a.m36677g() == null) {
            return;
        }
        C8819lg.m41042vf((Context) this.f47294mj, z ? "tt_mute" : "tt_unmute", (ImageView) this.f47293lg.m36677g(), 320);
    }

    /* JADX INFO: renamed from: dt */
    private void m50824dt(final JSONObject jSONObject) {
        if (this.f47292l != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(this.f47292l.m27778y());
                jSONObject2.put("is_support_func_desc", "true");
                jSONObject.put("app", jSONObject2);
                m50832t(jSONObject);
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        String strM50844w = m50844w();
        this.f47291ju = strM50844w;
        if (TextUtils.isEmpty(strM50844w)) {
            InterfaceC10937vf interfaceC10937vf = this.f47296t;
            if (interfaceC10937vf != null) {
                interfaceC10937vf.mo40237vf(-4);
                return;
            }
            return;
        }
        C10182i.m49719a(new AbstractRunnableC10183mj("tt_pl_download_check") { // from class: com.byazt.wac.vf.5
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject3;
                C10402vf c10402vf = C10402vf.this;
                InterfaceC9408p<C8573vf> interfaceC9408pM44358vf = C9390c.m44358vf();
                C10402vf c10402vf2 = C10402vf.this;
                c10402vf.f47292l = interfaceC9408pM44358vf.mo44450vf(c10402vf2.f47297vf, c10402vf2.f47291ju);
                try {
                    if (C10402vf.this.f47292l != null) {
                        jSONObject3 = new JSONObject(C10402vf.this.f47292l.m27778y());
                    } else if (C10402vf.this.f47297vf.m28360qr() != null) {
                        jSONObject3 = new JSONObject(C10402vf.this.f47297vf.m28360qr());
                    } else {
                        jSONObject3 = new JSONObject();
                    }
                    jSONObject3.put("is_support_func_desc", "true");
                    jSONObject.put("app", jSONObject3);
                    jSONObject3.put("download_url", C10402vf.this.f47291ju);
                    C10402vf.this.m50832t(jSONObject);
                } catch (Throwable unused2) {
                }
            }
        });
    }

    @Override // com.byazt.wac.C10400a.vf
    /* JADX INFO: renamed from: vf */
    public void mo50810vf(C9101qa c9101qa) {
        JSONObject jSONObjectM42687t;
        C10319a c10319a;
        if (c9101qa == null || c9101qa.m42684a() != 1 || (jSONObjectM42687t = c9101qa.m42687t()) == null) {
            return;
        }
        String strOptString = jSONObjectM42687t.optString("type");
        strOptString.hashCode();
        switch (strOptString) {
            case "openAppPermission":
                m50837vf(this.f47297vf);
                break;
            case "clickVideo":
                C10319a c10319a2 = this.f47289h;
                if (c10319a2 != null) {
                    c10319a2.m50423x();
                    break;
                }
                break;
            case "openAppFunctionDesc":
                m50830t(this.f47297vf);
                break;
            case "downloadEvent":
                m50821a(true);
                m50825dt(m50822a(c9101qa));
                break;
            case "downloadDirect":
                m50833t(m50822a(c9101qa));
                break;
            case "muteVideo":
                if (this.f47293lg != null && (c10319a = this.f47289h) != null) {
                    m50842vf(!c10319a.m50425y());
                    break;
                }
                break;
            case "openAppPolicy":
                m50818a(this.f47297vf);
                break;
            case "openInfringement":
                C11124i.m54372vf(this.f47294mj, this.f47286dt, this.f47297vf);
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m50821a(boolean z) {
        m50845y();
        InterfaceC8941t interfaceC8941t = this.f47287fo;
        if (interfaceC8941t instanceof C10631mj) {
            ((C10631mj) interfaceC8941t).m51793y().m39930vf(z);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m50833t(boolean z) {
        m50821a(false);
        m50825dt(z);
    }

    /* JADX INFO: renamed from: a */
    private boolean m50822a(C9101qa c9101qa) {
        if (c9101qa == null) {
            return false;
        }
        View viewM36677g = c9101qa.m42688vf().m36677g();
        if (!(viewM36677g instanceof TextView)) {
            return false;
        }
        CharSequence text = ((TextView) viewM36677g).getText();
        if (TextUtils.isEmpty(text)) {
            return false;
        }
        return text.toString().contains("下载");
    }

    /* JADX INFO: renamed from: vf */
    private void m50837vf(C7088k c7088k) {
        String strM28360qr;
        if (c7088k == null) {
            return;
        }
        if (this.f47292l != null) {
            C7119w c7119wMo28259jq = c7088k.mo28259jq();
            if (c7119wMo28259jq != null) {
                this.f47292l.m27776vf(c7119wMo28259jq.m28927dt());
                this.f47292l.m27775vf(c7119wMo28259jq.m28940t());
            }
            strM28360qr = this.f47292l.m27778y();
        } else {
            strM28360qr = c7088k.m28360qr();
        }
        Activity activity = this.f47294mj;
        if (activity instanceof TTNativePageActivity) {
            ((TTNativePageActivity) activity).m55527z();
        }
        C11124i.m54376vf(this.f47294mj, c7088k.mo28171dt(), strM28360qr, new C11124i.vf() { // from class: com.byazt.wac.vf.6
            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: vf */
            public void mo29387vf() {
                C10402vf.this.m50825dt(true);
                if (C10402vf.this.f47294mj instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) C10402vf.this.f47294mj).m55526l();
                }
            }

            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: a */
            public void mo29385a() {
                if (C10402vf.this.f47294mj instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) C10402vf.this.f47294mj).m55526l();
                }
            }

            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: t */
            public void mo29386t() {
                if (C10402vf.this.f47294mj instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) C10402vf.this.f47294mj).m55526l();
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m50818a(C7088k c7088k) {
        String strM28360qr;
        if (c7088k == null) {
            return;
        }
        if (this.f47292l != null) {
            C7119w c7119wMo28259jq = c7088k.mo28259jq();
            if (c7119wMo28259jq != null) {
                this.f47292l.m27776vf(c7119wMo28259jq.m28927dt());
                this.f47292l.m27775vf(c7119wMo28259jq.m28940t());
            }
            strM28360qr = this.f47292l.m27778y();
        } else {
            strM28360qr = c7088k.m28360qr();
        }
        Activity activity = this.f47294mj;
        if (activity instanceof TTNativePageActivity) {
            ((TTNativePageActivity) activity).m55527z();
        }
        C11124i.m54374vf(this.f47294mj, c7088k.mo28171dt(), new C11124i.vf() { // from class: com.byazt.wac.vf.7
            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: vf */
            public void mo29387vf() {
                C10402vf.this.m50825dt(true);
                if (C10402vf.this.f47294mj instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) C10402vf.this.f47294mj).m55526l();
                }
            }

            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: a */
            public void mo29385a() {
                if (C10402vf.this.f47294mj instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) C10402vf.this.f47294mj).m55526l();
                }
            }

            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: t */
            public void mo29386t() {
                if (C10402vf.this.f47294mj instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) C10402vf.this.f47294mj).m55526l();
                }
            }
        }, strM28360qr);
    }

    /* JADX INFO: renamed from: t */
    private void m50830t(C7088k c7088k) {
        String strM28931g;
        if (c7088k == null) {
            return;
        }
        C7119w c7119wMo28259jq = c7088k.mo28259jq();
        C7071dt c7071dt = this.f47292l;
        if (c7071dt != null) {
            strM28931g = c7071dt.m27771i();
        } else {
            strM28931g = c7119wMo28259jq == null ? "" : c7119wMo28259jq.m28931g();
        }
        C11124i.m54357a(this.f47294mj, strM28931g, c7088k.mo28171dt(), new C11124i.vf() { // from class: com.byazt.wac.vf.8
            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: vf */
            public void mo29387vf() {
                C10402vf.this.m50825dt(true);
                if (C10402vf.this.f47294mj instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) C10402vf.this.f47294mj).m55526l();
                }
            }

            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: a */
            public void mo29385a() {
                if (C10402vf.this.f47294mj instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) C10402vf.this.f47294mj).m55526l();
                }
            }

            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: t */
            public void mo29386t() {
                if (C10402vf.this.f47294mj instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) C10402vf.this.f47294mj).m55526l();
                }
            }
        });
    }

    /* JADX INFO: renamed from: w */
    private String m50844w() {
        JSONObject jSONObject = this.f47300z;
        if (jSONObject == null) {
            return m50829mj();
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("download_buttons");
        if (jSONArrayOptJSONArray == null) {
            return m50829mj();
        }
        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
        if (jSONObjectOptJSONObject == null) {
            return m50829mj();
        }
        String strOptString = jSONObjectOptJSONObject.optString("url");
        return TextUtils.isEmpty(strOptString) ? m50829mj() : strOptString;
    }

    /* JADX INFO: renamed from: mj */
    private String m50829mj() {
        return C11136po.m54545tn(this.f47297vf);
    }

    /* JADX INFO: renamed from: y */
    private void m50845y() {
        if (this.f47287fo == null) {
            InterfaceC8941t interfaceC8941tM29415vf = C7178y.m29415vf(this.f47294mj, this.f47291ju, this.f47297vf, this.f47286dt);
            this.f47287fo = interfaceC8941tM29415vf;
            interfaceC8941tM29415vf.mo41814vf(C10635y.m51845vf(this.f47297vf));
            this.f47287fo.mo41820vf(this.f47285cz, false);
            this.f47287fo.mo41822vf(false);
        }
        this.f47287fo.mo41816vf(this.f47294mj, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public void m50825dt(boolean z) {
        m50845y();
        C10012vf c10012vf = new C10012vf(this.f47294mj, this.f47297vf, "embeded_ad_landingpage", this.f47290i);
        ((C9957vf) c10012vf.m48344vf(C9957vf.class)).m48080t(true);
        ((C9957vf) c10012vf.m48344vf(C9957vf.class)).m48093vf(true);
        this.f47287fo.mo41806a(z);
        this.f47287fo.mo41817vf(this.f47297vf, false);
        ((C9957vf) c10012vf.m48344vf(C9957vf.class)).m48087vf(this.f47287fo);
        this.f47287fo.mo41821vf(C11136po.m54482cp(this.f47297vf), false);
    }

    /* JADX INFO: renamed from: a */
    public void m50846a() {
        C10319a c10319a = this.f47289h;
        if (c10319a != null) {
            c10319a.m50424xp();
        }
    }

    /* JADX INFO: renamed from: g */
    private void m50826g() {
        C10319a c10319a = this.f47289h;
        if (c10319a != null) {
            c10319a.m50421vf(this.f47295qa);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m50847t() {
        InterfaceC8941t interfaceC8941t = this.f47287fo;
        if (interfaceC8941t != null) {
            interfaceC8941t.mo41805a();
        }
        C10319a c10319a = this.f47289h;
        if (c10319a != null) {
            c10319a.m50414dd();
        }
    }

    /* JADX INFO: renamed from: dt */
    public void mo50814dt() {
        InterfaceC8941t interfaceC8941t = this.f47287fo;
        if (interfaceC8941t != null) {
            interfaceC8941t.mo41811t();
        }
    }
}
