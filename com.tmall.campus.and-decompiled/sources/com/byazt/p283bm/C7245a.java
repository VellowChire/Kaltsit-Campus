package com.byazt.p283bm;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.p369fl.C7789a;
import com.byazt.p369fl.C7795t;
import com.byazt.p369fl.C7796vf;
import com.byazt.p369fl.C7798y;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p413hl.C8138vf;
import com.byazt.p537nb.C9098lg;
import com.byazt.p537nb.InterfaceC9105w;
import com.byazt.p661sr.InterfaceC9999vf;
import com.byazt.p661sr.Swiper;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p815zl.C11087g;
import com.byazt.p815zl.C11095w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bm.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_OPT_SUB_FIRST_LOAD_TIME, 63})
public class C7245a extends C8138vf<Swiper> implements InterfaceC9999vf {

    /* JADX INFO: renamed from: ac */
    public JSONArray f30384ac;

    /* JADX INFO: renamed from: ag */
    public boolean f30385ag;

    /* JADX INFO: renamed from: bh */
    public boolean f30386bh;

    /* JADX INFO: renamed from: bm */
    public float f30387bm;

    /* JADX INFO: renamed from: bt */
    public float f30388bt;

    /* JADX INFO: renamed from: cm */
    public float f30389cm;

    /* JADX INFO: renamed from: ef */
    public String f30390ef;

    /* JADX INFO: renamed from: fk */
    public boolean f30391fk;

    /* JADX INFO: renamed from: fy */
    public String f30392fy;

    /* JADX INFO: renamed from: gm */
    public float f30393gm;

    /* JADX INFO: renamed from: il */
    public float f30394il;

    /* JADX INFO: renamed from: jl */
    public float f30395jl;

    /* JADX INFO: renamed from: jw */
    public int f30396jw;

    /* JADX INFO: renamed from: kd */
    public boolean f30397kd;

    /* JADX INFO: renamed from: lw */
    public int f30398lw;

    /* JADX INFO: renamed from: lz */
    public int f30399lz;

    /* JADX INFO: renamed from: mv */
    public int f30400mv;

    /* JADX INFO: renamed from: pb */
    public boolean f30401pb;

    /* JADX INFO: renamed from: rx */
    public String f30402rx;

    /* JADX INFO: renamed from: st */
    public boolean f30403st;

    /* JADX INFO: renamed from: tb */
    public int f30404tb;

    /* JADX INFO: renamed from: to */
    public float f30405to;

    /* JADX INFO: renamed from: ud */
    public float f30406ud;

    /* JADX INFO: renamed from: uj */
    public int f30407uj;

    /* JADX INFO: renamed from: ut */
    public float f30408ut;

    /* JADX INFO: renamed from: vi */
    public float f30409vi;

    /* JADX INFO: renamed from: we */
    public boolean f30410we;

    /* JADX INFO: renamed from: wm */
    public float f30411wm;

    public C7245a(Context context) {
        super(context);
        this.f30399lz = 0;
        this.f30391fk = true;
        this.f30403st = true;
        this.f30406ud = 500.0f;
        this.f30411wm = -1.0f;
        this.f30393gm = 2000.0f;
        this.f30392fy = "slide";
        this.f30390ef = "dot";
        this.f30389cm = 8.0f;
        this.f30405to = 8.0f;
        this.f30409vi = 50.0f;
        this.f30395jl = 90.0f;
        this.f30397kd = false;
        this.f30407uj = Color.parseColor("#666666");
        this.f30404tb = Color.parseColor("#ffffff");
        this.f30402rx = AtomString.ATOM_EXT_row;
        this.f30388bt = 1.0f;
        this.f30408ut = 0.0f;
        this.f30387bm = 0.0f;
        this.f30394il = 0.0f;
        this.f30400mv = 0;
        this.f30396jw = 0;
        this.f30410we = true;
        this.f30386bh = false;
        this.f30401pb = true;
        float fM34335vf = C7798y.m34335vf(this.f35222a, 8.0f);
        this.f30389cm = fM34335vf;
        this.f30405to = fM34335vf;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public View mo29260vf() {
        Swiper swiper = new Swiper(this.f35222a);
        this.f35261i = swiper;
        swiper.m48292vf((InterfaceC7246dt) this);
        return this.f35261i;
    }

    @Override // com.byazt.p413hl.C8138vf, com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
        ((Swiper) this.f35261i).m48277t((int) this.f30406ud).m48271i(this.f30386bh).m48285vf(this.f30390ef).m48282vf(this.f30389cm).m48258a(this.f30405to).m48276t(this.f30409vi).m48262dt(this.f30395jl).m48260a(this.f30402rx).m48283vf(this.f30399lz).m48257a().m48264dt(this.f30391fk).m48286vf(this.f30403st).m48259a((int) this.f30406ud).m48263dt((int) this.f30393gm).m48270i((int) this.f30411wm).m48261a(this.f30410we).m48279t(this.f30397kd).m48274mj(this.f30407uj).m48288w(this.f30404tb).m48267g((int) this.f30387bm).m48266fo((int) this.f30394il).m48290y((int) this.f30408ut).m48269i(this.f30388bt).m48278t(this.f30392fy).m48268h(this.f30396jw);
        ((Swiper) this.f35261i).setOnPageChangeListener(this);
        if (this.f30400mv == 1) {
            m29932dd();
        } else {
            m29931au();
        }
        ((Swiper) this.f35261i).m48280t();
    }

    @Override // com.byazt.p413hl.C8138vf
    /* JADX INFO: renamed from: vf */
    public void mo29939vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        if (abstractViewOnTouchListenerC8137t == null) {
            return;
        }
        ((C8138vf) this).f35347vf.add(abstractViewOnTouchListenerC8137t);
    }

    @Override // com.byazt.p413hl.C8138vf
    /* JADX INFO: renamed from: vf */
    public void mo29940vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, ViewGroup.LayoutParams layoutParams) {
        if (abstractViewOnTouchListenerC8137t == null) {
            return;
        }
        ((C8138vf) this).f35347vf.add(abstractViewOnTouchListenerC8137t);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        super.mo27549vf(str, str2);
        if (TextUtils.isEmpty(str)) {
        }
        str.hashCode();
        switch (str) {
            case "startDelay":
                this.f30411wm = C7795t.m34321vf(str2, -1.0f);
                break;
            case "startIndex":
                this.f30396jw = C7795t.m34322vf(str2, 0);
                break;
            case "indicatorColor":
                this.f30407uj = C7796vf.m34331vf(str2, this.f30407uj);
                break;
            case "indicatorStyle":
                this.f30390ef = str2;
                break;
            case "indicatorWidth":
                this.f30389cm = C7798y.m34335vf(this.f35222a, C7795t.m34321vf(str2, 8.0f));
                break;
            case "indicatorHeight":
                this.f30405to = C7798y.m34335vf(this.f35222a, C7795t.m34321vf(str2, 8.0f));
                break;
            case "nextMargin":
                this.f30394il = C7798y.m34335vf(this.f35222a, C7795t.m34321vf(str2, 0.0f));
                break;
            case "driveMode":
                this.f30400mv = C7795t.m34322vf(str2, 0);
                break;
            case "effect":
                this.f30392fy = str2;
                break;
            case "direction":
                if (TextUtils.equals(str2, "vertical")) {
                    this.f30399lz = 1;
                    break;
                } else {
                    this.f30399lz = 0;
                    break;
                }
                break;
            case "disableOnInteraction":
                this.f30386bh = C7795t.m34324vf(str2, false);
                break;
            case "indicator":
                this.f30397kd = C7795t.m34324vf(str2, false);
                break;
            case "indicatorX":
                this.f30409vi = C7795t.m34321vf(str2, 50.0f);
                break;
            case "indicatorY":
                this.f30395jl = C7795t.m34321vf(str2, 90.0f);
                break;
            case "previousMargin":
                this.f30387bm = C7798y.m34335vf(this.f35222a, C7795t.m34321vf(str2, 0.0f));
                break;
            case "loop":
                this.f30391fk = C7795t.m34324vf(str2, true);
                break;
            case "delay":
                this.f30393gm = C7795t.m34321vf(str2, 2000.0f);
                break;
            case "speed":
                this.f30406ud = C7795t.m34321vf(str2, 500.0f);
                break;
            case "indicatorDirection":
                this.f30402rx = str2;
                break;
            case "allowTouchMove":
                this.f30410we = C7795t.m34324vf(str2, true);
                break;
            case "pageCount":
                this.f30388bt = C7795t.m34321vf(str2, 1.0f);
                break;
            case "pageMargin":
                this.f30408ut = C7798y.m34335vf(this.f35222a, C7795t.m34321vf(str2, 0.0f));
                break;
            case "indicatorSelectedColor":
                this.f30404tb = C7796vf.m34331vf(str2, this.f30404tb);
                break;
            case "autoplay":
                this.f30403st = C7795t.m34324vf(str2, true);
                break;
            case "dataList":
                this.f30384ac = C7789a.m34309vf(this.f35242dt, str2, null);
                break;
        }
    }

    /* JADX INFO: renamed from: au */
    private void m29931au() {
        List<AbstractViewOnTouchListenerC8137t<View>> list = ((C8138vf) this).f35347vf;
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t = ((C8138vf) this).f35347vf.get(0);
        if (this.f30384ac == null) {
            return;
        }
        for (int i = 0; i < this.f30384ac.length(); i++) {
            C9098lg c9098lg = new C9098lg(this.f35222a);
            m29935vf(c9098lg);
            c9098lg.m42669vf(this.f35324wh);
            try {
                JSONObject jSONObjectOptJSONObject = this.f30384ac.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    if (jSONObjectOptJSONObject.has("$chunk")) {
                        this.f35242dt.put("$item", jSONObjectOptJSONObject.optJSONArray("$chunk"));
                    } else {
                        this.f35242dt.put("$item", jSONObjectOptJSONObject);
                    }
                    ((Swiper) this.f35261i).m48284vf(c9098lg.m42661vf(abstractViewOnTouchListenerC8137t.m36737yz(), this.f35242dt, (JSONObject) null));
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: dd */
    private void m29932dd() {
        for (int i = 0; i < ((C8138vf) this).f35347vf.size(); i++) {
            AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t = ((C8138vf) this).f35347vf.get(i);
            if (abstractViewOnTouchListenerC8137t != null) {
                C9098lg c9098lg = new C9098lg(this.f35222a);
                m29935vf(c9098lg);
                c9098lg.m42669vf(this.f35324wh);
                ((Swiper) this.f35261i).m48284vf(c9098lg.m42661vf(abstractViewOnTouchListenerC8137t.m36737yz(), this.f35242dt, (JSONObject) null));
            }
        }
    }

    /* JADX INFO: renamed from: xp */
    private int m29938xp() {
        if (this.f30400mv == 1) {
            List<AbstractViewOnTouchListenerC8137t<View>> list = ((C8138vf) this).f35347vf;
            if (list != null) {
                return list.size();
            }
            return 0;
        }
        JSONArray jSONArray = this.f30384ac;
        if (jSONArray != null) {
            return jSONArray.length();
        }
        return 0;
    }

    @Override // com.byazt.p661sr.InterfaceC9999vf
    /* JADX INFO: renamed from: vf */
    public void mo29942vf(boolean z, int i, float f, int i2) {
        m29936vf(z, i, f);
    }

    @Override // com.byazt.p661sr.InterfaceC9999vf
    /* JADX INFO: renamed from: vf */
    public void mo29943vf(boolean z, int i, int i2, boolean z2, boolean z3) {
        if (this.f30398lw != i) {
            m29937w(i);
            m29933mj(i);
            this.f30398lw = i;
        }
    }

    @Override // com.byazt.p661sr.InterfaceC9999vf
    /* JADX INFO: renamed from: vf */
    public void mo29941vf(boolean z, int i) {
        if (i != 0) {
            if (i != 1) {
                return;
            }
            this.f30385ag = true;
        } else {
            if (!z) {
                this.f30401pb = true;
            }
            this.f30385ag = false;
        }
    }

    /* JADX INFO: renamed from: w */
    private void m29937w(int i) {
        if (this.f35332yb == null) {
            return;
        }
        if (this.f30398lw == 0 && i == m29938xp() - 1) {
            this.f35332yb.m54117vf("SwiperView://reloop", 1);
        }
        if (this.f30398lw == m29938xp() - 1 && i == 0) {
            this.f35332yb.m54117vf("SwiperView://reloop", 0);
        }
    }

    /* JADX INFO: renamed from: mj */
    private void m29933mj(int i) {
        C11087g c11087g = this.f35332yb;
        if (c11087g == null) {
            return;
        }
        c11087g.m54117vf("SwiperView://slide", Integer.valueOf(this.f30398lw), Integer.valueOf(i), Integer.valueOf(!this.f30385ag ? 1 : 0));
    }

    /* JADX INFO: renamed from: vf */
    private void m29936vf(boolean z, int i, float f) {
        if (this.f35332yb != null && !z && i == m29938xp() - 1 && f == 0.0f && this.f30401pb) {
            this.f35332yb.m54117vf("SwiperView://finish", new Object[0]);
            this.f30401pb = false;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m29935vf(C9098lg c9098lg) {
        if (this.f30386bh) {
            c9098lg.m42670vf(new InterfaceC9105w() { // from class: com.byazt.bm.a.1
                @Override // com.byazt.p537nb.InterfaceC9105w
                /* JADX INFO: renamed from: vf */
                public void mo29944vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, List<C11095w.vf> list) {
                    if ((TextUtils.equals(str, "tap") || TextUtils.equals(str, "slide") || TextUtils.equals(str, "touchStart") || TextUtils.equals(str, "touchEnd")) && C7245a.this.f35261i != null) {
                        ((Swiper) C7245a.this.f35261i).m48272i();
                    }
                }
            });
        }
    }
}
