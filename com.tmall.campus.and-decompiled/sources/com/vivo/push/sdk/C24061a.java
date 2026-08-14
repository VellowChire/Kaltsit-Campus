package com.vivo.push.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Message;
import android.text.TextUtils;
import com.vivo.push.AbstractC24059q;
import com.vivo.push.util.C24063a;
import com.vivo.push.util.C24077o;
import com.vivo.push.util.C24081s;
import com.vivo.push.util.ContextDelegate;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.vivo.push.sdk.a */
/* JADX INFO: compiled from: CommandWorker.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24061a extends AbstractC24059q {

    /* JADX INFO: renamed from: c */
    private static C24061a f75788c;

    /* JADX INFO: renamed from: e */
    private static final List<Integer> f75789e = Arrays.asList(3);

    /* JADX INFO: renamed from: d */
    private String f75790d;

    /* JADX INFO: renamed from: f */
    private String f75791f = "";

    /* JADX INFO: renamed from: g */
    private long f75792g;

    private C24061a() {
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C24061a m83574a() {
        try {
            if (f75788c == null) {
                f75788c = new C24061a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f75788c;
    }

    /* JADX INFO: renamed from: b */
    public final void m83579b() {
        this.f75790d = null;
    }

    /* JADX INFO: renamed from: a */
    public final void m83578a(String str) {
        this.f75791f = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m83577a(Intent intent) {
        if (intent == null || this.f75779a == null) {
            C24077o.m83645d("CommandWorker", " sendMessage error: intent : " + intent + ", mContext: " + this.f75779a);
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.obj = intent;
        m83571a(messageObtain);
    }

    @Override // com.vivo.push.AbstractC24059q
    /* JADX INFO: renamed from: b */
    public final void mo83572b(Message message) {
        String stringExtra;
        Intent intent = (Intent) message.obj;
        if (intent == null || this.f75779a == null) {
            C24077o.m83645d("CommandWorker", " handleMessage error: intent : " + intent + ", mContext: " + this.f75779a);
            return;
        }
        if (!TextUtils.isEmpty(this.f75791f) && this.f75791f.contains("CommandService") && !m83576b(intent)) {
            C24077o.m83632a("CommandWorker", " !checkIntentIsSecurity(intent)");
            return;
        }
        String packageName = this.f75779a.getPackageName();
        try {
            stringExtra = intent.getStringExtra("command_type");
        } catch (Exception e) {
            C24077o.m83634a("CommandWorker", e);
        }
        if (!TextUtils.isEmpty(stringExtra) && stringExtra.equals("reflect_receiver")) {
            int intExtra = intent.getIntExtra("command", -1);
            if (intExtra < 0) {
                intExtra = intent.getIntExtra("method", -1);
            }
            if (f75789e.contains(Integer.valueOf(intExtra)) && C24081s.m83659c(this.f75779a, packageName) && !C24081s.m83658c(this.f75779a)) {
                C24077o.m83632a("CommandWorker", "METHOD_ON_MESSAGE is not support");
                return;
            }
            String action = intent.getAction();
            if (TextUtils.isEmpty(this.f75790d)) {
                String strM83575a = m83575a(this.f75779a, packageName, action);
                this.f75790d = strM83575a;
                if (TextUtils.isEmpty(strM83575a)) {
                    C24077o.m83645d("CommandWorker", " reflectReceiver error: receiver for: " + action + " not found, package: " + packageName);
                    intent.setPackage(packageName);
                    this.f75779a.sendBroadcast(intent);
                    return;
                }
            }
            try {
                Class<?> cls = Class.forName(this.f75790d);
                Object objNewInstance = cls.getConstructor(new Class[0]).newInstance(new Object[0]);
                Method method = cls.getMethod("onReceive", Context.class, Intent.class);
                intent.setClassName(packageName, this.f75790d);
                method.invoke(objNewInstance, ContextDelegate.getContext(this.f75779a).getApplicationContext(), intent);
                return;
            } catch (Exception e2) {
                C24077o.m83640b("CommandWorker", "reflect e: ", e2);
                return;
            }
        }
        C24077o.m83632a("CommandWorker", "commandTypeStr is not satisfy == ".concat(String.valueOf(stringExtra)));
    }

    /* JADX INFO: renamed from: a */
    private static String m83575a(Context context, String str, String str2) {
        List<ResolveInfo> listQueryBroadcastReceivers;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        Intent intent = new Intent(str2);
        intent.setPackage(str);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 64)) == null || listQueryBroadcastReceivers.size() <= 0) {
                return null;
            }
            return listQueryBroadcastReceivers.get(0).activityInfo.name;
        } catch (Exception e) {
            C24077o.m83632a("CommandWorker", "error  " + e.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m83576b(Intent intent) {
        if (intent == null) {
            return false;
        }
        PackageManager packageManager = this.f75779a.getPackageManager();
        if (this.f75792g <= 0) {
            try {
                if (packageManager.getPackageInfo("com.vivo.pushservice", 0) != null) {
                    this.f75792g = r1.versionCode;
                    C24077o.m83632a("CommandWorker", "push service version:" + this.f75792g);
                }
            } catch (Exception e) {
                C24077o.m83632a("CommandWorker", "getPackageInfo exception:" + e.getMessage());
            }
        }
        if (this.f75792g < 4040000) {
            return true;
        }
        String stringExtra = intent.getStringExtra("security_avoid_pull");
        if (TextUtils.isEmpty(stringExtra)) {
            C24077o.m83632a("CommandWorker", "checkIntentIsSecurityTextUtils.isEmpty");
            return false;
        }
        try {
            String strM83586b = C24063a.m83582a(this.f75779a).m83586b(stringExtra);
            if ("com.vivo.pushservice".equals(strM83586b)) {
                return true;
            }
            C24077o.m83632a("CommandWorker", "!decrypt.equals, so decrypt == ".concat(String.valueOf(strM83586b)));
            return false;
        } catch (Exception e2) {
            C24077o.m83632a("CommandWorker", "checkIntentIsSecurity Exception: " + e2.getMessage());
            return false;
        }
    }
}
