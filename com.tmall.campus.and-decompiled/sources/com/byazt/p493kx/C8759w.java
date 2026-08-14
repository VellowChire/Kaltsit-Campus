package com.byazt.p493kx;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.fastjson.asm.Opcodes;
import com.byazt.p347ei.C7634dt;
import com.byazt.p347ei.C7635t;
import com.byazt.p347ei.DownloadController;
import com.byazt.p347ei.DownloadEventConfig;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p359ez.AdDownloadModel;
import com.byazt.p390gk.C7985t;
import com.byazt.p432ie.C8273i;
import com.byazt.p498ld.C8782a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p533my.C9031ju;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kx.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, Opcodes.IAND, 80})
public class C8759w {

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap<Long, DownloadModel> f38874a;

    /* JADX INFO: renamed from: dt */
    public final ConcurrentHashMap<Long, DownloadController> f38875dt;

    /* JADX INFO: renamed from: i */
    public final ConcurrentHashMap<Long, C8782a> f38876i;

    /* JADX INFO: renamed from: t */
    public final ConcurrentHashMap<Long, DownloadEventConfig> f38877t;

    /* JADX INFO: renamed from: vf */
    public volatile boolean f38878vf;

    /* JADX INFO: renamed from: com.byazt.kx.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, Opcodes.IAND, 480})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static C8759w f38880vf = new C8759w();
    }

    /* JADX INFO: renamed from: vf */
    public static C8759w m40707vf() {
        return vf.f38880vf;
    }

    private C8759w() {
        this.f38878vf = false;
        this.f38874a = new ConcurrentHashMap<>();
        this.f38877t = new ConcurrentHashMap<>();
        this.f38875dt = new ConcurrentHashMap<>();
        this.f38876i = new ConcurrentHashMap<>();
    }

    /* JADX INFO: renamed from: a */
    public void m40712a() {
        C8273i.m37763vf().m37773vf(new Runnable() { // from class: com.byazt.kx.w.1
            @Override // java.lang.Runnable
            public void run() {
                if (C8759w.this.f38878vf) {
                    return;
                }
                synchronized (C8759w.class) {
                    try {
                        if (!C8759w.this.f38878vf) {
                            C8759w.this.f38876i.putAll(C8754g.m40667vf().m40668a());
                            C8759w.this.f38878vf = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }, true);
    }

    /* JADX INFO: renamed from: vf */
    public void m40725vf(DownloadModel downloadModel) {
        if (downloadModel != null) {
            this.f38874a.put(Long.valueOf(downloadModel.getId()), downloadModel);
            if (downloadModel.getDeepLink() != null) {
                downloadModel.getDeepLink().setId(downloadModel.getId());
                downloadModel.getDeepLink().setPackageName(downloadModel.getPackageName());
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m40724vf(long j, DownloadEventConfig downloadEventConfig) {
        if (downloadEventConfig != null) {
            this.f38877t.put(Long.valueOf(j), downloadEventConfig);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m40723vf(long j, DownloadController downloadController) {
        if (downloadController != null) {
            this.f38875dt.put(Long.valueOf(j), downloadController);
        }
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m40726vf(C8782a c8782a) {
        if (c8782a == null) {
            return;
        }
        this.f38876i.put(Long.valueOf(c8782a.mo40673a()), c8782a);
        C8754g.m40667vf().m40669vf(c8782a);
    }

    /* JADX INFO: renamed from: vf */
    public DownloadModel m40718vf(long j) {
        return this.f38874a.get(Long.valueOf(j));
    }

    /* JADX INFO: renamed from: a */
    public DownloadEventConfig m40710a(long j) {
        return this.f38877t.get(Long.valueOf(j));
    }

    /* JADX INFO: renamed from: t */
    public DownloadController m40716t(long j) {
        return this.f38875dt.get(Long.valueOf(j));
    }

    /* JADX INFO: renamed from: dt */
    public C8782a m40714dt(long j) {
        return this.f38876i.get(Long.valueOf(j));
    }

    /* JADX INFO: renamed from: t */
    public ConcurrentHashMap<Long, C8782a> m40717t() {
        return this.f38876i;
    }

    /* JADX INFO: renamed from: vf */
    public C8782a m40721vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (C8782a c8782a : this.f38876i.values()) {
            if (c8782a != null && str.equals(c8782a.mo40682i())) {
                return c8782a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public C8782a m40711a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (C8782a c8782a : this.f38876i.values()) {
            if (c8782a != null && str.equals(c8782a.mo40694vf())) {
                return c8782a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public C8782a m40720vf(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return null;
        }
        for (C8782a c8782a : this.f38876i.values()) {
            if (c8782a != null && c8782a.mo40693tn() == downloadInfo.getId()) {
                return c8782a;
            }
        }
        if (!TextUtils.isEmpty(downloadInfo.getExtra())) {
            try {
                long jM42407vf = C9031ju.m42407vf(new JSONObject(downloadInfo.getExtra()), "extra");
                if (jM42407vf != 0) {
                    for (C8782a c8782a2 : this.f38876i.values()) {
                        if (c8782a2 != null && c8782a2.mo40673a() == jM42407vf) {
                            return c8782a2;
                        }
                    }
                    C7985t.m35686vf().m35690vf("getNativeModelByInfo");
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        for (C8782a c8782a3 : this.f38876i.values()) {
            if (c8782a3 != null && TextUtils.equals(c8782a3.mo40694vf(), downloadInfo.getUrl())) {
                return c8782a3;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public C8782a m40719vf(int i) {
        for (C8782a c8782a : this.f38876i.values()) {
            if (c8782a != null && c8782a.mo40693tn() == i) {
                return c8782a;
            }
        }
        return null;
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public C8755i m40715i(long j) {
        C8755i c8755i = new C8755i();
        c8755i.f38853vf = j;
        c8755i.f38849a = m40718vf(j);
        DownloadEventConfig downloadEventConfigM40710a = m40710a(j);
        c8755i.f38852t = downloadEventConfigM40710a;
        if (downloadEventConfigM40710a == null) {
            c8755i.f38852t = new C7634dt();
        }
        DownloadController downloadControllerM40716t = m40716t(j);
        c8755i.f38850dt = downloadControllerM40716t;
        if (downloadControllerM40716t == null) {
            c8755i.f38850dt = new C7635t();
        }
        return c8755i;
    }

    /* JADX INFO: renamed from: w */
    public void m40728w(long j) {
        this.f38874a.remove(Long.valueOf(j));
        this.f38877t.remove(Long.valueOf(j));
        this.f38875dt.remove(Long.valueOf(j));
    }

    @NonNull
    /* JADX INFO: renamed from: vf */
    public Map<Long, C8782a> m40722vf(String str, String str2) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            for (C8782a c8782a : this.f38876i.values()) {
                if (c8782a != null && TextUtils.equals(c8782a.mo40694vf(), str)) {
                    c8782a.m40781a(str2);
                    map.put(Long.valueOf(c8782a.mo40673a()), c8782a);
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public void m40713a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        for (DownloadModel downloadModel : this.f38874a.values()) {
            if ((downloadModel instanceof AdDownloadModel) && TextUtils.equals(downloadModel.getDownloadUrl(), str)) {
                ((AdDownloadModel) downloadModel).setPackageName(str2);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m40727vf(List<Long> list) {
        try {
            ArrayList arrayList = new ArrayList();
            for (Long l : list) {
                arrayList.add(String.valueOf(l.longValue()));
                this.f38876i.remove(l);
            }
            C8754g.m40667vf().m40671vf((List<String>) arrayList);
        } catch (Throwable th) {
            throw th;
        }
    }
}
