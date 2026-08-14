package com.byazt.p295cb;

import com.byazt.p347ei.DownloadModel;
import com.byazt.p359ez.AdDownloadModel;
import com.byazt.p432ie.C8278y;
import com.byazt.p526mq.C8962vf;
import com.byazt.p609ql.C9612i;
import com.byazt.p609ql.InterfaceC9609dt;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.cb.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2, 15})
public class C7324t {

    /* JADX INFO: renamed from: a */
    public static volatile C7324t f30907a = null;

    /* JADX INFO: renamed from: vf */
    public static String f30908vf = "t";

    /* JADX INFO: renamed from: t */
    public ConcurrentHashMap<Long, Runnable> f30909t;

    public C7324t() {
        this.f30909t = null;
        this.f30909t = new ConcurrentHashMap<>();
    }

    /* JADX INFO: renamed from: vf */
    public static C7324t m30845vf() {
        if (f30907a == null) {
            synchronized (C7324t.class) {
                try {
                    if (f30907a == null) {
                        f30907a = new C7324t();
                    }
                } finally {
                }
            }
        }
        return f30907a;
    }

    /* JADX INFO: renamed from: vf */
    public void m30850vf(C7319i c7319i, boolean z, int i, DownloadModel downloadModel) {
        if (downloadModel instanceof AdDownloadModel) {
            ((AdDownloadModel) downloadModel).setFunnelType(3);
        }
        long id = downloadModel.getId();
        if (i == 4) {
            if (!z) {
                m30846vf(id, false, 2);
                c7319i.m30753a(false);
                return;
            } else {
                m30846vf(id, true, 2);
                return;
            }
        }
        if (i == 5) {
            if (!z) {
                m30846vf(id, false, 1);
                c7319i.m30760t(false);
                return;
            } else {
                m30846vf(id, true, 1);
                return;
            }
        }
        if (i != 7) {
            return;
        }
        Runnable runnableRemove = this.f30909t.remove(Long.valueOf(id));
        if (z) {
            C8962vf.m41961vf().m41970vf(id, 1);
            m30846vf(id, true, 1);
        } else {
            if (runnableRemove != null) {
                C8278y.m37832vf().m37835a().post(runnableRemove);
            }
            m30846vf(id, false, 1);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m30846vf(long j, boolean z, int i) {
        C8962vf.m41961vf().m41973vf(j, z, i);
        if (z) {
            C7321l.m30809ot().mo30836vf(null, null, null, null, null, 3);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m30849vf(final C7319i c7319i, final int i, final DownloadModel downloadModel) {
        C9612i.m46050vf().m46053vf(new InterfaceC9609dt() { // from class: com.byazt.cb.t.1
            @Override // com.byazt.p609ql.InterfaceC9609dt
            /* JADX INFO: renamed from: vf */
            public void mo30851vf(boolean z) {
                C7324t.this.m30850vf(c7319i, z, i, downloadModel);
            }
        }, m30848a());
    }

    /* JADX INFO: renamed from: a */
    public long m30848a() {
        return C7321l.m30801g().optLong("quick_app_check_internal", 1200L);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m30847vf(DownloadInfo downloadInfo) {
        return downloadInfo == null || downloadInfo.getStatus() == 0 || downloadInfo.getStatus() == -4;
    }
}
