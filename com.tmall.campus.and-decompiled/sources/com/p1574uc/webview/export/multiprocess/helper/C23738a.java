package com.p1574uc.webview.export.multiprocess.helper;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Process;
import android.os.UserHandle;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.uc.webview.export.multiprocess.helper.a */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23738a {

    /* JADX INFO: renamed from: a */
    private static Method f74253a;

    /* JADX INFO: renamed from: b */
    private static Method f74254b;

    static {
        Method declaredMethod = null;
        try {
            C23741d c23741dM81758a = C23741d.m81758a();
            try {
                if (C23742e.m81773b()) {
                    declaredMethod = Context.class.getDeclaredMethod("bindIsolatedService", Intent.class, Integer.TYPE, String.class, Executor.class, ServiceConnection.class);
                }
                c23741dM81758a.close();
            } finally {
            }
        } catch (Exception unused) {
        } finally {
            f74253a = declaredMethod;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81741a(Context context, Intent intent, ServiceConnection serviceConnection, Handler handler) {
        try {
            C23740c.m81752b("BindService", "doBindService - bindServiceByReflection");
            if (f74254b == null) {
                f74254b = Context.class.getDeclaredMethod("bindServiceAsUser", Intent.class, ServiceConnection.class, Integer.TYPE, Handler.class, UserHandle.class);
            }
            Context baseContext = context;
            while (baseContext instanceof ContextWrapper) {
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            return ((Boolean) f74254b.invoke(baseContext, intent, serviceConnection, 65, handler, Process.myUserHandle())).booleanValue();
        } catch (Throwable unused) {
            C23740c.m81752b("BindService", "doBindService - bindService B");
            return context.bindService(intent, serviceConnection, 65);
        }
    }
}
