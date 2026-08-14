package com.amap.api.col.p0933l;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.fx */
/* JADX INFO: compiled from: AAIDManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class C3962fx {

    /* JADX INFO: renamed from: a */
    public static C3962fx f6937a = null;

    /* JADX INFO: renamed from: b */
    public static boolean f6938b = false;

    /* JADX INFO: renamed from: c */
    public static boolean f6939c = false;

    /* JADX INFO: renamed from: d */
    public Context f6940d;

    public C3962fx(Context context) {
        this.f6940d = context;
    }

    /* JADX INFO: renamed from: a */
    public static C3962fx m4598a(Context context) {
        if (f6937a == null) {
            synchronized (C3962fx.class) {
                try {
                    if (f6937a == null) {
                        f6937a = new C3962fx(context);
                    }
                } finally {
                }
            }
        }
        return f6937a;
    }

    /* JADX INFO: renamed from: a */
    public final String m4603a() {
        String strM4561c = "";
        try {
            if (C3959fu.f6926d) {
                strM4561c = C3958ft.m4561c(this.f6940d);
                long jM4563d = C3958ft.m4563d(this.f6940d);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (TextUtils.isEmpty(strM4561c)) {
                    C4047ja.m5149a().m5156a(new AbstractRunnableC4048jb() { // from class: com.amap.api.col.3l.fx.1
                        @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
                        public final void runTask() {
                            try {
                                if (C3962fx.f6938b) {
                                    boolean unused = C3962fx.f6938b = false;
                                    return;
                                }
                                boolean unused2 = C3962fx.f6938b = true;
                                C3960fv c3960fv = new C3960fv(C3962fx.this.f6940d);
                                new C4012ht();
                                C4021ib c4021ibM4966a = C4012ht.m4966a(c3960fv);
                                if (c4021ibM4966a != null) {
                                    JSONObject jSONObject = new JSONObject(C3957fs.m4528a(C3961fw.m4587a(c4021ibM4966a.f7381a, C3957fs.m4543c("YWDR1a2R2WEd0M3RXdHRocg==").getBytes())));
                                    if (jSONObject.optBoolean("suc")) {
                                        C3958ft.m4568f(C3962fx.this.f6940d, c3960fv.f6927a);
                                        C3958ft.m4570g(C3962fx.this.f6940d, c3960fv.f6928b);
                                        C3958ft.m4572h(C3962fx.this.f6940d, c3960fv.f6929c);
                                        C3958ft.m4574i(C3962fx.this.f6940d, c3960fv.f6930d);
                                        C3958ft.m4576j(C3962fx.this.f6940d, c3960fv.f6931e);
                                        C3958ft.m4578k(C3962fx.this.f6940d, c3960fv.f6932f);
                                        C3958ft.m4580l(C3962fx.this.f6940d, c3960fv.f6933g);
                                        C3958ft.m4560b(C3962fx.this.f6940d, c3960fv.f6935i);
                                        C3958ft.m4582m(C3962fx.this.f6940d, c3960fv.f6934h);
                                        C3958ft.m4557a(C3962fx.this.f6940d, SystemClock.elapsedRealtime());
                                        String strOptString = jSONObject.optString("aaid", "");
                                        String strOptString2 = jSONObject.optString("resetToken", "");
                                        String strOptString3 = jSONObject.optString("uabc", "");
                                        if (!TextUtils.isEmpty(strOptString)) {
                                            C3958ft.m4562c(C3962fx.this.f6940d, strOptString);
                                        }
                                        if (!TextUtils.isEmpty(strOptString2)) {
                                            C3958ft.m4566e(C3962fx.this.f6940d, strOptString2);
                                        }
                                        if (!TextUtils.isEmpty(strOptString3)) {
                                            C3958ft.m4564d(C3962fx.this.f6940d, strOptString3);
                                        }
                                    }
                                }
                                boolean unused3 = C3962fx.f6938b = false;
                            } catch (Throwable unused4) {
                                boolean unused5 = C3962fx.f6938b = false;
                            }
                        }
                    });
                } else if (jElapsedRealtime - jM4563d > C3959fu.f6924b) {
                    C4047ja.m5149a().m5156a(new AbstractRunnableC4048jb() { // from class: com.amap.api.col.3l.fx.2
                        @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
                        public final void runTask() {
                            try {
                                if (C3962fx.f6939c) {
                                    boolean unused = C3962fx.f6939c = false;
                                    return;
                                }
                                boolean unused2 = C3962fx.f6939c = true;
                                C3963fy c3963fy = new C3963fy(C3962fx.this.f6940d);
                                new C4012ht();
                                C4021ib c4021ibM4966a = C4012ht.m4966a(c3963fy);
                                if (c4021ibM4966a != null) {
                                    JSONObject jSONObject = new JSONObject(C3957fs.m4528a(C3961fw.m4587a(c4021ibM4966a.f7381a, C3957fs.m4543c("YWDR1a2R2WEd0M3RXdHRocg==").getBytes())));
                                    if (jSONObject.optBoolean("suc")) {
                                        C3958ft.m4568f(C3962fx.this.f6940d, c3963fy.f6943a);
                                        C3958ft.m4570g(C3962fx.this.f6940d, c3963fy.f6944b);
                                        C3958ft.m4572h(C3962fx.this.f6940d, c3963fy.f6945c);
                                        C3958ft.m4574i(C3962fx.this.f6940d, c3963fy.f6946d);
                                        C3958ft.m4576j(C3962fx.this.f6940d, c3963fy.f6947e);
                                        C3958ft.m4578k(C3962fx.this.f6940d, c3963fy.f6948f);
                                        C3958ft.m4580l(C3962fx.this.f6940d, c3963fy.f6949g);
                                        C3958ft.m4560b(C3962fx.this.f6940d, c3963fy.f6951i);
                                        C3958ft.m4582m(C3962fx.this.f6940d, c3963fy.f6950h);
                                        C3958ft.m4557a(C3962fx.this.f6940d, SystemClock.elapsedRealtime());
                                        String strOptString = jSONObject.optString("aaid", "");
                                        String strOptString2 = jSONObject.optString("resetToken", "");
                                        String strOptString3 = jSONObject.optString("uabc", "");
                                        if (!TextUtils.isEmpty(strOptString)) {
                                            C3958ft.m4562c(C3962fx.this.f6940d, strOptString);
                                        }
                                        if (!TextUtils.isEmpty(strOptString2)) {
                                            C3958ft.m4566e(C3962fx.this.f6940d, strOptString2);
                                        }
                                        if (!TextUtils.isEmpty(strOptString3)) {
                                            C3958ft.m4564d(C3962fx.this.f6940d, strOptString3);
                                        }
                                    }
                                }
                                boolean unused3 = C3962fx.f6939c = false;
                            } catch (Throwable unused4) {
                                boolean unused5 = C3962fx.f6939c = false;
                            }
                        }
                    });
                }
            }
        } catch (Throwable unused) {
        }
        return strM4561c;
    }
}
