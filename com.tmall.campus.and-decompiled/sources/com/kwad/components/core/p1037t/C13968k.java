package com.kwad.components.core.p1037t;

import androidx.annotation.Nullable;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.kwad.components.core.t.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C13968k {
    private static final ConcurrentHashMap<Integer, a> alD = new ConcurrentHashMap<>();
    public static final long alE = C14969e.m68158KJ().longValue() * 1000;
    private static final Map<Integer, AbstractRunnableC15583bi> alF = new ConcurrentHashMap();
    private static Map<Integer, Long> alG = new HashMap();

    /* JADX INFO: renamed from: a */
    public static void m64704a(Integer num, InterfaceC14529t interfaceC14529t, long j, long j2, long j3, long j4) {
        if (interfaceC14529t == null && (num == null || num.intValue() == 0)) {
            return;
        }
        try {
            m64708e(num);
            ConcurrentHashMap<Integer, a> concurrentHashMap = alD;
            a aVar = concurrentHashMap.get(num);
            if (aVar == null) {
                concurrentHashMap.put(num, new a(interfaceC14529t, j, j2, j3, j4));
            } else {
                aVar.m64714wS();
            }
        } catch (Exception e) {
            ServiceProvider.reportSdkCaughtException(e);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static InterfaceC14529t m64703a(Integer num) {
        if (num != null && num.intValue() != 0) {
            try {
                m64708e(num);
                a aVar = alD.get(num);
                if (aVar == null) {
                    return null;
                }
                aVar.m64714wS();
                return aVar.alI;
            } catch (Exception e) {
                ServiceProvider.reportSdkCaughtException(e);
            }
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static a m64705b(Integer num) {
        if (num != null && num.intValue() != 0) {
            try {
                m64708e(num);
                a aVar = alD.get(num);
                if (aVar == null) {
                    return null;
                }
                aVar.m64714wS();
                return aVar;
            } catch (Exception e) {
                ServiceProvider.reportSdkCaughtException(e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static void m64706c(Integer num) {
        if (num == null || num.intValue() == 0) {
            return;
        }
        try {
            a aVar = alD.get(num);
            if (aVar == null || aVar.m64715wT() != 0) {
                return;
            }
            m64707d(num);
        } catch (Exception e) {
            ServiceProvider.reportSdkCaughtException(e);
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m64707d(final Integer num) {
        if (num == null || num.intValue() == 0) {
            return;
        }
        m64708e(num);
        AbstractRunnableC15583bi abstractRunnableC15583bi = new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.t.k.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                a aVar = (a) C13968k.alD.get(num);
                if (aVar != null) {
                    aVar.alI.onDestroy();
                }
                C13968k.alG.remove(num);
                C13968k.alD.remove(num);
            }
        };
        alF.put(num, abstractRunnableC15583bi);
        C15599by.runOnUiThreadDelay(abstractRunnableC15583bi, alE);
    }

    /* JADX INFO: renamed from: e */
    private static void m64708e(Integer num) {
        Map<Integer, AbstractRunnableC15583bi> map = alF;
        AbstractRunnableC15583bi abstractRunnableC15583bi = map.get(num);
        if (abstractRunnableC15583bi != null) {
            C15599by.m71278b(abstractRunnableC15583bi);
            map.remove(num);
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.t.k$a */
    public static class a {

        /* JADX INFO: renamed from: Kk */
        private long f59392Kk;
        private final InterfaceC14529t alI;
        private final AtomicInteger alJ;
        private long alK;
        private long alL;
        private long alM;

        public a(InterfaceC14529t interfaceC14529t, long j, long j2, long j3, long j4) {
            AtomicInteger atomicInteger = new AtomicInteger(0);
            this.alJ = atomicInteger;
            this.alI = interfaceC14529t;
            atomicInteger.set(1);
            this.alK = j;
            this.f59392Kk = j2;
            this.alL = j3;
            this.alM = j4;
        }

        /* JADX INFO: renamed from: wN */
        public final long m64716wN() {
            return this.alK;
        }

        /* JADX INFO: renamed from: wO */
        public final long m64717wO() {
            return this.f59392Kk;
        }

        /* JADX INFO: renamed from: wP */
        public final long m64718wP() {
            return this.alL;
        }

        /* JADX INFO: renamed from: wQ */
        public final long m64719wQ() {
            return this.alM;
        }

        /* JADX INFO: renamed from: wR */
        public final InterfaceC14529t m64720wR() {
            return this.alI;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: wS */
        public void m64714wS() {
            this.alJ.incrementAndGet();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: wT */
        public int m64715wT() {
            return this.alJ.decrementAndGet();
        }
    }
}
