package com.byazt.qvi;

import android.text.TextUtils;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7125y;
import com.byazt.p364fe.C7762a;
import com.byazt.p399gv.C8075y;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p814zk.C11079i;
import com.byazt.p817zn.C11136po;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.qvi.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AE_TAR_LUFS, 15})
public class C9678t implements InterfaceC9677i {

    /* JADX INFO: renamed from: a */
    public static ReferenceQueue<Object> f43381a = new ReferenceQueue<>();

    /* JADX INFO: renamed from: t */
    public final int f43382t;

    /* JADX INFO: renamed from: vf */
    public Map<Object, vf> f43383vf = new ConcurrentHashMap();

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: vf */
    public boolean mo46226vf(String str) {
        return true;
    }

    public C9678t(int i) {
        this.f43382t = i;
    }

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: vf */
    public void mo46222vf(final C7762a c7762a, final C7088k c7088k) {
        if (TextUtils.isEmpty(c7762a.mo28821ot())) {
            if (c7088k.m28411ty() <= 0) {
                c7088k.m28237i((System.currentTimeMillis() + 10500000) / 1000);
            }
            C8075y.m36202i(new AbstractRunnableC10183mj("PreloadStrategyRecovery-onNetworkResponse") { // from class: com.byazt.qvi.t.1
                @Override // java.lang.Runnable
                public void run() {
                    int unused = C9678t.this.f43382t;
                    c7762a.mo28810dt();
                    C11079i.m54043vf(C9678t.this.f43382t).m54052vf(c7762a, c7088k, false);
                }
            });
        }
    }

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: vf */
    public void mo46224vf(final C7762a c7762a, final List<C7088k> list) {
        if (TextUtils.isEmpty(c7762a.mo28821ot())) {
            c7762a.mo28810dt();
            C7125y.t tVarM29028vf = C7125y.m29028vf(this.f43382t);
            if (((tVarM29028vf != null ? tVarM29028vf.m29081fo() : 0) & 1) != 1) {
                return;
            }
            c7762a.mo28810dt();
            C7088k c7088k = list.get(0);
            if (c7088k != null) {
                try {
                    if (tVarM29028vf.m29092vf("disable_trans_cache", new C7125y.a.vf().m29043vf(c7762a).m29042vf(c7088k).m29046vf())) {
                        c7762a.mo28810dt();
                        return;
                    }
                } catch (Exception unused) {
                    C8826qa.m41121a("PreloadStrategyRecovery", "onNetMetaTimeoutNotUse error");
                }
            }
            C8075y.m36202i(new AbstractRunnableC10183mj("PreloadStrategyRecovery-onNetworkResponse") { // from class: com.byazt.qvi.t.2
                @Override // java.lang.Runnable
                public void run() {
                    for (C7088k c7088k2 : list) {
                        if (c7088k2.m28411ty() <= 0) {
                            c7088k2.m28237i((System.currentTimeMillis() + 10500000) / 1000);
                        }
                        c7088k2.m28380sh(104);
                        int unused2 = C9678t.this.f43382t;
                        c7762a.mo28810dt();
                        C11079i.m54043vf(C9678t.this.f43382t).m54052vf(c7762a, c7088k2, false);
                    }
                }
            });
        }
    }

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: a */
    public void mo46217a(final C7762a c7762a, final List<C7088k> list) {
        if (TextUtils.isEmpty(c7762a.mo28821ot())) {
            C8075y.m36202i(new AbstractRunnableC10183mj("PreloadStrategyRecovery-onNetworkResponse") { // from class: com.byazt.qvi.t.3
                @Override // java.lang.Runnable
                public void run() {
                    for (C7088k c7088k : list) {
                        if (c7088k.m28411ty() <= 0) {
                            c7088k.m28237i((System.currentTimeMillis() + 10500000) / 1000);
                        }
                        int unused = C9678t.this.f43382t;
                        c7762a.mo28810dt();
                        C11079i.m54043vf(C9678t.this.f43382t).m54055vf(c7762a.mo28810dt(), c7088k.m28420uz(), false);
                    }
                }
            });
        }
    }

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: a */
    public void mo46218a(String str) {
        for (Reference<? extends Object> referencePoll = f43381a.poll(); referencePoll != null; referencePoll = f43381a.poll()) {
            vf vfVar = this.f43383vf.get(referencePoll);
            if (vfVar != null) {
                C11079i.m54043vf(this.f43382t).m54055vf(vfVar.f43402vf, vfVar.f43401a, false);
            }
        }
        C11079i.m54043vf(this.f43382t).m54045a(str);
        C11079i.m54043vf(this.f43382t).m54048t(str);
    }

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: vf */
    public C7088k mo46219vf(String str, long j) {
        C7125y.t tVarM29028vf = C7125y.m29028vf(this.f43382t);
        C7088k c7088kM54049vf = C11079i.m54043vf(this.f43382t).m54049vf(str, true, j);
        if (c7088kM54049vf != null && tVarM29028vf != null) {
            try {
                if (tVarM29028vf.m29092vf("delete_on_load", new C7125y.a.vf().m29042vf(c7088kM54049vf).m29046vf())) {
                    C11079i.m54043vf(this.f43382t).m54054vf(str, c7088kM54049vf.m28420uz());
                }
            } catch (Exception unused) {
                C8826qa.m41121a("PreloadStrategyRecovery", "deleteCacheMeta error");
            }
        }
        return c7088kM54049vf;
    }

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: vf */
    public List<C7088k> mo46220vf(String str, long j, int i, double d) {
        C7125y.t tVarM29028vf = C7125y.m29028vf(this.f43382t);
        List<C7088k> listM54050vf = C11079i.m54043vf(this.f43382t).m54050vf(str, true, j, i, d);
        for (C7088k c7088k : listM54050vf) {
            if (c7088k != null && tVarM29028vf != null) {
                if (tVarM29028vf.m29092vf("delete_on_load", new C7125y.a.vf().m29042vf(c7088k).m29046vf())) {
                    try {
                        C11079i.m54043vf(this.f43382t).m54054vf(str, c7088k.m28420uz());
                    } catch (Exception unused) {
                        C8826qa.m41121a("PreloadStrategyRecovery", "deleteCacheMeta error");
                    }
                }
            }
        }
        listM54050vf.size();
        return listM54050vf;
    }

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: vf */
    public void mo46223vf(final C7762a c7762a, final C7088k c7088k, final Object obj, boolean z) {
        final String strMo28810dt = c7762a.mo28810dt();
        C7125y.t tVarM29028vf = C7125y.m29028vf(this.f43382t);
        int iM29081fo = tVarM29028vf != null ? tVarM29028vf.m29081fo() : 0;
        if (z) {
            if (c7088k.m28181ed() != 0) {
                this.f43383vf.put(new PhantomReference(obj, f43381a), new vf(strMo28810dt, c7088k.m28420uz()));
            }
        } else {
            if ((iM29081fo & 2) != 2) {
                return;
            }
            try {
                if (tVarM29028vf.m29092vf("disable_trans_cache", new C7125y.a.vf().m29043vf(c7762a).m29042vf(c7088k).m29046vf())) {
                    return;
                }
            } catch (Exception unused) {
                C8826qa.m41121a("PreloadStrategyRecovery", "isDisableSdkBidding error");
            }
            C8075y.m36202i(new AbstractRunnableC10183mj("PreloadStrategyRecovery-onLoad") { // from class: com.byazt.qvi.t.4
                @Override // java.lang.Runnable
                public void run() {
                    if (c7088k.m28181ed() != 0) {
                        C9678t.this.f43383vf.put(new PhantomReference(obj, C9678t.f43381a), new vf(strMo28810dt, c7088k.m28420uz()));
                    }
                    c7088k.m28380sh(105);
                    C11079i.m54043vf(C9678t.this.f43382t).m54052vf(c7762a, c7088k, true);
                }
            });
        }
    }

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: vf */
    public void mo46221vf(final C7088k c7088k) {
        final int iM54514l = C11136po.m54514l(c7088k);
        C8075y.m36202i(new AbstractRunnableC10183mj("PreloadStrategyRecovery-onShow") { // from class: com.byazt.qvi.t.5
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                C11079i c11079iM54043vf = C11079i.m54043vf(C9678t.this.f43382t);
                StringBuilder sb = new StringBuilder();
                sb.append(iM54514l);
                c11079iM54043vf.m54054vf(sb.toString(), c7088k.m28420uz());
                System.currentTimeMillis();
            }
        });
    }

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: vf */
    public void mo46225vf(String str, C7088k c7088k) {
        C11079i.m54043vf(this.f43382t).m54054vf(str, c7088k.m28420uz());
    }

    /* JADX INFO: renamed from: com.byazt.qvi.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AE_TAR_LUFS, 77})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f43401a;

        /* JADX INFO: renamed from: vf */
        public String f43402vf;

        public vf(String str, String str2) {
            this.f43402vf = str;
            this.f43401a = str2;
        }
    }
}
