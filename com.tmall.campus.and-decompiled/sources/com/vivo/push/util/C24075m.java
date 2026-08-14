package com.vivo.push.util;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.vivo.push.p1581a.C23975a;
import com.vivo.push.p1582b.C23990n;
import com.vivo.push.p1584d.C24044a;
import java.util.Iterator;

/* JADX INFO: renamed from: com.vivo.push.util.m */
/* JADX INFO: compiled from: LogController.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24075m implements InterfaceC24076n {

    /* JADX INFO: renamed from: a */
    private static final String f75831a = "(" + Process.myPid() + ")";

    @Override // com.vivo.push.util.InterfaceC24076n
    /* JADX INFO: renamed from: a */
    public final int mo83620a(String str, String str2) {
        return Log.e("VivoPush.".concat(String.valueOf(str)), f75831a + str2);
    }

    @Override // com.vivo.push.util.InterfaceC24076n
    /* JADX INFO: renamed from: a */
    public final int mo83622a(String str, Throwable th) {
        return Log.e("VivoPush.".concat(String.valueOf(str)), Log.getStackTraceString(th));
    }

    @Override // com.vivo.push.util.InterfaceC24076n
    /* JADX INFO: renamed from: a */
    public final int mo83621a(String str, String str2, Throwable th) {
        return Log.e("VivoPush.".concat(String.valueOf(str)), f75831a + str2, th);
    }

    @Override // com.vivo.push.util.InterfaceC24076n
    /* JADX INFO: renamed from: b */
    public final int mo83625b(String str, String str2) {
        return Log.w("VivoPush.".concat(String.valueOf(str)), f75831a + str2);
    }

    @Override // com.vivo.push.util.InterfaceC24076n
    /* JADX INFO: renamed from: c */
    public final int mo83628c(String str, String str2) {
        return Log.d("VivoPush.".concat(String.valueOf(str)), f75831a + str2);
    }

    @Override // com.vivo.push.util.InterfaceC24076n
    /* JADX INFO: renamed from: d */
    public final int mo83630d(String str, String str2) {
        if (!C24077o.m83638a()) {
            return -1;
        }
        return Log.i("VivoPush.".concat(String.valueOf(str)), f75831a + str2);
    }

    @Override // com.vivo.push.util.InterfaceC24076n
    /* JADX INFO: renamed from: b */
    public final int mo83626b(String str, String str2, Throwable th) {
        if (!C24077o.m83638a()) {
            return -1;
        }
        return Log.i("VivoPush.".concat(String.valueOf(str)), f75831a + str2, th);
    }

    @Override // com.vivo.push.util.InterfaceC24076n
    /* JADX INFO: renamed from: e */
    public final int mo83631e(String str, String str2) {
        if (!C24077o.m83638a()) {
            return -1;
        }
        return Log.v("VivoPush.".concat(String.valueOf(str)), f75831a + str2);
    }

    @Override // com.vivo.push.util.InterfaceC24076n
    /* JADX INFO: renamed from: a */
    public final String mo83623a(Throwable th) {
        return Log.getStackTraceString(th);
    }

    @Override // com.vivo.push.util.InterfaceC24076n
    /* JADX INFO: renamed from: a */
    public final void mo83624a(Context context, String str) {
        if (m83619a()) {
            m83618a(context, str, 0);
        }
    }

    @Override // com.vivo.push.util.InterfaceC24076n
    /* JADX INFO: renamed from: b */
    public final void mo83627b(Context context, String str) {
        if (m83619a()) {
            m83618a(context, str, 1);
        }
    }

    @Override // com.vivo.push.util.InterfaceC24076n
    /* JADX INFO: renamed from: c */
    public final void mo83629c(Context context, String str) {
        if (m83619a()) {
            m83618a(context, str, 2);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m83618a(Context context, String str, int i) {
        C23990n c23990n = new C23990n();
        c23990n.m83417b(str);
        c23990n.m83415a(i);
        if (i > 0) {
            mo83630d("LogController", str);
        }
        if (context.getPackageName().equals("com.vivo.pushservice")) {
            c23990n.m83416a(true);
            Iterator<String> it = C24044a.m83493a().m83494b().iterator();
            while (it.hasNext()) {
                C23975a.m83382a(context, c23990n, it.next());
            }
            return;
        }
        c23990n.m83416a(false);
        C23975a.m83382a(context, c23990n, context.getPackageName());
    }

    /* JADX INFO: renamed from: a */
    private static boolean m83619a() {
        C24077o.m83638a();
        return C24044a.m83493a().m83495c();
    }
}
