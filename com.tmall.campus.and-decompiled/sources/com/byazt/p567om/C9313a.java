package com.byazt.p567om;

import com.byazt.p284bn.C7256vf;
import com.byazt.p420hs.C8155a;
import com.byazt.p540nf.InterfaceC9133dt;
import com.byazt.p622rc.C9716vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.AbstractC10174z;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.om.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD, 63})
public class C9313a {

    /* JADX INFO: renamed from: t */
    public static volatile C9313a f41265t;

    /* JADX INFO: renamed from: a */
    public final Map<String, InterfaceC9133dt> f41266a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vf */
    public AbstractC10174z f41267vf;

    /* JADX INFO: renamed from: vf */
    public static C9313a m43996vf() {
        if (f41265t == null) {
            synchronized (C9313a.class) {
                try {
                    if (f41265t == null) {
                        f41265t = new C9313a();
                    }
                } finally {
                }
            }
        }
        return f41265t;
    }

    private C9313a() {
    }

    /* JADX INFO: renamed from: a */
    public synchronized Map<String, InterfaceC9133dt> m43998a() {
        return this.f41266a;
    }

    /* JADX INFO: renamed from: t */
    public Collection<InterfaceC9133dt> m43999t() {
        return this.f41266a.values();
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC9133dt m44001vf(String str, AbstractC10174z abstractC10174z) {
        this.f41267vf = abstractC10174z;
        return m44000vf(str);
    }

    /* JADX INFO: renamed from: vf */
    public synchronized InterfaceC9133dt m44000vf(String str) {
        InterfaceC9133dt interfaceC9133dtM43994a;
        AbstractC10174z abstractC10174z;
        try {
            interfaceC9133dtM43994a = m43994a(str);
            if (interfaceC9133dtM43994a == null) {
                C9716vf c9716vfM41519vf = C8155a.m36855a().m41519vf(str);
                if (c9716vfM41519vf == null && (abstractC10174z = this.f41267vf) != null) {
                    c9716vfM41519vf = new C9716vf(abstractC10174z.m49661i(), this.f41267vf.mo27505t(), this.f41267vf.mo27504dt());
                    this.f41267vf = null;
                }
                if (c9716vfM41519vf != null && !c9716vfM41519vf.m46779i()) {
                    interfaceC9133dtM43994a = m43995t(str);
                }
                if (interfaceC9133dtM43994a != null) {
                    m43997vf(str, interfaceC9133dtM43994a);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return interfaceC9133dtM43994a;
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC9133dt m43994a(String str) {
        if (str == null) {
            return null;
        }
        return this.f41266a.get(str);
    }

    /* JADX INFO: renamed from: vf */
    private void m43997vf(String str, InterfaceC9133dt interfaceC9133dt) {
        if (str == null) {
            return;
        }
        this.f41266a.put(str, interfaceC9133dt);
    }

    /* JADX INFO: renamed from: t */
    private InterfaceC9133dt m43995t(String str) {
        if (MediationConstant.ADN_PANGLE.equalsIgnoreCase(str)) {
            return new C7256vf();
        }
        return new C9314dt();
    }
}
