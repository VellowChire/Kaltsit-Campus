package com.byazt.p413hl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.byazt.p269ax.AbstractC7055a;
import com.byazt.p283bm.C7247i;
import com.byazt.p283bm.InterfaceC7246dt;
import com.byazt.p283bm.InterfaceC7249vf;
import com.byazt.p311ct.C7424t;
import com.byazt.p357ew.C7716a;
import com.byazt.p369fl.C7789a;
import com.byazt.p369fl.C7790dt;
import com.byazt.p369fl.C7795t;
import com.byazt.p369fl.C7796vf;
import com.byazt.p369fl.C7798y;
import com.byazt.p373fp.C7864a;
import com.byazt.p373fp.C7866i;
import com.byazt.p373fp.C7867t;
import com.byazt.p373fp.C7869w;
import com.byazt.p373fp.InterfaceC7865dt;
import com.byazt.p400gw.C8081vf;
import com.byazt.p413hl.C8138vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p537nb.C9092g;
import com.byazt.p537nb.C9093h;
import com.byazt.p537nb.C9096ju;
import com.byazt.p537nb.C9101qa;
import com.byazt.p537nb.C9104vf;
import com.byazt.p537nb.EnumC9089cz;
import com.byazt.p537nb.InterfaceC9087c;
import com.byazt.p537nb.InterfaceC9088cp;
import com.byazt.p537nb.InterfaceC9091fo;
import com.byazt.p537nb.InterfaceC9094i;
import com.byazt.p537nb.InterfaceC9095jq;
import com.byazt.p537nb.InterfaceC9099mj;
import com.byazt.p537nb.InterfaceC9105w;
import com.byazt.p654sj.C9935dt;
import com.byazt.p654sj.C9938t;
import com.byazt.p654sj.C9939vf;
import com.byazt.p654sj.C9940w;
import com.byazt.p654sj.InterfaceC9937mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p769xj.C10734vf;
import com.byazt.p802yz.AbstractC11027a;
import com.byazt.p815zl.C11087g;
import com.byazt.p815zl.InterfaceC11088h;
import com.byazt.p815zl.InterfaceC11090ju;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.abilitykit.ability.pop.render.util.GestureAnimation;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.p1590io.encoding.Base64;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hl.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_NETWORK_TRY_COUNT, 15})
public abstract class AbstractViewOnTouchListenerC8137t<T extends View> implements View.OnTouchListener, InterfaceC7246dt, InterfaceC9095jq.a, InterfaceC9095jq.vf {

    /* JADX INFO: renamed from: a */
    public Context f35222a;

    /* JADX INFO: renamed from: ab */
    public String f35223ab;

    /* JADX INFO: renamed from: ac */
    @Deprecated
    public C7866i f35224ac;

    /* JADX INFO: renamed from: ag */
    public boolean f35225ag;

    /* JADX INFO: renamed from: au */
    public int f35226au;

    /* JADX INFO: renamed from: b */
    public boolean f35227b;

    /* JADX INFO: renamed from: bh */
    public boolean f35228bh;

    /* JADX INFO: renamed from: bm */
    public C9096ju f35229bm;

    /* JADX INFO: renamed from: bp */
    public float f35230bp;

    /* JADX INFO: renamed from: bt */
    @Deprecated
    public C7867t f35231bt;

    /* JADX INFO: renamed from: c */
    public float f35232c;

    /* JADX INFO: renamed from: ce */
    public Map<Integer, C9101qa> f35233ce;

    /* JADX INFO: renamed from: cm */
    public boolean f35234cm;

    /* JADX INFO: renamed from: cp */
    public boolean f35235cp;

    /* JADX INFO: renamed from: cz */
    public float f35236cz;

    /* JADX INFO: renamed from: d */
    public float f35237d;

    /* JADX INFO: renamed from: da */
    public float f35238da;

    /* JADX INFO: renamed from: dd */
    public String f35239dd;

    /* JADX INFO: renamed from: dg */
    public boolean f35240dg;

    /* JADX INFO: renamed from: dh */
    public float f35241dh;

    /* JADX INFO: renamed from: dt */
    public JSONObject f35242dt;

    /* JADX INFO: renamed from: e */
    public boolean f35243e;

    /* JADX INFO: renamed from: ef */
    public boolean f35244ef;

    /* JADX INFO: renamed from: em */
    public float f35245em;

    /* JADX INFO: renamed from: f */
    public float f35246f;

    /* JADX INFO: renamed from: fc */
    public InterfaceC9087c f35247fc;

    /* JADX INFO: renamed from: fj */
    public boolean f35248fj;

    /* JADX INFO: renamed from: fk */
    public boolean f35249fk;

    /* JADX INFO: renamed from: fo */
    public boolean f35250fo;

    /* JADX INFO: renamed from: fy */
    public boolean f35251fy;

    /* JADX INFO: renamed from: g */
    public C9093h f35252g;

    /* JADX INFO: renamed from: gm */
    public boolean f35253gm;

    /* JADX INFO: renamed from: gn */
    public float f35254gn;

    /* JADX INFO: renamed from: gq */
    public float f35255gq;

    /* JADX INFO: renamed from: gt */
    public float f35256gt;

    /* JADX INFO: renamed from: gz */
    public long f35257gz;

    /* JADX INFO: renamed from: h */
    public float f35258h;

    /* JADX INFO: renamed from: hu */
    public JSONObject f35259hu;

    /* JADX INFO: renamed from: hz */
    public float f35260hz;

    /* JADX INFO: renamed from: i */
    public T f35261i;

    /* JADX INFO: renamed from: if */
    public boolean f35262if;

    /* JADX INFO: renamed from: il */
    public String f35263il;

    /* JADX INFO: renamed from: jl */
    public C8081vf f35264jl;

    /* JADX INFO: renamed from: jq */
    public float f35265jq;

    /* JADX INFO: renamed from: jr */
    public boolean f35266jr;

    /* JADX INFO: renamed from: ju */
    public float f35267ju;

    /* JADX INFO: renamed from: jw */
    public boolean f35268jw;

    /* JADX INFO: renamed from: k */
    public boolean f35269k;

    /* JADX INFO: renamed from: kd */
    public C7424t f35270kd;

    /* JADX INFO: renamed from: kn */
    public float f35271kn;

    /* JADX INFO: renamed from: l */
    public String f35272l;

    /* JADX INFO: renamed from: lg */
    public float f35273lg;

    /* JADX INFO: renamed from: ln */
    public C10734vf f35274ln;

    /* JADX INFO: renamed from: ls */
    public ViewGroup.LayoutParams f35275ls;

    /* JADX INFO: renamed from: lw */
    public boolean f35276lw;

    /* JADX INFO: renamed from: lz */
    public boolean f35277lz;

    /* JADX INFO: renamed from: m */
    public boolean f35278m;

    /* JADX INFO: renamed from: mg */
    public float f35279mg;

    /* JADX INFO: renamed from: mj */
    public C8138vf<ViewGroup> f35280mj;

    /* JADX INFO: renamed from: mp */
    public ImageView.ScaleType f35281mp;

    /* JADX INFO: renamed from: mq */
    public float f35282mq;

    /* JADX INFO: renamed from: mv */
    public boolean f35283mv;

    /* JADX INFO: renamed from: my */
    public float f35284my;

    /* JADX INFO: renamed from: n */
    public boolean f35285n;

    /* JADX INFO: renamed from: o */
    public boolean f35286o;

    /* JADX INFO: renamed from: oi */
    public float f35287oi;

    /* JADX INFO: renamed from: or */
    public float f35288or;

    /* JADX INFO: renamed from: ot */
    public float f35289ot;

    /* JADX INFO: renamed from: ox */
    public InterfaceC9091fo f35290ox;

    /* JADX INFO: renamed from: p */
    public boolean f35291p;

    /* JADX INFO: renamed from: pb */
    public boolean f35292pb;

    /* JADX INFO: renamed from: po */
    public int f35293po;

    /* JADX INFO: renamed from: pw */
    public boolean f35294pw;

    /* JADX INFO: renamed from: q */
    public boolean f35295q;

    /* JADX INFO: renamed from: qa */
    public float f35296qa;

    /* JADX INFO: renamed from: qq */
    public boolean f35297qq;

    /* JADX INFO: renamed from: qr */
    public InterfaceC11088h f35298qr;

    /* JADX INFO: renamed from: r */
    public boolean f35299r;

    /* JADX INFO: renamed from: rp */
    public float f35300rp;

    /* JADX INFO: renamed from: rx */
    @Deprecated
    public C7864a f35301rx;

    /* JADX INFO: renamed from: s */
    public boolean f35302s;

    /* JADX INFO: renamed from: sh */
    public float f35303sh;

    /* JADX INFO: renamed from: st */
    public boolean f35304st;

    /* JADX INFO: renamed from: sx */
    public boolean f35305sx;

    /* JADX INFO: renamed from: t */
    public JSONObject f35306t;

    /* JADX INFO: renamed from: ta */
    public boolean f35307ta;

    /* JADX INFO: renamed from: tb */
    @Deprecated
    public C7869w f35308tb;

    /* JADX INFO: renamed from: tc */
    public float f35309tc;

    /* JADX INFO: renamed from: td */
    public float f35310td;

    /* JADX INFO: renamed from: tn */
    public float f35311tn;

    /* JADX INFO: renamed from: to */
    public GradientDrawable f35312to;

    /* JADX INFO: renamed from: u */
    public float f35313u;

    /* JADX INFO: renamed from: ud */
    public boolean f35314ud;

    /* JADX INFO: renamed from: uh */
    public C7796vf.vf f35315uh;

    /* JADX INFO: renamed from: uj */
    public C9104vf f35316uj;

    /* JADX INFO: renamed from: ut */
    @Deprecated
    public InterfaceC7865dt.vf f35317ut;

    /* JADX INFO: renamed from: v */
    public boolean f35318v;

    /* JADX INFO: renamed from: vc */
    public float f35319vc;

    /* JADX INFO: renamed from: vf */
    public boolean f35320vf;

    /* JADX INFO: renamed from: vi */
    public String f35321vi;

    /* JADX INFO: renamed from: w */
    public C8138vf<ViewGroup> f35322w;

    /* JADX INFO: renamed from: we */
    public InterfaceC9088cp f35323we;

    /* JADX INFO: renamed from: wh */
    public InterfaceC9095jq f35324wh;

    /* JADX INFO: renamed from: wm */
    public boolean f35325wm;

    /* JADX INFO: renamed from: ww */
    public float f35326ww;

    /* JADX INFO: renamed from: x */
    public C9939vf f35327x;

    /* JADX INFO: renamed from: xj */
    public boolean f35328xj;

    /* JADX INFO: renamed from: xp */
    public int f35329xp;

    /* JADX INFO: renamed from: xz */
    public InterfaceC9099mj f35330xz;

    /* JADX INFO: renamed from: y */
    public C9092g.vf f35331y;

    /* JADX INFO: renamed from: yb */
    public C11087g f35332yb;

    /* JADX INFO: renamed from: yf */
    public C9940w f35333yf;

    /* JADX INFO: renamed from: yq */
    public float f35334yq;

    /* JADX INFO: renamed from: yw */
    public boolean f35335yw;

    /* JADX INFO: renamed from: yz */
    public float f35336yz;

    /* JADX INFO: renamed from: z */
    public String f35337z;

    /* JADX INFO: renamed from: zn */
    public InterfaceC11090ju f35338zn;

    /* JADX INFO: renamed from: f */
    public void mo27547f() {
    }

    /* JADX INFO: renamed from: m */
    public void mo27548m() {
    }

    /* JADX INFO: renamed from: vf */
    public T mo29260vf() {
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void mo29953vf(String str, Map<String, Object> map) {
    }

    public AbstractViewOnTouchListenerC8137t(Context context) {
        this(context, null);
    }

    public AbstractViewOnTouchListenerC8137t(Context context, C8138vf<ViewGroup> c8138vf) {
        this.f35267ju = -2.0f;
        this.f35258h = -2.0f;
        this.f35239dd = AtomString.ATOM_EXT_solid;
        this.f35329xp = 0;
        this.f35240dg = true;
        this.f35237d = 0.0f;
        this.f35288or = 0.0f;
        this.f35241dh = 0.0f;
        this.f35271kn = 1.0f;
        this.f35260hz = 1.0f;
        this.f35256gt = 1.0f;
        this.f35255gq = 0.0f;
        this.f35284my = 0.0f;
        this.f35282mq = 0.0f;
        this.f35319vc = 0.0f;
        this.f35238da = 1.0f;
        this.f35244ef = true;
        this.f35318v = true;
        this.f35295q = false;
        this.f35335yw = false;
        this.f35297qq = false;
        this.f35307ta = false;
        this.f35300rp = 12.0f;
        this.f35222a = context;
        this.f35322w = c8138vf;
        this.f35233ce = new HashMap();
        this.f35312to = new GradientDrawable();
        this.f35261i = (T) mo29260vf();
    }

    /* JADX INFO: renamed from: g */
    public T m36677g() {
        return this.f35261i;
    }

    /* JADX INFO: renamed from: a */
    public void m36662a(JSONObject jSONObject) {
        this.f35242dt = jSONObject;
        m36738z();
    }

    /* JADX INFO: renamed from: vf */
    public void mo29969vf(JSONObject jSONObject) {
        this.f35242dt = jSONObject;
        m36738z();
        JSONObject jSONObject2 = this.f35306t;
        if (jSONObject2 == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject2.keys();
        C8138vf<ViewGroup> c8138vf = this.f35322w;
        C8138vf.vf vfVarMo36741y = c8138vf instanceof C8138vf ? c8138vf.mo36741y() : null;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strM33684vf = C7716a.m33684vf(this.f35306t.optString(next), jSONObject);
            mo27549vf(next, strM33684vf);
            if (vfVarMo36741y != null) {
                vfVarMo36741y.mo36743vf(this.f35222a, next, strM33684vf);
            }
        }
        if (vfVarMo36741y != null) {
            mo36714vf(vfVarMo36741y.mo36742vf());
        }
        if (this.f35259hu == null || this.f35242dt == null) {
            return;
        }
        try {
            if (m36690mg()) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("i18n", this.f35259hu);
                this.f35242dt.put("xNode", jSONObject3);
                return;
            }
            this.f35242dt.put("i18n", this.f35259hu);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: fo */
    public JSONObject m36676fo() {
        return this.f35242dt;
    }

    /* JADX INFO: renamed from: z */
    public void m36738z() {
        boolean zOptBoolean = this.f35242dt.optBoolean("gesture_through_enable", false);
        C9092g.vf vfVar = this.f35331y;
        this.f35297qq = zOptBoolean && (vfVar == null || vfVar.m42635t());
        this.f35307ta = this.f35242dt.optBoolean("is_adapt_two_finger", false);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        m36699pw();
        mo36688l();
        m36660a(this.f35329xp);
        m36651mj();
        m36656y();
        C11087g c11087g = this.f35332yb;
        if (c11087g != null) {
            c11087g.m54104a();
            this.f35332yb.m54109t();
            this.f35332yb.m54105dt();
        }
        this.f35261i.setOnTouchListener(this);
        m36646dd();
        ViewGroup viewGroup = (ViewGroup) this.f35261i.getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(!this.f35244ef);
        }
        C9939vf c9939vf = this.f35327x;
        if (c9939vf != null) {
            c9939vf.m47961dt();
        }
        C9940w c9940w = this.f35333yf;
        if (c9940w != null) {
            c9940w.m47973vf();
        }
        C11087g c11087g2 = this.f35332yb;
        if (c11087g2 != null) {
            c11087g2.m54106i();
            this.f35332yb.m54120w();
        }
        if (this.f35324wh != null && m36731vf(22)) {
            this.f35324wh.mo27537vf(this.f35233ce.get(22), this, this);
        }
        C7424t c7424t = this.f35270kd;
        if (c7424t == null || !c7424t.m31314vf()) {
            return;
        }
        this.f35270kd.m31312vf(this.f35261i);
    }

    /* JADX INFO: renamed from: l */
    public void mo36688l() {
        this.f35261i.setPadding((int) (this.f35299r ? this.f35310td : this.f35326ww), (int) (this.f35328xj ? this.f35279mg : this.f35326ww), (int) (this.f35302s ? this.f35336yz : this.f35326ww), (int) (this.f35248fj ? this.f35254gn : this.f35326ww));
    }

    /* JADX INFO: renamed from: mj */
    private void m36651mj() {
        if (this.f35320vf) {
            this.f35261i.setTranslationX(this.f35288or);
        }
        if (this.f35277lz) {
            this.f35261i.setTranslationY(this.f35241dh);
        }
        if (this.f35249fk) {
            this.f35261i.setScaleX(this.f35260hz);
        }
        if (this.f35304st) {
            this.f35261i.setScaleY(this.f35256gt);
        }
        if (this.f35314ud) {
            this.f35261i.setRotation(this.f35255gq);
        }
        if (this.f35325wm) {
            this.f35261i.setRotationX(this.f35284my);
        }
        if (this.f35253gm) {
            this.f35261i.setRotationY(-this.f35282mq);
        }
        if (this.f35251fy) {
            this.f35261i.setAlpha(this.f35238da);
        }
        float f = this.f35319vc;
        if (f != 0.0f) {
            this.f35261i.setRotation(f);
        }
        if (this.f35314ud || this.f35325wm || this.f35253gm) {
            this.f35261i.setCameraDistance(10000.0f);
        }
    }

    /* JADX INFO: renamed from: ju */
    public float m36686ju() {
        return this.f35288or;
    }

    /* JADX INFO: renamed from: h */
    public float m36680h() {
        return this.f35241dh;
    }

    /* JADX INFO: renamed from: lg */
    public float m36689lg() {
        return this.f35260hz;
    }

    /* JADX INFO: renamed from: qa */
    public float m36700qa() {
        return this.f35256gt;
    }

    /* JADX INFO: renamed from: cz */
    public float m36669cz() {
        return this.f35284my;
    }

    /* JADX INFO: renamed from: jq */
    public float m36684jq() {
        return this.f35282mq;
    }

    /* JADX INFO: renamed from: tn */
    public float m36709tn() {
        return this.f35319vc;
    }

    /* JADX INFO: renamed from: c */
    public float m36667c() {
        return this.f35238da;
    }

    /* JADX INFO: renamed from: ot */
    public float m36696ot() {
        return this.f35230bp;
    }

    @Deprecated
    /* JADX INFO: renamed from: y */
    private void m36656y() {
        InterfaceC7865dt interfaceC7865dtM29960dt;
        this.f35261i.setVisibility(this.f35329xp);
        float f = this.f35319vc;
        if (f != 0.0f) {
            this.f35261i.setRotation(f);
        }
        C9092g.vf vfVar = this.f35331y;
        if (vfVar != null && TextUtils.isEmpty(vfVar.m42629a())) {
            this.f35261i.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.hl.t.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t = AbstractViewOnTouchListenerC8137t.this;
                    if (abstractViewOnTouchListenerC8137t.f35290ox == null || !abstractViewOnTouchListenerC8137t.f35318v) {
                        return;
                    }
                    AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t2 = AbstractViewOnTouchListenerC8137t.this;
                    abstractViewOnTouchListenerC8137t2.f35290ox.mo42607vf(abstractViewOnTouchListenerC8137t2);
                }
            });
        } else if (m36731vf(1) && !this.f35283mv) {
            this.f35261i.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.hl.t.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t = AbstractViewOnTouchListenerC8137t.this;
                    if (abstractViewOnTouchListenerC8137t.f35324wh == null || !abstractViewOnTouchListenerC8137t.f35318v) {
                        return;
                    }
                    AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t2 = AbstractViewOnTouchListenerC8137t.this;
                    InterfaceC9095jq interfaceC9095jq = abstractViewOnTouchListenerC8137t2.f35324wh;
                    C9101qa c9101qa = abstractViewOnTouchListenerC8137t2.f35233ce.get(1);
                    AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t3 = AbstractViewOnTouchListenerC8137t.this;
                    interfaceC9095jq.mo27537vf(c9101qa, abstractViewOnTouchListenerC8137t3, abstractViewOnTouchListenerC8137t3);
                }
            });
        }
        if (this.f35324wh != null && m36731vf(4)) {
            if (m36731vf(1)) {
                this.f35268jw = true;
                this.f35224ac = new C7866i(this.f35222a, this.f35233ce.get(4), this.f35233ce.get(1), this.f35268jw, m36685jr(), this.f35307ta);
            } else {
                this.f35224ac = new C7866i(this.f35222a, this.f35233ce.get(4), this.f35268jw, m36685jr(), this.f35307ta);
            }
        }
        if (this.f35324wh != null && m36731vf(1) && this.f35283mv) {
            this.f35231bt = new C7867t(this.f35222a, this.f35233ce.get(1));
        }
        m36645au();
        if (this.f35324wh != null && m36731vf(3) && (interfaceC7865dtM29960dt = C7247i.m29957vf().m29960dt()) != null) {
            InterfaceC7865dt.vf vfVar2 = this.f35317ut;
            if (vfVar2 != null) {
                vfVar2.mo34675a();
            }
            InterfaceC7865dt.vf vfVarMo34673vf = interfaceC7865dtM29960dt.mo34673vf(this.f35222a, this);
            this.f35317ut = vfVarMo34673vf;
            vfVarMo34673vf.mo34677vf(this.f35300rp);
            this.f35317ut.mo34676vf();
            this.f35317ut.mo34678vf(new InterfaceC7865dt.a() { // from class: com.byazt.hl.t.3
                @Override // com.byazt.p373fp.InterfaceC7865dt.a
                /* JADX INFO: renamed from: vf */
                public void mo34674vf(int i) {
                    AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t;
                    InterfaceC9095jq interfaceC9095jq;
                    AbstractViewOnTouchListenerC8137t.this.f35317ut.mo34675a();
                    if (AbstractViewOnTouchListenerC8137t.this.f35261i.isShown() && (interfaceC9095jq = (abstractViewOnTouchListenerC8137t = AbstractViewOnTouchListenerC8137t.this).f35324wh) != null && i == 1) {
                        C9101qa c9101qa = abstractViewOnTouchListenerC8137t.f35233ce.get(3);
                        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t2 = AbstractViewOnTouchListenerC8137t.this;
                        interfaceC9095jq.mo27537vf(c9101qa, abstractViewOnTouchListenerC8137t2, abstractViewOnTouchListenerC8137t2);
                    }
                }
            });
        }
        if (this.f35324wh != null && m36731vf(9)) {
            C7869w c7869w = new C7869w(this.f35222a, this.f35233ce.get(9), this);
            this.f35308tb = c7869w;
            c7869w.m34699vf(this.f35324wh);
        }
        if (m36731vf(10)) {
            C7864a c7864a = new C7864a(this.f35222a, this.f35233ce.get(10), this);
            this.f35301rx = c7864a;
            c7864a.m34672vf(this.f35324wh);
        }
    }

    /* JADX INFO: renamed from: au */
    private void m36645au() {
        C9101qa c9101qa;
        if (this.f35324wh == null || !m36731vf(18) || (c9101qa = this.f35233ce.get(18)) == null) {
            return;
        }
        JSONObject jSONObjectM42687t = c9101qa.m42687t();
        if (jSONObjectM42687t != null) {
            try {
                jSONObjectM42687t.put(MUSConstants.ROTATE_Z, C7716a.m33684vf(jSONObjectM42687t.optString(MUSConstants.ROTATE_Z), this.f35242dt));
            } catch (JSONException unused) {
            }
        }
        this.f35324wh.mo27537vf(c9101qa, this, this);
    }

    /* JADX INFO: renamed from: dd */
    private void m36646dd() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f35337z);
        this.f35261i.setContentDescription(sb);
    }

    /* JADX INFO: renamed from: vf */
    public void m36718vf(InterfaceC9088cp interfaceC9088cp) {
        this.f35323we = interfaceC9088cp;
    }

    /* JADX INFO: renamed from: i */
    public void mo29948i() {
        C9104vf c9104vf = this.f35316uj;
        if (c9104vf != null) {
            C9096ju c9096ju = new C9096ju(this.f35261i, c9104vf);
            this.f35229bm = c9096ju;
            c9096ju.m42650vf();
        }
        C9939vf c9939vf = this.f35327x;
        if (c9939vf != null) {
            c9939vf.m47964vf();
        }
        C9940w c9940w = this.f35333yf;
        if (c9940w != null) {
            c9940w.m47969a();
        }
        InterfaceC9088cp interfaceC9088cp = this.f35323we;
        if (interfaceC9088cp != null) {
            interfaceC9088cp.mo34478dt();
        }
        C11087g c11087g = this.f35332yb;
        if (c11087g != null) {
            c11087g.m54107mj();
        }
        if (this.f35301rx != null && m36731vf(10)) {
            this.f35301rx.m34671vf();
        }
        if (this.f35308tb != null && m36731vf(9)) {
            this.f35308tb.m34698vf();
        }
        C7866i c7866i = this.f35224ac;
        if (c7866i != null) {
            c7866i.m34687vf();
        }
        C8081vf c8081vf = this.f35264jl;
        if (c8081vf != null) {
            c8081vf.m36255t();
        }
        C7424t c7424t = this.f35270kd;
        if (c7424t != null) {
            c7424t.m31311t();
        }
        this.f35257gz = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: w */
    public void mo29956w() {
        C9096ju c9096ju = this.f35229bm;
        if (c9096ju != null) {
            c9096ju.m42649a();
        }
        C9939vf c9939vf = this.f35327x;
        if (c9939vf != null) {
            c9939vf.m47963t();
        }
        C9940w c9940w = this.f35333yf;
        if (c9940w != null) {
            c9940w.m47971t();
        }
        InterfaceC9088cp interfaceC9088cp = this.f35323we;
        if (interfaceC9088cp != null) {
            interfaceC9088cp.mo34482i();
        }
        InterfaceC7865dt.vf vfVar = this.f35317ut;
        if (vfVar != null) {
            vfVar.mo34675a();
        }
        C8081vf c8081vf = this.f35264jl;
        if (c8081vf != null) {
            c8081vf.m36254dt();
        }
        C7424t c7424t = this.f35270kd;
        if (c7424t != null) {
            c7424t.m31310dt();
        }
    }

    @Override // com.byazt.p283bm.InterfaceC7246dt
    /* JADX INFO: renamed from: vf */
    public void mo29954vf(boolean z) {
        InterfaceC9088cp interfaceC9088cp = this.f35323we;
        if (interfaceC9088cp != null) {
            interfaceC9088cp.mo34495vf(z);
        }
        C11087g c11087g = this.f35332yb;
        if (c11087g != null) {
            c11087g.m54118vf(z);
        }
    }

    /* JADX INFO: renamed from: cp */
    public InterfaceC9095jq m36668cp() {
        return this.f35324wh;
    }

    /* JADX INFO: renamed from: p */
    public long m36697p() {
        return this.f35257gz;
    }

    /* JADX INFO: renamed from: a */
    public void m36663a(boolean z) {
        this.f35283mv = z;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m36731vf(int i) {
        Map<Integer, C9101qa> map = this.f35233ce;
        return map != null && map.containsKey(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: a */
    public void m36660a(int i) {
        ViewParent viewParent = (ViewGroup) this.f35261i.getParent();
        if (viewParent instanceof InterfaceC8136a) {
            ((InterfaceC8136a) viewParent).mo36642t(this.f35261i, i);
        } else {
            this.f35261i.setVisibility(i);
        }
        C11087g c11087g = this.f35332yb;
        if (c11087g != null) {
            c11087g.m54111vf(i);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m36717vf(InterfaceC9087c interfaceC9087c) {
        this.f35247fc = interfaceC9087c;
    }

    /* JADX INFO: renamed from: vf */
    public void m36722vf(InterfaceC9095jq interfaceC9095jq) {
        this.f35324wh = interfaceC9095jq;
    }

    /* JADX INFO: renamed from: t */
    public void m36706t(JSONObject jSONObject) {
        this.f35306t = jSONObject;
    }

    /* JADX INFO: renamed from: e */
    public JSONObject m36672e() {
        return this.f35306t;
    }

    /* JADX INFO: renamed from: pw */
    public void m36699pw() {
        BitmapDrawable bitmapDrawable;
        Bitmap bitmapM34338vf;
        if (TextUtils.isEmpty(this.f35223ab)) {
            if (this.f35305sx) {
                m36715vf(this.f35315uh);
                return;
            } else {
                this.f35312to.setColor(this.f35293po);
                m36705t(this.f35293po);
                return;
            }
        }
        if (this.f35223ab.startsWith("local://")) {
            String strReplace = this.f35223ab.replace("local://", "");
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inPreferredConfig = this.f35278m ? Bitmap.Config.ARGB_4444 : Bitmap.Config.RGB_565;
                options.inPurgeable = true;
                options.inInputShareable = true;
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(this.f35222a.getResources().openRawResource(C7790dt.m34313a(this.f35222a, strReplace)), null, options);
                if (this.f35278m && (bitmapM34338vf = C7798y.m34338vf(this.f35222a, bitmapDecodeStream, (int) this.f35246f)) != null) {
                    bitmapDrawable = new BitmapDrawable(this.f35222a.getResources(), bitmapM34338vf);
                    mo36713vf(bitmapDrawable);
                    return;
                } else {
                    BitmapDrawable bitmapDrawable2 = new BitmapDrawable(this.f35222a.getResources(), bitmapDecodeStream);
                    bitmapDrawable = bitmapDrawable2;
                    mo36713vf(bitmapDrawable);
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        mo36733ww();
    }

    /* JADX INFO: renamed from: ww */
    public void mo36733ww() {
        InterfaceC9099mj interfaceC9099mj = this.f35330xz;
        if (interfaceC9099mj != null) {
            interfaceC9099mj.mo42678vf();
        }
        C7247i.m29957vf().m29959a().mo29972vf(this.f35252g, this.f35223ab, new InterfaceC7249vf.vf() { // from class: com.byazt.hl.t.4
            @Override // com.byazt.p283bm.InterfaceC7249vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo27550vf(final Bitmap bitmap) {
                if (bitmap == null) {
                    AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t = AbstractViewOnTouchListenerC8137t.this;
                    InterfaceC9099mj interfaceC9099mj2 = abstractViewOnTouchListenerC8137t.f35330xz;
                    if (interfaceC9099mj2 != null) {
                        interfaceC9099mj2.mo42677a(abstractViewOnTouchListenerC8137t, abstractViewOnTouchListenerC8137t.f35223ab);
                        return;
                    }
                    return;
                }
                AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t2 = AbstractViewOnTouchListenerC8137t.this;
                InterfaceC9099mj interfaceC9099mj3 = abstractViewOnTouchListenerC8137t2.f35330xz;
                if (interfaceC9099mj3 != null) {
                    interfaceC9099mj3.mo42679vf(abstractViewOnTouchListenerC8137t2, abstractViewOnTouchListenerC8137t2.f35223ab);
                }
                AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t3 = AbstractViewOnTouchListenerC8137t.this;
                if (abstractViewOnTouchListenerC8137t3.f35278m) {
                    final Bitmap bitmapM34338vf = C7798y.m34338vf(abstractViewOnTouchListenerC8137t3.f35222a, bitmap, (int) abstractViewOnTouchListenerC8137t3.f35246f);
                    if (bitmapM34338vf != null) {
                        C7798y.m34340vf(new Runnable() { // from class: com.byazt.hl.t.4.1
                            @Override // java.lang.Runnable
                            public void run() {
                                AbstractViewOnTouchListenerC8137t.this.mo36713vf(new BitmapDrawable(bitmapM34338vf));
                            }
                        });
                        return;
                    }
                    return;
                }
                C7798y.m34340vf(new Runnable() { // from class: com.byazt.hl.t.4.2
                    @Override // java.lang.Runnable
                    public void run() {
                        AbstractViewOnTouchListenerC8137t.this.mo36713vf(new BitmapDrawable(bitmap));
                    }
                });
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m36715vf(C7796vf.vf vfVar) {
        if (vfVar == null) {
            return;
        }
        this.f35312to.setShape(0);
        this.f35312to.setOrientation(vfVar.f33278vf);
        if (Build.VERSION.SDK_INT >= 29) {
            this.f35312to.setColors(vfVar.f33276a, vfVar.f33277t);
        } else {
            this.f35312to.setColors(vfVar.f33276a);
        }
        m36650ls();
        m36647dg();
        m36655xp();
    }

    /* JADX INFO: renamed from: t */
    public void m36705t(int i) {
        this.f35312to.setShape(0);
        this.f35312to.setColor(i);
        m36650ls();
        m36647dg();
        m36655xp();
    }

    /* JADX INFO: renamed from: xp */
    private void m36655xp() {
        C8081vf c8081vf = this.f35264jl;
        if (c8081vf != null && c8081vf.m36253a()) {
            this.f35264jl.m36256vf(this.f35261i, this.f35312to, this.f35313u, m36654x());
        } else {
            this.f35261i.setBackground(this.f35312to);
        }
    }

    /* JADX INFO: renamed from: tc */
    private C8081vf m36653tc() {
        if (this.f35264jl == null) {
            this.f35264jl = new C8081vf();
        }
        return this.f35264jl;
    }

    /* JADX INFO: renamed from: dg */
    private void m36647dg() {
        C8081vf c8081vf = this.f35264jl;
        if (c8081vf == null || !c8081vf.m36259vf()) {
            if (TextUtils.equals("dashed", this.f35239dd)) {
                GradientDrawable gradientDrawable = this.f35312to;
                float f = this.f35313u;
                gradientDrawable.setStroke((int) f, this.f35226au, 3.0f * f, f);
            } else {
                if (TextUtils.equals("dotted", this.f35239dd)) {
                    GradientDrawable gradientDrawable2 = this.f35312to;
                    float f2 = this.f35313u;
                    gradientDrawable2.setStroke((int) f2, this.f35226au, f2 / 2.0f, f2);
                    return;
                }
                this.f35312to.setStroke((int) this.f35313u, this.f35226au);
            }
        }
    }

    /* JADX INFO: renamed from: ls */
    private void m36650ls() {
        this.f35312to.setCornerRadii(m36654x());
    }

    /* JADX INFO: renamed from: x */
    private float[] m36654x() {
        float f = this.f35262if ? this.f35287oi : this.f35230bp;
        float f2 = this.f35266jr ? this.f35334yq : this.f35230bp;
        float f3 = this.f35227b ? this.f35303sh : this.f35230bp;
        float f4 = this.f35286o ? this.f35245em : this.f35230bp;
        return new float[]{f, f, f2, f2, f4, f4, f3, f3};
    }

    /* JADX INFO: renamed from: vf */
    public void mo36713vf(Drawable drawable) {
        this.f35261i.setBackground(drawable);
    }

    /* JADX INFO: renamed from: vf */
    public void mo36714vf(ViewGroup.LayoutParams layoutParams) {
        T t = this.f35261i;
        if (t != null) {
            t.setLayoutParams(layoutParams);
        }
        this.f35275ls = layoutParams;
    }

    /* JADX INFO: renamed from: td */
    public ViewGroup.LayoutParams m36708td() {
        return this.f35275ls;
    }

    /* JADX INFO: renamed from: vf */
    public void m36730vf(boolean z, boolean z2) {
        if (this.f35261i != null) {
            mo36714vf(this.f35275ls);
            if (z) {
                m36671dt((int) this.f35267ju);
            }
            if (z2) {
                m36682i((int) this.f35258h);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m36720vf(C9092g.vf vfVar) {
        this.f35331y = vfVar;
    }

    /* JADX INFO: renamed from: yz */
    public C9092g.vf m36737yz() {
        return this.f35331y;
    }

    /* JADX INFO: renamed from: dt */
    public AbstractViewOnTouchListenerC8137t<T> m36670dt(String str) {
        return mo36711vf(str);
    }

    /* JADX INFO: renamed from: vf */
    public AbstractViewOnTouchListenerC8137t<T> mo36711vf(String str) {
        if (TextUtils.isEmpty(this.f35337z) || !TextUtils.equals(this.f35337z, str)) {
            return null;
        }
        return this;
    }

    /* JADX INFO: renamed from: i */
    public AbstractViewOnTouchListenerC8137t<T> m36681i(String str) {
        return mo36659a(str);
    }

    /* JADX INFO: renamed from: a */
    public AbstractViewOnTouchListenerC8137t<T> mo36659a(String str) {
        if (TextUtils.isEmpty(this.f35272l) || !TextUtils.equals(this.f35272l, str)) {
            return null;
        }
        return this;
    }

    /* JADX INFO: renamed from: w */
    public AbstractViewOnTouchListenerC8137t<T> m36732w(String str) {
        return mo36704t(str);
    }

    /* JADX INFO: renamed from: t */
    public AbstractViewOnTouchListenerC8137t<T> mo36704t(String str) {
        if (m36675fo(str) != null) {
            return this;
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public void m36707t(boolean z) {
        this.f35250fo = z;
    }

    /* JADX INFO: renamed from: mg */
    public boolean m36690mg() {
        return this.f35250fo;
    }

    /* JADX INFO: renamed from: gn */
    public C8138vf m36679gn() {
        return this.f35322w;
    }

    /* JADX INFO: renamed from: vf */
    public void m36716vf(C8138vf c8138vf) {
        this.f35322w = c8138vf;
    }

    /* JADX INFO: renamed from: mj */
    public void m36691mj(String str) {
        this.f35337z = str;
    }

    /* JADX INFO: renamed from: n */
    public String m36693n() {
        return this.f35337z;
    }

    /* JADX INFO: renamed from: y */
    public void m36735y(String str) {
        this.f35272l = str;
    }

    /* JADX INFO: renamed from: r */
    public String m36701r() {
        return this.f35272l;
    }

    /* JADX INFO: renamed from: s */
    public int m36702s() {
        return (int) this.f35267ju;
    }

    /* JADX INFO: renamed from: xj */
    public int m36734xj() {
        return (int) this.f35258h;
    }

    /* JADX INFO: renamed from: fj */
    public C9093h m36674fj() {
        return this.f35252g;
    }

    /* JADX INFO: renamed from: vf */
    public void m36721vf(C9093h c9093h) {
        this.f35252g = c9093h;
    }

    /* JADX INFO: renamed from: po */
    public boolean m36698po() {
        return this.f35240dg;
    }

    /* JADX INFO: renamed from: vf */
    public void m36719vf(InterfaceC9091fo interfaceC9091fo) {
        this.f35290ox = interfaceC9091fo;
    }

    /* JADX INFO: renamed from: ab */
    public int m36664ab() {
        return this.f35293po;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case -1964681502:
                if (str.equals("clickable")) {
                    b = 0;
                }
                break;
            case -1901681170:
                if (str.equals("onRenderSuccess")) {
                    b = 1;
                }
                break;
            case -1721943862:
                if (str.equals(MUSConstants.TRANSLATE_X)) {
                    b = 2;
                }
                break;
            case -1721943861:
                if (str.equals(MUSConstants.TRANSLATE_Y)) {
                    b = 3;
                }
                break;
            case -1501175880:
                if (str.equals("paddingLeft")) {
                    b = 4;
                }
                break;
            case -1375815020:
                if (str.equals(AtomString.ATOM_EXT_minWidth)) {
                    b = 5;
                }
                break;
            case -1351184668:
                if (str.equals("onDelay")) {
                    b = 6;
                }
                break;
            case -1337252761:
                if (str.equals("onShake")) {
                    b = 7;
                }
                break;
            case -1337126126:
                if (str.equals("onSlide")) {
                    b = 8;
                }
                break;
            case -1336288090:
                if (str.equals("onTimer")) {
                    b = 9;
                }
                break;
            case -1335874424:
                if (str.equals("onTwist")) {
                    b = 10;
                }
                break;
            case -1332194002:
                if (str.equals(AtomString.ATOM_EXT_background)) {
                    b = 11;
                }
                break;
            case -1291329255:
                if (str.equals("events")) {
                    b = 12;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    b = 13;
                }
                break;
            case -1228066334:
                if (str.equals("borderTopLeftRadius")) {
                    b = 14;
                }
                break;
            case -1221029593:
                if (str.equals("height")) {
                    b = 15;
                }
                break;
            case -1081309778:
                if (str.equals(AtomString.ATOM_EXT_margin)) {
                    b = 16;
                }
                break;
            case -1044792121:
                if (str.equals("marginTop")) {
                    b = 17;
                }
                break;
            case -1013407967:
                if (str.equals("onDown")) {
                    b = 18;
                }
                break;
            case -933876756:
                if (str.equals("backgroundDrawable")) {
                    b = 19;
                }
                break;
            case -925180581:
                if (str.equals(MUSConstants.ROTATE)) {
                    b = 20;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    b = 21;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    b = 22;
                }
                break;
            case -882862153:
                if (str.equals("particleEffect")) {
                    b = 23;
                }
                break;
            case -806339567:
                if (str.equals("padding")) {
                    b = 24;
                }
                break;
            case -681357156:
                if (str.equals("triggerFunc")) {
                    b = 25;
                }
                break;
            case -389160068:
                if (str.equals("borderGradient")) {
                    b = 26;
                }
                break;
            case -289173127:
                if (str.equals("marginBottom")) {
                    b = 27;
                }
                break;
            case -133587431:
                if (str.equals(AtomString.ATOM_EXT_minHeight)) {
                    b = 28;
                }
                break;
            case 3355:
                if (str.equals("id")) {
                    b = 29;
                }
                break;
            case 3176990:
                if (str.equals("i18n")) {
                    b = 30;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b = 31;
                }
                break;
            case 87811796:
                if (str.equals("backgroundImageBlur")) {
                    b = 32;
                }
                break;
            case 90130308:
                if (str.equals("paddingTop")) {
                    b = 33;
                }
                break;
            case 94750088:
                if (str.equals("click")) {
                    b = 34;
                }
                break;
            case 105871684:
                if (str.equals(DAttrConstant.VIEW_EVENT_TAP)) {
                    b = 35;
                }
                break;
            case 108285963:
                if (str.equals("ratio")) {
                    b = 36;
                }
                break;
            case 109250890:
                if (str.equals("scale")) {
                    b = 37;
                }
                break;
            case 113126854:
                if (str.equals("width")) {
                    b = 38;
                }
                break;
            case 197402866:
                if (str.equals("borderFog")) {
                    b = 39;
                }
                break;
            case 202355100:
                if (str.equals("paddingBottom")) {
                    b = 40;
                }
                break;
            case 314070383:
                if (str.equals("animations")) {
                    b = 41;
                }
                break;
            case 320386138:
                if (str.equals("onLoadMore")) {
                    b = 42;
                }
                break;
            case 333432965:
                if (str.equals("borderTopRightRadius")) {
                    b = 43;
                }
                break;
            case 529642498:
                if (str.equals("overflow")) {
                    b = 44;
                }
                break;
            case 581268560:
                if (str.equals("borderBottomLeftRadius")) {
                    b = 45;
                }
                break;
            case 588239831:
                if (str.equals("borderBottomRightRadius")) {
                    b = 46;
                }
                break;
            case 713848971:
                if (str.equals("paddingRight")) {
                    b = 47;
                }
                break;
            case 722830999:
                if (str.equals("borderColor")) {
                    b = 48;
                }
                break;
            case 737768677:
                if (str.equals("borderStyle")) {
                    b = DXNanoExpressionOPCode.OP_LOAD;
                }
                break;
            case 741115130:
                if (str.equals("borderWidth")) {
                    b = DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK;
                }
                break;
            case 843948038:
                if (str.equals("onExposure")) {
                    b = DXNanoExpressionOPCode.MAX_COUNT;
                }
                break;
            case 975087886:
                if (str.equals("marginRight")) {
                    b = 52;
                }
                break;
            case 1052832078:
                if (str.equals(MUSConstants.TRANSLATE)) {
                    b = 53;
                }
                break;
            case 1087723621:
                if (str.equals(GestureAnimation.ON_ANIMATION)) {
                    b = 54;
                }
                break;
            case 1118509956:
                if (str.equals("animation")) {
                    b = 55;
                }
                break;
            case 1151851515:
                if (str.equals("animatorSet")) {
                    b = 56;
                }
                break;
            case 1158381436:
                if (str.equals("onPullToRefresh")) {
                    b = 57;
                }
                break;
            case 1287124693:
                if (str.equals("backgroundColor")) {
                    b = 58;
                }
                break;
            case 1292595405:
                if (str.equals("backgroundImage")) {
                    b = 59;
                }
                break;
            case 1301532860:
                if (str.equals("backgroundScale")) {
                    b = 60;
                }
                break;
            case 1349188574:
                if (str.equals("borderRadius")) {
                    b = Base64.padSymbol;
                }
                break;
            case 1384173149:
                if (str.equals("rotateX")) {
                    b = 62;
                }
                break;
            case 1384173150:
                if (str.equals("rotateY")) {
                    b = InterfaceC5106c.f17082c;
                }
                break;
            case 1384173151:
                if (str.equals(MUSConstants.ROTATE_Z)) {
                    b = InterfaceC5106c.f17081b;
                }
                break;
            case 1490730380:
                if (str.equals("onScroll")) {
                    b = 65;
                }
                break;
            case 1671308008:
                if (str.equals("disable")) {
                    b = 66;
                }
                break;
            case 1685004456:
                if (str.equals(DAttrConstant.VIEW_EVENT_LONGTAP)) {
                    b = 67;
                }
                break;
            case 1824519034:
                if (str.equals("borderFlow")) {
                    b = 68;
                }
                break;
            case 1941332754:
                if (str.equals("visibility")) {
                    b = 69;
                }
                break;
            case 1970934485:
                if (str.equals("marginLeft")) {
                    b = 70;
                }
                break;
            case 1997542747:
                if (str.equals("availability")) {
                    b = 71;
                }
                break;
        }
        switch (b) {
            case 0:
                this.f35318v = C7795t.m34324vf(str2, true);
                break;
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 18:
            case 35:
            case 42:
            case 51:
            case 54:
            case 57:
            case 65:
            case 67:
                m36661a(str, str2);
                break;
            case 2:
                this.f35320vf = true;
                this.f35288or = C7798y.m34335vf(this.f35222a, C7795t.m34321vf(str2, 0.0f));
                break;
            case 3:
                this.f35277lz = true;
                this.f35241dh = C7798y.m34335vf(this.f35222a, C7795t.m34321vf(str2, 0.0f));
                break;
            case 4:
                this.f35310td = C7798y.m34336vf(this.f35222a, str2);
                this.f35299r = true;
                break;
            case 5:
                this.f35232c = C7795t.m34321vf(str2, 0.0f);
                break;
            case 11:
            case 58:
                if (C7796vf.m34327t(str2)) {
                    this.f35305sx = true;
                    this.f35315uh = C7796vf.m34325a(str2);
                } else {
                    this.f35293po = C7796vf.m34331vf(str2, 0);
                    this.f35305sx = false;
                }
                break;
            case 12:
                this.f35332yb = C11087g.m54100vf(this, str2);
                break;
            case 13:
                this.f35251fy = true;
                this.f35238da = C7795t.m34321vf(str2, 1.0f);
                break;
            case 14:
                this.f35287oi = C7798y.m34336vf(this.f35222a, str2);
                this.f35262if = true;
                break;
            case 15:
                if (TextUtils.equals(str2, DAttrConstant.MATCH_PARENT)) {
                    this.f35258h = -1.0f;
                } else if (TextUtils.equals(str2, "wrap_content")) {
                    this.f35258h = -2.0f;
                } else {
                    this.f35258h = C7798y.m34336vf(this.f35222a, str2);
                }
                this.f35335yw = true;
                break;
            case 16:
                this.f35273lg = C7798y.m34336vf(this.f35222a, str2);
                break;
            case 17:
                this.f35265jq = C7798y.m34336vf(this.f35222a, str2);
                this.f35243e = true;
                break;
            case 19:
            case 59:
                this.f35223ab = str2;
                break;
            case 20:
                this.f35314ud = true;
                this.f35255gq = C7795t.m34321vf(str2, 0.0f);
                break;
            case 21:
                this.f35249fk = true;
                this.f35260hz = C7795t.m34321vf(str2, 0.0f);
                break;
            case 22:
                this.f35304st = true;
                this.f35256gt = C7795t.m34321vf(str2, 0.0f);
                break;
            case 23:
                if (this.f35270kd == null) {
                    this.f35270kd = new C7424t(this.f35222a);
                }
                this.f35270kd.m31313vf(str2);
                break;
            case 24:
                this.f35326ww = C7798y.m34336vf(this.f35222a, str2);
                this.f35285n = true;
                break;
            case 25:
                this.f35263il = str2;
                break;
            case 26:
                m36653tc().m36257vf(str2);
                break;
            case 27:
                this.f35311tn = C7798y.m34336vf(this.f35222a, str2);
                this.f35294pw = true;
                break;
            case 28:
                this.f35289ot = C7795t.m34321vf(str2, 0.0f);
                break;
            case 29:
                this.f35337z = str2;
                break;
            case 30:
                this.f35259hu = C7789a.m34310vf(str2, (JSONObject) null);
                break;
            case 31:
                this.f35272l = str2;
                break;
            case 32:
                float fM34321vf = C7795t.m34321vf(str2, 0.0f);
                this.f35246f = fM34321vf;
                if (fM34321vf > 0.0f) {
                    this.f35278m = true;
                }
                break;
            case 33:
                this.f35279mg = C7798y.m34336vf(this.f35222a, str2);
                this.f35328xj = true;
                break;
            case 34:
                this.f35321vi = str2;
                break;
            case 36:
                this.f35309tc = C7795t.m34321vf(str2, 0.0f);
                break;
            case 37:
                this.f35249fk = true;
                this.f35304st = true;
                float[] fArrM47924a = C9935dt.m47924a(str2, this.f35242dt);
                this.f35260hz = fArrM47924a[0];
                this.f35256gt = fArrM47924a[1];
                break;
            case 38:
                if (TextUtils.equals(str2, DAttrConstant.MATCH_PARENT)) {
                    this.f35267ju = -1.0f;
                } else if (TextUtils.equals(str2, "wrap_content")) {
                    this.f35267ju = -2.0f;
                } else {
                    this.f35267ju = C7798y.m34336vf(this.f35222a, str2);
                }
                this.f35295q = true;
                break;
            case 39:
                m36653tc().m36258vf(str2, this.f35222a);
                break;
            case 40:
                this.f35254gn = C7798y.m34336vf(this.f35222a, str2);
                this.f35248fj = true;
                break;
            case 41:
                List<C9938t> listM47932vf = C9935dt.m47932vf(str2, this.f35242dt);
                if (listM47932vf != null && !listM47932vf.isEmpty()) {
                    this.f35333yf = new C9940w(this.f35222a, this, listM47932vf);
                    break;
                }
                break;
            case 43:
                this.f35334yq = C7798y.m34336vf(this.f35222a, str2);
                this.f35266jr = true;
                break;
            case 44:
                this.f35244ef = m36649l(str2);
                break;
            case 45:
                this.f35303sh = C7798y.m34336vf(this.f35222a, str2);
                this.f35227b = true;
                break;
            case 46:
                this.f35245em = C7798y.m34336vf(this.f35222a, str2);
                this.f35286o = true;
                break;
            case 47:
                this.f35336yz = C7798y.m34336vf(this.f35222a, str2);
                this.f35302s = true;
                break;
            case 48:
                this.f35226au = C7796vf.m34329vf(str2);
                break;
            case 49:
                this.f35239dd = str2;
                break;
            case 50:
                this.f35313u = C7798y.m34336vf(this.f35222a, str2);
                break;
            case 52:
                this.f35236cz = C7798y.m34336vf(this.f35222a, str2);
                this.f35291p = true;
                break;
            case 53:
                this.f35320vf = true;
                this.f35277lz = true;
                float[] fArrM47924a2 = C9935dt.m47924a(str2, this.f35242dt);
                this.f35288or = C7798y.m34335vf(this.f35222a, fArrM47924a2[0]);
                this.f35241dh = C7798y.m34335vf(this.f35222a, fArrM47924a2[1]);
                break;
            case 55:
                try {
                    this.f35327x = new C9939vf(this.f35222a, this, C9935dt.m47931vf(new JSONObject(str2), this.f35242dt));
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                    return;
                }
                break;
            case 56:
                this.f35316uj = C9104vf.m42695vf(str2, this);
                break;
            case 60:
                this.f35269k = true;
                this.f35281mp = m36657z(str2);
                break;
            case 61:
                this.f35230bp = C7798y.m34336vf(this.f35222a, str2);
                break;
            case 62:
                this.f35325wm = true;
                this.f35284my = C7795t.m34321vf(str2, 0.0f);
                break;
            case 63:
                this.f35253gm = true;
                this.f35282mq = C7795t.m34321vf(str2, 0.0f);
                break;
            case 64:
                this.f35319vc = C7795t.m34321vf(str2, 0.0f);
                break;
            case 66:
                this.f35234cm = C7795t.m34324vf(str2, false);
                break;
            case 68:
                m36653tc().m36252a(str2);
                break;
            case 69:
                if (TextUtils.equals("visible", str2)) {
                    this.f35329xp = 0;
                } else if (TextUtils.equals(DAttrConstant.VISIBILITY_INVISIBLE, str2)) {
                    this.f35329xp = 4;
                } else if (TextUtils.equals(DAttrConstant.VISIBILITY_GONE, str2) || TextUtils.equals("hidden", str2)) {
                    this.f35329xp = 8;
                }
                this.f35261i.setVisibility(this.f35329xp);
                C11087g c11087g = this.f35332yb;
                if (c11087g != null) {
                    c11087g.m54111vf(this.f35329xp);
                }
                break;
            case 70:
                this.f35296qa = C7798y.m34336vf(this.f35222a, str2);
                this.f35235cp = true;
                break;
            case 71:
                this.f35240dg = !TextUtils.equals(str2, "unavailable");
                break;
        }
    }

    /* JADX INFO: renamed from: z */
    private ImageView.ScaleType m36657z(String str) {
        str.hashCode();
        switch (str) {
            case "center":
                this.f35281mp = ImageView.ScaleType.CENTER;
                break;
            case "fit":
                this.f35281mp = ImageView.ScaleType.FIT_CENTER;
                break;
            case "crop":
                this.f35281mp = ImageView.ScaleType.CENTER_CROP;
                break;
            default:
                this.f35281mp = ImageView.ScaleType.FIT_XY;
                break;
        }
        return this.f35281mp;
    }

    /* JADX INFO: renamed from: l */
    private boolean m36649l(String str) {
        return TextUtils.isEmpty(str) || !TextUtils.equals(str, "hidden");
    }

    /* JADX INFO: renamed from: a */
    public void m36661a(String str, String str2) {
        if (TextUtils.isEmpty(str2) || this.f35233ce == null) {
            return;
        }
        try {
            int type = EnumC9089cz.m42603vf(str).getType();
            C9101qa c9101qa = new C9101qa();
            c9101qa.m42689vf(type);
            c9101qa.m42690vf(this);
            JSONObject jSONObject = new JSONObject(str2);
            if (type == 3) {
                try {
                    this.f35300rp = Float.parseFloat(C7716a.m33684vf(jSONObject.optString("shakeAmplitude"), this.f35242dt));
                } catch (NumberFormatException unused) {
                    this.f35300rp = 12.0f;
                }
            }
            InterfaceC9095jq interfaceC9095jq = this.f35324wh;
            if (!(interfaceC9095jq instanceof AbstractC7055a)) {
                m36712vf(type, jSONObject, c9101qa);
            } else if (!((AbstractC7055a) interfaceC9095jq).m27541vf()) {
                m36712vf(type, jSONObject, c9101qa);
            } else {
                c9101qa.m42692vf(jSONObject);
                this.f35233ce.put(Integer.valueOf(type), c9101qa);
            }
        } catch (JSONException unused2) {
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: vf */
    public void m36712vf(int i, JSONObject jSONObject, C9101qa c9101qa) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("success");
        if (jSONObjectOptJSONObject != null) {
            C9101qa c9101qa2 = new C9101qa();
            c9101qa2.m42692vf(jSONObjectOptJSONObject);
            c9101qa2.m42690vf(this);
            c9101qa.m42691vf(c9101qa2);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("fail");
        if (jSONObjectOptJSONObject2 != null) {
            C9101qa c9101qa3 = new C9101qa();
            c9101qa3.m42692vf(jSONObjectOptJSONObject2);
            c9101qa3.m42690vf(this);
            c9101qa.m42685a(c9101qa3);
        }
        c9101qa.m42692vf(jSONObject);
        this.f35233ce.put(Integer.valueOf(i), c9101qa);
    }

    @Override // com.byazt.p283bm.InterfaceC7246dt
    /* JADX INFO: renamed from: t */
    public void mo29949t() {
        if (this.f35323we == null || this.f35228bh) {
            return;
        }
        this.f35228bh = true;
    }

    @Override // com.byazt.p283bm.InterfaceC7246dt
    /* JADX INFO: renamed from: dt */
    public void mo29947dt() {
        if (this.f35323we == null || this.f35225ag) {
            return;
        }
        this.f35225ag = true;
    }

    @Override // com.byazt.p283bm.InterfaceC7246dt
    /* JADX INFO: renamed from: vf */
    public int[] mo29955vf(int i, int i2) {
        if (this.f35309tc > 0.0f) {
            if (this.f35295q) {
                int size = View.MeasureSpec.getSize(i);
                float f = this.f35309tc;
                if (f != 0.0f) {
                    i2 = View.MeasureSpec.makeMeasureSpec((int) (size / f), 1073741824);
                }
            } else if (this.f35335yw) {
                int size2 = View.MeasureSpec.getSize(i2);
                float f2 = this.f35309tc;
                if (f2 != 0.0f) {
                    i = View.MeasureSpec.makeMeasureSpec((int) (size2 * f2), 1073741824);
                }
            }
        }
        if (this.f35323we != null && !this.f35292pb) {
            this.f35292pb = true;
        }
        return new int[]{i, i2};
    }

    @Override // com.byazt.p283bm.InterfaceC7246dt
    /* JADX INFO: renamed from: vf */
    public void mo29950vf(int i, int i2, int i3, int i4) {
        if (this.f35323we == null || this.f35276lw) {
            return;
        }
        this.f35276lw = true;
    }

    @Override // com.byazt.p283bm.InterfaceC7246dt
    /* JADX INFO: renamed from: vf */
    public void mo29952vf(Canvas canvas, InterfaceC9094i interfaceC9094i) {
        C9096ju c9096ju = this.f35229bm;
        if (c9096ju != null) {
            c9096ju.m42652vf(canvas, interfaceC9094i);
        }
    }

    @Override // com.byazt.p283bm.InterfaceC7246dt
    /* JADX INFO: renamed from: vf */
    public void mo29951vf(Canvas canvas) {
        if (this instanceof C8138vf) {
            return;
        }
        C9939vf c9939vf = this.f35327x;
        if (c9939vf != null) {
            c9939vf.m47966vf(canvas);
        }
        C9940w c9940w = this.f35333yf;
        if (c9940w != null) {
            c9940w.m47975vf(canvas);
        }
    }

    @Override // com.byazt.p283bm.InterfaceC7246dt
    /* JADX INFO: renamed from: a */
    public void mo29946a(Canvas canvas) {
        if (this instanceof C8138vf) {
            C9939vf c9939vf = this.f35327x;
            if (c9939vf != null) {
                c9939vf.m47960a(canvas);
            }
            C9940w c9940w = this.f35333yf;
            if (c9940w != null) {
                c9940w.m47970a(canvas);
            }
        }
    }

    @Override // com.byazt.p283bm.InterfaceC7246dt
    /* JADX INFO: renamed from: a */
    public void mo29945a(int i, int i2, int i3, int i4) {
        C9096ju c9096ju = this.f35229bm;
        if (c9096ju != null) {
            c9096ju.m42651vf(i, i2);
        }
        C9939vf c9939vf = this.f35327x;
        if (c9939vf != null) {
            c9939vf.m47965vf(i, i2);
        }
        C9940w c9940w = this.f35333yf;
        if (c9940w != null) {
            c9940w.m47974vf(i, i2);
        }
    }

    @Override // com.byazt.p537nb.InterfaceC9095jq.a
    /* JADX INFO: renamed from: vf */
    public void mo36724vf(C9101qa c9101qa) {
        C8138vf<ViewGroup> c8138vf;
        AbstractViewOnTouchListenerC8137t<T> abstractViewOnTouchListenerC8137tM36670dt;
        if (c9101qa == null || c9101qa.m42687t() == null) {
            return;
        }
        InterfaceC7865dt.vf vfVar = this.f35317ut;
        if (vfVar != null) {
            vfVar.mo34675a();
        }
        if (TextUtils.equals(c9101qa.m42687t().optString("type"), "onDismiss")) {
            String strOptString = c9101qa.m42687t().optString("nodeId");
            m36660a(8);
            this.f35280mj = (C8138vf) m36658a(this);
            if (TextUtils.isEmpty(strOptString) || (c8138vf = this.f35280mj) == null || (abstractViewOnTouchListenerC8137tM36670dt = c8138vf.m36670dt(strOptString)) == null) {
                return;
            }
            abstractViewOnTouchListenerC8137tM36670dt.m36660a(8);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m36726vf(C10734vf c10734vf) {
        this.f35274ln = c10734vf;
    }

    /* JADX INFO: renamed from: mp */
    public C10734vf m36692mp() {
        return this.f35274ln;
    }

    /* JADX INFO: renamed from: a */
    public AbstractViewOnTouchListenerC8137t m36658a(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        return (abstractViewOnTouchListenerC8137t.m36679gn() == null && (abstractViewOnTouchListenerC8137t instanceof C8138vf)) ? abstractViewOnTouchListenerC8137t : m36658a(abstractViewOnTouchListenerC8137t.m36679gn());
    }

    /* JADX INFO: renamed from: k */
    public void m36687k() {
        C7866i c7866i = this.f35224ac;
        if (c7866i != null) {
            c7866i.m34686a();
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        C7866i c7866i;
        InterfaceC9095jq interfaceC9095jq;
        C7867t c7867t;
        int action = motionEvent.getAction();
        if (action == 0) {
            mo27547f();
        } else if (action == 1 || action == 3) {
            mo27548m();
        }
        InterfaceC9087c interfaceC9087c = this.f35247fc;
        if (interfaceC9087c != null) {
            interfaceC9087c.mo42602vf(this, motionEvent);
        }
        if (m36731vf(17) && motionEvent.getAction() == 0) {
            this.f35324wh.mo27537vf(this.f35233ce.get(17), this, this);
        }
        if (m36731vf(1) && this.f35283mv && (interfaceC9095jq = this.f35324wh) != null && (c7867t = this.f35231bt) != null) {
            return c7867t.m34689vf(interfaceC9095jq, this, motionEvent);
        }
        InterfaceC9095jq interfaceC9095jq2 = this.f35324wh;
        if (interfaceC9095jq2 != null && (c7866i = this.f35224ac) != null) {
            return c7866i.m34688vf(interfaceC9095jq2, this, motionEvent, m36685jr());
        }
        C11087g c11087g = this.f35332yb;
        if (c11087g != null) {
            return c11087g.m54119vf(motionEvent);
        }
        return false;
    }

    /* JADX INFO: renamed from: bp */
    public boolean m36666bp() {
        return this.f35309tc > 0.0f;
    }

    /* JADX INFO: renamed from: oi */
    public float m36695oi() {
        T t = this.f35261i;
        if (t instanceof InterfaceC9937mj) {
            return ((InterfaceC9937mj) t).getRipple();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: sh */
    public float m36703sh() {
        T t = this.f35261i;
        if (t instanceof InterfaceC9937mj) {
            return ((InterfaceC9937mj) t).getShine();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: yq */
    public float m36736yq() {
        T t = this.f35261i;
        if (t instanceof InterfaceC9937mj) {
            return ((InterfaceC9937mj) t).getStretch();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: em */
    public float m36673em() {
        T t = this.f35261i;
        if (t instanceof InterfaceC9937mj) {
            return ((InterfaceC9937mj) t).getRubIn();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: dt */
    public void m36671dt(int i) {
        if (m36690mg()) {
            T t = this.f35261i;
            if (t instanceof InterfaceC8136a) {
                ((InterfaceC8136a) t).mo36643vf(i);
                return;
            }
            ViewParent viewParent = (ViewGroup) t.getParent();
            if (viewParent instanceof InterfaceC8136a) {
                ((InterfaceC8136a) viewParent).mo36644vf(this.f35261i, i);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.f35261i.getLayoutParams();
        layoutParams.width = i;
        this.f35261i.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: i */
    public void m36682i(int i) {
        if (m36690mg()) {
            T t = this.f35261i;
            if (t instanceof InterfaceC8136a) {
                ((InterfaceC8136a) t).mo36640a(i);
                return;
            }
            ViewParent viewParent = (ViewGroup) t.getParent();
            if (viewParent instanceof InterfaceC8136a) {
                ((InterfaceC8136a) viewParent).mo36641a(this.f35261i, i);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.f35261i.getLayoutParams();
        layoutParams.height = i;
        this.f35261i.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: if */
    public boolean m36683if() {
        return this.f35234cm;
    }

    /* JADX INFO: renamed from: g */
    public List<AbstractC11027a> m36678g(String str) {
        C11087g c11087g;
        if (TextUtils.isEmpty(str) || (c11087g = this.f35332yb) == null) {
            return null;
        }
        return c11087g.m54103a(str);
    }

    /* JADX INFO: renamed from: vf */
    public void m36729vf(String str, Object... objArr) {
        List<AbstractC11027a> listM36678g = m36678g(str);
        if (listM36678g == null || listM36678g.isEmpty()) {
            return;
        }
        for (AbstractC11027a abstractC11027a : listM36678g) {
            abstractC11027a.m53824vf(this.f35332yb);
            abstractC11027a.mo36952vf(objArr);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m36725vf(InterfaceC9105w interfaceC9105w) {
        C11087g c11087g = this.f35332yb;
        if (c11087g != null) {
            c11087g.m54113vf(interfaceC9105w);
        }
    }

    /* JADX INFO: renamed from: fo */
    public C9939vf m36675fo(String str) {
        C9939vf c9939vf = this.f35327x;
        if (c9939vf != null && TextUtils.equals(str, c9939vf.m47962i())) {
            return this.f35327x;
        }
        C9940w c9940w = this.f35333yf;
        if (c9940w != null) {
            return c9940w.m47972vf(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m36723vf(InterfaceC9099mj interfaceC9099mj) {
        this.f35330xz = interfaceC9099mj;
    }

    /* JADX INFO: renamed from: jr */
    public boolean m36685jr() {
        return this.f35297qq;
    }

    /* JADX INFO: renamed from: vf */
    public void m36727vf(InterfaceC11088h interfaceC11088h) {
        C11087g c11087g = this.f35332yb;
        if (c11087g != null) {
            c11087g.m54114vf(interfaceC11088h);
        }
        this.f35298qr = interfaceC11088h;
    }

    /* JADX INFO: renamed from: vf */
    public void m36728vf(InterfaceC11090ju interfaceC11090ju) {
        C11087g c11087g = this.f35332yb;
        if (c11087g != null) {
            c11087g.m54115vf(interfaceC11090ju);
        }
        this.f35338zn = interfaceC11090ju;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC11088h m36665b() {
        return this.f35298qr;
    }

    /* JADX INFO: renamed from: o */
    public InterfaceC11090ju m36694o() {
        return this.f35338zn;
    }

    /* JADX INFO: renamed from: u */
    public C11087g m36710u() {
        return this.f35332yb;
    }
}
