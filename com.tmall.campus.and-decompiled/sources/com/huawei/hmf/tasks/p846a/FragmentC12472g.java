package com.huawei.hmf.tasks.p846a;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.util.Log;
import com.huawei.hmf.tasks.ExecuteResult;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.huawei.hmf.tasks.a.g */
/* JADX INFO: loaded from: classes4.dex */
public final class FragmentC12472g extends Fragment {

    /* JADX INFO: renamed from: b */
    private static final WeakHashMap<Activity, WeakReference<FragmentC12472g>> f52871b = new WeakHashMap<>();

    /* JADX INFO: renamed from: a */
    private final List<WeakReference<ExecuteResult<?>>> f52872a = new ArrayList();

    /* JADX INFO: renamed from: a */
    private static FragmentC12472g m56174a(Activity activity) {
        FragmentC12472g fragmentC12472gM56175a;
        WeakHashMap<Activity, WeakReference<FragmentC12472g>> weakHashMap = f52871b;
        WeakReference<FragmentC12472g> weakReference = weakHashMap.get(activity);
        if (weakReference != null && weakReference.get() != null) {
            return weakReference.get();
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        try {
            FragmentC12472g fragmentC12472g = (FragmentC12472g) fragmentManager.findFragmentByTag("com.huawei.hmf.tasks.lifecycle_fragment_tag");
            if (fragmentC12472g == null) {
                try {
                    fragmentC12472gM56175a = m56175a(fragmentManager);
                } catch (ClassCastException e) {
                    e = e;
                    fragmentC12472gM56175a = fragmentC12472g;
                    Log.e("LifecycleCallbackFrg", "found LifecycleCallbackFragment but the type do not match. " + e.getMessage());
                    return fragmentC12472gM56175a;
                }
            } else {
                fragmentC12472gM56175a = fragmentC12472g;
            }
            try {
                weakHashMap.put(activity, new WeakReference<>(fragmentC12472gM56175a));
            } catch (ClassCastException e2) {
                e = e2;
                Log.e("LifecycleCallbackFrg", "found LifecycleCallbackFragment but the type do not match. " + e.getMessage());
            }
        } catch (ClassCastException e3) {
            e = e3;
            fragmentC12472gM56175a = null;
        }
        return fragmentC12472gM56175a;
    }

    /* JADX INFO: renamed from: a */
    private static FragmentC12472g m56175a(FragmentManager fragmentManager) {
        FragmentC12472g fragmentC12472g;
        FragmentC12472g fragmentC12472g2 = null;
        try {
            fragmentC12472g = new FragmentC12472g();
        } catch (Exception e) {
            e = e;
        }
        try {
            fragmentManager.beginTransaction().add(fragmentC12472g, "com.huawei.hmf.tasks.lifecycle_fragment_tag").commitAllowingStateLoss();
            return fragmentC12472g;
        } catch (Exception e2) {
            e = e2;
            fragmentC12472g2 = fragmentC12472g;
            Log.e("LifecycleCallbackFrg", "create fragment failed." + e.getMessage());
            return fragmentC12472g2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m56176a(Activity activity, ExecuteResult executeResult) {
        FragmentC12472g fragmentC12472gM56174a = m56174a(activity);
        if (fragmentC12472gM56174a != null) {
            synchronized (fragmentC12472gM56174a.f52872a) {
                fragmentC12472gM56174a.f52872a.add(new WeakReference<>(executeResult));
            }
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        synchronized (this.f52872a) {
            try {
                Iterator<WeakReference<ExecuteResult<?>>> it = this.f52872a.iterator();
                while (it.hasNext()) {
                    ExecuteResult<?> executeResult = it.next().get();
                    if (executeResult != null) {
                        executeResult.cancel();
                    }
                }
                this.f52872a.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
