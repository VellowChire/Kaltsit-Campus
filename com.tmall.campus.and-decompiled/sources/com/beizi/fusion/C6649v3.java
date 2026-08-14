package com.beizi.fusion;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.beizi.fusion.C6549rf;
import com.beizi.fusion.C6800yp;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.AdvertCacheDBModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.StrategyEventDBModel;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.events.EventCar;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import mtopsdk.security.util.SignConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.v3 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6649v3 {

    /* JADX INFO: renamed from: b */
    private static C6649v3 f26748b;

    /* JADX INFO: renamed from: c */
    private static Map f26749c = new HashMap();

    /* JADX INFO: renamed from: d */
    private static Context f26750d;

    /* JADX INFO: renamed from: a */
    private String f26751a = "KEY_AD_CACHE_CONTENT_";

    /* JADX INFO: renamed from: com.beizi.fusion.v3$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C5992a5 c5992a5, C5992a5 c5992a52) {
            return c5992a5.m19462a() > c5992a52.m19462a() ? 1 : -1;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.v3$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6108c8.m20421a(C6508q1.m23854i().m23874n());
            AbstractC6108c8.m20422a(C6508q1.m23854i().m23874n(), 5);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.v3$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements Comparator {
        public c() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C5992a5 c5992a5, C5992a5 c5992a52) {
            return c5992a5.m19462a() > c5992a52.m19462a() ? 1 : -1;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.v3$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f26755a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ EventBean f26756b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C6748x1 f26757c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ EnumC6691wh f26758d;

        /* JADX INFO: renamed from: com.beizi.fusion.v3$d$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements InterfaceC6692wi {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f26760a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ String f26761b;

            public a(String str, String str2) {
                this.f26760a = str;
                this.f26761b = str2;
            }

            @Override // com.beizi.fusion.InterfaceC6692wi
            /* JADX INFO: renamed from: a */
            public void mo22693a(int i) {
            }

            @Override // com.beizi.fusion.InterfaceC6692wi
            /* JADX INFO: renamed from: a */
            public void mo22694a(String str) {
                try {
                    C6557rn c6557rn = new C6557rn(str, null, d.this.f26758d);
                    d dVar = d.this;
                    C6649v3.this.m24942a(c6557rn, str, this.f26760a, this.f26761b, dVar.f26758d);
                    if (d.this.f26756b != null) {
                        if (c6557rn.m24274b()) {
                            EventBean eventBeanM86984clone = d.this.f26756b.m86984clone();
                            eventBeanM86984clone.setEventCode("255.400");
                            C6649v3.this.m24931a(eventBeanM86984clone);
                        } else {
                            EventBean eventBeanM86984clone2 = d.this.f26756b.m86984clone();
                            eventBeanM86984clone2.setEventCode("255.500");
                            eventBeanM86984clone2.setErrorCode("3");
                            C6649v3.this.m24931a(eventBeanM86984clone2);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }

        public d(int i, EventBean eventBean, C6748x1 c6748x1, EnumC6691wh enumC6691wh) {
            this.f26755a = i;
            this.f26756b = eventBean;
            this.f26757c = c6748x1;
            this.f26758d = enumC6691wh;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strM25624g;
            for (int i = 0; i < this.f26755a; i++) {
                try {
                    String strM24525a = AbstractC6586so.m24525a();
                    EventBean eventBean = this.f26756b;
                    if (eventBean != null) {
                        eventBean.setReqId(strM24525a);
                        this.f26756b.setEventCode("255.300");
                        C6649v3.this.m24931a(this.f26756b);
                    }
                    String strM24525a2 = AbstractC6586so.m24525a();
                    C6748x1 c6748x1 = new C6748x1();
                    c6748x1.m25619c(strM24525a2);
                    c6748x1.m25613a(true);
                    C6748x1 c6748x12 = this.f26757c;
                    if (c6748x12 != null) {
                        strM25624g = c6748x12.m25624g();
                        c6748x1.m25621d(strM25624g);
                        c6748x1.m25612a(this.f26757c.m25622e());
                        c6748x1.m25615b(this.f26757c.m25614b());
                    } else {
                        strM25624g = null;
                    }
                    new C6793yi().m26169a(c6748x1, new a(strM24525a2, strM25624g), this.f26758d);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.v3$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e implements C6549rf.f {
        public e() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.v3$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class f implements C6800yp.e {
        public f() {
        }

        @Override // com.beizi.fusion.C6800yp.e
        /* JADX INFO: renamed from: a */
        public void mo19106a() {
        }

        @Override // com.beizi.fusion.C6800yp.e
        /* JADX INFO: renamed from: a */
        public void mo19107a(String str) {
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.v3$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static /* synthetic */ class g {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f26765a;

        static {
            int[] iArr = new int[EnumC6691wh.values().length];
            f26765a = iArr;
            try {
                iArr[EnumC6691wh.NEW_SPLASH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26765a[EnumC6691wh.NATIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26765a[EnumC6691wh.INTERSTITIAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26765a[EnumC6691wh.REWARDEDVIDEO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C6649v3 m24935b() {
        try {
            if (f26748b == null) {
                synchronized (C6649v3.class) {
                    f26750d = C6076b4.m20076j().m20093g();
                    f26748b = new C6649v3();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f26748b;
    }

    /* JADX INFO: renamed from: c */
    public C5992a5 m24944c(String str) {
        LinkedList linkedList;
        C5992a5 c5992a5;
        try {
            linkedList = f26749c.containsKey(str) ? (LinkedList) f26749c.get(str) : null;
        } catch (Exception unused) {
        }
        if (linkedList == null || linkedList.isEmpty()) {
            List listM24945d = m24945d(str);
            if (listM24945d != null && !listM24945d.isEmpty()) {
                LinkedList linkedList2 = new LinkedList(listM24945d);
                f26749c.put(str, linkedList2);
                linkedList = linkedList2;
            }
            return null;
        }
        if (linkedList.isEmpty() || (c5992a5 = (C5992a5) linkedList.pollLast()) == null) {
            return null;
        }
        if (c5992a5.m19465b() < System.currentTimeMillis()) {
            return null;
        }
        return c5992a5;
        return null;
    }

    /* JADX INFO: renamed from: d */
    public List m24945d(String str) {
        try {
            String strM24512a = AbstractC6584sm.m24512a(f26750d, this.f26751a + str);
            if (TextUtils.isEmpty(strM24512a)) {
                return null;
            }
            String strM21993a = AbstractC6271i3.m21993a(strM24512a);
            if (TextUtils.isEmpty(strM21993a)) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(strM21993a);
            if (jSONArray.length() < 1) {
                return null;
            }
            ArrayList arrayList = null;
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    long jOptLong = jSONObjectOptJSONObject.has(AdvertCacheDBModel.COLUMN_EXPIRE_TIME) ? jSONObjectOptJSONObject.optLong(AdvertCacheDBModel.COLUMN_EXPIRE_TIME) : 0L;
                    if (jOptLong >= System.currentTimeMillis()) {
                        C5992a5 c5992a5 = new C5992a5();
                        c5992a5.m19466b(jOptLong);
                        if (jSONObjectOptJSONObject.has(StrategyEventDBModel.COLUMN_SPACE_ID)) {
                            c5992a5.m19467b(jSONObjectOptJSONObject.optString(StrategyEventDBModel.COLUMN_SPACE_ID));
                        }
                        if (jSONObjectOptJSONObject.has(AdvertCacheDBModel.COLUMN_CACHE_TIME)) {
                            c5992a5.m19463a(jSONObjectOptJSONObject.optLong(AdvertCacheDBModel.COLUMN_CACHE_TIME));
                        }
                        if (jSONObjectOptJSONObject.has(SignConstants.MIDDLE_PARAM_REQUEST_ID)) {
                            c5992a5.m19464a(jSONObjectOptJSONObject.optString(SignConstants.MIDDLE_PARAM_REQUEST_ID));
                        }
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(c5992a5);
                    }
                }
            }
            Collections.sort(arrayList, new a());
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m24941a(EventBean eventBean, int i, C6748x1 c6748x1, EnumC6691wh enumC6691wh) {
        List listM24945d;
        if (i >= 1 && c6748x1 != null) {
            try {
                String strM25624g = c6748x1.m25624g();
                LinkedList linkedList = f26749c.containsKey(strM25624g) ? (LinkedList) f26749c.get(strM25624g) : null;
                if ((linkedList == null || linkedList.isEmpty()) && (listM24945d = m24945d(strM25624g)) != null && listM24945d.size() > 0) {
                    linkedList = new LinkedList(listM24945d);
                    f26749c.put(strM25624g, linkedList);
                }
                int size = (linkedList == null || linkedList.size() <= 0) ? 0 : linkedList.size();
                if (i >= 1 && size < i) {
                    m24943b(eventBean, i - size, c6748x1, enumC6691wh);
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m24943b(EventBean eventBean, int i, C6748x1 c6748x1, EnumC6691wh enumC6691wh) {
        if (i < 1) {
            return;
        }
        C6750x3.m25674c().m25676a().execute(new d(i, eventBean, c6748x1, enumC6691wh));
    }

    /* JADX INFO: renamed from: b */
    private void m24936b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C6800yp.m26184c().m26187a(f26750d, str, false, new f());
    }

    /* JADX INFO: renamed from: a */
    public void m24938a() {
        Executors.newSingleThreadScheduledExecutor().schedule(new b(), 10000L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: a */
    public void m24939a(C5992a5 c5992a5) {
        if (c5992a5 == null) {
            return;
        }
        try {
            System.currentTimeMillis();
            AbstractC6108c8.m20423a(f26750d, c5992a5.m19469d(), c5992a5.m19468c());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24940a(C5992a5 c5992a5, int i, int i2) {
        if (c5992a5 == null) {
            return;
        }
        try {
            if (c5992a5.m19465b() >= System.currentTimeMillis() && i == 1) {
                String strM19469d = c5992a5.m19469d();
                LinkedList linkedList = f26749c.containsKey(strM19469d) ? (LinkedList) f26749c.get(strM19469d) : null;
                if (linkedList == null || linkedList.isEmpty()) {
                    linkedList = new LinkedList();
                }
                linkedList.add(c5992a5);
                Collections.sort(linkedList, new c());
                if (linkedList.size() > i2) {
                    linkedList.removeFirst();
                }
                if (m24934a(linkedList, strM19469d)) {
                    f26749c.put(strM19469d, linkedList);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public C6557rn m24937a(C5992a5 c5992a5, EnumC6691wh enumC6691wh) {
        if (c5992a5 == null) {
            return null;
        }
        try {
            String strM19469d = c5992a5.m19469d();
            String strM20428b = AbstractC6108c8.m20428b(f26750d, strM19469d, c5992a5.m19468c());
            if (TextUtils.isEmpty(strM20428b)) {
                return null;
            }
            C6557rn c6557rn = new C6557rn(strM20428b, null, enumC6691wh);
            if (!c6557rn.m24274b()) {
                return null;
            }
            LinkedList linkedList = f26749c.containsKey(strM19469d) ? (LinkedList) f26749c.get(strM19469d) : null;
            if (linkedList != null && !linkedList.isEmpty()) {
                m24934a(linkedList, strM19469d);
                return c6557rn;
            }
            AbstractC6584sm.m24515c(f26750d, this.f26751a + strM19469d);
            return c6557rn;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24942a(C6557rn c6557rn, String str, String str2, String str3, EnumC6691wh enumC6691wh) {
        int iM24235D;
        try {
            if (c6557rn.m24274b() && (iM24235D = c6557rn.m24235D()) > 0 && AbstractC6108c8.m20426a(f26750d, str3, str2, str)) {
                C5992a5 c5992a5 = new C5992a5();
                long jCurrentTimeMillis = System.currentTimeMillis();
                c5992a5.m19463a(jCurrentTimeMillis);
                c5992a5.m19466b(jCurrentTimeMillis + ((long) (iM24235D * 1000)));
                c5992a5.m19464a(str2);
                c5992a5.m19467b(str3);
                LinkedList linkedList = f26749c.containsKey(str3) ? (LinkedList) f26749c.get(str3) : null;
                if (linkedList == null || linkedList.isEmpty()) {
                    linkedList = new LinkedList();
                }
                linkedList.add(c5992a5);
                m24934a(linkedList, str3);
                f26749c.put(str3, linkedList);
                int i = g.f26765a[enumC6691wh.ordinal()];
                if (i == 1) {
                    String strM24241J = c6557rn.m24241J();
                    if (c6557rn.m24242K() == EnumC6486p7.RENDER_PIC) {
                        m24933a(strM24241J);
                        return;
                    }
                    return;
                }
                if (i == 2) {
                    m24933a(((C6132d4) c6557rn.m24247P()).getImageUrl());
                    return;
                }
                if (i != 3) {
                    if (i == 4 && c6557rn.m24306p0()) {
                        String strM24290f0 = c6557rn.m24290f0();
                        String strM24239H = c6557rn.m24239H();
                        if (!TextUtils.isEmpty(strM24290f0)) {
                            m24936b(strM24290f0);
                        }
                        if (TextUtils.isEmpty(strM24239H)) {
                            return;
                        }
                        m24933a(strM24239H);
                        return;
                    }
                    return;
                }
                boolean zM24306p0 = c6557rn.m24306p0();
                String strM24236E = c6557rn.m24236E();
                String strM24290f02 = c6557rn.m24290f0();
                if (zM24306p0) {
                    m24936b(strM24290f02);
                } else {
                    m24933a(strM24236E);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m24934a(LinkedList linkedList, String str) {
        if (linkedList != null) {
            try {
                if (!linkedList.isEmpty()) {
                    String strM21994b = AbstractC6271i3.m21994b(linkedList.toString());
                    if (TextUtils.isEmpty(strM21994b)) {
                        return false;
                    }
                    AbstractC6584sm.m24516c(f26750d, this.f26751a + str, strM21994b);
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private void m24933a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C6549rf.m24132a((Context) null).m24139a(str, false, new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m24931a(EventBean eventBean) {
        EventCar.getInstance(f26750d).goRoad(eventBean);
    }
}
