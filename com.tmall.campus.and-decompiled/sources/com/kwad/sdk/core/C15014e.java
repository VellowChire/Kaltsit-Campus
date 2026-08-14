package com.kwad.sdk.core;

import android.util.Pair;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import com.kwad.sdk.service.ServiceProvider;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: renamed from: com.kwad.sdk.core.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C15014e {
    private static final b aKV = new b(100);
    private static final a aKW = new a(10, 0);
    private static List<c> aKX = new ArrayList(50);
    private static final List<List<c>> aKY = new ArrayList();
    private static final List<Map<String, Double>> aKZ = new ArrayList();
    private static c aLa;

    /* JADX INFO: renamed from: j */
    public static void m68448j(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3 && action != 4) {
                        return;
                    }
                }
            }
            m68445a(motionEvent, true);
            return;
        }
        m68445a(motionEvent, false);
    }

    /* JADX INFO: renamed from: a */
    private static void m68445a(MotionEvent motionEvent, boolean z) {
        c cVar = new c(motionEvent);
        c cVar2 = aLa;
        if (cVar2 == null || !cVar2.m68454a(cVar)) {
            aKX.add(cVar);
            aLa = cVar;
            if (z) {
                if (aKX.size() > 3 && aKX.size() < 100) {
                    aKY.add(aKX);
                }
                aKX = new ArrayList(50);
                aLa = null;
            }
        }
    }

    /* JADX INFO: renamed from: IJ */
    public static Pair<List<String>, Double> m68441IJ() {
        Iterator<List<c>> it = aKY.iterator();
        double d = 0.0d;
        while (it.hasNext()) {
            Iterator<c> it2 = it.next().iterator();
            while (it2.hasNext()) {
                aKV.mo68451n(it2.next());
            }
            List<Map<String, Double>> list = aKZ;
            double dM68440E = m68440E(list);
            if (dM68440E > d) {
                d = dM68440E;
            }
            list.clear();
            a aVar = aKW;
            b bVar = aKV;
            aVar.mo68451n(bVar.toString());
            bVar.clear();
        }
        return new Pair<>(m68442IK(), Double.valueOf(d));
    }

    /* JADX INFO: renamed from: IK */
    private static List<String> m68442IK() {
        List<String> listM68450IO = aKW.m68450IO();
        m68444IM();
        m68443IL();
        return listM68450IO;
    }

    /* JADX INFO: renamed from: IL */
    private static void m68443IL() {
        aKZ.clear();
        aKY.clear();
        aKX.clear();
    }

    /* JADX INFO: renamed from: E */
    private static double m68440E(List<Map<String, Double>> list) {
        double d = 0.0d;
        try {
            ArrayList arrayList = new ArrayList(list.size());
            ArrayList arrayList2 = new ArrayList(list.size());
            ArrayList arrayList3 = new ArrayList(list.size());
            ArrayList arrayList4 = new ArrayList(list.size());
            m68446a(list, arrayList, arrayList2, arrayList3, arrayList4);
            int i = 1;
            for (int i2 = 1; i < list.size() - i2; i2 = 1) {
                int i3 = i;
                double dAbs = Math.abs((((Double) arrayList.get(i)).doubleValue() * ((Double) arrayList4.get(i)).doubleValue()) - (((Double) arrayList2.get(i)).doubleValue() * ((Double) arrayList3.get(i)).doubleValue())) / Math.pow(Math.pow(((Double) arrayList.get(i)).doubleValue(), 2.0d) + Math.pow(((Double) arrayList2.get(i)).doubleValue(), 2.0d), 1.5d);
                if (dAbs > d) {
                    d = dAbs;
                }
                i = i3 + 1;
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        return d;
    }

    /* JADX INFO: renamed from: a */
    private static void m68446a(List<Map<String, Double>> list, List<Double> list2, List<Double> list3, List<Double> list4, List<Double> list5) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            list2.add(Double.valueOf(0.0d));
            list3.add(Double.valueOf(0.0d));
            list4.add(Double.valueOf(0.0d));
            list5.add(Double.valueOf(0.0d));
        }
        int i2 = 1;
        while (i2 < size - 1) {
            int i3 = i2 + 1;
            double dDoubleValue = list.get(i3).get("x").doubleValue();
            int i4 = i2 - 1;
            double dDoubleValue2 = list.get(i4).get("x").doubleValue();
            double dDoubleValue3 = list.get(i3).get("y").doubleValue();
            double dDoubleValue4 = list.get(i4).get("y").doubleValue();
            double dDoubleValue5 = list.get(i2).get("x").doubleValue();
            double dDoubleValue6 = list.get(i2).get("y").doubleValue();
            list2.set(i2, Double.valueOf((dDoubleValue - dDoubleValue2) / 2.0d));
            list3.set(i2, Double.valueOf((dDoubleValue3 - dDoubleValue4) / 2.0d));
            list4.set(i2, Double.valueOf((dDoubleValue - (dDoubleValue5 * 2.0d)) + dDoubleValue2));
            list5.set(i2, Double.valueOf((dDoubleValue3 - (dDoubleValue6 * 2.0d)) + dDoubleValue4));
            i2 = i3;
        }
    }

    /* JADX INFO: renamed from: IM */
    private static void m68444IM() {
        aKW.clear();
        aKV.clear();
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.e$c */
    public static class c {
        private int action;

        /* JADX INFO: renamed from: x */
        private double f59619x;

        /* JADX INFO: renamed from: y */
        private double f59620y;

        public c(MotionEvent motionEvent) {
            this.f59619x = motionEvent.getX();
            this.f59620y = motionEvent.getY();
            this.action = motionEvent.getAction();
        }

        /* JADX INFO: renamed from: IP */
        public final double m68452IP() {
            return this.f59619x;
        }

        /* JADX INFO: renamed from: IQ */
        public final double m68453IQ() {
            return this.f59620y;
        }

        private int getAction() {
            return this.action;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m68454a(c cVar) {
            return this.f59619x == cVar.m68452IP() && this.f59620y == cVar.m68453IQ() && this.action == cVar.getAction();
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.e$b */
    public static class b {
        public final int aLb;
        public final Queue<String> aLc = new LinkedList();

        /* JADX INFO: renamed from: IN */
        public char mo68449IN() {
            return '|';
        }

        public b(int i) {
            this.aLb = i;
        }

        /* JADX INFO: renamed from: n */
        public boolean mo68451n(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            if (this.aLc.size() >= this.aLb) {
                this.aLc.poll();
            }
            HashMap map = new HashMap();
            c cVar = (c) obj;
            double dM68452IP = cVar.m68452IP();
            double dM68453IQ = cVar.m68453IQ();
            map.put("x", Double.valueOf(dM68452IP));
            map.put("y", Double.valueOf(dM68453IQ));
            C15014e.aKZ.add(map);
            return this.aLc.offer(dM68452IP + "_" + dM68453IQ);
        }

        public final void clear() {
            this.aLc.clear();
        }

        @NonNull
        public String toString() {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = this.aLc.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(mo68449IN());
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.e$a */
    public static class a extends b {
        @Override // com.kwad.sdk.core.C15014e.b
        /* JADX INFO: renamed from: IN */
        public final char mo68449IN() {
            return DinamicTokenizer.TokenCMA;
        }

        public /* synthetic */ a(int i, byte b) {
            this(10);
        }

        private a(int i) {
            super(i);
        }

        @Override // com.kwad.sdk.core.C15014e.b
        /* JADX INFO: renamed from: n */
        public final boolean mo68451n(Object obj) {
            if (!(obj instanceof String)) {
                return false;
            }
            if (this.aLc.size() >= this.aLb) {
                this.aLc.poll();
            }
            return this.aLc.offer((String) obj);
        }

        /* JADX INFO: renamed from: IO */
        public final List<String> m68450IO() {
            return new ArrayList(this.aLc);
        }
    }
}
