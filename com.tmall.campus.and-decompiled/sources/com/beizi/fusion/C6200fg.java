package com.beizi.fusion;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.beizi.fusion.C6211g;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.ConfigResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.statistics.task.TaskUrlModel;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.beizi.fusion.fg */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6200fg extends AbstractC6306jb {

    /* JADX INFO: renamed from: com.beizi.fusion.fg$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b implements Runnable {

        /* JADX INFO: renamed from: a */
        private final Context f23991a;

        /* JADX INFO: renamed from: b */
        private final List f23992b;

        /* JADX INFO: renamed from: com.beizi.fusion.fg$b$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            private final TaskUrlModel f23993a;

            /* JADX INFO: renamed from: a */
            private void m21192a(TaskUrlModel taskUrlModel) {
                InterfaceC6251hb interfaceC6251hb;
                String implement = taskUrlModel.getImplement();
                long jM21194b = m21194b(taskUrlModel);
                final String url = taskUrlModel.getUrl();
                if (TextUtils.isEmpty(url)) {
                    return;
                }
                Runnable runnable = EnumC6206fm.GET.m21235b().equalsIgnoreCase(implement) ? new Runnable() { // from class: com.beizi.fusion.fg$b$a$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m21193a(url);
                    }
                } : EnumC6206fm.POST.m21235b().equalsIgnoreCase(implement) ? new Runnable() { // from class: com.beizi.fusion.fg$b$a$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m21195b(url);
                    }
                } : "WEBVIEW".equalsIgnoreCase(implement) ? new Runnable() { // from class: com.beizi.fusion.fg$b$a$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m21196c(url);
                    }
                } : "DEEPLINK".equalsIgnoreCase(implement) ? new Runnable() { // from class: com.beizi.fusion.fg$b$a$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m21197d(url);
                    }
                } : null;
                if (runnable == null || jM21194b < 0 || (interfaceC6251hb = (InterfaceC6251hb) C6207fn.m21236a().m25701b(b.this.f23991a)) == null) {
                    return;
                }
                interfaceC6251hb.mo21091a(runnable, jM21194b, TimeUnit.MILLISECONDS);
            }

            /* JADX INFO: renamed from: b */
            private long m21194b(TaskUrlModel taskUrlModel) {
                return taskUrlModel.getDelay() + ((long) (new Random(System.currentTimeMillis()).nextInt((int) taskUrlModel.getRandomTime()) + 1));
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public /* synthetic */ void m21196c(String str) {
                AbstractC6818zf.m26316a(b.this.f23991a, str, (Bundle) null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: d */
            public /* synthetic */ void m21197d(String str) {
                AbstractC6818zf.m26315a(b.this.f23991a, str);
            }

            @Override // java.lang.Runnable
            public void run() {
                if (b.this.f23992b != null) {
                    m21192a(this.f23993a);
                }
            }

            private a(TaskUrlModel taskUrlModel) {
                this.f23993a = taskUrlModel;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: b */
            public /* synthetic */ void m21195b(String str) {
                ((InterfaceC6683w9) C6451o0.m23453a().m25701b(b.this.f23991a)).mo23153a(str, "", null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: a */
            public /* synthetic */ void m21193a(String str) {
                ((InterfaceC6683w9) C6451o0.m23453a().m25701b(b.this.f23991a)).mo23152a(str, null);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            List list = this.f23992b;
            if (list == null || list.isEmpty()) {
                return;
            }
            Iterator it = this.f23992b.iterator();
            while (it.hasNext()) {
                m21190a((TaskUrlModel) it.next());
            }
        }

        private b(Context context, List list) {
            this.f23991a = context.getApplicationContext();
            this.f23992b = list;
        }

        /* JADX INFO: renamed from: a */
        private void m21190a(TaskUrlModel taskUrlModel) {
            if (taskUrlModel != null) {
                long delay = taskUrlModel.getDelay();
                InterfaceC6251hb interfaceC6251hb = (InterfaceC6251hb) C6207fn.m21236a().m25701b(this.f23991a);
                if (interfaceC6251hb != null) {
                    interfaceC6251hb.mo21091a(new a(taskUrlModel), delay, TimeUnit.MILLISECONDS);
                }
            }
        }
    }

    public C6200fg(Context context) {
        super(context);
    }

    @Override // com.beizi.fusion.AbstractC6306jb
    /* JADX INFO: renamed from: a */
    public void mo20311a(ConfigResponseModel configResponseModel, C6211g.a aVar) {
        List<TaskUrlModel> taskModels;
        if (configResponseModel == null || configResponseModel.getStatistics() == null || (taskModels = configResponseModel.getStatistics().getTaskModels()) == null || taskModels.isEmpty()) {
            return;
        }
        AbstractC6556rm.m24192a("InvokeRequestByUpdate", "配置更新, 检查是否存在上报...");
        InterfaceC6251hb interfaceC6251hb = (InterfaceC6251hb) C6207fn.m21236a().m25701b(this.f24781a);
        if (interfaceC6251hb != null) {
            interfaceC6251hb.mo21090a(new b(this.f24781a, taskModels));
        }
    }
}
