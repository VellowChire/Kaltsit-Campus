package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.events.EventCar;
import com.beizi.fusion.model.TaskBean;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.j5 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6300j5 {

    /* JADX INFO: renamed from: c */
    private static C6300j5 f24768c;

    /* JADX INFO: renamed from: a */
    private String f24769a = "ClipUtil";

    /* JADX INFO: renamed from: b */
    private Context f24770b;

    /* JADX INFO: renamed from: com.beizi.fusion.j5$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ List f24771a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ TaskBean.BackTaskArrayBean f24772b;

        public a(List list, TaskBean.BackTaskArrayBean backTaskArrayBean) {
            this.f24771a = list;
            this.f24772b = backTaskArrayBean;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i = 0; i < this.f24771a.size(); i++) {
                if (!TextUtils.isEmpty((CharSequence) this.f24771a.get(i))) {
                    if (AbstractC6460o9.m23493a(AbstractC6558ro.m24327a(C6300j5.this.f24770b, (String) this.f24771a.get(i), null), this.f24772b.getUserAgent()) != null) {
                        EventCar.getInstance(C6300j5.this.f24770b).goRoadWithoutThread(new EventBean(C6508q1.f25814u, "", "520.200", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
                    } else {
                        EventCar.getInstance(C6300j5.this.f24770b).goRoadWithoutThread(new EventBean(C6508q1.f25814u, "", "520.500", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
                    }
                    try {
                        Thread.sleep(this.f24772b.getSleepTime());
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
    }

    private C6300j5(Context context) {
        this.f24770b = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static C6300j5 m22386a(Context context) {
        if (f24768c == null) {
            synchronized (C6300j5.class) {
                try {
                    if (f24768c == null) {
                        f24768c = new C6300j5(context);
                    }
                } finally {
                }
            }
        }
        return f24768c;
    }

    /* JADX INFO: renamed from: a */
    public void m22387a(TaskBean.BackTaskArrayBean backTaskArrayBean) {
        if (backTaskArrayBean != null && !TextUtils.isEmpty(backTaskArrayBean.getContentUrl())) {
            EventCar.getInstance(this.f24770b).goRoad(new EventBean(C6508q1.f25814u, "", "510.200", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
            List<String> report = backTaskArrayBean.getReport();
            if (report == null || report.size() <= 0) {
                return;
            }
            C6677w3.m25192b().m25197f().execute(new a(report, backTaskArrayBean));
            return;
        }
        EventCar.getInstance(this.f24770b).goRoad(new EventBean(C6508q1.f25814u, "", "510.500", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
    }
}
