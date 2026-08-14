package com.beizi.fusion;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.anythink.network.beizi.BzATConst;
import com.beizi.fusion.bzunified.BeiZiUnifiedAdListener;
import com.beizi.fusion.bzunified.BeiZiUnifiedAdResponse;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.model.ChannelBidResult;
import com.beizi.fusion.model.EventItem;
import com.beizi.fusion.model.Manager;
import com.beizi.fusion.model.ResponseInfo;
import com.beizi.fusion.unified.BZUnifiedAdListener;
import com.beizi.fusion.unified.BZUnifiedAdResponse;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.Timer;
import java.util.TimerTask;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.agoo.common.AgooConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.n3 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6426n3 implements InterfaceC6452o1, Observer {

    /* JADX INFO: renamed from: X */
    protected static Context f25349X = null;

    /* JADX INFO: renamed from: Y */
    private static boolean f25350Y = false;

    /* JADX INFO: renamed from: A */
    private long f25351A;

    /* JADX INFO: renamed from: B */
    private List f25352B;

    /* JADX INFO: renamed from: D */
    private C6284ih f25354D;

    /* JADX INFO: renamed from: E */
    private e f25355E;

    /* JADX INFO: renamed from: F */
    private boolean f25356F;

    /* JADX INFO: renamed from: R */
    private long f25368R;

    /* JADX INFO: renamed from: S */
    private Map f25369S;

    /* JADX INFO: renamed from: T */
    protected boolean f25370T;

    /* JADX INFO: renamed from: W */
    private String f25373W;

    /* JADX INFO: renamed from: a */
    protected Context f25374a;

    /* JADX INFO: renamed from: b */
    protected EventBean f25375b;

    /* JADX INFO: renamed from: c */
    protected ViewGroup f25376c;

    /* JADX INFO: renamed from: d */
    protected String f25377d;

    /* JADX INFO: renamed from: e */
    protected long f25378e;

    /* JADX INFO: renamed from: f */
    protected View f25379f;

    /* JADX INFO: renamed from: g */
    protected InterfaceC6298j3 f25380g;

    /* JADX INFO: renamed from: h */
    protected AbstractC6157e2 f25381h;

    /* JADX INFO: renamed from: l */
    protected String f25385l;

    /* JADX INFO: renamed from: n */
    private AbstractC6426n3 f25387n;

    /* JADX INFO: renamed from: o */
    private AdSpacesBean f25388o;

    /* JADX INFO: renamed from: r */
    private long f25391r;

    /* JADX INFO: renamed from: z */
    private C6371lk f25399z;

    /* JADX INFO: renamed from: i */
    protected Map f25382i = new Hashtable();

    /* JADX INFO: renamed from: j */
    protected ArrayList f25383j = new ArrayList();

    /* JADX INFO: renamed from: k */
    protected boolean f25384k = false;

    /* JADX INFO: renamed from: m */
    private boolean f25386m = false;

    /* JADX INFO: renamed from: p */
    private long f25389p = 500;

    /* JADX INFO: renamed from: q */
    private long f25390q = 100;

    /* JADX INFO: renamed from: s */
    private volatile int f25392s = 0;

    /* JADX INFO: renamed from: t */
    private int f25393t = 0;

    /* JADX INFO: renamed from: u */
    private int f25394u = 0;

    /* JADX INFO: renamed from: v */
    private int f25395v = 1;

    /* JADX INFO: renamed from: w */
    private int f25396w = 2;

    /* JADX INFO: renamed from: x */
    private Timer f25397x = null;

    /* JADX INFO: renamed from: y */
    private boolean f25398y = false;

    /* JADX INFO: renamed from: C */
    private boolean f25353C = false;

    /* JADX INFO: renamed from: G */
    private boolean f25357G = false;

    /* JADX INFO: renamed from: H */
    private AdSpacesBean f25358H = null;

    /* JADX INFO: renamed from: I */
    private C6563s1 f25359I = null;

    /* JADX INFO: renamed from: J */
    protected boolean f25360J = false;

    /* JADX INFO: renamed from: K */
    private int f25361K = 0;

    /* JADX INFO: renamed from: L */
    private int f25362L = 1;

    /* JADX INFO: renamed from: M */
    private int f25363M = 2;

    /* JADX INFO: renamed from: N */
    protected boolean f25364N = false;

    /* JADX INFO: renamed from: O */
    private boolean f25365O = false;

    /* JADX INFO: renamed from: P */
    private boolean f25366P = false;

    /* JADX INFO: renamed from: Q */
    protected AbstractC6157e2 f25367Q = null;

    /* JADX INFO: renamed from: U */
    protected Handler f25371U = new a(Looper.getMainLooper());

    /* JADX INFO: renamed from: V */
    private TimerTask f25372V = null;

    /* JADX INFO: renamed from: com.beizi.fusion.n3$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                Log.d("BeiZis", "bid time out");
                AbstractC6426n3 abstractC6426n3 = AbstractC6426n3.this;
                abstractC6426n3.f25393t = abstractC6426n3.f25395v;
                AbstractC6426n3 abstractC6426n32 = AbstractC6426n3.this;
                if (abstractC6426n32.f25381h != null) {
                    abstractC6426n32.m23190b(2);
                    return;
                }
                return;
            }
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                AbstractC6426n3.this.m23168X();
                C6371lk c6371lkM23871h = C6508q1.m23854i().m23871h();
                AbstractC6426n3.this.f25399z = new C6371lk(new EventBean(C6508q1.f25814u, "", "", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
                AbstractC6426n3 abstractC6426n33 = AbstractC6426n3.this;
                abstractC6426n33.f25359I = abstractC6426n33.f25399z.m22773a();
                AbstractC6426n3 abstractC6426n34 = AbstractC6426n3.this;
                abstractC6426n34.f25375b = abstractC6426n34.f25399z.m22775b();
                AbstractC6426n3.this.m23163S();
                AbstractC6426n3.this.f25359I.m24355a(AbstractC6426n3.this.f25375b);
                AbstractC6426n3.this.m23189b();
                if (c6371lkM23871h == null || c6371lkM23871h.f25003b.m24359a() != 2 || AbstractC6426n3.this.f25399z.f25004c.m24359a() != 0) {
                    AbstractC6426n3.this.m23233a(10000);
                    return;
                }
                AbstractC6426n3.this.f25399z.f25004c.m24361a(1);
                if (AbstractC6426n3.this.f25399z.f25004c.m24359a() != 1) {
                    AbstractC6426n3.this.f25399z.f25004c.m24361a(-2);
                    AbstractC6426n3.this.mo23241a("kGetLocalConfigStatusInternalError");
                    return;
                }
                AbstractC6426n3.this.f25399z.f25004c.m24361a(2);
                AbstractC6426n3 abstractC6426n35 = AbstractC6426n3.this;
                abstractC6426n35.f25388o = AbstractC6105c5.m20411a(abstractC6426n35.f25374a, abstractC6426n35.f25385l, abstractC6426n35.m23267o());
                if (AbstractC6426n3.this.f25388o != null) {
                    AbstractC6426n3.this.m23233a(AVMDLDataLoader.KeyIsEnableEventInfo);
                    return;
                }
                Log.d("BeiZis", "update spaceBean is null and return fail");
                if (AbstractC6426n3.this.f25399z.f25004c.m24359a() != 2) {
                    AbstractC6426n3.this.f25399z.f25004c.m24361a(-2);
                    AbstractC6426n3.this.mo23241a("kGetLocalConfigStatusInternalError");
                    return;
                }
                int iM20410a = AbstractC6105c5.m20410a();
                if (iM20410a == 1) {
                    AbstractC6426n3.this.f25399z.f25004c.m24361a(4);
                    AbstractC6426n3.this.m23233a(10001);
                    return;
                } else if (iM20410a == 2) {
                    AbstractC6426n3.this.f25399z.f25004c.m24361a(5);
                    AbstractC6426n3.this.m23233a(10100);
                    return;
                } else if (iM20410a != 3) {
                    AbstractC6426n3.this.m23233a(AVMDLDataLoader.KeyIsEnableEventInfo);
                    return;
                } else {
                    AbstractC6426n3.this.f25399z.f25004c.m24361a(6);
                    AbstractC6426n3.this.m23233a(10110);
                    return;
                }
            }
            Log.d("BeiZis", "========update inner outTime==========:" + System.currentTimeMillis());
            AbstractC6426n3 abstractC6426n36 = AbstractC6426n3.this;
            abstractC6426n36.f25393t = abstractC6426n36.f25396w;
            if (AbstractC6426n3.this.f25399z != null) {
                AbstractC6426n3.this.f25399z.m22774a(true);
            }
            if (AbstractC6426n3.this.f25399z == null) {
                return;
            }
            AbstractC6426n3 abstractC6426n37 = AbstractC6426n3.this;
            AbstractC6157e2 abstractC6157e2 = abstractC6426n37.f25381h;
            if (abstractC6157e2 == null) {
                abstractC6426n37.m23233a(AVMDLDataLoader.KeyIsEnableEventInfo);
                Map mapM23220C = AbstractC6426n3.this.m23220C();
                if (mapM23220C != null) {
                    for (AbstractC6157e2 abstractC6157e22 : mapM23220C.values()) {
                        AdSpacesBean.BuyerBean buyerBeanMo20398m = abstractC6157e22.mo20398m();
                        if (buyerBeanMo20398m != null) {
                            AbstractC6426n3.this.m23192b(abstractC6157e22, 2);
                            AbstractC6396mh.m23008a("BeiZis", "AdRequest timeout channel = " + buyerBeanMo20398m.getId() + ",mManagerObserver.mChannelResultStatus.getStatus(channel) = " + AbstractC6426n3.this.f25399z.f25009h.m24360a(buyerBeanMo20398m.getBuyerSpaceUuId()));
                            if (AbstractC6426n3.this.f25399z.f25009h.m24360a(buyerBeanMo20398m.getBuyerSpaceUuId()) < 4) {
                                AbstractC6426n3.this.f25399z.f25009h.m24362a(buyerBeanMo20398m.getBuyerSpaceUuId(), -1);
                            }
                        }
                    }
                    return;
                }
                return;
            }
            abstractC6157e2.m20864d();
            AbstractC6426n3 abstractC6426n38 = AbstractC6426n3.this;
            abstractC6426n38.m23251b(abstractC6426n38.f25381h.mo20402x(), AbstractC6426n3.this.f25381h.mo20888r());
            if ("4".equals(AbstractC6426n3.this.m23267o())) {
                AbstractC6426n3 abstractC6426n39 = AbstractC6426n3.this;
                if (!abstractC6426n39.f25360J) {
                    abstractC6426n39.f25381h.mo20391H0();
                    AbstractC6426n3.this.f25360J = true;
                }
            }
            Map mapM23220C2 = AbstractC6426n3.this.m23220C();
            if (mapM23220C2 != null) {
                for (AbstractC6157e2 abstractC6157e23 : mapM23220C2.values()) {
                    AdSpacesBean.BuyerBean buyerBeanMo20398m2 = abstractC6157e23.mo20398m();
                    AdSpacesBean.BuyerBean buyerBeanMo20398m3 = AbstractC6426n3.this.f25381h.mo20398m();
                    if (buyerBeanMo20398m2 != null && buyerBeanMo20398m3 != null && (TextUtils.isEmpty(buyerBeanMo20398m2.getBuyerSpaceUuId()) || TextUtils.isEmpty(buyerBeanMo20398m3.getBuyerSpaceUuId()) || !buyerBeanMo20398m2.getBuyerSpaceUuId().equals(buyerBeanMo20398m3.getBuyerSpaceUuId()))) {
                        AbstractC6426n3.this.m23192b(abstractC6157e23, 2);
                        AbstractC6396mh.m23008a("BeiZis", "AdRequest timeout channel = " + buyerBeanMo20398m2.getId() + ",mManagerObserver.mChannelResultStatus.getStatus(channel) = " + AbstractC6426n3.this.f25399z.f25009h.m24360a(buyerBeanMo20398m2.getBuyerSpaceUuId()));
                        if (abstractC6157e23.mo20397h() == EnumC6102c2.ADDEFAULT) {
                            AbstractC6426n3.this.f25399z.f25009h.m24362a(buyerBeanMo20398m2.getBuyerSpaceUuId(), -1);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.n3$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b extends TimerTask {
        public b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                Log.d("BeiZis", "========update outTime==========:" + System.currentTimeMillis());
                Handler handler = AbstractC6426n3.this.f25371U;
                if (handler != null) {
                    handler.sendEmptyMessage(3);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.n3$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ViewGroup f25402a;

        public c(ViewGroup viewGroup) {
            this.f25402a = viewGroup;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6426n3.this.m23191b(this.f25402a);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.n3$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f25404a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ EventItem f25405b;

        public d(String str, EventItem eventItem) {
            this.f25404a = str;
            this.f25405b = eventItem;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C6329k6.m22543a(AbstractC6426n3.this.f25374a).m22550a(this.f25404a, this.f25405b);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.n3$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e extends BroadcastReceiver {
        public e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            try {
                String action = intent.getAction();
                int intExtra = intent.getIntExtra("updateResult", 0);
                AbstractC6426n3.this.f25356F = true;
                if (TextUtils.equals(action, "com.ad.action.UPDATE_CONFIG_SUCCESS")) {
                    if (intExtra == 1) {
                        if (AbstractC6426n3.this.f25397x != null) {
                            AbstractC6426n3.this.f25397x.cancel();
                            AbstractC6426n3.this.f25397x = null;
                        }
                        AbstractC6426n3 abstractC6426n3 = AbstractC6426n3.this;
                        abstractC6426n3.m23236a(abstractC6426n3.f25376c);
                    } else if (intExtra == 0 && AbstractC6426n3.this.f25357G) {
                        if (AbstractC6426n3.this.f25397x != null) {
                            AbstractC6426n3.this.f25397x.cancel();
                            AbstractC6426n3.this.f25397x = null;
                        }
                        AbstractC6426n3 abstractC6426n32 = AbstractC6426n3.this;
                        abstractC6426n32.m23236a(abstractC6426n32.f25376c);
                    }
                }
                AbstractC6426n3.this.m23168X();
            } catch (Exception unused) {
            }
        }
    }

    public AbstractC6426n3(Context context, String str, InterfaceC6298j3 interfaceC6298j3, long j) {
        if (context != null) {
            this.f25374a = context;
            f25349X = context.getApplicationContext();
        }
        this.f25385l = str;
        this.f25380g = interfaceC6298j3;
        this.f25378e = j;
        this.f25387n = this;
        if (f25349X != null || interfaceC6298j3 == null) {
            return;
        }
        m23233a(10132);
    }

    /* JADX INFO: renamed from: E */
    private boolean m23157E() {
        AdSpacesBean adSpacesBean = this.f25388o;
        if (adSpacesBean == null) {
            return false;
        }
        if (adSpacesBean.getBid() != null) {
            this.f25389p = r0.getReserveFRWTime();
            this.f25390q = r0.getReserveTime();
            this.f25391r = r0.getTimeOut();
            if (C6508q1.m23854i().m23858A() && this.f25391r <= 0) {
                this.f25391r = 800L;
            }
        }
        Log.d("BeiZis", this.f25378e + ":mUsableTime=====" + this.f25389p + "=====mLastTime:" + this.f25390q);
        long j = this.f25378e;
        if (j <= this.f25390q) {
            m23233a(10120);
            this.f25399z.f25004c.m24361a(7);
            return true;
        }
        if (j > this.f25389p) {
            m23165U();
        } else {
            this.f25393t = this.f25395v;
        }
        m23166V();
        return false;
    }

    /* JADX INFO: renamed from: F */
    private void m23158F() {
        try {
            if (this.f25381h == null) {
                return;
            }
            AbstractC6157e2 abstractC6157e2M23217w = m23217w();
            ChannelBidResult channelBidResult = new ChannelBidResult();
            if (abstractC6157e2M23217w != null) {
                channelBidResult.setEcpm(m23194c(abstractC6157e2M23217w));
                channelBidResult.setChannelName(abstractC6157e2M23217w.mo20402x());
                channelBidResult.setBidType(abstractC6157e2M23217w.m20879l());
            } else {
                channelBidResult.setEcpm(m23194c(this.f25381h));
                channelBidResult.setChannelName(this.f25381h.mo20402x());
                channelBidResult.setBidType(this.f25381h.m20879l());
            }
            this.f25381h.m20859b(channelBidResult);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: G */
    private void m23159G() {
        AbstractC6359l8.m22704a(f25349X, this.f25385l);
    }

    /* JADX INFO: renamed from: H */
    private void m23160H() {
        if (this.f25354D != null) {
            return;
        }
        this.f25354D = C6284ih.m22101a(f25349X);
        IntentFilter intentFilter = new IntentFilter("com.ad.action.UPDATE_CONFIG_SUCCESS");
        e eVar = new e();
        this.f25355E = eVar;
        this.f25354D.m22105a(eVar, intentFilter);
    }

    /* JADX INFO: renamed from: K */
    private boolean m23161K() {
        Iterator it = m23220C().values().iterator();
        while (it.hasNext()) {
            if (((AbstractC6157e2) it.next()).mo20397h() == EnumC6102c2.ADDEFAULT) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: L */
    private boolean m23162L() {
        if (!this.f25366P) {
            return false;
        }
        AbstractC6157e2 abstractC6157e2 = this.f25367Q;
        return abstractC6157e2 == null || abstractC6157e2.mo20397h() == EnumC6102c2.ADDEFAULT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public void m23163S() {
        EventBean eventBean = this.f25375b;
        if (eventBean != null) {
            eventBean.setReqId(this.f25377d);
            mo20712R();
            this.f25375b.setAppId(C6508q1.m23854i().m23867c());
            this.f25375b.setSpaceId(this.f25385l);
            this.f25375b.setReserveTime(String.valueOf(this.f25378e));
        }
    }

    /* JADX INFO: renamed from: T */
    private void m23164T() {
        String str;
        AdSpacesBean adSpacesBean = this.f25388o;
        if (adSpacesBean != null) {
            String adType = adSpacesBean.getAdType();
            adType.getClass();
            switch (adType) {
                case "NATIVE":
                    str = "5";
                    break;
                case "SPLASH":
                    str = "2";
                    break;
                case "INTERSTITIAL":
                    str = "3";
                    break;
                case "REWARDEDVIDEO":
                    str = "1";
                    break;
                case "DRAWFLOW":
                    str = "7";
                    break;
                case "INTERACTIVECARD":
                    str = AgooConstants.ACK_FLAG_NULL;
                    break;
                case "FULLSCREENVIDEO":
                    str = "6";
                    break;
                case "REGIONALNATIVE":
                    str = AgooConstants.ACK_PACK_NULL;
                    break;
                case "BANNER":
                    str = "4";
                    break;
                default:
                    str = null;
                    break;
            }
            EventBean eventBean = this.f25375b;
            if (eventBean != null) {
                eventBean.setAdType(str);
            }
        }
    }

    /* JADX INFO: renamed from: U */
    private void m23165U() {
        if (this.f25371U != null) {
            long jMin = this.f25378e - this.f25389p;
            long j = this.f25391r;
            if (j > 0) {
                jMin = Math.min(jMin, j - 50);
            }
            if (jMin <= 0) {
                jMin = 100;
            }
            this.f25371U.sendEmptyMessageDelayed(1, jMin);
        }
    }

    /* JADX INFO: renamed from: V */
    private void m23166V() {
        if (this.f25371U != null) {
            long jMin = this.f25378e - this.f25390q;
            long j = this.f25391r;
            if (j > 0) {
                jMin = Math.min(jMin, j);
            }
            if (jMin <= 0) {
                jMin = 1000;
            }
            this.f25371U.sendEmptyMessageDelayed(2, jMin);
        }
    }

    /* JADX INFO: renamed from: W */
    private void m23167W() {
        try {
            if (this.f25356F) {
                return;
            }
            m23160H();
            C6249h9.m21790a(f25349X).m21805b(5);
            if (this.f25397x == null) {
                this.f25397x = new Timer();
            }
            if (this.f25372V == null) {
                this.f25372V = new b();
            }
            if (this.f25397x == null || this.f25372V == null) {
                return;
            }
            long jMin = this.f25378e;
            if (jMin > 2000) {
                jMin = 2000;
            }
            long j = this.f25391r;
            if (j > 0) {
                jMin = Math.min(jMin, j);
            }
            this.f25397x.schedule(this.f25372V, jMin);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public void m23168X() {
        e eVar;
        try {
            C6284ih c6284ih = this.f25354D;
            if (c6284ih == null || (eVar = this.f25355E) == null) {
                return;
            }
            c6284ih.m22104a(eVar);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: h */
    private boolean m23209h(String str) {
        return false;
    }

    /* JADX INFO: renamed from: k */
    private synchronized void m23215k() {
        this.f25383j.clear();
    }

    /* JADX INFO: renamed from: w */
    private AbstractC6157e2 m23217w() {
        Map mapM23220C;
        AdSpacesBean.BuyerBean buyerBeanMo20398m;
        try {
            AdSpacesBean.BuyerBean buyerBeanMo20398m2 = this.f25381h.mo20398m();
            if (buyerBeanMo20398m2 != null && (mapM23220C = m23220C()) != null && mapM23220C.size() > 0) {
                AbstractC6157e2 abstractC6157e2 = null;
                for (AbstractC6157e2 abstractC6157e22 : mapM23220C.values()) {
                    if (abstractC6157e22 != null && (buyerBeanMo20398m = abstractC6157e22.mo20398m()) != null && (TextUtils.isEmpty(buyerBeanMo20398m.getBuyerSpaceUuId()) || TextUtils.isEmpty(buyerBeanMo20398m2.getBuyerSpaceUuId()) || !buyerBeanMo20398m.getBuyerSpaceUuId().equals(buyerBeanMo20398m2.getBuyerSpaceUuId()))) {
                        if (abstractC6157e22.mo20397h() == EnumC6102c2.ADLOAD) {
                            AbstractC6396mh.m23008a("BeiZis", "handleSendWinNotice ---getSecondAdWorker---" + abstractC6157e22.mo20397h() + "---" + abstractC6157e22.mo20402x() + ";getPrice:" + m23194c(abstractC6157e22));
                            if (abstractC6157e2 == null || m23194c(abstractC6157e22) > m23194c(abstractC6157e2)) {
                                abstractC6157e2 = abstractC6157e22;
                            }
                        }
                    }
                }
                return abstractC6157e2;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: A */
    public int m23218A() {
        AdSpacesBean adSpacesBean = this.f25388o;
        if (adSpacesBean == null || adSpacesBean.getEventStrategy() == null) {
            return Integer.MAX_VALUE;
        }
        AdSpacesBean.EventStrategyBean eventStrategy = this.f25388o.getEventStrategy();
        if (eventStrategy.getValidTimeShow() >= 0) {
            return eventStrategy.getValidTimeShow();
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: B */
    public String m23219B() {
        AdSpacesBean.BuyerBean buyerBeanMo20398m;
        AbstractC6157e2 abstractC6157e2 = this.f25381h;
        if (abstractC6157e2 == null || (buyerBeanMo20398m = abstractC6157e2.mo20398m()) == null || TextUtils.isEmpty(buyerBeanMo20398m.getBuyerSpaceUuId())) {
            return null;
        }
        return buyerBeanMo20398m.getBuyerSpaceUuId();
    }

    /* JADX INFO: renamed from: C */
    public Map m23220C() {
        return this.f25382i;
    }

    /* JADX INFO: renamed from: D */
    public void m23221D() {
        this.f25399z.f25006e.m24361a(3);
        m23233a(10140);
    }

    /* JADX INFO: renamed from: I */
    public boolean m23222I() {
        return f25350Y;
    }

    /* JADX INFO: renamed from: J */
    public boolean m23223J() {
        AbstractC6157e2 abstractC6157e2 = this.f25381h;
        if (abstractC6157e2 == null) {
            return false;
        }
        return abstractC6157e2.mo20392S();
    }

    /* JADX INFO: renamed from: M */
    public void m23224M() {
        InterfaceC6298j3 interfaceC6298j3 = this.f25380g;
        if (interfaceC6298j3 == null || !(interfaceC6298j3 instanceof RewardedVideoAdListener)) {
            return;
        }
        ((RewardedVideoAdListener) interfaceC6298j3).onRewarded();
    }

    /* JADX INFO: renamed from: N */
    public void m23225N() {
        InterfaceC6298j3 interfaceC6298j3 = this.f25380g;
        if (interfaceC6298j3 == null || !(interfaceC6298j3 instanceof RewardedVideoAdListener)) {
            return;
        }
        ((RewardedVideoAdListener) interfaceC6298j3).onRewardedVideoCacheSuccess();
    }

    /* JADX INFO: renamed from: O */
    public void m23226O() {
        InterfaceC6298j3 interfaceC6298j3 = this.f25380g;
        if (interfaceC6298j3 == null || !(interfaceC6298j3 instanceof RewardedVideoAdListener)) {
            return;
        }
        ((RewardedVideoAdListener) interfaceC6298j3).onRewardedVideoComplete();
    }

    /* JADX INFO: renamed from: P */
    public void m23227P() {
        InterfaceC6298j3 interfaceC6298j3 = this.f25380g;
        if (interfaceC6298j3 == null || !(interfaceC6298j3 instanceof RewardedVideoAdListener)) {
            return;
        }
        ((RewardedVideoAdListener) interfaceC6298j3).onRewardedVideoPlayError();
    }

    /* JADX INFO: renamed from: Q */
    public boolean m23228Q() {
        return (m23266n() == 2 || m23266n() == 3) ? false : true;
    }

    /* JADX INFO: renamed from: R */
    public abstract void mo20712R();

    /* JADX INFO: renamed from: a */
    public abstract AbstractC6157e2 mo20715a(AdSpacesBean.ForwardBean forwardBean, String str, AdSpacesBean.BuyerBean buyerBean, List list, AbstractC6157e2 abstractC6157e2);

    /* JADX INFO: renamed from: l */
    public void m23263l() {
        C6371lk c6371lk = this.f25399z;
        if (c6371lk != null) {
            c6371lk.f25004c.deleteObservers();
            this.f25399z.f25005d.deleteObservers();
            this.f25399z.f25006e.deleteObservers();
            this.f25399z.f25007f.deleteObservers();
            this.f25399z.f25008g.deleteObservers();
            this.f25399z.f25009h.deleteObservers();
            this.f25399z.f25010i.deleteObservers();
            this.f25399z.f25011j.deleteObservers();
            this.f25399z.f25012k.deleteObservers();
            this.f25399z.f25013l.deleteObservers();
        }
    }

    /* JADX INFO: renamed from: m */
    public synchronized void m23264m() {
        try {
            ArrayList arrayList = this.f25383j;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((InterfaceC6074b2) obj).mo20067c();
            }
            m23215k();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: n */
    public int m23266n() {
        return this.f25392s;
    }

    /* JADX INFO: renamed from: o */
    public String m23267o() {
        EventBean eventBean = this.f25375b;
        if (eventBean != null) {
            return eventBean.getAdType();
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public String m23268p() {
        return this.f25385l;
    }

    /* JADX INFO: renamed from: q */
    public String m23269q() {
        return this.f25373W;
    }

    /* JADX INFO: renamed from: r */
    public String m23270r() {
        AbstractC6157e2 abstractC6157e2 = this.f25381h;
        if (abstractC6157e2 == null) {
            return null;
        }
        return abstractC6157e2.mo20399n();
    }

    /* JADX INFO: renamed from: s */
    public String m23271s() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(BzATConst.BZ_REQUEST_ID, this.f25377d);
            m23184a(jSONObject);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: t */
    public C6371lk m23272t() {
        return this.f25399z;
    }

    /* JADX INFO: renamed from: u */
    public long m23273u() {
        return this.f25368R;
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
    }

    /* JADX INFO: renamed from: v */
    public String m23274v() {
        return this.f25377d;
    }

    /* JADX INFO: renamed from: x */
    public String m23275x() {
        AdSpacesBean adSpacesBean = this.f25358H;
        if (adSpacesBean != null) {
            return adSpacesBean.getSpaceId();
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    public Map m23276y() {
        if (this.f25369S == null) {
            this.f25369S = new HashMap();
        }
        this.f25369S.put("bz_spaceId", this.f25385l);
        return this.f25369S;
    }

    /* JADX INFO: renamed from: z */
    public int m23277z() {
        return this.f25393t;
    }

    /* JADX INFO: renamed from: d */
    private void m23197d(Map map) {
        if (map == null || map.size() == 0) {
            m23221D();
            return;
        }
        for (AbstractC6157e2 abstractC6157e2 : map.values()) {
            abstractC6157e2.mo20390B0();
            abstractC6157e2.m20855a(true);
        }
    }

    /* JADX INFO: renamed from: e */
    private String m23200e(String str) {
        AbstractC6396mh.m23008a("BeiZis", "enter convertSelfChannel buyerId = " + str);
        return AbstractC6558ro.m24331b().equals(str) ? "BEIZI" : str;
    }

    /* JADX INFO: renamed from: f */
    private boolean m23204f(AbstractC6157e2 abstractC6157e2) {
        if (abstractC6157e2 == null) {
            return false;
        }
        for (AbstractC6157e2 abstractC6157e22 : m23220C().values()) {
            AdSpacesBean.BuyerBean buyerBeanMo20398m = abstractC6157e22.mo20398m();
            AdSpacesBean.BuyerBean buyerBeanMo20398m2 = abstractC6157e2.mo20398m();
            if (buyerBeanMo20398m != null && buyerBeanMo20398m2 != null && (TextUtils.isEmpty(buyerBeanMo20398m.getBuyerSpaceUuId()) || TextUtils.isEmpty(buyerBeanMo20398m2.getBuyerSpaceUuId()) || !buyerBeanMo20398m.getBuyerSpaceUuId().equals(buyerBeanMo20398m2.getBuyerSpaceUuId()))) {
                if (m23258e(abstractC6157e22) || m23257d(abstractC6157e22)) {
                    double dM23187b = m23187b(abstractC6157e22);
                    if (abstractC6157e22.mo20397h() == EnumC6102c2.ADDEFAULT || dM23187b > m23194c(abstractC6157e2)) {
                        return false;
                    }
                } else {
                    AbstractC6396mh.m23009b("BeiZis", "worker.getAdStatus():" + abstractC6157e22.mo20397h() + SymbolExpUtil.SYMBOL_COLON + abstractC6157e22.mo20402x());
                    if (abstractC6157e22.mo20397h() != EnumC6102c2.ADFAIL && m23194c(abstractC6157e22) > m23194c(abstractC6157e2)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    private void m23206g() {
        C6371lk c6371lk = this.f25399z;
        if (c6371lk == null || c6371lk.f25012k.m24359a() != 0) {
            return;
        }
        this.f25399z.f25012k.m24361a(1);
    }

    /* JADX INFO: renamed from: i */
    private void m23210i() {
        Handler handler = this.f25371U;
        if (handler != null) {
            handler.removeMessages(1);
        }
        Timer timer = this.f25397x;
        if (timer != null) {
            timer.cancel();
            this.f25397x = null;
        }
    }

    /* JADX INFO: renamed from: j */
    private void m23213j() {
        Handler handler = this.f25371U;
        if (handler != null) {
            handler.removeMessages(2);
        }
        Timer timer = this.f25397x;
        if (timer != null) {
            timer.cancel();
            this.f25397x = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m23253c() {
        this.f25364N = true;
        m23210i();
        m23213j();
        AbstractC6157e2 abstractC6157e2 = this.f25381h;
        if (abstractC6157e2 != null) {
            abstractC6157e2.mo20396g();
        }
        if (this.f25361K != this.f25362L) {
            this.f25380g = null;
        }
        Map map = this.f25382i;
        if (map != null) {
            map.clear();
        }
        ArrayList arrayList = this.f25383j;
        if (arrayList != null) {
            arrayList.clear();
        }
        if (this.f25387n != null) {
            this.f25387n = null;
        }
        m23168X();
        m23263l();
    }

    /* JADX INFO: renamed from: k */
    public void m23262k(String str) {
        C6371lk c6371lk = this.f25399z;
        if (c6371lk != null) {
            c6371lk.f25010i.m24362a(str, 5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m23191b(ViewGroup viewGroup) {
        AdSpacesBean.ComponentBean component;
        List<AdSpacesBean.BuyerBean> buyer;
        AdSpacesBean.BidComponent bidComponent;
        List<AdSpacesBean> adSpaces;
        AdSpacesBean adSpacesBean;
        if (this.f25353C || this.f25374a == null || f25349X == null) {
            return;
        }
        this.f25368R = System.currentTimeMillis();
        C6508q1.m23854i().m23859B();
        C6508q1.m23854i().m23860C();
        this.f25376c = viewGroup;
        this.f25351A = System.currentTimeMillis();
        this.f25377d = AbstractC6558ro.m24326a();
        C6371lk c6371lkM23871h = C6508q1.m23854i().m23871h();
        C6371lk c6371lk = new C6371lk(new EventBean(C6508q1.f25814u, "", "", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
        this.f25399z = c6371lk;
        this.f25359I = c6371lk.m22773a();
        this.f25375b = this.f25399z.m22775b();
        m23163S();
        this.f25359I.m24355a(this.f25375b);
        m23189b();
        if (!BeiZis.isIsSyncInit() && ((c6371lkM23871h == null || c6371lkM23871h.f25003b.m24359a() != 2) && !this.f25365O)) {
            ResponseInfo.getInstance(f25349X).init();
            this.f25365O = true;
        }
        if (c6371lkM23871h != null) {
            AbstractC6396mh.m23010c("BeiZis", "mInitObserver.mInitStatus.getStatus() = " + c6371lkM23871h.f25003b.m24359a() + ",mManagerObserver.mGetLocalConfigStatus.getStatus() = " + this.f25399z.f25004c.m24359a());
        }
        if ((c6371lkM23871h != null && c6371lkM23871h.f25003b.m24359a() == 2 && this.f25399z.f25004c.m24359a() == 0) || this.f25365O) {
            this.f25399z.f25004c.m24361a(1);
            if (this.f25399z.f25004c.m24359a() == 1) {
                this.f25399z.f25004c.m24361a(2);
                AdSpacesBean adSpacesBeanM20411a = AbstractC6105c5.m20411a(this.f25374a, this.f25385l, m23267o());
                this.f25388o = adSpacesBeanM20411a;
                if (adSpacesBeanM20411a != null) {
                    EventBean eventBean = this.f25375b;
                    if (eventBean != null) {
                        eventBean.setPlatformFilterSsid(adSpacesBeanM20411a.getFilterSsid());
                        this.f25375b.setComponentSsid(this.f25388o.getComponentSsid());
                        this.f25375b.setBzComponentSsid(this.f25388o.getBzComponentSsid());
                        m23164T();
                    }
                    ResponseInfo responseInfo = ResponseInfo.getInstance(f25349X);
                    Manager manager = responseInfo.getManager();
                    if (manager == null || (adSpaces = manager.getAdSpaces()) == null || adSpaces.size() <= 0 || (adSpacesBean = adSpaces.get(0)) == null) {
                        component = null;
                        buyer = null;
                        bidComponent = null;
                    } else {
                        component = adSpacesBean.getComponent();
                        bidComponent = adSpacesBean.getBidComponent();
                        buyer = adSpacesBean.getBuyer();
                    }
                    if ((component != null || bidComponent != null) && buyer != null && buyer.size() > 0) {
                        long maxValidTime = responseInfo.getMaxValidTime();
                        if (maxValidTime == 0) {
                            maxValidTime = 2592000000L;
                        }
                        if (System.currentTimeMillis() - ((Long) AbstractC6236go.m21583a(f25349X, "lastUpdateTime", (Object) Long.valueOf(new Date(0L).getTime()))).longValue() <= maxValidTime) {
                            this.f25357G = false;
                            this.f25353C = true;
                            if (this.f25399z.f25004c.m24359a() == 2) {
                                this.f25399z.f25004c.m24361a(3);
                                if (m23157E()) {
                                    return;
                                }
                                m23159G();
                                if (this.f25399z.m22776c()) {
                                    this.f25399z.f25004c.m24361a(-1);
                                    return;
                                } else {
                                    m23240a(this.f25388o);
                                    return;
                                }
                            }
                            return;
                        }
                        this.f25353C = false;
                        this.f25357G = true;
                        m23167W();
                        return;
                    }
                    this.f25353C = false;
                    m23167W();
                    return;
                }
                Log.d("BeiZis", "spaceBean is null and return fail mUpdateConfigSuccess:" + this.f25356F);
                if (this.f25356F) {
                    if (this.f25399z.f25004c.m24359a() == 2) {
                        int iM20410a = AbstractC6105c5.m20410a();
                        if (iM20410a == 1) {
                            this.f25399z.f25004c.m24361a(4);
                            m23233a(10001);
                            return;
                        } else if (iM20410a == 2) {
                            this.f25399z.f25004c.m24361a(5);
                            m23233a(10100);
                            return;
                        } else {
                            if (iM20410a == 3) {
                                this.f25399z.f25004c.m24361a(6);
                                m23233a(10110);
                                return;
                            }
                            return;
                        }
                    }
                    this.f25399z.f25004c.m24361a(-2);
                    mo23241a("kGetLocalConfigStatusInternalError");
                    return;
                }
                Log.e("BeiZis", "startUpdateConfig");
                this.f25353C = false;
                m23167W();
                return;
            }
            this.f25399z.f25004c.m24361a(-2);
            mo23241a("kGetLocalConfigStatusInternalError");
            return;
        }
        if (this.f25356F) {
            this.f25353C = false;
            m23167W();
        } else {
            m23233a(10000);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m23260h() {
        C6371lk c6371lk = this.f25399z;
        if (c6371lk != null) {
            if (c6371lk.f25012k.m24359a() == 1 || this.f25399z.f25012k.m24359a() == 3 || this.f25399z.f25012k.m24359a() == 4) {
                this.f25399z.f25012k.m24361a(2);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private EnumC6623u5 m23205g(String str) {
        m23216l(str);
        return EnumC6623u5.SUCCESS;
    }

    /* JADX INFO: renamed from: e */
    private void m23201e() {
        if (this.f25399z != null) {
            AbstractC6396mh.m23010c("BeiZis", "mManagerObserver.mManagerResultStatus.getStatus() = " + this.f25399z.f25012k.m24359a());
        }
        C6371lk c6371lk = this.f25399z;
        if (c6371lk != null) {
            if (c6371lk.f25012k.m24359a() == 3 || this.f25399z.f25012k.m24359a() == 1 || this.f25399z.f25012k.m24359a() == 2) {
                this.f25399z.f25012k.m24361a(4);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public void m23265m(String str) {
        this.f25373W = str;
    }

    /* JADX INFO: renamed from: i */
    private boolean m23212i(String str) {
        return str.equals("HPFRW");
    }

    /* JADX INFO: renamed from: j */
    public void m23261j(String str) {
        C6371lk c6371lk = this.f25399z;
        if (c6371lk != null) {
            c6371lk.f25010i.m24362a(str, 4);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23236a(ViewGroup viewGroup) {
        if (C6508q1.m23854i().m23884y()) {
            C6677w3.m25192b().m25194a().execute(new c(viewGroup));
        } else {
            m23191b(viewGroup);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m23256d(String str) {
        if (this.f25392s < 2 || m23209h(str)) {
            if (this.f25361K == 0) {
                this.f25361K = this.f25362L;
            }
            Log.d("BeiZis", "AdShow:" + str);
            this.f25392s = 2;
            InterfaceC6298j3 interfaceC6298j3 = this.f25380g;
            if (interfaceC6298j3 != null) {
                if (interfaceC6298j3 instanceof AdListener) {
                    ((AdListener) interfaceC6298j3).onAdShown();
                } else if (interfaceC6298j3 instanceof RewardedVideoAdListener) {
                    ((RewardedVideoAdListener) interfaceC6298j3).onRewardedVideoAdShown();
                } else if (interfaceC6298j3 instanceof NativeAdListener) {
                    ((NativeAdListener) interfaceC6298j3).onAdShown();
                } else if (interfaceC6298j3 instanceof InterstitialAdListener) {
                    ((InterstitialAdListener) interfaceC6298j3).onAdShown();
                } else if (interfaceC6298j3 instanceof NativeUnifiedAdListener) {
                    ((NativeUnifiedAdListener) interfaceC6298j3).onAdShown();
                } else if (interfaceC6298j3 instanceof UnifiedSplashAdListener) {
                    ((UnifiedSplashAdListener) interfaceC6298j3).onAdShown();
                } else if (interfaceC6298j3 instanceof BZUnifiedAdListener) {
                    ((BZUnifiedAdListener) interfaceC6298j3).onAdShown();
                }
            }
            m23260h();
            m23264m();
        }
    }

    /* JADX INFO: renamed from: l */
    private void m23216l(String str) {
        C6371lk c6371lk = this.f25399z;
        if (c6371lk != null) {
            c6371lk.f25010i.m24362a(str, 3);
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m23258e(AbstractC6157e2 abstractC6157e2) {
        return "S2S".equalsIgnoreCase(abstractC6157e2.m20879l());
    }

    @Override // com.beizi.fusion.InterfaceC6452o1
    /* JADX INFO: renamed from: a */
    public void mo23241a(String str) {
        AbstractC6396mh.m23009b("BeiZis", "enter handleAdRequestStatusError error is " + str);
        m23233a(10131);
    }

    /* JADX INFO: renamed from: a */
    public void m23247a(String str, String str2, EventItem eventItem) {
        if (Arrays.asList(InterfaceC6078b6.f23196a).contains(str)) {
            AbstractC6359l8.m22706a(str2, eventItem);
            C6677w3.m25192b().m25194a().execute(new d(str2, eventItem));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m23254c(String str) {
        if (this.f25361K == this.f25362L) {
            this.f25361K = this.f25363M;
        }
        InterfaceC6298j3 interfaceC6298j3 = this.f25380g;
        if (interfaceC6298j3 != null) {
            if (interfaceC6298j3 instanceof AdListener) {
                ((AdListener) interfaceC6298j3).onAdClosed();
            } else if (interfaceC6298j3 instanceof RewardedVideoAdListener) {
                ((RewardedVideoAdListener) interfaceC6298j3).onRewardedVideoAdClosed();
            } else if (interfaceC6298j3 instanceof NativeAdListener) {
                ((NativeAdListener) interfaceC6298j3).onAdClosed();
            } else if (interfaceC6298j3 instanceof InterstitialAdListener) {
                ((InterstitialAdListener) interfaceC6298j3).onAdClosed();
            } else if (interfaceC6298j3 instanceof UnifiedSplashAdListener) {
                ((UnifiedSplashAdListener) interfaceC6298j3).onAdClosed();
            }
        }
        m23201e();
    }

    /* JADX INFO: renamed from: f */
    public void m23259f() {
        C6371lk c6371lk = this.f25399z;
        if (c6371lk != null) {
            if (c6371lk.f25012k.m24359a() == 0 || this.f25399z.f25012k.m24359a() == 1) {
                this.f25399z.f25012k.m24361a(5);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23240a(AdSpacesBean adSpacesBean) {
        if (this.f25399z.f25004c.m24359a() == 3 && this.f25399z.f25005d.m24359a() == 0) {
            this.f25399z.f25005d.m24361a(1);
            this.f25382i.clear();
            AdSpacesBean.FilterBean filter = adSpacesBean.getFilter();
            this.f25352B = adSpacesBean.getBuyer();
            AbstractC6130d2.m20519a(this.f25374a, this.f25378e, filter, this.f25399z, m23268p(), null, null, this);
            if (this.f25399z.f25005d.m24359a() == 2) {
                if (this.f25399z.m22776c()) {
                    this.f25399z.f25005d.m24361a(-1);
                    return;
                }
                m23247a("200.000", this.f25385l, new EventItem("200.000", String.valueOf(System.currentTimeMillis()), null, null));
                this.f25358H = adSpacesBean;
                AbstractC6396mh.m23009b("BeiZis", "normal request");
                m23239a(this.f25358H.getComponent(), false);
                return;
            }
            m23234a(this.f25399z.f25005d.m24359a(), 6, "platform error = ");
            Log.d("BeiZis", "AdDispenses AdFilter fail:" + C6563s1.m24351a(this.f25399z.f25005d));
            m23233a(10130);
            return;
        }
        this.f25399z.f25005d.m24361a(-2);
        mo23241a("kPlatformFilterStatusInternalError");
    }

    /* JADX INFO: renamed from: f */
    private EnumC6623u5 m23203f(String str) {
        m23261j(str);
        return EnumC6623u5.FAIL;
    }

    /* JADX INFO: renamed from: d */
    private void m23196d() {
        if (this.f25399z != null) {
            AbstractC6396mh.m23010c("BeiZis", "mManagerObserver.mManagerResultStatus.getStatus() = " + this.f25399z.f25012k.m24359a());
        }
        C6371lk c6371lk = this.f25399z;
        if (c6371lk != null) {
            if (c6371lk.f25012k.m24359a() == 1 || this.f25399z.f25012k.m24359a() == 2 || this.f25399z.f25012k.m24359a() == 3) {
                this.f25399z.f25012k.m24361a(3);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private double m23194c(AbstractC6157e2 abstractC6157e2) {
        if (abstractC6157e2 == null || abstractC6157e2.mo20398m() == null) {
            return 0.0d;
        }
        AdSpacesBean.BuyerBean buyerBeanMo20398m = abstractC6157e2.mo20398m();
        if (!m23257d(abstractC6157e2) && !m23258e(abstractC6157e2)) {
            return buyerBeanMo20398m.getAvgPrice();
        }
        if (buyerBeanMo20398m.getBidPrice() > 0.0d) {
            return buyerBeanMo20398m.getBidPrice();
        }
        return buyerBeanMo20398m.getAvgPrice();
    }

    /* JADX INFO: renamed from: d */
    public boolean m23257d(AbstractC6157e2 abstractC6157e2) {
        return "C2S".equalsIgnoreCase(abstractC6157e2.m20879l());
    }

    /* JADX INFO: renamed from: a */
    public void m23239a(AdSpacesBean.ComponentBean componentBean, boolean z) {
        EventBean eventBean;
        AbstractC6396mh.m23008a("BeiZis", "enter auctionAndRequestAd");
        if (this.f25388o == null) {
            return;
        }
        List list = this.f25352B;
        if (list != null && list.size() != 0) {
            if (m23266n() >= 1) {
                AbstractC6396mh.m23008a("BeiZis", "auctionAndRequestAd ad aleady callback");
                return;
            }
            if (!z) {
                this.f25399z.f25006e.m24361a(1);
            }
            List<AdSpacesBean.ForwardBean> listM23177a = m23177a(componentBean, this.f25352B, z);
            if (!z) {
                this.f25399z.f25006e.m24361a(2);
            }
            ArrayList arrayList = new ArrayList();
            if (listM23177a != null && listM23177a.size() > 0) {
                for (AdSpacesBean.ForwardBean forwardBean : listM23177a) {
                    if (m23229a(forwardBean.getBuyerId(), this.f25352B, forwardBean.getBuyerSpaceUuId()) != null) {
                        arrayList.add(forwardBean);
                    }
                }
            }
            int switchFiveVersion = this.f25388o.getSwitchFiveVersion();
            int iM24021a = C6529qm.m24020b().m24021a(this.f25388o.getSpaceId());
            if (iM24021a == 0) {
                if (switchFiveVersion == 1) {
                    this.f25370T = true;
                }
            } else if (iM24021a == 1) {
                this.f25370T = true;
            }
            if (this.f25370T) {
                if (!TextUtils.isEmpty(this.f25373W) || C6508q1.m23854i().m23881v()) {
                    this.f25370T = false;
                } else {
                    Map map = this.f25369S;
                    if (map != null && (map.containsKey("materialInfo") || this.f25369S.containsKey("returnInteraction"))) {
                        this.f25370T = false;
                    }
                }
            }
            if (this.f25370T && (eventBean = this.f25375b) != null) {
                eventBean.setIsFiveVersion("1");
            }
            m23197d(m23231a(arrayList));
            return;
        }
        AbstractC6396mh.m23008a("BeiZis", "auctionAndRequestAd mBuyerBeanList == null ");
    }

    /* JADX INFO: renamed from: c */
    public void m23255c(Map map) {
        this.f25369S = map;
    }

    /* JADX INFO: renamed from: a */
    private List m23177a(AdSpacesBean.ComponentBean componentBean, List list, boolean z) {
        List listM20518a;
        AdSpacesBean adSpacesBean;
        ArrayList arrayList = new ArrayList();
        if (!z && (adSpacesBean = this.f25388o) != null && adSpacesBean.getBid() != null && this.f25388o.getBidComponent() != null && this.f25388o.getBidComponent().getBidList() != null && this.f25388o.getBidComponent().getBidList().size() > 0) {
            arrayList.addAll(this.f25388o.getBidComponent().getBidList());
        }
        if (this.f25388o != null && componentBean != null && (listM20518a = AbstractC6130d2.m20518a(componentBean, list, m23268p())) != null && listM20518a.size() > 0) {
            arrayList.addAll(listM20518a);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m23189b() {
        C6371lk c6371lk = this.f25399z;
        if (c6371lk != null) {
            c6371lk.f25004c.addObserver(c6371lk);
            C6371lk c6371lk2 = this.f25399z;
            c6371lk2.f25005d.addObserver(c6371lk2);
            C6371lk c6371lk3 = this.f25399z;
            c6371lk3.f25006e.addObserver(c6371lk3);
            C6371lk c6371lk4 = this.f25399z;
            c6371lk4.f25007f.addObserver(c6371lk4);
            C6371lk c6371lk5 = this.f25399z;
            c6371lk5.f25008g.addObserver(c6371lk5);
            C6371lk c6371lk6 = this.f25399z;
            c6371lk6.f25009h.addObserver(c6371lk6);
            C6371lk c6371lk7 = this.f25399z;
            c6371lk7.f25010i.addObserver(c6371lk7);
            C6371lk c6371lk8 = this.f25399z;
            c6371lk8.f25011j.addObserver(c6371lk8);
            C6371lk c6371lk9 = this.f25399z;
            c6371lk9.f25012k.addObserver(c6371lk9);
            C6371lk c6371lk10 = this.f25399z;
            c6371lk10.f25013l.addObserver(c6371lk10);
        }
    }

    /* JADX INFO: renamed from: a */
    public Map m23231a(List list) throws CloneNotSupportedException {
        AdSpacesBean.BuyerBean buyerBeanM86990clone;
        if (list == null || list.size() == 0) {
            return null;
        }
        AbstractC6396mh.m23008a("BeiZis", "generateWorkers forwardBeans.size() = " + list.size());
        Hashtable hashtable = new Hashtable();
        for (int i = 0; i < list.size(); i++) {
            AdSpacesBean.ForwardBean forwardBean = (AdSpacesBean.ForwardBean) list.get(i);
            if (forwardBean != null) {
                String buyerId = forwardBean.getBuyerId();
                String buyerSpaceUuId = forwardBean.getBuyerSpaceUuId();
                AdSpacesBean.BuyerBean buyerBeanM23229a = m23229a(buyerId, this.f25352B, forwardBean.getBuyerSpaceUuId());
                if (buyerBeanM23229a != null) {
                    try {
                        buyerBeanM86990clone = buyerBeanM23229a.m86990clone();
                    } catch (CloneNotSupportedException unused) {
                        buyerBeanM86990clone = null;
                    }
                    if (buyerBeanM86990clone != null) {
                        this.f25359I.m24356a(buyerBeanM86990clone, forwardBean);
                        this.f25399z.f25007f.m24362a(buyerSpaceUuId, 1);
                        if (m23185a(forwardBean, buyerBeanM86990clone, buyerSpaceUuId)) {
                            AbstractC6157e2 abstractC6157e2Mo20715a = mo20715a(forwardBean, buyerId, buyerBeanM86990clone, buyerBeanM86990clone.getRenderView(), null);
                            if (abstractC6157e2Mo20715a != null) {
                                abstractC6157e2Mo20715a.m20843a(forwardBean.getSleepTime());
                                abstractC6157e2Mo20715a.m20851a(forwardBean);
                                abstractC6157e2Mo20715a.m20850a(buyerBeanM86990clone);
                                abstractC6157e2Mo20715a.m20860b(buyerBeanM86990clone.getBidType());
                                m23183a(buyerId, buyerSpaceUuId, abstractC6157e2Mo20715a);
                                hashtable.put(m23200e(buyerId) + buyerSpaceUuId, abstractC6157e2Mo20715a);
                                AbstractC6396mh.m23008a("BeiZis", "generateWorkers put new " + buyerId + " worker into workerList");
                            }
                        }
                    }
                }
            }
        }
        return hashtable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m23192b(AbstractC6157e2 abstractC6157e2, int i) {
        try {
            if (m23258e(abstractC6157e2) || m23257d(abstractC6157e2)) {
                ChannelBidResult channelBidResult = new ChannelBidResult();
                AbstractC6157e2 abstractC6157e22 = this.f25381h;
                if (abstractC6157e22 != null) {
                    channelBidResult.setBidType(abstractC6157e22.m20879l());
                    channelBidResult.setChannelName(this.f25381h.mo20402x());
                    channelBidResult.setReason(i);
                    channelBidResult.setEcpm(m23194c(this.f25381h));
                } else {
                    channelBidResult.setEcpm(0.0d);
                    channelBidResult.setChannelName("other");
                    channelBidResult.setBidType("other");
                    channelBidResult.setReason(i);
                }
                abstractC6157e2.m20852a(channelBidResult);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m23190b(int i) {
        m23179a(this.f25381h, i);
        this.f25381h.m20864d();
        m23251b(this.f25381h.mo20402x(), this.f25381h.mo20888r());
        if (!"4".equals(m23267o()) || this.f25360J) {
            return;
        }
        this.f25381h.mo20391H0();
        this.f25360J = true;
    }

    /* JADX INFO: renamed from: b */
    public void m23251b(String str, View view) {
        Log.d("BeiZis", "AdLoaded:" + str);
        if (this.f25384k) {
            return;
        }
        m23158F();
        m23179a(this.f25381h, 1);
        this.f25384k = true;
        this.f25392s = 1;
        m23210i();
        m23213j();
        InterfaceC6298j3 interfaceC6298j3 = this.f25380g;
        if (interfaceC6298j3 != null) {
            if (interfaceC6298j3 instanceof AdListener) {
                ((AdListener) interfaceC6298j3).onAdLoaded();
            } else if (interfaceC6298j3 instanceof RewardedVideoAdListener) {
                ((RewardedVideoAdListener) interfaceC6298j3).onRewardedVideoAdLoaded();
            } else if (interfaceC6298j3 instanceof InterstitialAdListener) {
                ((InterstitialAdListener) interfaceC6298j3).onAdLoaded();
            } else if (interfaceC6298j3 instanceof NativeAdListener) {
                if (view != null) {
                    AbstractC6157e2 abstractC6157e2 = this.f25381h;
                    if (abstractC6157e2 != null && abstractC6157e2.m20895v() == 1) {
                        ((NativeAdListener) this.f25380g).onAdLoaded(null);
                    } else {
                        AbstractC6157e2 abstractC6157e22 = this.f25381h;
                        if (abstractC6157e22 != null && abstractC6157e22.mo20888r() != null) {
                            ((NativeAdListener) this.f25380g).onAdLoaded(this.f25381h.mo20888r());
                        } else {
                            m23221D();
                        }
                    }
                } else {
                    m23221D();
                }
            } else if (interfaceC6298j3 instanceof NativeUnifiedAdListener) {
                ((NativeUnifiedAdListener) interfaceC6298j3).onAdLoaded(this.f25381h.mo20886q());
            }
        }
        m23206g();
        f25350Y = true;
    }

    /* JADX INFO: renamed from: a */
    private boolean m23185a(AdSpacesBean.ForwardBean forwardBean, AdSpacesBean.BuyerBean buyerBean, String str) {
        this.f25399z.f25007f.m24362a(str, 2);
        if (buyerBean != null) {
            try {
                long jLongValue = ((Long) AbstractC6236go.m21583a(this.f25374a, "complain_config_" + buyerBean.getSpaceId(), (Object) 0L)).longValue();
                AdSpacesBean.ComplainBean complain = buyerBean.getComplain();
                if (complain != null) {
                    if (System.currentTimeMillis() - jLongValue < complain.getDuration()) {
                        this.f25399z.f25007f.m24362a(str, 10);
                        return false;
                    }
                }
            } catch (Exception unused) {
            }
        }
        AbstractC6130d2.m20519a(this.f25374a, this.f25378e, buyerBean.getFilter(), this.f25399z, m23268p(), buyerBean.getBuyerSpaceUuId(), buyerBean.getSpaceId(), this);
        if (this.f25399z.f25007f.m24360a(str) == 3) {
            if (this.f25399z.m22776c()) {
                this.f25399z.f25007f.m24362a(str, -1);
                return false;
            }
            if (m23169a(forwardBean, buyerBean) != 2) {
                return false;
            }
            this.f25399z.f25007f.m24362a(str, 3);
            return true;
        }
        m23234a(this.f25399z.f25007f.m24360a(str), 7, "channel error = ");
        Log.d("BeiZis", "AdDispense buyerBean AdFilter fail:" + C6563s1.m24352a(str, this.f25399z.f25007f));
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m23250b(String str) {
        InterfaceC6298j3 interfaceC6298j3 = this.f25380g;
        if (interfaceC6298j3 != null) {
            if (interfaceC6298j3 instanceof AdListener) {
                ((AdListener) interfaceC6298j3).onAdClicked();
            } else if (interfaceC6298j3 instanceof RewardedVideoAdListener) {
                ((RewardedVideoAdListener) interfaceC6298j3).onRewardedVideoClick();
            } else if (interfaceC6298j3 instanceof NativeAdListener) {
                ((NativeAdListener) interfaceC6298j3).onAdClick();
            } else if (interfaceC6298j3 instanceof InterstitialAdListener) {
                ((InterstitialAdListener) interfaceC6298j3).onAdClick();
            } else if (interfaceC6298j3 instanceof NativeUnifiedAdListener) {
                ((NativeUnifiedAdListener) interfaceC6298j3).onAdClick();
            } else if (interfaceC6298j3 instanceof UnifiedSplashAdListener) {
                ((UnifiedSplashAdListener) interfaceC6298j3).onAdClick();
            } else if (interfaceC6298j3 instanceof BZUnifiedAdListener) {
                ((BZUnifiedAdListener) interfaceC6298j3).onAdClick();
            }
        }
        m23196d();
    }

    /* JADX INFO: renamed from: a */
    public EnumC6623u5 m23230a(AbstractC6157e2 abstractC6157e2) {
        AdSpacesBean.BuyerBean buyerBeanMo20398m = abstractC6157e2.mo20398m();
        if (buyerBeanMo20398m == null) {
            return null;
        }
        String id = buyerBeanMo20398m.getId();
        String buyerSpaceUuId = buyerBeanMo20398m.getBuyerSpaceUuId();
        String zone = buyerBeanMo20398m.getZone();
        AbstractC6396mh.m23008a("BeiZis", "enter comparePrices compareWorker:" + abstractC6157e2.mo20402x() + ",mCurrentHighestWorker:" + this.f25381h);
        if (m23209h(abstractC6157e2.mo20402x())) {
            return m23176a(buyerSpaceUuId, abstractC6157e2, id);
        }
        C6371lk c6371lk = this.f25399z;
        if (c6371lk != null) {
            c6371lk.f25010i.m24362a(buyerSpaceUuId, 1);
        }
        if (this.f25392s >= 1) {
            m23192b(abstractC6157e2, 1);
            return m23203f(buyerSpaceUuId);
        }
        if (m23162L()) {
            return m23175a(buyerSpaceUuId, abstractC6157e2);
        }
        boolean zM23212i = m23212i(zone);
        boolean zM23204f = m23204f(abstractC6157e2);
        StringBuilder sb = new StringBuilder();
        sb.append("channel == mTimeStage = ");
        sb.append(this.f25393t == this.f25395v);
        sb.append(";isNeedComparePrices = ");
        sb.append(zM23212i);
        sb.append(",isHighestPrice:");
        sb.append(zM23204f);
        sb.append(";mCurrentHighestWorker:");
        sb.append(this.f25381h);
        AbstractC6396mh.m23008a("BeiZis", sb.toString());
        if (this.f25393t == this.f25394u && zM23212i && !zM23204f) {
            double dM23194c = m23194c(abstractC6157e2);
            double dM23194c2 = m23194c(this.f25381h);
            if (this.f25381h != null && dM23194c <= dM23194c2) {
                m23192b(abstractC6157e2, 1);
                if (m23204f(this.f25381h)) {
                    m23190b(1);
                }
                return m23203f(buyerSpaceUuId);
            }
            return m23175a(buyerSpaceUuId, abstractC6157e2);
        }
        return m23176a(buyerSpaceUuId, abstractC6157e2, id);
    }

    /* JADX INFO: renamed from: b */
    private double m23187b(AbstractC6157e2 abstractC6157e2) {
        AdSpacesBean.BuyerBean buyerBeanMo20398m;
        if (abstractC6157e2 == null || (buyerBeanMo20398m = abstractC6157e2.mo20398m()) == null) {
            return 0.0d;
        }
        return buyerBeanMo20398m.getBidPrice();
    }

    /* JADX INFO: renamed from: b */
    public void m23252b(Map map) {
        AbstractC6157e2 abstractC6157e2 = this.f25381h;
        if (abstractC6157e2 == null || map == null) {
            return;
        }
        abstractC6157e2.mo20395d(map);
    }

    /* JADX INFO: renamed from: a */
    private void m23179a(AbstractC6157e2 abstractC6157e2, int i) {
        if (abstractC6157e2 == null) {
            return;
        }
        for (AbstractC6157e2 abstractC6157e22 : m23220C().values()) {
            AdSpacesBean.BuyerBean buyerBeanMo20398m = abstractC6157e22.mo20398m();
            AdSpacesBean.BuyerBean buyerBeanMo20398m2 = abstractC6157e2.mo20398m();
            if (buyerBeanMo20398m != null && buyerBeanMo20398m2 != null && (TextUtils.isEmpty(buyerBeanMo20398m.getBuyerSpaceUuId()) || TextUtils.isEmpty(buyerBeanMo20398m2.getBuyerSpaceUuId()) || !buyerBeanMo20398m.getBuyerSpaceUuId().equals(buyerBeanMo20398m2.getBuyerSpaceUuId()))) {
                m23192b(abstractC6157e22, i);
                if (abstractC6157e22.m20893u() == EnumC6623u5.TO_DETERMINE) {
                    m23261j(buyerBeanMo20398m.getBuyerSpaceUuId());
                } else if (abstractC6157e22.mo20397h() == EnumC6102c2.ADDEFAULT) {
                    m23262k(buyerBeanMo20398m.getBuyerSpaceUuId());
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m23183a(String str, String str2, AbstractC6157e2 abstractC6157e2) {
        this.f25382i.put(m23200e(str) + "_" + str2, abstractC6157e2);
    }

    /* JADX INFO: renamed from: a */
    public AdSpacesBean.BuyerBean m23229a(String str, List list, String str2) {
        return AbstractC6130d2.m20515a(str, list, str2);
    }

    /* JADX INFO: renamed from: a */
    public void m23234a(int i, int i2, String str) {
        if (i != i2 || AbstractC6359l8.m22709b(this.f25385l) == null) {
            return;
        }
        AbstractC6359l8.m22714d(str + AbstractC6359l8.m22709b(this.f25385l).toString());
    }

    /* JADX INFO: renamed from: a */
    private int m23169a(AdSpacesBean.ForwardBean forwardBean, AdSpacesBean.BuyerBean buyerBean) {
        if (forwardBean == null || buyerBean == null) {
            return 0;
        }
        String buyerSpaceUuId = buyerBean.getBuyerSpaceUuId();
        if (this.f25399z.f25007f.m24360a(buyerSpaceUuId) == 3) {
            this.f25399z.f25008g.m24362a(buyerSpaceUuId, 1);
            if (this.f25399z.f25008g.m24360a(buyerSpaceUuId) == 1) {
                if (this.f25378e <= (forwardBean.getSleepTime() + System.currentTimeMillis()) - this.f25351A) {
                    this.f25399z.f25008g.m24362a(buyerSpaceUuId, 4);
                    return 4;
                }
                if (this.f25399z.f25012k.m24359a() == 2) {
                    this.f25399z.f25008g.m24362a(buyerSpaceUuId, 6);
                    return 6;
                }
                AbstractC6396mh.m23008a("BeiZis", "mUsableTime = " + this.f25378e + " forwardBean.getSleepTime() + System.currentTimeMillis() - mEnterRequestMethodTime = " + ((forwardBean.getSleepTime() + System.currentTimeMillis()) - this.f25351A) + ",forwardBean.getSleepTime() = " + forwardBean.getSleepTime());
                if (this.f25399z.m22776c()) {
                    this.f25399z.f25008g.m24362a(buyerSpaceUuId, -1);
                    return -1;
                }
                this.f25399z.f25008g.m24362a(buyerSpaceUuId, 2);
                return 2;
            }
        }
        this.f25399z.f25008g.m24362a(buyerSpaceUuId, -2);
        return -2;
    }

    /* JADX INFO: renamed from: a */
    public void m23238a(AdSpacesBean.ComponentBean componentBean, String str, boolean z, int i) {
        if (componentBean != null && (TextUtils.isEmpty(str) || (!"C2S".equalsIgnoreCase(str) && !"S2S".equalsIgnoreCase(str)))) {
            m23239a(componentBean, true);
            return;
        }
        AbstractC6157e2 abstractC6157e2 = this.f25381h;
        if (abstractC6157e2 != null && m23204f(abstractC6157e2)) {
            m23190b(1);
        } else {
            m23233a(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23232a() {
        AbstractC6157e2 abstractC6157e2 = this.f25381h;
        if (abstractC6157e2 != null) {
            abstractC6157e2.mo20813D0();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23244a(String str, UnifiedSplashAdResponse unifiedSplashAdResponse) {
        Log.d("BeiZis", "AdLoaded:" + str);
        if (this.f25384k) {
            return;
        }
        m23158F();
        m23179a(this.f25381h, 1);
        this.f25384k = true;
        this.f25392s = 1;
        m23210i();
        m23213j();
        InterfaceC6298j3 interfaceC6298j3 = this.f25380g;
        if (interfaceC6298j3 != null && (interfaceC6298j3 instanceof UnifiedSplashAdListener)) {
            ((UnifiedSplashAdListener) interfaceC6298j3).onAdLoaded(unifiedSplashAdResponse);
        }
        m23206g();
        f25350Y = true;
    }

    /* JADX INFO: renamed from: a */
    public void m23245a(String str, BeiZiUnifiedAdResponse beiZiUnifiedAdResponse) {
        Log.d("BeiZis", "AdLoaded:" + str);
        if (this.f25384k) {
            return;
        }
        m23158F();
        m23179a(this.f25381h, 1);
        this.f25384k = true;
        this.f25392s = 1;
        m23210i();
        m23213j();
        InterfaceC6298j3 interfaceC6298j3 = this.f25380g;
        if (interfaceC6298j3 != null && (interfaceC6298j3 instanceof BeiZiUnifiedAdListener)) {
            ((BeiZiUnifiedAdListener) interfaceC6298j3).onAdLoaded(beiZiUnifiedAdResponse);
        }
        m23206g();
        f25350Y = true;
    }

    /* JADX INFO: renamed from: a */
    public void m23246a(String str, BZUnifiedAdResponse bZUnifiedAdResponse) {
        Log.d("BeiZis", "AdLoaded:" + str);
        if (this.f25384k) {
            return;
        }
        m23158F();
        m23179a(this.f25381h, 1);
        this.f25384k = true;
        this.f25392s = 1;
        m23210i();
        m23213j();
        InterfaceC6298j3 interfaceC6298j3 = this.f25380g;
        if (interfaceC6298j3 != null && (interfaceC6298j3 instanceof BZUnifiedAdListener)) {
            ((BZUnifiedAdListener) interfaceC6298j3).onAdLoaded(bZUnifiedAdResponse);
        }
        m23206g();
        f25350Y = true;
    }

    /* JADX INFO: renamed from: a */
    public void m23242a(String str, int i) {
        InterfaceC6298j3 interfaceC6298j3 = this.f25380g;
        if (interfaceC6298j3 != null) {
            if (interfaceC6298j3 instanceof AdListener) {
                ((AdListener) interfaceC6298j3).onAdFailedToLoad(i);
            } else if (interfaceC6298j3 instanceof RewardedVideoAdListener) {
                ((RewardedVideoAdListener) interfaceC6298j3).onRewardedVideoAdFailedToLoad(i);
            } else if (interfaceC6298j3 instanceof NativeAdListener) {
                ((NativeAdListener) interfaceC6298j3).onAdFailed(i);
            } else if (interfaceC6298j3 instanceof InterstitialAdListener) {
                ((InterstitialAdListener) interfaceC6298j3).onAdFailed(i);
            } else if (interfaceC6298j3 instanceof NativeUnifiedAdListener) {
                ((NativeUnifiedAdListener) interfaceC6298j3).onAdFailed(i);
            } else if (interfaceC6298j3 instanceof UnifiedSplashAdListener) {
                ((UnifiedSplashAdListener) interfaceC6298j3).onAdFailed(i);
            } else if (interfaceC6298j3 instanceof BeiZiUnifiedAdListener) {
                ((BeiZiUnifiedAdListener) interfaceC6298j3).onAdFailed(i);
            } else if (interfaceC6298j3 instanceof BZUnifiedAdListener) {
                ((BZUnifiedAdListener) interfaceC6298j3).onAdFailed(i);
            }
        }
        m23210i();
        m23213j();
        this.f25392s = 3;
        m23259f();
        f25350Y = true;
    }

    /* JADX INFO: renamed from: a */
    public void m23233a(int i) {
        if (i != 10140) {
            if (this.f25392s >= 1) {
                return;
            }
            if (i != 9999 && (m23162L() || m23161K())) {
                return;
            }
        }
        if (C6508q1.m23854i().m23858A() && i == 9999) {
            i = 3;
        }
        InterfaceC6298j3 interfaceC6298j3 = this.f25380g;
        if (interfaceC6298j3 != null) {
            if (interfaceC6298j3 instanceof AdListener) {
                ((AdListener) interfaceC6298j3).onAdFailedToLoad(i);
            } else if (interfaceC6298j3 instanceof RewardedVideoAdListener) {
                ((RewardedVideoAdListener) interfaceC6298j3).onRewardedVideoAdFailedToLoad(i);
            } else if (interfaceC6298j3 instanceof NativeAdListener) {
                ((NativeAdListener) interfaceC6298j3).onAdFailed(i);
            } else if (interfaceC6298j3 instanceof InterstitialAdListener) {
                ((InterstitialAdListener) interfaceC6298j3).onAdFailed(i);
            } else if (interfaceC6298j3 instanceof NativeUnifiedAdListener) {
                ((NativeUnifiedAdListener) interfaceC6298j3).onAdFailed(i);
            } else if (interfaceC6298j3 instanceof UnifiedSplashAdListener) {
                ((UnifiedSplashAdListener) interfaceC6298j3).onAdFailed(i);
            } else if (interfaceC6298j3 instanceof BeiZiUnifiedAdListener) {
                ((BeiZiUnifiedAdListener) interfaceC6298j3).onAdFailed(i);
            } else if (interfaceC6298j3 instanceof BZUnifiedAdListener) {
                ((BZUnifiedAdListener) interfaceC6298j3).onAdFailed(i);
            }
        }
        m23210i();
        m23213j();
        this.f25392s = 3;
        m23259f();
        f25350Y = true;
    }

    /* JADX INFO: renamed from: a */
    public void m23243a(String str, View view) {
        InterfaceC6298j3 interfaceC6298j3 = this.f25380g;
        if (interfaceC6298j3 != null && view != null && (interfaceC6298j3 instanceof NativeAdListener)) {
            ((NativeAdListener) interfaceC6298j3).onAdClosed(view);
        }
        m23201e();
    }

    /* JADX INFO: renamed from: a */
    public void m23235a(long j) {
        InterfaceC6298j3 interfaceC6298j3 = this.f25380g;
        if (interfaceC6298j3 == null || !(interfaceC6298j3 instanceof AdListener)) {
            return;
        }
        ((AdListener) interfaceC6298j3).onAdTick(j);
    }

    /* JADX INFO: renamed from: a */
    private EnumC6623u5 m23175a(String str, AbstractC6157e2 abstractC6157e2) {
        AbstractC6396mh.m23008a("BeiZis", "comparePrices handleCompeteToDetermine worker:" + abstractC6157e2.mo20402x());
        this.f25381h = abstractC6157e2;
        this.f25399z.f25010i.m24362a(str, 2);
        m23213j();
        return EnumC6623u5.TO_DETERMINE;
    }

    /* JADX INFO: renamed from: a */
    private EnumC6623u5 m23176a(String str, AbstractC6157e2 abstractC6157e2, String str2) {
        if (!this.f25398y) {
            m23180a(abstractC6157e2, str2);
            m23210i();
            m23213j();
            return m23205g(str);
        }
        m23192b(abstractC6157e2, 1);
        return m23203f(str);
    }

    /* JADX INFO: renamed from: a */
    private void m23180a(AbstractC6157e2 abstractC6157e2, String str) {
        this.f25398y = true;
        AbstractC6396mh.m23008a("BeiZis", "---handleCompeteSuccess---" + str + "---" + m23194c(abstractC6157e2));
        this.f25381h = abstractC6157e2;
        m23179a(abstractC6157e2, 1);
    }

    /* JADX INFO: renamed from: a */
    public void m23237a(InterfaceC6298j3 interfaceC6298j3) {
        this.f25380g = interfaceC6298j3;
    }

    /* JADX INFO: renamed from: a */
    public void m23249a(boolean z) {
        this.f25386m = z;
    }

    /* JADX INFO: renamed from: a */
    public void m23248a(Map map) {
        if (map == null) {
            return;
        }
        try {
            AbstractC6157e2 abstractC6157e2 = this.f25381h;
            if (abstractC6157e2 != null) {
                abstractC6157e2.mo20394c(map);
                return;
            }
            Map mapM23220C = m23220C();
            if (mapM23220C != null && mapM23220C.size() != 0) {
                for (AbstractC6157e2 abstractC6157e22 : mapM23220C.values()) {
                    if (abstractC6157e22 != null && abstractC6157e22.mo20402x().equalsIgnoreCase("BEIZI")) {
                        abstractC6157e22.mo20394c(map);
                        return;
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m23184a(JSONObject jSONObject) {
        Map map;
        JSONObject jSONObjectMo20400p;
        if (jSONObject == null) {
            return;
        }
        try {
            if (this.f25381h != null && (map = this.f25369S) != null && map.containsKey("materialInfo") && (jSONObjectMo20400p = this.f25381h.mo20400p()) != null && jSONObjectMo20400p.has("materialInfo")) {
                jSONObject.put("materialInfo", jSONObjectMo20400p.optJSONObject("materialInfo"));
            }
        } catch (Throwable unused) {
        }
    }
}
