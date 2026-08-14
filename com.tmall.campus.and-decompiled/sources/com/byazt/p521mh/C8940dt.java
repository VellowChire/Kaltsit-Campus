package com.byazt.p521mh;

import com.byazt.p521mh.C8939a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.mh.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1737, 71})
public class C8940dt implements InterfaceC8942vf {

    /* JADX INFO: renamed from: vf */
    public final ConcurrentHashMap<Integer, InterfaceC8942vf> f39661vf = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: vf */
    public void m41804vf(InterfaceC8942vf interfaceC8942vf) {
        if (interfaceC8942vf != null) {
            this.f39661vf.put(Integer.valueOf(interfaceC8942vf.hashCode()), interfaceC8942vf);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m41803a() {
        if (this.f39661vf.isEmpty()) {
            return;
        }
        this.f39661vf.clear();
    }

    @Override // com.byazt.p521mh.InterfaceC8942vf
    /* JADX INFO: renamed from: vf */
    public void mo29633vf() {
        Iterator<Map.Entry<Integer, InterfaceC8942vf>> it = this.f39661vf.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, InterfaceC8942vf> next = it.next();
            if (next == null) {
                it.remove();
            } else {
                new C8939a.vf().m41800vf(next.getValue()).m41801vf("onIdle").m41802vf();
            }
        }
    }

    @Override // com.byazt.p521mh.InterfaceC8942vf
    /* JADX INFO: renamed from: vf */
    public void mo29634vf(long j, long j2, String str, String str2) {
        Iterator<Map.Entry<Integer, InterfaceC8942vf>> it = this.f39661vf.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, InterfaceC8942vf> next = it.next();
            if (next == null) {
                it.remove();
            } else {
                new C8939a.vf().m41800vf(next.getValue()).m41801vf("onDownloadActive").m41799vf(j).m41796a(j2).m41797a(str).m41798t(str2).m41802vf();
            }
        }
    }

    @Override // com.byazt.p521mh.InterfaceC8942vf
    /* JADX INFO: renamed from: a */
    public void mo29631a(long j, long j2, String str, String str2) {
        Iterator<Map.Entry<Integer, InterfaceC8942vf>> it = this.f39661vf.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, InterfaceC8942vf> next = it.next();
            if (next == null) {
                it.remove();
            } else {
                new C8939a.vf().m41800vf(next.getValue()).m41801vf("onDownloadPaused").m41799vf(j).m41796a(j2).m41797a(str).m41798t(str2).m41802vf();
            }
        }
    }

    @Override // com.byazt.p521mh.InterfaceC8942vf
    /* JADX INFO: renamed from: t */
    public void mo29632t(long j, long j2, String str, String str2) {
        Iterator<Map.Entry<Integer, InterfaceC8942vf>> it = this.f39661vf.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, InterfaceC8942vf> next = it.next();
            if (next == null) {
                it.remove();
            } else {
                new C8939a.vf().m41800vf(next.getValue()).m41801vf("onDownloadFailed").m41799vf(j).m41796a(j2).m41797a(str).m41798t(str2).m41802vf();
            }
        }
    }

    @Override // com.byazt.p521mh.InterfaceC8942vf
    /* JADX INFO: renamed from: vf */
    public void mo29636vf(String str, String str2) {
        Iterator<Map.Entry<Integer, InterfaceC8942vf>> it = this.f39661vf.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, InterfaceC8942vf> next = it.next();
            if (next == null) {
                it.remove();
            } else {
                next.getValue().mo29636vf(str, str2);
                new C8939a.vf().m41800vf(next.getValue()).m41801vf("onInstalled").m41797a(str).m41798t(str2).m41802vf();
            }
        }
    }

    @Override // com.byazt.p521mh.InterfaceC8942vf
    /* JADX INFO: renamed from: vf */
    public void mo29635vf(long j, String str, String str2) {
        Iterator<Map.Entry<Integer, InterfaceC8942vf>> it = this.f39661vf.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, InterfaceC8942vf> next = it.next();
            if (next == null) {
                it.remove();
            } else {
                new C8939a.vf().m41800vf(next.getValue()).m41801vf("onDownloadFinished").m41799vf(j).m41797a(str).m41798t(str2).m41802vf();
            }
        }
    }
}
