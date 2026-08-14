package com.byazt.p289bu;

import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.bu.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1130, 16})
public class C7281vf {

    /* JADX INFO: renamed from: a */
    public int f30582a = 0;

    /* JADX INFO: renamed from: vf */
    public Map<Integer, Long> f30583vf = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vf */
    public void m30262vf() {
        this.f30582a = 0;
        try {
            this.f30583vf.clear();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m30263vf(int i) {
        return (this.f30582a & i) == i;
    }

    /* JADX INFO: renamed from: a */
    public Long m30259a(int i) {
        try {
            if (m30263vf(i)) {
                return this.f30583vf.get(Integer.valueOf(i));
            }
        } catch (Exception unused) {
        }
        return -1L;
    }

    /* JADX INFO: renamed from: t */
    public void m30261t(int i) {
        if (m30263vf(i)) {
            return;
        }
        this.f30582a |= i;
        try {
            this.f30583vf.put(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis()));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: dt */
    public boolean m30260dt(int i) {
        return i == this.f30582a;
    }
}
