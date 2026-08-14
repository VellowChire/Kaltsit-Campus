package com.byazt.p610qo;

import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.qo.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1422, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C9630z {

    /* JADX INFO: renamed from: a */
    public final Class<Object> f43253a;

    /* JADX INFO: renamed from: dt */
    public final int f43254dt;

    /* JADX INFO: renamed from: fo */
    public volatile int f43255fo;

    /* JADX INFO: renamed from: g */
    public final boolean f43256g;

    /* JADX INFO: renamed from: h */
    public volatile int f43257h;

    /* JADX INFO: renamed from: i */
    public final boolean f43258i;

    /* JADX INFO: renamed from: ju */
    public volatile Object f43259ju;

    /* JADX INFO: renamed from: l */
    public volatile Map<InterfaceC9827vf, Object> f43260l;

    /* JADX INFO: renamed from: mj */
    public final boolean f43261mj;

    /* JADX INFO: renamed from: t */
    public final int f43262t;

    /* JADX INFO: renamed from: vf */
    public final Class<Object> f43263vf;

    /* JADX INFO: renamed from: w */
    public final String f43264w;

    /* JADX INFO: renamed from: y */
    public final int[] f43265y;

    /* JADX INFO: renamed from: z */
    public volatile Function f43266z;

    public C9630z(Class cls, Class cls2, boolean z, int i, int i2, String str, boolean z2, int[] iArr, boolean z3) {
        this.f43263vf = cls;
        this.f43253a = cls2;
        this.f43262t = i;
        this.f43258i = z;
        this.f43254dt = i2;
        this.f43264w = str;
        this.f43261mj = z2;
        if (i < 0) {
            this.f43257h = i;
        }
        if (z2) {
            this.f43260l = new ConcurrentHashMap();
        }
        this.f43265y = iArr;
        this.f43256g = z3;
    }

    /* JADX INFO: renamed from: vf */
    public int m46124vf() {
        return this.f43255fo;
    }

    /* JADX INFO: renamed from: vf */
    public void m46126vf(int i) {
        this.f43255fo = i;
    }

    /* JADX INFO: renamed from: a */
    public Function m46119a() {
        return this.f43266z;
    }

    /* JADX INFO: renamed from: vf */
    public void m46128vf(Function function) {
        this.f43266z = function;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized Object m46125vf(InterfaceC9827vf interfaceC9827vf) {
        if (this.f43261mj && interfaceC9827vf != null && this.f43260l != null) {
            return this.f43260l.get(interfaceC9827vf);
        }
        return this.f43259ju;
    }

    /* JADX INFO: renamed from: t */
    public Map<InterfaceC9827vf, Object> m46123t() {
        return this.f43260l;
    }

    /* JADX INFO: renamed from: dt */
    public Object m46121dt() {
        return this.f43259ju;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m46127vf(Object obj, InterfaceC9827vf interfaceC9827vf) {
        if (this.f43261mj && interfaceC9827vf != null && this.f43260l != null) {
            this.f43260l.put(interfaceC9827vf, obj);
            return;
        }
        this.f43259ju = obj;
    }

    /* JADX INFO: renamed from: i */
    public int m46122i() {
        return this.f43257h;
    }

    /* JADX INFO: renamed from: a */
    public void m46120a(int i) {
        this.f43257h = i;
    }

    /* JADX INFO: renamed from: w */
    public boolean m46129w() {
        return this.f43257h > this.f43255fo && this.f43257h > this.f43262t;
    }
}
