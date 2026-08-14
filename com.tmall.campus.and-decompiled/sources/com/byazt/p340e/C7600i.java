package com.byazt.p340e;

import com.byazt.p384gb.C7954dt;
import com.byazt.p384gb.RunnableC7957t;
import com.byazt.p495l.C8763vf;
import com.byazt.p532mx.C9018t;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p645s.DownloadTask;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p803z.DownloadStatus;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: renamed from: com.byazt.e.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU, 73})
public class C7600i extends AbstractC7608vf {

    /* JADX INFO: renamed from: a */
    public static C7954dt f32364a;

    /* JADX INFO: renamed from: t */
    public static void m32736t(List<Callable<Object>> list) throws InterruptedException {
        ExecutorService executorServiceM42221cz = C9018t.m42221cz();
        if (executorServiceM42221cz != null) {
            executorServiceM42221cz.invokeAll(list);
        }
    }

    /* JADX INFO: renamed from: dt */
    public static List<Future> m32734dt(List<Runnable> list) {
        ExecutorService executorServiceM42221cz = C9018t.m42221cz();
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<Runnable> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(executorServiceM42221cz.submit(it.next()));
        }
        return arrayList;
    }

    public C7600i() {
        f32364a = new C7954dt();
    }

    /* JADX INFO: renamed from: i */
    public static Runnable m32735i(List<Future> list) {
        BlockingQueue<Runnable> queue;
        Runnable runnable;
        if (list != null && !list.isEmpty()) {
            try {
                ExecutorService executorServiceM42221cz = C9018t.m42221cz();
                if ((executorServiceM42221cz instanceof ThreadPoolExecutor) && (queue = ((ThreadPoolExecutor) executorServiceM42221cz).getQueue()) != null && !queue.isEmpty()) {
                    Iterator<Future> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            runnable = null;
                            break;
                        }
                        Future next = it.next();
                        if ((next instanceof Runnable) && queue.remove(next)) {
                            runnable = (Runnable) next;
                            break;
                        }
                    }
                    if (runnable != null) {
                        list.remove(runnable);
                        return runnable;
                    }
                }
            } catch (Throwable th) {
                C8763vf.m40736dt("DefaultDownloadEngine", "getUnstartedTask() error: " + th.toString());
            }
        }
        return null;
    }

    @Override // com.byazt.p340e.AbstractC7608vf
    /* JADX INFO: renamed from: vf */
    public boolean mo32743vf(int i) {
        DownloadInfo downloadInfoM32930dt;
        C7954dt c7954dt = f32364a;
        if (c7954dt == null || !c7954dt.m35418vf(i) || (downloadInfoM32930dt = m32930dt(i)) == null) {
            return false;
        }
        if (DownloadStatus.isDownloading(downloadInfoM32930dt.getStatus())) {
            return true;
        }
        mo32737a(i);
        return false;
    }

    @Override // com.byazt.p340e.AbstractC7608vf
    /* JADX INFO: renamed from: vf */
    public void mo32742vf(RunnableC7957t runnableC7957t) {
        C7954dt c7954dt = f32364a;
        if (c7954dt == null) {
            return;
        }
        c7954dt.m35413a(runnableC7957t);
    }

    @Override // com.byazt.p340e.AbstractC7608vf
    /* JADX INFO: renamed from: vf */
    public void mo32741vf(int i, DownloadTask downloadTask) {
        if (downloadTask == null) {
            return;
        }
        C8763vf.m40734a(p007cj.mobile.p015wm.okserver.download.DownloadTask.TAG, "start doDownload for task : ".concat(String.valueOf(i)));
        f32364a.m35417vf(new RunnableC7957t(downloadTask, this.f32422vf));
    }

    @Override // com.byazt.p340e.AbstractC7608vf
    /* JADX INFO: renamed from: a */
    public void mo32737a(int i) {
        C7954dt c7954dt = f32364a;
        if (c7954dt == null) {
            return;
        }
        c7954dt.m35414t(i);
    }

    @Override // com.byazt.p340e.AbstractC7608vf
    /* JADX INFO: renamed from: t */
    public RunnableC7957t mo32738t(int i) {
        C7954dt c7954dt = f32364a;
        if (c7954dt == null) {
            return null;
        }
        return c7954dt.m35412a(i);
    }

    @Override // com.byazt.p340e.AbstractC7608vf
    /* JADX INFO: renamed from: vf */
    public List<Integer> mo32739vf() {
        return f32364a.m35415vf();
    }

    @Override // com.byazt.p340e.AbstractC7608vf
    /* JADX INFO: renamed from: vf */
    public void mo32740vf(int i, long j) {
        C7954dt c7954dt = f32364a;
        if (c7954dt == null) {
            return;
        }
        c7954dt.m35416vf(i, j);
    }
}
