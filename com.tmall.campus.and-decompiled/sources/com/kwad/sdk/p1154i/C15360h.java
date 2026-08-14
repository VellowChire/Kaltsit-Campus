package com.kwad.sdk.p1154i;

import android.text.TextUtils;
import com.kwad.sdk.p1154i.C15357e;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.i.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C15360h {
    private C15356d biC;
    private C15359g biD;
    private ConcurrentLinkedQueue<C15361i> biE;
    private InterfaceC15358f biF;
    private final AtomicBoolean biy;
    private final AtomicBoolean mHasInit;
    private static final AtomicBoolean biA = new AtomicBoolean(false);
    private static final AtomicInteger biB = new AtomicInteger(0);
    private static final float aJu = new Random().nextFloat();

    public /* synthetic */ C15360h(byte b) {
        this();
    }

    private C15360h() {
        this.mHasInit = new AtomicBoolean(false);
        this.biy = new AtomicBoolean(false);
    }

    /* JADX INFO: renamed from: com.kwad.sdk.i.h$a */
    public static final class a {
        private static final C15360h biI = new C15360h(0);
    }

    /* JADX INFO: renamed from: RQ */
    public static C15360h m70001RQ() {
        return a.biI;
    }

    /* JADX INFO: renamed from: a */
    public final void m70023a(String str, C15359g c15359g, InterfaceC15358f interfaceC15358f) {
        if (this.mHasInit.get()) {
            return;
        }
        try {
            C15362j.m70034Sb();
            this.biD = c15359g;
            this.biF = interfaceC15358f;
            this.biC = m70016gW(str);
            this.mHasInit.set(true);
            m70002RX();
        } catch (Throwable unused) {
            biA.set(true);
            C15362j.m70033Sa();
        }
    }

    /* JADX INFO: renamed from: RR */
    public final void m70017RR() {
        if (!this.mHasInit.get() || this.biC == null) {
            return;
        }
        C15362j.m70034Sb();
        C15365m.m70049Sd();
    }

    /* JADX INFO: renamed from: RS */
    public final synchronized void m70018RS() {
        this.biy.set(true);
    }

    /* JADX INFO: renamed from: RT */
    public final synchronized void m70019RT() {
        this.biy.set(false);
    }

    /* JADX INFO: renamed from: RU */
    public final C15359g m70020RU() {
        return this.biD;
    }

    /* JADX INFO: renamed from: RV */
    public final InterfaceC15358f m70021RV() {
        return this.biF;
    }

    /* JADX INFO: renamed from: RW */
    public final long m70022RW() {
        return this.biC.m69982RJ();
    }

    /* JADX INFO: renamed from: gW */
    private static C15356d m70016gW(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            C15356d c15356d = new C15356d();
            c15356d.parseJson(jSONObject);
            return c15356d;
        } catch (Throwable unused) {
            C15362j.m70033Sa();
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m70024g(String str, String str2, String str3) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                if (this.biy.get()) {
                    C15362j.m70034Sb();
                    return;
                }
                C15361i c15361iM70029gZ = C15361i.m70026RZ().m70027gX(str).m70028gY(str2).m70029gZ(str3);
                if (this.mHasInit.get()) {
                    m70010b(c15361iM70029gZ);
                } else {
                    if (biA.get()) {
                        return;
                    }
                    C15362j.m70034Sb();
                    m70006a(c15361iM70029gZ);
                }
            }
        } catch (Throwable unused) {
            C15362j.m70033Sa();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m70006a(C15361i c15361i) {
        if (this.biE == null) {
            this.biE = new ConcurrentLinkedQueue<>();
        }
        AtomicInteger atomicInteger = biB;
        if (atomicInteger.get() >= 500) {
            return;
        }
        atomicInteger.incrementAndGet();
        this.biE.add(c15361i);
    }

    /* JADX INFO: renamed from: RX */
    private void m70002RX() {
        ConcurrentLinkedQueue<C15361i> concurrentLinkedQueue = this.biE;
        if (concurrentLinkedQueue == null) {
            return;
        }
        Iterator<C15361i> it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            m70010b(it.next());
        }
        this.biE.clear();
        this.biE = null;
    }

    /* JADX INFO: renamed from: b */
    private void m70010b(final C15361i c15361i) {
        C15356d c15356d = this.biC;
        if (c15356d == null || C15362j.m70032R(c15356d.bil) || this.biD == null || this.biF == null) {
            return;
        }
        C15362j.m70036a(new AbstractRunnableC15366n() { // from class: com.kwad.sdk.i.h.1
            @Override // com.kwad.sdk.p1154i.AbstractRunnableC15366n
            public final void doTask() {
                C15360h c15360h = C15360h.this;
                C15357e c15357eM70004a = c15360h.m70004a(c15360h.biC, c15361i);
                if (c15357eM70004a == null) {
                    return;
                }
                c15361i.m70030l(c15357eM70004a.aJV);
                C15365m.m70050a(c15361i, c15357eM70004a.bim == 2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public C15357e m70004a(C15356d c15356d, C15361i c15361i) {
        List<C15357e> list = c15356d.bil;
        if (C15362j.m70032R(list)) {
            return null;
        }
        for (C15357e c15357e : list) {
            if (m70009a(c15357e.bin) && m70007a(c15357e.bio, c15361i)) {
                double d = c15357e.aJV;
                if (d > 0.0d && aJu <= d) {
                    return c15357e;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private boolean m70009a(C15357e.b bVar) {
        if (bVar.biv != C15357e.b.bis) {
            return bVar.m69983RK();
        }
        bVar.m69984cc(m70012b(bVar) && m70014c(bVar) && m70015d(bVar));
        return bVar.m69983RK();
    }

    /* JADX INFO: renamed from: b */
    private boolean m70012b(C15357e.b bVar) {
        List<String> list = bVar.bds;
        if (C15362j.m70032R(list)) {
            return true;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(this.biD.getAppId(), it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private boolean m70014c(C15357e.b bVar) {
        List<String> list = bVar.bdt;
        if (C15362j.m70032R(list)) {
            return true;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(this.biD.getSdkVersion(), it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    private boolean m70015d(C15357e.b bVar) {
        String androidId = this.biD.getAndroidId();
        String deviceId = this.biD.getDeviceId();
        String imei = this.biD.getImei();
        String oaid = this.biD.getOaid();
        List<String> list = bVar.biu;
        if (C15362j.m70032R(list)) {
            return true;
        }
        for (String str : list) {
            if (TextUtils.equals(str, androidId) || TextUtils.equals(str, deviceId) || TextUtils.equals(str, imei) || TextUtils.equals(str, oaid)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m70007a(C15357e.a aVar, C15361i c15361i) {
        return m70008a(aVar, c15361i.biJ) && m70011b(aVar, c15361i.biK) && m70013c(aVar, c15361i.biL);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m70008a(C15357e.a aVar, String str) {
        List<String> list = aVar.bip;
        if (C15362j.m70032R(list)) {
            return true;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(str, it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m70011b(C15357e.a aVar, String str) {
        List<String> list = aVar.biq;
        if (C15362j.m70032R(list)) {
            return true;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(str, it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m70013c(C15357e.a aVar, String str) {
        List<String> list = aVar.bir;
        if (C15362j.m70032R(list)) {
            return true;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return true;
            }
        }
        return false;
    }
}
