package com.anythink.core.common;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.AdError;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p117d.InterfaceC4562l;
import com.anythink.core.common.p119f.C4580e;
import com.anythink.core.common.p119f.C4581f;
import com.anythink.core.common.p120g.C4598c;
import com.anythink.core.common.p121h.C4621at;
import com.anythink.core.common.p157m.AbstractC4877c;
import com.anythink.core.common.p186s.C5117b;
import com.anythink.core.common.p186s.InterfaceC5100a;
import com.anythink.core.common.p186s.p189b.C5120c;
import com.anythink.core.common.p186s.p189b.C5122e;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5173ad;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p215e.C5265d;
import com.anythink.core.p215e.C5269h;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5275n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.l */
/* JADX INFO: loaded from: classes2.dex */
public class C4820l {

    /* JADX INFO: renamed from: a */
    public static final String f14753a = "l";

    /* JADX INFO: renamed from: n */
    private static volatile C4820l f14754n;

    /* JADX INFO: renamed from: b */
    Context f14755b;

    /* JADX INFO: renamed from: e */
    List<C4621at> f14758e;

    /* JADX INFO: renamed from: f */
    Handler f14759f;

    /* JADX INFO: renamed from: h */
    long f14761h;

    /* JADX INFO: renamed from: j */
    long f14763j;

    /* JADX INFO: renamed from: l */
    boolean f14765l;

    /* JADX INFO: renamed from: c */
    String f14756c = C4570t.b.f11873s;

    /* JADX INFO: renamed from: d */
    String f14757d = "first_time";

    /* JADX INFO: renamed from: g */
    boolean f14760g = false;

    /* JADX INFO: renamed from: i */
    final long f14762i = C4559i.l.f11441c;

    /* JADX INFO: renamed from: k */
    AtomicBoolean f14764k = new AtomicBoolean(false);

    /* JADX INFO: renamed from: m */
    Runnable f14766m = new Runnable() { // from class: com.anythink.core.common.l.1
        @Override // java.lang.Runnable
        public final void run() {
            if (C4820l.this.f14764k.get()) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C4820l c4820l = C4820l.this;
                if (jElapsedRealtime < c4820l.f14763j) {
                    return;
                }
                final boolean z = c4820l.f14765l;
                c4820l.f14765l = false;
                c4820l.f14763j = SystemClock.elapsedRealtime() + C4820l.this.f14761h;
                new C5269h(C5265d.m15349a(), C4820l.this.f14758e).m15408a(new AbstractC4877c() { // from class: com.anythink.core.common.l.1.1
                    @Override // com.anythink.core.common.p157m.InterfaceC4915s
                    public final void onLoadFinish(int i, Object obj) {
                        C4820l.m11433a(C4820l.this, true, obj, z);
                    }

                    @Override // com.anythink.core.common.p157m.InterfaceC4915s
                    public final void onLoadError(int i, String str, AdError adError) {
                        C4820l.m11433a(C4820l.this, false, (Object) null, z);
                    }
                });
                C4820l c4820l2 = C4820l.this;
                c4820l2.f14759f.postDelayed(c4820l2.f14766m, c4820l2.f14761h);
            }
        }
    };

    /* JADX INFO: renamed from: a */
    public static C4820l m11425a(Context context) {
        if (f14754n == null) {
            synchronized (C4820l.class) {
                try {
                    if (f14754n == null) {
                        f14754n = new C4820l(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f14754n;
    }

    private C4820l(Context context) {
        this.f14755b = context;
        HandlerThread handlerThread = new HandlerThread("anythink_f_u_s");
        handlerThread.start();
        this.f14759f = new Handler(handlerThread.getLooper());
        this.f14758e = new ArrayList();
    }

    /* JADX INFO: renamed from: b */
    private static long m11438b() {
        return SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: a */
    public final void m11446a(long j) {
        this.f14761h = Math.max(j, C4559i.l.f11441c);
        if (this.f14760g) {
            return;
        }
        this.f14760g = true;
        this.f14763j = SystemClock.elapsedRealtime();
        C4569s.m8182b().m8261a(new InterfaceC4562l() { // from class: com.anythink.core.common.l.2
            @Override // com.anythink.core.common.p117d.InterfaceC4562l
            /* JADX INFO: renamed from: a */
            public final void mo7177a(boolean z) {
                if (z) {
                    C4820l.this.m11439b(Math.max(C4820l.this.f14763j - SystemClock.elapsedRealtime(), 0L) + 200);
                } else {
                    C4820l.m11429a(C4820l.this);
                }
            }
        });
        this.f14759f.post(new AnonymousClass3());
        m11439b(0L);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.l$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C4621at c4621atM9085a;
            try {
                C4820l c4820l = C4820l.this;
                Map<String, ?> mapM14313b = C5173ad.m14313b(c4820l.f14755b, c4820l.f14756c);
                if (mapM14313b != null) {
                    if (!mapM14313b.containsKey(C4820l.this.f14757d)) {
                        C4820l c4820l2 = C4820l.this;
                        c4820l2.f14765l = true;
                        C5173ad.m14308a(c4820l2.f14755b, c4820l2.f14756c, c4820l2.f14757d, System.currentTimeMillis());
                    }
                    for (Map.Entry<String, ?> entry : mapM14313b.entrySet()) {
                        if (!TextUtils.equals(entry.getKey(), C4820l.this.f14757d)) {
                            Object value = entry.getValue();
                            if ((value instanceof String) && (c4621atM9085a = C4621at.m9085a(new JSONObject((String) value))) != null) {
                                C4820l.this.f14758e.add(c4621atM9085a);
                            }
                        }
                    }
                } else {
                    C4820l c4820l3 = C4820l.this;
                    c4820l3.f14765l = true;
                    C5173ad.m14308a(c4820l3.f14755b, c4820l3.f14756c, c4820l3.f14757d, System.currentTimeMillis());
                }
                C4820l c4820l4 = C4820l.this;
                C4820l.m11432a(c4820l4, (List) c4820l4.f14758e, true);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m11443c() {
        this.f14759f.post(new AnonymousClass3());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m11439b(long j) {
        if (this.f14764k.get()) {
            return;
        }
        this.f14764k.set(true);
        if (j > 0) {
            this.f14759f.postDelayed(this.f14766m, j);
        } else {
            this.f14759f.post(this.f14766m);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m11445d() {
        if (this.f14764k.get()) {
            this.f14764k.set(false);
            this.f14759f.removeCallbacks(this.f14766m);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.l$4, reason: invalid class name */
    public class AnonymousClass4 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Object f14772a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f14773b;

        public AnonymousClass4(Object obj, boolean z) {
            this.f14772a = obj;
            this.f14773b = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            JSONArray jSONArrayOptJSONArray;
            C4621at c4621atM9085a;
            try {
                Object obj = this.f14772a;
                if (!(obj instanceof String) || TextUtils.isEmpty(obj.toString())) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(this.f14772a.toString());
                if (jSONObject.optInt("code", 0) == 0 && (jSONArrayOptJSONArray = jSONObject.optJSONArray("data")) != null) {
                    ArrayList arrayList = new ArrayList();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null && (c4621atM9085a = C4621at.m9085a(jSONObjectOptJSONObject)) != null) {
                            if (this.f14773b) {
                                c4621atM9085a.m9099h();
                            }
                            if (!C4820l.this.f14758e.isEmpty()) {
                                Iterator<C4621at> it = C4820l.this.f14758e.iterator();
                                while (it.hasNext()) {
                                    if (it.next().m9091a(c4621atM9085a)) {
                                        break;
                                    }
                                }
                                arrayList.add(c4621atM9085a);
                            } else {
                                arrayList.add(c4621atM9085a);
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    C4820l.m11431a(C4820l.this, arrayList);
                    C4820l.m11441b(C4820l.this, arrayList);
                    C4820l.m11432a(C4820l.this, (List) arrayList, false);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m11436a(boolean z, Object obj, boolean z2) {
        if (z) {
            this.f14759f.post(new AnonymousClass4(obj, z2));
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m11426a(C4621at c4621at) {
        return String.valueOf(c4621at.m9095d());
    }

    /* JADX INFO: renamed from: a */
    private void m11434a(List<C4621at> list) {
        Iterator<C4621at> it = list.iterator();
        while (it.hasNext()) {
            m11440b(it.next());
        }
    }

    /* JADX INFO: renamed from: b */
    private void m11440b(C4621at c4621at) {
        JSONObject jSONObjectM9092b;
        if (c4621at == null || (jSONObjectM9092b = c4621at.m9092b()) == null) {
            return;
        }
        C5173ad.m14315b(this.f14755b, this.f14756c, String.valueOf(c4621at.m9095d()), jSONObjectM9092b.toString());
    }

    /* JADX INFO: renamed from: b */
    private void m11442b(List<C4621at> list) {
        List<C4621at> list2 = this.f14758e;
        if (list2 == null) {
            return;
        }
        if (list2.isEmpty()) {
            this.f14758e.addAll(list);
            return;
        }
        Iterator<C4621at> it = list.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            int iM9095d = it.next().m9095d();
            for (C4621at c4621at : this.f14758e) {
                if (iM9095d == c4621at.m9095d()) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(c4621at);
                }
            }
        }
        if (arrayList != null) {
            this.f14758e.removeAll(arrayList);
        }
        this.f14758e.addAll(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0100  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m11435a(List<C4621at> list, boolean z) {
        String str;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (C4621at c4621at : list) {
            if (!c4621at.m9090a()) {
                String strM8334p = C4569s.m8182b().m8334p();
                String strM8337q = C4569s.m8182b().m8337q();
                int iM9095d = c4621at.m9095d();
                if (iM9095d == 1 || iM9095d == 2) {
                    List<String> listM9096e = c4621at.m9096e();
                    boolean z2 = listM9096e == null || listM9096e.isEmpty();
                    InterfaceC5100a interfaceC5100aM14316c = C5173ad.m14316c(this.f14755b, C4570t.b.f11855a);
                    C5120c c5120cM13850d = interfaceC5100aM14316c instanceof C5122e ? ((C5122e) interfaceC5100aM14316c).m13850d() : null;
                    Map<String, List<String>> mapM11427a = m11427a(c5120cM13850d);
                    Set<String> setKeySet = mapM11427a.keySet();
                    c4621at.m9089a(setKeySet);
                    ArrayList arrayList = new ArrayList();
                    if (!mapM11427a.isEmpty()) {
                        if (z2) {
                            arrayList.addAll(setKeySet);
                        } else {
                            for (String str2 : listM9096e) {
                                if (mapM11427a.containsKey(str2)) {
                                    arrayList.add(str2);
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        zM11437a = iM9095d == 2 ? m11437a(z2, arrayList, c5120cM13850d, mapM11427a) : true;
                        C5185d.m14395a().m14405a((Runnable) new AnonymousClass5(arrayList.size(), arrayList, C5275n.m15745a(this.f14755b), iM9095d, strM8334p, strM8337q), 2);
                        zM11437a = zM11437a;
                        if (zM11437a) {
                            if (z) {
                            }
                            C5160f.m14069a(c4621at);
                        }
                    }
                    c4621at.m9099h();
                    m11440b(c4621at);
                    C5160f.m14069a(c4621at);
                } else if (iM9095d == 3 || iM9095d == 4) {
                    if (iM9095d == 4) {
                        zM11437a = C4581f.m8512a(C4580e.m8507a(this.f14755b)).m8521a(strM8334p) != -1;
                    }
                    if (iM9095d == 3) {
                        str = C4559i.ac.f11321l;
                    } else {
                        str = C4559i.ac.f11322m;
                    }
                    C5265d.m15352a(this.f14755b).m15373a(strM8334p, strM8337q, str);
                    if (zM11437a) {
                        c4621at.m9099h();
                        m11440b(c4621at);
                        C5160f.m14069a(c4621at);
                    }
                } else {
                    if (iM9095d == 5) {
                        if (!ATSDK.isCnSDK()) {
                            C4598c.m8739a().m8786b(this.f14755b);
                        }
                    }
                    c4621at.m9099h();
                    m11440b(c4621at);
                    C5160f.m14069a(c4621at);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00de  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m11428a(C4621at c4621at, boolean z) {
        String str;
        String strM8334p = C4569s.m8182b().m8334p();
        String strM8337q = C4569s.m8182b().m8337q();
        int iM9095d = c4621at.m9095d();
        if (iM9095d == 1 || iM9095d == 2) {
            List<String> listM9096e = c4621at.m9096e();
            boolean z2 = listM9096e == null || listM9096e.isEmpty();
            InterfaceC5100a interfaceC5100aM14316c = C5173ad.m14316c(this.f14755b, C4570t.b.f11855a);
            C5120c c5120cM13850d = interfaceC5100aM14316c instanceof C5122e ? ((C5122e) interfaceC5100aM14316c).m13850d() : null;
            Map<String, List<String>> mapM11427a = m11427a(c5120cM13850d);
            Set<String> setKeySet = mapM11427a.keySet();
            c4621at.m9089a(setKeySet);
            ArrayList arrayList = new ArrayList();
            if (!mapM11427a.isEmpty()) {
                if (z2) {
                    arrayList.addAll(setKeySet);
                } else {
                    for (String str2 : listM9096e) {
                        if (mapM11427a.containsKey(str2)) {
                            arrayList.add(str2);
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                zM11437a = iM9095d == 2 ? m11437a(z2, arrayList, c5120cM13850d, mapM11427a) : true;
                C5185d.m14395a().m14405a((Runnable) new AnonymousClass5(arrayList.size(), arrayList, C5275n.m15745a(this.f14755b), iM9095d, strM8334p, strM8337q), 2);
                zM11437a = zM11437a;
                if (zM11437a) {
                    if (z) {
                    }
                }
            }
            c4621at.m9099h();
            m11440b(c4621at);
        } else if (iM9095d == 3 || iM9095d == 4) {
            if (iM9095d == 4) {
                zM11437a = C4581f.m8512a(C4580e.m8507a(this.f14755b)).m8521a(strM8334p) != -1;
            }
            if (iM9095d == 3) {
                str = C4559i.ac.f11321l;
            } else {
                str = C4559i.ac.f11322m;
            }
            C5265d.m15352a(this.f14755b).m15373a(strM8334p, strM8337q, str);
            if (zM11437a) {
                c4621at.m9099h();
                m11440b(c4621at);
            }
        } else {
            if (iM9095d == 5) {
                if (!ATSDK.isCnSDK()) {
                    C4598c.m8739a().m8786b(this.f14755b);
                }
            }
            c4621at.m9099h();
            m11440b(c4621at);
        }
        C5160f.m14069a(c4621at);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.l$5, reason: invalid class name */
    public class AnonymousClass5 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f14775a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ List f14776b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C5275n f14777c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f14778d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ String f14779e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ String f14780f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ int f14781g = 3;

        /* JADX INFO: renamed from: h */
        final /* synthetic */ long f14782h = 500;

        public AnonymousClass5(int i, List list, C5275n c5275n, int i2, String str, String str2) {
            this.f14775a = i;
            this.f14776b = list;
            this.f14777c = c5275n;
            this.f14778d = i2;
            this.f14779e = str;
            this.f14780f = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str;
            for (int i = 0; i < this.f14775a; i++) {
                String str2 = (String) this.f14776b.get(i);
                C5273l c5273lM15760e = this.f14777c.m15760e(str2);
                if (this.f14778d == 1) {
                    str = C4559i.ac.f11319j;
                } else {
                    str = C4559i.ac.f11320k;
                }
                this.f14777c.m15753a(c5273lM15760e, this.f14779e, this.f14780f, str2, null, null, 2, true, null, false, str);
                try {
                    int i2 = this.f14781g;
                    if (i % i2 == i2 - 1) {
                        Thread.sleep(this.f14782h);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m11437a(boolean z, List<String> list, C5120c c5120c, Map<String, List<String>> map) {
        try {
            if (z) {
                c5120c.mo13609b();
                return true;
            }
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                List<String> list2 = map.get(it.next());
                if (list2 != null) {
                    Iterator<String> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        c5120c.mo13610b(it2.next());
                    }
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m11444c(C4621at c4621at) {
        c4621at.m9099h();
        m11440b(c4621at);
    }

    /* JADX INFO: renamed from: a */
    private static Map<String, List<String>> m11427a(C5120c c5120c) {
        Set<String> setKeySet;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        if (c5120c != null) {
            try {
                Map<String, Object> mapMo13602a = c5120c.mo13602a();
                if (mapMo13602a != null && (setKeySet = mapMo13602a.keySet()) != null) {
                    for (String str : setKeySet) {
                        C5117b.m13825a();
                        if (C5117b.m13827a(str)) {
                            String strReplace = str.replace(C4569s.m8182b().m8334p(), "").replace("_PL_SY_COLD_START", "").replace("_PL_SY", "");
                            if (!TextUtils.isEmpty(strReplace)) {
                                List arrayList = (List) concurrentHashMap.get(strReplace);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(str);
                                concurrentHashMap.put(strReplace, arrayList);
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return concurrentHashMap;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m11433a(C4820l c4820l, boolean z, Object obj, boolean z2) {
        if (z) {
            c4820l.f14759f.post(c4820l.new AnonymousClass4(obj, z2));
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m11429a(C4820l c4820l) {
        if (c4820l.f14764k.get()) {
            c4820l.f14764k.set(false);
            c4820l.f14759f.removeCallbacks(c4820l.f14766m);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0100  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void m11432a(C4820l c4820l, List list, boolean z) {
        String str;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C4621at c4621at = (C4621at) it.next();
            if (!c4621at.m9090a()) {
                String strM8334p = C4569s.m8182b().m8334p();
                String strM8337q = C4569s.m8182b().m8337q();
                int iM9095d = c4621at.m9095d();
                if (iM9095d == 1 || iM9095d == 2) {
                    List<String> listM9096e = c4621at.m9096e();
                    boolean z2 = listM9096e == null || listM9096e.isEmpty();
                    InterfaceC5100a interfaceC5100aM14316c = C5173ad.m14316c(c4820l.f14755b, C4570t.b.f11855a);
                    C5120c c5120cM13850d = interfaceC5100aM14316c instanceof C5122e ? ((C5122e) interfaceC5100aM14316c).m13850d() : null;
                    Map<String, List<String>> mapM11427a = m11427a(c5120cM13850d);
                    Set<String> setKeySet = mapM11427a.keySet();
                    c4621at.m9089a(setKeySet);
                    ArrayList arrayList = new ArrayList();
                    if (!mapM11427a.isEmpty()) {
                        if (z2) {
                            arrayList.addAll(setKeySet);
                        } else {
                            for (String str2 : listM9096e) {
                                if (mapM11427a.containsKey(str2)) {
                                    arrayList.add(str2);
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        zM11437a = iM9095d == 2 ? m11437a(z2, arrayList, c5120cM13850d, mapM11427a) : true;
                        C5185d.m14395a().m14405a((Runnable) c4820l.new AnonymousClass5(arrayList.size(), arrayList, C5275n.m15745a(c4820l.f14755b), iM9095d, strM8334p, strM8337q), 2);
                        zM11437a = zM11437a;
                        if (zM11437a) {
                            if (z) {
                            }
                            C5160f.m14069a(c4621at);
                        }
                    }
                    c4621at.m9099h();
                    c4820l.m11440b(c4621at);
                    C5160f.m14069a(c4621at);
                } else if (iM9095d == 3 || iM9095d == 4) {
                    if (iM9095d == 4) {
                        zM11437a = C4581f.m8512a(C4580e.m8507a(c4820l.f14755b)).m8521a(strM8334p) != -1;
                    }
                    if (iM9095d == 3) {
                        str = C4559i.ac.f11321l;
                    } else {
                        str = C4559i.ac.f11322m;
                    }
                    C5265d.m15352a(c4820l.f14755b).m15373a(strM8334p, strM8337q, str);
                    if (zM11437a) {
                        c4621at.m9099h();
                        c4820l.m11440b(c4621at);
                        C5160f.m14069a(c4621at);
                    }
                } else {
                    if (iM9095d == 5) {
                        if (!ATSDK.isCnSDK()) {
                            C4598c.m8739a().m8786b(c4820l.f14755b);
                        }
                    }
                    c4621at.m9099h();
                    c4820l.m11440b(c4621at);
                    C5160f.m14069a(c4621at);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m11431a(C4820l c4820l, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c4820l.m11440b((C4621at) it.next());
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m11441b(C4820l c4820l, List list) {
        List<C4621at> list2 = c4820l.f14758e;
        if (list2 != null) {
            if (list2.isEmpty()) {
                c4820l.f14758e.addAll(list);
                return;
            }
            Iterator it = list.iterator();
            ArrayList arrayList = null;
            while (it.hasNext()) {
                int iM9095d = ((C4621at) it.next()).m9095d();
                for (C4621at c4621at : c4820l.f14758e) {
                    if (iM9095d == c4621at.m9095d()) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(c4621at);
                    }
                }
            }
            if (arrayList != null) {
                c4820l.f14758e.removeAll(arrayList);
            }
            c4820l.f14758e.addAll(list);
        }
    }
}
