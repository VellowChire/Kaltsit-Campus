package com.byazt.p258ah;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.byazt.p505ln.C8826qa;
import com.byazt.p581pe.InterfaceC9448dt;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ah.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 110, 63})
public class C6976a {

    /* JADX INFO: renamed from: cz */
    public static InterfaceC9448dt f28208cz;

    /* JADX INFO: renamed from: a */
    public Context f28209a;

    /* JADX INFO: renamed from: fo */
    public long f28212fo;

    /* JADX INFO: renamed from: g */
    public String f28213g;

    /* JADX INFO: renamed from: h */
    public long f28214h;

    /* JADX INFO: renamed from: ju */
    public String f28217ju;

    /* JADX INFO: renamed from: l */
    public long f28218l;

    /* JADX INFO: renamed from: lg */
    public String f28219lg;

    /* JADX INFO: renamed from: mj */
    public String f28220mj;

    /* JADX INFO: renamed from: qa */
    public long f28221qa;

    /* JADX INFO: renamed from: vf */
    public Application f28224vf;

    /* JADX INFO: renamed from: y */
    public long f28226y;

    /* JADX INFO: renamed from: z */
    public String f28227z;

    /* JADX INFO: renamed from: t */
    public List<String> f28222t = new ArrayList();

    /* JADX INFO: renamed from: dt */
    public List<Long> f28211dt = new ArrayList();

    /* JADX INFO: renamed from: i */
    public List<String> f28215i = new ArrayList();

    /* JADX INFO: renamed from: w */
    public List<Long> f28225w = new ArrayList();

    /* JADX INFO: renamed from: jq */
    public int f28216jq = 0;

    /* JADX INFO: renamed from: tn */
    public boolean f28223tn = false;

    /* JADX INFO: renamed from: c */
    public final Application.ActivityLifecycleCallbacks f28210c = new Application.ActivityLifecycleCallbacks() { // from class: com.byazt.ah.a.1
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            String strM45107vf;
            C6976a c6976a = C6976a.this;
            if (C6976a.f28208cz != null) {
                strM45107vf = C6976a.f28208cz.m45107vf(activity);
            } else {
                strM45107vf = activity.getClass().getName();
            }
            c6976a.f28220mj = strM45107vf;
            C6976a.this.f28226y = System.currentTimeMillis();
            C6976a.this.f28222t.add(C6976a.this.f28220mj);
            C6976a.this.f28211dt.add(Long.valueOf(C6976a.this.f28226y));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            String strM45107vf;
            C6976a c6976a = C6976a.this;
            if (C6976a.f28208cz != null) {
                strM45107vf = C6976a.f28208cz.m45107vf(activity);
            } else {
                strM45107vf = activity.getClass().getName();
            }
            c6976a.f28213g = strM45107vf;
            C6976a.this.f28212fo = System.currentTimeMillis();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            String strM45107vf;
            C6976a c6976a = C6976a.this;
            if (C6976a.f28208cz != null) {
                strM45107vf = C6976a.f28208cz.m45107vf(activity);
            } else {
                strM45107vf = activity.getClass().getName();
            }
            c6976a.f28227z = strM45107vf;
            C6976a.this.f28218l = System.currentTimeMillis();
            C6976a.this.f28223tn = true;
            C6976a.m26707i(C6976a.this);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            String strM45107vf;
            C6976a c6976a = C6976a.this;
            if (C6976a.f28208cz != null) {
                strM45107vf = C6976a.f28208cz.m45107vf(activity);
            } else {
                strM45107vf = activity.getClass().getName();
            }
            c6976a.f28217ju = strM45107vf;
            C6976a.this.f28214h = System.currentTimeMillis();
            C6976a.m26721w(C6976a.this);
            if (C6976a.this.f28216jq <= 0) {
                C6976a.this.f28223tn = false;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            String strM45107vf;
            C6976a c6976a = C6976a.this;
            if (C6976a.f28208cz != null) {
                strM45107vf = C6976a.f28208cz.m45107vf(activity);
            } else {
                strM45107vf = activity.getClass().getName();
            }
            c6976a.f28219lg = strM45107vf;
            C6976a.this.f28221qa = System.currentTimeMillis();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            String strM45107vf;
            if (C6976a.f28208cz != null) {
                strM45107vf = C6976a.f28208cz.m45107vf(activity);
            } else {
                strM45107vf = activity.getClass().getName();
            }
            int iIndexOf = C6976a.this.f28222t.indexOf(strM45107vf);
            if (iIndexOf >= 0 && iIndexOf < C6976a.this.f28222t.size()) {
                C6976a.this.f28222t.remove(iIndexOf);
                C6976a.this.f28211dt.remove(iIndexOf);
            }
            C6976a.this.f28215i.add(strM45107vf);
            C6976a.this.f28225w.add(Long.valueOf(System.currentTimeMillis()));
        }
    };

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ int m26707i(C6976a c6976a) {
        int i = c6976a.f28216jq;
        c6976a.f28216jq = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ int m26721w(C6976a c6976a) {
        int i = c6976a.f28216jq;
        c6976a.f28216jq = i - 1;
        return i;
    }

    public C6976a(@NonNull Context context) {
        this.f28209a = context;
        if (context instanceof Application) {
            this.f28224vf = (Application) context;
        }
        m26710i();
    }

    /* JADX INFO: renamed from: i */
    private void m26710i() {
        Application application = this.f28224vf;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(this.f28210c);
        }
    }

    /* JADX INFO: renamed from: w */
    private JSONArray m26722w() {
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.f28222t;
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < this.f28222t.size(); i++) {
                try {
                    jSONArray.put(m26719vf(this.f28222t.get(i), this.f28211dt.get(i).longValue()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: mj */
    private JSONArray m26712mj() {
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.f28215i;
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < this.f28215i.size(); i++) {
                try {
                    jSONArray.put(m26719vf(this.f28215i.get(i), this.f28225w.get(i).longValue()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m26719vf(String str, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put("time", j);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m26726vf() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("last_create_activity", m26719vf(this.f28220mj, this.f28226y));
            jSONObject.put("last_start_activity", m26719vf(this.f28213g, this.f28212fo));
            jSONObject.put("last_resume_activity", m26719vf(this.f28227z, this.f28218l));
            jSONObject.put("last_pause_activity", m26719vf(this.f28217ju, this.f28214h));
            jSONObject.put("last_stop_activity", m26719vf(this.f28219lg, this.f28221qa));
            jSONObject.put("alive_activities", m26722w());
            jSONObject.put("finish_activities", m26712mj());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public JSONArray m26724a() {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        JSONArray jSONArray = new JSONArray();
        try {
            ActivityManager activityManager = (ActivityManager) this.f28209a.getSystemService("activity");
            if (activityManager == null || (runningTasks = activityManager.getRunningTasks(5)) == null) {
                return jSONArray;
            }
            for (ActivityManager.RunningTaskInfo runningTaskInfo : runningTasks) {
                if (runningTaskInfo != null && runningTaskInfo.baseActivity != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", runningTaskInfo.id);
                        jSONObject.put("package_name", runningTaskInfo.baseActivity.getPackageName());
                        jSONObject.put("description", runningTaskInfo.description);
                        jSONObject.put("number_of_activities", runningTaskInfo.numActivities);
                        jSONObject.put("number_of_running_activities", runningTaskInfo.numRunning);
                        jSONObject.put("topActivity", runningTaskInfo.topActivity.toString());
                        jSONObject.put("baseActivity", runningTaskInfo.baseActivity.toString());
                        jSONArray.put(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
            }
        } catch (Exception unused2) {
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: t */
    public boolean m26725t() {
        return this.f28223tn;
    }
}
