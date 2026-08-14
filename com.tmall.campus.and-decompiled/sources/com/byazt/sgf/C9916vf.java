package com.byazt.sgf;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.widget.FrameLayout;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7088k;
import com.byazt.p326dk.C7521vf;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p437ij.PageWebView;
import com.byazt.p537nb.C9093h;
import com.byazt.p537nb.C9098lg;
import com.byazt.p537nb.C9101qa;
import com.byazt.p537nb.InterfaceC9087c;
import com.byazt.p537nb.InterfaceC9095jq;
import com.byazt.p575oy.C9400jq;
import com.byazt.p587pl.C9491mj;
import com.byazt.p595pw.C9528a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p815zl.C11095w;
import com.byazt.p817zn.C11117e;
import com.byazt.p817zn.C11124i;
import com.byazt.sto.C10008a;
import com.byazt.ymt.InterfaceC10937vf;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.sgf.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2118, 16})
public class C9916vf implements InterfaceC9087c, InterfaceC9095jq {

    /* JADX INFO: renamed from: a */
    public ViewGroup f44680a;

    /* JADX INFO: renamed from: dt */
    public C7088k f44681dt;

    /* JADX INFO: renamed from: fo */
    public Map<String, Object> f44682fo;

    /* JADX INFO: renamed from: g */
    public JSONObject f44683g;

    /* JADX INFO: renamed from: i */
    public AbstractViewOnTouchListenerC8137t f44684i;

    /* JADX INFO: renamed from: mj */
    public C10008a f44685mj;

    /* JADX INFO: renamed from: t */
    public C7521vf f44686t;

    /* JADX INFO: renamed from: vf */
    public Context f44687vf;

    /* JADX INFO: renamed from: w */
    public InterfaceC10937vf f44688w;

    /* JADX INFO: renamed from: y */
    public C7076fo f44689y;

    @Override // com.byazt.p537nb.InterfaceC9095jq
    /* JADX INFO: renamed from: vf */
    public void mo27536vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
    }

    public C9916vf(Context context, ViewGroup viewGroup, C7521vf c7521vf, C7088k c7088k) {
        this.f44687vf = context;
        this.f44680a = viewGroup;
        this.f44686t = c7521vf;
        this.f44681dt = c7088k;
    }

    /* JADX INFO: renamed from: vf */
    public void m47914vf(InterfaceC10937vf interfaceC10937vf) {
        this.f44688w = interfaceC10937vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m47912vf(DownloadListener downloadListener) {
        PageWebView.m38317vf(this.f44683g, downloadListener);
    }

    /* JADX INFO: renamed from: vf */
    public void m47911vf() {
        C7521vf c7521vf = this.f44686t;
        if (c7521vf == null) {
            InterfaceC10937vf interfaceC10937vf = this.f44688w;
            if (interfaceC10937vf != null) {
                interfaceC10937vf.mo40237vf(-1);
                return;
            }
            return;
        }
        JSONObject jSONObjectM45396vf = C9491mj.m45394vf().m45396vf(c7521vf.m32188vf(), this.f44686t.m32183a());
        if (jSONObjectM45396vf == null) {
            C9528a.m45666vf(this.f44686t, new C9528a.a() { // from class: com.byazt.sgf.vf.1
                @Override // com.byazt.p595pw.C9528a.a
                /* JADX INFO: renamed from: vf */
                public void mo45670vf(JSONObject jSONObject) {
                    C9916vf.this.m47916vf(jSONObject);
                }

                @Override // com.byazt.p595pw.C9528a.a
                /* JADX INFO: renamed from: vf */
                public void mo45669vf() {
                    if (C9916vf.this.f44688w != null) {
                        C9916vf.this.f44688w.mo40237vf(-1);
                    }
                }
            });
        } else {
            m47916vf(jSONObjectM45396vf);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m47916vf(final JSONObject jSONObject) {
        final C9098lg c9098lg = new C9098lg(this.f44687vf);
        final JSONObject jSONObjectM28288ll = this.f44681dt.m28288ll();
        this.f44683g = jSONObjectM28288ll;
        C9093h c9093h = new C9093h();
        c9093h.m42645vf(this.f44687vf);
        HashMap map = new HashMap();
        map.put("key_reward_page", this.f44682fo);
        c9093h.m42646vf(map);
        c9098lg.m42674vf("reward_page", c9093h);
        c9098lg.m42669vf((InterfaceC9095jq) this);
        C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.sgf.vf.2
            @Override // java.lang.Runnable
            public void run() {
                C9916vf.this.f44684i = c9098lg.m42662vf(jSONObject);
                if (C9916vf.this.f44684i == null) {
                    if (C9916vf.this.f44688w != null) {
                        C9916vf.this.f44688w.mo40237vf(-1);
                    }
                } else {
                    c9098lg.m42657a(jSONObjectM28288ll);
                    C9916vf.this.f44680a.addView(C9916vf.this.f44684i.m36677g(), new FrameLayout.LayoutParams(C9916vf.this.f44684i.m36702s(), C9916vf.this.f44684i.m36734xj()));
                    if (C9916vf.this.f44688w != null) {
                        C9916vf.this.f44688w.mo40238vf(C9916vf.this.f44684i.m36677g());
                    }
                }
            }
        });
    }

    @Override // com.byazt.p537nb.InterfaceC9095jq
    /* JADX INFO: renamed from: vf */
    public void mo27537vf(C9101qa c9101qa, InterfaceC9095jq.a aVar, InterfaceC9095jq.vf vfVar) {
        if (c9101qa != null && c9101qa.m42684a() == 1) {
            m47909vf(c9101qa, c9101qa.m42687t());
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m47909vf(C9101qa c9101qa, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("type");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        strOptString.hashCode();
        if (!strOptString.equals("clickEvent")) {
            if (strOptString.equals("openPolicy")) {
                C11124i.m54369vf(this.f44687vf, this.f44681dt);
            }
        } else {
            C10008a c10008a = this.f44685mj;
            if (c10008a != null) {
                c10008a.mo30494vf(c9101qa.m42688vf().m36677g(), this.f44689y);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m47913vf(C10008a c10008a) {
        this.f44685mj = c10008a;
    }

    @Override // com.byazt.p537nb.InterfaceC9087c
    /* JADX INFO: renamed from: vf */
    public void mo42602vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, MotionEvent motionEvent) {
        this.f44689y.m27884t(motionEvent.getDeviceId());
        this.f44689y.m27855a(motionEvent.getToolType(0));
        this.f44689y.m27864dt(motionEvent.getSource());
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f44689y.m27883t(motionEvent.getRawX());
                this.f44689y.m27863dt(motionEvent.getRawY());
                this.f44689y.m27856a(System.currentTimeMillis());
                return;
            } else {
                if (actionMasked != 2) {
                    return;
                }
                this.f44689y.m27883t(motionEvent.getRawX());
                this.f44689y.m27863dt(motionEvent.getRawY());
                return;
            }
        }
        this.f44689y.m27872i((int) motionEvent.getRawX());
        this.f44689y.m27898w((int) motionEvent.getRawY());
        this.f44689y.m27889vf(motionEvent.getRawX());
        this.f44689y.m27854a(motionEvent.getRawY());
        this.f44689y.m27891vf(System.currentTimeMillis());
        this.f44689y.m27855a(motionEvent.getToolType(0));
        this.f44689y.m27884t(motionEvent.getDeviceId());
        this.f44689y.m27864dt(motionEvent.getSource());
        this.f44689y.m27859a(true);
        C11117e.m54329vf(motionEvent);
    }

    /* JADX INFO: renamed from: vf */
    public void m47915vf(Map<String, Object> map) {
        this.f44682fo = map;
    }

    /* JADX INFO: renamed from: a */
    public void m47910a() {
        PageWebView.m38316vf(this.f44683g);
    }
}
