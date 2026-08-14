package com.byazt.yzq;

import android.os.Looper;
import android.os.Message;
import com.byazt.lgj.C8791a;
import com.byazt.p271az.C7088k;
import com.byazt.p370fm.C7820c;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p537nb.InterfaceC9088cp;
import com.byazt.p575oy.C9390c;
import com.byazt.p584ph.C9472a;
import com.byazt.p584ph.C9475mj;
import com.byazt.p587pl.C9488fo;
import com.byazt.p587pl.InterfaceC9492t;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p762xc.InterfaceC10656mj;
import com.byazt.p762xc.InterfaceC10661y;
import com.byazt.vaf.InterfaceC10303a;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.yzq.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 45, 16})
public class C11039vf implements InterfaceC9804fj.vf {

    /* JADX INFO: renamed from: a */
    public C9475mj f50571a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC10656mj f50572dt;

    /* JADX INFO: renamed from: i */
    public InterfaceC10661y f50573i;

    /* JADX INFO: renamed from: t */
    public final C7088k f50574t;

    /* JADX INFO: renamed from: vf */
    public HandlerC8813gn f50575vf = new HandlerC8813gn(Looper.getMainLooper(), this);

    /* JADX INFO: renamed from: w */
    public InterfaceC10303a f50576w;

    public C11039vf(C7088k c7088k) {
        this.f50574t = c7088k;
    }

    /* JADX INFO: renamed from: vf */
    public void m53866vf(InterfaceC10661y interfaceC10661y) {
        this.f50573i = interfaceC10661y;
    }

    /* JADX INFO: renamed from: vf */
    public void m53865vf(InterfaceC10656mj interfaceC10656mj) {
        this.f50572dt = interfaceC10656mj;
    }

    /* JADX INFO: renamed from: vf */
    public void m53864vf(InterfaceC10303a interfaceC10303a) {
        this.f50576w = interfaceC10303a;
    }

    /* JADX INFO: renamed from: vf */
    public void m53867vf(String str, String str2, final int i, final int i2, int i3) {
        if (i3 > 0) {
            this.f50575vf.sendEmptyMessageDelayed(1, i3);
        }
        C9488fo.m45374vf(str, str2, new InterfaceC9492t() { // from class: com.byazt.yzq.vf.1
            @Override // com.byazt.p587pl.InterfaceC9492t
            /* JADX INFO: renamed from: vf */
            public void mo30652vf(String str3) {
                try {
                    C11039vf c11039vf = C11039vf.this;
                    c11039vf.m53862vf(c11039vf.f50574t, new JSONObject(str3), i, i2);
                } catch (Throwable unused) {
                    if (C11039vf.this.f50572dt != null) {
                        C11039vf.this.f50572dt.mo30413vf(-1, "render fail");
                    }
                }
            }

            @Override // com.byazt.p587pl.InterfaceC9492t
            /* JADX INFO: renamed from: vf */
            public void mo30651vf() {
                if (C11039vf.this.f50572dt != null) {
                    C11039vf.this.f50572dt.mo30413vf(-1, "request fail");
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m53862vf(C7088k c7088k, JSONObject jSONObject, int i, int i2) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("width", i);
            jSONObject2.put("height", i2);
        } catch (Throwable unused) {
        }
        C9472a.vf vfVar = new C9472a.vf();
        vfVar.m52082vf(C8791a.m40898vf(c7088k, jSONObject2, jSONObject, false, null, false));
        vfVar.m45199vf((InterfaceC9088cp) new C7820c());
        vfVar.m45198vf(i);
        vfVar.m45194a(0.0f);
        C9475mj c9475mj = new C9475mj(C9390c.getContext(), null, vfVar.mo45200vf(), null);
        this.f50571a = c9475mj;
        InterfaceC10656mj interfaceC10656mj = this.f50572dt;
        if (interfaceC10656mj != null) {
            c9475mj.mo34607vf(interfaceC10656mj);
        }
        InterfaceC10661y interfaceC10661y = this.f50573i;
        if (interfaceC10661y != null) {
            this.f50571a.m45297vf(interfaceC10661y);
        }
        InterfaceC10303a interfaceC10303a = this.f50576w;
        if (interfaceC10303a != null) {
            this.f50571a.m45310vf(interfaceC10303a);
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        InterfaceC10656mj interfaceC10656mj;
        if (message.what == 1 && (interfaceC10656mj = this.f50572dt) != null) {
            interfaceC10656mj.mo30413vf(-2, "render timeout");
        }
    }
}
