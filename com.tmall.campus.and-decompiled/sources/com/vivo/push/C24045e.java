package com.vivo.push;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.taobao.android.dinamicx.DXError;
import com.vivo.push.p1582b.C23977a;
import com.vivo.push.p1582b.C23978b;
import com.vivo.push.p1582b.C23979c;
import com.vivo.push.p1582b.C23983g;
import com.vivo.push.p1582b.C23990n;
import com.vivo.push.p1582b.C24002z;
import com.vivo.push.p1583c.AbstractC24036y;
import com.vivo.push.sdk.PushMessageCallback;
import com.vivo.push.util.C24064b;
import com.vivo.push.util.C24077o;
import com.vivo.push.util.C24081s;
import com.vivo.push.util.C24085w;
import com.vivo.push.util.C24088z;
import com.vivo.push.util.ContextDelegate;
import com.vivo.push.util.VivoPushException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.vivo.push.e */
/* JADX INFO: compiled from: PushClientManager.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24045e {

    /* JADX INFO: renamed from: a */
    private static volatile C24045e f75722a;

    /* JADX INFO: renamed from: h */
    private Context f75729h;

    /* JADX INFO: renamed from: j */
    private C24064b f75731j;

    /* JADX INFO: renamed from: k */
    private String f75732k;

    /* JADX INFO: renamed from: l */
    private String f75733l;

    /* JADX INFO: renamed from: o */
    private Boolean f75736o;

    /* JADX INFO: renamed from: p */
    private Long f75737p;

    /* JADX INFO: renamed from: q */
    private boolean f75738q;

    /* JADX INFO: renamed from: s */
    private int f75740s;

    /* JADX INFO: renamed from: b */
    private long f75723b = -1;

    /* JADX INFO: renamed from: c */
    private long f75724c = -1;

    /* JADX INFO: renamed from: d */
    private long f75725d = -1;

    /* JADX INFO: renamed from: e */
    private long f75726e = -1;

    /* JADX INFO: renamed from: f */
    private long f75727f = -1;

    /* JADX INFO: renamed from: g */
    private long f75728g = -1;

    /* JADX INFO: renamed from: i */
    private boolean f75730i = true;

    /* JADX INFO: renamed from: m */
    private SparseArray<a> f75734m = new SparseArray<>();

    /* JADX INFO: renamed from: n */
    private int f75735n = 0;

    /* JADX INFO: renamed from: r */
    private IPushClientFactory f75739r = new C24043d();

    private C24045e() {
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C24045e m83498a() {
        try {
            if (f75722a == null) {
                f75722a = new C24045e();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f75722a;
    }

    /* JADX INFO: renamed from: b */
    public final void m83523b() throws VivoPushException {
        Context context = this.f75729h;
        if (context != null) {
            C24088z.m83689c(context);
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m83512a(Context context) {
        if (this.f75729h == null) {
            this.f75729h = ContextDelegate.getContext(context);
            this.f75738q = C24081s.m83659c(context, context.getPackageName());
            C24085w.m83669b().m83671a(this.f75729h);
            m83515a(new C23983g());
            C24064b c24064b = new C24064b();
            this.f75731j = c24064b;
            c24064b.m83592a(this.f75729h, "com.vivo.push_preferences.appconfig_v1");
            this.f75732k = m83533f();
            this.f75733l = this.f75731j.m83597b("APP_ALIAS", (String) null);
        }
    }

    /* JADX INFO: renamed from: c */
    public final List<String> m83529c() {
        String strM83597b = this.f75731j.m83597b("APP_TAGS", (String) null);
        ArrayList arrayList = new ArrayList();
        try {
            if (TextUtils.isEmpty(strM83597b)) {
                return arrayList;
            }
            Iterator<String> itKeys = new JSONObject(strM83597b).keys();
            while (itKeys.hasNext()) {
                arrayList.add(itKeys.next());
            }
        } catch (JSONException unused) {
            this.f75731j.m83598b("APP_TAGS");
            arrayList.clear();
            C24077o.m83645d("PushClientManager", "getTags error");
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final void m83521a(List<String> list) {
        JSONObject jSONObject;
        try {
            if (list.size() <= 0) {
                return;
            }
            String strM83597b = this.f75731j.m83597b("APP_TAGS", (String) null);
            if (TextUtils.isEmpty(strM83597b)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(strM83597b);
            }
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                jSONObject.put(it.next(), System.currentTimeMillis());
            }
            String string = jSONObject.toString();
            if (TextUtils.isEmpty(string)) {
                this.f75731j.m83598b("APP_TAGS");
            } else {
                this.f75731j.m83595a("APP_TAGS", string);
            }
        } catch (JSONException e) {
            e.printStackTrace();
            this.f75731j.m83598b("APP_TAGS");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m83528b(List<String> list) {
        JSONObject jSONObject;
        try {
            if (list.size() <= 0) {
                return;
            }
            String strM83597b = this.f75731j.m83597b("APP_TAGS", (String) null);
            if (TextUtils.isEmpty(strM83597b)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(strM83597b);
            }
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                jSONObject.remove(it.next());
            }
            String string = jSONObject.toString();
            if (TextUtils.isEmpty(string)) {
                this.f75731j.m83598b("APP_TAGS");
            } else {
                this.f75731j.m83595a("APP_TAGS", string);
            }
        } catch (JSONException e) {
            e.printStackTrace();
            this.f75731j.m83598b("APP_TAGS");
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m83531d() {
        if (this.f75729h == null) {
            C24077o.m83645d("PushClientManager", "support:context is null");
            return false;
        }
        Boolean boolValueOf = Boolean.valueOf(m83511n());
        this.f75736o = boolValueOf;
        return boolValueOf.booleanValue();
    }

    /* JADX INFO: renamed from: c */
    public final void m83530c(List<String> list) {
        if (list.contains(this.f75733l)) {
            m83510m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public void m83510m() {
        this.f75733l = null;
        this.f75731j.m83598b("APP_ALIAS");
    }

    /* JADX INFO: renamed from: e */
    public final boolean m83532e() {
        return this.f75738q;
    }

    /* JADX INFO: renamed from: f */
    public final String m83533f() {
        String strM83597b;
        if (!TextUtils.isEmpty(this.f75732k)) {
            return this.f75732k;
        }
        C24064b c24064b = this.f75731j;
        if (c24064b == null) {
            strM83597b = "";
        } else {
            strM83597b = c24064b.m83597b("APP_TOKEN", (String) null);
        }
        m83506c(strM83597b);
        return strM83597b;
    }

    /* JADX INFO: renamed from: c */
    private void m83506c(String str) {
        C24053m.m83549c(new RunnableC24046f(this, str));
    }

    /* JADX INFO: renamed from: a */
    public final void m83516a(String str) {
        this.f75732k = str;
        this.f75731j.m83595a("APP_TOKEN", str);
    }

    /* JADX INFO: renamed from: a */
    public final void m83522a(boolean z) {
        this.f75730i = z;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m83534g() {
        return this.f75730i;
    }

    /* JADX INFO: renamed from: h */
    public final Context m83535h() {
        return this.f75729h;
    }

    /* JADX INFO: renamed from: a */
    public final void m83514a(IPushActionListener iPushActionListener) {
        if (this.f75729h == null) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(102);
                return;
            }
            return;
        }
        String strM83533f = m83533f();
        this.f75732k = strM83533f;
        if (!TextUtils.isEmpty(strM83533f)) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(0);
                return;
            }
            return;
        }
        if (!m83501a(this.f75723b)) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(1002);
                return;
            }
            return;
        }
        this.f75723b = SystemClock.elapsedRealtime();
        String packageName = this.f75729h.getPackageName();
        a aVarM83497a = null;
        if (this.f75729h != null) {
            C23978b c23978b = new C23978b(true, packageName);
            c23978b.m83405g();
            c23978b.m83399d();
            c23978b.m83400e();
            c23978b.m83402a(100);
            if (this.f75738q) {
                if (m83511n()) {
                    aVarM83497a = m83497a(c23978b, iPushActionListener);
                } else if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(101);
                }
            } else if (c23978b.m83401a(this.f75729h) == 2) {
                aVarM83497a = m83497a(c23978b, iPushActionListener);
            } else {
                m83515a(c23978b);
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(0);
                }
            }
        } else if (iPushActionListener != null) {
            iPushActionListener.onStateChanged(102);
        }
        if (aVarM83497a == null) {
            return;
        }
        aVarM83497a.m83542a(new C24047g(this, aVarM83497a));
        aVarM83497a.m83540a();
    }

    /* JADX INFO: renamed from: a */
    private a m83497a(C23978b c23978b, IPushActionListener iPushActionListener) {
        a aVar = new a(c23978b, iPushActionListener);
        String strM83499a = m83499a(aVar);
        c23978b.m83403b(strM83499a);
        aVar.m83543a(new RunnableC24048h(this, c23978b, strM83499a));
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    public final void m83524b(IPushActionListener iPushActionListener) {
        if (this.f75729h == null) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(102);
                return;
            }
            return;
        }
        if ("".equals(this.f75732k)) {
            iPushActionListener.onStateChanged(0);
            return;
        }
        if (!m83501a(this.f75724c)) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(1002);
                return;
            }
            return;
        }
        this.f75724c = SystemClock.elapsedRealtime();
        String packageName = this.f75729h.getPackageName();
        a aVarM83497a = null;
        if (this.f75729h != null) {
            C23978b c23978b = new C23978b(false, packageName);
            c23978b.m83399d();
            c23978b.m83400e();
            c23978b.m83405g();
            c23978b.m83402a(100);
            if (this.f75738q) {
                if (m83511n()) {
                    aVarM83497a = new a(c23978b, iPushActionListener);
                    String strM83499a = m83499a(aVarM83497a);
                    c23978b.m83403b(strM83499a);
                    aVarM83497a.m83543a(new RunnableC24050j(this, c23978b, strM83499a));
                } else if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(101);
                }
            } else if (c23978b.m83401a(this.f75729h) == 2) {
                aVarM83497a = m83497a(c23978b, iPushActionListener);
            } else {
                m83515a(c23978b);
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(0);
                }
            }
        } else if (iPushActionListener != null) {
            iPushActionListener.onStateChanged(102);
        }
        if (aVarM83497a == null) {
            return;
        }
        aVarM83497a.m83542a(new C24049i(this));
        aVarM83497a.m83540a();
    }

    /* JADX INFO: renamed from: a */
    public final void m83518a(String str, int i, Object... objArr) {
        a aVarM83507d = m83507d(str);
        if (aVarM83507d != null) {
            aVarM83507d.m83541a(i, objArr);
        } else {
            C24077o.m83645d("PushClientManager", "notifyApp token is null");
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m83536i() {
        this.f75731j.m83591a();
    }

    /* JADX INFO: renamed from: a */
    public final void m83519a(String str, IPushActionListener iPushActionListener) {
        if (this.f75729h == null) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(102);
                return;
            }
            return;
        }
        if (!TextUtils.isEmpty(this.f75733l) && this.f75733l.equals(str)) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(0);
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        C23977a c23977a = new C23977a(true, this.f75729h.getPackageName(), arrayList);
        c23977a.m83402a(100);
        if (this.f75738q) {
            if (!m83511n()) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(101);
                    return;
                }
                return;
            }
            if (!m83501a(this.f75725d)) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(1002);
                    return;
                }
                return;
            }
            this.f75725d = SystemClock.elapsedRealtime();
            String strM83499a = m83499a(new a(c23977a, iPushActionListener));
            c23977a.m83403b(strM83499a);
            if (TextUtils.isEmpty(this.f75732k)) {
                m83517a(strM83499a, DXError.DXError_EngineInitEnvException);
                return;
            }
            if (TextUtils.isEmpty(str)) {
                m83517a(strM83499a, 30002);
                return;
            } else if (str.length() > 70) {
                m83517a(strM83499a, DXError.DXError_EngineSizeException);
                return;
            } else {
                m83515a(c23977a);
                m83509e(strM83499a);
                return;
            }
        }
        m83515a(c23977a);
        if (iPushActionListener != null) {
            iPushActionListener.onStateChanged(0);
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m83501a(long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        return j == -1 || jElapsedRealtime <= j || jElapsedRealtime >= j + 2000;
    }

    /* JADX INFO: renamed from: b */
    public final void m83526b(String str, IPushActionListener iPushActionListener) {
        if (this.f75729h == null) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(102);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(this.f75733l)) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(0);
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        C23977a c23977a = new C23977a(false, this.f75729h.getPackageName(), arrayList);
        c23977a.m83402a(100);
        if (this.f75738q) {
            if (!m83511n()) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(101);
                    return;
                }
                return;
            }
            if (!m83501a(this.f75726e)) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(1002);
                    return;
                }
                return;
            }
            this.f75726e = SystemClock.elapsedRealtime();
            String strM83499a = m83499a(new a(c23977a, iPushActionListener));
            c23977a.m83403b(strM83499a);
            if (TextUtils.isEmpty(this.f75732k)) {
                m83517a(strM83499a, DXError.DXError_EngineInitEnvException);
                return;
            }
            if (TextUtils.isEmpty(str)) {
                m83517a(strM83499a, 30002);
                return;
            } else if (str.length() > 70) {
                m83517a(strM83499a, DXError.DXError_EngineSizeException);
                return;
            } else {
                m83515a(c23977a);
                m83509e(strM83499a);
                return;
            }
        }
        m83515a(c23977a);
        if (iPushActionListener != null) {
            iPushActionListener.onStateChanged(0);
        }
    }

    /* JADX INFO: renamed from: j */
    public final String m83537j() {
        return this.f75733l;
    }

    /* JADX INFO: renamed from: b */
    public final void m83525b(String str) {
        this.f75733l = str;
        this.f75731j.m83595a("APP_ALIAS", str);
    }

    /* JADX INFO: renamed from: a */
    public final void m83517a(String str, int i) {
        a aVarM83507d = m83507d(str);
        if (aVarM83507d != null) {
            aVarM83507d.m83541a(i, new Object[0]);
        } else {
            C24077o.m83645d("PushClientManager", "notifyStatusChanged token is null");
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized String m83499a(a aVar) {
        int i;
        this.f75734m.put(this.f75735n, aVar);
        i = this.f75735n;
        this.f75735n = i + 1;
        return Integer.toString(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public synchronized a m83507d(String str) {
        if (str != null) {
            try {
                int i = Integer.parseInt(str);
                a aVar = this.f75734m.get(i);
                this.f75734m.delete(i);
                return aVar;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m83520a(ArrayList<String> arrayList, IPushActionListener iPushActionListener) {
        Context context = this.f75729h;
        if (context == null) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(102);
                return;
            }
            return;
        }
        C24002z c24002z = new C24002z(true, context.getPackageName(), arrayList);
        c24002z.m83402a(500);
        if (this.f75738q) {
            if (!m83511n()) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(101);
                    return;
                }
                return;
            }
            if (!m83501a(this.f75727f)) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(1002);
                    return;
                }
                return;
            }
            this.f75727f = SystemClock.elapsedRealtime();
            String strM83499a = m83499a(new a(c24002z, iPushActionListener));
            c24002z.m83403b(strM83499a);
            if (TextUtils.isEmpty(this.f75732k)) {
                m83517a(strM83499a, 20001);
                return;
            }
            if (arrayList.size() < 0) {
                m83517a(strM83499a, 20002);
                return;
            }
            if (arrayList.size() + m83529c().size() > 500) {
                m83517a(strM83499a, 20004);
                return;
            }
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next().length() > 70) {
                    m83517a(strM83499a, 20003);
                    return;
                }
            }
            m83515a(c24002z);
            m83509e(strM83499a);
            return;
        }
        m83515a(c24002z);
        if (iPushActionListener != null) {
            iPushActionListener.onStateChanged(0);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m83527b(ArrayList<String> arrayList, IPushActionListener iPushActionListener) {
        Context context = this.f75729h;
        if (context == null) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(102);
                return;
            }
            return;
        }
        C24002z c24002z = new C24002z(false, context.getPackageName(), arrayList);
        c24002z.m83402a(500);
        if (this.f75738q) {
            if (!m83511n()) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(101);
                    return;
                }
                return;
            }
            if (!m83501a(this.f75728g)) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(1002);
                    return;
                }
                return;
            }
            this.f75728g = SystemClock.elapsedRealtime();
            String strM83499a = m83499a(new a(c24002z, iPushActionListener));
            c24002z.m83403b(strM83499a);
            if (TextUtils.isEmpty(this.f75732k)) {
                m83517a(strM83499a, 20001);
                return;
            }
            if (arrayList.size() < 0) {
                m83517a(strM83499a, 20002);
                return;
            }
            if (arrayList.size() > 500) {
                m83517a(strM83499a, 20004);
                return;
            }
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next().length() > 70) {
                    m83517a(strM83499a, 20003);
                    return;
                }
            }
            m83515a(c24002z);
            m83509e(strM83499a);
            return;
        }
        m83515a(c24002z);
        if (iPushActionListener != null) {
            iPushActionListener.onStateChanged(0);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m83513a(Intent intent, PushMessageCallback pushMessageCallback) {
        AbstractC24057o abstractC24057oCreateReceiverCommand = this.f75739r.createReceiverCommand(intent);
        Context context = m83498a().f75729h;
        if (abstractC24057oCreateReceiverCommand == null) {
            C24077o.m83632a("PushClientManager", "sendCommand, null command!");
            if (context != null) {
                C24077o.m83644c(context, "[执行指令失败]指令空！");
                return;
            }
            return;
        }
        AbstractC24036y abstractC24036yCreateReceiveTask = this.f75739r.createReceiveTask(abstractC24057oCreateReceiverCommand);
        if (abstractC24036yCreateReceiveTask == null) {
            C24077o.m83632a("PushClientManager", "sendCommand, null command task! pushCommand = ".concat(String.valueOf(abstractC24057oCreateReceiverCommand)));
            if (context != null) {
                C24077o.m83644c(context, "[执行指令失败]指令" + abstractC24057oCreateReceiverCommand + "任务空！");
                return;
            }
            return;
        }
        if (context != null && !(abstractC24057oCreateReceiverCommand instanceof C23990n)) {
            C24077o.m83636a(context, "[接收指令]".concat(String.valueOf(abstractC24057oCreateReceiverCommand)));
        }
        abstractC24036yCreateReceiveTask.m83473a(pushMessageCallback);
        C24053m.m83546a((AbstractRunnableC24052l) abstractC24036yCreateReceiveTask);
    }

    /* JADX INFO: renamed from: a */
    public final void m83515a(AbstractC24057o abstractC24057o) {
        Context context = m83498a().f75729h;
        if (abstractC24057o == null) {
            C24077o.m83632a("PushClientManager", "sendCommand, null command!");
            if (context != null) {
                C24077o.m83644c(context, "[执行指令失败]指令空！");
                return;
            }
            return;
        }
        AbstractRunnableC24052l abstractRunnableC24052lCreateTask = this.f75739r.createTask(abstractC24057o);
        if (abstractRunnableC24052lCreateTask == null) {
            C24077o.m83632a("PushClientManager", "sendCommand, null command task! pushCommand = ".concat(String.valueOf(abstractC24057o)));
            if (context != null) {
                C24077o.m83644c(context, "[执行指令失败]指令" + abstractC24057o + "任务空！");
                return;
            }
            return;
        }
        C24077o.m83645d("PushClientManager", "client--sendCommand, command = ".concat(String.valueOf(abstractC24057o)));
        C24053m.m83546a(abstractRunnableC24052lCreateTask);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m83509e(String str) {
        C24053m.m83547a(new RunnableC24051k(this, str));
    }

    /* JADX INFO: renamed from: k */
    public final int m83538k() {
        return this.f75740s;
    }

    /* JADX INFO: renamed from: l */
    public final long m83539l() {
        Context context = this.f75729h;
        if (context == null) {
            return -1L;
        }
        if (this.f75737p == null) {
            this.f75737p = Long.valueOf(C24088z.m83685b(context));
        }
        return this.f75737p.longValue();
    }

    /* JADX INFO: renamed from: n */
    private boolean m83511n() {
        if (this.f75736o == null) {
            this.f75736o = Boolean.valueOf(m83539l() >= 1230 && C24088z.m83694e(this.f75729h));
        }
        return this.f75736o.booleanValue();
    }

    /* JADX INFO: renamed from: com.vivo.push.e$a */
    /* JADX INFO: compiled from: PushClientManager.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        private IPushActionListener f75741a;

        /* JADX INFO: renamed from: b */
        private C23979c f75742b;

        /* JADX INFO: renamed from: c */
        private IPushActionListener f75743c;

        /* JADX INFO: renamed from: d */
        private Runnable f75744d;

        /* JADX INFO: renamed from: e */
        private Object[] f75745e;

        public a(C23979c c23979c, IPushActionListener iPushActionListener) {
            this.f75742b = c23979c;
            this.f75741a = iPushActionListener;
        }

        /* JADX INFO: renamed from: a */
        public final void m83541a(int i, Object... objArr) {
            this.f75745e = objArr;
            IPushActionListener iPushActionListener = this.f75743c;
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(i);
            }
            IPushActionListener iPushActionListener2 = this.f75741a;
            if (iPushActionListener2 != null) {
                iPushActionListener2.onStateChanged(i);
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m83543a(Runnable runnable) {
            this.f75744d = runnable;
        }

        /* JADX INFO: renamed from: a */
        public final void m83540a() {
            Runnable runnable = this.f75744d;
            if (runnable == null) {
                C24077o.m83632a("PushClientManager", "task is null");
            } else {
                runnable.run();
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m83542a(IPushActionListener iPushActionListener) {
            this.f75743c = iPushActionListener;
        }

        /* JADX INFO: renamed from: b */
        public final Object[] m83544b() {
            return this.f75745e;
        }
    }
}
