package com.smartdigimkt.p1327g;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Pair;
import android.util.TypedValue;
import com.smartdigimkt.p1321f.C17834p;
import com.smartdigimkt.p1325f3.C17868d;
import com.smartdigimkt.p1331g3.C17983g;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1343i3.C18076e;
import com.smartdigimkt.p1379o3.InterfaceC18412b;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1435x3.C19202e;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.g.o */
/* JADX INFO: loaded from: classes6.dex */
public final class C17889o {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f66120e = 0;

    /* JADX INFO: renamed from: a */
    public final Context f66121a;

    /* JADX INFO: renamed from: b */
    public final C17983g f66122b;

    /* JADX INFO: renamed from: c */
    public final C19202e f66123c = C19202e.m78157a();

    /* JADX INFO: renamed from: d */
    public final ConcurrentHashMap f66124d = new ConcurrentHashMap();

    public C17889o(Context context, C17983g c17983g) {
        this.f66121a = context;
        this.f66122b = c17983g;
    }

    /* JADX INFO: renamed from: a */
    public static C18076e m76849a(C17889o c17889o, C17892r c17892r) {
        c17889o.getClass();
        C18076e c18076e = new C18076e();
        c18076e.f66962a = c17892r.f66152o;
        c18076e.f66963b = c17892r.f66151n;
        c18076e.f66964c = c17892r.f66138a;
        c18076e.f66965d = c17892r.f66143f;
        c18076e.f66966e = c17892r.f66139b;
        c18076e.f66967f = c17892r.f66142e;
        c18076e.f66968g = c17892r.f66140c;
        InterfaceC18412b interfaceC18412b = c17892r.f66150m;
        if (interfaceC18412b != null) {
            c18076e.f66969h = interfaceC18412b.getClass().getName();
        }
        c18076e.f66970i = c17892r.f66153p ? 1 : 0;
        c18076e.f66971j = c17892r.f66155r;
        c18076e.f66972k = c17892r.f66154q;
        AbstractC18074c abstractC18074c = c17892r.f66147j;
        if (abstractC18074c != null) {
            c18076e.f66978q = abstractC18074c.f66773e;
            c18076e.f66980s = abstractC18074c.mo76847e();
            c18076e.f66950B = abstractC18074c.f66746H;
            if (abstractC18074c instanceof AbstractC18079h) {
                AbstractC18079h abstractC18079h = (AbstractC18079h) abstractC18074c;
                c18076e.f66981t = abstractC18079h.f67005j0;
                c18076e.f66982u = abstractC18079h.f67010o0;
            }
            c18076e.f66983v = abstractC18074c.f66771d;
            AbstractC18075d abstractC18075d = abstractC18074c.f66791w;
            if (abstractC18075d != null) {
                c18076e.f66973l = abstractC18075d.f66798B;
                c18076e.f66974m = abstractC18075d.f66801C;
                c18076e.f66975n = abstractC18075d.f66947z0;
                c18076e.f66976o = abstractC18075d.f66796A0;
                c18076e.f66977p = abstractC18075d.f66799B0;
                c18076e.f66961M = abstractC18075d.f66919q;
            }
        }
        c18076e.f66979r = c17892r.f66149l;
        c18076e.f66984w = c17892r.m76856a();
        c18076e.f66985x = c17892r.f66161x;
        c18076e.f66986y = c17892r.m76858b();
        c18076e.f66987z = c17892r.f66131A;
        c18076e.f66949A = c17892r.f66132B;
        c18076e.f66956H = c17892r.f66157t;
        c18076e.f66957I = c17892r.f66158u;
        c18076e.f66958J = c17892r.f66159v;
        c18076e.f66959K = c17892r.f66144g;
        c18076e.f66960L = c17892r.f66145h;
        c18076e.f66952D = c17892r.f66133C;
        c18076e.f66953E = c17892r.f66134D;
        if (TextUtils.isEmpty(c17892r.f66135E)) {
            c17892r.f66135E = "1";
        }
        c18076e.f66954F = c17892r.f66135E;
        c18076e.f66955G = c17892r.f66136F;
        c18076e.f66951C = c17892r.f66137G;
        return c18076e;
    }

    /* JADX INFO: renamed from: a */
    public static C17892r m76848a(C17889o c17889o, C18076e c18076e) {
        c17889o.getClass();
        C17892r c17892r = new C17892r();
        C17887m c17887m = new C17887m(c18076e);
        C17877d c17877d = new C17877d();
        c17892r.f66152o = c18076e.f66962a;
        c17892r.f66151n = c18076e.f66963b;
        c17892r.f66138a = c18076e.f66964c;
        String str = c18076e.f66965d;
        c17892r.f66143f = str;
        c17892r.f66139b = c18076e.f66966e;
        String str2 = c18076e.f66967f;
        c17892r.f66142e = str2;
        c17892r.f66140c = c18076e.f66968g;
        c17892r.f66153p = c18076e.f66970i == 1;
        c17892r.f66155r = c18076e.f66971j;
        c17892r.f66154q = c18076e.f66972k;
        c17892r.f66149l = c18076e.f66979r;
        c17892r.f66144g = c18076e.f66959K;
        c17892r.f66145h = c18076e.f66960L;
        c17892r.f66160w = c18076e.f66984w;
        c17892r.f66161x = c18076e.f66985x;
        c17892r.f66163z = c18076e.f66986y;
        c17892r.f66157t = c18076e.f66956H;
        c17892r.f66158u = c18076e.f66957I;
        c17892r.f66159v = c18076e.f66958J;
        c17892r.f66133C = c18076e.f66952D;
        c17892r.f66134D = c18076e.f66953E;
        c17892r.f66135E = c18076e.f66954F;
        c17892r.f66136F = c18076e.f66955G;
        c17892r.f66137G = c18076e.f66951C;
        long j = c18076e.f66987z;
        if (j > 0) {
            c17892r.f66131A = j;
        }
        long j2 = c18076e.f66949A;
        if (j2 > 0) {
            c17892r.f66132B = j2;
        }
        long j3 = j2 - j;
        if (j3 > 0) {
            c17892r.f66146i = j3;
        }
        c17877d.f66798B = c18076e.f66973l;
        c17877d.f66801C = c18076e.f66974m;
        c17877d.f66947z0 = c18076e.f66975n;
        c17877d.f66796A0 = c18076e.f66976o;
        c17877d.f66799B0 = c18076e.f66977p;
        c17877d.f66919q = c18076e.f66961M;
        c17887m.f66791w = c17877d;
        String str3 = c18076e.f66978q;
        c17887m.f66773e = str3;
        c17887m.f67005j0 = c18076e.f66981t;
        c17887m.f66781m = str2;
        c17887m.f66765a = str;
        c17887m.f67010o0 = c18076e.f66982u;
        c17887m.f66771d = c18076e.f66983v;
        c17892r.f66147j = c17887m;
        try {
            if (!TextUtils.isEmpty(str3)) {
                int iApplyDimension = (int) TypedValue.applyDimension(1, 50.0f, c17889o.f66121a.getResources().getDisplayMetrics());
                c17892r.f66141d = C18478m.m77456a(c17889o.f66121a).m77462b(new C18480o(1, c17887m.f66773e), iApplyDimension, iApplyDimension);
            }
            String str4 = c18076e.f66969h;
            if (!TextUtils.isEmpty(str4)) {
                c17892r.f66150m = (InterfaceC18412b) Class.forName(str4).newInstance();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        int i = c18076e.f66950B;
        if (i == 4) {
            AbstractC18074c abstractC18074c = c17892r.f66147j;
            if (abstractC18074c != null) {
                abstractC18074c.f66746H = 4;
            }
            c17892r.f66156s = EnumC17875c.LOADING;
        } else if (i == 5) {
            AbstractC18074c abstractC18074c2 = c17892r.f66147j;
            if (abstractC18074c2 != null) {
                abstractC18074c2.f66746H = 5;
            }
            c17892r.f66156s = EnumC17875c.FINISH;
        } else if (i == 6) {
            AbstractC18074c abstractC18074c3 = c17892r.f66147j;
            if (abstractC18074c3 != null) {
                abstractC18074c3.f66746H = 6;
            }
            c17892r.f66156s = EnumC17875c.FAIL;
        } else if (i == 2) {
            AbstractC18074c abstractC18074c4 = c17892r.f66147j;
            if (abstractC18074c4 != null) {
                abstractC18074c4.f66746H = 2;
            }
            c17892r.f66156s = EnumC17875c.INSTALLED;
        } else if (i == 7) {
            AbstractC18074c abstractC18074c5 = c17892r.f66147j;
            if (abstractC18074c5 != null) {
                abstractC18074c5.f66746H = 7;
            }
            c17892r.f66156s = EnumC17875c.PAUSE;
        }
        return c17892r;
    }

    /* JADX INFO: renamed from: a */
    public final void m76853a(String str, int i, boolean z) {
        ConcurrentHashMap concurrentHashMap = this.f66124d;
        if (concurrentHashMap != null) {
            concurrentHashMap.put(str, new Pair(Integer.valueOf(i), Boolean.valueOf(z)));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76850a(C17892r c17892r, C17834p c17834p) {
        ConcurrentHashMap concurrentHashMap;
        String str = c17892r.f66139b;
        if (TextUtils.isEmpty(str)) {
            c17834p.onCallback(c17892r);
            return;
        }
        Pair pair = (TextUtils.isEmpty(str) || (concurrentHashMap = this.f66124d) == null) ? null : (Pair) concurrentHashMap.get(str);
        if (pair != null) {
            c17892r.f66145h = ((Integer) pair.first).intValue();
            c17892r.f66163z = ((Boolean) pair.second).booleanValue();
            c17834p.onCallback(c17892r);
            return;
        }
        this.f66123c.m78164b(new RunnableC17883i(this, str, c17892r, c17834p));
    }

    /* JADX INFO: renamed from: a */
    public final void m76851a(C17892r c17892r, String str) {
        if (c17892r == null || this.f66121a == null) {
            return;
        }
        c17892r.f66136F = str;
        Intent intent = new Intent();
        intent.setAction(str);
        intent.setPackage(this.f66121a.getPackageName());
        intent.putExtra("receiver_extra_offer_id", c17892r.f66143f);
        intent.putExtra("receiver_extra_click_id", c17892r.f66151n);
        C17868d.m76841a(this.f66121a).m76842a(intent);
    }

    /* JADX INFO: renamed from: a */
    public final void m76852a(String str) {
        if (this.f66121a == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction("at_offer_action_5");
        intent.setPackage(this.f66121a.getPackageName());
        intent.putExtra("receiver_extra_offer_id", str);
        intent.putExtra("receiver_extra_click_id", "");
        C17868d.m76841a(this.f66121a).m76842a(intent);
    }
}
