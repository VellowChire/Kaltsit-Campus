package com.byazt.p417hp;

import android.os.Bundle;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4556f;
import com.byazt.p271az.C7058a;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7101oi;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7118vf;
import com.byazt.p271az.C7125y;
import com.byazt.p309cr.C7415t;
import com.byazt.p364fe.C7762a;
import com.byazt.p399gv.C8070l;
import com.byazt.p399gv.C8075y;
import com.byazt.p427hz.C8196w;
import com.byazt.p468js.C8567dt;
import com.byazt.p539nd.C9122a;
import com.byazt.p539nd.InterfaceC9124i;
import com.byazt.p539nd.InterfaceC9125mj;
import com.byazt.p539nd.InterfaceC9126t;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9416vf;
import com.byazt.p611qp.InterfaceC9635fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p722vm.AbstractC10343vf;
import com.byazt.p817zn.C11136po;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.hp.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 100, 63})
public abstract class AbstractC8142a<V> extends AbstractC10343vf<V> {

    /* JADX INFO: renamed from: vf */
    public C9122a f35375vf;

    /* JADX INFO: renamed from: com.byazt.hp.a$vf */
    public interface vf<V> {
        /* JADX INFO: renamed from: vf */
        void mo36759vf(V v);
    }

    /* JADX INFO: renamed from: vf */
    public abstract void mo32395vf(C7762a c7762a, List<C7088k> list, vf<V> vfVar);

    /* JADX INFO: renamed from: vf */
    public abstract void mo32396vf(C7762a c7762a, List<C7088k> list, V v);

    @Override // com.byazt.p722vm.AbstractC10343vf
    /* JADX INFO: renamed from: vf */
    public boolean mo36758vf(C7762a c7762a, List<C7088k> list) {
        return true;
    }

    public AbstractC8142a(C9122a c9122a) {
        this.f35375vf = c9122a;
    }

    @Override // com.byazt.p722vm.AbstractC10343vf
    /* JADX INFO: renamed from: vf */
    public void mo36756vf(C7762a c7762a, int i, String str, C7058a c7058a) {
        c7058a.m27567vf(i);
        C7058a.m27551vf(c7058a);
    }

    @Override // com.byazt.p722vm.AbstractC10343vf
    /* JADX INFO: renamed from: vf */
    public void mo36753vf(int i, C7118vf c7118vf, C7058a c7058a, C7101oi c7101oi, C7762a c7762a, InterfaceC9124i<V> interfaceC9124i, InterfaceC9125mj interfaceC9125mj) {
        if (c7118vf.m28914a() == null || c7118vf.m28914a().isEmpty()) {
            if (interfaceC9125mj != null) {
                interfaceC9125mj.mo42882vf(-3);
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (c7118vf.m28914a().size() > 1) {
            if (C7125y.m29028vf(i).m29092vf("mix_ad", new C7125y.a.vf().m29043vf(c7762a).m29042vf(c7118vf.m28914a().get(0)).m29046vf())) {
                C9416vf.m44831vf(c7118vf.m28914a());
                arrayList.add(c7118vf.m28914a().get(0));
            } else {
                arrayList.addAll(c7118vf.m28914a());
            }
        } else {
            arrayList.addAll(c7118vf.m28914a());
        }
        for (C7088k c7088k : arrayList) {
            if (c7088k.m28231hb()) {
                if (c7088k.m28411ty() <= 0) {
                    c7088k.m28237i((System.currentTimeMillis() + 10500000) / 1000);
                }
                c7088k.m28380sh(102);
                mo36754vf(i, c7762a, c7088k);
            }
        }
        if (arrayList.isEmpty()) {
            if (interfaceC9125mj != null) {
                interfaceC9125mj.mo42882vf(-4);
            }
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong(C4556f.f11233a, c7101oi.f29432g);
            bundle.putBoolean("is_second_page_ad", c7101oi.f29429cz > 0);
            mo36755vf(i, arrayList, c7762a, interfaceC9124i, bundle, interfaceC9125mj);
        }
    }

    @Override // com.byazt.p722vm.AbstractC10343vf
    /* JADX INFO: renamed from: vf */
    public void mo36755vf(final int i, final List<C7088k> list, final C7762a c7762a, final InterfaceC9124i<V> interfaceC9124i, final Bundle bundle, final InterfaceC9125mj interfaceC9125mj) {
        boolean z = bundle.getBoolean("is_cache", false);
        Iterator<C7088k> it = list.iterator();
        while (it.hasNext()) {
            it.next().m28205fo(z);
        }
        mo32395vf(c7762a, list, (vf) new vf<V>() { // from class: com.byazt.hp.a.1
            @Override // com.byazt.p417hp.AbstractC8142a.vf
            /* JADX INFO: renamed from: vf */
            public void mo36759vf(V v) {
                InterfaceC9126t interfaceC9126tM36751vf = AbstractC8142a.this.m36751vf(i, c7762a, v, (List<C7088k>) list, bundle, interfaceC9124i);
                InterfaceC9125mj interfaceC9125mj2 = interfaceC9125mj;
                if (interfaceC9125mj2 != null) {
                    interfaceC9125mj2.mo42883vf(interfaceC9126tM36751vf);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public InterfaceC9126t m36751vf(final int i, final C7762a c7762a, final V v, final List<C7088k> list, Bundle bundle, final InterfaceC9124i<V> interfaceC9124i) {
        final long j = bundle.getLong(C4556f.f11233a);
        final boolean z = bundle.getBoolean("is_cache");
        final boolean z2 = bundle.getBoolean("is_second_page_ad", false);
        Iterator<C7088k> it = list.iterator();
        while (it.hasNext()) {
            it.next().m28192fa().m27611a();
        }
        final C7088k c7088k = list.get(0);
        return new InterfaceC9126t() { // from class: com.byazt.hp.a.2

            /* JADX INFO: renamed from: z */
            public final AtomicBoolean f35393z = new AtomicBoolean(false);

            @Override // com.byazt.p539nd.InterfaceC9126t
            /* JADX INFO: renamed from: a */
            public void mo36760a() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.byazt.p539nd.InterfaceC9126t
            /* JADX INFO: renamed from: vf */
            public void mo36762vf() {
                if (!z2) {
                    AbstractC8142a.this.mo32396vf(c7762a, (List<C7088k>) list, v);
                }
                C8567dt.m39451a(c7088k, C11136po.m54471a(i), j);
                InterfaceC9124i interfaceC9124i2 = interfaceC9124i;
                if (interfaceC9124i2 != null) {
                    interfaceC9124i2.mo36810vf(v, z, c7088k);
                }
            }

            @Override // com.byazt.p539nd.InterfaceC9126t
            /* JADX INFO: renamed from: t */
            public void mo36761t() {
                if (this.f35393z.compareAndSet(false, true)) {
                    AbstractC8142a.this.m36757vf(z, c7762a, list);
                }
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public void m36757vf(boolean z, C7762a c7762a, List<C7088k> list) {
        if (z) {
            C9122a c9122a = this.f35375vf;
            if (c9122a != null) {
                c9122a.m42852a().mo46217a(c7762a, list);
                return;
            }
            return;
        }
        C9122a c9122a2 = this.f35375vf;
        if (c9122a2 != null) {
            c9122a2.m42852a().mo46224vf(c7762a, list);
        }
    }

    @Override // com.byazt.p722vm.AbstractC10343vf
    /* JADX INFO: renamed from: vf */
    public void mo36754vf(final int i, C7762a c7762a, final C7088k c7088k) {
        C8075y.m36204vf(new AbstractRunnableC10183mj("preloadResOnMetaCreated") { // from class: com.byazt.hp.a.3
            @Override // java.lang.Runnable
            public void run() {
                if ((!C7088k.m28109vf(c7088k) || C8070l.m36175vf(c7088k)) && !TextUtils.isEmpty(C7104ox.m28725vf(c7088k))) {
                    if (C9390c.m44357a().m52248dt(String.valueOf(C11136po.m54514l(c7088k))) && C9390c.m44357a().m52402uz()) {
                        if (C7104ox.m28719lg(c7088k) != null) {
                            C7104ox.m28719lg(c7088k).setRewardVideoCachedType(1);
                        }
                        if (C7104ox.m28721qa(c7088k) != null) {
                            C7104ox.m28721qa(c7088k).setRewardVideoCachedType(1);
                        }
                        C8196w c8196wM28724vf = C7104ox.m28724vf(4, c7088k);
                        c8196wM28724vf.putExtra("material_meta", c7088k);
                        c8196wM28724vf.putExtra("ad_slot", Integer.valueOf(i));
                        C7415t.m31222vf(c8196wM28724vf, (InterfaceC9635fo.vf) null);
                    }
                }
            }
        });
    }
}
