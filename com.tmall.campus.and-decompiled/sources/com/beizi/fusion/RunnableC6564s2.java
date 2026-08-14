package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.events.EventCar;
import com.beizi.fusion.model.TaskBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.s2 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class RunnableC6564s2 implements Runnable {

    /* JADX INFO: renamed from: a */
    private TaskBean.BackTaskArrayBean f26266a;

    /* JADX INFO: renamed from: b */
    private Context f26267b;

    public RunnableC6564s2(Context context, TaskBean.BackTaskArrayBean backTaskArrayBean) {
        this.f26267b = context;
        this.f26266a = backTaskArrayBean;
    }

    /* JADX INFO: renamed from: a */
    private void m24363a() {
        int i;
        ArrayList arrayList;
        try {
            ArrayList arrayList2 = new ArrayList();
            List<TaskBean.BackTaskArrayBean.AppLinkBean> apps = this.f26266a.getApps();
            if (apps == null || apps.size() <= 0) {
                return;
            }
            Iterator<TaskBean.BackTaskArrayBean.AppLinkBean> it = apps.iterator();
            while (true) {
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                TaskBean.BackTaskArrayBean.AppLinkBean next = it.next();
                String strValueOf = AbstractC6670vo.m25101a(this.f26267b, next.getTestLink()) ? String.valueOf(1) : String.valueOf(0);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("appLinkId", next.getAppLinkId());
                jSONObject.put("isLink", strValueOf);
                arrayList2.add(jSONObject.toString());
            }
            List<String> report = this.f26266a.getReport();
            if (report == null || report.size() <= 0) {
                return;
            }
            while (i < report.size()) {
                if (TextUtils.isEmpty(report.get(i))) {
                    arrayList = arrayList2;
                } else {
                    arrayList = arrayList2;
                    EventCar.getInstance(this.f26267b).goRoadWithoutThread(new EventBean(C6508q1.f25814u, "", "590.200", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), "", arrayList2.toString(), report.get(i), false));
                }
                i++;
                arrayList2 = arrayList;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f26266a != null) {
            try {
                if (System.currentTimeMillis() - AbstractC6670vo.m25099a(this.f26267b).longValue() < 86400000) {
                    return;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            for (int i = 0; i < this.f26266a.getRepeatCount(); i++) {
                if (this.f26266a.getMethod().equalsIgnoreCase("GET")) {
                    try {
                        m24363a();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        EventCar.getInstance(this.f26267b).goRoadWithoutThread(new EventBean(C6508q1.f25814u, "", "510.500", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
                    }
                }
            }
            EventCar.getInstance(this.f26267b).goRoadWithoutThread(new EventBean(C6508q1.f25814u, "", "510.200", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
        }
    }
}
