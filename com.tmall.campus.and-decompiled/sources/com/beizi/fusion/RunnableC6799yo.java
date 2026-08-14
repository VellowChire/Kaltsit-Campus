package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.events.EventCar;
import com.beizi.fusion.model.TaskBean;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.yo */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class RunnableC6799yo implements Runnable {

    /* JADX INFO: renamed from: a */
    private TaskBean.BackTaskArrayBean f27831a;

    /* JADX INFO: renamed from: b */
    private Context f27832b;

    public RunnableC6799yo(Context context, TaskBean.BackTaskArrayBean backTaskArrayBean) {
        this.f27832b = context;
        this.f27831a = backTaskArrayBean;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f27831a != null) {
            for (int i = 0; i < this.f27831a.getRepeatCount(); i++) {
                if (this.f27831a.getMethod().equals("GET") && !TextUtils.isEmpty(this.f27831a.getContentUrl())) {
                    try {
                        EventBean eventBean = null;
                        AbstractC6460o9.m23493a(AbstractC6558ro.m24327a(this.f27832b, this.f27831a.getContentUrl(), null), this.f27831a.getUserAgent());
                        Thread.sleep(this.f27831a.getSleepTime());
                        List<String> report = this.f27831a.getReport();
                        if (report != null && report.size() > 0) {
                            int i2 = 0;
                            while (i2 < report.size()) {
                                if (!TextUtils.isEmpty(report.get(i2))) {
                                    if (AbstractC6460o9.m23493a(AbstractC6558ro.m24327a(this.f27832b, report.get(i2), eventBean), this.f27831a.getUserAgent()) != null) {
                                        EventCar.getInstance(this.f27832b).goRoadWithoutThread(new EventBean(C6508q1.f25814u, "", "520.200", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
                                    } else {
                                        EventCar.getInstance(this.f27832b).goRoadWithoutThread(new EventBean(C6508q1.f25814u, "", "520.500", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
                                    }
                                    Thread.sleep(this.f27831a.getSleepTime());
                                }
                                i2++;
                                eventBean = null;
                            }
                        }
                    } catch (Exception unused) {
                        EventCar.getInstance(this.f27832b).goRoadWithoutThread(new EventBean(C6508q1.f25814u, "", "510.500", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
                    }
                }
            }
            EventCar.getInstance(this.f27832b).goRoadWithoutThread(new EventBean(C6508q1.f25814u, "", "510.200", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
        }
    }
}
