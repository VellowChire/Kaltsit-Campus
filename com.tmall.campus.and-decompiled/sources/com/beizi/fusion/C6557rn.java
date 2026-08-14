package com.beizi.fusion;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.beizi.fusion.AbstractC6776y1;
import com.beizi.p235ad.internal.activity.BeiZiDownloadDialogActivity;
import com.beizi.p235ad.lance.ApkBean;
import com.beizi.p235ad.p236v2.activity.BeiZiLandingActivity;
import com.beizi.p235ad.p236v2.activity.BeiZiLandingPageActivity;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.rn */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6557rn {

    /* JADX INFO: renamed from: A */
    private boolean f26129A;

    /* JADX INFO: renamed from: A0 */
    private C6823zk f26130A0;

    /* JADX INFO: renamed from: B */
    private AbstractC6776y1.b.C25948b f26131B;

    /* JADX INFO: renamed from: B0 */
    private C6524qh f26132B0;

    /* JADX INFO: renamed from: C */
    private int f26133C;

    /* JADX INFO: renamed from: C0 */
    private C6320jp f26134C0;

    /* JADX INFO: renamed from: D */
    private String f26135D;

    /* JADX INFO: renamed from: D0 */
    private C6205fl f26136D0;

    /* JADX INFO: renamed from: E */
    private String f26137E;

    /* JADX INFO: renamed from: E0 */
    private List f26138E0;

    /* JADX INFO: renamed from: F */
    private String f26139F;

    /* JADX INFO: renamed from: F0 */
    public boolean f26140F0;

    /* JADX INFO: renamed from: G */
    private String f26141G;

    /* JADX INFO: renamed from: G0 */
    private String f26142G0;

    /* JADX INFO: renamed from: H */
    private String f26143H;

    /* JADX INFO: renamed from: H0 */
    public C6779y4 f26144H0;

    /* JADX INFO: renamed from: I */
    private String f26145I;

    /* JADX INFO: renamed from: I0 */
    private C6532qp f26146I0;

    /* JADX INFO: renamed from: J */
    private String f26147J;

    /* JADX INFO: renamed from: J0 */
    private C6767xk f26148J0;

    /* JADX INFO: renamed from: K */
    private String f26149K;

    /* JADX INFO: renamed from: K0 */
    private C6217g5 f26150K0;

    /* JADX INFO: renamed from: L */
    private String f26151L;

    /* JADX INFO: renamed from: L0 */
    private int f26152L0;

    /* JADX INFO: renamed from: M */
    private String f26153M;

    /* JADX INFO: renamed from: M0 */
    private int f26154M0;

    /* JADX INFO: renamed from: N */
    private String f26155N;

    /* JADX INFO: renamed from: N0 */
    private int f26156N0;

    /* JADX INFO: renamed from: O */
    private String f26157O;

    /* JADX INFO: renamed from: P */
    private AbstractC6776y1.b.a f26158P;

    /* JADX INFO: renamed from: Q */
    private boolean f26159Q;

    /* JADX INFO: renamed from: R */
    private boolean f26160R;

    /* JADX INFO: renamed from: T */
    private int f26162T;

    /* JADX INFO: renamed from: U */
    private C6780y5 f26163U;

    /* JADX INFO: renamed from: V */
    private AbstractC6776y1.b f26164V;

    /* JADX INFO: renamed from: W */
    private List f26165W;

    /* JADX INFO: renamed from: X */
    private String f26166X;

    /* JADX INFO: renamed from: Y */
    public EnumC6691wh f26167Y;

    /* JADX INFO: renamed from: a */
    private EnumC6330k7 f26169a;

    /* JADX INFO: renamed from: a0 */
    private String f26170a0;

    /* JADX INFO: renamed from: b0 */
    private String f26172b0;

    /* JADX INFO: renamed from: c0 */
    private String f26174c0;

    /* JADX INFO: renamed from: e0 */
    private String f26178e0;

    /* JADX INFO: renamed from: f0 */
    private String f26180f0;

    /* JADX INFO: renamed from: g0 */
    private String f26182g0;

    /* JADX INFO: renamed from: h0 */
    private int f26184h0;

    /* JADX INFO: renamed from: i0 */
    private String f26186i0;

    /* JADX INFO: renamed from: j0 */
    private String f26188j0;

    /* JADX INFO: renamed from: k0 */
    private String f26190k0;

    /* JADX INFO: renamed from: l */
    private String f26191l;

    /* JADX INFO: renamed from: l0 */
    private String f26192l0;

    /* JADX INFO: renamed from: m0 */
    private String f26194m0;

    /* JADX INFO: renamed from: n0 */
    private C6373lm f26196n0;

    /* JADX INFO: renamed from: o */
    private AbstractC6776y1.g f26197o;

    /* JADX INFO: renamed from: o0 */
    private String f26198o0;

    /* JADX INFO: renamed from: p */
    private String f26199p;

    /* JADX INFO: renamed from: p0 */
    private String f26200p0;

    /* JADX INFO: renamed from: q */
    private String f26201q;

    /* JADX INFO: renamed from: q0 */
    private String f26202q0;

    /* JADX INFO: renamed from: r */
    private String f26203r;

    /* JADX INFO: renamed from: r0 */
    private String f26204r0;

    /* JADX INFO: renamed from: s */
    private EnumC6486p7 f26205s;

    /* JADX INFO: renamed from: s0 */
    private C6132d4 f26206s0;

    /* JADX INFO: renamed from: t0 */
    private List f26208t0;

    /* JADX INFO: renamed from: u */
    private long f26209u;

    /* JADX INFO: renamed from: u0 */
    private int f26210u0;

    /* JADX INFO: renamed from: v */
    private boolean f26211v;

    /* JADX INFO: renamed from: v0 */
    private int f26212v0;

    /* JADX INFO: renamed from: w */
    private boolean f26213w;

    /* JADX INFO: renamed from: w0 */
    private int f26214w0;

    /* JADX INFO: renamed from: x */
    private boolean f26215x;

    /* JADX INFO: renamed from: y */
    private boolean f26217y;

    /* JADX INFO: renamed from: y0 */
    private C6442nj f26218y0;

    /* JADX INFO: renamed from: z */
    private boolean f26219z;

    /* JADX INFO: renamed from: z0 */
    private C6442nj f26220z0;

    /* JADX INFO: renamed from: b */
    private int f26171b = 0;

    /* JADX INFO: renamed from: c */
    private boolean f26173c = false;

    /* JADX INFO: renamed from: d */
    private boolean f26175d = false;

    /* JADX INFO: renamed from: e */
    private int f26177e = 0;

    /* JADX INFO: renamed from: f */
    private int f26179f = 0;

    /* JADX INFO: renamed from: g */
    private boolean f26181g = false;

    /* JADX INFO: renamed from: h */
    private int f26183h = 0;

    /* JADX INFO: renamed from: i */
    private e f26185i = new e();

    /* JADX INFO: renamed from: j */
    private e f26187j = new e();

    /* JADX INFO: renamed from: k */
    private boolean f26189k = true;

    /* JADX INFO: renamed from: m */
    private boolean f26193m = false;

    /* JADX INFO: renamed from: n */
    private AbstractC6776y1.e f26195n = new AbstractC6776y1.e();

    /* JADX INFO: renamed from: t */
    private int f26207t = 0;

    /* JADX INFO: renamed from: S */
    private int f26161S = -1;

    /* JADX INFO: renamed from: Z */
    private List f26168Z = new LinkedList();

    /* JADX INFO: renamed from: d0 */
    private boolean f26176d0 = false;

    /* JADX INFO: renamed from: x0 */
    private boolean f26216x0 = true;

    /* JADX INFO: renamed from: com.beizi.fusion.rn$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AbstractC6776y1.d dVar, AbstractC6776y1.d dVar2) {
            try {
                int i = Integer.parseInt(dVar.m25950s()) - Integer.parseInt(dVar2.m25950s());
                if (i > 0) {
                    return -1;
                }
                return i < 0 ? 1 : 0;
            } catch (Exception e) {
                e.printStackTrace();
                return -1;
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.rn$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements InterfaceC6380m1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f26222a;

        public b(Context context) {
            this.f26222a = context;
        }

        @Override // com.beizi.fusion.InterfaceC6380m1
        /* JADX INFO: renamed from: a */
        public void mo18988a() {
            try {
                if (C6557rn.this.f26131B != null) {
                    List listM25881k = C6557rn.this.f26131B.m25881k();
                    C6557rn.this.f26131B.m25888q(null);
                    AbstractC6177em.m21088a(listM25881k);
                }
            } catch (Exception unused) {
            }
        }

        @Override // com.beizi.fusion.InterfaceC6380m1
        /* JADX INFO: renamed from: b */
        public void mo18989b() {
            try {
                if (C6557rn.this.f26216x0) {
                    if (C6557rn.this.f26131B != null) {
                        List listM25879j = C6557rn.this.f26131B.m25879j();
                        C6557rn.this.f26131B.m25887p(null);
                        AbstractC6177em.m21088a(listM25879j);
                    }
                    C6557rn.this.m24223e(this.f26222a);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.rn$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements Comparator {
        public c() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AbstractC6776y1.d dVar, AbstractC6776y1.d dVar2) {
            try {
                int i = Integer.parseInt(dVar.m25950s()) - Integer.parseInt(dVar2.m25950s());
                if (i > 0) {
                    return -1;
                }
                return i < 0 ? 1 : 0;
            } catch (Exception e) {
                e.printStackTrace();
                return -1;
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.rn$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements InterfaceC6380m1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f26225a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f26226b;

        public d(int i, Context context) {
            this.f26225a = i;
            this.f26226b = context;
        }

        @Override // com.beizi.fusion.InterfaceC6380m1
        /* JADX INFO: renamed from: a */
        public void mo18988a() {
        }

        @Override // com.beizi.fusion.InterfaceC6380m1
        /* JADX INFO: renamed from: b */
        public void mo18989b() {
            try {
                if (this.f26225a == 0) {
                    C6557rn.this.f26216x0 = true;
                    C6557rn.this.m24218c(this.f26226b);
                }
            } catch (Exception unused) {
                C6557rn.this.f26216x0 = false;
                if (C6557rn.this.f26131B != null) {
                    List listM25865c = C6557rn.this.f26131B.m25865c();
                    C6557rn.this.f26131B.m25870e(null);
                    AbstractC6177em.m21088a(listM25865c);
                }
                C6557rn.this.m24203a(this.f26226b);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.rn$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class e {

        /* JADX INFO: renamed from: c */
        public static int f26228c = 0;

        /* JADX INFO: renamed from: d */
        public static int f26229d = 1;

        /* JADX INFO: renamed from: a */
        String f26230a;

        /* JADX INFO: renamed from: b */
        int f26231b = 0;

        /* JADX INFO: renamed from: b */
        public int m24325b() {
            return this.f26231b;
        }

        /* JADX INFO: renamed from: a */
        public String m24324a() {
            return this.f26230a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m24323a(String str) {
            this.f26230a = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m24320a(int i) {
            this.f26231b = i;
        }
    }

    public C6557rn(String str, Map map, EnumC6691wh enumC6691wh) {
        if (str == null) {
            return;
        }
        this.f26167Y = enumC6691wh;
        this.f26194m0 = str;
        try {
            m24225f(AbstractC6776y1.i.m25998a(str));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        m24231r0();
    }

    /* JADX INFO: renamed from: d */
    private void m24221d(Context context) {
        if (context == null) {
            return;
        }
        C6076b4.m20076j().m20082a(new b(context));
        if (m24215b(context)) {
            return;
        }
        m24218c(context);
    }

    /* JADX INFO: renamed from: e */
    private boolean m24224e(AbstractC6776y1.i iVar) {
        if (iVar.m26006b() > 0) {
            AbstractC6776y1.j jVar = (AbstractC6776y1.j) iVar.m26002a().get(0);
            this.f26169a = jVar.m26031c();
            this.f26171b = jVar.m26051r();
            this.f26173c = jVar.m26047n();
            this.f26175d = jVar.m26037e();
            this.f26177e = jVar.m26046m();
            this.f26179f = jVar.m26045l();
            this.f26181g = jVar.m26039f();
            List listM26027b = jVar.m26027b();
            this.f26208t0 = listM26027b;
            if (listM26027b != null && listM26027b.size() > 0) {
                this.f26191l = ((AbstractC6776y1.d) this.f26208t0.get(0)).m25950s();
                this.f26199p = ((AbstractC6776y1.d) this.f26208t0.get(0)).m25953v();
                this.f26166X = ((AbstractC6776y1.d) this.f26208t0.get(0)).m25923b();
                this.f26207t = ((AbstractC6776y1.d) this.f26208t0.get(0)).m25943l();
                this.f26209u = (iVar.m26010d() / C11367C.MICROS_PER_SECOND) + ((long) (this.f26207t * 1000));
                this.f26198o0 = ((AbstractC6776y1.d) this.f26208t0.get(0)).m25951t();
                this.f26202q0 = ((AbstractC6776y1.d) this.f26208t0.get(0)).m25949r();
                this.f26204r0 = ((AbstractC6776y1.d) this.f26208t0.get(0)).m25933e();
            }
            this.f26197o = jVar.m26034d();
            this.f26144H0 = jVar.m26040g();
            this.f26150K0 = jVar.m26041h();
            this.f26154M0 = jVar.m26053t();
            if (jVar.m26011a() > 0) {
                int i = 0;
                for (AbstractC6776y1.d dVar : jVar.m26027b()) {
                    if (i == 0) {
                        this.f26166X = dVar.m25923b();
                        AbstractC6440nh.m23342a("BeiZisAd", "mAdid = " + this.f26166X);
                    }
                    if (dVar.m25931d() <= 0 || dVar.m25928c().get(0) == null) {
                        AbstractC6776y1.c cVarM25907a = dVar.m25907a();
                        if (cVarM25907a != null) {
                            if (cVarM25907a.m25900b() != null) {
                                this.f26185i.m24323a(cVarM25907a.m25900b());
                                this.f26185i.m24320a(e.f26228c);
                            } else {
                                this.f26185i.m24323a(cVarM25907a.m25898a());
                                this.f26185i.m24320a(e.f26229d);
                            }
                            if (cVarM25907a.m25904d() != null) {
                                this.f26187j.m24323a(cVarM25907a.m25904d());
                                this.f26187j.m24320a(e.f26228c);
                            } else {
                                this.f26187j.m24323a(cVarM25907a.m25902c());
                                this.f26187j.m24320a(e.f26229d);
                            }
                        }
                        if (dVar.m25941j() > 0) {
                            for (AbstractC6776y1.a aVar : dVar.m25942k()) {
                                this.f26205s = aVar.m25804c();
                                this.f26200p0 = aVar.m25805d();
                                m24214b(aVar.m25805d());
                                m24206a(aVar);
                            }
                        }
                        if (dVar.m25944m() != null) {
                            AbstractC6776y1.b bVarM25944m = dVar.m25944m();
                            m24207a(bVarM25944m);
                            this.f26170a0 = bVarM25944m.m25844p();
                            this.f26174c0 = bVarM25944m.m25852u();
                            if (this.f26167Y == EnumC6691wh.REWARDEDVIDEO) {
                                this.f26172b0 = bVarM25944m.m25834k();
                            } else {
                                this.f26172b0 = Uri.decode(bVarM25944m.m25834k());
                            }
                        }
                        AbstractC6776y1.e eVarM25954w = dVar.m25954w();
                        if (eVarM25954w != null) {
                            this.f26195n.m25960a(eVarM25954w.m25963c());
                            this.f26195n.m25962b(eVarM25954w.m25961b());
                            this.f26195n.m25959a(eVarM25954w.m25958a());
                        }
                        this.f26163U = dVar.m25940i();
                        this.f26218y0 = dVar.m25946o();
                        this.f26130A0 = dVar.m25948q();
                        this.f26132B0 = dVar.m25945n();
                        this.f26148J0 = dVar.m25947p();
                        this.f26156N0 = dVar.m25937g();
                    }
                    i++;
                    if (!TextUtils.isEmpty(this.f26186i0) || !TextUtils.isEmpty(this.f26182g0) || !TextUtils.isEmpty(this.f26192l0) || m24230n0()) {
                        break;
                    }
                }
            }
        }
        if (TextUtils.isEmpty(this.f26186i0) && TextUtils.isEmpty(this.f26182g0) && TextUtils.isEmpty(this.f26192l0) && !m24230n0()) {
            return false;
        }
        this.f26176d0 = true;
        return true;
    }

    /* JADX INFO: renamed from: f */
    private void m24225f(AbstractC6776y1.i iVar) {
        if (m24212a(iVar)) {
            EnumC6691wh enumC6691wh = this.f26167Y;
            if (enumC6691wh == EnumC6691wh.NEW_SPLASH) {
                m24220c(iVar);
                return;
            }
            if (enumC6691wh == EnumC6691wh.REWARDEDVIDEO) {
                m24222d(iVar);
            } else if (enumC6691wh != EnumC6691wh.NATIVE) {
                m24224e(iVar);
            } else {
                m24217b(iVar);
            }
        }
    }

    /* JADX INFO: renamed from: g0 */
    private boolean m24227g0() {
        C6551rh c6551rhM21448e;
        try {
            C6217g5 c6217g5 = this.f26150K0;
            if (c6217g5 == null || (c6551rhM21448e = c6217g5.m21448e()) == null) {
                return false;
            }
            int iM24183e = c6551rhM21448e.m24183e();
            return iM24183e == 1 || iM24183e == 2;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: k0 */
    private boolean m24228k0() {
        int i = this.f26133C;
        return i == 2 ? !TextUtils.isEmpty(this.f26141G) && this.f26141G.startsWith("http") : i == 5 && !TextUtils.isEmpty(this.f26141G);
    }

    /* JADX INFO: renamed from: l0 */
    private boolean m24229l0() {
        if (TextUtils.isEmpty(this.f26135D) || TextUtils.isEmpty(this.f26145I) || TextUtils.isEmpty(this.f26143H) || TextUtils.isEmpty(this.f26151L) || TextUtils.isEmpty(this.f26155N)) {
            return false;
        }
        if (TextUtils.isEmpty(this.f26149K) && TextUtils.isEmpty(this.f26147J)) {
            return false;
        }
        int i = this.f26133C;
        return i == 2 || i == 5;
    }

    /* JADX INFO: renamed from: n0 */
    private boolean m24230n0() {
        return this.f26205s == EnumC6486p7.RENDER_UNIFIED || !TextUtils.isEmpty(this.f26200p0);
    }

    /* JADX INFO: renamed from: r0 */
    private void m24231r0() {
    }

    /* JADX INFO: renamed from: A */
    public String m24232A() {
        return this.f26172b0;
    }

    /* JADX INFO: renamed from: B */
    public String m24233B() {
        return this.f26141G;
    }

    /* JADX INFO: renamed from: C */
    public C6442nj m24234C() {
        return this.f26220z0;
    }

    /* JADX INFO: renamed from: D */
    public int m24235D() {
        return this.f26207t;
    }

    /* JADX INFO: renamed from: E */
    public String m24236E() {
        return this.f26186i0;
    }

    /* JADX INFO: renamed from: F */
    public int m24237F() {
        return this.f26133C;
    }

    /* JADX INFO: renamed from: G */
    public String m24238G() {
        return this.f26170a0;
    }

    /* JADX INFO: renamed from: H */
    public String m24239H() {
        return this.f26188j0;
    }

    /* JADX INFO: renamed from: I */
    public e m24240I() {
        return this.f26187j;
    }

    /* JADX INFO: renamed from: J */
    public String m24241J() {
        return this.f26203r;
    }

    /* JADX INFO: renamed from: K */
    public EnumC6486p7 m24242K() {
        return this.f26205s;
    }

    /* JADX INFO: renamed from: L */
    public int m24243L() {
        return this.f26179f;
    }

    /* JADX INFO: renamed from: M */
    public int m24244M() {
        return this.f26177e;
    }

    /* JADX INFO: renamed from: N */
    public String m24245N() {
        AbstractC6776y1.b bVar = this.f26164V;
        if (bVar == null) {
            return null;
        }
        return bVar.m25848r();
    }

    /* JADX INFO: renamed from: O */
    public String m24246O() {
        AbstractC6776y1.b bVar = this.f26164V;
        if (bVar == null) {
            return null;
        }
        return bVar.m25850s();
    }

    /* JADX INFO: renamed from: P */
    public InterfaceC6497pi m24247P() {
        return this.f26206s0;
    }

    /* JADX INFO: renamed from: Q */
    public C6532qp m24248Q() {
        return this.f26146I0;
    }

    /* JADX INFO: renamed from: R */
    public C6442nj m24249R() {
        try {
            C6442nj c6442nj = this.f26218y0;
            if (c6442nj != null) {
                String strM23363g = c6442nj.m23363g();
                if (TextUtils.isEmpty(strM23363g)) {
                    EnumC6691wh enumC6691wh = this.f26167Y;
                    if (enumC6691wh == EnumC6691wh.NEW_SPLASH || enumC6691wh == EnumC6691wh.NATIVE) {
                        strM23363g = m24241J();
                    } else if (enumC6691wh == EnumC6691wh.INTERSTITIAL) {
                        strM23363g = m24236E();
                    } else if (enumC6691wh == EnumC6691wh.REWARDEDVIDEO) {
                        strM23363g = m24239H();
                    } else if (enumC6691wh == EnumC6691wh.SPLASHUNIFIED) {
                        strM23363g = m24283d0();
                    }
                }
                this.f26218y0.m23355c(strM23363g);
            }
            return this.f26218y0;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: S */
    public C6823zk m24250S() {
        return this.f26130A0;
    }

    /* JADX INFO: renamed from: T */
    public String m24251T() {
        return this.f26202q0;
    }

    /* JADX INFO: renamed from: U */
    public String m24252U() {
        return this.f26137E;
    }

    /* JADX INFO: renamed from: V */
    public String m24253V() {
        int i = this.f26210u0;
        return i > 0 ? String.valueOf(i) : this.f26191l;
    }

    /* JADX INFO: renamed from: W */
    public String m24254W() {
        return this.f26198o0;
    }

    /* JADX INFO: renamed from: X */
    public C6373lm m24255X() {
        return this.f26196n0;
    }

    /* JADX INFO: renamed from: Y */
    public Map m24256Y() {
        if (this.f26195n == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("forceUnreal", Boolean.valueOf(this.f26195n.m25963c()));
        if (this.f26195n.m25961b() > 0.0d) {
            map.put("maxAcc", Double.valueOf(this.f26195n.m25961b()));
        }
        if (this.f26195n.m25958a() > 0.0d) {
            map.put("angle", Double.valueOf(this.f26195n.m25958a()));
        }
        return map;
    }

    /* JADX INFO: renamed from: Z */
    public String m24257Z() {
        return this.f26180f0;
    }

    /* JADX INFO: renamed from: a */
    public void m24267a(Map map) {
    }

    /* JADX INFO: renamed from: a0 */
    public int m24269a0() {
        return this.f26154M0;
    }

    /* JADX INFO: renamed from: b0 */
    public String m24275b0() {
        return this.f26200p0;
    }

    /* JADX INFO: renamed from: c */
    public void m24278c(boolean z) {
    }

    /* JADX INFO: renamed from: c0 */
    public String m24279c0() {
        return this.f26178e0;
    }

    /* JADX INFO: renamed from: d0 */
    public String m24283d0() {
        return this.f26192l0;
    }

    /* JADX INFO: renamed from: e0 */
    public int m24287e0() {
        return this.f26184h0;
    }

    /* JADX INFO: renamed from: f0 */
    public String m24290f0() {
        return this.f26182g0;
    }

    /* JADX INFO: renamed from: g */
    public EnumC6330k7 m24291g() {
        return this.f26169a;
    }

    /* JADX INFO: renamed from: h */
    public e m24292h() {
        return this.f26185i;
    }

    /* JADX INFO: renamed from: h0 */
    public boolean m24293h0() {
        return this.f26175d;
    }

    /* JADX INFO: renamed from: i */
    public String m24294i() {
        return this.f26204r0;
    }

    /* JADX INFO: renamed from: i0 */
    public boolean m24295i0() {
        return this.f26159Q;
    }

    /* JADX INFO: renamed from: j */
    public String m24296j() {
        return this.f26135D;
    }

    /* JADX INFO: renamed from: j0 */
    public boolean m24297j0() {
        return TextUtils.isEmpty(this.f26172b0) && m24229l0() && m24228k0();
    }

    /* JADX INFO: renamed from: k */
    public String m24298k() {
        return this.f26145I;
    }

    /* JADX INFO: renamed from: l */
    public String m24299l() {
        return this.f26141G;
    }

    /* JADX INFO: renamed from: m */
    public String m24300m() {
        return this.f26190k0;
    }

    /* JADX INFO: renamed from: m0 */
    public boolean m24301m0() {
        return this.f26173c;
    }

    /* JADX INFO: renamed from: n */
    public String m24302n() {
        return this.f26147J;
    }

    /* JADX INFO: renamed from: o */
    public String m24303o() {
        return this.f26149K;
    }

    /* JADX INFO: renamed from: o0 */
    public boolean m24304o0() {
        return System.currentTimeMillis() < this.f26209u;
    }

    /* JADX INFO: renamed from: p */
    public String m24305p() {
        return this.f26151L;
    }

    /* JADX INFO: renamed from: p0 */
    public boolean m24306p0() {
        return !TextUtils.isEmpty(this.f26182g0);
    }

    /* JADX INFO: renamed from: q */
    public String m24307q() {
        return this.f26143H;
    }

    /* JADX INFO: renamed from: q0 */
    public boolean m24308q0() {
        return this.f26162T == 1;
    }

    /* JADX INFO: renamed from: r */
    public String m24309r() {
        return this.f26155N;
    }

    /* JADX INFO: renamed from: s */
    public String m24310s() {
        try {
            JSONObject jSONObject = new JSONObject();
            AbstractC6776y1.g gVar = this.f26197o;
            if (gVar != null) {
                jSONObject.put("raiseSortPrice", gVar.m25978e());
                jSONObject.put("effectRate", this.f26197o.m25973c());
                jSONObject.put("auctionType", this.f26197o.m25967a());
                jSONObject.put("isLastLook", this.f26197o.m25976d());
                jSONObject.put("winPriceMin", this.f26197o.m25980g());
                jSONObject.put("winPriceMax", this.f26197o.m25979f());
                jSONObject.put("customData", this.f26197o.m25970b());
            } else {
                jSONObject.put("raiseSortPrice", -1);
                jSONObject.put("effectRate", -1);
                jSONObject.put("auctionType", -1);
                jSONObject.put("isLastLook", -1);
                jSONObject.put("winPriceMin", "");
                jSONObject.put("winPriceMax", "");
                jSONObject.put("customData", "");
            }
            try {
                int i = this.f26212v0;
                if (i > 0) {
                    jSONObject.put("secondPrice", i);
                } else if (!TextUtils.isEmpty(this.f26199p)) {
                    jSONObject.put("secondPrice", Integer.parseInt(this.f26199p));
                }
            } catch (NumberFormatException | JSONException unused) {
            }
            return AbstractC6270i2.m21992b(AbstractC6634ug.m24738a(), AbstractC6682w8.m25260a(jSONObject.toString()));
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    public C6779y4 m24311t() {
        return this.f26144H0;
    }

    /* JADX INFO: renamed from: u */
    public int m24312u() {
        return this.f26152L0;
    }

    /* JADX INFO: renamed from: v */
    public List m24313v() {
        return this.f26138E0;
    }

    /* JADX INFO: renamed from: w */
    public C6217g5 m24314w() {
        C6551rh c6551rhM21448e;
        try {
            C6217g5 c6217g5 = this.f26150K0;
            if (c6217g5 != null && (c6551rhM21448e = c6217g5.m21448e()) != null) {
                int iM24177b = c6551rhM21448e.m24177b();
                int iM24181d = c6551rhM21448e.m24181d();
                if (iM24177b == 0 && iM24181d == 0) {
                    c6551rhM21448e.m24178b(2);
                    this.f26150K0.m21441a(c6551rhM21448e);
                }
            }
            return this.f26150K0;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: x */
    public int m24315x() {
        return this.f26156N0;
    }

    /* JADX INFO: renamed from: y */
    public C6205fl m24316y() {
        return this.f26136D0;
    }

    /* JADX INFO: renamed from: z */
    public Map m24317z() {
        if (this.f26163U == null) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            if (this.f26163U.m26119d() > 0.0d) {
                map.put("maxAcc", Double.valueOf(this.f26163U.m26119d()));
            }
            if (this.f26163U.m26112a() > 0.0d) {
                map.put("angle", Double.valueOf(this.f26163U.m26112a()));
            }
            if (this.f26163U.m26117c() > 0.0d) {
                map.put("duration", Double.valueOf(this.f26163U.m26117c()));
            }
            if (!TextUtils.isEmpty(this.f26163U.m26115b())) {
                map.put("direction", this.f26163U.m26115b());
            }
            return map;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m24220c(AbstractC6776y1.i iVar) {
        if (iVar.m26006b() > 0) {
            AbstractC6776y1.j jVar = (AbstractC6776y1.j) iVar.m26002a().get(0);
            this.f26169a = jVar.m26031c();
            this.f26171b = jVar.m26051r();
            this.f26173c = jVar.m26047n();
            this.f26175d = jVar.m26037e();
            this.f26177e = jVar.m26046m();
            this.f26179f = jVar.m26045l();
            this.f26181g = jVar.m26039f();
            List listM26027b = jVar.m26027b();
            this.f26208t0 = listM26027b;
            if (listM26027b != null && listM26027b.size() > 0) {
                this.f26191l = ((AbstractC6776y1.d) this.f26208t0.get(0)).m25950s();
                this.f26199p = ((AbstractC6776y1.d) this.f26208t0.get(0)).m25953v();
                this.f26166X = ((AbstractC6776y1.d) this.f26208t0.get(0)).m25923b();
                this.f26207t = ((AbstractC6776y1.d) this.f26208t0.get(0)).m25943l();
                this.f26209u = (iVar.m26010d() / C11367C.MICROS_PER_SECOND) + ((long) (this.f26207t * 1000));
                this.f26198o0 = ((AbstractC6776y1.d) this.f26208t0.get(0)).m25951t();
                this.f26202q0 = ((AbstractC6776y1.d) this.f26208t0.get(0)).m25949r();
                this.f26204r0 = ((AbstractC6776y1.d) this.f26208t0.get(0)).m25933e();
            }
            this.f26197o = jVar.m26034d();
            this.f26144H0 = jVar.m26040g();
            this.f26150K0 = jVar.m26041h();
            this.f26154M0 = jVar.m26053t();
            if (jVar.m26011a() > 0) {
                int i = 0;
                for (AbstractC6776y1.d dVar : jVar.m26027b()) {
                    if (i == 0) {
                        this.f26166X = dVar.m25923b();
                        AbstractC6440nh.m23342a("BeiZisAd", "mAdid = " + this.f26166X);
                    }
                    if (dVar.m25931d() <= 0 || dVar.m25928c().get(0) == null) {
                        AbstractC6776y1.c cVarM25907a = dVar.m25907a();
                        if (cVarM25907a != null) {
                            if (cVarM25907a.m25900b() != null) {
                                this.f26185i.m24323a(cVarM25907a.m25900b());
                                this.f26185i.m24320a(e.f26228c);
                            } else {
                                this.f26185i.m24323a(cVarM25907a.m25898a());
                                this.f26185i.m24320a(e.f26229d);
                            }
                            if (cVarM25907a.m25904d() != null) {
                                this.f26187j.m24323a(cVarM25907a.m25904d());
                                this.f26187j.m24320a(e.f26228c);
                            } else {
                                this.f26187j.m24323a(cVarM25907a.m25902c());
                                this.f26187j.m24320a(e.f26229d);
                            }
                        }
                        if (dVar.m25941j() > 0) {
                            for (AbstractC6776y1.a aVar : dVar.m25942k()) {
                                this.f26205s = aVar.m25804c();
                                this.f26200p0 = aVar.m25805d();
                                m24214b(aVar.m25805d());
                                if (aVar.m25803b() > 0) {
                                    if (this.f26205s == EnumC6486p7.RENDER_VIDEO) {
                                        this.f26182g0 = ((AbstractC6776y1.f) aVar.m25799a().get(0)).m25964a();
                                    } else {
                                        this.f26203r = ((AbstractC6776y1.f) aVar.m25799a().get(0)).m25964a();
                                    }
                                }
                            }
                        }
                        if (dVar.m25944m() != null) {
                            AbstractC6776y1.b bVarM25944m = dVar.m25944m();
                            m24207a(bVarM25944m);
                            this.f26170a0 = bVarM25944m.m25844p();
                            this.f26174c0 = bVarM25944m.m25852u();
                            if (this.f26167Y == EnumC6691wh.REWARDEDVIDEO) {
                                this.f26172b0 = bVarM25944m.m25834k();
                            } else {
                                this.f26172b0 = Uri.decode(bVarM25944m.m25834k());
                            }
                        }
                        AbstractC6776y1.e eVarM25954w = dVar.m25954w();
                        if (eVarM25954w != null) {
                            this.f26195n.m25960a(eVarM25954w.m25963c());
                            this.f26195n.m25962b(eVarM25954w.m25961b());
                            this.f26195n.m25959a(eVarM25954w.m25958a());
                        }
                        this.f26163U = dVar.m25940i();
                        this.f26218y0 = dVar.m25946o();
                        this.f26130A0 = dVar.m25948q();
                        this.f26132B0 = dVar.m25945n();
                        this.f26136D0 = dVar.m25939h();
                        this.f26138E0 = dVar.m25935f();
                        this.f26148J0 = dVar.m25947p();
                        this.f26156N0 = dVar.m25937g();
                    }
                    i++;
                    if (!TextUtils.isEmpty(this.f26203r) || !TextUtils.isEmpty(this.f26182g0) || m24230n0()) {
                        break;
                    }
                }
            }
        }
        if (TextUtils.isEmpty(this.f26203r) && TextUtils.isEmpty(this.f26182g0) && !m24230n0()) {
            return false;
        }
        this.f26176d0 = true;
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m24273b(boolean z) {
        this.f26193m = z;
    }

    /* JADX INFO: renamed from: a */
    private void m24207a(AbstractC6776y1.b bVar) {
        this.f26164V = bVar;
        this.f26165W = bVar.m25853v();
        this.f26131B = bVar.m25838m();
        this.f26133C = bVar.m25840n();
        this.f26135D = bVar.m25806a();
        this.f26137E = bVar.m25851t();
        this.f26139F = bVar.m25814b();
        this.f26141G = bVar.m25820d();
        if (TextUtils.isEmpty(this.f26137E)) {
            this.f26137E = "lance";
        }
        if (TextUtils.isEmpty(this.f26135D)) {
            this.f26135D = "BeiZi";
        }
        if (TextUtils.isEmpty(this.f26139F)) {
            this.f26139F = "Ad Download";
        }
        this.f26143H = bVar.m25830i();
        this.f26145I = bVar.m25817c();
        this.f26147J = bVar.m25824f();
        this.f26149K = bVar.m25826g();
        this.f26151L = bVar.m25828h();
        this.f26153M = bVar.m25822e();
        this.f26155N = bVar.m25832j();
        AbstractC6776y1.b.a aVarM25836l = bVar.m25836l();
        this.f26158P = aVarM25836l;
        if (aVarM25836l != null) {
            if (aVarM25836l.m25855a() == 1) {
                this.f26159Q = true;
            }
            if (this.f26158P.m25857b() == 1) {
                this.f26160R = true;
            }
            this.f26162T = this.f26158P.m25859c();
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m24217b(AbstractC6776y1.i iVar) {
        if (iVar.m26006b() > 0) {
            AbstractC6776y1.j jVar = (AbstractC6776y1.j) iVar.m26002a().get(0);
            this.f26169a = jVar.m26031c();
            this.f26171b = jVar.m26051r();
            this.f26208t0 = jVar.m26027b();
            this.f26173c = jVar.m26047n();
            this.f26175d = jVar.m26037e();
            this.f26177e = jVar.m26046m();
            this.f26179f = jVar.m26045l();
            this.f26181g = jVar.m26039f();
            this.f26210u0 = jVar.m26054u();
            this.f26212v0 = jVar.m26055v();
            this.f26218y0 = jVar.m26049p();
            this.f26130A0 = jVar.m26050q();
            this.f26134C0 = jVar.m26056w();
            this.f26197o = jVar.m26034d();
            this.f26144H0 = jVar.m26040g();
            this.f26146I0 = jVar.m26048o();
            this.f26150K0 = jVar.m26041h();
            this.f26154M0 = jVar.m26053t();
            List list = this.f26208t0;
            if (list != null && list.size() > 0) {
                Collections.sort(this.f26208t0, new a());
                Iterator it = this.f26208t0.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    AbstractC6776y1.d dVar = (AbstractC6776y1.d) it.next();
                    int iM25956y = dVar.m25956y();
                    if (iM25956y == 0) {
                        this.f26214w0 = iM25956y;
                        this.f26191l = dVar.m25950s();
                        this.f26199p = dVar.m25953v();
                        this.f26166X = dVar.m25923b();
                        this.f26207t = dVar.m25943l();
                        this.f26209u = (iVar.m26010d() / C11367C.MICROS_PER_SECOND) + ((long) (this.f26207t * 1000));
                        this.f26198o0 = dVar.m25951t();
                        this.f26202q0 = dVar.m25949r();
                        this.f26204r0 = dVar.m25933e();
                        if (dVar.m25941j() >= 0) {
                            for (AbstractC6776y1.a aVar : dVar.m25942k()) {
                                if (aVar.m25804c() == EnumC6486p7.RENDER_JSON || aVar.m25804c() == EnumC6486p7.RENDER_UNIFIED) {
                                    try {
                                        AbstractC6776y1.c cVarM25907a = dVar.m25907a();
                                        if (cVarM25907a != null) {
                                            if (cVarM25907a.m25900b() != null) {
                                                this.f26185i.m24323a(cVarM25907a.m25900b());
                                                this.f26185i.m24320a(e.f26228c);
                                            } else {
                                                this.f26185i.m24323a(cVarM25907a.m25898a());
                                                this.f26185i.m24320a(e.f26229d);
                                            }
                                            if (cVarM25907a.m25904d() != null) {
                                                this.f26187j.m24323a(cVarM25907a.m25904d());
                                                this.f26187j.m24320a(e.f26228c);
                                            } else {
                                                this.f26187j.m24323a(cVarM25907a.m25902c());
                                                this.f26187j.m24320a(e.f26229d);
                                            }
                                        }
                                        this.f26205s = aVar.m25804c();
                                        this.f26200p0 = aVar.m25805d();
                                        C6132d4 c6132d4M20536a = C6132d4.m20536a(new JSONObject(aVar.m25805d()));
                                        this.f26206s0 = c6132d4M20536a;
                                        c6132d4M20536a.m20584a(m24240I());
                                        this.f26206s0.m20597b(m24292h());
                                        this.f26203r = this.f26206s0.getImageUrl();
                                        if (dVar.m25944m() != null) {
                                            m24207a(dVar.m25944m());
                                            AbstractC6776y1.b bVarM25944m = dVar.m25944m();
                                            this.f26170a0 = bVarM25944m.m25844p();
                                            this.f26172b0 = bVarM25944m.m25834k();
                                            this.f26174c0 = bVarM25944m.m25852u();
                                            this.f26206s0.m20602c(!AbstractC6586so.m24531b(this.f26170a0) ? this.f26170a0 : this.f26174c0);
                                            this.f26206s0.m20605d(this.f26172b0);
                                            this.f26206s0.m20586a(dVar.m25944m());
                                            List listM25853v = bVarM25944m.m25853v();
                                            if (listM25853v != null && listM25853v.size() > 0) {
                                                for (int i = 0; i < listM25853v.size(); i++) {
                                                    String strM25981a = ((AbstractC6776y1.h) listM25853v.get(i)).m25981a();
                                                    if (!TextUtils.isEmpty(strM25981a)) {
                                                        this.f26206s0.m20589a(strM25981a);
                                                    }
                                                    String strM25993g = ((AbstractC6776y1.h) listM25853v.get(i)).m25993g();
                                                    if (!TextUtils.isEmpty(strM25993g)) {
                                                        this.f26206s0.m20598b(strM25993g);
                                                    }
                                                }
                                            }
                                        }
                                        AbstractC6776y1.e eVarM25954w = dVar.m25954w();
                                        if (eVarM25954w != null) {
                                            this.f26195n.m25960a(eVarM25954w.m25963c());
                                            this.f26195n.m25962b(eVarM25954w.m25961b());
                                            this.f26195n.m25959a(eVarM25954w.m25958a());
                                        }
                                        if (this.f26163U == null) {
                                            this.f26163U = dVar.m25940i();
                                        }
                                        if (this.f26218y0 == null) {
                                            this.f26218y0 = dVar.m25946o();
                                        }
                                        if (this.f26130A0 == null) {
                                            this.f26130A0 = dVar.m25948q();
                                        }
                                        if (this.f26132B0 == null) {
                                            this.f26132B0 = dVar.m25945n();
                                        }
                                        this.f26148J0 = dVar.m25947p();
                                        C6132d4 c6132d4 = this.f26206s0;
                                        if (c6132d4 != null) {
                                            c6132d4.m20582a(m24249R());
                                            this.f26206s0.m20583a(this.f26132B0);
                                            this.f26206s0.m20590a(this.f26208t0);
                                            this.f26206s0.m20581a(this.f26134C0);
                                            this.f26206s0.m20599b(this.f26173c);
                                            this.f26206s0.m20585a(this.f26148J0);
                                            this.f26206s0.m20580a(this.f26150K0);
                                        }
                                        this.f26156N0 = dVar.m25937g();
                                    } catch (JSONException unused) {
                                    }
                                    if (this.f26206s0 != null || m24230n0()) {
                                        this.f26176d0 = true;
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public void m24289f(View view, String str) {
        List listM25853v;
        String strM25993g;
        int i = this.f26183h;
        if (i <= 0) {
            this.f26183h = i + 1;
            AbstractC6776y1.b bVar = this.f26164V;
            if (bVar == null || (listM25853v = bVar.m25853v()) == null) {
                return;
            }
            for (int i2 = 0; i2 < listM25853v.size(); i2++) {
                AbstractC6776y1.h hVar = (AbstractC6776y1.h) listM25853v.get(i2);
                if (hVar != null && !TextUtils.isEmpty(hVar.m25993g()) && view != null) {
                    if (!TextUtils.isEmpty(str)) {
                        strM25993g = hVar.m25993g().replace("__REQUESTUUID__", str);
                    } else {
                        strM25993g = hVar.m25993g();
                    }
                    if (!TextUtils.isEmpty(this.f26201q)) {
                        strM25993g = strM25993g.replace(AbstractC6771xo.f27600a, this.f26201q);
                    }
                    if (this.f26211v) {
                        strM25993g = strM25993g.replace(AbstractC6771xo.f27601b, "1");
                    }
                    new AsyncTaskC6273i5(AbstractC6586so.m24526a(0, view, strM25993g)).executeOnExecutor(C6750x3.m25674c().m25680g(), new Void[0]);
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public String m24280d() {
        return this.f26194m0;
    }

    /* JADX INFO: renamed from: d */
    public void m24282d(boolean z) {
        this.f26211v = z;
    }

    /* JADX INFO: renamed from: d */
    private boolean m24222d(AbstractC6776y1.i iVar) {
        if (iVar.m26006b() > 0) {
            AbstractC6776y1.j jVar = (AbstractC6776y1.j) iVar.m26002a().get(0);
            this.f26169a = jVar.m26031c();
            this.f26171b = jVar.m26051r();
            this.f26173c = jVar.m26047n();
            this.f26175d = jVar.m26037e();
            this.f26177e = jVar.m26046m();
            this.f26179f = jVar.m26045l();
            this.f26181g = jVar.m26039f();
            this.f26208t0 = jVar.m26027b();
            this.f26210u0 = jVar.m26054u();
            this.f26212v0 = jVar.m26055v();
            if (jVar.m26052s() != null) {
                this.f26196n0 = jVar.m26052s();
                this.f26163U = jVar.m26042i();
                this.f26218y0 = jVar.m26049p();
                this.f26220z0 = jVar.m26043j();
                this.f26130A0 = jVar.m26050q();
                this.f26132B0 = jVar.m26044k();
            }
            List list = this.f26208t0;
            if (list != null && list.size() > 0) {
                Collections.sort(this.f26208t0, new c());
                for (AbstractC6776y1.d dVar : this.f26208t0) {
                    int iM25956y = dVar.m25956y();
                    if (iM25956y == 0 || iM25956y == 1) {
                        this.f26214w0 = iM25956y;
                        this.f26191l = dVar.m25950s();
                        this.f26199p = dVar.m25953v();
                        this.f26166X = dVar.m25923b();
                        this.f26207t = dVar.m25943l();
                        this.f26209u = (iVar.m26010d() / C11367C.MICROS_PER_SECOND) + ((long) (this.f26207t * 1000));
                        this.f26198o0 = dVar.m25951t();
                        this.f26202q0 = dVar.m25949r();
                        this.f26204r0 = dVar.m25933e();
                        if (dVar.m25931d() <= 0 || dVar.m25928c().get(0) == null) {
                            AbstractC6776y1.c cVarM25907a = dVar.m25907a();
                            if (cVarM25907a != null) {
                                if (cVarM25907a.m25900b() != null) {
                                    this.f26185i.m24323a(cVarM25907a.m25900b());
                                    this.f26185i.m24320a(e.f26228c);
                                } else {
                                    this.f26185i.m24323a(cVarM25907a.m25898a());
                                    this.f26185i.m24320a(e.f26229d);
                                }
                                if (cVarM25907a.m25904d() != null) {
                                    this.f26187j.m24323a(cVarM25907a.m25904d());
                                    this.f26187j.m24320a(e.f26228c);
                                } else {
                                    this.f26187j.m24323a(cVarM25907a.m25902c());
                                    this.f26187j.m24320a(e.f26229d);
                                }
                            }
                            if (dVar.m25941j() > 0) {
                                for (AbstractC6776y1.a aVar : dVar.m25942k()) {
                                    this.f26205s = aVar.m25804c();
                                    this.f26200p0 = aVar.m25805d();
                                    m24209a(aVar.m25805d());
                                }
                            }
                            if (dVar.m25944m() != null) {
                                AbstractC6776y1.b bVarM25944m = dVar.m25944m();
                                m24207a(bVarM25944m);
                                this.f26170a0 = bVarM25944m.m25844p();
                                this.f26174c0 = bVarM25944m.m25852u();
                                if (this.f26167Y == EnumC6691wh.REWARDEDVIDEO) {
                                    this.f26172b0 = bVarM25944m.m25834k();
                                } else {
                                    this.f26172b0 = Uri.decode(bVarM25944m.m25834k());
                                }
                            }
                            AbstractC6776y1.e eVarM25954w = dVar.m25954w();
                            if (eVarM25954w != null) {
                                this.f26195n.m25960a(eVarM25954w.m25963c());
                                this.f26195n.m25962b(eVarM25954w.m25961b());
                                this.f26195n.m25959a(eVarM25954w.m25958a());
                            }
                            if (this.f26163U == null) {
                                this.f26163U = dVar.m25940i();
                            }
                            if (this.f26196n0 == null) {
                                this.f26196n0 = dVar.m25952u();
                            }
                            if (this.f26218y0 == null) {
                                this.f26218y0 = dVar.m25946o();
                            }
                            if (this.f26130A0 == null) {
                                this.f26130A0 = dVar.m25948q();
                            }
                            if (this.f26132B0 == null) {
                                this.f26132B0 = dVar.m25945n();
                            }
                            this.f26148J0 = dVar.m25947p();
                            this.f26156N0 = dVar.m25937g();
                        }
                    }
                }
            }
            this.f26197o = jVar.m26034d();
            this.f26144H0 = jVar.m26040g();
            this.f26150K0 = jVar.m26041h();
            this.f26154M0 = jVar.m26053t();
        }
        if (TextUtils.isEmpty(this.f26182g0) && TextUtils.isEmpty(this.f26188j0) && !m24230n0()) {
            return false;
        }
        this.f26176d0 = true;
        return true;
    }

    /* JADX INFO: renamed from: f */
    private boolean m24226f(Context context) {
        AbstractC6776y1.b bVar = this.f26164V;
        if (bVar == null) {
            return false;
        }
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (bVar.m25842o() == 0) {
            return false;
        }
        String strM25848r = this.f26164V.m25848r();
        String strM25850s = this.f26164V.m25850s();
        String strM25846q = this.f26164V.m25846q();
        if (!TextUtils.isEmpty(strM25848r) && !TextUtils.isEmpty(strM25850s)) {
            return AbstractC6349kq.m22622a(context, strM25848r, strM25850s, strM25846q);
        }
        String strM25854w = this.f26164V.m25854w();
        if (!TextUtils.isEmpty(strM25854w)) {
            return AbstractC6349kq.m22621a(context, strM25854w);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m24212a(AbstractC6776y1.i iVar) {
        return iVar.m26008c() == 0;
    }

    /* JADX INFO: renamed from: a */
    public void m24263a(View view, String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7) {
        Context context;
        AbstractC6776y1.b.C25948b c25948b;
        AbstractC6776y1.b.C25948b c25948b2;
        View rootView;
        String strM24538a;
        AbstractC6440nh.m23342a("BeiZisAd", "handleClick========" + z);
        if (!z && this.f26164V != null && this.f26165W != null) {
            for (int i = 0; i < this.f26165W.size(); i++) {
                AbstractC6776y1.h hVar = (AbstractC6776y1.h) this.f26165W.get(i);
                if (hVar != null && !TextUtils.isEmpty(hVar.m25981a())) {
                    if (!TextUtils.isEmpty(str7)) {
                        strM24538a = AbstractC6587sp.m24538a(hVar.m25981a(), str, str2, str3, str4, str5, str6, "").replace("__REQUESTUUID__", str7);
                    } else {
                        strM24538a = AbstractC6587sp.m24538a(hVar.m25981a(), str, str2, str3, str4, str5, str6, "");
                    }
                    if (this.f26211v) {
                        strM24538a = strM24538a.replace(AbstractC6771xo.f27601b, "1");
                    }
                    new AsyncTaskC6273i5(AbstractC6586so.m24527a(view, strM24538a)).executeOnExecutor(C6750x3.m25674c().m25680g(), new Void[0]);
                }
            }
            this.f26165W = null;
        }
        if (m24227g0()) {
            return;
        }
        AbstractC6440nh.m23342a("BeiZisAd", "mDeepLinkUrl:" + this.f26172b0 + ",appDownloadURL = " + this.f26141G + ",mLandingPageUrl = " + this.f26170a0);
        if (view != null) {
            try {
                context = view.getContext();
            } catch (Exception unused) {
                context = null;
            }
        } else {
            context = null;
        }
        try {
            if (!(context instanceof Activity) && view != null && view.getRootView() != null && (rootView = view.getRootView()) != null) {
                context = rootView.getContext();
            }
        } catch (Exception unused2) {
        }
        if (context == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.f26172b0)) {
            try {
                boolean z2 = AbstractC6578sg.m24490a(context, this.f26172b0) || AbstractC6108c8.m20425a(context, this.f26137E) || this.f26172b0.startsWith("hwpps://landingpage") || this.f26172b0.startsWith(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK) || this.f26172b0.startsWith("hap://");
                if (z2 && (c25948b2 = this.f26131B) != null) {
                    List listM25871f = c25948b2.m25871f();
                    this.f26131B.m25876h(null);
                    AbstractC6177em.m21088a(listM25871f);
                }
                this.f26216x0 = true;
                m24221d(context);
                if (!z2 && (c25948b = this.f26131B) != null) {
                    List listM25873g = c25948b.m25873g();
                    this.f26131B.m25878i(null);
                    AbstractC6177em.m21088a(listM25873g);
                }
                AbstractC6776y1.b.C25948b c25948b3 = this.f26131B;
                if (c25948b3 != null) {
                    List listM25867d = c25948b3.m25867d();
                    this.f26131B.m25872f(null);
                    AbstractC6177em.m21088a(listM25867d);
                    return;
                }
                return;
            } catch (Exception unused3) {
                this.f26216x0 = false;
                AbstractC6776y1.b.C25948b c25948b4 = this.f26131B;
                if (c25948b4 != null) {
                    List listM25865c = c25948b4.m25865c();
                    this.f26131B.m25870e(null);
                    AbstractC6177em.m21088a(listM25865c);
                }
                m24203a(context);
                return;
            }
        }
        m24203a(context);
    }

    /* JADX INFO: renamed from: f */
    public int m24288f() {
        return this.f26214w0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m24223e(Context context) {
        if (context == null) {
            return;
        }
        if (m24226f(context)) {
            AbstractC6776y1.b.C25948b c25948b = this.f26131B;
            if (c25948b != null) {
                List listM25875h = c25948b.m25875h();
                this.f26131B.m25882k(null);
                AbstractC6177em.m21088a(listM25875h);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(this.f26170a0) || !this.f26170a0.startsWith("http")) {
            return;
        }
        try {
            if (this.f26189k) {
                Intent intent = new Intent(context, (Class<?>) BeiZiLandingPageActivity.class);
                Bundle bundle = new Bundle();
                bundle.putBoolean("isRedirectionCanJump", this.f26159Q);
                bundle.putBoolean("isDownload", m24229l0());
                if (!TextUtils.isEmpty(this.f26172b0)) {
                    boolean z = true;
                    if (this.f26162T != 1) {
                        z = false;
                    }
                    bundle.putBoolean("webDeepLink", z);
                    bundle.putString("deeplinkUrl", this.f26172b0);
                }
                if (!TextUtils.isEmpty(this.f26170a0)) {
                    bundle.putString("landingPageUrl", this.f26170a0);
                }
                AbstractC6776y1.b.C25948b c25948b2 = this.f26131B;
                if (c25948b2 != null) {
                    bundle.putSerializable("followTrackExt", c25948b2);
                }
                C6524qh c6524qh = this.f26132B0;
                if (c6524qh != null) {
                    bundle.putSerializable("lpOptimizeModule", c6524qh);
                }
                intent.putExtra("data", bundle);
                intent.setFlags(268435456);
                context.startActivity(intent);
                return;
            }
            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(Uri.decode(this.f26170a0)));
            intent2.addFlags(268435456);
            context.startActivity(intent2);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public String m24276c() {
        return this.f26166X;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m24218c(Context context) {
        Intent uri;
        if (context == null) {
            return;
        }
        Uri uri2 = Uri.parse(this.f26172b0);
        if (uri2.getScheme() != null && uri2.getScheme().equals("bzopen") && !TextUtils.isEmpty(uri2.getHost()) && uri2.getPathSegments().size() > 0) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.MAIN");
            intent.setFlags(268435456);
            intent.addCategory("android.intent.category.LAUNCHER");
            String queryParameter = uri2.getQueryParameter("flags");
            if (!TextUtils.isEmpty(queryParameter)) {
                try {
                    if (!queryParameter.startsWith("0x") && !queryParameter.startsWith("0X")) {
                        intent.setFlags(Integer.parseInt(queryParameter));
                    } else {
                        intent.setFlags(Integer.parseInt(queryParameter.substring(2), 16));
                    }
                } catch (Exception unused) {
                }
            }
            intent.setComponent(new ComponentName(uri2.getHost(), uri2.getPathSegments().get(0)));
            String queryParameter2 = uri2.getQueryParameter("rect");
            if (!TextUtils.isEmpty(queryParameter2)) {
                try {
                    String[] strArrSplit = queryParameter2.split(SymbolExpUtil.SYMBOL_COLON);
                    if (strArrSplit.length == 4) {
                        Rect rect = new Rect();
                        rect.set(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), Integer.parseInt(strArrSplit[3]));
                        intent.setSourceBounds(rect);
                    }
                } catch (Exception unused2) {
                }
            }
            context.startActivity(intent);
            return;
        }
        if (this.f26172b0.startsWith("hwpps://landingpage")) {
            Intent intent2 = new Intent();
            intent2.setData(uri2);
            intent2.addFlags(268435456);
            context.startActivity(intent2);
            return;
        }
        if (this.f26172b0.startsWith(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK)) {
            try {
                uri = Intent.parseUri(this.f26172b0, 1);
                try {
                    uri.addFlags(268435456);
                } catch (Exception unused3) {
                }
            } catch (Exception unused4) {
                uri = null;
            }
            context.startActivity(uri);
            return;
        }
        Intent intent3 = new Intent("android.intent.action.VIEW", uri2);
        intent3.addFlags(805339136);
        context.startActivity(intent3);
    }

    /* JADX INFO: renamed from: b */
    public boolean m24274b() {
        return this.f26176d0;
    }

    /* JADX INFO: renamed from: b */
    private void m24214b(String str) {
        JSONArray jSONArrayM23989a;
        JSONArray jSONArrayM23989a2;
        try {
            if (!TextUtils.isEmpty(str) && str.startsWith("{")) {
                JSONObject jSONObject = new JSONObject(str);
                this.f26178e0 = AbstractC6523qg.m23993e(jSONObject, "Headline");
                this.f26180f0 = AbstractC6523qg.m23993e(jSONObject, "Body");
                this.f26190k0 = AbstractC6523qg.m23993e(jSONObject, "AppIcon");
                this.f26186i0 = AbstractC6523qg.m23993e(jSONObject, "Image");
                this.f26182g0 = AbstractC6523qg.m23993e(jSONObject, "videoUrl");
                this.f26188j0 = AbstractC6523qg.m23993e(jSONObject, "lauchImageUrl");
                if (TextUtils.isEmpty(this.f26186i0) && (jSONArrayM23989a2 = AbstractC6523qg.m23989a(jSONObject, "Images")) != null && jSONArrayM23989a2.length() > 0) {
                    this.f26186i0 = (String) jSONArrayM23989a2.get(0);
                }
                if (TextUtils.isEmpty(this.f26182g0) && (jSONArrayM23989a = AbstractC6523qg.m23989a(jSONObject, "Videos")) != null && jSONArrayM23989a.length() > 0) {
                    this.f26182g0 = (String) jSONArrayM23989a.get(0);
                }
                if (jSONObject.has("apkFileMD5")) {
                    this.f26157O = AbstractC6523qg.m23993e(jSONObject, "apkFileMD5");
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m24281d(View view, String str) {
        AbstractC6776y1.d dVarM24258a;
        AbstractC6776y1.b bVarM25944m;
        List listM25853v;
        String strM25991f;
        if (this.f26219z || this.f26164V == null || (dVarM24258a = m24258a(0)) == null || (bVarM25944m = dVarM24258a.m25944m()) == null || (listM25853v = bVarM25944m.m25853v()) == null) {
            return;
        }
        this.f26219z = true;
        for (int i = 0; i < listM25853v.size(); i++) {
            AbstractC6776y1.h hVar = (AbstractC6776y1.h) listM25853v.get(i);
            if (hVar != null && !TextUtils.isEmpty(hVar.m25991f()) && view != null) {
                if (!TextUtils.isEmpty(str)) {
                    strM25991f = hVar.m25991f().replace("__REQUESTUUID__", str);
                } else {
                    strM25991f = hVar.m25991f();
                }
                if (this.f26211v) {
                    strM25991f = strM25991f.replace(AbstractC6771xo.f27601b, "1");
                }
                new AsyncTaskC6273i5(AbstractC6586so.m24526a(0, view, strM25991f)).executeOnExecutor(C6750x3.m25674c().m25680g(), new Void[0]);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m24285e(View view, String str) {
        AbstractC6776y1.d dVarM24258a;
        AbstractC6776y1.b bVarM25944m;
        List listM25853v;
        String strM25985c;
        if (this.f26213w || this.f26164V == null || (dVarM24258a = m24258a(0)) == null || (bVarM25944m = dVarM24258a.m25944m()) == null || (listM25853v = bVarM25944m.m25853v()) == null) {
            return;
        }
        this.f26213w = true;
        for (int i = 0; i < listM25853v.size(); i++) {
            AbstractC6776y1.h hVar = (AbstractC6776y1.h) listM25853v.get(i);
            if (hVar != null && !TextUtils.isEmpty(hVar.m25985c()) && view != null) {
                if (!TextUtils.isEmpty(str)) {
                    strM25985c = hVar.m25985c().replace("__REQUESTUUID__", str);
                } else {
                    strM25985c = hVar.m25985c();
                }
                if (this.f26211v) {
                    strM25985c = strM25985c.replace(AbstractC6771xo.f27601b, "1");
                }
                new AsyncTaskC6273i5(AbstractC6586so.m24526a(0, view, strM25985c)).executeOnExecutor(C6750x3.m25674c().m25680g(), new Void[0]);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m24272b(Map map) {
        Object obj;
        if (map == null) {
            return;
        }
        try {
            if (map.containsKey("auctionExt") && (obj = map.get("auctionExt")) != null) {
                if (obj instanceof String) {
                    this.f26201q = (String) obj;
                }
                if (TextUtils.isEmpty(this.f26201q)) {
                    return;
                }
                String strM21992b = AbstractC6270i2.m21992b(AbstractC6634ug.m24738a(), this.f26201q);
                this.f26201q = strM21992b;
                this.f26201q = Uri.encode(strM21992b);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public void m24277c(View view, String str) {
        AbstractC6776y1.d dVarM24258a;
        AbstractC6776y1.b bVarM25944m;
        List listM25853v;
        String strM25989e;
        if (this.f26217y || this.f26164V == null || (dVarM24258a = m24258a(0)) == null || (bVarM25944m = dVarM24258a.m25944m()) == null || (listM25853v = bVarM25944m.m25853v()) == null) {
            return;
        }
        this.f26217y = true;
        for (int i = 0; i < listM25853v.size(); i++) {
            AbstractC6776y1.h hVar = (AbstractC6776y1.h) listM25853v.get(i);
            if (hVar != null && !TextUtils.isEmpty(hVar.m25989e()) && view != null) {
                if (!TextUtils.isEmpty(str)) {
                    strM25989e = hVar.m25989e().replace("__REQUESTUUID__", str);
                } else {
                    strM25989e = hVar.m25989e();
                }
                if (this.f26211v) {
                    strM25989e = strM25989e.replace(AbstractC6771xo.f27601b, "1");
                }
                new AsyncTaskC6273i5(AbstractC6586so.m24526a(0, view, strM25989e)).executeOnExecutor(C6750x3.m25674c().m25680g(), new Void[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m24203a(Context context) {
        try {
            if (m24229l0() && m24228k0()) {
                int i = this.f26133C;
                if (i == 2) {
                    if (AbstractC6108c8.m20425a(context, this.f26137E)) {
                        AbstractC6108c8.m20429b(context, this.f26137E);
                        AbstractC6776y1.b.C25948b c25948b = this.f26131B;
                        if (c25948b != null) {
                            List listM25877i = c25948b.m25877i();
                            this.f26131B.m25883l(null);
                            AbstractC6177em.m21088a(listM25877i);
                            return;
                        }
                        return;
                    }
                    m24204a(context, 1);
                    return;
                }
                if (i == 5) {
                    if (AbstractC6578sg.m24490a(context, this.f26141G)) {
                        if (!this.f26160R && this.f26161S != 0) {
                            m24204a(context, 2);
                            return;
                        }
                        m24210a(this.f26141G, context);
                        AbstractC6776y1.b.C25948b c25948b2 = this.f26131B;
                        if (c25948b2 != null) {
                            List listM25877i2 = c25948b2.m25877i();
                            this.f26131B.m25883l(null);
                            AbstractC6177em.m21088a(listM25877i2);
                            return;
                        }
                        return;
                    }
                    m24223e(context);
                    return;
                }
                return;
            }
            m24223e(context);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public void m24271b(View view, String str) {
        AbstractC6776y1.d dVarM24258a;
        AbstractC6776y1.b bVarM25944m;
        List listM25853v;
        String strM25987d;
        if (this.f26215x || this.f26164V == null || (dVarM24258a = m24258a(0)) == null || (bVarM25944m = dVarM24258a.m25944m()) == null || (listM25853v = bVarM25944m.m25853v()) == null) {
            return;
        }
        this.f26215x = true;
        for (int i = 0; i < listM25853v.size(); i++) {
            AbstractC6776y1.h hVar = (AbstractC6776y1.h) listM25853v.get(i);
            if (hVar != null && !TextUtils.isEmpty(hVar.m25987d()) && view != null) {
                if (!TextUtils.isEmpty(str)) {
                    strM25987d = hVar.m25987d().replace("__REQUESTUUID__", str);
                } else {
                    strM25987d = hVar.m25987d();
                }
                if (this.f26211v) {
                    strM25987d = strM25987d.replace(AbstractC6771xo.f27601b, "1");
                }
                new AsyncTaskC6273i5(AbstractC6586so.m24526a(0, view, strM25987d)).executeOnExecutor(C6750x3.m25674c().m25680g(), new Void[0]);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public List m24284e() {
        return this.f26208t0;
    }

    /* JADX INFO: renamed from: e */
    public void m24286e(boolean z) {
        this.f26140F0 = z;
    }

    /* JADX INFO: renamed from: b */
    private boolean m24215b(Context context) {
        try {
            C6767xk c6767xk = this.f26148J0;
            if (c6767xk == null) {
                return false;
            }
            String strM25736c = c6767xk.m25736c();
            String strM25734b = this.f26148J0.m25734b();
            int iM25731a = this.f26148J0.m25731a();
            if (TextUtils.isEmpty(strM25736c) || TextUtils.isEmpty(strM25734b) || !C6076b4.m20076j().m20099p()) {
                return false;
            }
            String strM21993a = AbstractC6271i3.m21993a(strM25736c);
            if (TextUtils.isEmpty(strM21993a)) {
                return false;
            }
            new C6118ci().m20454a(this.f26172b0, strM21993a, strM25734b, new d(iM25731a, context));
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m24204a(Context context, int i) {
        try {
            File fileM20433f = AbstractC6108c8.m20433f(context);
            String absolutePath = "";
            if (fileM20433f != null) {
                absolutePath = fileM20433f.getAbsolutePath();
            }
            String str = this.f26141G;
            String str2 = this.f26137E + ".apk";
            String str3 = this.f26137E;
            ApkBean apkBean = new ApkBean(str, str2, str3, absolutePath, this.f26135D, this.f26139F, context.getPackageName() + ".bz.fileprovider", this.f26131B, this.f26143H, this.f26145I, this.f26147J, this.f26149K, this.f26151L, this.f26153M, this.f26155N);
            apkBean.setFileMD5(this.f26157O);
            Bundle bundle = new Bundle();
            bundle.putSerializable("apkBean", apkBean);
            bundle.putInt("type", i);
            bundle.putBoolean("isCanJump", this.f26159Q);
            bundle.putBoolean("isDownload", m24229l0());
            if (i == 2) {
                AbstractC6776y1.b.C25948b c25948b = this.f26131B;
                if (c25948b != null) {
                    bundle.putStringArrayList("openList", (ArrayList) c25948b.m25877i());
                }
                bundle.putString("landingPageUrl", this.f26170a0);
            }
            if (!TextUtils.isEmpty(this.f26172b0)) {
                bundle.putString("deeplinkUrl", this.f26172b0);
                bundle.putInt("webDeepLink", this.f26162T);
            }
            Serializable serializable = this.f26132B0;
            if (serializable != null) {
                bundle.putSerializable("lpOptimizeModule", serializable);
            }
            Intent intent = new Intent(context, (Class<?>) BeiZiDownloadDialogActivity.class);
            intent.putExtra("data", bundle);
            intent.setFlags(268435456);
            context.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public void m24270b(int i) {
        this.f26152L0 = i;
    }

    /* JADX INFO: renamed from: a */
    private void m24210a(String str, Context context) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.setFlags(268435456);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24261a(View view, C6245h5 c6245h5, String str, String str2, boolean z, String str3, int i) {
        Context context;
        AbstractC6776y1.b.C25948b c25948b;
        AbstractC6776y1.b.C25948b c25948b2;
        String strM24537a;
        AbstractC6440nh.m23342a("BeiZisAd", "handleClick========" + z);
        this.f26161S = i;
        if (!z && this.f26164V != null && this.f26165W != null) {
            for (int i2 = 0; i2 < this.f26165W.size(); i2++) {
                AbstractC6776y1.h hVar = (AbstractC6776y1.h) this.f26165W.get(i2);
                if (hVar != null && !TextUtils.isEmpty(hVar.m25981a())) {
                    if (!TextUtils.isEmpty(str3)) {
                        strM24537a = AbstractC6587sp.m24537a(hVar.m25981a(), c6245h5, str, str2, "", i).replace("__REQUESTUUID__", str3);
                    } else {
                        strM24537a = AbstractC6587sp.m24537a(hVar.m25981a(), c6245h5, str, str2, "", i);
                    }
                    if (this.f26211v) {
                        strM24537a = strM24537a.replace(AbstractC6771xo.f27601b, "1");
                    }
                    new AsyncTaskC6273i5(AbstractC6586so.m24527a(view, strM24537a)).executeOnExecutor(C6750x3.m25674c().m25680g(), new Void[0]);
                }
            }
            this.f26165W = null;
        }
        if (m24227g0()) {
            return;
        }
        AbstractC6440nh.m23342a("BeiZisAd", "mDeepLinkUrl:" + this.f26172b0 + ",appDownloadURL = " + this.f26141G + ",mLandingPageUrl = " + this.f26170a0);
        if (view != null) {
            try {
                context = view.getContext();
            } catch (Exception unused) {
                context = null;
            }
        } else {
            context = null;
        }
        try {
            AbstractC6440nh.m23342a("BeiZisAd", "context:" + context + "; flag =" + (context instanceof Activity));
            if (!(context instanceof Activity) && view != null && view.getRootView() != null) {
                View rootView = view.getRootView();
                if (rootView != null) {
                    context = rootView.getContext();
                }
                AbstractC6440nh.m23342a("BeiZisAd", " rootView context:" + context + "; flag =" + (context instanceof Activity));
            }
        } catch (Exception unused2) {
        }
        if (context == null) {
            return;
        }
        if (this.f26205s == EnumC6486p7.RENDER_UNIFIED && this.f26140F0) {
            try {
                if (TextUtils.isEmpty(this.f26142G0)) {
                    this.f26142G0 = AbstractC6586so.m24525a();
                }
                C6248h8.m21784a().m21785a(this.f26131B, this.f26142G0);
                Intent intent = new Intent(context, (Class<?>) BeiZiLandingActivity.class);
                intent.setFlags(268435456);
                Bundle bundle = new Bundle();
                bundle.putString("requestUUID", this.f26142G0);
                bundle.putBoolean("isRedirectionCanJump", this.f26159Q);
                bundle.putBoolean("isDownload", m24229l0());
                if (!TextUtils.isEmpty(this.f26172b0)) {
                    bundle.putBoolean("webDeepLink", this.f26162T == 1);
                    bundle.putString("deeplinkUrl", this.f26172b0);
                }
                if (!TextUtils.isEmpty(this.f26170a0)) {
                    bundle.putString("landingPageUrl", this.f26170a0);
                }
                AbstractC6776y1.b.C25948b c25948b3 = this.f26131B;
                if (c25948b3 != null) {
                    bundle.putSerializable("followTrackExt", c25948b3);
                }
                C6524qh c6524qh = this.f26132B0;
                if (c6524qh != null) {
                    bundle.putSerializable("lpOptimizeModule", c6524qh);
                }
                bundle.putString("apkName", this.f26135D);
                bundle.putString("appDeveloper", this.f26145I);
                bundle.putString("appVersion", this.f26143H);
                bundle.putString("appPrivacyUrl", this.f26151L);
                bundle.putString("appintro", this.f26155N);
                bundle.putString("appPermissionsUrl", this.f26149K);
                bundle.putString("appPermissionsDesc", this.f26147J);
                bundle.putInt("interactType", this.f26133C);
                bundle.putString("appDownloadURL", this.f26141G);
                bundle.putString("packageName", this.f26137E);
                bundle.putString("appDesc", this.f26139F);
                bundle.putString("appIconURL", this.f26153M);
                bundle.putBoolean("isCloseConfirmDialog", this.f26160R);
                AbstractC6776y1.b bVar = this.f26164V;
                if (bVar != null && bVar.m25842o() == 1) {
                    bundle.putInt("isMiniProgram", this.f26164V.m25842o());
                    bundle.putString("miniProgramId", this.f26164V.m25848r());
                    bundle.putString("miniProgramPath", this.f26164V.m25850s());
                    bundle.putString("miniProgramExt", this.f26164V.m25846q());
                    bundle.putString("wechat_canvas", this.f26164V.m25854w());
                }
                C6767xk c6767xk = this.f26148J0;
                if (c6767xk != null) {
                    bundle.putString("tokenInfo", c6767xk.m25736c());
                    bundle.putString("oppoReqId", this.f26148J0.m25734b());
                }
                intent.putExtra("data", bundle);
                context.startActivity(intent);
                return;
            } catch (Exception unused3) {
                return;
            }
        }
        if (!TextUtils.isEmpty(this.f26172b0)) {
            try {
                boolean z2 = AbstractC6578sg.m24490a(context, this.f26172b0) || AbstractC6108c8.m20425a(context, this.f26137E) || this.f26172b0.startsWith("hwpps://landingpage") || this.f26172b0.startsWith(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK) || this.f26172b0.startsWith("hap://");
                this.f26216x0 = true;
                m24221d(context);
                if (z2 && (c25948b2 = this.f26131B) != null) {
                    List listM25871f = c25948b2.m25871f();
                    this.f26131B.m25876h(null);
                    AbstractC6177em.m21088a(listM25871f);
                }
                if (!z2 && (c25948b = this.f26131B) != null) {
                    List listM25873g = c25948b.m25873g();
                    this.f26131B.m25878i(null);
                    AbstractC6177em.m21088a(listM25873g);
                }
                AbstractC6776y1.b.C25948b c25948b4 = this.f26131B;
                if (c25948b4 != null) {
                    List listM25867d = c25948b4.m25867d();
                    this.f26131B.m25872f(null);
                    AbstractC6177em.m21088a(listM25867d);
                    return;
                }
                return;
            } catch (Exception unused4) {
                this.f26216x0 = false;
                AbstractC6776y1.b.C25948b c25948b5 = this.f26131B;
                if (c25948b5 != null) {
                    List listM25865c = c25948b5.m25865c();
                    this.f26131B.m25870e(null);
                    AbstractC6177em.m21088a(listM25865c);
                }
                m24203a(context);
                return;
            }
        }
        m24203a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m24206a(AbstractC6776y1.a aVar) {
        List listM25799a;
        AbstractC6776y1.f fVar;
        if (aVar == null) {
            return;
        }
        try {
            if (aVar.m25804c() == EnumC6486p7.RENDER_PIC && (listM25799a = aVar.m25799a()) != null && listM25799a.size() != 0 && (fVar = (AbstractC6776y1.f) listM25799a.get(0)) != null) {
                this.f26192l0 = fVar.m25964a();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m24209a(String str) {
        try {
            if (!TextUtils.isEmpty(str) && str.startsWith("{")) {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("title")) {
                    this.f26178e0 = AbstractC6523qg.m23993e(jSONObject, "title");
                }
                if (jSONObject.has("desc")) {
                    this.f26180f0 = AbstractC6523qg.m23993e(jSONObject, "desc");
                }
                if (jSONObject.has("appIcon")) {
                    this.f26190k0 = AbstractC6523qg.m23993e(jSONObject, "appIcon");
                }
                if (jSONObject.has("lauchImageUrl")) {
                    this.f26188j0 = AbstractC6523qg.m23993e(jSONObject, "lauchImageUrl");
                }
                if (jSONObject.has("videoUrl")) {
                    this.f26182g0 = AbstractC6523qg.m23993e(jSONObject, "videoUrl");
                }
                if (jSONObject.has("videoTime")) {
                    this.f26184h0 = AbstractC6523qg.m23991c(jSONObject, "videoTime");
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24262a(View view, String str) {
        AbstractC6776y1.d dVarM24258a;
        AbstractC6776y1.b bVarM25944m;
        List listM25853v;
        String strM25983b;
        if (this.f26129A || this.f26164V == null || (dVarM24258a = m24258a(0)) == null || (bVarM25944m = dVarM24258a.m25944m()) == null || (listM25853v = bVarM25944m.m25853v()) == null) {
            return;
        }
        this.f26129A = true;
        for (int i = 0; i < listM25853v.size(); i++) {
            AbstractC6776y1.h hVar = (AbstractC6776y1.h) listM25853v.get(i);
            if (hVar != null && !TextUtils.isEmpty(hVar.m25983b()) && view != null) {
                if (!TextUtils.isEmpty(str)) {
                    strM25983b = hVar.m25983b().replace("__REQUESTUUID__", str);
                } else {
                    strM25983b = hVar.m25983b();
                }
                if (this.f26211v) {
                    strM25983b = strM25983b.replace(AbstractC6771xo.f27601b, "1");
                }
                new AsyncTaskC6273i5(AbstractC6586so.m24526a(0, view, strM25983b)).executeOnExecutor(C6750x3.m25674c().m25680g(), new Void[0]);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24268a(boolean z) {
        try {
            this.f26216x0 = z;
            C6132d4 c6132d4 = this.f26206s0;
            if (c6132d4 != null) {
                c6132d4.m20591a(z);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24260a(View view, C6245h5 c6245h5, String str, String str2, String str3, int i) {
        String strM24537a;
        try {
            this.f26161S = i;
            if (this.f26164V == null || this.f26165W == null) {
                return;
            }
            for (int i2 = 0; i2 < this.f26165W.size(); i2++) {
                AbstractC6776y1.h hVar = (AbstractC6776y1.h) this.f26165W.get(i2);
                if (hVar != null && !TextUtils.isEmpty(hVar.m25981a())) {
                    if (!TextUtils.isEmpty(str3)) {
                        strM24537a = AbstractC6587sp.m24537a(hVar.m25981a(), c6245h5, str, str2, "", i).replace("__REQUESTUUID__", str3);
                    } else {
                        strM24537a = AbstractC6587sp.m24537a(hVar.m25981a(), c6245h5, str, str2, "", i);
                    }
                    if (this.f26211v) {
                        strM24537a = strM24537a.replace(AbstractC6771xo.f27601b, "1");
                    }
                    new AsyncTaskC6273i5(AbstractC6586so.m24527a(view, strM24537a)).executeOnExecutor(C6750x3.m25674c().m25680g(), new Void[0]);
                }
            }
            this.f26165W = null;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24265a(AbstractC6776y1.d dVar, View view, String str) {
        AbstractC6776y1.b bVarM25944m;
        String strM25993g;
        if (dVar == null || (bVarM25944m = dVar.m25944m()) == null) {
            return;
        }
        dVar.m25927b(true);
        List listM25853v = bVarM25944m.m25853v();
        if (listM25853v != null) {
            for (int i = 0; i < listM25853v.size(); i++) {
                AbstractC6776y1.h hVar = (AbstractC6776y1.h) listM25853v.get(i);
                if (hVar != null && !TextUtils.isEmpty(hVar.m25993g()) && view != null) {
                    if (!TextUtils.isEmpty(str)) {
                        strM25993g = hVar.m25993g().replace("__REQUESTUUID__", str);
                    } else {
                        strM25993g = hVar.m25993g();
                    }
                    if (!TextUtils.isEmpty(this.f26201q)) {
                        strM25993g = strM25993g.replace(AbstractC6771xo.f27600a, this.f26201q);
                    }
                    if (this.f26211v) {
                        strM25993g = strM25993g.replace(AbstractC6771xo.f27601b, "1");
                    }
                    new AsyncTaskC6273i5(AbstractC6586so.m24526a(0, view, strM25993g)).executeOnExecutor(C6750x3.m25674c().m25680g(), new Void[0]);
                }
                hVar.m25997j(null);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24264a(AbstractC6776y1.d dVar, View view, C6245h5 c6245h5, String str, String str2, boolean z, String str3, int i) {
        String strM24537a;
        m24208a(dVar);
        AbstractC6776y1.b bVarM25944m = dVar.m25944m();
        if (bVarM25944m == null) {
            return;
        }
        dVar.m25922a(true);
        List listM25853v = bVarM25944m.m25853v();
        if (listM25853v != null) {
            for (int i2 = 0; i2 < listM25853v.size(); i2++) {
                AbstractC6776y1.h hVar = (AbstractC6776y1.h) listM25853v.get(i2);
                if (hVar != null && !TextUtils.isEmpty(hVar.m25981a())) {
                    if (!TextUtils.isEmpty(str3)) {
                        strM24537a = AbstractC6587sp.m24537a(hVar.m25981a(), c6245h5, str, str2, "", i).replace("__REQUESTUUID__", str3);
                    } else {
                        strM24537a = AbstractC6587sp.m24537a(hVar.m25981a(), c6245h5, str, str2, "", i);
                    }
                    if (this.f26211v) {
                        strM24537a = strM24537a.replace(AbstractC6771xo.f27601b, "1");
                    }
                    new AsyncTaskC6273i5(AbstractC6586so.m24527a(view, strM24537a)).executeOnExecutor(C6750x3.m25674c().m25680g(), new Void[0]);
                }
                hVar.m25982a(null);
            }
        }
        m24261a(view, c6245h5, str, str2, z, str3, i);
    }

    /* JADX INFO: renamed from: a */
    private void m24208a(AbstractC6776y1.d dVar) {
        if (dVar == null) {
            return;
        }
        AbstractC6776y1.b bVarM25944m = dVar.m25944m();
        if (bVarM25944m != null) {
            m24207a(bVarM25944m);
            this.f26170a0 = bVarM25944m.m25844p();
            this.f26174c0 = bVarM25944m.m25852u();
            if (this.f26167Y == EnumC6691wh.REWARDEDVIDEO) {
                this.f26172b0 = bVarM25944m.m25834k();
            } else {
                this.f26172b0 = Uri.decode(bVarM25944m.m25834k());
            }
        }
        this.f26148J0 = null;
        this.f26148J0 = dVar.m25947p();
    }

    /* JADX INFO: renamed from: a */
    public AbstractC6776y1.d m24258a(int i) {
        List list = this.f26208t0;
        if (list != null && !list.isEmpty()) {
            for (AbstractC6776y1.d dVar : this.f26208t0) {
                if (dVar.m25956y() == i) {
                    return dVar;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m24266a(String str, String str2, String str3) {
        try {
            C6373lm c6373lm = this.f26196n0;
            if (c6373lm == null) {
                return;
            }
            String strM22832l = c6373lm.m22832l();
            if (TextUtils.isEmpty(strM22832l)) {
                return;
            }
            this.f26196n0.m22813a((String) null);
            if (!TextUtils.isEmpty(str)) {
                strM22832l = strM22832l.replace("__REQUESTUUID__", str);
            }
            if (strM22832l.contains(".UTC_TS.")) {
                strM22832l = strM22832l.replaceAll(".UTC_TS.", String.valueOf(System.currentTimeMillis()));
            }
            if (strM22832l.contains("__USER_ID__") && !TextUtils.isEmpty(str2)) {
                strM22832l = strM22832l.replace("__USER_ID__", str2);
            }
            if (strM22832l.contains("__USER_CUSTOM_DATA__") && !TextUtils.isEmpty(str3)) {
                strM22832l = strM22832l.replace("__USER_CUSTOM_DATA__", Uri.encode(str3));
            }
            new AsyncTaskC6273i5(strM22832l).executeOnExecutor(C6750x3.m25674c().m25680g(), new Void[0]);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24259a() {
        C6248h8.m21784a().m21786a(this.f26142G0);
    }
}
