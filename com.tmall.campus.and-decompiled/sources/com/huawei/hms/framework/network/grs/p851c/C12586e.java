package com.huawei.hms.framework.network.grs.p851c;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.local.model.C12606a;
import com.huawei.hms.framework.network.grs.p849a.C12566a;
import com.huawei.hms.framework.network.grs.p849a.C12568c;
import com.huawei.hms.framework.network.grs.p850b.C12571b;
import com.huawei.hms.framework.network.grs.p851c.p852a.C12578a;
import com.huawei.hms.framework.network.grs.p851c.p853b.C12582c;
import com.huawei.hms.framework.network.grs.p851c.p853b.C12583d;
import com.huawei.hms.framework.network.grs.p854d.C12602d;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.c.e */
/* JADX INFO: loaded from: classes5.dex */
public class C12586e implements InterfaceC12577a {

    /* JADX INFO: renamed from: a */
    private static final String f53188a = "e";

    /* JADX INFO: renamed from: b */
    private GrsBaseInfo f53189b;

    /* JADX INFO: renamed from: c */
    private Context f53190c;

    /* JADX INFO: renamed from: d */
    private C12566a f53191d;

    /* JADX INFO: renamed from: e */
    private C12587f f53192e;

    /* JADX INFO: renamed from: k */
    private C12583d f53198k;

    /* JADX INFO: renamed from: l */
    private C12582c f53199l;

    /* JADX INFO: renamed from: f */
    private ArrayList<Future<C12587f>> f53193f = new ArrayList<>();

    /* JADX INFO: renamed from: g */
    private ArrayList<C12587f> f53194g = new ArrayList<>();

    /* JADX INFO: renamed from: h */
    private JSONArray f53195h = new JSONArray();

    /* JADX INFO: renamed from: i */
    private ArrayList<String> f53196i = new ArrayList<>();

    /* JADX INFO: renamed from: j */
    private ArrayList<String> f53197j = new ArrayList<>();

    /* JADX INFO: renamed from: m */
    private long f53200m = 1;

    public C12586e(C12582c c12582c, C12566a c12566a) {
        this.f53199l = c12582c;
        this.f53189b = c12582c.m56547b();
        this.f53190c = c12582c.m56545a();
        this.f53191d = c12566a;
        m56563b();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0094 A[LOOP:0: B:3:0x0005->B:38:0x0094, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C12587f m56560a(ExecutorService executorService, ArrayList<String> arrayList, String str, C12568c c12568c) {
        boolean z;
        C12587f c12587f;
        C12587f c12587f2 = null;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                break;
            }
            String str2 = arrayList.get(i);
            if (!TextUtils.isEmpty(str2)) {
                Future<C12587f> futureSubmit = executorService.submit(new C12579b(str2, i, this, this.f53190c, str, this.f53189b, c12568c).m56540g());
                this.f53193f.add(futureSubmit);
                z = true;
                try {
                    c12587f = futureSubmit.get(this.f53200m, TimeUnit.SECONDS);
                } catch (InterruptedException e) {
                    e = e;
                } catch (CancellationException unused) {
                } catch (ExecutionException e2) {
                    e = e2;
                } catch (TimeoutException unused2) {
                }
                if (c12587f != null) {
                    try {
                        if (c12587f.m56597m()) {
                            Logger.m56457i(f53188a, "grs request return body is not null and is OK.");
                        } else {
                            z = false;
                        }
                        c12587f2 = c12587f;
                    } catch (InterruptedException e3) {
                        e = e3;
                        c12587f2 = c12587f;
                        Logger.m56462w(f53188a, "the current thread was interrupted while waiting", e);
                    } catch (CancellationException unused3) {
                        c12587f2 = c12587f;
                        Logger.m56457i(f53188a, "{requestServer} the computation was cancelled");
                    } catch (ExecutionException e4) {
                        e = e4;
                        c12587f2 = c12587f;
                        Logger.m56462w(f53188a, "the computation threw an ExecutionException", e);
                        z = false;
                    } catch (TimeoutException unused4) {
                        c12587f2 = c12587f;
                        Logger.m56461w(f53188a, "the wait timed out");
                        z = false;
                    }
                    if (!z) {
                        Logger.m56459v(f53188a, "needBreak is true so need break current circulation");
                        break;
                    }
                    i++;
                }
            }
            z = false;
            if (!z) {
            }
        }
        return m56561b(c12587f2);
    }

    /* JADX INFO: renamed from: b */
    private C12587f m56561b(C12587f c12587f) throws ExecutionException, InterruptedException, TimeoutException {
        String str;
        String str2;
        int size = this.f53193f.size();
        for (int i = 0; i < size && (c12587f == null || !c12587f.m56597m()); i++) {
            try {
                c12587f = this.f53193f.get(i).get(40000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                e = e;
                str = f53188a;
                str2 = "{checkResponse} when check result, find InterruptedException, check others";
                Logger.m56462w(str, str2, e);
            } catch (CancellationException unused) {
                Logger.m56457i(f53188a, "{checkResponse} when check result, find CancellationException, check others");
            } catch (ExecutionException e2) {
                e = e2;
                str = f53188a;
                str2 = "{checkResponse} when check result, find ExecutionException, check others";
                Logger.m56462w(str, str2, e);
            } catch (TimeoutException unused2) {
                Logger.m56461w(f53188a, "{checkResponse} when check result, find TimeoutException, cancel current request task");
                if (!this.f53193f.get(i).isCancelled()) {
                    this.f53193f.get(i).cancel(true);
                }
            }
        }
        return c12587f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public C12587f m56562b(ExecutorService executorService, String str, C12568c c12568c) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C12587f c12587fM56560a = m56560a(executorService, this.f53197j, str, c12568c);
        int iM56585b = c12587fM56560a == null ? 0 : c12587fM56560a.m56585b();
        String str2 = f53188a;
        Logger.m56460v(str2, "use 2.0 interface return http's code is：{%s}", Integer.valueOf(iM56585b));
        if (iM56585b == 404 || iM56585b == 401) {
            if (TextUtils.isEmpty(m56564c()) && TextUtils.isEmpty(this.f53189b.getAppName())) {
                Logger.m56457i(str2, "request grs server use 1.0 API must set appName,please check.");
                return null;
            }
            this.f53193f.clear();
            Logger.m56457i(str2, "this env has not deploy new interface,so use old interface.");
            c12587fM56560a = m56560a(executorService, this.f53196i, str, c12568c);
        }
        C12589h.m56599a(new ArrayList(this.f53194g), SystemClock.elapsedRealtime() - jElapsedRealtime, this.f53195h, this.f53190c);
        return c12587fM56560a;
    }

    /* JADX INFO: renamed from: b */
    private void m56563b() {
        C12583d c12583dM56531a = C12578a.m56531a(this.f53190c);
        if (c12583dM56531a == null) {
            Logger.m56461w(f53188a, "g*s***_se****er_conf*** maybe has a big error");
            return;
        }
        m56567a(c12583dM56531a);
        List<String> listM56550a = c12583dM56531a.m56550a();
        if (listM56550a == null || listM56550a.size() <= 0) {
            Logger.m56459v(f53188a, "maybe grs_base_url config with [],please check.");
            return;
        }
        if (listM56550a.size() > 10) {
            throw new IllegalArgumentException("grs_base_url's count is larger than MAX value 10");
        }
        String strM56556c = c12583dM56531a.m56556c();
        String strM56554b = c12583dM56531a.m56554b();
        if (listM56550a.size() > 0) {
            for (String str : listM56550a) {
                if (str.startsWith("https://")) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    Locale locale = Locale.ROOT;
                    Object[] objArr = new Object[1];
                    objArr[0] = TextUtils.isEmpty(m56564c()) ? this.f53189b.getAppName() : m56564c();
                    sb.append(String.format(locale, strM56556c, objArr));
                    String grsReqParamJoint = this.f53189b.getGrsReqParamJoint(false, false, "1.0", this.f53190c);
                    if (!TextUtils.isEmpty(grsReqParamJoint)) {
                        sb.append("?");
                        sb.append(grsReqParamJoint);
                    }
                    this.f53196i.add(sb.toString());
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str);
                    sb2.append(strM56554b);
                    String grsReqParamJoint2 = this.f53189b.getGrsReqParamJoint(false, false, m56564c(), this.f53190c);
                    if (!TextUtils.isEmpty(grsReqParamJoint2)) {
                        sb2.append("?");
                        sb2.append(grsReqParamJoint2);
                    }
                    this.f53197j.add(sb2.toString());
                } else {
                    Logger.m56461w(f53188a, "grs server just support https scheme url,please check.");
                }
            }
        }
        Logger.m56460v(f53188a, "request to GRS server url is{%s} and {%s}", this.f53196i, this.f53197j);
    }

    /* JADX INFO: renamed from: c */
    private String m56564c() {
        C12571b c12571bM56519a = C12571b.m56519a(this.f53190c.getPackageName(), this.f53189b);
        C12606a c12606aM56521a = c12571bM56519a != null ? c12571bM56519a.m56521a() : null;
        if (c12606aM56521a == null) {
            return "";
        }
        String strM56657b = c12606aM56521a.m56657b();
        Logger.m56460v(f53188a, "get appName from local assets is{%s}", strM56657b);
        return strM56657b;
    }

    /* JADX INFO: renamed from: a */
    public C12583d m56565a() {
        return this.f53198k;
    }

    /* JADX INFO: renamed from: a */
    public C12587f m56566a(ExecutorService executorService, String str, C12568c c12568c) {
        String str2;
        String str3;
        if (this.f53196i == null || this.f53197j == null) {
            return null;
        }
        try {
            return (C12587f) executorService.submit(new CallableC12585d(this, executorService, str, c12568c)).get(m56565a() != null ? r0.m56557d() : 10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e = e;
            str2 = f53188a;
            str3 = "{submitExcutorTaskWithTimeout} the current thread was interrupted while waiting";
            Logger.m56462w(str2, str3, e);
            return null;
        } catch (CancellationException unused) {
            Logger.m56457i(f53188a, "{submitExcutorTaskWithTimeout} the computation was cancelled");
            return null;
        } catch (ExecutionException e2) {
            e = e2;
            str2 = f53188a;
            str3 = "{submitExcutorTaskWithTimeout} the computation threw an ExecutionException";
            Logger.m56462w(str2, str3, e);
            return null;
        } catch (TimeoutException unused2) {
            Logger.m56461w(f53188a, "{submitExcutorTaskWithTimeout} the wait timed out");
            return null;
        } catch (Exception e3) {
            e = e3;
            str2 = f53188a;
            str3 = "{submitExcutorTaskWithTimeout} catch Exception";
            Logger.m56462w(str2, str3, e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m56567a(C12583d c12583d) {
        this.f53198k = c12583d;
    }

    @Override // com.huawei.hms.framework.network.grs.p851c.InterfaceC12577a
    /* JADX INFO: renamed from: a */
    public synchronized void mo56530a(C12587f c12587f) {
        this.f53194g.add(c12587f);
        C12587f c12587f2 = this.f53192e;
        if (c12587f2 != null && c12587f2.m56597m()) {
            Logger.m56459v(f53188a, "grsResponseResult is ok");
            return;
        }
        if (c12587f.m56596l()) {
            Logger.m56457i(f53188a, "GRS server open 503 limiting strategy.");
            C12602d.m56648a(this.f53189b.getGrsParasKey(false, true, this.f53190c), new C12602d.a(c12587f.m56594j(), SystemClock.elapsedRealtime()));
            return;
        }
        if (!c12587f.m56597m()) {
            Logger.m56459v(f53188a, "grsResponseResult has exception so need return");
            return;
        }
        this.f53192e = c12587f;
        this.f53191d.m56487a(this.f53189b, c12587f, this.f53190c, this.f53199l);
        for (int i = 0; i < this.f53193f.size(); i++) {
            if (!this.f53196i.get(i).equals(c12587f.m56595k()) && !this.f53197j.get(i).equals(c12587f.m56595k()) && !this.f53193f.get(i).isCancelled()) {
                Logger.m56457i(f53188a, "future cancel");
                this.f53193f.get(i).cancel(true);
            }
        }
    }
}
