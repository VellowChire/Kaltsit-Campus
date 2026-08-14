package com.byazt.jbv;

import android.view.View;
import android.view.ViewGroup;
import com.byazt.p256af.C6970w;
import com.byazt.p271az.AbstractC7087ju;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7114td;
import com.byazt.p426hy.C8190vf;
import com.byazt.p491kv.AbstractC8716a;
import com.byazt.p491kv.AbstractC8724vf;
import com.byazt.p491kv.C8717dt;
import com.byazt.p491kv.C8723t;
import com.byazt.p491kv.InterfaceC8722mj;
import com.byazt.p491kv.PlayableFeedWebView;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11147xj;
import com.byazt.rfk.C9743mj;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.jbv.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 64, 15})
public class C8497t extends AbstractC8716a {

    /* JADX INFO: renamed from: dt */
    public PlayableFeedWebView f37417dt;

    /* JADX INFO: renamed from: i */
    public final InterfaceC8722mj f37418i;

    public C8497t(C7088k c7088k, AbstractC8724vf abstractC8724vf) {
        super(c7088k, abstractC8724vf);
        this.f37418i = new InterfaceC8722mj() { // from class: com.byazt.jbv.t.1
            @Override // com.byazt.p491kv.InterfaceC8722mj
            /* JADX INFO: renamed from: i */
            public void mo38864i() {
            }

            @Override // com.byazt.p491kv.InterfaceC8722mj
            /* JADX INFO: renamed from: vf */
            public void mo38867vf(int i) {
            }

            @Override // com.byazt.p491kv.InterfaceC8722mj
            /* JADX INFO: renamed from: vf */
            public void mo38866vf() {
                if (C8497t.this.f37417dt != null) {
                    C8497t.this.f37417dt.m40378w();
                }
            }

            @Override // com.byazt.p491kv.InterfaceC8722mj
            /* JADX INFO: renamed from: vf */
            public void mo38868vf(boolean z) {
                if (C8497t.this.f37417dt != null) {
                    C8497t.this.f37417dt.m40377vf(z);
                }
            }

            @Override // com.byazt.p491kv.InterfaceC8722mj
            /* JADX INFO: renamed from: a */
            public void mo38862a() {
                if (C8497t.this.f37417dt != null) {
                    C8497t.this.f37417dt.m40372mj();
                }
            }

            @Override // com.byazt.p491kv.InterfaceC8722mj
            /* JADX INFO: renamed from: t */
            public void mo38865t() {
                if (C8497t.this.f37417dt != null) {
                    C8497t.this.f37417dt.m40379y();
                }
            }

            @Override // com.byazt.p491kv.InterfaceC8722mj
            /* JADX INFO: renamed from: dt */
            public void mo38863dt() {
                if (C7114td.m28840vf() && C8497t.this.f38641t != null) {
                    C8497t.this.f38641t.m37180vf(C8497t.this.f38642vf);
                }
            }
        };
        this.f38641t = new C8190vf(c7088k, mo38857a());
    }

    /* JADX INFO: renamed from: vf */
    public boolean m38861vf(ViewGroup viewGroup, View view) {
        if (mo38857a() == null || view == null || viewGroup == null) {
            C8723t.m40424vf(this.f38642vf, mo38857a(), false, 5);
            return false;
        }
        if (!C7114td.m28839t(this.f38642vf)) {
            C8723t.m40424vf(this.f38642vf, mo38857a(), false, 6);
            return false;
        }
        if (C8717dt.m40404vf(viewGroup)) {
            String name = viewGroup.getClass().getName();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("container_name", name);
                jSONObject.put("enable_layout_restrict", C9390c.m44357a().m52403v());
            } catch (JSONException unused) {
            }
            C8723t.m40426vf(this.f38642vf, mo38857a(), false, 1, jSONObject);
            return false;
        }
        if (C8717dt.m40405vf(this.f38642vf, false)) {
            return true;
        }
        C8723t.m40424vf(this.f38642vf, mo38857a(), false, 2);
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m38858a(final ViewGroup viewGroup, final View view) {
        if (!m38861vf(viewGroup, view)) {
            C6970w.m26650vf(C9743mj.m46975vf(this.f38642vf), 2);
            return;
        }
        C6970w.m26650vf(C9743mj.m46975vf(this.f38642vf), 1);
        C8723t.m40423vf(this.f38642vf, mo38857a(), true);
        PlayableFeedWebView playableFeedWebView = new PlayableFeedWebView(this.f38641t, viewGroup);
        this.f37417dt = playableFeedWebView;
        this.f38641t.m37182vf(playableFeedWebView);
        this.f37417dt.setMaterialMeta(C11147xj.m54690vf(this.f38642vf));
        this.f37417dt.setEasyPlayableListener(this.f38639a);
        viewGroup.post(new Runnable() { // from class: com.byazt.jbv.t.2
            @Override // java.lang.Runnable
            public void run() {
                C8723t.m40418a(C8497t.this.f38642vf, C8497t.this.mo38857a(), true);
                C8497t c8497t = C8497t.this;
                c8497t.m40391vf(viewGroup, view, c8497t.f37417dt, (float[]) null);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public void m38859t() {
        PlayableFeedWebView playableFeedWebView = this.f37417dt;
        if (playableFeedWebView != null) {
            playableFeedWebView.destroy();
        }
    }

    @Override // com.byazt.p491kv.AbstractC8716a
    /* JADX INFO: renamed from: a */
    public AbstractC7087ju mo38857a() {
        return C7114td.m28838mj(this.f38642vf);
    }

    @Override // com.byazt.p491kv.AbstractC8716a
    /* JADX INFO: renamed from: vf */
    public InterfaceC8722mj mo38860vf() {
        return this.f37418i;
    }
}
