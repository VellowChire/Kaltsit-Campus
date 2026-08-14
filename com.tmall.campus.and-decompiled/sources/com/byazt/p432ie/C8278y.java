package com.byazt.p432ie;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.byazt.p267at.InterfaceC7049vf;
import com.byazt.p295cb.C7319i;
import com.byazt.p295cb.C7321l;
import com.byazt.p295cb.C7326w;
import com.byazt.p295cb.InterfaceC7323mj;
import com.byazt.p347ei.DownloadController;
import com.byazt.p347ei.DownloadEventConfig;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p347ei.DownloadStatusChangeListener;
import com.byazt.p359ez.AdDownloadModel;
import com.byazt.p425hx.C8187vf;
import com.byazt.p513m.BaseException;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p756ww.IDownloadButtonClickListener;
import com.byazt.p756ww.OnItemClickListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.byazt.ie.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 894, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C8278y {

    /* JADX INFO: renamed from: vf */
    public static volatile C8278y f36418vf;

    /* JADX INFO: renamed from: w */
    public long f36423w;

    /* JADX INFO: renamed from: t */
    public final List<InterfaceC7323mj> f36422t = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: dt */
    public final Map<String, InterfaceC7323mj> f36420dt = new ConcurrentHashMap();

    /* JADX INFO: renamed from: i */
    public final CopyOnWriteArrayList<Object> f36421i = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: a */
    public final Handler f36419a = new Handler(Looper.getMainLooper());

    private C8278y() {
    }

    /* JADX INFO: renamed from: vf */
    public static C8278y m37832vf() {
        if (f36418vf == null) {
            synchronized (C8278y.class) {
                try {
                    if (f36418vf == null) {
                        f36418vf = new C8278y();
                    }
                } finally {
                }
            }
        }
        return f36418vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m37838vf(Context context, int i, DownloadStatusChangeListener downloadStatusChangeListener, DownloadModel downloadModel) {
        InterfaceC7323mj interfaceC7323mj;
        if (downloadModel == null || TextUtils.isEmpty(downloadModel.getDownloadUrl())) {
            return;
        }
        boolean z = C7321l.m30801g().optInt("filter_download_url_key", 0) == 1;
        String strM30859vf = C7326w.m30856vf().m30859vf(downloadModel.getDownloadUrl());
        if (z && !TextUtils.isEmpty(strM30859vf)) {
            interfaceC7323mj = this.f36420dt.get(strM30859vf);
            if (downloadModel instanceof AdDownloadModel) {
                AdDownloadModel adDownloadModel = (AdDownloadModel) downloadModel;
                if (TextUtils.isEmpty(adDownloadModel.getTaskKey())) {
                    adDownloadModel.setTaskKey(strM30859vf);
                }
            }
        } else {
            interfaceC7323mj = this.f36420dt.get(downloadModel.getDownloadUrl());
        }
        if (interfaceC7323mj != null) {
            interfaceC7323mj.mo30748a(context).mo30747a(i, downloadStatusChangeListener).mo30751a(downloadModel).mo30771vf();
            return;
        }
        if (this.f36422t.isEmpty()) {
            if (z) {
                if (!TextUtils.isEmpty(strM30859vf)) {
                    m37828a(context, i, downloadStatusChangeListener, downloadModel, strM30859vf);
                    return;
                }
                String strM30858vf = C7326w.m30856vf().m30858vf(downloadModel);
                if (!TextUtils.isEmpty(strM30858vf)) {
                    m37828a(context, i, downloadStatusChangeListener, downloadModel, strM30858vf);
                    if (downloadModel instanceof AdDownloadModel) {
                        AdDownloadModel adDownloadModel2 = (AdDownloadModel) downloadModel;
                        if (TextUtils.isEmpty(adDownloadModel2.getTaskKey())) {
                            adDownloadModel2.setTaskKey(strM30858vf);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            m37831t(context, i, downloadStatusChangeListener, downloadModel);
            return;
        }
        if (z) {
            if (!TextUtils.isEmpty(strM30859vf)) {
                m37834vf(context, i, downloadStatusChangeListener, downloadModel, strM30859vf);
                return;
            }
            String strM30858vf2 = C7326w.m30856vf().m30858vf(downloadModel);
            if (TextUtils.isEmpty(strM30858vf2)) {
                m37827a(context, i, downloadStatusChangeListener, downloadModel);
                return;
            }
            m37834vf(context, i, downloadStatusChangeListener, downloadModel, strM30858vf2);
            if (downloadModel instanceof AdDownloadModel) {
                AdDownloadModel adDownloadModel3 = (AdDownloadModel) downloadModel;
                if (TextUtils.isEmpty(adDownloadModel3.getTaskKey())) {
                    adDownloadModel3.setTaskKey(strM30858vf2);
                    return;
                }
                return;
            }
            return;
        }
        m37827a(context, i, downloadStatusChangeListener, downloadModel);
    }

    /* JADX INFO: renamed from: vf */
    public C7319i m37837vf(String str) {
        InterfaceC7323mj interfaceC7323mj;
        Map<String, InterfaceC7323mj> map = this.f36420dt;
        if (map != null && map.size() != 0 && !TextUtils.isEmpty(str)) {
            if (C7321l.m30801g().optInt("filter_download_url_key", 0) == 1) {
                interfaceC7323mj = this.f36420dt.get(C7326w.m30856vf().m30859vf(str));
            } else {
                interfaceC7323mj = this.f36420dt.get(str);
            }
            if (interfaceC7323mj instanceof C7319i) {
                return (C7319i) interfaceC7323mj;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m37827a(Context context, int i, DownloadStatusChangeListener downloadStatusChangeListener, DownloadModel downloadModel) {
        if (this.f36422t.size() <= 0) {
            m37831t(context, i, downloadStatusChangeListener, downloadModel);
            return;
        }
        InterfaceC7323mj interfaceC7323mjRemove = this.f36422t.remove(0);
        interfaceC7323mjRemove.mo30748a(context).mo30747a(i, downloadStatusChangeListener).mo30751a(downloadModel).mo30771vf();
        this.f36420dt.put(downloadModel.getDownloadUrl(), interfaceC7323mjRemove);
    }

    /* JADX INFO: renamed from: vf */
    private synchronized void m37834vf(Context context, int i, DownloadStatusChangeListener downloadStatusChangeListener, DownloadModel downloadModel, String str) {
        if (this.f36422t.size() <= 0) {
            m37828a(context, i, downloadStatusChangeListener, downloadModel, str);
            return;
        }
        InterfaceC7323mj interfaceC7323mjRemove = this.f36422t.remove(0);
        interfaceC7323mjRemove.mo30748a(context).mo30747a(i, downloadStatusChangeListener).mo30751a(downloadModel).mo30770vf(str).mo30771vf();
        this.f36420dt.put(str, interfaceC7323mjRemove);
        C7326w.m30856vf().m30860vf(str, downloadModel.getDownloadUrl());
    }

    /* JADX INFO: renamed from: t */
    private void m37831t(Context context, int i, DownloadStatusChangeListener downloadStatusChangeListener, DownloadModel downloadModel) {
        if (downloadModel == null) {
            return;
        }
        C7319i c7319i = new C7319i();
        c7319i.mo30748a(context).mo30747a(i, downloadStatusChangeListener).mo30751a(downloadModel).mo30771vf();
        this.f36420dt.put(downloadModel.getDownloadUrl(), c7319i);
    }

    /* JADX INFO: renamed from: a */
    private void m37828a(Context context, int i, DownloadStatusChangeListener downloadStatusChangeListener, DownloadModel downloadModel, String str) {
        if (downloadModel == null) {
            return;
        }
        C7319i c7319i = new C7319i();
        c7319i.mo30748a(context).mo30747a(i, downloadStatusChangeListener).mo30751a(downloadModel).mo30770vf(str).mo30771vf();
        this.f36420dt.put(str, c7319i);
        C7326w.m30856vf().m30860vf(str, downloadModel.getDownloadUrl());
    }

    /* JADX INFO: renamed from: vf */
    public void m37844vf(String str, int i) {
        InterfaceC7323mj interfaceC7323mj;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean z = C7321l.m30801g().optInt("filter_download_url_key", 0) == 1;
        String strM30859vf = C7326w.m30856vf().m30859vf(str);
        if (z && !TextUtils.isEmpty(strM30859vf)) {
            interfaceC7323mj = this.f36420dt.get(strM30859vf);
        } else {
            interfaceC7323mj = this.f36420dt.get(str);
        }
        if (interfaceC7323mj != null) {
            if (interfaceC7323mj.mo30775vf(i)) {
                this.f36422t.add(interfaceC7323mj);
                if (z && !TextUtils.isEmpty(strM30859vf)) {
                    this.f36420dt.remove(strM30859vf);
                    C7326w.m30856vf().m30857a(strM30859vf);
                } else {
                    this.f36420dt.remove(str);
                }
            }
            m37830t();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m37848vf(String str, boolean z) {
        InterfaceC7323mj interfaceC7323mj;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean z2 = C7321l.m30801g().optInt("filter_download_url_key", 0) == 1;
        String strM30859vf = C7326w.m30856vf().m30859vf(str);
        if (z2 && !TextUtils.isEmpty(strM30859vf)) {
            interfaceC7323mj = this.f36420dt.get(strM30859vf);
        } else {
            interfaceC7323mj = this.f36420dt.get(str);
        }
        if (interfaceC7323mj != null) {
            interfaceC7323mj.mo30773vf(z);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m37845vf(String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        m37847vf(str, j, i, downloadEventConfig, downloadController, null, null);
    }

    /* JADX INFO: renamed from: vf */
    public void m37846vf(String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController, IDownloadButtonClickListener iDownloadButtonClickListener) {
        m37847vf(str, j, i, downloadEventConfig, downloadController, null, iDownloadButtonClickListener);
    }

    /* JADX INFO: renamed from: vf */
    public void m37847vf(String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController, OnItemClickListener onItemClickListener, IDownloadButtonClickListener iDownloadButtonClickListener) {
        InterfaceC7323mj interfaceC7323mj;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean z = C7321l.m30801g().optInt("filter_download_url_key", 0) == 1;
        String strM30859vf = C7326w.m30856vf().m30859vf(str);
        if (z && !TextUtils.isEmpty(strM30859vf)) {
            interfaceC7323mj = this.f36420dt.get(strM30859vf);
        } else {
            interfaceC7323mj = this.f36420dt.get(str);
        }
        if (interfaceC7323mj != null) {
            interfaceC7323mj.mo30767vf(j).mo30750a(downloadEventConfig).mo30749a(downloadController).mo30769vf(onItemClickListener).mo30768vf(iDownloadButtonClickListener).mo30752a(i);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m37839vf(InterfaceC7049vf interfaceC7049vf) {
        if (interfaceC7049vf != null) {
            if (C8187vf.m37100t().m37111a("fix_listener_oom", false)) {
                this.f36421i.add(new SoftReference(interfaceC7049vf));
            } else {
                this.f36421i.add(interfaceC7049vf);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private void m37830t() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f36423w < 300000) {
            return;
        }
        this.f36423w = jCurrentTimeMillis;
        if (this.f36422t.isEmpty()) {
            return;
        }
        m37829dt();
    }

    /* JADX INFO: renamed from: dt */
    private void m37829dt() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        for (InterfaceC7323mj interfaceC7323mj : this.f36422t) {
            if (!interfaceC7323mj.mo30754a() && jCurrentTimeMillis - interfaceC7323mj.mo30755dt() > 300000) {
                interfaceC7323mj.mo30777y();
                arrayList.add(interfaceC7323mj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.f36422t.removeAll(arrayList);
    }

    /* JADX INFO: renamed from: vf */
    public void m37840vf(final DownloadModel downloadModel, @Nullable final DownloadController downloadController, @Nullable final DownloadEventConfig downloadEventConfig) {
        this.f36419a.post(new Runnable() { // from class: com.byazt.ie.y.1
            @Override // java.lang.Runnable
            public void run() {
                for (Object obj : C8278y.this.f36421i) {
                    if (!(obj instanceof InterfaceC7049vf) && (obj instanceof SoftReference)) {
                        SoftReference softReference = (SoftReference) obj;
                        if (softReference.get() instanceof InterfaceC7049vf) {
                            softReference.get();
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m37842vf(final DownloadInfo downloadInfo, final BaseException baseException, final String str) {
        this.f36419a.post(new Runnable() { // from class: com.byazt.ie.y.2
            @Override // java.lang.Runnable
            public void run() {
                for (Object obj : C8278y.this.f36421i) {
                    if (!(obj instanceof InterfaceC7049vf) && (obj instanceof SoftReference)) {
                        SoftReference softReference = (SoftReference) obj;
                        if (softReference.get() instanceof InterfaceC7049vf) {
                            softReference.get();
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m37843vf(final DownloadInfo downloadInfo, final String str) {
        this.f36419a.post(new Runnable() { // from class: com.byazt.ie.y.3
            @Override // java.lang.Runnable
            public void run() {
                for (Object obj : C8278y.this.f36421i) {
                    if (!(obj instanceof InterfaceC7049vf) && (obj instanceof SoftReference)) {
                        SoftReference softReference = (SoftReference) obj;
                        if (softReference.get() instanceof InterfaceC7049vf) {
                            softReference.get();
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m37836a(final DownloadInfo downloadInfo, final String str) {
        this.f36419a.post(new Runnable() { // from class: com.byazt.ie.y.4
            @Override // java.lang.Runnable
            public void run() {
                for (Object obj : C8278y.this.f36421i) {
                    if (obj instanceof InterfaceC7049vf) {
                        ((InterfaceC7049vf) obj).mo27491vf(downloadInfo, str);
                    } else if (obj instanceof SoftReference) {
                        SoftReference softReference = (SoftReference) obj;
                        if (softReference.get() instanceof InterfaceC7049vf) {
                            ((InterfaceC7049vf) softReference.get()).mo27491vf(downloadInfo, str);
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m37841vf(final DownloadInfo downloadInfo) {
        this.f36419a.post(new Runnable() { // from class: com.byazt.ie.y.5
            @Override // java.lang.Runnable
            public void run() {
                for (Object obj : C8278y.this.f36421i) {
                    if (!(obj instanceof InterfaceC7049vf) && (obj instanceof SoftReference)) {
                        SoftReference softReference = (SoftReference) obj;
                        if (softReference.get() instanceof InterfaceC7049vf) {
                            softReference.get();
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public Handler m37835a() {
        return this.f36419a;
    }
}
