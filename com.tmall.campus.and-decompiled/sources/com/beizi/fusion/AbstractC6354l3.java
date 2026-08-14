package com.beizi.fusion;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.events.EventCar;
import com.beizi.fusion.model.AdSpacesBean;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.l3 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6354l3 {

    /* JADX INFO: renamed from: A */
    protected boolean f24905A;

    /* JADX INFO: renamed from: B */
    private String f24906B;

    /* JADX INFO: renamed from: C */
    private String f24907C;

    /* JADX INFO: renamed from: D */
    private Map f24908D;

    /* JADX INFO: renamed from: E */
    protected boolean f24909E;

    /* JADX INFO: renamed from: F */
    protected boolean f24910F;

    /* JADX INFO: renamed from: G */
    protected boolean f24911G;

    /* JADX INFO: renamed from: H */
    protected boolean f24912H;

    /* JADX INFO: renamed from: K */
    private boolean f24915K;

    /* JADX INFO: renamed from: L */
    private String f24916L;

    /* JADX INFO: renamed from: M */
    private String f24917M;

    /* JADX INFO: renamed from: N */
    public boolean f24918N;

    /* JADX INFO: renamed from: O */
    private String f24919O;

    /* JADX INFO: renamed from: a */
    protected Context f24920a;

    /* JADX INFO: renamed from: b */
    protected C6535r1 f24921b;

    /* JADX INFO: renamed from: c */
    protected C6557rn f24922c;

    /* JADX INFO: renamed from: d */
    protected boolean f24923d;

    /* JADX INFO: renamed from: e */
    protected String f24924e;

    /* JADX INFO: renamed from: f */
    protected String f24925f;

    /* JADX INFO: renamed from: k */
    protected String f24930k;

    /* JADX INFO: renamed from: l */
    protected String f24931l;

    /* JADX INFO: renamed from: m */
    protected EnumC6691wh f24932m;

    /* JADX INFO: renamed from: n */
    protected int f24933n;

    /* JADX INFO: renamed from: o */
    protected int f24934o;

    /* JADX INFO: renamed from: p */
    protected int f24935p;

    /* JADX INFO: renamed from: q */
    protected int f24936q;

    /* JADX INFO: renamed from: r */
    protected C5992a5 f24937r;

    /* JADX INFO: renamed from: s */
    protected boolean f24938s;

    /* JADX INFO: renamed from: t */
    protected boolean f24939t;

    /* JADX INFO: renamed from: u */
    protected boolean f24940u;

    /* JADX INFO: renamed from: v */
    protected boolean f24941v;

    /* JADX INFO: renamed from: w */
    protected EventBean f24942w;

    /* JADX INFO: renamed from: x */
    protected boolean f24943x;

    /* JADX INFO: renamed from: y */
    protected String f24944y;

    /* JADX INFO: renamed from: z */
    protected AdSpacesBean.BuyerBean f24945z;

    /* JADX INFO: renamed from: g */
    protected boolean f24926g = false;

    /* JADX INFO: renamed from: h */
    protected boolean f24927h = false;

    /* JADX INFO: renamed from: i */
    protected boolean f24928i = false;

    /* JADX INFO: renamed from: j */
    protected boolean f24929j = false;

    /* JADX INFO: renamed from: I */
    private boolean f24913I = false;

    /* JADX INFO: renamed from: J */
    protected Handler f24914J = new a(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.beizi.fusion.l3$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 16) {
                return;
            }
            AbstractC6354l3.this.m22654H();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.l3$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                EventBean eventBeanM86984clone = AbstractC6354l3.this.f24942w.m86984clone();
                eventBeanM86984clone.setEventCode("280.000");
                if (AbstractC6354l3.this.f24939t) {
                    eventBeanM86984clone.setIsCacheAd("1");
                }
                EventCar.getInstance(AbstractC6354l3.this.f24920a).goRoad(eventBeanM86984clone);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public AbstractC6354l3(Context context, EnumC6691wh enumC6691wh) {
        this.f24921b = null;
        this.f24920a = context.getApplicationContext();
        this.f24932m = enumC6691wh;
        C6535r1 c6535r1 = new C6535r1(context);
        this.f24921b = c6535r1;
        c6535r1.m24058a(enumC6691wh);
    }

    /* JADX INFO: renamed from: I */
    private void m22635I() {
        C6750x3.m25674c().m25676a().execute(new c());
    }

    /* JADX INFO: renamed from: J */
    private void m22636J() {
        if (this.f24936q <= 0) {
            return;
        }
        m22645b();
        int i = this.f24935p;
        if (i <= 0) {
            m22654H();
            return;
        }
        Handler handler = this.f24914J;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(16, i);
        }
    }

    /* JADX INFO: renamed from: K */
    private void m22637K() {
        String str = this.f24931l;
        this.f24930k = str;
        C6535r1 c6535r1 = this.f24921b;
        if (c6535r1 != null) {
            c6535r1.m24060b(str);
        }
    }

    /* JADX INFO: renamed from: L */
    private void m22638L() {
        if (this.f24941v || !this.f24939t || this.f24940u) {
            return;
        }
        this.f24941v = true;
        C6649v3.m24935b().m24940a(this.f24937r, 1, this.f24936q);
    }

    /* JADX INFO: renamed from: A */
    public String m22647A() {
        return this.f24917M;
    }

    /* JADX INFO: renamed from: B */
    public boolean m22648B() {
        return this.f24943x;
    }

    /* JADX INFO: renamed from: C */
    public boolean m22649C() {
        return this.f24923d;
    }

    /* JADX INFO: renamed from: D */
    public boolean m22650D() {
        return this.f24926g;
    }

    /* JADX INFO: renamed from: E */
    public boolean m22651E() {
        return this.f24939t;
    }

    /* JADX INFO: renamed from: F */
    public boolean m22652F() {
        try {
            C6557rn c6557rn = this.f24922c;
            if (c6557rn == null) {
                return false;
            }
            return c6557rn.m24304o0();
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: G */
    public void m22653G() {
        if (this.f24927h) {
            return;
        }
        this.f24927h = true;
        if (TextUtils.isEmpty(this.f24906B)) {
            if ("S2S".equalsIgnoreCase(this.f24907C)) {
                mo19529a(3);
                return;
            } else {
                m22636J();
                C6750x3.m25674c().m25677b().execute(new b());
                return;
            }
        }
        C6557rn c6557rn = new C6557rn(this.f24906B, null, this.f24921b.m24057a());
        if (!c6557rn.m24274b()) {
            mo19529a(3);
        } else if (!m22662a(c6557rn.m24291g())) {
            mo19529a(12);
        } else {
            this.f24931l = c6557rn.m24254W();
            m22643a(true, c6557rn.m24280d(), null, c6557rn);
        }
    }

    /* JADX INFO: renamed from: H */
    public boolean m22654H() {
        C6557rn c6557rnM24937a;
        if (this.f24913I) {
            return false;
        }
        this.f24913I = true;
        if (this.f24936q <= 0 || this.f24938s) {
            return false;
        }
        try {
            C5992a5 c5992a5M24944c = C6649v3.m24935b().m24944c(m22676i());
            if (c5992a5M24944c == null || (c6557rnM24937a = C6649v3.m24935b().m24937a(c5992a5M24944c, this.f24932m)) == null) {
                return false;
            }
            if (this.f24938s) {
                C6649v3.m24935b().m24940a(c5992a5M24944c, 1, this.f24936q);
                return false;
            }
            if (!m22644a(c6557rnM24937a, c5992a5M24944c)) {
                return false;
            }
            m22643a(false, null, c5992a5M24944c, c6557rnM24937a);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo19529a(int i);

    /* JADX INFO: renamed from: a */
    public abstract void mo19532a(C6557rn c6557rn);

    /* JADX INFO: renamed from: b */
    public void m22663b(int i) {
        this.f24934o = i;
    }

    /* JADX INFO: renamed from: c */
    public void mo21550c() {
    }

    /* JADX INFO: renamed from: d */
    public void mo19533d() {
        C6557rn c6557rn = this.f24922c;
        if (c6557rn != null) {
            c6557rn.m24268a(false);
            this.f24922c.m24259a();
        }
        m22638L();
        m22670e();
    }

    /* JADX INFO: renamed from: e */
    public void m22671e(String str) {
        this.f24924e = str;
    }

    /* JADX INFO: renamed from: f */
    public void m22673f(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f24931l = AbstractC6586so.m24525a();
            m22637K();
        } else {
            this.f24931l = str;
            m22637K();
        }
    }

    /* JADX INFO: renamed from: g */
    public AdSpacesBean.BuyerBean m22674g() {
        return this.f24945z;
    }

    /* JADX INFO: renamed from: h */
    public String m22675h() {
        return this.f24925f;
    }

    /* JADX INFO: renamed from: i */
    public String m22676i() {
        return this.f24944y;
    }

    /* JADX INFO: renamed from: j */
    public String m22677j() {
        C6557rn c6557rn = this.f24922c;
        if (c6557rn == null) {
            return null;
        }
        return c6557rn.m24310s();
    }

    /* JADX INFO: renamed from: k */
    public int m22678k() {
        int i = this.f24933n;
        if (i <= 0) {
            return 5;
        }
        return i;
    }

    /* JADX INFO: renamed from: l */
    public long m22679l() {
        C5992a5 c5992a5;
        try {
            if (this.f24939t && (c5992a5 = this.f24937r) != null) {
                return c5992a5.m19462a();
            }
            return 0L;
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    /* JADX INFO: renamed from: m */
    public int m22680m() {
        C6557rn c6557rn = this.f24922c;
        if (c6557rn == null) {
            return 0;
        }
        return c6557rn.m24312u();
    }

    /* JADX INFO: renamed from: n */
    public List m22681n() {
        C6557rn c6557rn = this.f24922c;
        if (c6557rn == null) {
            return null;
        }
        return c6557rn.m24313v();
    }

    /* JADX INFO: renamed from: o */
    public C6217g5 m22682o() {
        C6557rn c6557rn = this.f24922c;
        if (c6557rn == null) {
            return null;
        }
        return c6557rn.m24314w();
    }

    /* JADX INFO: renamed from: p */
    public C6205fl m22683p() {
        C6557rn c6557rn = this.f24922c;
        if (c6557rn == null) {
            return null;
        }
        return c6557rn.m24316y();
    }

    /* JADX INFO: renamed from: q */
    public Map m22684q() {
        C6557rn c6557rn = this.f24922c;
        if (c6557rn == null) {
            return null;
        }
        return c6557rn.m24317z();
    }

    /* JADX INFO: renamed from: r */
    public JSONObject m22685r() {
        int iIntValue;
        try {
            if (this.f24908D == null) {
                return null;
            }
            C6557rn c6557rn = this.f24922c;
            if ((c6557rn != null && c6557rn.m24315x() == 1) || !this.f24908D.containsKey("materialInfo")) {
                return null;
            }
            Object obj = this.f24908D.get("materialInfo");
            if (!(obj instanceof Integer) || (iIntValue = ((Integer) obj).intValue()) == 0) {
                return null;
            }
            if (iIntValue != 1 && iIntValue != 101 && iIntValue != 1001) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            if (this.f24922c != null) {
                JSONObject jSONObject2 = new JSONObject();
                if (iIntValue == 1 || iIntValue == 101 || iIntValue == 1001) {
                    EnumC6691wh enumC6691wh = this.f24932m;
                    String strM24241J = (enumC6691wh == EnumC6691wh.NEW_SPLASH || enumC6691wh == EnumC6691wh.NATIVE) ? this.f24922c.m24241J() : enumC6691wh == EnumC6691wh.INTERSTITIAL ? this.f24922c.m24236E() : enumC6691wh == EnumC6691wh.REWARDEDVIDEO ? this.f24922c.m24239H() : enumC6691wh == EnumC6691wh.SPLASHUNIFIED ? this.f24922c.m24283d0() : null;
                    if (!TextUtils.isEmpty(strM24241J) && strM24241J.startsWith("http")) {
                        jSONObject2.put(XQRichTextView.IMAGE_URL, strM24241J);
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(strM24241J);
                        jSONObject2.put("imageUrls", jSONArray);
                    }
                    String strM24290f0 = this.f24922c.m24290f0();
                    if (!TextUtils.isEmpty(strM24290f0)) {
                        jSONObject2.put("videoUrl", strM24290f0);
                    }
                    String strM24294i = this.f24922c.m24294i();
                    if (!TextUtils.isEmpty(strM24294i)) {
                        jSONObject2.put("crid", strM24294i);
                    }
                }
                if (iIntValue == 101 || iIntValue == 1001) {
                    String strM24232A = this.f24922c.m24232A();
                    if (!TextUtils.isEmpty(strM24232A)) {
                        jSONObject2.put("deeplinkUrl", strM24232A);
                    }
                    String strM24238G = this.f24922c.m24238G();
                    if (!TextUtils.isEmpty(strM24238G)) {
                        jSONObject2.put("landingPageUrl", strM24238G);
                    }
                    String strM24233B = this.f24922c.m24233B();
                    if (!TextUtils.isEmpty(strM24233B)) {
                        jSONObject2.put("downloadUrl", strM24233B);
                    }
                    String strM24245N = this.f24922c.m24245N();
                    if (!TextUtils.isEmpty(strM24245N)) {
                        jSONObject2.put("miniProgramId", strM24245N);
                    }
                    String strM24246O = this.f24922c.m24246O();
                    if (!TextUtils.isEmpty(strM24246O)) {
                        jSONObject2.put("miniProgramPath", strM24246O);
                    }
                }
                if (iIntValue == 1001) {
                    String strM24251T = this.f24922c.m24251T();
                    if (!TextUtils.isEmpty(strM24251T)) {
                        jSONObject2.put("orderId", strM24251T);
                    }
                }
                jSONObject.put("materialInfo", jSONObject2);
            }
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: s */
    public String mo20225s() {
        C6557rn c6557rn = this.f24922c;
        if (c6557rn == null) {
            return null;
        }
        return c6557rn.m24238G();
    }

    /* JADX INFO: renamed from: t */
    public C6532qp m22686t() {
        C6557rn c6557rn = this.f24922c;
        if (c6557rn == null) {
            return null;
        }
        return c6557rn.m24248Q();
    }

    /* JADX INFO: renamed from: u */
    public C6442nj m22687u() {
        C6557rn c6557rn = this.f24922c;
        if (c6557rn == null) {
            return null;
        }
        return c6557rn.m24249R();
    }

    /* JADX INFO: renamed from: v */
    public C6823zk m22688v() {
        C6557rn c6557rn = this.f24922c;
        if (c6557rn == null) {
            return null;
        }
        return c6557rn.m24250S();
    }

    /* JADX INFO: renamed from: w */
    public String m22689w() {
        return this.f24924e;
    }

    /* JADX INFO: renamed from: x */
    public String m22690x() {
        return this.f24931l;
    }

    /* JADX INFO: renamed from: y */
    public Map m22691y() {
        C6557rn c6557rn = this.f24922c;
        if (c6557rn == null) {
            return null;
        }
        return c6557rn.m24256Y();
    }

    /* JADX INFO: renamed from: z */
    public C6557rn m22692z() {
        return this.f24922c;
    }

    /* JADX INFO: renamed from: b */
    public void m22664b(String str) {
        this.f24944y = str;
        C6535r1 c6535r1 = this.f24921b;
        if (c6535r1 != null) {
            c6535r1.m24059a(str);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m22667c(String str) {
        this.f24906B = str;
    }

    /* JADX INFO: renamed from: e */
    public void m22670e() {
        Handler handler = this.f24914J;
        if (handler != null) {
            handler.removeMessages(16);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m22668c(Map map) {
        this.f24908D = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m22646c(int i) {
        try {
            if (TextUtils.isEmpty(this.f24919O) || i == 0) {
                return;
            }
            C6529qm.m24020b().m24022a(this.f24919O, 1);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22657a(AdSpacesBean.BuyerBean buyerBean) {
        if (buyerBean == null) {
            return;
        }
        this.f24945z = buyerBean;
        int cacheNum = buyerBean.getCacheNum();
        this.f24936q = cacheNum;
        if (cacheNum > 0) {
            int waitTime = buyerBean.getWaitTime();
            int lastTime = buyerBean.getLastTime();
            if (lastTime <= 0) {
                lastTime = 100;
            }
            if (waitTime >= 0) {
                this.f24935p = Math.min(waitTime, this.f24934o - lastTime);
            } else {
                this.f24935p = this.f24934o - lastTime;
            }
            if (this.f24935p <= 0) {
                this.f24935p = 100;
            }
        }
        this.f24909E = buyerBean.getIsImageSpeed() == 1;
        this.f24910F = buyerBean.getIsHideInteraction() == 1;
        this.f24911G = buyerBean.getIsPlaceHolder() == 1;
        this.f24912H = buyerBean.getIsAnimation() == 1;
    }

    /* JADX INFO: renamed from: b */
    public void m22666b(boolean z) {
        this.f24923d = z;
    }

    /* JADX INFO: renamed from: b */
    public void m22665b(Map map) {
        C6557rn c6557rn = this.f24922c;
        if (c6557rn == null || map == null) {
            return;
        }
        c6557rn.m24272b(map);
    }

    /* JADX INFO: renamed from: d */
    public void m22669d(String str) {
        this.f24907C = str;
    }

    /* JADX INFO: renamed from: f */
    public String m22672f() {
        return this.f24916L;
    }

    /* JADX INFO: renamed from: b */
    private void m22645b() {
        Object obj;
        Object obj2;
        C6748x1 c6748x1 = new C6748x1();
        c6748x1.m25621d(this.f24944y);
        Map map = this.f24908D;
        if (map != null) {
            if (map.containsKey("orderList") && (obj2 = this.f24908D.get("orderList")) != null && (obj2 instanceof List)) {
                List list = (List) obj2;
                if (list.size() > 0) {
                    c6748x1.m25612a(list);
                }
            }
            if (this.f24908D.containsKey("interactionType") && (obj = this.f24908D.get("interactionType")) != null && (obj instanceof Integer)) {
                c6748x1.m25615b(((Integer) obj).intValue());
            }
        }
        C6649v3.m24935b().m24941a(this.f24942w, this.f24936q, c6748x1, this.f24932m);
    }

    /* JADX INFO: renamed from: a */
    public void m22656a(EventBean eventBean) {
        this.f24942w = eventBean;
    }

    /* JADX INFO: renamed from: com.beizi.fusion.l3$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            new C6793yi().m26169a(AbstractC6354l3.this.m22639a(), new a(), AbstractC6354l3.this.f24932m);
        }

        /* JADX INFO: renamed from: com.beizi.fusion.l3$b$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements InterfaceC6692wi {
            public a() {
            }

            @Override // com.beizi.fusion.InterfaceC6692wi
            /* JADX INFO: renamed from: a */
            public void mo22694a(String str) {
                try {
                    C6557rn c6557rn = new C6557rn(str, null, AbstractC6354l3.this.f24921b.m24057a());
                    AbstractC6354l3.this.m22646c(c6557rn.m24269a0());
                    C6076b4.m20076j().m20083a(c6557rn.m24311t());
                    AbstractC6354l3 abstractC6354l3 = AbstractC6354l3.this;
                    if (abstractC6354l3.f24939t) {
                        abstractC6354l3.m22658a(c6557rn, str);
                        return;
                    }
                    abstractC6354l3.m22670e();
                    if (c6557rn.m24274b()) {
                        AbstractC6354l3.this.m22643a(true, c6557rn.m24280d(), null, c6557rn);
                    } else {
                        if (AbstractC6354l3.this.m22654H()) {
                            return;
                        }
                        AbstractC6354l3.this.mo19529a(3);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.beizi.fusion.InterfaceC6692wi
            /* JADX INFO: renamed from: a */
            public void mo22693a(int i) {
                AbstractC6354l3 abstractC6354l3 = AbstractC6354l3.this;
                abstractC6354l3.f24927h = false;
                if (abstractC6354l3.f24939t) {
                    return;
                }
                abstractC6354l3.m22670e();
                if (AbstractC6354l3.this.m22654H()) {
                    return;
                }
                AbstractC6354l3.this.mo19529a(i);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22659a(String str) {
        this.f24925f = str;
    }

    /* JADX INFO: renamed from: a */
    public void m22660a(Map map) {
        if (this.f24922c == null || map == null) {
            return;
        }
        m22638L();
        this.f24922c.m24267a(map);
    }

    /* JADX INFO: renamed from: a */
    private boolean m22644a(C6557rn c6557rn, C5992a5 c5992a5) {
        Object obj;
        try {
            Map map = this.f24908D;
            if (map == null || !map.containsKey("orderList") || (obj = this.f24908D.get("orderList")) == null || !(obj instanceof List)) {
                return true;
            }
            List list = (List) obj;
            if (list.isEmpty()) {
                return true;
            }
            String strM24251T = c6557rn.m24251T();
            if (TextUtils.isEmpty(strM24251T) || list.contains(strM24251T)) {
                return true;
            }
            C6649v3.m24935b().m24939a(c5992a5);
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m22643a(boolean z, String str, C5992a5 c5992a5, C6557rn c6557rn) {
        if (this.f24905A) {
            if (z) {
                m22658a(c6557rn, str);
                return;
            } else {
                if (this.f24938s) {
                    C6649v3.m24935b().m24940a(c5992a5, 1, this.f24936q);
                    return;
                }
                return;
            }
        }
        this.f24905A = true;
        this.f24922c = c6557rn;
        if (z) {
            this.f24938s = true;
        } else {
            this.f24939t = true;
            if (c5992a5 != null) {
                String strM19468c = c5992a5.m19468c();
                this.f24931l = strM19468c;
                C6535r1 c6535r1 = this.f24921b;
                if (c6535r1 != null) {
                    c6535r1.m24060b(strM19468c);
                }
            }
            this.f24937r = c5992a5;
            C6557rn c6557rn2 = this.f24922c;
            if (c6557rn2 != null) {
                c6557rn2.m24282d(true);
            }
        }
        m22635I();
        mo19532a(c6557rn);
    }

    public AbstractC6354l3(Context context, String str, EnumC6691wh enumC6691wh) {
        this.f24921b = null;
        this.f24920a = context.getApplicationContext();
        this.f24944y = str;
        this.f24932m = enumC6691wh;
        C6535r1 c6535r1 = new C6535r1(context);
        this.f24921b = c6535r1;
        c6535r1.m24059a(str);
        this.f24921b.m24058a(enumC6691wh);
    }

    /* JADX INFO: renamed from: a */
    public void m22658a(C6557rn c6557rn, String str) {
        if (c6557rn == null || !c6557rn.m24274b() || TextUtils.isEmpty(str)) {
            return;
        }
        C6649v3.m24935b().m24942a(c6557rn, str, this.f24930k, this.f24944y, this.f24932m);
    }

    /* JADX INFO: renamed from: a */
    public boolean m22662a(EnumC6330k7 enumC6330k7) {
        EnumC6691wh enumC6691wh = this.f24932m;
        return (enumC6691wh == EnumC6691wh.NEW_SPLASH || enumC6691wh == EnumC6691wh.SPLASHUNIFIED || enumC6691wh == EnumC6691wh.SPLASH) ? enumC6330k7 == EnumC6330k7.ADP_LOADING : enumC6691wh == EnumC6691wh.NATIVE ? enumC6330k7 == EnumC6330k7.ADP_NATIVE : enumC6691wh == EnumC6691wh.INTERSTITIAL ? enumC6330k7 == EnumC6330k7.ADP_TABLE : enumC6691wh == EnumC6691wh.REWARDEDVIDEO && enumC6330k7 == EnumC6330k7.ADP_IVIDEO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public C6748x1 m22639a() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        C6748x1 c6748x1 = new C6748x1();
        c6748x1.m25621d(this.f24944y);
        c6748x1.m25619c(this.f24931l);
        c6748x1.m25613a(false);
        c6748x1.m25617b(this.f24915K);
        Map map = this.f24908D;
        if (map != null) {
            if (map.containsKey("orderList") && (obj6 = this.f24908D.get("orderList")) != null && (obj6 instanceof List)) {
                List list = (List) obj6;
                if (list.size() > 0) {
                    c6748x1.m25612a(list);
                }
            }
            if (this.f24908D.containsKey("interactionType") && (obj5 = this.f24908D.get("interactionType")) != null && (obj5 instanceof Integer)) {
                c6748x1.m25615b(((Integer) obj5).intValue());
            }
            if (this.f24908D.containsKey("bz_user_id") && (obj4 = this.f24908D.get("bz_user_id")) != null && (obj4 instanceof String)) {
                this.f24916L = (String) obj4;
            }
            if (this.f24908D.containsKey("bz_user_custom_data") && (obj3 = this.f24908D.get("bz_user_custom_data")) != null && (obj3 instanceof String)) {
                this.f24917M = (String) obj3;
            }
            if (this.f24908D.containsKey("window_scene") && (obj2 = this.f24908D.get("window_scene")) != null && (obj2 instanceof Boolean)) {
                this.f24918N = ((Boolean) obj2).booleanValue();
            }
            if (this.f24908D.containsKey("bz_spaceId") && (obj = this.f24908D.get("bz_spaceId")) != null && (obj instanceof String)) {
                this.f24919O = (String) obj;
            }
        }
        if (C6076b4.m20076j().m20099p()) {
            String strM20452a = new C6118ci().m20452a();
            if (!TextUtils.isEmpty(strM20452a)) {
                strM20452a = AbstractC6271i3.m21994b(strM20452a);
            }
            c6748x1.m25616b(strM20452a);
        }
        return c6748x1;
    }

    /* JADX INFO: renamed from: a */
    public void m22661a(boolean z) {
        this.f24915K = z;
    }

    /* JADX INFO: renamed from: a */
    public void m22655a(ViewGroup viewGroup, int i) {
        try {
            C6557rn c6557rn = this.f24922c;
            if (c6557rn == null) {
                return;
            }
            if (i == 0) {
                c6557rn.m24285e(viewGroup, this.f24931l);
                return;
            }
            if (i == 25) {
                c6557rn.m24271b(viewGroup, this.f24931l);
                return;
            }
            if (i == 50) {
                c6557rn.m24277c(viewGroup, this.f24931l);
            } else if (i == 75) {
                c6557rn.m24281d(viewGroup, this.f24931l);
            } else if (i == 100) {
                c6557rn.m24262a(viewGroup, this.f24931l);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
