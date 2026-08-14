package com.meizu.cloud.pushsdk.platform.p1215b;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.C16557a;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.meizu.cloud.pushsdk.platform.p1214a.C16724a;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.platform.b.c */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16729c<T extends BasicPushStatus> {

    /* JADX INFO: renamed from: a */
    public final Context f62144a;

    /* JADX INFO: renamed from: b */
    public String f62145b;

    /* JADX INFO: renamed from: c */
    public String f62146c;

    /* JADX INFO: renamed from: d */
    public String f62147d;

    /* JADX INFO: renamed from: e */
    public final C16724a f62148e;

    /* JADX INFO: renamed from: h */
    public ScheduledExecutorService f62151h;

    /* JADX INFO: renamed from: f */
    public boolean f62149f = true;

    /* JADX INFO: renamed from: g */
    public boolean f62150g = true;

    /* JADX INFO: renamed from: i */
    public String f62152i = null;

    public AbstractC16729c(Context context, String str, String str2, C16724a c16724a, ScheduledExecutorService scheduledExecutorService) {
        this.f62151h = scheduledExecutorService;
        this.f62144a = context;
        this.f62145b = str;
        this.f62146c = str2;
        this.f62148e = c16724a;
    }

    /* JADX INFO: renamed from: a */
    public String m73266a(Context context, String str) {
        String str2 = null;
        if (!TextUtils.isEmpty(str)) {
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(new Intent(str), 0);
            if (listQueryIntentServices != null) {
                Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ResolveInfo next = it.next();
                    if (PushConstants.PUSH_PACKAGE_NAME.equals(next.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = next.serviceInfo;
                        this.f62152i = serviceInfo.packageName;
                        str2 = serviceInfo.name;
                        break;
                    }
                }
                if (TextUtils.isEmpty(str2) && listQueryIntentServices.size() > 0) {
                    this.f62152i = listQueryIntentServices.get(0).serviceInfo.packageName;
                    str2 = listQueryIntentServices.get(0).serviceInfo.name;
                }
            }
        }
        DebugLogger.m72307i("Strategy", "current process packageName " + this.f62152i);
        return str2;
    }

    /* JADX INFO: renamed from: a */
    public void m73267a(Intent intent) {
        try {
            intent.setPackage(this.f62152i);
            intent.setAction(PushConstants.MZ_PUSH_MANAGER_SERVICE_ACTION);
            this.f62144a.startService(intent);
        } catch (Exception e) {
            DebugLogger.m72305e("Strategy", "start RemoteService error " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo73248a(T t);

    /* JADX INFO: renamed from: a */
    public void m73268a(boolean z) {
        this.f62149f = z;
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo73251a();

    /* JADX INFO: renamed from: a */
    public final boolean m73269a(int i) {
        return i >= 110000 && i <= 200000;
    }

    /* JADX INFO: renamed from: b */
    public abstract T mo73252b();

    /* JADX INFO: renamed from: b */
    public void m73270b(String str) {
        this.f62145b = str;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m73271b(T t) {
        int iIntValue = Integer.valueOf(t.getCode()).intValue();
        return (iIntValue > 200 && iIntValue < 600) || (iIntValue > 1000 && iIntValue < 2000) || iIntValue == 0;
    }

    /* JADX INFO: renamed from: c */
    public abstract Intent mo73253c();

    /* JADX INFO: renamed from: c */
    public void m73272c(String str) {
        this.f62146c = str;
    }

    /* JADX INFO: renamed from: d */
    public void m73273d(String str) {
        this.f62147d = str;
    }

    /* JADX INFO: renamed from: d */
    public Intent[] mo73254d() {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public abstract T mo73255e();

    /* JADX INFO: renamed from: f */
    public abstract T mo73256f();

    /* JADX INFO: renamed from: g */
    public abstract int mo73257g();

    /* JADX INFO: renamed from: h */
    public final boolean m73274h() {
        return this.f62150g && !this.f62144a.getPackageName().equals(this.f62152i);
    }

    /* JADX INFO: renamed from: k */
    public boolean m73275k() {
        return this.f62150g && this.f62149f && !TextUtils.isEmpty(m73266a(this.f62144a, PushConstants.MZ_PUSH_MANAGER_SERVICE_ACTION));
    }

    /* JADX INFO: renamed from: l */
    public boolean m73276l() {
        return 2 == mo73257g() || 32 == mo73257g();
    }

    /* JADX INFO: renamed from: m */
    public boolean m73277m() {
        ScheduledExecutorService scheduledExecutorService = this.f62151h;
        if (scheduledExecutorService == null) {
            return m73278n();
        }
        scheduledExecutorService.execute(new Runnable() { // from class: com.meizu.cloud.pushsdk.platform.b.c.1
            @Override // java.lang.Runnable
            public void run() {
                AbstractC16729c.this.m73278n();
            }
        });
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m73278n() {
        BasicPushStatus basicPushStatusMo73256f;
        String str;
        if (mo73251a()) {
            if (m73275k()) {
                DebugLogger.m72307i("Strategy", "send message to remote service");
                if (m73276l()) {
                    basicPushStatusMo73256f = null;
                } else {
                    basicPushStatusMo73256f = mo73256f();
                    if (basicPushStatusMo73256f != null) {
                        DebugLogger.m72305e("Strategy", "local response " + basicPushStatusMo73256f);
                        mo73248a(basicPushStatusMo73256f);
                    }
                }
                Intent intentMo73253c = mo73253c();
                if (intentMo73253c != null) {
                    m73267a(intentMo73253c);
                }
                Intent[] intentArrMo73254d = mo73254d();
                if (intentArrMo73254d != null) {
                    DebugLogger.m72305e("Strategy", "send sendRpcRequests length " + intentArrMo73254d.length);
                    for (Intent intent : intentArrMo73254d) {
                        m73267a(intent);
                    }
                }
                C16557a.m72326a(this.f62144a);
            } else {
                basicPushStatusMo73256f = mo73255e();
                DebugLogger.m72307i("Strategy", "real response status " + basicPushStatusMo73256f);
                if (basicPushStatusMo73256f != null) {
                    if (m73276l() && "20000".equals(basicPushStatusMo73256f.getCode())) {
                        return true;
                    }
                    if (!m73274h()) {
                        String code = basicPushStatusMo73256f.getCode();
                        if (TextUtils.isEmpty(code)) {
                            code = "0";
                        }
                        if (BasicPushStatus.SUCCESS_CODE.equals(basicPushStatusMo73256f.getCode())) {
                            mo73248a(basicPushStatusMo73256f);
                        }
                        int iIntValue = Integer.valueOf(code).intValue();
                        str = m73269a(iIntValue) ? "service error so notify pushManager invoker code=" + iIntValue + " message " + basicPushStatusMo73256f.getMessage() : "response all request in local app";
                    }
                    DebugLogger.m72305e("Strategy", str);
                }
            }
            if (basicPushStatusMo73256f != null) {
                return true;
            }
            DebugLogger.m72305e("Strategy", "current status code " + basicPushStatusMo73256f.getCode());
            return true ^ m73271b(basicPushStatusMo73256f);
        }
        DebugLogger.m72305e("Strategy", "Missing required parameters");
        basicPushStatusMo73256f = mo73252b();
        mo73248a(basicPushStatusMo73256f);
        if (basicPushStatusMo73256f != null) {
        }
    }
}
