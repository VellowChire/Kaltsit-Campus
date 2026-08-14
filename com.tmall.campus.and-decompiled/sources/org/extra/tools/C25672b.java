package org.extra.tools;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: org.extra.tools.b */
/* JADX INFO: loaded from: classes8.dex */
public class C25672b implements Handler.Callback {

    /* JADX INFO: renamed from: c */
    public static final C25672b f78521c = new C25672b();

    /* JADX INFO: renamed from: b */
    public final Map f78523b = new HashMap();

    /* JADX INFO: renamed from: a */
    public final Handler f78522a = new Handler(Looper.getMainLooper(), this);

    /* JADX INFO: renamed from: a */
    public static C25672b m86685a() {
        return f78521c;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            return false;
        }
        FragmentManager fragmentManager = (FragmentManager) message.obj;
        FragmentC25673c fragmentC25673c = (FragmentC25673c) fragmentManager.findFragmentByTag("io.pag.manager");
        if (fragmentManager.isDestroyed()) {
            Log.w("Lifecycle", "Parent was destroyed before our Fragment could be added.");
        } else if (fragmentC25673c != this.f78523b.get(fragmentManager)) {
            Log.w("Lifecycle", "adding Fragment failed.");
        }
        this.f78523b.remove(fragmentManager);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public void m86686a(View view) {
        if ((view.getContext() instanceof Activity) && (view instanceof InterfaceC25674d)) {
            Activity activity = (Activity) view.getContext();
            if (activity.isDestroyed()) {
                return;
            }
            FragmentManager fragmentManager = activity.getFragmentManager();
            FragmentC25673c fragmentC25673c = (FragmentC25673c) this.f78523b.get(fragmentManager);
            if (fragmentC25673c == null) {
                FragmentC25673c fragmentC25673c2 = (FragmentC25673c) fragmentManager.findFragmentByTag("io.pag.manager");
                if (fragmentC25673c2 == null) {
                    fragmentC25673c2 = new FragmentC25673c();
                    this.f78523b.put(fragmentManager, fragmentC25673c2);
                    fragmentManager.beginTransaction().add(fragmentC25673c2, "io.pag.manager").commitAllowingStateLoss();
                    this.f78522a.obtainMessage(1, fragmentManager).sendToTarget();
                }
                fragmentC25673c = fragmentC25673c2;
            }
            fragmentC25673c.m86687a((InterfaceC25674d) view);
        }
    }
}
