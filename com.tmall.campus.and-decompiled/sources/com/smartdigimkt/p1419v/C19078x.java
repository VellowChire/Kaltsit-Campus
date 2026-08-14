package com.smartdigimkt.p1419v;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1316e1.C17787e;
import com.smartdigimkt.p1318e3.C17795b;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1337h3.C18019d;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1425w.C19127a;
import com.smartdigimkt.p1425w.C19131e;
import com.smartdigimkt.p1425w.C19133g;
import com.smartdigimkt.p1425w.C19137k;
import com.smartdigimkt.p1425w.C19140n;
import com.smartdigimkt.p1425w.C19141o;
import com.smartdigimkt.p1425w.C19142p;
import com.smartdigimkt.p1425w.C19144r;
import com.smartdigimkt.p1425w.C19145s;
import com.smartdigimkt.p1425w.C19146t;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1437y.AbstractC19210e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.taobao.android.ultron.datamodel.imp.DMRequester;
import com.tencent.p1478mm.opensdk.modelbase.BaseReq;
import com.tencent.p1478mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.p1478mm.opensdk.openapi.IWXAPI;
import java.lang.ref.WeakReference;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.smartdigimkt.v.x */
/* JADX INFO: loaded from: classes6.dex */
public final class C19078x {

    /* JADX INFO: renamed from: a */
    public final AbstractC18074c f70310a;

    /* JADX INFO: renamed from: b */
    public boolean f70311b = false;

    /* JADX INFO: renamed from: c */
    public final Context f70312c;

    /* JADX INFO: renamed from: d */
    public final C18016a f70313d;

    /* JADX INFO: renamed from: e */
    public final C19144r f70314e;

    /* JADX INFO: renamed from: f */
    public C19131e f70315f;

    /* JADX INFO: renamed from: g */
    public final C19141o f70316g;

    /* JADX INFO: renamed from: h */
    public final C19137k f70317h;

    /* JADX INFO: renamed from: i */
    public final C19133g f70318i;

    /* JADX INFO: renamed from: j */
    public final C19142p f70319j;

    /* JADX INFO: renamed from: k */
    public final C19146t f70320k;

    /* JADX INFO: renamed from: l */
    public final C19140n f70321l;

    /* JADX INFO: renamed from: m */
    public final boolean f70322m;

    /* JADX INFO: renamed from: n */
    public final C17795b f70323n;

    public C19078x(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, View view) {
        boolean z = false;
        this.f70322m = false;
        this.f70310a = abstractC18074c;
        this.f70313d = c18016a;
        Context applicationContext = context.getApplicationContext();
        this.f70312c = applicationContext;
        abstractC18074c.f66792x = c18016a.f66593f;
        C17787e c17787e = new C17787e();
        C19144r c19144r = new C19144r(abstractC18074c, c18016a);
        this.f70314e = c19144r;
        C19131e c19131e = new C19131e();
        this.f70315f = c19131e;
        C19127a c19127a = new C19127a();
        c19127a.f70448a = applicationContext;
        c19127a.f70449b = abstractC18074c;
        c19127a.f70450c = c18016a;
        c19127a.f70451d = c19144r;
        c19127a.f70452e = c19131e;
        c19127a.f70453f = c17787e;
        this.f70316g = new C19141o(c19127a);
        C19137k c19137k = new C19137k(c19127a);
        this.f70317h = c19137k;
        C19133g c19133g = new C19133g(c19127a);
        this.f70318i = c19133g;
        this.f70319j = new C19142p(c19127a);
        this.f70320k = new C19146t(c19127a);
        this.f70321l = new C19140n(c19127a);
        if (view != null) {
            c19137k.f70484j = new WeakReference(view);
        }
        c19137k.f70485k = c19133g;
        c19133g.f70475k = c19137k;
        C17795b c17795bM78226e = C19229g.m78213f().m78226e();
        this.f70323n = c17795bM78226e;
        if (c17795bM78226e != null && c17795bM78226e.m76780a()) {
            z = true;
        }
        this.f70322m = z;
    }

    /* JADX INFO: renamed from: a */
    public final void m77981a(C17639l c17639l) {
        if (this.f70311b) {
            return;
        }
        C19131e c19131e = this.f70315f;
        if (c19131e == null || !c19131e.f70467e.get()) {
            C19144r c19144r = this.f70314e;
            if (c19144r != null) {
                c19144r.f70495b = c17639l;
            }
            C19131e c19131e2 = this.f70315f;
            if (c19131e2 != null) {
                c19131e2.f70467e.set(true);
                c19131e2.f70464b = false;
                c19131e2.f70465c = false;
                c19131e2.f70466d = false;
            }
            C19202e.m78157a().m78165c(new RunnableC19073s(this, c17639l));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m77979a(C19078x c19078x, C17639l c17639l) {
        int i;
        int i2;
        int i3 = c19078x.f70313d.f66605r.f66922r;
        if (i3 != 0 && i3 == 2) {
            i = 1;
        } else {
            i = c19078x.f70317h.m78082b().f70499a ? 2 : 3;
        }
        if (i == 2 && ((i2 = c19078x.f70313d.f66605r.f66922r) == 0 || i2 == 1)) {
            C19131e c19131e = c19078x.f70315f;
            if (c19131e != null) {
                c19131e.mo77039c();
                return;
            }
            return;
        }
        if (!c17639l.f65422k && c19078x.f70322m && i != 2 && AbstractC19080z.m77989a(c19078x.f70310a, c19078x.f70313d.f66605r, c17639l, 4)) {
            c19078x.f70323n.openDataConfirmDialog(c19078x.f70312c, c19078x.f70310a, c19078x.f70313d, new C19075u(c19078x, i));
        } else {
            c19078x.m77980a(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009d A[PHI: r6
  0x009d: PHI (r6v3 com.smartdigimkt.w.s) = (r6v1 com.smartdigimkt.w.s), (r6v4 com.smartdigimkt.w.s), (r6v6 com.smartdigimkt.w.s), (r6v11 com.smartdigimkt.w.s) binds: [B:102:0x01b3, B:94:0x0190, B:88:0x017b, B:39:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m77980a(int i) {
        C19145s c19145sM78078a;
        C19145s c19145s;
        String str;
        C19145s c19145s2;
        int i2 = this.f70310a.f66783o;
        String strM78080b = this.f70318i.m78080b();
        if (i2 == 1) {
            c19145sM78083b = i != 2 ? this.f70319j.m78083b() : null;
            if (c19145sM78083b == null || !c19145sM78083b.f70499a) {
                c19145sM78078a = this.f70318i.m78078a(i, strM78080b);
            }
        } else if (i2 == 2 || i2 == 3) {
            c19145sM78078a = this.f70318i.m78078a(i, strM78080b);
        } else if (i2 == 4) {
            c19145sM78083b = i != 2 ? this.f70319j.m78083b() : null;
            if (c19145sM78083b == null || !c19145sM78083b.f70499a) {
                c19145sM78078a = this.f70318i.m78078a(i, strM78080b);
            }
        } else if (i2 == 6) {
            if (i != 2) {
                C19146t c19146t = this.f70320k;
                C19131e c19131e = c19146t.f70459f;
                if (c19131e != null) {
                    c19131e.mo77038b();
                    c19146t.f70459f.mo77035a();
                }
                AbstractC18074c abstractC18074c = c19146t.f70456c;
                C18016a c18016a = c19146t.f70457d;
                if (abstractC18074c != null && c18016a != null) {
                    C18019d c18019dM78312z = AbstractC19244h.m78312z();
                    boolean z = c18019dM78312z.f66618b == 1;
                    boolean z2 = c18019dM78312z.f66617a == 1;
                    String strM78253A = AbstractC19244h.m78253A();
                    if (TextUtils.isEmpty(strM78253A)) {
                        AbstractC19029h.m77943c(5, c18016a, abstractC18074c);
                    } else if (!z) {
                        AbstractC19029h.m77943c(3, c18016a, abstractC18074c);
                    } else if (!z2) {
                        AbstractC19029h.m77943c(1, c18016a, abstractC18074c);
                    } else {
                        String str2 = abstractC18074c.f66741C;
                        String str3 = abstractC18074c.f66742D;
                        if (TextUtils.isEmpty(str2)) {
                            AbstractC19029h.m77943c(4, c18016a, abstractC18074c);
                        } else {
                            try {
                                Object objM78258a = AbstractC19244h.m78258a(strM78253A);
                                Object objNewInstance = WXLaunchMiniProgram.Req.class.newInstance();
                                WXLaunchMiniProgram.Req.class.getField(DMRequester.KEY_USER_NAME).set(objNewInstance, str2);
                                if (!TextUtils.isEmpty(str3)) {
                                    WXLaunchMiniProgram.Req.class.getField(FileProvider.ATTR_PATH).set(objNewInstance, str3);
                                }
                                WXLaunchMiniProgram.Req.class.getField("miniprogramType").set(objNewInstance, WXLaunchMiniProgram.Req.class.getField("MINIPTOGRAM_TYPE_RELEASE").get(null));
                                IWXAPI.class.getMethod("sendReq", BaseReq.class).invoke(objM78258a, objNewInstance);
                                AbstractC19029h.m77943c(0, c18016a, abstractC18074c);
                                C19144r c19144r = c19146t.f70458e;
                                if (c19144r != null) {
                                    c19144r.m78084a();
                                }
                                C19131e c19131e2 = c19146t.f70459f;
                                if (c19131e2 != null) {
                                    c19131e2.mo77039c();
                                }
                                c19145s = new C19145s(true);
                            } catch (Throwable th) {
                                th.getMessage();
                                AbstractC19029h.m77943c(2, c18016a, abstractC18074c);
                                c19145s = new C19145s(false);
                            }
                            c19145sM78083b = c19145s;
                        }
                    }
                    c19145s = new C19145s(false);
                    c19145sM78083b = c19145s;
                } else {
                    c19145s = new C19145s(false);
                    c19145sM78083b = c19145s;
                }
            }
            if (c19145sM78083b == null || !c19145sM78083b.f70499a) {
                c19145sM78078a = this.f70318i.m78078a(i, strM78080b);
            }
        } else if (i2 != 7) {
            c19145sM78078a = this.f70318i.m78078a(i, strM78080b);
        } else {
            if (i != 2) {
                C19140n c19140n = this.f70321l;
                AbstractC18074c abstractC18074c2 = c19140n.f70456c;
                if (abstractC18074c2 == null) {
                    str = "";
                } else {
                    str = abstractC18074c2.f66764Z;
                }
                String str4 = str;
                if (TextUtils.isEmpty(str4)) {
                    c19145s2 = new C19145s(false);
                } else {
                    C19131e c19131e3 = c19140n.f70459f;
                    if (c19131e3 != null) {
                        c19131e3.mo77038b();
                        c19140n.f70459f.mo77035a();
                    }
                    if (AbstractC19210e.m78176a(c19140n.f70455b, c19140n.f70457d, c19140n.f70456c, str4).f70286a == 0) {
                        C19144r c19144r2 = c19140n.f70458e;
                        if (c19144r2 != null) {
                            c19144r2.m78084a();
                        }
                        C19131e c19131e4 = c19140n.f70459f;
                        if (c19131e4 != null) {
                            c19131e4.mo77039c();
                        }
                        AbstractC19029h.m77917a(c19140n.f70457d, c19140n.f70456c, str4, "1", 3, 0, "");
                        c19145s2 = new C19145s(true);
                    } else {
                        AbstractC19029h.m77917a(c19140n.f70457d, c19140n.f70456c, str4, "0", 3, 0, "");
                        c19145s2 = new C19145s(false);
                    }
                }
                c19145sM78083b = c19145s2;
            }
            c19145sM78078a = (c19145sM78083b == null || !c19145sM78083b.f70499a) ? this.f70318i.m78078a(i, strM78080b) : c19145sM78083b;
        }
        C19131e c19131e5 = this.f70315f;
        if (c19131e5 != null) {
            c19131e5.mo77039c();
        }
        if (c19145sM78078a.f70499a) {
            return;
        }
        C19202e.m78157a().m78162a(new RunnableC19076v());
    }
}
