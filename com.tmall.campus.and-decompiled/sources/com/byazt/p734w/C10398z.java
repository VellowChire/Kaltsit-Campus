package com.byazt.p734w;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ali.user.mobile.eventbus.EventBusEnum;
import com.byazt.p356et.C7699i;
import com.byazt.p356et.C7703w;
import com.byazt.p384gb.C7955i;
import com.byazt.p384gb.InterfaceC7959w;
import com.byazt.p425hx.C8187vf;
import com.byazt.p428i.C8205t;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p513m.C8880a;
import com.byazt.p513m.C8882g;
import com.byazt.p532mx.C9018t;
import com.byazt.p645s.C9877dt;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p782y.C10873vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: com.byazt.w.z */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 80, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C10398z implements C8205t.vf, InterfaceC10396w {

    /* JADX INFO: renamed from: a */
    public final C10387h f47227a;

    /* JADX INFO: renamed from: c */
    public final C7699i f47228c;

    /* JADX INFO: renamed from: cz */
    public BaseException f47230cz;

    /* JADX INFO: renamed from: dt */
    public final InterfaceC7959w f47231dt;

    /* JADX INFO: renamed from: e */
    public long f47232e;

    /* JADX INFO: renamed from: fo */
    public C9877dt f47233fo;

    /* JADX INFO: renamed from: i */
    public final C10392mj f47237i;

    /* JADX INFO: renamed from: jq */
    public volatile boolean f47238jq;

    /* JADX INFO: renamed from: ju */
    public long f47239ju;

    /* JADX INFO: renamed from: ot */
    public final C7955i f47244ot;

    /* JADX INFO: renamed from: p */
    public long f47245p;

    /* JADX INFO: renamed from: pw */
    public long f47246pw;

    /* JADX INFO: renamed from: qa */
    public int f47247qa;

    /* JADX INFO: renamed from: t */
    public final C10382a f47248t;

    /* JADX INFO: renamed from: td */
    public int f47249td;

    /* JADX INFO: renamed from: vf */
    public final DownloadInfo f47251vf;

    /* JADX INFO: renamed from: ww */
    public float f47253ww;

    /* JADX INFO: renamed from: yz */
    public final boolean f47255yz;

    /* JADX INFO: renamed from: z */
    public C9877dt f47256z;

    /* JADX INFO: renamed from: w */
    public volatile boolean f47252w = false;

    /* JADX INFO: renamed from: mj */
    public volatile boolean f47243mj = false;

    /* JADX INFO: renamed from: y */
    public final List<RunnableC10389ju> f47254y = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final List<C10383cz> f47234g = new ArrayList();

    /* JADX INFO: renamed from: l */
    public volatile boolean f47240l = true;

    /* JADX INFO: renamed from: h */
    public final LinkedList<C10386g> f47236h = new LinkedList<>();

    /* JADX INFO: renamed from: lg */
    public final List<C10386g> f47241lg = new ArrayList();

    /* JADX INFO: renamed from: tn */
    public final Object f47250tn = new Object();

    /* JADX INFO: renamed from: cp */
    public volatile boolean f47229cp = false;

    /* JADX INFO: renamed from: mg */
    public final C7955i.a f47242mg = new C7955i.a() { // from class: com.byazt.w.z.1

        /* JADX INFO: renamed from: a */
        public int f47257a;

        @Override // com.byazt.p384gb.C7955i.a
        /* JADX INFO: renamed from: vf */
        public long mo35422vf() {
            if (C10398z.this.f47252w || C10398z.this.f47243mj) {
                return -1L;
            }
            synchronized (C10398z.this) {
                try {
                    if (C10398z.this.f47233fo == null && C10398z.this.f47256z == null) {
                        long j = C10398z.this.f47245p;
                        if (j <= 0) {
                            return -1L;
                        }
                        this.f47257a++;
                        RunnableC10389ju runnableC10389juM50781vf = C10398z.this.m50781vf(false, System.currentTimeMillis(), j);
                        if (runnableC10389juM50781vf == null) {
                            return j;
                        }
                        C8826qa.m41136vf("SegmentDispatcher", "connectWatcher: switchUrl and reconnect");
                        C10398z.this.m50774t(runnableC10389juM50781vf);
                        runnableC10389juM50781vf.m50712w();
                        return ((long) ((this.f47257a / C10398z.this.f47234g.size()) + 1)) * j;
                    }
                    return -1L;
                } finally {
                }
            }
        }
    };

    /* JADX INFO: renamed from: gn */
    public final C7955i.a f47235gn = new C7955i.a() { // from class: com.byazt.w.z.2
        @Override // com.byazt.p384gb.C7955i.a
        /* JADX INFO: renamed from: vf */
        public long mo35422vf() {
            return C10398z.this.m50762jq();
        }
    };

    public C10398z(@NonNull DownloadInfo downloadInfo, @NonNull C10387h c10387h, InterfaceC7959w interfaceC7959w) {
        this.f47251vf = downloadInfo;
        this.f47227a = c10387h;
        C10382a c10382a = new C10382a(c10387h.m50671dt(), c10387h.m50675i());
        this.f47248t = c10382a;
        this.f47231dt = interfaceC7959w;
        this.f47237i = new C10392mj(downloadInfo, interfaceC7959w, c10382a);
        this.f47244ot = new C7955i();
        this.f47228c = new C7699i();
        this.f47255yz = C8187vf.m37102vf(downloadInfo.getId()).m37110a("debug") == 1;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m50796vf(List<C10386g> list) throws BaseException, InterruptedException {
        try {
            m50791w();
            m50748a(list);
            m50760i();
            m50767mj();
            m50757g();
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                m50772t();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                this.f47251vf.increaseAllConnectTime(jCurrentTimeMillis2);
                this.f47251vf.setFirstSpeedTime(jCurrentTimeMillis2);
                if (!this.f47243mj && !this.f47252w) {
                    this.f47231dt.mo35492vf(this.f47239ju);
                    m50792y();
                    m50754dt();
                    return true;
                }
                if (!this.f47243mj && !this.f47252w) {
                    C8763vf.m40739t("SegmentDispatcher", "finally pause");
                    m50794a();
                }
                this.f47244ot.m35420a();
                return true;
            } catch (Throwable th) {
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                this.f47251vf.increaseAllConnectTime(jCurrentTimeMillis3);
                this.f47251vf.setFirstSpeedTime(jCurrentTimeMillis3);
                throw th;
            }
        } finally {
            if (!this.f47243mj && !this.f47252w) {
                C8763vf.m40739t("SegmentDispatcher", "finally pause");
                m50794a();
            }
            this.f47244ot.m35420a();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m50748a(List<C10386g> list) {
        long totalBytes = this.f47251vf.getTotalBytes();
        this.f47239ju = totalBytes;
        if (totalBytes <= 0) {
            this.f47239ju = this.f47251vf.getExpectFileLength();
            C8763vf.m40739t("SegmentDispatcher", "initSegments: getExpectFileLength = " + this.f47239ju);
        }
        synchronized (this) {
            try {
                this.f47236h.clear();
                if (list == null || list.isEmpty()) {
                    m50785vf((List<C10386g>) this.f47236h, new C10386g(0L, -1L), false);
                } else {
                    Iterator<C10386g> it = list.iterator();
                    while (it.hasNext()) {
                        m50785vf((List<C10386g>) this.f47236h, new C10386g(it.next()), false);
                    }
                    m50755dt(this.f47236h);
                    m50773t(this.f47236h);
                }
                C8763vf.m40739t("SegmentDispatcher", "initSegments: totalLength = " + this.f47239ju);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private void m50772t() throws BaseException, InterruptedException {
        BaseException baseException;
        synchronized (this.f47250tn) {
            try {
                if (this.f47233fo == null && this.f47256z == null) {
                    this.f47250tn.wait();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f47233fo == null && this.f47256z == null && (baseException = this.f47230cz) != null) {
            throw baseException;
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m50754dt() throws BaseException {
        try {
            this.f47237i.m50732vf((InterfaceC10384dt) this.f47248t);
        } catch (C10393qa unused) {
        } catch (BaseException e) {
            C8763vf.m40737i("SegmentDispatcher", "dispatchSegments: loopAndWrite e = ".concat(String.valueOf(e)));
            m50782vf(e);
            throw e;
        }
        if (this.f47243mj || this.f47252w) {
            return;
        }
        try {
            synchronized (this) {
                while (!this.f47236h.isEmpty()) {
                    try {
                        C10386g c10386gPoll = this.f47236h.poll();
                        if (c10386gPoll != null) {
                            m50785vf(this.f47241lg, c10386gPoll, true);
                        }
                    } finally {
                    }
                }
                m50773t(this.f47241lg);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        if (this.f47229cp && this.f47230cz != null) {
            C8763vf.m40737i("SegmentDispatcher", "dispatchSegments: loopAndWrite  failedException = " + this.f47230cz);
            throw this.f47230cz;
        }
        if (this.f47251vf.getCurBytes() != this.f47251vf.getTotalBytes()) {
            C10873vf.m53041vf(this.f47251vf, this.f47241lg);
        }
        C8763vf.m40739t("SegmentDispatcher", "dispatchSegments::download finished");
    }

    /* JADX INFO: renamed from: t */
    private void m50773t(List<C10386g> list) {
        long jM50720a = C10391lg.m50720a(list);
        C8763vf.m40739t("SegmentDispatcher", "checkDownloadBytes: getCurBytes = " + this.f47251vf.getCurBytes() + ", totalBytes = " + this.f47251vf.getTotalBytes() + ", downloadedBytes = " + jM50720a);
        if (jM50720a > this.f47251vf.getTotalBytes() && this.f47251vf.getTotalBytes() > 0) {
            jM50720a = this.f47251vf.getTotalBytes();
        }
        if (this.f47251vf.getCurBytes() == this.f47251vf.getTotalBytes() || this.f47251vf.getCurBytes() == jM50720a) {
            return;
        }
        this.f47251vf.setCurBytes(jM50720a);
    }

    /* JADX INFO: renamed from: i */
    private void m50760i() {
        int iM50681vf;
        if (this.f47239ju <= 0 || this.f47240l) {
            iM50681vf = 1;
        } else {
            iM50681vf = this.f47227a.m50681vf();
            int iM50684y = (int) (this.f47239ju / this.f47227a.m50684y());
            if (iM50681vf > iM50684y) {
                iM50681vf = iM50684y;
            }
        }
        C8763vf.m40739t("SegmentDispatcher", "dispatchReadThread: totalLength = " + this.f47239ju + ", threadCount = " + iM50681vf);
        int i = iM50681vf > 0 ? iM50681vf : 1;
        synchronized (this) {
            while (this.f47254y.size() < i) {
                try {
                    if (!this.f47243mj && !this.f47252w) {
                        m50784vf(m50756fo());
                        if (this.f47227a.m50683w()) {
                        }
                    }
                    return;
                } finally {
                }
            }
        }
    }

    /* JADX INFO: renamed from: w */
    private void m50791w() {
        this.f47234g.add(new C10383cz(this.f47251vf.getUrl(), true));
        List<String> backUpUrls = this.f47251vf.getBackUpUrls();
        if (backUpUrls != null) {
            for (String str : backUpUrls) {
                if (!TextUtils.isEmpty(str)) {
                    this.f47234g.add(new C10383cz(str, false));
                }
            }
        }
        this.f47227a.m50682vf(this.f47234g.size());
    }

    /* JADX INFO: renamed from: mj */
    private void m50767mj() {
        C10387h c10387h = this.f47227a;
        this.f47245p = c10387h.m50672fo();
        this.f47232e = c10387h.m50685z();
        this.f47253ww = c10387h.m50678lg();
        int i = this.f47249td;
        if (i > 0) {
            this.f47244ot.m35421vf(this.f47242mg, i);
        }
    }

    /* JADX INFO: renamed from: y */
    private void m50792y() {
        if (this.f47232e > 0) {
            this.f47246pw = System.currentTimeMillis();
            this.f47244ot.m35421vf(this.f47235gn, 0L);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m50757g() {
        List<String> backUpUrls;
        int iM50677l = this.f47227a.m50677l();
        if (iM50677l <= 0) {
            this.f47240l = false;
            m50760i();
            return;
        }
        C8205t c8205tM37245vf = C8205t.m37245vf();
        c8205tM37245vf.m37248vf(this.f47251vf.getUrl(), this, 2000L);
        if (iM50677l <= 2 || (backUpUrls = this.f47251vf.getBackUpUrls()) == null) {
            return;
        }
        for (String str : backUpUrls) {
            if (!TextUtils.isEmpty(str)) {
                c8205tM37245vf.m37248vf(str, this, 2000L);
            }
        }
    }

    @Override // com.byazt.p428i.C8205t.vf
    /* JADX INFO: renamed from: vf */
    public void mo37250vf(String str, List<InetAddress> list) {
        List<C10383cz> listM50771t;
        if (this.f47243mj || this.f47252w) {
            return;
        }
        try {
            listM50771t = m50771t(str, list);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            listM50771t = null;
        }
        synchronized (this) {
            if (listM50771t != null) {
                try {
                    m50747a(str, listM50771t);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f47240l = false;
            this.f47227a.m50682vf(this.f47234g.size());
            C8826qa.m41136vf("SegmentDispatcher", "onDnsResolved: dispatchReadThread");
            m50760i();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m50747a(String str, List<C10383cz> list) {
        int iM50776vf;
        if (this.f47255yz) {
            Iterator<C10383cz> it = list.iterator();
            while (it.hasNext()) {
                C8826qa.m41136vf("SegmentDispatcher", "addIpListLocked: urlRecord = ".concat(String.valueOf(it.next())));
            }
        }
        int iM50677l = this.f47227a.m50677l();
        if ((iM50677l == 1 || iM50677l == 3) && (iM50776vf = m50776vf(str)) >= 0 && iM50776vf < this.f47234g.size()) {
            this.f47234g.addAll(iM50776vf + 1, list);
        } else {
            this.f47234g.addAll(list);
        }
    }

    /* JADX INFO: renamed from: vf */
    private int m50776vf(String str) {
        int size = this.f47234g.size();
        for (int i = 0; i < size; i++) {
            if (TextUtils.equals(this.f47234g.get(i).f47147vf, str)) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: t */
    private List<C10383cz> m50771t(String str, List<InetAddress> list) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i = 0;
            for (InetAddress inetAddress : list) {
                if (inetAddress != null) {
                    String hostAddress = inetAddress.getHostAddress();
                    if (!TextUtils.isEmpty(hostAddress)) {
                        if (this.f47255yz) {
                            C8826qa.m41136vf("SegmentDispatcher", "onDnsResolved: ip = ".concat(String.valueOf(hostAddress)));
                        }
                        C10383cz c10383cz = new C10383cz(str, hostAddress);
                        LinkedList linkedList = (LinkedList) linkedHashMap.get(c10383cz.f47146t);
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            linkedHashMap.put(c10383cz.f47146t, linkedList);
                        }
                        linkedList.add(c10383cz);
                        i++;
                    }
                }
            }
            if (i > 0) {
                ArrayList arrayList = new ArrayList();
                do {
                    Iterator it = linkedHashMap.entrySet().iterator();
                    z = false;
                    while (it.hasNext()) {
                        LinkedList linkedList2 = (LinkedList) ((Map.Entry) it.next()).getValue();
                        if (linkedList2 != null && !linkedList2.isEmpty()) {
                            arrayList.add((C10383cz) linkedList2.pollFirst());
                            i--;
                            z = true;
                        }
                    }
                    if (i <= 0) {
                        break;
                    }
                } while (z);
                return arrayList;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: fo */
    private C10383cz m50756fo() {
        C10383cz c10383cz;
        synchronized (this) {
            try {
                int size = this.f47247qa % this.f47234g.size();
                if (this.f47227a.m50670a()) {
                    this.f47247qa++;
                }
                c10383cz = this.f47234g.get(size);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c10383cz;
    }

    /* JADX INFO: renamed from: vf */
    private void m50785vf(List<C10386g> list, C10386g c10386g, boolean z) {
        long jM50658t = c10386g.m50658t();
        int size = list.size();
        int i = 0;
        while (i < size && jM50658t >= list.get(i).m50658t()) {
            i++;
        }
        list.add(i, c10386g);
        if (z) {
            c10386g.m50661vf(size);
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m50755dt(List<C10386g> list) {
        C10386g c10386g = list.get(0);
        long jM50658t = c10386g.m50658t();
        if (jM50658t > 0) {
            C10386g c10386g2 = new C10386g(0L, jM50658t - 1);
            C8826qa.m41121a("SegmentDispatcher", "fixSegmentsLocked: first = " + c10386g + ", add new first = " + c10386g2);
            m50785vf(list, c10386g2, true);
        }
        Iterator<C10386g> it = list.iterator();
        if (it.hasNext()) {
            C10386g next = it.next();
            while (it.hasNext()) {
                C10386g next2 = it.next();
                if (next.m50663w() < next2.m50658t() - 1) {
                    C8763vf.m40736dt("SegmentDispatcher", "fixSegment: segment = " + next + ", new end = " + (next2.m50658t() - 1));
                    next.m50659t(next2.m50658t() - 1);
                }
                next = next2;
            }
        }
        C10386g c10386g3 = list.get(list.size() - 1);
        long totalBytes = this.f47251vf.getTotalBytes();
        if (totalBytes <= 0 || (c10386g3.m50663w() != -1 && c10386g3.m50663w() < totalBytes - 1)) {
            C8763vf.m40736dt("SegmentDispatcher", "fixSegment: last segment = " + c10386g3 + ", new end=-1");
            c10386g3.m50659t(-1L);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m50784vf(C10383cz c10383cz) {
        RunnableC10389ju runnableC10389ju = new RunnableC10389ju(this.f47251vf, this, this.f47248t, c10383cz, this.f47254y.size());
        this.f47254y.add(runnableC10389ju);
        runnableC10389ju.m50708vf(C9018t.m42221cz().submit(runnableC10389ju));
    }

    @Override // com.byazt.p734w.InterfaceC10396w
    /* JADX INFO: renamed from: vf */
    public void mo50739vf(RunnableC10389ju runnableC10389ju) {
        if (this.f47255yz) {
            C8763vf.m40739t("SegmentDispatcher", "onReaderRun, threadIndex = " + runnableC10389ju.f47189t);
        }
    }

    @Override // com.byazt.p734w.InterfaceC10396w
    /* JADX INFO: renamed from: vf */
    public C10386g mo50738vf(RunnableC10389ju runnableC10389ju, C10383cz c10383cz) {
        if (this.f47252w || this.f47243mj) {
            return null;
        }
        synchronized (this) {
            try {
                C10386g c10386gM50744a = m50744a(runnableC10389ju, c10383cz);
                if (c10386gM50744a != null) {
                    c10386gM50744a.m50664y();
                    if (c10386gM50744a.m50654fo() > 1) {
                        return new C10386g(c10386gM50744a);
                    }
                }
                return c10386gM50744a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.p734w.InterfaceC10396w
    /* JADX INFO: renamed from: vf */
    public void mo50742vf(RunnableC10389ju runnableC10389ju, C10386g c10386g) {
        synchronized (this) {
            c10386g.m50655g();
        }
    }

    /* JADX INFO: renamed from: a */
    private C10386g m50744a(RunnableC10389ju runnableC10389ju, C10383cz c10383cz) {
        while (!this.f47236h.isEmpty()) {
            C10386g c10386gPoll = this.f47236h.poll();
            if (c10386gPoll != null) {
                m50785vf(this.f47241lg, c10386gPoll, true);
                if (m50778vf(c10386gPoll) > 0 || this.f47239ju <= 0) {
                    return c10386gPoll;
                }
            }
        }
        m50763ju();
        C10386g c10386gM50770t = m50770t(runnableC10389ju, c10383cz);
        if (c10386gM50770t != null && m50778vf(c10386gM50770t) > 0) {
            m50785vf(this.f47241lg, c10386gM50770t, true);
            return c10386gM50770t;
        }
        C10386g c10386gM50768qa = m50768qa();
        if (c10386gM50768qa != null) {
            return c10386gM50768qa;
        }
        return null;
    }

    @Override // com.byazt.p734w.InterfaceC10396w
    /* JADX INFO: renamed from: vf */
    public void mo50743vf(RunnableC10389ju runnableC10389ju, C10386g c10386g, C10383cz c10383cz, C9877dt c9877dt) throws BaseException, C8882g {
        synchronized (this) {
            try {
                if (this.f47252w || this.f47243mj) {
                    throw new C10393qa("connected");
                }
                m50746a(runnableC10389ju, c10386g, c10383cz, c9877dt);
                runnableC10389ju.m50700a(false);
                if (this.f47239ju <= 0) {
                    long totalBytes = this.f47251vf.getTotalBytes();
                    this.f47239ju = totalBytes;
                    if (totalBytes <= 0) {
                        this.f47239ju = c9877dt.m47620fo();
                    }
                    m50760i();
                } else if (this.f47227a.m50683w()) {
                    m50760i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.p734w.InterfaceC10396w
    /* JADX INFO: renamed from: a */
    public void mo50735a(RunnableC10389ju runnableC10389ju, C10386g c10386g) throws BaseException {
        synchronized (this) {
            m50761i(runnableC10389ju, c10386g);
        }
    }

    @Override // com.byazt.p734w.InterfaceC10396w
    /* JADX INFO: renamed from: t */
    public void mo50737t(RunnableC10389ju runnableC10389ju, C10386g c10386g) {
        synchronized (this) {
            try {
                if (c10386g.f47156vf == runnableC10389ju) {
                    C8763vf.m40739t("SegmentDispatcher", "unApplySegment ".concat(String.valueOf(c10386g)));
                    c10386g.m50653dt(runnableC10389ju.m50701dt());
                    c10386g.f47156vf = null;
                    runnableC10389ju.m50707vf();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.p734w.InterfaceC10396w
    /* JADX INFO: renamed from: dt */
    public InterfaceC10388i mo50736dt(RunnableC10389ju runnableC10389ju, C10386g c10386g) throws BaseException {
        InterfaceC10388i interfaceC10388iM50719vf;
        synchronized (this) {
            C10390l c10390l = new C10390l(this.f47251vf, this.f47248t, c10386g);
            this.f47237i.m50733vf(c10390l);
            interfaceC10388iM50719vf = c10390l.m50719vf();
        }
        return interfaceC10388iM50719vf;
    }

    @Override // com.byazt.p734w.InterfaceC10396w
    /* JADX INFO: renamed from: vf */
    public void mo50741vf(RunnableC10389ju runnableC10389ju, C10383cz c10383cz, C10386g c10386g, BaseException baseException, int i, int i2) {
        boolean zM33476a = C7703w.m33476a(baseException);
        int errorCode = baseException.getErrorCode();
        if (errorCode == 1047 || errorCode == 1074 || errorCode == 1055 || zM33476a || i >= i2) {
            m50774t(runnableC10389ju);
        }
    }

    @Override // com.byazt.p734w.InterfaceC10396w
    /* JADX INFO: renamed from: vf */
    public void mo50740vf(RunnableC10389ju runnableC10389ju, C10383cz c10383cz, C10386g c10386g, BaseException baseException) {
        synchronized (this) {
            try {
                C8763vf.m40737i("SegmentDispatcher", "onSegmentFailed: segment = " + c10386g + ", e = " + baseException);
                runnableC10389ju.m50700a(true);
                if (runnableC10389ju.f47189t == 0) {
                    this.f47230cz = baseException;
                }
                if (m50764l()) {
                    if (this.f47230cz == null) {
                        this.f47230cz = baseException;
                    }
                    this.f47229cp = true;
                    m50782vf(this.f47230cz);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.p734w.InterfaceC10396w
    /* JADX INFO: renamed from: a */
    public void mo50734a(RunnableC10389ju runnableC10389ju) {
        C8763vf.m40739t("SegmentDispatcher", "onReaderExit: threadIndex = " + runnableC10389ju.f47189t);
        synchronized (this) {
            try {
                runnableC10389ju.m50705t(true);
                this.f47254y.remove(runnableC10389ju);
                m50763ju();
                if (!this.f47254y.isEmpty()) {
                    if (m50758h()) {
                        C8826qa.m41136vf("SegmentDispatcher", "onReaderExit: allContentDownloaded");
                        Iterator<RunnableC10389ju> it = this.f47254y.iterator();
                        while (it.hasNext()) {
                            it.next().m50702i();
                        }
                        m50793z();
                    }
                } else {
                    m50793z();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m50782vf(BaseException baseException) {
        C8763vf.m40737i("SegmentDispatcher", "onError, e = ".concat(String.valueOf(baseException)));
        this.f47230cz = baseException;
        this.f47248t.m50636t();
        synchronized (this) {
            try {
                Iterator<RunnableC10389ju> it = this.f47254y.iterator();
                while (it.hasNext()) {
                    it.next().m50702i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: z */
    private void m50793z() {
        C8763vf.m40739t("SegmentDispatcher", "onComplete");
        this.f47248t.m50636t();
        synchronized (this.f47250tn) {
            this.f47250tn.notify();
        }
    }

    /* JADX INFO: renamed from: l */
    private boolean m50764l() {
        Iterator<RunnableC10389ju> it = this.f47254y.iterator();
        while (it.hasNext()) {
            if (!it.next().m50703mj()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public boolean m50774t(RunnableC10389ju runnableC10389ju) {
        synchronized (this) {
            try {
                C10383cz c10383czM50753dt = m50753dt(runnableC10389ju);
                if (c10383czM50753dt == null) {
                    return false;
                }
                return runnableC10389ju.m50711vf(c10383czM50753dt);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    private C10383cz m50753dt(RunnableC10389ju runnableC10389ju) {
        C10383cz next;
        Iterator<C10383cz> it = this.f47234g.iterator();
        C10383cz c10383cz = null;
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next != runnableC10389ju.f47161a && !next.m50643dt()) {
                if (c10383cz == null) {
                    c10383cz = next;
                }
                if (next.m50645vf() <= 0) {
                    break;
                }
            }
        }
        if (this.f47227a.m50670a()) {
            if (next != null) {
                return next;
            }
            if (this.f47227a.m50680t()) {
                return null;
            }
        }
        return c10383cz;
    }

    /* JADX INFO: renamed from: a */
    private void m50746a(RunnableC10389ju runnableC10389ju, C10386g c10386g, C10383cz c10383cz, C9877dt c9877dt) throws BaseException, C8882g {
        RunnableC10389ju runnableC10389ju2 = c10386g.f47156vf;
        if (runnableC10389ju2 != null && runnableC10389ju2 != runnableC10389ju) {
            throw new C10385fo(1, "segment already has an owner");
        }
        if (runnableC10389ju.m50713y() != c10386g.m50656i()) {
            throw new C10385fo(5, "applySegment");
        }
        if (!c9877dt.m47618a()) {
            if (c10386g.m50656i() > 0) {
                throw new C8880a(1004, c9877dt.f44469t, "1: response code error : " + c9877dt.f44469t + " segment=" + c10386g);
            }
            C8763vf.m40737i("SegmentDispatcher", "parseHttpResponse: segment.getCurrentOffsetRead = " + c10386g.m50656i());
            if (!c9877dt.m47625vf()) {
                throw new C8880a(1004, c9877dt.f44469t, "2: response code error : " + c9877dt.f44469t + " segment=" + c10386g);
            }
        }
        if (c10383cz.f47141dt) {
            if (this.f47233fo == null) {
                this.f47233fo = c9877dt;
                synchronized (this.f47250tn) {
                    this.f47250tn.notify();
                }
                InterfaceC7959w interfaceC7959w = this.f47231dt;
                if (interfaceC7959w != null) {
                    interfaceC7959w.mo35496vf(c10383cz.f47147vf, c9877dt.f44466a, c10386g.m50656i());
                }
                long jM47620fo = c9877dt.m47620fo();
                if (jM47620fo > 0) {
                    for (C10386g c10386g2 : this.f47241lg) {
                        if (c10386g2.m50663w() <= 0 || c10386g2.m50663w() > jM47620fo - 1) {
                            c10386g2.m50659t(jM47620fo - 1);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        m50783vf(c9877dt);
        if (this.f47256z == null) {
            this.f47256z = c9877dt;
            if (this.f47251vf.getTotalBytes() <= 0) {
                long jM47620fo2 = c9877dt.m47620fo();
                C8763vf.m40739t("SegmentDispatcher", "checkSegmentHttpResponse:len=" + jM47620fo2 + ",url=" + c10383cz.f47147vf);
                this.f47251vf.setTotalBytes(jM47620fo2);
            }
            synchronized (this.f47250tn) {
                this.f47250tn.notify();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0097, code lost:
    
        if ((r10.m50656i() - r24.m50656i()) < (r13 / 2)) goto L31;
     */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m50761i(RunnableC10389ju runnableC10389ju, C10386g c10386g) throws C10385fo {
        C10386g c10386g2;
        long j;
        long jM50663w;
        C8763vf.m40739t("SegmentDispatcher", "applySegment: start ".concat(String.valueOf(c10386g)));
        if (c10386g.f47156vf == runnableC10389ju) {
            C8763vf.m40739t("SegmentDispatcher", "applySegment: " + runnableC10389ju + " is already the owner of " + c10386g);
            return;
        }
        if (c10386g.f47156vf != null) {
            C8763vf.m40737i("SegmentDispatcher", "applySegment: " + c10386g + " is already has an owner:" + c10386g.f47156vf);
            throw new C10385fo(1, "segment already has an owner");
        }
        if (runnableC10389ju.m50713y() != c10386g.m50656i()) {
            throw new C10385fo(5, "applySegment");
        }
        long jM50658t = c10386g.m50658t();
        int iM50775vf = m50775vf(jM50658t);
        if (iM50775vf == -1 || (c10386g2 = this.f47241lg.get(iM50775vf)) == null) {
            C8763vf.m40737i("SegmentDispatcher", "applySegment: " + c10386g + " not exist! segmentIndex = " + iM50775vf);
            throw new C10385fo(2, "segment not exist");
        }
        if (c10386g2 != c10386g) {
            if (c10386g2.m50658t() == c10386g.m50658t()) {
                long jM50778vf = m50778vf(c10386g2);
                if (jM50778vf > 0) {
                    RunnableC10389ju runnableC10389ju2 = c10386g2.f47156vf;
                    if (runnableC10389ju2 != null) {
                        if (jM50778vf < 524288) {
                            j = jM50658t;
                            if (runnableC10389ju.f47193w - runnableC10389ju2.f47193w > 1000) {
                            }
                        }
                        C8826qa.m41136vf("SegmentDispatcher", "applySegmentLocked: has same segment, but owner is normal, abort. segmentInList = ".concat(String.valueOf(c10386g2)));
                    } else {
                        j = jM50658t;
                    }
                    if (runnableC10389ju2 != null) {
                        C8826qa.m41136vf("SegmentDispatcher", "applySegmentLocked: has same segment,and owner too slow, segmentInList = ".concat(String.valueOf(c10386g2)));
                        runnableC10389ju2.m50709vf(true);
                    } else {
                        C8826qa.m41136vf("SegmentDispatcher", "applySegmentLocked: has same segment and no owner, segmentInList = ".concat(String.valueOf(c10386g2)));
                    }
                    c10386g.m50659t(c10386g2.m50663w());
                    c10386g.m50650a(c10386g2.m50654fo());
                    this.f47241lg.set(iM50775vf, c10386g);
                }
            }
            C8763vf.m40737i("SegmentDispatcher", "applySegment: " + c10386g + " not exist! but has another same segment, segmentInList = " + c10386g2);
            throw new C10385fo(2, "segment not exist, but has another same segment");
        }
        j = jM50658t;
        long jM50660vf = c10386g.m50660vf();
        int i = iM50775vf - 1;
        while (true) {
            if (i < 0) {
                break;
            }
            C10386g c10386g3 = this.f47241lg.get(i);
            long jM50663w2 = c10386g3.m50663w();
            if (jM50663w2 <= 0 || jM50663w2 >= j) {
                if (jM50660vf <= 0 && c10386g3.m50656i() > j) {
                    C8763vf.m40737i("SegmentDispatcher", "applySegment:prev's current has over this start, prev = " + c10386g3 + ", segment = " + c10386g);
                    this.f47241lg.remove(c10386g);
                    throw new C10385fo(3, "prev overstep");
                }
                if (c10386g3.f47156vf == null) {
                    c10386g3.m50659t(j - 1);
                    C8763vf.m40739t("SegmentDispatcher", "applySegment: prev set end, prev = ".concat(String.valueOf(c10386g3)));
                    if (c10386g3.m50660vf() > 0) {
                        break;
                    }
                } else {
                    long j2 = j - 1;
                    if (c10386g3.f47156vf.m50710vf(j2)) {
                        c10386g3.m50659t(j2);
                        C8763vf.m40739t("SegmentDispatcher", "applySegment: adjustSegmentEndOffset succeed, prev = ".concat(String.valueOf(c10386g3)));
                    } else {
                        C8763vf.m40737i("SegmentDispatcher", "applySegment: adjustSegmentEndOffset filed, prev = ".concat(String.valueOf(c10386g3)));
                        throw new C10385fo(4, "prev end adjust fail");
                    }
                }
            }
            i--;
        }
        int size = this.f47241lg.size();
        for (int i2 = iM50775vf + 1; i2 < size; i2++) {
            C10386g c10386g4 = this.f47241lg.get(i2);
            if (c10386g4.m50660vf() > 0 || c10386g4.f47156vf != null) {
                long jM50663w3 = c10386g.m50663w();
                long jM50658t2 = c10386g4.m50658t();
                if (jM50663w3 <= 0 || jM50663w3 >= jM50658t2) {
                    long j3 = jM50658t2 - 1;
                    c10386g.m50659t(j3);
                    C8763vf.m40739t("SegmentDispatcher", "applySegment: segment set end:" + j3 + ", later = " + c10386g4);
                }
                jM50663w = c10386g.m50663w();
                if (jM50663w <= 0 && (j > jM50663w || c10386g.m50656i() > jM50663w)) {
                    throw new C10385fo(6, "applySegment: ".concat(String.valueOf(c10386g)));
                }
                c10386g.f47156vf = runnableC10389ju;
                C8763vf.m40739t("SegmentDispatcher", "applySegment: OK ".concat(String.valueOf(c10386g)));
            }
        }
        jM50663w = c10386g.m50663w();
        if (jM50663w <= 0) {
        }
        c10386g.f47156vf = runnableC10389ju;
        C8763vf.m40739t("SegmentDispatcher", "applySegment: OK ".concat(String.valueOf(c10386g)));
    }

    /* JADX INFO: renamed from: vf */
    private void m50783vf(C9877dt c9877dt) throws BaseException {
        C9877dt c9877dt2 = this.f47233fo;
        if (c9877dt2 == null && (c9877dt2 = this.f47256z) == null) {
            return;
        }
        long jM47620fo = c9877dt.m47620fo();
        long jM47620fo2 = c9877dt2.m47620fo();
        if (jM47620fo != jM47620fo2) {
            String str = "total len not equals,len=" + jM47620fo + ",sLen=" + jM47620fo2 + ",code=" + c9877dt.f44469t + ",sCode=" + c9877dt2.f44469t + ",range=" + c9877dt.m47622i() + ",sRange = " + c9877dt2.m47622i() + ",url = " + c9877dt.f44470vf + ",sUrl=" + c9877dt2.f44470vf;
            C8763vf.m40737i("SegmentDispatcher", str);
            if (jM47620fo > 0 && jM47620fo2 > 0) {
                throw new BaseException(1074, str);
            }
        }
        String strM47624t = c9877dt.m47624t();
        String strM47624t2 = c9877dt2.m47624t();
        if (TextUtils.equals(strM47624t, strM47624t2)) {
            return;
        }
        String str2 = "etag not equals with main url, etag = " + strM47624t + ", mainEtag = " + strM47624t2;
        C8763vf.m40737i("SegmentDispatcher", str2);
        if (!TextUtils.isEmpty(strM47624t) && !TextUtils.isEmpty(strM47624t2) && !strM47624t.equalsIgnoreCase(strM47624t2)) {
            throw new BaseException(1074, str2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m50795vf() {
        C8763vf.m40739t("SegmentDispatcher", EventBusEnum.ResultType.RESULT_CANCEL);
        this.f47252w = true;
        synchronized (this) {
            try {
                Iterator<RunnableC10389ju> it = this.f47254y.iterator();
                while (it.hasNext()) {
                    it.next().m50702i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f47237i.m50731vf();
        this.f47248t.m50636t();
    }

    /* JADX INFO: renamed from: a */
    public void m50794a() {
        C8763vf.m40739t("SegmentDispatcher", "pause1");
        this.f47243mj = true;
        synchronized (this) {
            try {
                Iterator<RunnableC10389ju> it = this.f47254y.iterator();
                while (it.hasNext()) {
                    it.next().m50702i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f47237i.m50730a();
        this.f47248t.m50636t();
    }

    /* JADX INFO: renamed from: vf */
    private int m50775vf(long j) {
        int size = this.f47241lg.size();
        for (int i = 0; i < size; i++) {
            C10386g c10386g = this.f47241lg.get(i);
            if (c10386g.m50658t() == j) {
                return i;
            }
            if (c10386g.m50658t() > j) {
                return -1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: ju */
    private void m50763ju() {
        int size;
        if (this.f47239ju > 0 && (size = this.f47241lg.size()) > 1) {
            ArrayList<C10386g> arrayList = null;
            int i = 0;
            for (int i2 = 1; i2 < size; i2++) {
                C10386g c10386g = this.f47241lg.get(i);
                C10386g c10386g2 = this.f47241lg.get(i2);
                if (c10386g.m50656i() > c10386g2.m50658t() && c10386g2.m50660vf() <= 0 && c10386g2.f47156vf == null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    arrayList.add(c10386g2);
                    if (this.f47255yz) {
                        C8826qa.m41121a("SegmentDispatcher", "clearCovered, covered = " + c10386g2 + ", prev = " + c10386g);
                    }
                } else if (c10386g2.m50656i() > c10386g.m50656i()) {
                    i++;
                }
            }
            if (arrayList != null) {
                for (C10386g c10386g3 : arrayList) {
                    this.f47241lg.remove(c10386g3);
                    for (RunnableC10389ju runnableC10389ju : this.f47254y) {
                        if (runnableC10389ju.f47192vf == c10386g3) {
                            if (this.f47255yz) {
                                C8826qa.m41121a("SegmentDispatcher", "clearCoveredSegmentLocked: reconnect, segment = " + c10386g3 + ", threadIndex = " + runnableC10389ju.f47189t);
                            }
                            runnableC10389ju.m50709vf(true);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private boolean m50758h() {
        long j = this.f47239ju;
        if (j <= 0) {
            this.f47238jq = false;
            return false;
        }
        synchronized (this) {
            try {
                long jM50721vf = C10391lg.m50721vf(this.f47241lg);
                C8763vf.m40739t("SegmentDispatcher", "isAllContentDownloaded: firstOffset = ".concat(String.valueOf(jM50721vf)));
                if (jM50721vf >= j) {
                    this.f47238jq = true;
                    return true;
                }
                this.f47238jq = false;
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private C10386g m50770t(RunnableC10389ju runnableC10389ju, C10383cz c10383cz) {
        String str;
        int size = this.f47241lg.size();
        long j = -1;
        int i = -1;
        for (int i2 = 0; i2 < size; i2++) {
            long jM50777vf = m50777vf(i2, size);
            if (jM50777vf > j) {
                i = i2;
                j = jM50777vf;
            }
        }
        long jM50679mj = this.f47227a.m50679mj();
        long jM50673g = this.f47227a.m50673g();
        if (i < 0 || j <= jM50679mj) {
            return null;
        }
        C10386g c10386g = this.f47241lg.get(i);
        int iM50674h = this.f47241lg.size() < this.f47254y.size() ? 2 : this.f47227a.m50674h();
        if (iM50674h == 1) {
            RunnableC10389ju runnableC10389ju2 = c10386g.f47156vf;
            if (runnableC10389ju2 != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j2 = jCurrentTimeMillis - 4000;
                long jM50706vf = runnableC10389ju2.m50706vf(j2, jCurrentTimeMillis);
                long jM50706vf2 = runnableC10389ju.m50706vf(j2, jCurrentTimeMillis);
                float f = (jM50706vf <= 0 || jM50706vf2 <= 0) ? -1.0f : jM50706vf2 / (jM50706vf + jM50706vf2);
                if (f == -1.0f) {
                    long jM50698a = runnableC10389ju2.m50698a();
                    long jM50698a2 = runnableC10389ju.m50698a();
                    if (jM50698a > 0 && jM50698a2 > 0) {
                        f = jM50698a2 / (jM50698a + jM50698a2);
                    }
                }
                if (f > 0.0f) {
                    float f2 = f * 0.9f;
                    long j3 = (long) (j * f2);
                    if (j3 < jM50679mj) {
                        j3 = jM50679mj;
                    }
                    if (jM50673g <= 0 || j3 <= jM50673g) {
                        jM50673g = j3;
                    }
                    long j4 = jM50679mj / 2;
                    long j5 = j - j4;
                    if (jM50673g > j5) {
                        jM50673g = j5;
                    } else if (jM50673g < j4) {
                        jM50673g = j4;
                    }
                    C10386g c10386g2 = new C10386g(c10386g.m50656i() + (j - jM50673g), c10386g.m50663w());
                    C8763vf.m40739t("SegmentDispatcher", "obtainSegment: parent = " + c10386g + ", child = " + c10386g2 + ", maxRemainBytes = " + j + ", childLength = " + jM50673g + ", ratio = " + f2 + ", threadIndex = " + runnableC10389ju.f47189t);
                    return c10386g2;
                }
            }
            str = "SegmentDispatcher";
        } else {
            if (iM50674h == 2) {
                long curBytes = this.f47239ju - this.f47251vf.getCurBytes();
                float fM50751dt = m50751dt(runnableC10389ju, c10383cz);
                long j6 = (long) (curBytes * fM50751dt);
                if (j6 < jM50679mj) {
                    j6 = jM50679mj;
                }
                if (jM50673g <= 0 || j6 <= jM50673g) {
                    jM50673g = j6;
                }
                long j7 = jM50679mj / 2;
                long j8 = j - j7;
                if (jM50673g > j8) {
                    jM50673g = j8;
                } else if (jM50673g < j7) {
                    jM50673g = j7;
                }
                C10386g c10386g3 = new C10386g(c10386g.m50656i() + (j - jM50673g), c10386g.m50663w());
                C8763vf.m40739t("SegmentDispatcher", "obtainSegment: parent = " + c10386g + ", child = " + c10386g3 + ", maxRemainBytes = " + j + ", childLength = " + jM50673g + ", ratio = " + fM50751dt + ", threadIndex = " + runnableC10389ju.f47189t);
                return c10386g3;
            }
            str = "SegmentDispatcher";
        }
        C10386g c10386g4 = new C10386g(c10386g.m50656i() + (j / 2), c10386g.m50663w());
        C8763vf.m40739t(str, "obtainSegment: parent = " + c10386g + ",child = " + c10386g4);
        return c10386g4;
    }

    /* JADX INFO: renamed from: dt */
    private float m50751dt(RunnableC10389ju runnableC10389ju, C10383cz c10383cz) {
        long jM50698a = runnableC10389ju.m50698a();
        int size = this.f47254y.size();
        if (size <= 1) {
            size = this.f47227a.m50681vf();
        }
        float f = 1.0f;
        if (jM50698a <= 0) {
            float fM50676ju = this.f47227a.m50676ju();
            if (fM50676ju <= 0.0f || fM50676ju >= 1.0f) {
                fM50676ju = 1.0f / size;
            }
            if (runnableC10389ju.f47189t == 0) {
                return fM50676ju;
            }
            if (size > 1) {
                f = 1.0f - fM50676ju;
                size--;
            }
        } else {
            long jM50765lg = m50765lg();
            if (jM50765lg > jM50698a) {
                return jM50698a / jM50765lg;
            }
        }
        return f / size;
    }

    /* JADX INFO: renamed from: lg */
    private long m50765lg() {
        Iterator<RunnableC10389ju> it = this.f47254y.iterator();
        long jM50698a = 0;
        while (it.hasNext()) {
            jM50698a += it.next().m50698a();
        }
        return jM50698a;
    }

    /* JADX INFO: renamed from: qa */
    private C10386g m50768qa() {
        int i = 0;
        while (true) {
            C10386g c10386gM50750cz = m50750cz();
            if (c10386gM50750cz == null) {
                return null;
            }
            RunnableC10389ju runnableC10389ju = c10386gM50750cz.f47156vf;
            if (runnableC10389ju == null) {
                return c10386gM50750cz;
            }
            if (c10386gM50750cz.m50654fo() >= 2) {
                return null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            m50745a(jCurrentTimeMillis);
            if (jCurrentTimeMillis - runnableC10389ju.f47193w > 2000 && m50787vf(runnableC10389ju, jCurrentTimeMillis - 2000, jCurrentTimeMillis, 500L, 1.0d)) {
                if (this.f47255yz) {
                    C8826qa.m41136vf("SegmentDispatcher", "obtainSegmentWhenNoNewSegment: isDownloadSpeedPoor segment = " + c10386gM50750cz + ", owner.threadIndex = " + runnableC10389ju.f47189t);
                }
                return c10386gM50750cz;
            }
            int i2 = i + 1;
            if (i > 2) {
                if (this.f47255yz) {
                    C8826qa.m41136vf("SegmentDispatcher", "obtainSegmentWhenNoNewSegment: waitCount > 2, return segment = ".concat(String.valueOf(c10386gM50750cz)));
                }
                return c10386gM50750cz;
            }
            try {
                synchronized (this) {
                    wait(500L);
                }
                i = i2;
            } catch (InterruptedException unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: cz */
    private C10386g m50750cz() {
        int iM50654fo;
        C10386g c10386g = null;
        int i = Integer.MAX_VALUE;
        for (C10386g c10386g2 : this.f47241lg) {
            if (m50778vf(c10386g2) > 0 && (iM50654fo = c10386g2.m50654fo()) < i) {
                c10386g = c10386g2;
                i = iM50654fo;
            }
        }
        return c10386g;
    }

    /* JADX INFO: renamed from: vf */
    private long m50777vf(int i, int i2) {
        C10386g c10386g = this.f47241lg.get(i);
        long jM50778vf = m50778vf(c10386g);
        int i3 = i + 1;
        C10386g c10386g2 = i3 < i2 ? this.f47241lg.get(i3) : null;
        if (c10386g2 == null) {
            return jM50778vf;
        }
        long jM50658t = c10386g2.m50658t() - c10386g.m50656i();
        return jM50778vf == -1 ? jM50658t : Math.min(jM50778vf, jM50658t);
    }

    /* JADX INFO: renamed from: vf */
    private long m50778vf(C10386g c10386g) {
        long jM50649a = c10386g.m50649a();
        if (jM50649a != -1) {
            return jM50649a;
        }
        long j = this.f47239ju;
        return j > 0 ? j - c10386g.m50656i() : jM50649a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public RunnableC10389ju m50781vf(boolean z, long j, long j2) {
        RunnableC10389ju runnableC10389ju = null;
        for (RunnableC10389ju runnableC10389ju2 : this.f47254y) {
            if (runnableC10389ju2.f47189t != 0 || z) {
                if (runnableC10389ju2.f47166dt > 0 && runnableC10389ju2.f47173i <= 0 && j - runnableC10389ju2.f47166dt > j2 && (runnableC10389ju == null || runnableC10389ju2.f47166dt < runnableC10389ju.f47166dt)) {
                    runnableC10389ju = runnableC10389ju2;
                }
            }
        }
        return runnableC10389ju;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: jq */
    public long m50762jq() {
        if (this.f47252w || this.f47243mj) {
            return -1L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this) {
            try {
                m50745a(jCurrentTimeMillis);
                long jM50685z = this.f47227a.m50685z();
                if (jM50685z > 0) {
                    long j = this.f47246pw;
                    if (j > 0 && jCurrentTimeMillis - j > jM50685z && m50786vf(jCurrentTimeMillis, jM50685z)) {
                        this.f47246pw = jCurrentTimeMillis;
                        this.f47249td++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return 2000L;
    }

    /* JADX INFO: renamed from: a */
    private void m50745a(long j) {
        this.f47228c.m33356vf(this.f47251vf.getCurBytes(), j);
        Iterator<RunnableC10389ju> it = this.f47254y.iterator();
        while (it.hasNext()) {
            it.next().m50699a(j);
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m50787vf(RunnableC10389ju runnableC10389ju, long j, long j2, long j3, double d) {
        if (runnableC10389ju.f47193w <= 0) {
            return false;
        }
        long jM33355a = this.f47228c.m33355a(j, j2);
        int size = this.f47254y.size();
        long j4 = size > 0 ? jM33355a / ((long) size) : jM33355a;
        long jM50706vf = runnableC10389ju.m50706vf(j, j2);
        if (jM50706vf >= j3 && jM50706vf >= j4 * d) {
            return false;
        }
        C8826qa.m41136vf("SegmentDispatcher", "isDownloadSpeedPoor: totalSpeed = " + jM33355a + ", threadAvgSpeed = " + j4 + ", poorSpeed = " + j3 + ", speed = " + jM50706vf + ",threadIndex = " + runnableC10389ju.f47189t);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m50786vf(long j, long j2) {
        long j3 = j - j2;
        long jM33355a = this.f47228c.m33355a(j3, j);
        int size = this.f47254y.size();
        if (size > 0) {
            jM33355a /= (long) size;
        }
        RunnableC10389ju runnableC10389juM50779vf = m50779vf(j3, j, (long) Math.max(10.0f, jM33355a * this.f47253ww), size / 2);
        if (runnableC10389juM50779vf != null) {
            m50774t(runnableC10389juM50779vf);
            C8763vf.m40736dt("SegmentDispatcher", "handlePoorReadThread: reconnect for poor speed, threadIndex = " + runnableC10389juM50779vf.f47189t);
            runnableC10389juM50779vf.m50712w();
            return true;
        }
        RunnableC10389ju runnableC10389juM50781vf = m50781vf(true, j, j2);
        if (runnableC10389juM50781vf == null) {
            return false;
        }
        m50774t(runnableC10389juM50781vf);
        C8763vf.m40736dt("SegmentDispatcher", "handlePoorReadThread: reconnect for connect timeout, threadIndex = " + runnableC10389juM50781vf.f47189t);
        runnableC10389juM50781vf.m50712w();
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private RunnableC10389ju m50779vf(long j, long j2, long j3, int i) {
        int i2;
        long j4 = LongCompanionObject.MAX_VALUE;
        int i3 = 0;
        RunnableC10389ju runnableC10389ju = null;
        for (RunnableC10389ju runnableC10389ju2 : this.f47254y) {
            if (runnableC10389ju2.f47193w > 0) {
                int i4 = i3 + 1;
                if (runnableC10389ju2.f47193w < j) {
                    i2 = i4;
                    long jM50706vf = runnableC10389ju2.m50706vf(j, j2);
                    if (this.f47255yz) {
                        C8826qa.m41136vf("SegmentDispatcher", "findPoorReadThread: speed = " + jM50706vf + ", threadIndex = " + runnableC10389ju2.f47189t);
                    }
                    if (jM50706vf >= 0 && jM50706vf < j4) {
                        j4 = jM50706vf;
                        runnableC10389ju = runnableC10389ju2;
                    }
                } else {
                    i2 = i4;
                }
                i3 = i2;
            }
        }
        if (runnableC10389ju == null || i3 < i || j4 >= j3) {
            return null;
        }
        C8763vf.m40739t("SegmentDispatcher", "findPoorReadThread: ----------- minSpeed = " + j4 + ", threadIndex = " + runnableC10389ju.f47189t);
        return runnableC10389ju;
    }
}
