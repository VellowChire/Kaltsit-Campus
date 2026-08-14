package com.unionpay;

import android.content.Context;
import android.text.TextUtils;
import com.unionpay.p1577a.C23837c;
import com.unionpay.p1577a.C23838d;
import com.unionpay.utils.C23892b;
import com.unionpay.utils.C23900j;

/* JADX INFO: renamed from: com.unionpay.d */
/* JADX INFO: loaded from: classes8.dex */
final class RunnableC23857d implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ String f75407a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ String f75408b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Context f75409c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ String f75410d;

    public RunnableC23857d(String str, String str2, Context context, String str3) {
        this.f75407a = str;
        this.f75408b = str2;
        this.f75409c = context;
        this.f75410d = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            String str = String.format(this.f75407a, C23892b.m83278b(this.f75408b));
            C23900j.m83304a("uppay", "merUrl: " + str);
            C23838d c23838d = new C23838d(str);
            String strM83267a = C23892b.m83267a(this.f75409c);
            C23837c c23837c = new C23837c(c23838d, strM83267a);
            int iM83177a = TextUtils.isEmpty(this.f75408b) ? 22 : c23837c.m83177a();
            if (iM83177a == 0) {
                UPPayAssistEx.m83134a(this.f75409c, c23837c.m83178b(), this.f75410d);
                return;
            }
            if (iM83177a == 22) {
                String str2 = String.format(this.f75407a, "conf_mode_02");
                C23900j.m83304a("uppay", "baseUrl: " + str2);
                c23838d.m83182b(str2);
                C23837c c23837c2 = new C23837c(c23838d, strM83267a);
                if (c23837c2.m83177a() == 0) {
                    UPPayAssistEx.m83134a(this.f75409c, c23837c2.m83178b(), this.f75410d);
                }
            }
        } catch (Exception unused) {
        }
    }
}
