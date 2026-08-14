package com.byazt.gmr;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.p256af.C6969vf;
import com.byazt.p271az.C7063c;
import com.byazt.p271az.C7071dt;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7119w;
import com.byazt.p278bf.C7172g;
import com.byazt.p285bo.AbstractC7257a;
import com.byazt.p285bo.AbstractC7258dt;
import com.byazt.p285bo.AbstractC7261vf;
import com.byazt.p347ei.DownloadStatusChangeListener;
import com.byazt.p399gv.C8075y;
import com.byazt.p480kh.AbstractC8614vf;
import com.byazt.p480kh.C8610a;
import com.byazt.p480kh.C8611dt;
import com.byazt.p480kh.C8612i;
import com.byazt.p480kh.C8613t;
import com.byazt.p500lg.C8785a;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8820mg;
import com.byazt.p562oh.C9289dt;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p608qk.InterfaceC9607vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p759wz.C10635y;
import com.byazt.p817zn.C11139r;
import com.byazt.rzt.C9870t;
import com.byazt.uwb.InterfaceC10281mj;
import com.byazt.wuu.C10556t;
import com.byazt.yej.InterfaceC10902a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.gmr.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_PEAK, 16})
public abstract class AbstractC8004vf implements InterfaceC9607vf {

    /* JADX INFO: renamed from: a */
    public Map<String, Object> f34580a;

    /* JADX INFO: renamed from: dt */
    public String f34581dt;

    /* JADX INFO: renamed from: g */
    public DownloadStatusChangeListener f34583g;

    /* JADX INFO: renamed from: h */
    public volatile boolean f34584h;

    /* JADX INFO: renamed from: i */
    public C8613t f34585i;

    /* JADX INFO: renamed from: l */
    public C7063c f34587l;

    /* JADX INFO: renamed from: lg */
    public InterfaceC9607vf f34588lg;

    /* JADX INFO: renamed from: mj */
    public boolean f34589mj;

    /* JADX INFO: renamed from: t */
    public Context f34590t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC10281mj f34591vf;

    /* JADX INFO: renamed from: w */
    public String f34592w;

    /* JADX INFO: renamed from: z */
    public boolean f34594z;

    /* JADX INFO: renamed from: y */
    public volatile boolean f34593y = false;

    /* JADX INFO: renamed from: ju */
    public int f34586ju = 0;

    /* JADX INFO: renamed from: fo */
    public Function<SparseArray<Object>, Object> f34582fo = C9420y.m44864qa().m44927po();

    /* JADX INFO: renamed from: i */
    public abstract AbstractC7261vf mo35724i(Map<String, Object> map);

    /* JADX INFO: renamed from: t */
    public abstract boolean mo35725t(int i);

    /* JADX INFO: renamed from: vf */
    public abstract AbstractC7258dt mo35726vf(Map<String, Object> map, C11139r<String, Object> c11139r);

    @Override // com.byazt.p608qk.InterfaceC9607vf
    /* JADX INFO: renamed from: vf */
    public boolean mo35721vf(Map<String, Object> map) {
        if (!m35799vf()) {
            C10556t.m51587vf(this.f34580a, C8785a.f38985dt);
            return false;
        }
        return m35790a(map);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m35799vf() {
        return (this.f34591vf == null || m35787a() == null || this.f34590t == null || this.f34582fo == null || TextUtils.isEmpty(this.f34592w) || TextUtils.isEmpty(this.f34581dt) || this.f34585i == null) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m35790a(Map<String, Object> map) {
        if (this.f34591vf.mo28113B_()) {
            C10556t.m51587vf(this.f34580a, C8785a.f38986i);
            return false;
        }
        if (TextUtils.isEmpty(this.f34592w)) {
            C10556t.m51587vf(this.f34580a, C8785a.f38986i);
            return false;
        }
        if (C8816jq.m41020t(this.f34590t) == 0) {
            try {
                C8820mg.m41054vf(this.f34590t, "\"无网络，请稍后再试\"", 0);
            } catch (Exception unused) {
            }
            return true;
        }
        m35785w(map);
        return true;
    }

    /* JADX INFO: renamed from: w */
    private void m35785w(Map<String, Object> map) {
        int iM35774dt = m35774dt(map);
        C6969vf.m26640vf(m35777t(), mo35725t(iM35774dt) ? 1 : 2);
        m35798vf(this.f34584h, iM35774dt);
        if (this.f34590t == null || TextUtils.isEmpty(this.f34592w) || !m35775mj(map)) {
            return;
        }
        this.f34585i.m39927vf(m35788a(iM35774dt), this.f34591vf);
        C11139r<String, Object> c11139rM54614vf = new C11139r().m54614vf("downloadUrl", this.f34592w);
        c11139rM54614vf.put("is_feed_register_direct_download", map.get("is_feed_register_direct_download"));
        c11139rM54614vf.put("download_manager_hash_code", map.get("download_manager_hash_code"));
        c11139rM54614vf.put("has_show_dl_factors", map.get("has_show_dl_factors"));
        c11139rM54614vf.put("activity", map.get("activity"));
        c11139rM54614vf.put("open_market_in_app", Boolean.valueOf(C7063c.m27638tn(m35787a())));
        AbstractC7261vf abstractC7261vfMo35724i = mo35724i(c11139rM54614vf);
        if (abstractC7261vfMo35724i == null || m35800vf((C7071dt) null, abstractC7261vfMo35724i, c11139rM54614vf)) {
            return;
        }
        m35798vf(true, iM35774dt);
        m35783vf(c11139rM54614vf, abstractC7261vfMo35724i);
    }

    /* JADX INFO: renamed from: mj */
    private boolean m35775mj(Map<String, Object> map) {
        if (this.f34582fo == null) {
            return true;
        }
        C7063c c7063c = this.f34587l;
        if (c7063c != null && c7063c.m27648mj() == 1) {
            return true;
        }
        if (C9390c.m44357a().m52373rx()) {
            String str = "已下载%d%%，可在通知栏暂停或取消";
            try {
                DownloadStatusChangeListener downloadStatusChangeListener = this.f34583g;
                if (downloadStatusChangeListener instanceof AbstractC7257a) {
                    str = String.format("已下载%d%%，可在通知栏暂停或取消", Integer.valueOf(((AbstractC7257a) downloadStatusChangeListener).getCurrentPercent()));
                }
            } catch (Exception unused) {
            }
            return m35784vf(map, str, true);
        }
        C7063c c7063c2 = this.f34587l;
        if (c7063c2 != null && c7063c2.m27647i()) {
            return true;
        }
        InterfaceC10281mj interfaceC10281mj = this.f34591vf;
        if (interfaceC10281mj instanceof C7088k) {
            C10635y.m51836a((C7088k) interfaceC10281mj, "bdc");
        } else {
            C10635y.m51836a(null, "bdc");
        }
        return m35784vf(map, "应用正在下载...", false);
    }

    /* JADX INFO: renamed from: vf */
    private boolean m35784vf(Map<String, Object> map, final String str, final boolean z) {
        Object objApply = this.f34582fo.apply(C9289dt.m43885vf().m43888vf(6).m43890vf(Boolean.class).m43889vf(0, new C11139r().m54614vf("hashCode", Integer.valueOf(m35774dt(map))).m54614vf("downloadUrl", this.f34592w)).m43887a());
        if (objApply == null || !((Boolean) objApply).booleanValue()) {
            return true;
        }
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.gmr.vf.1
            @Override // java.lang.Runnable
            public void run() {
                if (z) {
                    C8820mg.m41050a(AbstractC8004vf.this.f34590t, str, 0, 17, 0, 0);
                } else {
                    C8820mg.m41054vf(AbstractC8004vf.this.f34590t, str, 0);
                }
            }
        });
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m35800vf(C7071dt c7071dt, final AbstractC7261vf abstractC7261vf, final Map<String, Object> map) {
        boolean zM51592vf = C10556t.m51592vf(map);
        boolean zM51558a = C10556t.m51558a(map);
        final int iM35774dt = m35774dt(map);
        if (!this.f34585i.m39920dt(zM51592vf || zM51558a)) {
            return false;
        }
        InterfaceC9607vf interfaceC9607vf = this.f34588lg;
        if (interfaceC9607vf != null && interfaceC9607vf.mo35721vf(new HashMap())) {
            return true;
        }
        this.f34585i.m39925vf(c7071dt, this.f34581dt, this.f34592w, new InterfaceC10902a() { // from class: com.byazt.gmr.vf.2
            @Override // com.byazt.yej.InterfaceC10902a
            /* JADX INFO: renamed from: vf */
            public void mo35801vf() {
                if (AbstractC8004vf.this.mo35725t(iM35774dt)) {
                    AbstractC8004vf.this.m35798vf(true, iM35774dt);
                    AbstractC8004vf.this.m35783vf((Map<String, Object>) map, abstractC7261vf);
                } else {
                    AbstractC8004vf.this.m35794vf(abstractC7261vf, map);
                }
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public void m35798vf(boolean z, int i) {
        if (mo35725t(i)) {
            C9870t.m47437vf(z, C9870t.m47424vf(this.f34591vf, this.f34589mj), i);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m35797vf(boolean z) {
        this.f34593y = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m35795vf(DownloadStatusChangeListener downloadStatusChangeListener) {
        this.f34583g = downloadStatusChangeListener;
    }

    /* JADX INFO: renamed from: vf */
    public void m35793vf(C7063c c7063c) {
        this.f34587l = c7063c;
    }

    /* JADX INFO: renamed from: vf */
    public void m35792vf(int i) {
        this.f34586ju = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m35796vf(InterfaceC9607vf interfaceC9607vf) {
        this.f34588lg = interfaceC9607vf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m35783vf(final Map<String, Object> map, final AbstractC7261vf abstractC7261vf) {
        C7172g.m29380vf(new Runnable() { // from class: com.byazt.gmr.vf.3
            @Override // java.lang.Runnable
            public void run() {
                AbstractC8004vf.this.m35794vf(abstractC7261vf, map);
            }
        }, this.f34591vf);
        this.f34584h = false;
    }

    /* JADX INFO: renamed from: vf */
    public void m35794vf(AbstractC7261vf abstractC7261vf, Map<String, Object> map) {
        try {
            m35787a().m28176dt(true);
            if (abstractC7261vf == null) {
                m35786y(map);
                this.f34584h = false;
            } else {
                m35772a(abstractC7261vf, map);
                this.f34584h = false;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m35772a(AbstractC7261vf abstractC7261vf, Map<String, Object> map) {
        if (this.f34582fo == null) {
            return;
        }
        C11139r<String, Object> c11139rM54615vf = new C11139r().m54614vf("itemClickListener", null).m54614vf("downloadButtonClickListener", abstractC7261vf).m54614vf("hashCode", Integer.valueOf(m35774dt(map))).m54615vf(map);
        c11139rM54615vf.put("itemClickListener", mo35726vf(map, c11139rM54615vf));
        this.f34582fo.apply(C9289dt.m43885vf().m43888vf(17).m43890vf(Void.class).m43889vf(0, c11139rM54615vf).m43887a());
    }

    /* JADX INFO: renamed from: y */
    private void m35786y(Map<String, Object> map) {
        if (this.f34582fo != null) {
            int iM35774dt = m35774dt(map);
            if (map != null) {
                map.put("hashCode", Integer.valueOf(iM35774dt));
            }
            this.f34582fo.apply(C9289dt.m43885vf().m43888vf(16).m43890vf(Void.class).m43889vf(0, map).m43887a());
        }
    }

    /* JADX INFO: renamed from: a */
    public AbstractC8614vf m35788a(int i) {
        if (mo35725t(i)) {
            return new C8612i();
        }
        if (this.f34593y) {
            return new C8611dt();
        }
        return new C8610a();
    }

    /* JADX INFO: renamed from: t */
    public void m35791t(final Map<String, Object> map) {
        int i = this.f34586ju;
        if (i == 1) {
            C6969vf.m26632dt(m35777t(), 2);
            C10635y.m51851vf(C9390c.getContext(), m35787a(), "uchain_1");
            C10556t.m51587vf(this.f34580a, C8785a.f38985dt);
        } else if (i == 2) {
            C10182i.m49719a(new AbstractRunnableC10183mj("tt_download_check") { // from class: com.byazt.gmr.vf.4
                @Override // java.lang.Runnable
                public void run() {
                    C7071dt c7071dtMo44450vf = C9390c.m44358vf().mo44450vf(AbstractC8004vf.this.m35787a(), AbstractC8004vf.this.f34592w);
                    if (c7071dtMo44450vf == null || !c7071dtMo44450vf.m27772mj()) {
                        C6969vf.m26632dt(AbstractC8004vf.this.m35777t(), 2);
                        C10556t.m51587vf(AbstractC8004vf.this.f34580a, C8785a.f38985dt);
                        C10635y.m51851vf(C9390c.getContext(), AbstractC8004vf.this.m35787a(), "uchain_2");
                    } else {
                        AbstractC8004vf abstractC8004vf = AbstractC8004vf.this;
                        if (abstractC8004vf.f34594z) {
                            abstractC8004vf.m35771a(c7071dtMo44450vf, (Map<String, Object>) map);
                        }
                        AbstractC8004vf.this.m35779vf(c7071dtMo44450vf, (Map<String, Object>) map);
                    }
                }
            });
        } else {
            m35779vf((C7071dt) null, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m35779vf(C7071dt c7071dt, Map<String, Object> map) {
        m35794vf(m35776t(c7071dt, map), map);
    }

    /* JADX INFO: renamed from: a */
    public void m35789a(boolean z) {
        this.f34589mj = z;
    }

    /* JADX INFO: renamed from: dt */
    public static int m35774dt(Map<String, Object> map) {
        if (map == null) {
            return 0;
        }
        Object obj = map.get("download_manager_hash_code");
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m35771a(C7071dt c7071dt, Map<String, Object> map) {
        C7119w c7119wM51847vf = C10635y.m51847vf(c7071dt.m27778y());
        C7119w c7119wMo28259jq = this.f34591vf.mo28259jq();
        if (c7119wMo28259jq == null) {
            m35787a().m28460vf(c7119wM51847vf);
        } else {
            if (c7119wM51847vf != null) {
                c7119wMo28259jq.m28930fo(c7119wM51847vf.m28933h());
                c7119wMo28259jq.m28925a(c7119wM51847vf.m28934i());
                c7119wMo28259jq.m28928dt(c7119wM51847vf.m28938mj());
                c7119wMo28259jq.m28926a(c7119wM51847vf.m28937l());
                c7119wMo28259jq.m28935i(c7119wM51847vf.m28949y());
                c7119wMo28259jq.m28932g(c7119wM51847vf.m28936ju());
                c7119wMo28259jq.m28941t(c7119wM51847vf.m28947w());
                c7119wMo28259jq.m28948w(c7119wM51847vf.m28931g());
                c7119wMo28259jq.m28939mj(c7119wM51847vf.m28929fo());
                c7119wMo28259jq.m28950y(c7119wM51847vf.m28951z());
            }
            c7119wM51847vf = c7119wMo28259jq;
        }
        if (c7119wM51847vf != null) {
            m35782vf(c7119wM51847vf.m28947w(), c7119wM51847vf.m28933h(), c7119wM51847vf.m28936ju(), map);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m35782vf(String str, String str2, String str3, Map<String, Object> map) {
        if (this.f34582fo == null) {
            return;
        }
        this.f34582fo.apply(C9289dt.m43885vf().m43888vf(24).m43890vf(Boolean.class).m43889vf(0, new C11139r().m54614vf("appIcon", str).m54614vf("appName", str2).m54614vf("hashCode", Integer.valueOf(m35774dt(map))).m54614vf("packageName", str3)).m43887a());
    }

    /* JADX INFO: renamed from: t */
    private AbstractC7261vf m35776t(final C7071dt c7071dt, final Map<String, Object> map) {
        return new AbstractC7261vf() { // from class: com.byazt.gmr.vf.5
            @Override // com.byazt.p756ww.IDownloadButtonClickListener
            public void handleMarketFailedComplianceDialog() {
            }

            @Override // com.byazt.p756ww.IDownloadButtonClickListener
            public void handleComplianceDialog(boolean z) {
                if (z && AbstractC8004vf.this.m35800vf(c7071dt, (AbstractC7261vf) null, map)) {
                    return;
                }
                AbstractC8004vf.this.m35794vf((AbstractC7261vf) null, map);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public C7088k m35787a() {
        return C10556t.m51574vf(this.f34591vf, this.f34580a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public String m35777t() {
        if (m35787a() == null) {
            return null;
        }
        return m35787a().m28347pw();
    }
}
