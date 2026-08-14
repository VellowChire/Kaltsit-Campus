package com.kwad.sdk.p1155ip.direct;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.C15352i;
import com.kwad.sdk.core.NetworkMonitor;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.HttpDnsInfo;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.kwad.sdk.ip.direct.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15368a {
    private static int bgL = -1;
    private static volatile boolean bgM;
    private static C15370c bgU;
    private static HandlerThread bgV;
    private static Handler bgW;
    private static List<HttpDnsInfo.IpInfo> bgN = new CopyOnWriteArrayList();
    private static List<HttpDnsInfo.IpInfo> bgO = new CopyOnWriteArrayList();
    private static List<HttpDnsInfo.IpInfo> bgP = new CopyOnWriteArrayList();
    private static List<C15370c> bgQ = new CopyOnWriteArrayList();
    private static List<C15370c> bgR = new CopyOnWriteArrayList();
    private static PriorityBlockingQueue<C15370c> bgS = new PriorityBlockingQueue<>();
    private static AtomicInteger bgT = new AtomicInteger(0);
    private static volatile boolean bgX = false;
    private static float bgY = -1.0f;
    private static float bgZ = -1.0f;
    private static float bha = -1.0f;
    private static int bhb = 0;
    private static volatile boolean bhc = false;
    private static volatile boolean bhd = false;
    private static NetworkMonitor.InterfaceC14533a bhe = new NetworkMonitor.InterfaceC14533a() { // from class: com.kwad.sdk.ip.direct.a.1
        @Override // com.kwad.sdk.core.NetworkMonitor.InterfaceC14533a
        /* JADX INFO: renamed from: a */
        public final void mo63292a(NetworkMonitor.NetworkState networkState) {
            C14994c.m68247d("IpDirect_Helper", "*********onNetworkChange");
            if (C15368a.bhd) {
                C15368a.access$102(true);
                C14994c.m68247d("IpDirect_Helper", "*********onNetworkChange sHasNetChanged true");
            } else {
                C15368a.access$002(true);
            }
        }
    };
    private static Runnable bhf = new Runnable() { // from class: com.kwad.sdk.ip.direct.a.3
        @Override // java.lang.Runnable
        public final void run() {
            C15368a.m70061Rk();
        }
    };

    public static /* synthetic */ boolean access$002(boolean z) {
        bhd = true;
        return true;
    }

    public static /* synthetic */ boolean access$102(boolean z) {
        bhc = true;
        return true;
    }

    private static void init() {
        if (bgV != null) {
            return;
        }
        HandlerThread handlerThread = new HandlerThread("IpDirectHelper");
        bgV = handlerThread;
        handlerThread.start();
        bgW = new Handler(bgV.getLooper()) { // from class: com.kwad.sdk.ip.direct.a.2
            @Override // android.os.Handler
            public final void handleMessage(@NonNull Message message) {
                int i = message.what;
                if (i == 1) {
                    C15368a.m70061Rk();
                    C15368a.m70062Rl();
                } else {
                    if (i != 2) {
                        return;
                    }
                    C15368a.m70070Rt();
                }
            }
        };
        InterfaceC15528f interfaceC15528f = (InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class);
        if (interfaceC15528f != null) {
            NetworkMonitor.getInstance().m67022a(interfaceC15528f.getContext(), bhe);
        }
    }

    /* JADX INFO: renamed from: Rf */
    private static void m70056Rf() {
        Handler handler;
        if (bgX || (handler = bgW) == null) {
            return;
        }
        handler.obtainMessage(1).sendToTarget();
    }

    /* JADX INFO: renamed from: Rg */
    public static String m70057Rg() {
        C15370c c15370c = bgU;
        if (c15370c != null) {
            return c15370c.getIp();
        }
        return "";
    }

    /* JADX INFO: renamed from: Rh */
    public static float m70058Rh() {
        return bgY;
    }

    /* JADX INFO: renamed from: Ri */
    public static float m70059Ri() {
        return bgZ;
    }

    /* JADX INFO: renamed from: Rj */
    public static float m70060Rj() {
        return bha;
    }

    /* JADX INFO: renamed from: a */
    public static void m70073a(HttpDnsInfo httpDnsInfo) {
        if (httpDnsInfo == null) {
            return;
        }
        InterfaceC15530h interfaceC15530h = (InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class);
        if (interfaceC15530h == null) {
            C14994c.m68256w("IpDirect_Helper", "sdkConfigProvider == null");
            return;
        }
        boolean zMo70138FQ = interfaceC15530h.mo70138FQ();
        bgM = zMo70138FQ;
        C14994c.m68247d("IpDirect_Helper", "isEnable:" + zMo70138FQ);
        if (zMo70138FQ) {
            C14994c.m68247d("IpDirect_Helper", httpDnsInfo.toString());
            List<HttpDnsInfo.IpInfo> list = httpDnsInfo.recommendList;
            bgN = list;
            bgO = httpDnsInfo.backUpList;
            bgP = httpDnsInfo.otherList;
            if (list.isEmpty() && bgO.isEmpty() && bgP.isEmpty()) {
                C14994c.m68256w("IpDirect_Helper", "HttpDnsInfo is empty");
            } else {
                init();
                m70056Rf();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Rk */
    public static void m70061Rk() {
        m70066Rp();
        List<HttpDnsInfo.IpInfo> list = bgN;
        List<HttpDnsInfo.IpInfo> list2 = bgO;
        clear();
        if (bgX) {
            C14994c.m68247d("IpDirect_Helper", "is picking return");
            return;
        }
        C14994c.m68247d("IpDirect_Helper", "start pick");
        bgX = true;
        m70054P(list);
        m70055Q(list2);
        if (bgQ.isEmpty() && bgR.isEmpty()) {
            InterfaceC15530h interfaceC15530h = (InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class);
            if (interfaceC15530h == null) {
                bgX = false;
                return;
            } else {
                if (!interfaceC15530h.mo70139FR()) {
                    C14994c.m68247d("IpDirect_Helper", "isIpPreferEnable:false");
                    bgX = false;
                    return;
                }
                m70064Rn();
            }
        }
        bgX = false;
        C14994c.m68247d("IpDirect_Helper", "end pick");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Rl */
    public static void m70062Rl() {
        if (m70063Rm()) {
            return;
        }
        m70065Ro();
    }

    /* JADX INFO: renamed from: Rm */
    private static boolean m70063Rm() {
        List<C15370c> list = bgQ;
        List<C15370c> list2 = bgR;
        if (!list.isEmpty()) {
            bgU = list.get(new Random().nextInt(list.size()));
            C14994c.m68247d("IpDirect_Helper", "set from recommend:" + bgU);
            bhb = 1;
            return true;
        }
        int i = 0;
        if (list2.isEmpty()) {
            return false;
        }
        Random random = new Random();
        int weight = 0;
        for (C15370c c15370c : list2) {
            if (c15370c != null) {
                weight += c15370c.getWeight();
            }
        }
        if (weight <= 0) {
            return false;
        }
        int iNextInt = random.nextInt(weight);
        int i2 = 0;
        while (true) {
            if (i2 >= list2.size()) {
                break;
            }
            if (list2.get(i2) != null) {
                iNextInt -= list2.get(i2).getWeight();
            }
            if (iNextInt < 0) {
                i = i2;
                break;
            }
            i2++;
        }
        bgU = list2.get(i);
        C14994c.m68247d("IpDirect_Helper", "set from backUp:" + bgU);
        bhb = 2;
        return true;
    }

    public static int getType() {
        return bhb;
    }

    private static void clear() {
        bgQ.clear();
        bgR.clear();
        bgS.clear();
    }

    /* JADX INFO: renamed from: Rn */
    private static void m70064Rn() {
        List<HttpDnsInfo.IpInfo> list = bgP;
        if (list.isEmpty()) {
            return;
        }
        for (HttpDnsInfo.IpInfo ipInfo : list) {
            if (ipInfo != null && !TextUtils.isEmpty(ipInfo.f59645ip)) {
                C15370c c15370cM70080f = C15369b.m70080f(ipInfo.f59645ip, bgL);
                if (c15370cM70080f.isSuccess()) {
                    bgS.offer(c15370cM70080f);
                }
            }
        }
        C15370c c15370cPeek = bgS.peek();
        if (c15370cPeek != null) {
            bha = c15370cPeek.m70088RA();
        }
    }

    /* JADX INFO: renamed from: Ro */
    private static void m70065Ro() {
        if (bgS.isEmpty()) {
            return;
        }
        C15370c c15370cPeek = bgS.peek();
        if (c15370cPeek.m70088RA() < bgL) {
            bgU = c15370cPeek;
            C14994c.m68247d("IpDirect_Helper", "set from Other:" + bgU);
            bhb = 3;
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m70074b(List<HttpDnsInfo.IpInfo> list, List<C15370c> list2) {
        if (list == null) {
            return;
        }
        for (HttpDnsInfo.IpInfo ipInfo : list) {
            if (ipInfo != null && !TextUtils.isEmpty(ipInfo.f59645ip)) {
                C14994c.m68247d("IpDirect_Helper", ipInfo.toString());
                C15370c c15370cM70080f = C15369b.m70080f(ipInfo.f59645ip, bgL);
                c15370cM70080f.m70091fb(ipInfo.weight);
                if (c15370cM70080f.isSuccess() && c15370cM70080f.m70088RA() < bgL) {
                    list2.add(c15370cM70080f);
                }
            }
        }
    }

    /* JADX INFO: renamed from: P */
    private static void m70054P(List<HttpDnsInfo.IpInfo> list) {
        m70074b(list, bgQ);
        if (bgQ.isEmpty()) {
            return;
        }
        Iterator<C15370c> it = bgQ.iterator();
        float fM70088RA = 0.0f;
        while (it.hasNext()) {
            fM70088RA += it.next().m70088RA();
        }
        bgY = fM70088RA / bgQ.size();
    }

    /* JADX INFO: renamed from: Q */
    private static void m70055Q(List<HttpDnsInfo.IpInfo> list) {
        m70074b(list, bgR);
        if (bgR.isEmpty()) {
            return;
        }
        int weight = 0;
        float weight2 = 0.0f;
        for (C15370c c15370c : bgR) {
            if (c15370c != null) {
                weight += c15370c.getWeight();
                weight2 += c15370c.getWeight() * c15370c.m70088RA();
            }
        }
        if (weight != 0) {
            bgZ = weight2 / weight;
        }
    }

    /* JADX INFO: renamed from: Rp */
    private static void m70066Rp() {
        if (bgL == -1) {
            InterfaceC15530h interfaceC15530h = (InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class);
            if (interfaceC15530h != null) {
                bgL = interfaceC15530h.mo70140FS();
            } else {
                bgL = 200;
            }
        }
    }

    /* JADX INFO: renamed from: Rq */
    private static boolean m70067Rq() {
        if (bhc) {
            C14994c.m68247d("IpDirect_Helper", "sHasNetChanged direct can not use");
            return false;
        }
        int i = bgT.get();
        C14994c.m68247d("IpDirect_Helper", "value:" + i);
        return i <= 3;
    }

    /* JADX INFO: renamed from: Rr */
    private static void m70068Rr() {
        bgT.getAndIncrement();
        C14994c.m68247d("IpDirect_Helper", "addFailedTimes:" + bgT.intValue());
    }

    @Nullable
    /* JADX INFO: renamed from: gM */
    public static String m70075gM(String str) {
        if (!bgM) {
            C14994c.m68247d("IpDirect_Helper", "getIpByHost return by sIpDirectEnable false");
            return "";
        }
        if (m70076gN(str)) {
            C14994c.m68247d("IpDirect_Helper", "isHostInvalid:false ：" + str);
            return "";
        }
        if (!m70067Rq()) {
            C14994c.m68247d("IpDirect_Helper", "canUseIpDirect:false");
            return "";
        }
        String strM70057Rg = m70057Rg();
        C14994c.m68247d("IpDirect_Helper", "getIpByHost ip:" + strM70057Rg);
        return strM70057Rg;
    }

    /* JADX INFO: renamed from: gN */
    private static boolean m70076gN(String str) {
        boolean z = !TextUtils.equals("https://" + str, C15352i.m69947EI());
        if (z) {
            C14994c.m68247d("IpDirect_Helper", "非核心域名 current host:" + C15352i.m69947EI() + "try direct host:https://" + str);
        }
        return z;
    }

    /* JADX INFO: renamed from: Rs */
    public static void m70069Rs() {
        C15370c c15370c;
        Handler handler;
        if (!bgM || (c15370c = bgU) == null || TextUtils.isEmpty(c15370c.getIp()) || (handler = bgW) == null) {
            return;
        }
        handler.obtainMessage(2).sendToTarget();
    }

    /* JADX INFO: renamed from: Rt */
    public static void m70070Rt() {
        m70068Rr();
        m70071Ru();
        m70072Rv();
        bhb = 0;
        m70062Rl();
        m70061Rk();
    }

    /* JADX INFO: renamed from: Ru */
    private static void m70071Ru() {
        HttpDnsInfo.IpInfo ipInfo;
        HttpDnsInfo.IpInfo next;
        C15370c c15370c = bgU;
        String ip = c15370c == null ? "" : c15370c.getIp();
        if (TextUtils.isEmpty(ip)) {
            return;
        }
        Iterator<HttpDnsInfo.IpInfo> it = bgN.iterator();
        while (true) {
            ipInfo = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next != null && TextUtils.equals(ip, next.f59645ip)) {
                break;
            }
        }
        if (next != null) {
            bgN.remove(next);
            next = null;
        }
        Iterator<HttpDnsInfo.IpInfo> it2 = bgO.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            HttpDnsInfo.IpInfo next2 = it2.next();
            if (next2 != null && TextUtils.equals(ip, next2.f59645ip)) {
                next = next2;
                break;
            }
        }
        if (next != null) {
            bgO.remove(next);
        } else {
            ipInfo = next;
        }
        Iterator<HttpDnsInfo.IpInfo> it3 = bgP.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            HttpDnsInfo.IpInfo next3 = it3.next();
            if (next3 != null && TextUtils.equals(ip, next3.f59645ip)) {
                ipInfo = next3;
                break;
            }
        }
        if (ipInfo != null) {
            bgP.remove(ipInfo);
        }
    }

    /* JADX INFO: renamed from: Rv */
    private static void m70072Rv() {
        C15370c next;
        if (bgU == null) {
            return;
        }
        List<C15370c> list = bgQ;
        if (list != null && !list.isEmpty() && bgQ.contains(bgU)) {
            bgQ.remove(bgU);
            C14994c.m68247d("IpDirect_Helper", "sRecommendEntityList remove:" + bgU);
        }
        List<C15370c> list2 = bgR;
        if (list2 != null && !list2.isEmpty()) {
            if (bgR.contains(bgU)) {
                bgR.remove(bgU);
                C14994c.m68247d("IpDirect_Helper", "sBackUpIpEntityList remove:" + bgU);
            }
            Iterator<C15370c> it = bgR.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next != null && TextUtils.equals(next.getIp(), bgU.getIp())) {
                    C14994c.m68247d("IpDirect_Helper", "set removeEntity:" + next.getIp());
                    break;
                }
            }
            if (next != null) {
                bgR.remove(next);
                C14994c.m68247d("IpDirect_Helper", "sBackUpIpEntityList remove removeEntity:" + next);
            }
        }
        C15370c c15370cPeek = bgS.peek();
        if (c15370cPeek != null && c15370cPeek == bgU) {
            bgS.poll();
        }
        bgU = null;
    }
}
