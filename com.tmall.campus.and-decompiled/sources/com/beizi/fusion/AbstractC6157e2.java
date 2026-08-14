package com.beizi.fusion;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.model.ChannelBidResult;
import com.beizi.fusion.model.EventItem;
import com.beizi.fusion.unified.BZUnifiedAdActionData;
import com.beizi.fusion.widget.BZLpView;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Observable;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.e2 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6157e2 extends Observable implements InterfaceC6074b2 {

    /* JADX INFO: renamed from: E */
    protected C6217g5 f23720E;

    /* JADX INFO: renamed from: F */
    protected int f23721F;

    /* JADX INFO: renamed from: G */
    protected int f23722G;

    /* JADX INFO: renamed from: H */
    protected String f23723H;

    /* JADX INFO: renamed from: P */
    private BZLpView f23731P;

    /* JADX INFO: renamed from: Q */
    private boolean f23732Q;

    /* JADX INFO: renamed from: R */
    private ViewGroup f23733R;

    /* JADX INFO: renamed from: S */
    private boolean f23734S;

    /* JADX INFO: renamed from: a */
    protected C6371lk f23736a;

    /* JADX INFO: renamed from: b */
    protected EventBean f23737b;

    /* JADX INFO: renamed from: c */
    protected String f23738c;

    /* JADX INFO: renamed from: d */
    protected AbstractC6426n3 f23739d;

    /* JADX INFO: renamed from: e */
    protected AdSpacesBean.BuyerBean f23740e;

    /* JADX INFO: renamed from: f */
    protected AdSpacesBean.ForwardBean f23741f;

    /* JADX INFO: renamed from: h */
    protected String f23743h;

    /* JADX INFO: renamed from: i */
    protected String f23744i;

    /* JADX INFO: renamed from: g */
    protected EnumC6623u5 f23742g = null;

    /* JADX INFO: renamed from: j */
    protected EnumC6102c2 f23745j = EnumC6102c2.ADDEFAULT;

    /* JADX INFO: renamed from: k */
    private int f23746k = 0;

    /* JADX INFO: renamed from: l */
    private int f23747l = 0;

    /* JADX INFO: renamed from: m */
    private int f23748m = 0;

    /* JADX INFO: renamed from: n */
    private int f23749n = 0;

    /* JADX INFO: renamed from: o */
    private boolean f23750o = false;

    /* JADX INFO: renamed from: p */
    private long f23751p = 0;

    /* JADX INFO: renamed from: q */
    private boolean f23752q = false;

    /* JADX INFO: renamed from: r */
    private boolean f23753r = false;

    /* JADX INFO: renamed from: s */
    private boolean f23754s = false;

    /* JADX INFO: renamed from: t */
    private boolean f23755t = false;

    /* JADX INFO: renamed from: u */
    private TimerTask f23756u = null;

    /* JADX INFO: renamed from: v */
    private Timer f23757v = null;

    /* JADX INFO: renamed from: w */
    private long f23758w = 0;

    /* JADX INFO: renamed from: x */
    private boolean f23759x = false;

    /* JADX INFO: renamed from: y */
    private String f23760y = "WATERFALL";

    /* JADX INFO: renamed from: z */
    private int f23761z = 0;

    /* JADX INFO: renamed from: A */
    private boolean f23716A = false;

    /* JADX INFO: renamed from: B */
    private boolean f23717B = false;

    /* JADX INFO: renamed from: C */
    private String f23718C = null;

    /* JADX INFO: renamed from: D */
    protected int f23719D = 0;

    /* JADX INFO: renamed from: I */
    protected boolean f23724I = false;

    /* JADX INFO: renamed from: J */
    protected boolean f23725J = false;

    /* JADX INFO: renamed from: K */
    protected long f23726K = 0;

    /* JADX INFO: renamed from: L */
    protected Handler f23727L = new a(Looper.getMainLooper());

    /* JADX INFO: renamed from: M */
    private boolean f23728M = false;

    /* JADX INFO: renamed from: N */
    private boolean f23729N = false;

    /* JADX INFO: renamed from: O */
    private ViewGroup f23730O = null;

    /* JADX INFO: renamed from: T */
    private boolean f23735T = true;

    /* JADX INFO: renamed from: com.beizi.fusion.e2$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 1) {
                AbstractC6426n3 abstractC6426n3 = AbstractC6157e2.this.f23739d;
                if (abstractC6426n3 == null || abstractC6426n3.m23266n() >= 1 || AbstractC6157e2.this.f23739d.m23277z() == 2) {
                    return;
                }
                AbstractC6157e2.this.mo20389A0();
                return;
            }
            if (i == 2) {
                AbstractC6396mh.m23010c("BeiZis", "before handleAdClose");
                AbstractC6157e2.this.m20863c0();
                AbstractC6157e2.this.m20900y();
            } else if (i == 3 && message.obj != null) {
                AbstractC6157e2.this.mo20846a(message);
                AbstractC6157e2.this.m20825K0();
                if (AbstractC6157e2.this.m20833Q()) {
                    return;
                }
                AbstractC6157e2.this.m20842a(message.arg1);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.e2$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements BZLpView.InterfaceC6701d {
        public b() {
        }

        @Override // com.beizi.fusion.widget.BZLpView.InterfaceC6701d
        public void onDetachedFromWindow() {
            AbstractC6157e2.this.mo20835U();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.e2$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (AbstractC6157e2.this.f23735T) {
                    AbstractC6157e2.this.m20803Y();
                    AbstractC6157e2.this.mo20835U();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: K */
    private boolean m20801K() {
        return m20823J() && m20814E();
    }

    /* JADX INFO: renamed from: R */
    private boolean m20802R() {
        C6371lk c6371lk = this.f23736a;
        return (c6371lk == null || c6371lk.m22776c()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public void m20803Y() {
        BZLpView bZLpView;
        BZLpView bZLpView2;
        try {
            ViewGroup viewGroup = this.f23730O;
            if (viewGroup != null && (bZLpView2 = this.f23731P) != null) {
                viewGroup.removeView(bZLpView2);
            }
            this.f23730O = null;
            ViewGroup viewGroup2 = this.f23733R;
            if (viewGroup2 != null && (bZLpView = this.f23731P) != null) {
                viewGroup2.removeView(bZLpView);
            }
            this.f23733R = null;
            this.f23731P = null;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m20805a(String str) {
        return false;
    }

    /* JADX INFO: renamed from: e */
    private void m20807e() {
        Timer timer;
        StringBuilder sb = new StringBuilder();
        sb.append("mAdLifeManager != null ? ");
        sb.append(this.f23739d != null);
        AbstractC6396mh.m23009b("BeiZis", sb.toString());
        if (this.f23739d != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("enter cancelExposureTaskIfNeed (System.currentTimeMillis() - mStartLoadTime) = ");
            sb2.append(System.currentTimeMillis() - this.f23758w);
            sb2.append(",mAdLifeManager.getValidExposureTime() = ");
            sb2.append(this.f23739d.m23218A());
            sb2.append(",mExposureTimerTask != null ? ");
            sb2.append(this.f23756u != null);
            sb2.append(",mExposureTimer != null ? ");
            sb2.append(this.f23757v != null);
            AbstractC6396mh.m23009b("BeiZis", sb2.toString());
        }
        if (this.f23739d == null || System.currentTimeMillis() - this.f23758w >= this.f23739d.m23218A() || this.f23756u == null || (timer = this.f23757v) == null) {
            return;
        }
        timer.cancel();
        m20899x0();
    }

    /* JADX INFO: renamed from: A */
    public void m20808A() {
        m20889r0();
    }

    /* JADX INFO: renamed from: A0 */
    public abstract void mo20389A0();

    /* JADX INFO: renamed from: B */
    public void m20809B() {
        m20870f0();
        AbstractC6426n3 abstractC6426n3 = this.f23739d;
        if (abstractC6426n3 != null) {
            abstractC6426n3.m23233a(10140);
        }
    }

    /* JADX INFO: renamed from: B0 */
    public abstract void mo20390B0();

    /* JADX INFO: renamed from: C */
    public void m20810C() {
        AbstractC6426n3 abstractC6426n3 = this.f23739d;
        if (abstractC6426n3 != null) {
            this.f23736a = abstractC6426n3.m23272t();
        }
        AdSpacesBean.BuyerBean buyerBean = this.f23740e;
        if (buyerBean != null) {
            this.f23738c = buyerBean.getBuyerSpaceUuId();
        }
    }

    /* JADX INFO: renamed from: C0 */
    public void m20811C0() {
        try {
            C6217g5 c6217g5 = this.f23720E;
            if (c6217g5 == null) {
                this.f23722G = 0;
                return;
            }
            int iM21445c = c6217g5.m21445c();
            this.f23721F = iM21445c;
            if (iM21445c != 0) {
                this.f23722G = this.f23720E.m21449f() + 1;
            } else {
                this.f23722G = 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: D */
    public void m20812D() {
        C6371lk c6371lk = this.f23736a;
        if (c6371lk != null) {
            c6371lk.m22773a().m24356a(this.f23740e, this.f23741f);
        }
    }

    /* JADX INFO: renamed from: D0 */
    public void mo20813D0() {
    }

    /* JADX INFO: renamed from: E */
    public boolean m20814E() {
        return this.f23728M;
    }

    /* JADX INFO: renamed from: E0 */
    public void m20815E0() {
        this.f23726K = System.currentTimeMillis() + 1000;
    }

    /* JADX INFO: renamed from: F */
    public boolean m20816F() {
        return "BPDI".equalsIgnoreCase(m20879l());
    }

    /* JADX INFO: renamed from: F0 */
    public void m20817F0() {
        if (m20823J()) {
            m20862c(3);
        }
    }

    /* JADX INFO: renamed from: G */
    public boolean m20818G() {
        return "C2S".equalsIgnoreCase(m20879l());
    }

    /* JADX INFO: renamed from: G0 */
    public void m20819G0() {
        if (m20897w() != 3) {
            AbstractC6396mh.m23008a("BeiZisBid", "mWorker = " + this + ",set ad suc");
            m20862c(2);
        }
    }

    /* JADX INFO: renamed from: H */
    public boolean m20820H() {
        return "S2S".equalsIgnoreCase(m20879l());
    }

    /* JADX INFO: renamed from: H0 */
    public abstract void mo20391H0();

    /* JADX INFO: renamed from: I */
    public boolean m20821I() {
        return m20820H() || m20818G();
    }

    /* JADX INFO: renamed from: I0 */
    public void m20822I0() {
        C6371lk c6371lk = this.f23736a;
        if (c6371lk != null) {
            c6371lk.m22773a().m24357a(this.f23738c, this.f23737b);
        }
    }

    /* JADX INFO: renamed from: J */
    public boolean m20823J() {
        return m20818G();
    }

    /* JADX INFO: renamed from: J0 */
    public void m20824J0() {
        if (this.f23739d == null || !m20828M()) {
            return;
        }
        AbstractC6426n3 abstractC6426n3 = this.f23739d;
        abstractC6426n3.m23247a("290.300", abstractC6426n3.m23268p(), new EventItem("290.300", String.valueOf(System.currentTimeMillis()), mo20402x(), this.f23744i));
    }

    /* JADX INFO: renamed from: K0 */
    public void m20825K0() {
        if (this.f23739d == null || !m20828M()) {
            return;
        }
        AbstractC6426n3 abstractC6426n3 = this.f23739d;
        abstractC6426n3.m23247a("280.500", abstractC6426n3.m23268p(), new EventItem("280.500", String.valueOf(System.currentTimeMillis()), mo20402x(), this.f23744i));
    }

    /* JADX INFO: renamed from: L */
    public boolean m20826L() {
        return m20823J() && !m20814E();
    }

    /* JADX INFO: renamed from: L0 */
    public void m20827L0() {
        if (this.f23739d == null || !m20828M()) {
            return;
        }
        AbstractC6426n3 abstractC6426n3 = this.f23739d;
        abstractC6426n3.m23247a("255.200", abstractC6426n3.m23268p(), new EventItem("255.200", String.valueOf(System.currentTimeMillis()), mo20402x(), this.f23744i));
    }

    /* JADX INFO: renamed from: M */
    public boolean m20828M() {
        return "WATERFALL".equalsIgnoreCase(m20879l());
    }

    /* JADX INFO: renamed from: M0 */
    public void m20829M0() {
        if (this.f23739d == null || !m20828M()) {
            return;
        }
        AbstractC6426n3 abstractC6426n3 = this.f23739d;
        abstractC6426n3.m23247a("280.300", abstractC6426n3.m23268p(), new EventItem("280.300", String.valueOf(System.currentTimeMillis()), mo20402x(), this.f23744i));
    }

    /* JADX INFO: renamed from: N */
    public boolean m20830N() {
        return m20828M() || m20816F();
    }

    /* JADX INFO: renamed from: O */
    public boolean m20831O() {
        return ((this.f23721F == 0 && this.f23724I && !this.f23725J) || this.f23722G == 2) ? false : true;
    }

    /* JADX INFO: renamed from: P */
    public boolean m20832P() {
        try {
            C6217g5 c6217g5 = this.f23720E;
            if (c6217g5 != null) {
                if (c6217g5.m21447d() == 1) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: Q */
    public boolean m20833Q() {
        return this.f23716A;
    }

    /* JADX INFO: renamed from: S */
    public abstract boolean mo20392S();

    /* JADX INFO: renamed from: T */
    public void mo20834T() {
    }

    /* JADX INFO: renamed from: U */
    public void mo20835U() {
    }

    /* JADX INFO: renamed from: V */
    public void mo20836V() {
    }

    /* JADX INFO: renamed from: W */
    public boolean m20837W() {
        AbstractC6426n3 abstractC6426n3 = this.f23739d;
        if (abstractC6426n3 == null || !abstractC6426n3.m23228Q()) {
            return false;
        }
        return m20830N() || m20821I();
    }

    /* JADX INFO: renamed from: X */
    public boolean m20838X() {
        if (this.f23739d != null) {
            AbstractC6396mh.m23009b("BeiZis", "adStatus = " + this.f23739d.m23266n());
        }
        AbstractC6426n3 abstractC6426n3 = this.f23739d;
        return abstractC6426n3 != null && abstractC6426n3.m23266n() < 1;
    }

    /* JADX INFO: renamed from: Z */
    public void m20839Z() {
        if (this.f23736a != null) {
            AbstractC6396mh.m23009b("BeiZis", "channel " + this.f23738c + " reportAdClick mManagerObserver.mChannelResultStatus.getStatus(channel)  = " + this.f23736a.f25009h.m24360a(this.f23738c));
            this.f23736a.f25009h.m24362a(this.f23738c, 7);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo20393a(Activity activity) {
    }

    /* JADX INFO: renamed from: a */
    public void m20844a(Context context) {
    }

    /* JADX INFO: renamed from: a */
    public void mo20847a(ViewGroup viewGroup) {
    }

    /* JADX INFO: renamed from: a */
    public void mo20848a(ViewGroup viewGroup, List list) {
    }

    /* JADX INFO: renamed from: a */
    public void mo20849a(UnifiedSplashActionData unifiedSplashActionData) {
    }

    /* JADX INFO: renamed from: a */
    public void m20852a(ChannelBidResult channelBidResult) {
    }

    /* JADX INFO: renamed from: a */
    public void mo20853a(BZUnifiedAdActionData bZUnifiedAdActionData) {
    }

    /* JADX INFO: renamed from: a0 */
    public void m20856a0() {
        if (this.f23736a != null) {
            AbstractC6396mh.m23009b("BeiZis", "channel " + this.f23738c + " reportAdClickCallBack mManagerObserver.mChannelResultStatus.getStatus(channel)  = " + this.f23736a.f25009h.m24360a(this.f23738c));
            this.f23736a.f25009h.m24362a(this.f23738c, 17);
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo20858b(int i) {
    }

    /* JADX INFO: renamed from: b */
    public void m20859b(ChannelBidResult channelBidResult) {
    }

    /* JADX INFO: renamed from: b0 */
    public void m20861b0() {
        if (this.f23736a != null) {
            AbstractC6396mh.m23009b("BeiZis", "channel " + this.f23738c + " reportAdClickClose mManagerObserver.mChannelResultStatus.getStatus(channel)  = " + this.f23736a.f25009h.m24360a(this.f23738c));
            this.f23736a.f25009h.m24362a(this.f23738c, 8);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m20862c(int i) {
        this.f23748m = i;
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo20394c(Map map);

    /* JADX INFO: renamed from: c0 */
    public void m20863c0() {
        if (this.f23736a != null) {
            AbstractC6396mh.m23009b("BeiZis", "channel " + this.f23738c + " reportAdClose mManagerObserver.mChannelResultStatus.getStatus(channel)  = " + this.f23736a.f25009h.m24360a(this.f23738c));
            this.f23736a.f25009h.m24362a(this.f23738c, 9);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m20865d(int i) {
        this.f23746k = i;
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo20395d(Map map);

    /* JADX INFO: renamed from: d0 */
    public void m20866d0() {
        if (this.f23736a != null) {
            AbstractC6396mh.m23009b("BeiZis", "channel " + this.f23738c + " reportAdClickCallBack mManagerObserver.mChannelResultStatus.getStatus(channel)  = " + this.f23736a.f25009h.m24360a(this.f23738c));
            this.f23736a.f25009h.m24362a(this.f23738c, 22);
        }
    }

    /* JADX INFO: renamed from: e0 */
    public void m20868e0() {
        if (this.f23736a != null) {
            AbstractC6396mh.m23009b("BeiZis", "channel " + this.f23738c + " reportAdExposure mManagerObserver.mChannelResultStatus.getStatus(channel) = " + this.f23736a.f25009h.m24360a(this.f23738c));
            this.f23736a.f25009h.m24362a(this.f23738c, 6);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m20869f() {
        if (this.f23742g == null && this.f23739d != null && m20802R()) {
            this.f23742g = this.f23739d.m23230a(this);
        }
    }

    /* JADX INFO: renamed from: f0 */
    public void m20870f0() {
        if (m20802R()) {
            m20817F0();
            if (m20826L()) {
                m20878k0();
                m20865d(3);
            }
            AbstractC6396mh.m23009b("BeiZis", "channel " + this.f23738c + " reportAdLoadFail mManagerObserver.mChannelResultStatus.getStatus(channel) = " + this.f23736a.f25009h.m24360a(this.f23738c));
            if (m20801K()) {
                return;
            }
            this.f23736a.f25009h.m24362a(this.f23738c, 11);
        }
    }

    /* JADX INFO: renamed from: g */
    public void mo20396g() {
        Handler handler = this.f23727L;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        m20803Y();
    }

    /* JADX INFO: renamed from: g0 */
    public void m20871g0() {
        if (m20802R()) {
            if (m20818G()) {
                m20880l0();
            }
            if (m20826L()) {
                m20865d(2);
                m20901y0();
            }
            mo20403z();
            AbstractC6396mh.m23009b("BeiZis", "channel " + this.f23738c + " reportAdLoaded mManagerObserver.mChannelResultStatus.getStatus(channel) = " + this.f23736a.f25009h.m24360a(this.f23738c));
            if (m20801K()) {
                return;
            }
            this.f23736a.f25009h.m24362a(this.f23738c, 4);
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract EnumC6102c2 mo20397h();

    /* JADX INFO: renamed from: h0 */
    public void m20872h0() {
        if (this.f23736a != null) {
            AbstractC6396mh.m23009b("BeiZis", "channel " + this.f23738c + " reportAdRequest mManagerObserver.mChannelResultStatus.getStatus(channel) = " + this.f23736a.f25009h.m24360a(this.f23738c));
            this.f23736a.f25009h.m24362a(this.f23738c, 3);
        }
    }

    /* JADX INFO: renamed from: i */
    public Map m20873i() {
        Map mapM23276y;
        Object obj;
        try {
            HashMap map = new HashMap();
            AbstractC6426n3 abstractC6426n3 = this.f23739d;
            if (abstractC6426n3 != null && (mapM23276y = abstractC6426n3.m23276y()) != null && mapM23276y.containsKey("materialInfo") && (obj = mapM23276y.get("materialInfo")) != null && (obj instanceof Integer)) {
                map.put("materialInfo", (Integer) obj);
            }
            map.put("auctionInfo", 1);
            map.put("sensorInfo", 1);
            return map;
        } catch (Exception unused) {
            return Collections.EMPTY_MAP;
        }
    }

    /* JADX INFO: renamed from: i0 */
    public void m20874i0() {
        if (this.f23736a != null) {
            AbstractC6396mh.m23009b("BeiZis", "channel " + this.f23738c + " reportAdRewarded mManagerObserver.mChannelResultStatus.getStatus(channel)  = " + this.f23736a.f25009h.m24360a(this.f23738c));
            this.f23736a.f25009h.m24362a(this.f23738c, 12);
        }
    }

    /* JADX INFO: renamed from: j */
    public List m20875j() {
        Map mapM23276y;
        try {
            AbstractC6426n3 abstractC6426n3 = this.f23739d;
            if (abstractC6426n3 != null && (mapM23276y = abstractC6426n3.m23276y()) != null && mapM23276y.containsKey("orderList")) {
                Object obj = mapM23276y.get("orderList");
                if (obj instanceof List) {
                    return (List) obj;
                }
            }
        } catch (Exception unused) {
        }
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: j0 */
    public void m20876j0() {
        if (this.f23736a != null) {
            AbstractC6396mh.m23009b("BeiZis", "channel " + this.f23738c + " reportAdShow mManagerObserver.mChannelResultStatus.getStatus(channel) = " + this.f23736a.f25009h.m24360a(this.f23738c));
            this.f23736a.f25009h.m24362a(this.f23738c, 5);
        }
    }

    /* JADX INFO: renamed from: k */
    public int m20877k() {
        C6551rh c6551rhM21448e;
        try {
            C6217g5 c6217g5 = this.f23720E;
            if (c6217g5 == null || (c6551rhM21448e = c6217g5.m21448e()) == null) {
                return 0;
            }
            int iM24174a = c6551rhM21448e.m24174a();
            if (iM24174a > 0) {
                if (c6551rhM21448e.m24183e() != 2) {
                    return 0;
                }
            }
            return iM24174a;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: k0 */
    public void m20878k0() {
        if (this.f23736a != null) {
            AbstractC6396mh.m23009b("BeiZis", "channel " + this.f23738c + " reportParticipateBid mManagerObserver.mBidChannelStatus.getStatus(channel)  = " + this.f23736a.f25013l.m24360a(this.f23738c));
        }
    }

    /* JADX INFO: renamed from: l */
    public String m20879l() {
        return this.f23760y;
    }

    /* JADX INFO: renamed from: l0 */
    public void m20880l0() {
        if (this.f23736a == null || !"C2S".equalsIgnoreCase(m20879l())) {
            return;
        }
        AbstractC6396mh.m23009b("BeiZis", "channel " + this.f23738c + " reportC2SPrice mManagerObserver.mChannelResultStatus.getStatus(channel) = " + this.f23736a.f25009h.m24360a(this.f23738c));
        this.f23736a.f25009h.m24362a(this.f23738c, 20);
    }

    /* JADX INFO: renamed from: m */
    public abstract AdSpacesBean.BuyerBean mo20398m();

    /* JADX INFO: renamed from: m0 */
    public void m20881m0() {
        if (this.f23736a != null) {
            AbstractC6396mh.m23009b("BeiZis", "channel " + this.f23738c + " reportChannelClickEnhance GrayPass mManagerObserver.mChannelClickEnhanceStatus.getStatus(channel)  = " + this.f23736a.f25011j.m24360a(this.f23738c));
            this.f23736a.f25011j.m24362a(this.f23738c, 1);
        }
    }

    /* JADX INFO: renamed from: n */
    public abstract String mo20399n();

    /* JADX INFO: renamed from: n0 */
    public void m20882n0() {
        if (this.f23736a != null) {
            AbstractC6396mh.m23009b("BeiZis", "channel " + this.f23738c + " reportChannelClickEnhance LayerPass mManagerObserver.mChannelClickEnhanceStatus.getStatus(channel)  = " + this.f23736a.f25011j.m24360a(this.f23738c));
            this.f23736a.f25011j.m24362a(this.f23738c, 3);
        }
    }

    /* JADX INFO: renamed from: o */
    public Map mo20883o() {
        return null;
    }

    /* JADX INFO: renamed from: o0 */
    public void m20884o0() {
        if (this.f23736a != null) {
            AbstractC6396mh.m23009b("BeiZis", "channel " + this.f23738c + " reportChannelClickEnhance RandomPass mManagerObserver.mChannelClickEnhanceStatus.getStatus(channel)  = " + this.f23736a.f25011j.m24360a(this.f23738c));
            this.f23736a.f25011j.m24362a(this.f23738c, 2);
        }
    }

    /* JADX INFO: renamed from: p */
    public JSONObject mo20400p() {
        return null;
    }

    /* JADX INFO: renamed from: p0 */
    public void m20885p0() {
        if (this.f23736a != null) {
            AbstractC6396mh.m23009b("BeiZis", "channel " + this.f23738c + " reportChannelClickEnhance ReduceArea mManagerObserver.mChannelClickEnhanceStatus.getStatus(channel)  = " + this.f23736a.f25011j.m24360a(this.f23738c));
            this.f23736a.f25011j.m24362a(this.f23738c, 4);
        }
    }

    /* JADX INFO: renamed from: q */
    public NativeUnifiedAdResponse mo20886q() {
        return null;
    }

    /* JADX INFO: renamed from: q0 */
    public void m20887q0() {
        C6371lk c6371lk = this.f23736a;
        if (c6371lk != null) {
            c6371lk.f25010i.m24362a(this.f23738c, 4);
        }
    }

    /* JADX INFO: renamed from: r */
    public View mo20888r() {
        return null;
    }

    /* JADX INFO: renamed from: r0 */
    public void m20889r0() {
        C6371lk c6371lk = this.f23736a;
        if (c6371lk != null) {
            c6371lk.f25010i.m24362a(this.f23738c, 1);
            this.f23736a.f25010i.m24362a(this.f23738c, 4);
        }
    }

    /* JADX INFO: renamed from: s */
    public String mo20401s() {
        return null;
    }

    /* JADX INFO: renamed from: s0 */
    public void m20890s0() {
        C6371lk c6371lk = this.f23736a;
        if (c6371lk != null) {
            c6371lk.f25010i.m24362a(this.f23738c, 9);
            AbstractC6396mh.m23008a("BeiZis", "channel == ---reportComparisonSendLossNotification---" + mo20402x());
        }
    }

    /* JADX INFO: renamed from: t */
    public String m20891t() {
        AbstractC6426n3 abstractC6426n3;
        if (!"S2S".equals(m20879l()) || (abstractC6426n3 = this.f23739d) == null) {
            return null;
        }
        String strM23269q = abstractC6426n3.m23269q();
        if (TextUtils.isEmpty(strM23269q)) {
            return null;
        }
        return strM23269q;
    }

    /* JADX INFO: renamed from: t0 */
    public void m20892t0() {
        C6371lk c6371lk = this.f23736a;
        if (c6371lk != null) {
            c6371lk.f25010i.m24362a(this.f23738c, 8);
            AbstractC6396mh.m23008a("BeiZis", "channel == ---reportComparisonSendWinNotification---" + mo20402x());
        }
    }

    /* JADX INFO: renamed from: u */
    public EnumC6623u5 m20893u() {
        return this.f23742g;
    }

    /* JADX INFO: renamed from: u0 */
    public void m20894u0() {
        C6371lk c6371lk = this.f23736a;
        if (c6371lk != null) {
            c6371lk.f25010i.m24362a(this.f23738c, 3);
            AbstractC6396mh.m23008a("BeiZis", "channel == ---reportComparisonSuccess---" + mo20402x());
        }
    }

    /* JADX INFO: renamed from: v */
    public int m20895v() {
        return this.f23719D;
    }

    /* JADX INFO: renamed from: v0 */
    public void m20896v0() {
        if (this.f23736a != null) {
            AbstractC6396mh.m23009b("BeiZis", "channel " + this.f23738c + " reportInitBegin mManagerObserver.mChannelResultStatus.getStatus(channel) = " + this.f23736a.f25009h.m24360a(this.f23738c));
            this.f23736a.f25009h.m24362a(this.f23738c, 1);
        }
    }

    /* JADX INFO: renamed from: w */
    public int m20897w() {
        return this.f23748m;
    }

    /* JADX INFO: renamed from: w0 */
    public void m20898w0() {
        if (this.f23736a != null) {
            AbstractC6396mh.m23009b("BeiZis", "channel " + this.f23738c + " reportInitEnd mManagerObserver.mChannelResultStatus.getStatus(channel) = " + this.f23736a.f25009h.m24360a(this.f23738c));
            this.f23736a.f25009h.m24362a(this.f23738c, 2);
        }
    }

    /* JADX INFO: renamed from: x */
    public abstract String mo20402x();

    /* JADX INFO: renamed from: x0 */
    public void m20899x0() {
        if (this.f23736a != null) {
            AbstractC6396mh.m23009b("BeiZis", "channel " + this.f23738c + " reportNotEnoughExposureTime mManagerObserver.mChannelResultStatus.getStatus(channel) = " + this.f23736a.f25009h.m24360a(this.f23738c));
            this.f23736a.f25009h.m24362a(this.f23738c, 14);
        }
    }

    /* JADX INFO: renamed from: y */
    public void m20900y() {
        if ((this.f23752q || this.f23739d == null) && !m20805a(mo20402x())) {
            return;
        }
        this.f23739d.m23254c(mo20402x());
        this.f23752q = true;
        if (this.f23759x) {
            m20807e();
        }
    }

    /* JADX INFO: renamed from: y0 */
    public void m20901y0() {
        if (this.f23736a == null || this.f23717B) {
            return;
        }
        AbstractC6396mh.m23009b("BeiZis", "channel " + this.f23738c + " reportParticipateBid mManagerObserver.mBidChannelStatus.getStatus(channel)  = " + this.f23736a.f25013l.m24360a(this.f23738c));
        this.f23717B = true;
    }

    /* JADX INFO: renamed from: z */
    public abstract void mo20403z();

    /* JADX INFO: renamed from: z0 */
    public void m20902z0() {
        if (this.f23736a != null) {
            AbstractC6396mh.m23009b("BeiZis", "channel " + this.f23738c + " reportValidTimeExposure mManagerObserver.mChannelResultStatus.getStatus(channel) = " + this.f23736a.f25009h.m24360a(this.f23738c));
            this.f23736a.f25009h.m24362a(this.f23738c, 13);
        }
    }

    @Override // com.beizi.fusion.InterfaceC6074b2
    /* JADX INFO: renamed from: c */
    public void mo20067c() {
        if (mo20397h() != EnumC6102c2.ADSHOW) {
            m20887q0();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m20864d() {
        m20894u0();
    }

    /* JADX INFO: renamed from: b */
    public void m20860b(String str) {
        this.f23760y = str;
    }

    /* JADX INFO: renamed from: b */
    public JSONObject m20857b(Map map) {
        if (map == null) {
            return null;
        }
        try {
            if (!map.containsKey("materialInfo")) {
                return null;
            }
            String str = (String) map.get("materialInfo");
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return new JSONObject(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20851a(AdSpacesBean.ForwardBean forwardBean) {
        this.f23741f = forwardBean;
    }

    /* JADX INFO: renamed from: a */
    public void m20850a(AdSpacesBean.BuyerBean buyerBean) {
        this.f23740e = buyerBean;
    }

    /* JADX INFO: renamed from: a */
    public void m20855a(boolean z) {
        this.f23750o = z;
    }

    /* JADX INFO: renamed from: a */
    public void m20843a(long j) {
        this.f23751p = j;
    }

    /* JADX INFO: renamed from: a */
    public void mo20846a(Message message) {
        EventBean eventBean;
        if (this.f23736a == null || (eventBean = this.f23737b) == null) {
            return;
        }
        eventBean.setError(String.valueOf(message.obj));
        this.f23737b.setErrorCode(String.valueOf(message.arg1));
        m20822I0();
        m20870f0();
        this.f23737b.setError(null);
        this.f23737b.setErrorCode(null);
        m20822I0();
    }

    /* JADX INFO: renamed from: e */
    public void m20867e(Map map) {
        Object obj;
        if (map == null) {
            return;
        }
        try {
            if (map.containsKey("rollback4v") && (obj = map.get("rollback4v")) != null && (obj instanceof Integer) && ((Integer) obj).intValue() != 0) {
                C6529qm.m24020b().m24022a(this.f23739d.m23275x(), 2);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20842a(int i) {
        AdSpacesBean.BuyerBean buyerBean;
        if (this.f23745j == EnumC6102c2.ADLOAD && (buyerBean = this.f23740e) != null && !TextUtils.isEmpty(buyerBean.getBuyerSpaceUuId()) && !TextUtils.isEmpty(this.f23739d.m23219B()) && this.f23740e.getBuyerSpaceUuId().equals(this.f23739d.m23219B())) {
            this.f23745j = EnumC6102c2.ADFAIL;
            this.f23739d.m23242a(this.f23740e.getBuyerSpaceUuId(), i);
            return;
        }
        this.f23745j = EnumC6102c2.ADFAIL;
        if (this.f23739d == null || this.f23741f == null) {
            return;
        }
        if (m20838X()) {
            this.f23739d.m23238a(this.f23741f.getComponent(), m20879l(), true, i);
        } else {
            AbstractC6396mh.m23010c("BeiZis", "fail distribute direct fail");
            this.f23739d.m23233a(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20854a(String str, int i) {
        if (m20802R()) {
            Message messageObtainMessage = this.f23727L.obtainMessage(3, str);
            messageObtainMessage.arg1 = i;
            this.f23727L.sendMessage(messageObtainMessage);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20841a(double d) {
        if (d > 0.0d) {
            if ("BEIZI".equalsIgnoreCase(mo20402x())) {
                this.f23740e.setAvgPrice(d);
                EventBean eventBean = this.f23737b;
                if (eventBean != null) {
                    eventBean.setBeiZiPrice(String.valueOf(d));
                }
            }
            if (m20821I()) {
                this.f23740e.setBidPrice(d);
                EventBean eventBean2 = this.f23737b;
                if (eventBean2 != null) {
                    eventBean2.setBidPrice(String.valueOf(d));
                }
            }
            m20822I0();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x015a A[Catch: Exception -> 0x005c, TryCatch #1 {Exception -> 0x005c, blocks: (B:6:0x000c, B:9:0x0014, B:12:0x001a, B:15:0x0022, B:18:0x002a, B:20:0x0030, B:23:0x005f, B:27:0x007a, B:58:0x0138, B:60:0x015a, B:67:0x017f, B:69:0x0185, B:71:0x0189, B:73:0x0194, B:83:0x01a7, B:85:0x01ab, B:86:0x01af, B:81:0x01a2, B:82:0x01a5, B:62:0x0162, B:63:0x0168, B:66:0x016f, B:56:0x012f, B:28:0x008a), top: B:91:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0194 A[Catch: Exception -> 0x005c, TryCatch #1 {Exception -> 0x005c, blocks: (B:6:0x000c, B:9:0x0014, B:12:0x001a, B:15:0x0022, B:18:0x002a, B:20:0x0030, B:23:0x005f, B:27:0x007a, B:58:0x0138, B:60:0x015a, B:67:0x017f, B:69:0x0185, B:71:0x0189, B:73:0x0194, B:83:0x01a7, B:85:0x01ab, B:86:0x01af, B:81:0x01a2, B:82:0x01a5, B:62:0x0162, B:63:0x0168, B:66:0x016f, B:56:0x012f, B:28:0x008a), top: B:91:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ab A[Catch: Exception -> 0x005c, TryCatch #1 {Exception -> 0x005c, blocks: (B:6:0x000c, B:9:0x0014, B:12:0x001a, B:15:0x0022, B:18:0x002a, B:20:0x0030, B:23:0x005f, B:27:0x007a, B:58:0x0138, B:60:0x015a, B:67:0x017f, B:69:0x0185, B:71:0x0189, B:73:0x0194, B:83:0x01a7, B:85:0x01ab, B:86:0x01af, B:81:0x01a2, B:82:0x01a5, B:62:0x0162, B:63:0x0168, B:66:0x016f, B:56:0x012f, B:28:0x008a), top: B:91:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01af A[Catch: Exception -> 0x005c, TRY_LEAVE, TryCatch #1 {Exception -> 0x005c, blocks: (B:6:0x000c, B:9:0x0014, B:12:0x001a, B:15:0x0022, B:18:0x002a, B:20:0x0030, B:23:0x005f, B:27:0x007a, B:58:0x0138, B:60:0x015a, B:67:0x017f, B:69:0x0185, B:71:0x0189, B:73:0x0194, B:83:0x01a7, B:85:0x01ab, B:86:0x01af, B:81:0x01a2, B:82:0x01a5, B:62:0x0162, B:63:0x0168, B:66:0x016f, B:56:0x012f, B:28:0x008a), top: B:91:0x000c }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m20845a(Context context, ViewGroup viewGroup, String str) {
        C6217g5 c6217g5;
        C6551rh c6551rhM21448e;
        int width;
        int height;
        int iM25097a;
        int iM25097a2;
        int iM25097a3;
        int iM25097a4;
        int iM24181d;
        Handler handler;
        if (context == null || viewGroup == null) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(str) && (c6217g5 = this.f23720E) != null && (c6551rhM21448e = c6217g5.m21448e()) != null && c6551rhM21448e.m24183e() != 0) {
                if (this.f23732Q) {
                    C6205fl c6205fl = new C6205fl();
                    c6205fl.m21231f("0");
                    c6205fl.m21233g("0");
                    c6205fl.m21229e("100%");
                    c6205fl.m21225c("100%");
                    c6551rhM21448e.m24178b(2);
                    c6551rhM21448e.m24182d(1);
                    c6551rhM21448e.m24180c(0);
                    c6551rhM21448e.m24175a(0);
                    c6551rhM21448e.m24176a(c6205fl);
                    this.f23720E.m21441a(c6551rhM21448e);
                    m20803Y();
                    this.f23735T = false;
                }
                this.f23732Q = true;
                this.f23733R = viewGroup;
                BZLpView bZLpView = new BZLpView(context);
                this.f23731P = bZLpView;
                bZLpView.setData(str);
                int iM24177b = c6551rhM21448e.m24177b();
                C6205fl c6205flM24179c = c6551rhM21448e.m24179c();
                if (iM24177b != 0 && iM24177b != 1) {
                    width = AbstractC6670vo.m25116j(context);
                    height = AbstractC6670vo.m25113g(context) + AbstractC6670vo.m25097a(context, 44.0f);
                } else {
                    width = viewGroup.getWidth();
                    height = viewGroup.getHeight();
                }
                if (c6205flM24179c != null) {
                    try {
                        String strM21228e = c6205flM24179c.m21228e();
                        String strM21224c = c6205flM24179c.m21224c();
                        String strM21230f = c6205flM24179c.m21230f();
                        String strM21232g = c6205flM24179c.m21232g();
                        if (strM21228e.endsWith("%")) {
                            iM25097a = (Integer.parseInt(strM21228e.substring(0, strM21228e.indexOf("%"))) * width) / 100;
                        } else {
                            iM25097a = AbstractC6670vo.m25097a(context, Integer.parseInt(strM21228e));
                        }
                        try {
                            if (strM21224c.endsWith("%")) {
                                iM25097a2 = (Integer.parseInt(strM21224c.substring(0, strM21224c.indexOf("%"))) * height) / 100;
                            } else {
                                iM25097a2 = AbstractC6670vo.m25097a(context, Integer.parseInt(strM21224c));
                            }
                            try {
                                if (strM21230f.endsWith("%")) {
                                    iM25097a3 = (Integer.parseInt(strM21230f.substring(0, strM21230f.indexOf("%"))) * width) / 100;
                                } else {
                                    iM25097a3 = AbstractC6670vo.m25097a(context, Integer.parseInt(strM21230f));
                                }
                                try {
                                    if (strM21232g.endsWith("%")) {
                                        iM25097a4 = (Integer.parseInt(strM21232g.substring(0, strM21232g.indexOf("%"))) * height) / 100;
                                    } else {
                                        iM25097a4 = AbstractC6670vo.m25097a(context, Integer.parseInt(strM21232g));
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    e.printStackTrace();
                                    iM25097a4 = 0;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                iM25097a3 = 0;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            iM25097a2 = 0;
                            iM25097a3 = iM25097a2;
                            e.printStackTrace();
                            iM25097a4 = 0;
                            this.f23731P.setLayoutParams(new FrameLayout.LayoutParams(iM25097a, iM25097a2));
                            this.f23731P.setX(iM25097a3);
                            this.f23731P.setY(iM25097a4);
                            this.f23731P.setOnDetachedFromWindowListener(new b());
                            if (iM24177b != 0) {
                            }
                            iM24181d = c6551rhM21448e.m24181d();
                            if (iM24181d > 0) {
                                handler.postDelayed(new c(), iM24181d);
                            }
                            if (iM24177b != 0) {
                            }
                            if (!this.f23734S) {
                            }
                        }
                    } catch (Exception e4) {
                        e = e4;
                        iM25097a = 0;
                        iM25097a2 = 0;
                    }
                } else {
                    iM25097a4 = 0;
                    iM25097a = 0;
                    iM25097a2 = 0;
                    iM25097a3 = 0;
                }
                this.f23731P.setLayoutParams(new FrameLayout.LayoutParams(iM25097a, iM25097a2));
                this.f23731P.setX(iM25097a3);
                this.f23731P.setY(iM25097a4);
                this.f23731P.setOnDetachedFromWindowListener(new b());
                if (iM24177b != 0) {
                    viewGroup.addView(this.f23731P, 0);
                } else if (iM24177b == 1) {
                    viewGroup.addView(this.f23731P);
                } else {
                    View rootView = viewGroup.getRootView();
                    if (rootView == null) {
                        return;
                    }
                    ViewGroup viewGroup2 = (ViewGroup) rootView.findViewById(android.R.id.content);
                    this.f23730O = viewGroup2;
                    viewGroup2.addView(this.f23731P);
                }
                iM24181d = c6551rhM21448e.m24181d();
                if (iM24181d > 0 && (handler = this.f23727L) != null) {
                    handler.postDelayed(new c(), iM24181d);
                }
                if (iM24177b != 0) {
                    this.f23734S = true;
                } else if ((iM25097a3 < width && iM25097a3 > (-width)) || (iM25097a4 < height && iM25097a4 > (-height))) {
                    this.f23734S = false;
                } else {
                    this.f23734S = true;
                }
                if (!this.f23734S) {
                    mo20835U();
                } else {
                    mo20834T();
                }
            }
        } catch (Exception e5) {
            e5.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public String m20840a(Map map) {
        if (map == null) {
            return null;
        }
        try {
            if (!map.containsKey("auctionInfo")) {
                return null;
            }
            String str = (String) map.get("auctionInfo");
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return str;
        } catch (Exception unused) {
            return null;
        }
    }
}
