package com.byazt.p339dz;

import android.graphics.Color;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.byazt.bvr.C7297y;
import com.byazt.ckr.C7389w;
import com.byazt.oqi.C9355vf;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7094mg;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7115tn;
import com.byazt.p271az.C7116u;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p386gf.C7966vf;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p435ih.C8322a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9397gn;
import com.byazt.p646sa.AbstractC9884vf;
import com.byazt.p646sa.C9881a;
import com.byazt.p646sa.C9883t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p741wh.AbstractEndCardFrameLayout;
import com.byazt.p762xc.C10651h;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11134ot;
import com.byazt.p817zn.C11136po;
import com.byazt.pny.C9503dt;
import com.byazt.sto.C10008a;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.dz.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 153, 63})
public class C7587a {

    /* JADX INFO: renamed from: a */
    public C7088k f32238a;

    /* JADX INFO: renamed from: cp */
    public boolean f32240cp;

    /* JADX INFO: renamed from: dt */
    public boolean f32242dt;

    /* JADX INFO: renamed from: fo */
    public C10008a f32243fo;

    /* JADX INFO: renamed from: g */
    public C7591vf f32244g;

    /* JADX INFO: renamed from: h */
    public AbstractC9884vf f32245h;

    /* JADX INFO: renamed from: i */
    public int f32246i;

    /* JADX INFO: renamed from: ju */
    public final C9355vf f32248ju;

    /* JADX INFO: renamed from: l */
    public C9883t f32249l;

    /* JADX INFO: renamed from: lg */
    public boolean f32250lg;

    /* JADX INFO: renamed from: mj */
    public AbstractEndCardFrameLayout f32251mj;

    /* JADX INFO: renamed from: t */
    public String f32254t;

    /* JADX INFO: renamed from: vf */
    public final TTBaseVideoActivity f32256vf;

    /* JADX INFO: renamed from: w */
    public int f32257w;

    /* JADX INFO: renamed from: y */
    public C7589i f32258y;

    /* JADX INFO: renamed from: z */
    public C9881a f32259z;

    /* JADX INFO: renamed from: qa */
    public int f32253qa = -1;

    /* JADX INFO: renamed from: cz */
    public boolean f32241cz = false;

    /* JADX INFO: renamed from: jq */
    public final AtomicBoolean f32247jq = new AtomicBoolean(false);

    /* JADX INFO: renamed from: tn */
    public final AtomicBoolean f32255tn = new AtomicBoolean(false);

    /* JADX INFO: renamed from: ot */
    public int f32252ot = 0;

    /* JADX INFO: renamed from: c */
    public boolean f32239c = false;

    /* JADX INFO: renamed from: com.byazt.dz.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo32518a();

        /* JADX INFO: renamed from: t */
        C7589i mo32519t();

        /* JADX INFO: renamed from: vf */
        void mo32520vf();
    }

    /* JADX INFO: renamed from: com.byazt.dz.a$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo32517vf();
    }

    public C7587a(TTBaseVideoActivity tTBaseVideoActivity) {
        this.f32256vf = tTBaseVideoActivity;
        this.f32248ju = new C9355vf(tTBaseVideoActivity);
    }

    /* JADX INFO: renamed from: vf */
    public void m32502vf(C7589i c7589i, C7591vf c7591vf, boolean z, String str, int i, int i2) {
        this.f32242dt = z;
        this.f32258y = c7589i;
        this.f32244g = c7591vf;
        this.f32254t = str;
        this.f32246i = i;
        this.f32257w = i2;
    }

    /* JADX INFO: renamed from: vf */
    public void m32501vf(C7088k c7088k, C10008a c10008a, C7966vf c7966vf, AbstractEndCardFrameLayout abstractEndCardFrameLayout) {
        if (this.f32239c) {
            return;
        }
        this.f32239c = true;
        this.f32238a = c7088k;
        this.f32243fo = c10008a;
        this.f32248ju.m44228vf(c7088k);
        this.f32251mj = abstractEndCardFrameLayout;
        m32497vf();
        m32503vf(c7966vf);
        this.f32240cp = C9503dt.m45455vf(String.valueOf(C11136po.m54514l(this.f32238a)));
    }

    /* JADX INFO: renamed from: vf */
    public void m32497vf() {
        if (this.f32238a.m28399tc() == 1) {
            return;
        }
        if (C11134ot.m54447a(this.f32238a)) {
            this.f32249l = new C9883t(this.f32256vf, this.f32238a, this.f32254t, this.f32246i, this.f32257w, this.f32242dt, this.f32251mj);
        }
        if (!TextUtils.isEmpty(C7104ox.m28713g(this.f32238a)) && !C9390c.m44357a().m52368ri()) {
            this.f32259z = new C9881a(this.f32256vf, this.f32238a, this.f32254t, this.f32246i, this.f32257w, this.f32242dt, this.f32251mj);
        }
        AbstractC9884vf abstractC9884vf = this.f32249l;
        if (abstractC9884vf == null) {
            abstractC9884vf = this.f32259z;
        }
        this.f32245h = abstractC9884vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m32499vf(long j, long j2, int i) {
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf != null) {
            abstractC9884vf.m47734vf(j, j2, i);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32498vf(int i, int i2) {
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf != null) {
            abstractC9884vf.m47733vf(i, i2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32508vf(boolean z) {
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf != null) {
            abstractC9884vf.mo47689a(z);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32503vf(C7966vf c7966vf) {
        Map<String, Object> mapM35901k = this.f32256vf.m35901k();
        this.f32248ju.m44229vf(this.f32243fo);
        C9883t c9883t = this.f32249l;
        if (c9883t != null) {
            c9883t.m47704vf(c7966vf);
            this.f32249l.mo47659vf(this.f32242dt, mapM35901k, this.f32258y.m32539dt());
            this.f32249l.mo47657vf(this.f32244g.m32596mj(), this.f32243fo);
            this.f32249l.m47703vf(new vf() { // from class: com.byazt.dz.a.1
                @Override // com.byazt.p339dz.C7587a.vf
                /* JADX INFO: renamed from: vf */
                public void mo32517vf() {
                    C7587a.this.m32477i(false);
                }
            });
            this.f32249l.m47702vf(new a() { // from class: com.byazt.dz.a.2
                @Override // com.byazt.p339dz.C7587a.a
                /* JADX INFO: renamed from: vf */
                public void mo32520vf() {
                    C7587a.this.f32256vf.m35867a(true, true);
                }

                @Override // com.byazt.p339dz.C7587a.a
                /* JADX INFO: renamed from: a */
                public void mo32518a() {
                    C7587a.this.f32256vf.m35902l();
                }

                @Override // com.byazt.p339dz.C7587a.a
                /* JADX INFO: renamed from: t */
                public C7589i mo32519t() {
                    return C7587a.this.f32258y;
                }
            });
        }
        C9881a c9881a = this.f32259z;
        if (c9881a != null) {
            c9881a.mo47659vf(this.f32242dt, mapM35901k, this.f32258y.m32539dt());
            this.f32259z.mo47657vf(this.f32244g.m32596mj(), this.f32243fo);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32460a() {
        C9883t c9883t = this.f32249l;
        if (c9883t != null) {
            c9883t.m47701td();
        }
        C9881a c9881a = this.f32259z;
        if (c9881a != null) {
            c9881a.m47660yz();
        }
    }

    /* JADX INFO: renamed from: t */
    public void m32493t() {
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf != null) {
            abstractC9884vf.mo47695l();
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m32467dt() {
        if (m32484mp()) {
            return;
        }
        int i = this.f32253qa;
        if (i >= 0) {
            this.f32256vf.m35862a(i);
            m32458vf(0L);
        }
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf != null) {
            abstractC9884vf.mo47698pw();
        }
    }

    /* JADX INFO: renamed from: i */
    public void m32476i() {
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf != null) {
            abstractC9884vf.mo47694ju();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32462a(boolean z) {
        if (this.f32253qa >= 0) {
            this.f32256vf.m35904lg();
        }
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf != null) {
            abstractC9884vf.mo47690dt(z);
        }
    }

    /* JADX INFO: renamed from: w */
    public void m32510w() {
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf != null) {
            abstractC9884vf.m47724jq();
        }
        AbstractC9884vf abstractC9884vf2 = this.f32245h;
        if (abstractC9884vf2 != null) {
            abstractC9884vf2.mo47692h();
        }
    }

    /* JADX INFO: renamed from: mj */
    public void m32483mj() {
        C9881a c9881a = this.f32259z;
        if (c9881a != null) {
            c9881a.mo47653lg();
        }
        C9883t c9883t = this.f32249l;
        if (c9883t != null) {
            c9883t.mo47653lg();
        }
    }

    /* JADX INFO: renamed from: y */
    public void m32514y() {
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf != null) {
            abstractC9884vf.m47728qa();
        }
    }

    /* JADX INFO: renamed from: g */
    public void m32473g() {
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf != null) {
            abstractC9884vf.m47741ww();
        }
    }

    /* JADX INFO: renamed from: fo */
    public int m32472fo() {
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf != null) {
            return abstractC9884vf.m47721fo();
        }
        return 0;
    }

    /* JADX INFO: renamed from: z */
    public String m32516z() {
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf != null) {
            return abstractC9884vf.m47743z();
        }
        return "";
    }

    /* JADX INFO: renamed from: vf */
    public void m32506vf(Map<String, Object> map) {
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf != null) {
            abstractC9884vf.mo47705vf(map);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m32480l() {
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf != null) {
            abstractC9884vf.m47719cz();
        }
    }

    /* JADX INFO: renamed from: ju */
    public void m32479ju() {
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf != null) {
            abstractC9884vf.m47731tn();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32509vf(boolean z, int i, String str) {
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf != null) {
            abstractC9884vf.m47739vf(z, i, str);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m32475h() {
        if (!this.f32256vf.m35871b().mo30317b()) {
            m32469e();
        }
        this.f32258y.m32546t(false);
        this.f32258y.m32558w(false);
        this.f32258y.m32538a(this.f32238a.m28492wj());
        this.f32258y.m32544mj(false);
        m32453k();
        if (this.f32245h == null && C9390c.m44357a().m52368ri() && !TextUtils.isEmpty(C7104ox.m28713g(this.f32238a))) {
            C9881a c9881a = new C9881a(this.f32256vf, this.f32238a, this.f32254t, this.f32246i, this.f32257w, this.f32242dt, this.f32251mj);
            this.f32259z = c9881a;
            c9881a.mo47659vf(this.f32242dt, this.f32256vf.m35901k(), this.f32258y.m32539dt());
            this.f32259z.mo47657vf(this.f32244g.m32596mj(), this.f32243fo);
            m32460a();
            this.f32245h = this.f32259z;
        }
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf != null) {
            abstractC9884vf.m47723i();
            this.f32245h.mo47656vf(1);
            this.f32258y.m32541i(true ^ (this.f32245h instanceof C9881a));
            return;
        }
        this.f32258y.m32541i(false);
    }

    /* JADX INFO: renamed from: t */
    public void m32494t(boolean z) {
        this.f32250lg = z;
        C9883t c9883t = this.f32249l;
        if (c9883t != null) {
            c9883t.m47707w(z);
        }
    }

    /* JADX INFO: renamed from: lg */
    public boolean m32481lg() {
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf != null) {
            return abstractC9884vf.m47725mj();
        }
        return false;
    }

    /* JADX INFO: renamed from: qa */
    public void m32490qa() {
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf != null) {
            abstractC9884vf.m47742y();
        }
    }

    /* JADX INFO: renamed from: cz */
    public boolean m32466cz() {
        boolean zM32496tn;
        if (C7104ox.m28728z(this.f32238a)) {
            zM32496tn = m32478jq();
        } else {
            zM32496tn = m32496tn();
        }
        if (this.f32245h == null && !TextUtils.isEmpty(C7104ox.m28713g(this.f32238a)) && C9390c.m44357a().m52368ri()) {
            return true;
        }
        if (m32464c()) {
            return zM32496tn || C11134ot.m54447a(this.f32238a);
        }
        return false;
    }

    /* JADX INFO: renamed from: jq */
    public boolean m32478jq() {
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf != null) {
            return abstractC9884vf.m47716a();
        }
        return false;
    }

    /* JADX INFO: renamed from: tn */
    public boolean m32496tn() {
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf != null) {
            return abstractC9884vf.m47730t();
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public boolean m32464c() {
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf != null) {
            return abstractC9884vf.m47720dt();
        }
        return false;
    }

    /* JADX INFO: renamed from: ot */
    public boolean m32486ot() {
        if (this.f32241cz) {
            return true;
        }
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf instanceof C9883t) {
            return this.f32249l.m47691gn();
        }
        return abstractC9884vf instanceof C9881a;
    }

    /* JADX INFO: renamed from: cp */
    public void m32465cp() {
        C9881a c9881a = this.f32259z;
        if (c9881a != null) {
            this.f32245h = c9881a;
        }
    }

    /* JADX INFO: renamed from: p */
    public void m32487p() {
        C9881a c9881a = this.f32259z;
        if (c9881a != null) {
            c9881a.m47722g();
        }
        C9883t c9883t = this.f32249l;
        if (c9883t != null) {
            c9883t.m47722g();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m32469e() {
        if (C11134ot.m54451t(this.f32238a) || m32484mp()) {
            return;
        }
        this.f32253qa = Math.max(m32456vf(this.f32238a), 0);
        m32458vf(0L);
    }

    /* JADX INFO: renamed from: vf */
    private int m32456vf(C7088k c7088k) {
        return c7088k.m28318ni();
    }

    /* JADX INFO: renamed from: pw */
    public void m32489pw() {
        m32494t(true);
        C9883t c9883t = this.f32249l;
        if (c9883t != null && c9883t.m47730t()) {
            this.f32249l.mo47656vf(this.f32256vf.m35871b() instanceof C7297y ? 2 : 0);
        } else {
            m32477i(false);
        }
        if (this.f32259z != null) {
            this.f32245h = this.f32249l;
        }
    }

    /* JADX INFO: renamed from: ww */
    public boolean m32512ww() {
        C9883t c9883t = this.f32249l;
        return c9883t != null && c9883t.m47730t();
    }

    /* JADX INFO: renamed from: td */
    public C9397gn m32495td() {
        C9883t c9883t = this.f32249l;
        if (c9883t != null) {
            return c9883t.m47697n();
        }
        return null;
    }

    /* JADX INFO: renamed from: yz */
    public void m32515yz() {
        m32494t(false);
        C9883t c9883t = this.f32249l;
        if (c9883t != null) {
            c9883t.mo47706w();
        }
        if (this.f32241cz) {
            m32471fj();
        }
        C9881a c9881a = this.f32259z;
        if (c9881a != null) {
            this.f32245h = c9881a;
        }
    }

    /* JADX INFO: renamed from: mg */
    public boolean m32482mg() {
        return this.f32245h instanceof C9883t;
    }

    /* JADX INFO: renamed from: gn */
    public boolean m32474gn() {
        return this.f32250lg;
    }

    /* JADX INFO: renamed from: vf */
    private void m32458vf(long j) {
        int i = this.f32253qa / 1000;
        if (!C7116u.m28873cz(this.f32238a)) {
            if (i > 0) {
                this.f32258y.m32556vf(false, i + "s", null, false, false);
            } else {
                this.f32258y.m32556vf(false, null, null, true, true);
            }
        }
        if (i > 0) {
            this.f32253qa = (int) (((long) this.f32253qa) - j);
            this.f32256vf.m35939vf(j);
        }
    }

    /* JADX INFO: renamed from: n */
    public boolean m32485n() {
        C9881a c9881a = this.f32259z;
        if (c9881a == null) {
            return false;
        }
        return c9881a.m47726ot();
    }

    /* JADX INFO: renamed from: r */
    public void m32491r() {
        m32458vf(1000L);
    }

    /* JADX INFO: renamed from: s */
    public boolean m32492s() {
        C9883t c9883t = this.f32249l;
        if (c9883t != null) {
            return c9883t.m47699r();
        }
        return false;
    }

    /* JADX INFO: renamed from: dt */
    public void m32468dt(boolean z) {
        this.f32247jq.set(z);
    }

    /* JADX INFO: renamed from: xj */
    public boolean m32513xj() {
        return this.f32247jq.get();
    }

    /* JADX INFO: renamed from: i */
    public void m32477i(boolean z) {
        if (m32513xj() || m32474gn()) {
            this.f32241cz = true;
            AbstractC9884vf abstractC9884vf = this.f32245h;
            if (abstractC9884vf != null) {
                abstractC9884vf.m47717c();
                this.f32245h.mo47706w();
            }
            C9883t c9883t = this.f32249l;
            if (c9883t != null) {
                c9883t.m47727p();
            }
            C7589i c7589i = this.f32258y;
            if (c7589i != null) {
                c7589i.m32543mj();
            }
            if (this.f32258y != null && this.f32238a.m28191f()) {
                C11112ab.m54270vf(this.f32258y.m32539dt(), 0);
            }
            C10944h.m53426vf().m53494w(new InterfaceC7545vf() { // from class: com.byazt.dz.a.3
                @Override // com.byazt.p331dq.InterfaceC7545vf
                /* JADX INFO: renamed from: vf */
                public InterfaceC10936vf mo27576vf() throws Exception {
                    C10935a c10935aM53399w = C10935a.m53374a().m53395vf(C7587a.this.f32242dt ? 7 : 8).m53393t(String.valueOf(C11136po.m54514l(C7587a.this.f32238a))).m53399w(C11136po.m54533qa(C7587a.this.f32238a));
                    c10935aM53399w.m53377a(C7587a.this.m32472fo()).m53390mj(C7587a.this.m32516z());
                    c10935aM53399w.m53401y(C7587a.this.f32238a.mo28488w_()).m53379dt(C7587a.this.f32238a.mo28171dt());
                    return c10935aM53399w;
                }
            });
            this.f32248ju.m44227vf();
            if (C7115tn.m28861vf(this.f32238a)) {
                this.f32256vf.m35900ju(8);
            }
            this.f32258y.m32555vf(true);
            this.f32258y.m32544mj(false);
            this.f32256vf.m35917po().postDelayed(new Runnable() { // from class: com.byazt.dz.a.4
                @Override // java.lang.Runnable
                public void run() {
                    C7587a.this.f32258y.m32555vf(true);
                    if (C7587a.this.f32258y.m32542i()) {
                        return;
                    }
                    C7587a.this.f32258y.m32556vf(false, null, null, true, true);
                    if (C7587a.this.m32492s() && C7587a.this.f32242dt) {
                        C7587a.this.m32454m();
                    }
                }
            }, 500L);
            if (z) {
                if (!C7116u.m28873cz(this.f32238a)) {
                    this.f32258y.m32556vf(false, null, null, true, true);
                }
                this.f32258y.m32541i(false);
                this.f32258y.m32538a(this.f32238a.m28492wj());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public void m32454m() {
        if (this.f32256vf.isDestroyed()) {
            return;
        }
        Toast toast = new Toast(this.f32256vf);
        toast.setDuration(1);
        toast.setGravity(17, 0, 0);
        LinearLayout linearLayout = new LinearLayout(this.f32256vf);
        linearLayout.setBackgroundColor(Color.parseColor("#CC161823"));
        linearLayout.setOrientation(1);
        linearLayout.setPadding(C11112ab.m54256t(this.f32256vf, 20.0f), C11112ab.m54256t(this.f32256vf, 12.0f), C11112ab.m54256t(this.f32256vf, 20.0f), C11112ab.m54256t(this.f32256vf, 12.0f));
        TextView textView = new TextView(this.f32256vf);
        textView.setTextColor(-1);
        textView.setText("请求异常无法发放奖励，请关闭重试");
        textView.setTextSize(2, 14.0f);
        linearLayout.addView(textView);
        toast.setView(linearLayout);
        toast.show();
        this.f32256vf.m35917po().postDelayed(new Runnable() { // from class: com.byazt.dz.a.5
            @Override // java.lang.Runnable
            public void run() {
                C7587a.this.m32454m();
            }
        }, 6000L);
    }

    /* JADX INFO: renamed from: fj */
    public void m32471fj() {
        this.f32248ju.m44226t();
    }

    /* JADX INFO: renamed from: vf */
    public void m32500vf(C7088k c7088k, C10008a c10008a) {
        this.f32238a = c7088k;
        this.f32243fo = c10008a;
        this.f32248ju.m44228vf(c7088k);
        this.f32248ju.m44229vf(this.f32243fo);
        if (C11134ot.m54447a(c7088k)) {
            if (this.f32249l == null) {
                this.f32249l = new C9883t(this.f32256vf, c7088k, this.f32254t, this.f32246i, this.f32257w, this.f32242dt, this.f32251mj);
            }
            C9883t c9883t = this.f32249l;
            this.f32245h = c9883t;
            c9883t.m47703vf(new vf() { // from class: com.byazt.dz.a.6
                @Override // com.byazt.p339dz.C7587a.vf
                /* JADX INFO: renamed from: vf */
                public void mo32517vf() {
                    C7587a.this.m32477i(false);
                }
            });
            this.f32249l.m47702vf(new a() { // from class: com.byazt.dz.a.7
                @Override // com.byazt.p339dz.C7587a.a
                /* JADX INFO: renamed from: vf */
                public void mo32520vf() {
                    C7587a.this.f32256vf.m35867a(true, true);
                }

                @Override // com.byazt.p339dz.C7587a.a
                /* JADX INFO: renamed from: a */
                public void mo32518a() {
                    C7587a.this.f32256vf.m35902l();
                }

                @Override // com.byazt.p339dz.C7587a.a
                /* JADX INFO: renamed from: t */
                public C7589i mo32519t() {
                    return C7587a.this.f32258y;
                }
            });
        } else {
            this.f32245h = this.f32259z;
        }
        try {
            AbstractC9884vf abstractC9884vf = this.f32245h;
            if (abstractC9884vf != null) {
                abstractC9884vf.m47735vf(this.f32238a);
                this.f32245h.mo47659vf(this.f32242dt, this.f32256vf.m35901k(), this.f32258y.m32539dt());
                this.f32245h.mo47657vf(this.f32244g.m32596mj(), this.f32243fo);
                m32460a();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32505vf(final String str) {
        this.f32256vf.m35917po().post(new Runnable() { // from class: com.byazt.dz.a.8
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                C7587a.this.f32248ju.m44230vf(str);
            }
        });
    }

    /* JADX INFO: renamed from: po */
    public String m32488po() {
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf != null) {
            return abstractC9884vf.mo47652e();
        }
        return "endcard";
    }

    /* JADX INFO: renamed from: w */
    public void m32511w(boolean z) {
        C9883t c9883t = this.f32249l;
        if (c9883t != null) {
            c9883t.m47693i(z);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32461a(int i, int i2) {
        C9883t c9883t = this.f32249l;
        if (c9883t != null) {
            c9883t.m47688a(i, i2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32507vf(JSONObject jSONObject) {
        AbstractC9884vf abstractC9884vf = this.f32245h;
        if (abstractC9884vf != null) {
            abstractC9884vf.m47737vf(jSONObject);
        }
    }

    /* JADX INFO: renamed from: ab */
    public void m32463ab() {
        this.f32252ot = C7116u.m28867a(this.f32238a, this.f32256vf.m35871b().m30435ab());
        this.f32255tn.set(C7116u.m28886ot(this.f32238a));
        C7389w.f31117t = true;
    }

    /* JADX INFO: renamed from: mp */
    public boolean m32484mp() {
        return m32513xj() && this.f32255tn.get();
    }

    /* JADX INFO: renamed from: f */
    public int m32470f() {
        return this.f32252ot;
    }

    /* JADX INFO: renamed from: vf */
    public void m32504vf(C10651h c10651h) {
        C9881a c9881a = this.f32259z;
        if (c9881a == null) {
            return;
        }
        c9881a.m47658vf(c10651h);
    }

    /* JADX INFO: renamed from: k */
    private void m32453k() {
        try {
            if (!C7094mg.m28579vf(this.f32238a) || this.f32240cp) {
                return;
            }
            float[] fArrM38192vf = C8322a.m38192vf(this.f32256vf.getApplicationContext(), this.f32238a.m28183ej(), this.f32238a.m28362qw());
            float f = fArrM38192vf[0];
            float f2 = fArrM38192vf[1];
            if (this.f32238a.m28183ej() == 100.0f) {
                this.f32246i = (int) f;
                this.f32257w = (int) f2;
                return;
            }
            int[] iArrM38193vf = C8322a.m38193vf(this.f32256vf.getApplicationContext(), this.f32238a.m28183ej(), this.f32238a.m28334oy(), this.f32238a.m28362qw());
            int i = iArrM38193vf[0];
            int i2 = iArrM38193vf[1];
            int i3 = iArrM38193vf[2];
            int i4 = iArrM38193vf[3];
            float f3 = i;
            float f4 = i3;
            this.f32246i = (int) ((f - f3) - f4);
            float f5 = i2;
            float f6 = i4;
            this.f32257w = (int) ((f2 - f5) - f6);
            this.f32256vf.getWindow().getDecorView().setPadding(C11112ab.m54256t(this.f32256vf, f3), C11112ab.m54256t(this.f32256vf, f5), C11112ab.m54256t(this.f32256vf, f4), C11112ab.m54256t(this.f32256vf, f6));
        } catch (Throwable unused) {
        }
    }
}
