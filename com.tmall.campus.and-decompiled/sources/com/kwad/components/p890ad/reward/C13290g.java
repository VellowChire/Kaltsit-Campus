package com.kwad.components.p890ad.reward;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.innerEc.live.base.InterfaceC13679f;
import com.kwad.components.core.offline.p1008a.p1011c.InterfaceC13780a;
import com.kwad.components.core.p1001j.C13761a;
import com.kwad.components.core.p1001j.C13763c;
import com.kwad.components.core.p1001j.C13764d;
import com.kwad.components.core.p1005n.AbstractC13774b;
import com.kwad.components.core.p1005n.C13771a;
import com.kwad.components.core.p1005n.p1006a.InterfaceC13772a;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.playable.C13907a;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.proxy.AbstractC13916f;
import com.kwad.components.core.webview.tachikoma.p1045d.DialogFragmentC14162e;
import com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14168a;
import com.kwad.components.offline.api.core.adlive.IAdLiveOfflineView;
import com.kwad.components.p890ad.p930j.C13216c;
import com.kwad.components.p890ad.p932l.C13220a;
import com.kwad.components.p890ad.reward.DialogFragmentC13294h;
import com.kwad.components.p890ad.reward.monitor.C13348b;
import com.kwad.components.p890ad.reward.monitor.LivePlayMonitorType;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.components.p890ad.reward.p940c.C13262a;
import com.kwad.components.p890ad.reward.p940c.C13263b;
import com.kwad.components.p890ad.reward.p942e.C13278f;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13274b;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13276d;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13277e;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13279g;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13287o;
import com.kwad.components.p890ad.reward.p943f.C13289a;
import com.kwad.components.p890ad.reward.p947j.C13301a;
import com.kwad.components.p890ad.reward.p947j.C13302b;
import com.kwad.components.p890ad.reward.p948k.InterfaceC13304a;
import com.kwad.components.p890ad.reward.p948k.InterfaceC13327s;
import com.kwad.components.p890ad.reward.p948k.p949a.DialogFragmentC13306b;
import com.kwad.components.p890ad.reward.p950l.p951a.C13332a;
import com.kwad.components.p890ad.reward.p950l.p952b.C13334a;
import com.kwad.components.p890ad.reward.p953m.C13342e;
import com.kwad.components.p890ad.reward.p953m.InterfaceC13340c;
import com.kwad.components.p890ad.reward.p954n.ViewOnClickListenerC13368p;
import com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.LiveDetailReward;
import com.kwad.sdk.core.response.model.TKAdLiveShopItemInfo;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15598bx;
import com.kwad.sdk.utils.C15599by;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C13290g extends C13771a {

    /* JADX INFO: renamed from: dU */
    @Nullable
    public IAdLiveOfflineView f56600dU;

    /* JADX INFO: renamed from: jM */
    public boolean f56601jM;

    /* JADX INFO: renamed from: jh */
    public boolean f56602jh;

    /* JADX INFO: renamed from: jk */
    private Handler f56603jk;
    public AdResultData mAdResultData;

    @NonNull
    public InterfaceC13276d mAdRewardStepListener;

    @Nullable
    public C13609d mApkDownloadHelper;
    public boolean mCheckExposureResult;
    public long mPageEnterTime;

    @Nullable
    public JSONObject mReportExtData;
    private boolean mRewardVerifyCalled;

    @NonNull
    public AdBaseFrameLayout mRootContainer;
    public int mScreenOrientation;
    public long mStartRenderTime;
    public C15598bx mTimerHelper;

    @NonNull
    public KsVideoPlayConfig mVideoPlayConfig;

    /* JADX INFO: renamed from: na */
    public boolean f56604na;

    /* JADX INFO: renamed from: sA */
    @Nullable
    public C13907a f56605sA;

    /* JADX INFO: renamed from: sB */
    @NonNull
    public RewardActionBarControl f56606sB;

    /* JADX INFO: renamed from: sC */
    @Nullable
    public C13300j f56607sC;

    /* JADX INFO: renamed from: sD */
    @Nullable
    public C13220a f56608sD;

    /* JADX INFO: renamed from: sE */
    @Nullable
    public C13269d f56609sE;

    /* JADX INFO: renamed from: sF */
    private final PriorityQueue<InterfaceC13279g> f56610sF;

    /* JADX INFO: renamed from: sG */
    public final List<InterfaceC13304a> f56611sG;

    /* JADX INFO: renamed from: sH */
    private final List<InterfaceC13327s> f56612sH;

    /* JADX INFO: renamed from: sI */
    private final List<InterfaceC13340c> f56613sI;

    /* JADX INFO: renamed from: sJ */
    public Set<InterfaceC13277e> f56614sJ;

    /* JADX INFO: renamed from: sK */
    @Nullable
    private InterfaceC14168a f56615sK;

    /* JADX INFO: renamed from: sL */
    private boolean f56616sL;

    /* JADX INFO: renamed from: sM */
    private boolean f56617sM;

    /* JADX INFO: renamed from: sN */
    private boolean f56618sN;

    /* JADX INFO: renamed from: sO */
    public boolean f56619sO;

    /* JADX INFO: renamed from: sP */
    public boolean f56620sP;

    /* JADX INFO: renamed from: sQ */
    public boolean f56621sQ;

    /* JADX INFO: renamed from: sR */
    public boolean f56622sR;

    /* JADX INFO: renamed from: sS */
    private boolean f56623sS;

    /* JADX INFO: renamed from: sT */
    public boolean f56624sT;

    /* JADX INFO: renamed from: sU */
    public boolean f56625sU;

    /* JADX INFO: renamed from: sV */
    public List<Integer> f56626sV;

    /* JADX INFO: renamed from: sW */
    public int f56627sW;

    /* JADX INFO: renamed from: sX */
    public int f56628sX;

    /* JADX INFO: renamed from: sY */
    public int f56629sY;

    /* JADX INFO: renamed from: sZ */
    public boolean f56630sZ;

    /* JADX INFO: renamed from: sx */
    public boolean f56631sx;

    /* JADX INFO: renamed from: sy */
    @NonNull
    public InterfaceC13274b f56632sy;

    /* JADX INFO: renamed from: sz */
    public C13342e f56633sz;

    /* JADX INFO: renamed from: ta */
    @Nullable
    public ViewOnClickListenerC13368p f56634ta;

    /* JADX INFO: renamed from: tb */
    public boolean f56635tb;

    /* JADX INFO: renamed from: tc */
    @Nullable
    private PlayableSource f56636tc;

    /* JADX INFO: renamed from: td */
    private boolean f56637td;

    /* JADX INFO: renamed from: te */
    public long f56638te;

    /* JADX INFO: renamed from: tf */
    private List<DialogInterface.OnDismissListener> f56639tf;

    /* JADX INFO: renamed from: tg */
    @Nullable
    public InterfaceC13287o f56640tg;

    /* JADX INFO: renamed from: th */
    public boolean f56641th;

    /* JADX INFO: renamed from: ti */
    @Nullable
    public C13334a f56642ti;

    /* JADX INFO: renamed from: tj */
    @Nullable
    public C13332a f56643tj;

    /* JADX INFO: renamed from: tk */
    public int f56644tk;

    /* JADX INFO: renamed from: tl */
    private int f56645tl;

    /* JADX INFO: renamed from: tm */
    public long f56646tm;

    /* JADX INFO: renamed from: tn */
    public long f56647tn;

    /* JADX INFO: renamed from: to */
    public boolean f56648to;

    /* JADX INFO: renamed from: tp */
    private boolean f56649tp;

    /* JADX INFO: renamed from: tq */
    private boolean f56650tq;

    /* JADX INFO: renamed from: tr */
    public boolean f56651tr;

    /* JADX INFO: renamed from: ts */
    public boolean f56652ts;

    /* JADX INFO: renamed from: tt */
    @NonNull
    public LoadStrategy f56653tt;

    /* JADX INFO: renamed from: tu */
    private RewardRenderResult f56654tu;

    /* JADX INFO: renamed from: tv */
    private List<a> f56655tv;

    /* JADX INFO: renamed from: tw */
    private List<b> f56656tw;

    /* JADX INFO: renamed from: tx */
    private List<C13761a.a> f56657tx;

    /* JADX INFO: renamed from: ty */
    private List<InterfaceC13679f> f56658ty;

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.g$a */
    public interface a {
        /* JADX INFO: renamed from: hp */
        void mo61108hp();

        /* JADX INFO: renamed from: hq */
        void mo61109hq();

        /* JADX INFO: renamed from: hr */
        void mo61110hr();

        /* JADX INFO: renamed from: hs */
        void mo61111hs();
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.g$b */
    public interface b {
        boolean interceptPlayCardResume();
    }

    /* JADX INFO: renamed from: a */
    public final void m61062a(AdResultData adResultData) {
        this.mAdResultData = adResultData;
        this.mAdTemplate = C15134c.m69145r(adResultData);
    }

    public C13290g(AbstractC13774b<?> abstractC13774b) {
        super(abstractC13774b);
        this.f56631sx = false;
        this.f56610sF = new PriorityQueue<>();
        this.f56611sG = new CopyOnWriteArrayList();
        this.f56612sH = new CopyOnWriteArrayList();
        this.f56613sI = new CopyOnWriteArrayList();
        this.f56614sJ = new HashSet();
        this.f56616sL = false;
        this.f56617sM = false;
        this.f56618sN = false;
        this.f56620sP = false;
        this.f56621sQ = false;
        this.f56622sR = false;
        this.f56623sS = false;
        this.f56624sT = false;
        this.mRewardVerifyCalled = false;
        this.f56625sU = false;
        this.f56626sV = new ArrayList();
        this.mCheckExposureResult = true;
        this.f56627sW = 1;
        this.f56628sX = 1;
        this.f56629sY = 0;
        this.f56630sZ = false;
        this.f56635tb = false;
        this.f56636tc = null;
        this.f56637td = false;
        this.f56601jM = false;
        this.f56639tf = new CopyOnWriteArrayList();
        this.f56603jk = new Handler(Looper.getMainLooper());
        this.f56641th = false;
        this.f56645tl = 2;
        this.f56649tp = false;
        this.f56650tq = false;
        this.f56651tr = false;
        this.f56652ts = false;
        this.f56653tt = LoadStrategy.FULL_TK;
        this.f56655tv = new CopyOnWriteArrayList();
        this.f56656tw = new CopyOnWriteArrayList();
        this.f56657tx = new CopyOnWriteArrayList();
        this.f56658ty = new CopyOnWriteArrayList();
        this.abk.add(new InterfaceC13772a() { // from class: com.kwad.components.ad.reward.g.1
            @Override // com.kwad.components.core.p1005n.p1006a.InterfaceC13772a
            /* JADX INFO: renamed from: hk */
            public final void mo61101hk() {
                C13290g.this.m61033gO();
            }

            @Override // com.kwad.components.core.p1005n.p1006a.InterfaceC13772a
            /* JADX INFO: renamed from: c */
            public final void mo61099c(AbstractC13916f abstractC13916f) {
                C13290g.this.m61081gP();
            }

            @Override // com.kwad.components.core.p1005n.p1006a.InterfaceC13772a
            /* JADX INFO: renamed from: d */
            public final void mo61100d(AbstractC13916f abstractC13916f) {
                C13290g.this.m61082gQ();
            }

            @Override // com.kwad.components.core.p1005n.p1006a.InterfaceC13772a
            /* JADX INFO: renamed from: hl */
            public final void mo61102hl() {
                C13290g.this.m61034gR();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: gO */
    public void m61033gO() {
        Iterator<a> it = this.f56655tv.iterator();
        while (it.hasNext()) {
            it.next().mo61108hp();
        }
    }

    /* JADX INFO: renamed from: gP */
    public final void m61081gP() {
        if (this.f56618sN || this.f56616sL || this.f56649tp) {
            return;
        }
        Iterator<b> it = this.f56656tw.iterator();
        boolean zInterceptPlayCardResume = false;
        while (it.hasNext()) {
            zInterceptPlayCardResume |= it.next().interceptPlayCardResume();
        }
        if (zInterceptPlayCardResume) {
            return;
        }
        Iterator<a> it2 = this.f56655tv.iterator();
        while (it2.hasNext()) {
            it2.next().mo61109hq();
        }
    }

    /* JADX INFO: renamed from: gQ */
    public final void m61082gQ() {
        Iterator<a> it = this.f56655tv.iterator();
        while (it.hasNext()) {
            it.next().mo61110hr();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: gR */
    public void m61034gR() {
        Iterator<a> it = this.f56655tv.iterator();
        while (it.hasNext()) {
            it.next().mo61111hs();
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m61038A(boolean z) {
        this.f56618sN = z;
        if (z) {
            m61082gQ();
        } else {
            m61081gP();
        }
    }

    /* JADX INFO: renamed from: gS */
    public final boolean m61083gS() {
        return this.f56618sN;
    }

    /* JADX INFO: renamed from: a */
    public final void m61053a(a aVar) {
        this.f56655tv.add(aVar);
    }

    /* JADX INFO: renamed from: b */
    public final void m61069b(a aVar) {
        this.f56655tv.remove(aVar);
    }

    /* JADX INFO: renamed from: a */
    public final void m61054a(b bVar) {
        this.f56656tw.add(bVar);
    }

    /* JADX INFO: renamed from: b */
    public final void m61070b(b bVar) {
        this.f56656tw.remove(bVar);
    }

    /* JADX INFO: renamed from: a */
    public final void m61055a(InterfaceC13304a interfaceC13304a) {
        this.f56611sG.add(interfaceC13304a);
    }

    /* JADX INFO: renamed from: b */
    public final void m61071b(InterfaceC13304a interfaceC13304a) {
        this.f56611sG.remove(interfaceC13304a);
    }

    /* JADX INFO: renamed from: a */
    public final void m61056a(InterfaceC13327s interfaceC13327s) {
        this.f56612sH.add(interfaceC13327s);
    }

    /* JADX INFO: renamed from: b */
    public final void m61072b(InterfaceC13327s interfaceC13327s) {
        this.f56612sH.remove(interfaceC13327s);
    }

    /* JADX INFO: renamed from: a */
    public final void m61057a(InterfaceC13340c interfaceC13340c) {
        if (interfaceC13340c != null) {
            this.f56613sI.add(interfaceC13340c);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m61073b(InterfaceC13340c interfaceC13340c) {
        if (interfaceC13340c != null) {
            this.f56613sI.remove(interfaceC13340c);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m61058a(InterfaceC13679f interfaceC13679f) {
        if (interfaceC13679f != null) {
            this.f56658ty.add(interfaceC13679f);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m61074b(InterfaceC13679f interfaceC13679f) {
        if (interfaceC13679f != null) {
            this.f56658ty.remove(interfaceC13679f);
        }
    }

    /* JADX INFO: renamed from: gT */
    public final void m61084gT() {
        m61023a(this.f56613sI, new InterfaceC15341a<InterfaceC13340c>() { // from class: com.kwad.components.ad.reward.g.5
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            public final /* synthetic */ void accept(InterfaceC13340c interfaceC13340c) {
                m61106c(interfaceC13340c);
            }

            /* JADX INFO: renamed from: c */
            private static void m61106c(InterfaceC13340c interfaceC13340c) {
                interfaceC13340c.mo61266jN();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static <T> void m61023a(List<T> list, InterfaceC15341a<T> interfaceC15341a) {
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                interfaceC15341a.accept(it.next());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m61063a(LiveDetailReward liveDetailReward) {
        Iterator<InterfaceC13679f> it = this.f56658ty.iterator();
        while (it.hasNext()) {
            it.next().mo61743b(liveDetailReward);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: gU */
    public final String m61085gU() {
        TKAdLiveShopItemInfo tKAdLiveShopItemInfo = this.mAdTemplate.tkLiveShopItemInfo;
        if (tKAdLiveShopItemInfo == null) {
            return null;
        }
        return tKAdLiveShopItemInfo.itemId;
    }

    @Override // com.kwad.components.core.p1005n.C13771a, com.kwad.sdk.mvp.AbstractC15470a
    public final void release() {
        m61035gV();
        C13342e c13342e = this.f56633sz;
        if (c13342e != null) {
            c13342e.release();
        }
    }

    /* JADX INFO: renamed from: gV */
    private void m61035gV() {
        this.f56610sF.clear();
        C13609d c13609d = this.mApkDownloadHelper;
        if (c13609d != null) {
            c13609d.clear();
        }
        C13300j c13300j = this.f56607sC;
        if (c13300j != null) {
            c13300j.release();
        }
        C13269d c13269d = this.f56609sE;
        if (c13269d != null) {
            c13269d.release();
        }
        Set<InterfaceC13277e> set = this.f56614sJ;
        if (set != null) {
            set.clear();
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m61032g(AdInfo adInfo) {
        return C15133b.m69138g(adInfo) && !C13256b.m60913l(adInfo);
    }

    @MainThread
    /* JADX INFO: renamed from: b */
    public final void m61068b(InterfaceC13279g interfaceC13279g) {
        this.f56610sF.offer(interfaceC13279g);
    }

    @MainThread
    /* JADX INFO: renamed from: c */
    public final void m61077c(InterfaceC13279g interfaceC13279g) {
        this.f56610sF.remove(interfaceC13279g);
    }

    private static boolean isMainThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    /* JADX INFO: renamed from: gW */
    public final void m61086gW() {
        if (isMainThread()) {
            m61036gX();
        } else {
            this.f56603jk.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.g.6
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C13290g.this.m61036gX();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: gX */
    public void m61036gX() {
        try {
            int size = this.f56610sF.size();
            for (int i = 0; i < size; i++) {
                InterfaceC13279g interfaceC13279gPoll = this.f56610sF.poll();
                if (interfaceC13279gPoll != null) {
                    interfaceC13279gPoll.mo59968dd();
                }
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m61049a(long j, long j2, int i) {
        Iterator<InterfaceC13277e> it = this.f56614sJ.iterator();
        while (it.hasNext()) {
            it.next().mo60014dw();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m61046a(int i, Context context, int i2, int i3) {
        m61065b(i, context, i2, i3);
    }

    /* JADX INFO: renamed from: b */
    public final void m61065b(int i, Context context, int i2, int i3) {
        m61048a(i, context, i2, i3, 0L, false, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m61047a(int i, Context context, int i2, int i3, long j) {
        m61048a(1, context, 40, 1, j, false, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m61048a(int i, Context context, final int i2, int i3, long j, boolean z, final C14554b c14554b) {
        C13606a.m63178a(new C13606a.a(context).m63206aJ(this.mAdTemplate).m63229b(this.mApkDownloadHelper).m63221as(false).m63210aN(i3).m63198D(j).m63209aM(i2).m63208aL(i).m63216ap(m61085gU()).m63202a(new Callable<String>() { // from class: com.kwad.components.ad.reward.g.8
            /* JADX INFO: Access modifiers changed from: private */
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: hn, reason: merged with bridge method [inline-methods] */
            public String call() {
                C13342e c13342e = C13290g.this.f56633sz;
                if (c13342e != null) {
                    return c13342e.m61288lt().getCurrentShowShopItemInfo().itemId;
                }
                return null;
            }
        }).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.reward.g.7
            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
            public final void onAdClicked() {
                try {
                    C13290g.this.m61018a(i2, c14554b);
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m61018a(int i, C14554b c14554b) {
        if (c14554b == null) {
            c14554b = new C14554b();
        }
        c14554b.m67225ec(i);
        c14554b.m67245f(this.mRootContainer.getTouchCoords());
        C13302b.m61171a(this.mAdTemplate, (String) null, (String) null, c14554b, this.mReportExtData);
        C13262a.m60954ih().m60959e(this.mAdTemplate, C13263b.STATUS_NONE);
        this.f56632sy.mo60066dc();
    }

    /* JADX INFO: renamed from: aj */
    public final void m61064aj(int i) {
        this.f56645tl = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m61050a(DialogInterface.OnDismissListener onDismissListener) {
        this.f56639tf.add(onDismissListener);
    }

    /* JADX INFO: renamed from: b */
    public final void m61066b(DialogInterface.OnDismissListener onDismissListener) {
        this.f56639tf.remove(onDismissListener);
    }

    /* JADX INFO: renamed from: d */
    public final void m61078d(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.f56639tf.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m61052a(@Nullable InterfaceC13287o interfaceC13287o) {
        this.f56640tg = interfaceC13287o;
    }

    /* JADX INFO: renamed from: gY */
    public final boolean m61087gY() {
        return this.f56650tq;
    }

    /* JADX INFO: renamed from: B */
    public final void m61039B(boolean z) {
        this.f56650tq = z;
    }

    /* JADX INFO: renamed from: gZ */
    public final void m61088gZ() {
        InterfaceC14168a interfaceC14168a = this.f56615sK;
        if (interfaceC14168a == null) {
            return;
        }
        interfaceC14168a.mo61825kw();
    }

    /* JADX INFO: renamed from: a */
    public final void m61061a(InterfaceC14168a interfaceC14168a) {
        this.f56615sK = interfaceC14168a;
    }

    /* JADX INFO: renamed from: ha */
    public final boolean m61089ha() {
        return this.f56623sS;
    }

    @Nullable
    /* JADX INFO: renamed from: hb */
    public final PlayableSource m61090hb() {
        return this.f56636tc;
    }

    /* JADX INFO: renamed from: d */
    public final void m61079d(@Nullable PlayableSource playableSource) {
        this.f56636tc = playableSource;
    }

    /* JADX INFO: renamed from: hc */
    public final boolean m61091hc() {
        return this.f56637td;
    }

    /* JADX INFO: renamed from: C */
    public final void m61040C(boolean z) {
        this.f56637td = true;
    }

    /* JADX INFO: renamed from: b */
    public final void m61067b(C13263b c13263b) {
        C13262a.m60954ih().m60958a(this.mAdTemplate, c13263b);
    }

    /* JADX INFO: renamed from: a */
    public final void m61060a(final C13763c c13763c) {
        final C13764d c13764dM60991Q = C13278f.m60991Q(this.mAdTemplate.getUniqueId());
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.g.9
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13764d c13764d = c13764dM60991Q;
                if (c13764d != null) {
                    c13764d.m63953c(c13763c);
                }
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m61076b(final C13763c c13763c) {
        final C13764d c13764dM60991Q = C13278f.m60991Q(this.mAdTemplate.getUniqueId());
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.g.10
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13764d c13764d = c13764dM60991Q;
                if (c13764d != null) {
                    c13764d.m63954d(c13763c);
                }
            }
        });
    }

    /* JADX INFO: renamed from: hd */
    public final List<C13761a.a> m61092hd() {
        return this.f56657tx;
    }

    /* JADX INFO: renamed from: a */
    public final void m61059a(C13761a.a aVar) {
        List<C13761a.a> list = this.f56657tx;
        if (list != null) {
            list.add(aVar);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m61075b(C13761a.a aVar) {
        List<C13761a.a> list = this.f56657tx;
        if (list != null) {
            list.remove(aVar);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static C13763c m61017a(List<C13763c> list, long j) {
        if (j >= 0 && list != null) {
            for (C13763c c13763c : list) {
                if (C15136e.m69178eY(c13763c.getAdTemplate()) == j) {
                    return c13763c;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m61051a(RewardRenderResult rewardRenderResult) {
        this.f56654tu = rewardRenderResult;
    }

    /* JADX INFO: renamed from: he */
    public final RewardRenderResult m61093he() {
        return this.f56654tu;
    }

    /* JADX INFO: renamed from: hf */
    public final boolean m61094hf() {
        return RewardRenderResult.NEO_TK.equals(this.f56654tu);
    }

    /* JADX INFO: renamed from: hg */
    public final boolean m61095hg() {
        return this.f56649tp;
    }

    /* JADX INFO: renamed from: D */
    public final void m61041D(boolean z) {
        this.f56649tp = true;
    }

    /* JADX INFO: renamed from: hh */
    public final boolean m61096hh() {
        return this.f56617sM || this.f56616sL;
    }

    /* JADX INFO: renamed from: E */
    public final void m61043E(boolean z) {
        this.f56617sM = z;
    }

    /* JADX INFO: renamed from: F */
    public final void m61044F(boolean z) {
        this.f56616sL = z;
    }

    /* JADX INFO: renamed from: hi */
    public final boolean m61097hi() {
        return this.mRewardVerifyCalled;
    }

    /* JADX INFO: renamed from: G */
    public final void m61045G(final boolean z) {
        if (z != this.mRewardVerifyCalled) {
            m61023a(this.f56612sH, new InterfaceC15341a<InterfaceC13327s>() { // from class: com.kwad.components.ad.reward.g.11
                /* JADX INFO: Access modifiers changed from: private */
                @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public void accept(InterfaceC13327s interfaceC13327s) {
                    interfaceC13327s.mo61197ac(z);
                }
            });
        }
        this.mRewardVerifyCalled = z;
    }

    /* JADX INFO: renamed from: a */
    public static void m61020a(Context context, C13290g c13290g, ViewGroup viewGroup) {
        IAdLiveOfflineView iAdLiveOfflineViewM60546a;
        AdInfo adInfoM69168eO = C15136e.m69168eO(c13290g.mAdTemplate);
        InterfaceC13780a interfaceC13780a = (InterfaceC13780a) C14513d.m67002f(InterfaceC13780a.class);
        if (interfaceC13780a != null && interfaceC13780a.mo63972tu() && C15132a.m68925cY(C15136e.m69168eO(c13290g.mAdTemplate))) {
            try {
                iAdLiveOfflineViewM60546a = C13216c.m60546a(interfaceC13780a, context, C15132a.m68882bl(adInfoM69168eO) == 8 ? 1 : 0);
            } catch (Throwable th) {
                C13348b.m61325a(2, ServiceProvider.getAppId(), String.valueOf(C15132a.m68949cw(adInfoM69168eO)), Long.valueOf(C15132a.m68951cy(adInfoM69168eO)), LivePlayMonitorType.AD_LIVE_IMPL_LOAD_ERROR.getValue(), "AdLiveImpl load error: " + th.getMessage());
                iAdLiveOfflineViewM60546a = null;
            }
            IAdLiveOfflineView iAdLiveOfflineView = iAdLiveOfflineViewM60546a;
            if (iAdLiveOfflineView != null) {
                View view = iAdLiveOfflineView.getView();
                c13290g.f56600dU = iAdLiveOfflineView;
                viewGroup.addView(view);
                c13290g.f56633sz.m61280a(2, new C13289a(c13290g.mAdTemplate, interfaceC13780a.getAdLivePlayModule(iAdLiveOfflineView, ServiceProvider.getAppId(), String.valueOf(C15132a.m68949cw(adInfoM69168eO)), C15132a.m68950cx(adInfoM69168eO), C15132a.m68951cy(adInfoM69168eO), C15136e.m69162eI(c13290g.mAdTemplate)), adInfoM69168eO));
            }
        }
    }

    /* JADX INFO: renamed from: R */
    public static boolean m61014R(AdTemplate adTemplate) {
        return C15136e.m69193n(adTemplate, C13256b.m60913l(C15136e.m69168eO(adTemplate)));
    }

    /* JADX INFO: renamed from: S */
    public static boolean m61015S(AdTemplate adTemplate) {
        return C15136e.m69156S(adTemplate);
    }

    /* JADX INFO: renamed from: T */
    public static boolean m61016T(AdTemplate adTemplate) {
        if (C15132a.m68965de(C15136e.m69168eO(adTemplate))) {
            return false;
        }
        return m61014R(adTemplate) || m61015S(adTemplate);
    }

    /* JADX INFO: renamed from: h */
    public static long m61037h(AdInfo adInfo) {
        return C15132a.m68824ah(adInfo) * 1000;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m61025b(C13290g c13290g) {
        return c13290g.f56616sL;
    }

    /* JADX INFO: renamed from: a */
    public static void m61022a(C13290g c13290g, final DialogFragmentC13294h.c cVar, final DialogFragmentC13294h.a aVar) {
        if (!c13290g.f56633sz.m61287ls()) {
            AdInfo adInfoM69168eO = C15136e.m69168eO(c13290g.mAdTemplate);
            dialogFragmentC13306bM61026c = (C13256b.m60912k(adInfoM69168eO) || C15132a.m68943cq(adInfoM69168eO) == 2) ? m61026c(c13290g) : null;
            if (dialogFragmentC13306bM61026c == null) {
                dialogFragmentC13306bM61026c = m61028d(c13290g);
            }
        }
        DialogFragmentC13306b dialogFragmentC13306b = dialogFragmentC13306bM61026c;
        if (dialogFragmentC13306b != null) {
            DialogFragmentC13306b.m61187a(dialogFragmentC13306b, c13290g.getActivity(), c13290g.f56633sz.getPlayDuration(), aVar, new DialogFragmentC14162e.a() { // from class: com.kwad.components.ad.reward.g.12
                @Override // com.kwad.components.core.webview.tachikoma.p1045d.DialogFragmentC14162e.a
                /* JADX INFO: renamed from: ho */
                public final boolean mo61104ho() {
                    C13290g.m61024b(C13290g.this, cVar, aVar);
                    return true;
                }
            });
        } else {
            m61024b(c13290g, cVar, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m61024b(C13290g c13290g, DialogFragmentC13294h.c cVar, DialogFragmentC13294h.a aVar) {
        boolean zM61025b = m61025b(c13290g);
        C14994c.m68247d("RewardCallerContext", "showNativeCloseDialog isCloseDialogShowing: " + zM61025b);
        if (zM61025b) {
            return;
        }
        DialogFragmentC13294h.m61127a(c13290g.getActivity(), c13290g.mAdTemplate, cVar, aVar);
    }

    /* JADX INFO: renamed from: e */
    public final void m61080e(final boolean z, final boolean z2) {
        if (this.f56633sz.m61287ls()) {
            C15599by.runOnUiThreadDelay(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.g.2
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C13289a c13289aM61288lt = C13290g.this.f56633sz.m61288lt();
                    if (c13289aM61288lt != null) {
                        c13289aM61288lt.setAudioEnabled(z, z2);
                    }
                }
            }, 500L);
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m61042E(String str) {
        int iM61166a = -1;
        try {
            if (C14969e.m68094FZ()) {
                iM61166a = C13301a.m61166a(getActivity());
            }
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
        C13302b.m61170a(this.mContext, this.mAdTemplate, str, iM61166a, this.mReportExtData);
    }

    /* JADX INFO: renamed from: hj */
    public final void m61098hj() {
        long j = this.f56647tn;
        int i = j != 0 ? (int) (j / 1000) : 0;
        AdTemplate adTemplate = this.mAdTemplate;
        C14552c.m67193o(adTemplate, C15132a.m68825ai(C15136e.m69168eO(adTemplate)), i);
    }

    /* JADX INFO: renamed from: c */
    private static DialogFragmentC13306b m61026c(C13290g c13290g) {
        DialogFragmentC14162e.b bVar = new DialogFragmentC14162e.b();
        bVar.m65223a(c13290g.mAdResultData);
        bVar.m65224bP(C15133b.m69118eq(c13290g.mAdTemplate));
        bVar.m65225bo(false);
        bVar.m65226bp(true);
        return DialogFragmentC13306b.m61186a(c13290g, bVar);
    }

    /* JADX INFO: renamed from: d */
    private static DialogFragmentC13306b m61028d(C13290g c13290g) {
        if (C15132a.m68943cq(C15136e.m69168eO(c13290g.mAdTemplate)) == 4 || C15132a.m68943cq(C15136e.m69168eO(c13290g.mAdTemplate)) == 3) {
            return m61026c(c13290g);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m61019a(Activity activity, C13290g c13290g) {
        C14994c.m68247d("RewardCallerContext", "showExtraDialog");
        DialogFragmentC13306b.m61185a(c13290g, activity, c13290g.f56633sz.getPlayDuration(), new DialogInterface.OnDismissListener() { // from class: com.kwad.components.ad.reward.g.3
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                C13290g.this.m61078d(dialogInterface);
                C14962b.m68046LW();
                Activity currentActivity = C14962b.getCurrentActivity();
                if (currentActivity == null || !currentActivity.equals(C13290g.this.getActivity())) {
                    return;
                }
                C13290g.this.f56633sz.resume();
            }
        }, new DialogFragmentC13294h.b() { // from class: com.kwad.components.ad.reward.g.4
            @Override // com.kwad.components.p890ad.reward.DialogFragmentC13294h.b, com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c
            /* JADX INFO: renamed from: hm */
            public final void mo61105hm() {
                C13290g.this.f56633sz.pause();
            }
        });
    }
}
