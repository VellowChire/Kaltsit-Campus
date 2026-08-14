package com.byazt.bmr;

import android.content.Context;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.byazt.p271az.C7099n;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.bmr.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 503, 16})
public class C7252vf {

    /* JADX INFO: renamed from: a */
    public Context f30440a;

    /* JADX INFO: renamed from: i */
    public final Vibrator f30442i;

    /* JADX INFO: renamed from: vf */
    public List<C7250a> f30445vf;

    /* JADX INFO: renamed from: t */
    public final List<Long> f30444t = new ArrayList();

    /* JADX INFO: renamed from: dt */
    public final List<Integer> f30441dt = new ArrayList();

    /* JADX INFO: renamed from: w */
    public long f30446w = 0;

    /* JADX INFO: renamed from: mj */
    public long f30443mj = 0;

    /* JADX INFO: renamed from: vf */
    private static float m29987vf(float f, float f2, float f3) {
        return f < f2 ? f2 : f > f3 ? f3 : f;
    }

    public C7252vf(Context context, C7099n c7099n) {
        this.f30440a = context;
        this.f30442i = C7251t.m29981t(context);
        this.f30445vf = c7099n.m28621a();
        m29993vf();
    }

    /* JADX INFO: renamed from: vf */
    public void m29993vf() {
        m29992t();
        List<C7250a> list = this.f30445vf;
        if (list == null || list.isEmpty()) {
            return;
        }
        Collections.sort(this.f30445vf, new Comparator<C7250a>() { // from class: com.byazt.bmr.vf.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public int compare(C7250a c7250a, C7250a c7250a2) {
                return Long.compare(c7250a.m29976vf(), c7250a2.m29976vf());
            }
        });
        for (C7250a c7250a : this.f30445vf) {
            long jM29976vf = ((long) c7250a.m29976vf()) + c7250a.m29973a();
            if (jM29976vf > this.f30443mj) {
                this.f30443mj = jM29976vf;
            }
        }
        for (C7250a c7250a2 : this.f30445vf) {
            if (this.f30446w < c7250a2.m29976vf()) {
                m29988vf(((long) c7250a2.m29976vf()) - this.f30446w);
            }
            m29989vf(c7250a2.m29973a(), c7250a2.m29975t(), c7250a2.m29974dt());
        }
        long j = this.f30446w;
        long j2 = this.f30443mj;
        if (j < j2) {
            m29988vf(j2 - j);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m29991a() {
        if (!C7251t.m29985vf(this.f30440a) || this.f30444t.isEmpty() || this.f30441dt.isEmpty()) {
            return;
        }
        this.f30442i.vibrate(VibrationEffect.createWaveform(m29990vf(this.f30444t), m29986a(this.f30441dt), -1));
    }

    /* JADX INFO: renamed from: vf */
    private void m29988vf(long j) {
        if (j > 0) {
            this.f30444t.add(Long.valueOf(j));
            this.f30441dt.add(0);
            this.f30446w += j;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m29989vf(long j, float f, float f2) {
        float fM29987vf = m29987vf(f, 0.0f, 1.0f);
        float fM29987vf2 = m29987vf(f2, 0.0f, 1.0f);
        int iPow = (int) (((float) Math.pow(fM29987vf, 1.5d)) * 255.0f);
        int iMax = Math.max(1, (int) (fM29987vf2 * ((int) (j / 22))));
        long j2 = j - (((long) iMax) * 20);
        for (int i = 0; i < iMax; i++) {
            this.f30444t.add(20L);
            this.f30441dt.add(Integer.valueOf(iPow));
            int i2 = iMax - 1;
            if (i < i2) {
                this.f30444t.add(Long.valueOf(Math.max(2L, j2 / ((long) i2))));
                this.f30441dt.add(0);
            }
        }
        this.f30446w += j;
    }

    /* JADX INFO: renamed from: t */
    public void m29992t() {
        this.f30444t.clear();
        this.f30441dt.clear();
        this.f30446w = 0L;
        this.f30443mj = 0L;
    }

    /* JADX INFO: renamed from: vf */
    private long[] m29990vf(List<Long> list) {
        long[] jArr = new long[list.size()];
        for (int i = 0; i < list.size(); i++) {
            jArr[i] = list.get(i).longValue();
        }
        return jArr;
    }

    /* JADX INFO: renamed from: a */
    private int[] m29986a(List<Integer> list) {
        int[] iArr = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            iArr[i] = list.get(i).intValue();
        }
        return iArr;
    }
}
