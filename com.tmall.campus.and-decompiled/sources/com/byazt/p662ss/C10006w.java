package com.byazt.p662ss;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import com.byazt.p271az.C7088k;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p370fm.InterfaceC7845z;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p468js.C8571mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p537nb.C9093h;
import com.byazt.p537nb.C9098lg;
import com.byazt.p537nb.C9101qa;
import com.byazt.p537nb.InterfaceC9091fo;
import com.byazt.p537nb.InterfaceC9095jq;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9400jq;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p815zl.C11095w;
import com.byazt.rok.C9791t;
import com.byazt.rok.C9793w;
import com.byazt.rok.InterfaceC9789dt;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.p1574uc.webview.export.media.MessageID;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ss.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 229, 80})
public class C10006w implements InterfaceC9095jq {

    /* JADX INFO: renamed from: a */
    public C8571mj f45053a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC10001dt f45054dt;

    /* JADX INFO: renamed from: fo */
    public InterfaceC7845z f45055fo;

    /* JADX INFO: renamed from: g */
    public InterfaceC10007y f45056g;

    /* JADX INFO: renamed from: i */
    public InterfaceC10004t f45057i;

    /* JADX INFO: renamed from: ju */
    public int f45058ju;

    /* JADX INFO: renamed from: l */
    public String f45059l;

    /* JADX INFO: renamed from: mj */
    public AbstractViewOnTouchListenerC8137t f45060mj;

    /* JADX INFO: renamed from: t */
    public AbstractViewOnTouchListenerC8137t<View> f45061t;

    /* JADX INFO: renamed from: vf */
    public Context f45062vf;

    /* JADX INFO: renamed from: w */
    public C7088k f45063w;

    /* JADX INFO: renamed from: y */
    public InterfaceC10000a f45064y;

    /* JADX INFO: renamed from: z */
    public C9397gn f45065z;

    @Override // com.byazt.p537nb.InterfaceC9095jq
    /* JADX INFO: renamed from: vf */
    public void mo27536vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
    }

    public C10006w(Context context, C8571mj c8571mj, C7088k c7088k, String str, int i) {
        this.f45062vf = context;
        this.f45053a = c8571mj;
        this.f45063w = c7088k;
        this.f45059l = str;
        this.f45058ju = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m48330vf(InterfaceC10001dt interfaceC10001dt) {
        this.f45054dt = interfaceC10001dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m48332vf(InterfaceC10007y interfaceC10007y) {
        this.f45056g = interfaceC10007y;
    }

    /* JADX INFO: renamed from: vf */
    public void m48331vf(InterfaceC10004t interfaceC10004t) {
        this.f45057i = interfaceC10004t;
    }

    /* JADX INFO: renamed from: vf */
    public void m48333vf(final JSONObject jSONObject, final List<C9791t> list, final InterfaceC10003mj interfaceC10003mj) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m48323a(jSONObject, list, interfaceC10003mj);
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.ss.w.1
                @Override // java.lang.Runnable
                public void run() {
                    C10006w.this.m48323a(jSONObject, (List<C9791t>) list, interfaceC10003mj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m48328vf(InterfaceC7845z interfaceC7845z) {
        this.f45055fo = interfaceC7845z;
    }

    /* JADX INFO: renamed from: vf */
    public void m48329vf(InterfaceC10000a interfaceC10000a) {
        this.f45064y = interfaceC10000a;
    }

    /* JADX INFO: renamed from: vf */
    public AbstractViewOnTouchListenerC8137t m48327vf() {
        return this.f45060mj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m48323a(JSONObject jSONObject, List<C9791t> list, InterfaceC10003mj interfaceC10003mj) {
        C9098lg c9098lg = new C9098lg(this.f45062vf);
        C9093h c9093h = new C9093h();
        c9093h.m42645vf(this.f45062vf);
        HashMap map = new HashMap();
        map.put("key_material", this.f45063w);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size() && i <= 2; i++) {
            arrayList.add(list.get(i).m47209vf());
        }
        C9397gn c9397gn = new C9397gn(this.f45062vf);
        this.f45065z = c9397gn;
        c9397gn.m44588vf(this.f45055fo);
        this.f45065z.m44593vf(this.f45064y);
        this.f45065z.m44595vf(this.f45059l);
        this.f45065z.m44570t(this.f45058ju);
        map.put("key_data_list", arrayList);
        map.put("key_js_object", this.f45065z);
        c9093h.m42646vf(map);
        c9098lg.m42674vf("aggPage", c9093h);
        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137tM42662vf = c9098lg.m42662vf(jSONObject);
        this.f45061t = abstractViewOnTouchListenerC8137tM42662vf;
        if (abstractViewOnTouchListenerC8137tM42662vf == null || list.size() <= 0) {
            C8571mj c8571mj = this.f45053a;
            if (c8571mj != null) {
                c8571mj.m39598vf(-1, "ugeno render fail");
            }
            if (interfaceC10003mj != null) {
                interfaceC10003mj.mo39931vf(-1, "");
                return;
            }
            return;
        }
        AbstractViewOnTouchListenerC8137t<T> abstractViewOnTouchListenerC8137tM36670dt = this.f45061t.m36670dt("recycler_layout");
        this.f45060mj = abstractViewOnTouchListenerC8137tM36670dt;
        if (abstractViewOnTouchListenerC8137tM36670dt instanceof C9793w) {
            ((C9793w) abstractViewOnTouchListenerC8137tM36670dt).m47224vf(list);
            ((C9793w) this.f45060mj).m47223vf(new C9793w.a() { // from class: com.byazt.ss.w.2
                @Override // com.byazt.rok.C9793w.a
                /* JADX INFO: renamed from: vf */
                public void mo47225vf() {
                    if (C10006w.this.f45054dt != null) {
                        C10006w.this.f45054dt.mo48213dt(C10006w.this.f45060mj);
                    }
                }

                @Override // com.byazt.rok.C9793w.a
                /* JADX INFO: renamed from: vf */
                public void mo47226vf(int i2, int i3) {
                    if (C10006w.this.f45054dt != null) {
                        C10006w.this.f45054dt.mo48222vf(i2, i3);
                    }
                }

                @Override // com.byazt.rok.C9793w.a
                /* JADX INFO: renamed from: vf */
                public void mo47228vf(RecyclerView recyclerView, int i2) {
                    if (C10006w.this.f45054dt != null) {
                        C10006w.this.f45054dt.mo48224vf(recyclerView, i2);
                    }
                }

                @Override // com.byazt.rok.C9793w.a
                /* JADX INFO: renamed from: vf */
                public void mo47227vf(int i2, View view, C9791t c9791t) {
                    if (C10006w.this.f45054dt != null) {
                        C10006w.this.f45054dt.mo48223vf(C10006w.this.f45060mj, i2, view, c9791t);
                    }
                }
            });
            ((C9793w) this.f45060mj).m47221vf(new InterfaceC9789dt() { // from class: com.byazt.ss.w.3
                @Override // com.byazt.rok.InterfaceC9789dt
                /* JADX INFO: renamed from: vf */
                public void mo47186vf(AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t) {
                    if (C10006w.this.f45054dt != null) {
                        C10006w.this.f45054dt.mo48214i(abstractViewOnTouchListenerC8137t);
                    }
                }

                @Override // com.byazt.rok.InterfaceC9789dt
                /* JADX INFO: renamed from: a */
                public void mo47185a(AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t) {
                    if (C10006w.this.f45054dt != null) {
                        C10006w.this.f45054dt.mo48227w(abstractViewOnTouchListenerC8137t);
                    }
                }
            });
        }
        c9098lg.m42668vf(new InterfaceC9091fo() { // from class: com.byazt.ss.w.4
            @Override // com.byazt.p537nb.InterfaceC9091fo
            /* JADX INFO: renamed from: vf */
            public void mo42607vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
                if (C10006w.this.f45057i != null) {
                    C10006w.this.f45057i.mo48219t(abstractViewOnTouchListenerC8137t);
                }
            }
        });
        c9098lg.m42669vf(this);
        JSONObject jSONObjectM28288ll = this.f45063w.m28288ll();
        if (list.size() > 0) {
            try {
                jSONObjectM28288ll.put("ugen_sub_meta", list.get(0).m47209vf());
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
        }
        c9098lg.m42657a(jSONObjectM28288ll);
        this.f45053a.m39599vf(0L);
        if (interfaceC10003mj != null) {
            interfaceC10003mj.mo39932vf(this.f45061t);
        }
    }

    @Override // com.byazt.p537nb.InterfaceC9095jq
    /* JADX INFO: renamed from: vf */
    public void mo27537vf(C9101qa c9101qa, InterfaceC9095jq.a aVar, InterfaceC9095jq.vf vfVar) {
        InterfaceC10007y interfaceC10007y;
        if (c9101qa == null) {
            return;
        }
        if (c9101qa.m42684a() == 1) {
            m48322a(c9101qa, (InterfaceC9095jq.a) null, (InterfaceC9095jq.vf) null);
            return;
        }
        if (c9101qa.m42684a() != 10 || (interfaceC10007y = this.f45056g) == null) {
            return;
        }
        interfaceC10007y.mo48306a(c9101qa.m42688vf());
        C9397gn c9397gn = this.f45065z;
        if (c9397gn != null) {
            c9397gn.mo41240a("webviewVisible", (JSONObject) null);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m48322a(C9101qa c9101qa, InterfaceC9095jq.a aVar, InterfaceC9095jq.vf vfVar) {
        if (c9101qa == null || c9101qa.m42688vf() == null) {
            return;
        }
        JSONObject jSONObjectM42687t = c9101qa.m42687t();
        String strOptString = jSONObjectM42687t.optString("type");
        String strOptString2 = jSONObjectM42687t.optString("nodeId");
        strOptString.hashCode();
        if (strOptString.equals("onDismiss")) {
            AbstractViewOnTouchListenerC8137t<T> abstractViewOnTouchListenerC8137tM36670dt = this.f45061t.m36670dt(strOptString2);
            if (abstractViewOnTouchListenerC8137tM36670dt != 0) {
                abstractViewOnTouchListenerC8137tM36670dt.m36660a(8);
            }
        } else if (strOptString.equals(MessageID.onShow)) {
            AbstractViewOnTouchListenerC8137t<T> abstractViewOnTouchListenerC8137tM36670dt2 = this.f45061t.m36670dt(strOptString2);
            if (abstractViewOnTouchListenerC8137tM36670dt2 != 0) {
                abstractViewOnTouchListenerC8137tM36670dt2.m36660a(0);
            }
        } else {
            InterfaceC10004t interfaceC10004t = this.f45057i;
            if (interfaceC10004t != null) {
                interfaceC10004t.mo48219t(c9101qa.m42688vf());
            }
        }
        final String strOptString3 = jSONObjectM42687t.optString("reportType");
        if (!TextUtils.isEmpty(strOptString3)) {
            C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.ss.w.5
                @Override // com.byazt.p331dq.InterfaceC7545vf
                /* JADX INFO: renamed from: vf */
                public InterfaceC10936vf mo27576vf() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("type", strOptString3);
                    return C10935a.m53374a().m53397vf("agg_click").m53378a(jSONObject.toString());
                }
            }, "agg_click");
        }
        if (aVar == null || c9101qa.m42686dt() == null) {
            return;
        }
        aVar.mo36724vf(c9101qa.m42686dt());
    }
}
