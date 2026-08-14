package com.octopus.p1218ad.p1232d;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.taobao.android.tlog.protocol.Constants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.octopus.ad.d.h */
/* JADX INFO: compiled from: OnLineStateClass.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17186h {

    /* JADX INFO: renamed from: f */
    private String f63098f;

    /* JADX INFO: renamed from: i */
    private InterfaceC17184f f63101i;

    /* JADX INFO: renamed from: a */
    private String f63093a = "OnLineStateClass";

    /* JADX INFO: renamed from: b */
    private int f63094b = 0;

    /* JADX INFO: renamed from: c */
    private boolean f63095c = true;

    /* JADX INFO: renamed from: d */
    private boolean f63096d = false;

    /* JADX INFO: renamed from: e */
    private boolean f63097e = false;

    /* JADX INFO: renamed from: g */
    private final Map<String, String> f63099g = new HashMap();

    /* JADX INFO: renamed from: h */
    private long f63100h = 0;

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ int m74530d(C17186h c17186h) {
        int i = c17186h.f63094b;
        c17186h.f63094b = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ int m74534h(C17186h c17186h) {
        int i = c17186h.f63094b;
        c17186h.f63094b = i - 1;
        return i;
    }

    /* JADX INFO: renamed from: a */
    public void m74538a(Context context) {
        Application application = (Application) context.getApplicationContext();
        this.f63100h = System.currentTimeMillis() / 1000;
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.octopus.ad.d.h.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(@NonNull Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(@NonNull Activity activity, Bundle bundle) {
                C17186h.this.f63098f = activity.getClass().getSimpleName();
                C17186h.this.f63099g.put(C17186h.this.f63098f, C17186h.this.f63098f);
                C17186h.this.f63095c = true;
                C17186h.this.f63096d = false;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(@NonNull Activity activity) {
                C17177f.m74449a(C17186h.this.f63093a, Constants.AndroidJointPointKey.LIFECYCLE_KEY_ACTIVITY_STARTED);
                C17186h.m74530d(C17186h.this);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(@NonNull Activity activity) {
                C17186h.this.f63096d = !activity.getClass().getSimpleName().equals(C17186h.this.f63098f);
                C17186h.this.f63098f = activity.getClass().getSimpleName();
                if (!C17186h.this.f63095c || C17186h.this.f63097e) {
                    C17186h.this.f63097e = false;
                    if (C17186h.this.f63101i != null) {
                        C17186h.this.f63101i.mo74518a();
                    }
                    C17186h.this.f63100h = System.currentTimeMillis() / 1000;
                    C17186h.this.f63095c = true;
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(@NonNull Activity activity) {
                C17177f.m74449a(C17186h.this.f63093a, Constants.AndroidJointPointKey.LIFECYCLE_KEY_ACTIVITY_STOPPED);
                C17186h.m74534h(C17186h.this);
                if (activity.getClass().getSimpleName().equals(C17186h.this.f63098f)) {
                    if (!C17186h.this.f63096d || C17186h.this.f63099g.size() == 1) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        if (C17186h.this.f63101i != null) {
                            long unused = C17186h.this.f63100h;
                            C17186h.this.f63101i.mo74519a(C17186h.this.f63100h, jCurrentTimeMillis);
                            C17186h.this.f63100h = System.currentTimeMillis() / 1000;
                        }
                        C17186h.this.f63095c = false;
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(@NonNull Activity activity) {
                C17186h.this.f63099g.remove(activity.getClass().getSimpleName());
                if (C17186h.this.f63099g.isEmpty() && C17186h.this.f63095c) {
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    if (C17186h.this.f63101i != null) {
                        long unused = C17186h.this.f63100h;
                        C17186h.this.f63101i.mo74519a(jCurrentTimeMillis, C17186h.this.f63100h);
                        C17186h.this.f63100h = System.currentTimeMillis() / 1000;
                    }
                    C17186h.this.f63095c = false;
                }
                if (C17186h.this.f63099g.isEmpty()) {
                    C17186h.this.f63097e = true;
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public String m74537a() {
        return this.f63098f;
    }

    /* JADX INFO: renamed from: a */
    public void m74539a(InterfaceC17184f interfaceC17184f) {
        this.f63101i = interfaceC17184f;
    }
}
