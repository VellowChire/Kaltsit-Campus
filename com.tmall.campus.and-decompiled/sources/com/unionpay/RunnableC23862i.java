package com.unionpay;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.ubixnow.ooooo.o0OO000;
import com.unionpay.p1577a.C23837c;
import com.unionpay.p1577a.C23838d;
import com.unionpay.utils.C23892b;
import com.unionpay.utils.C23900j;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.unionpay.i */
/* JADX INFO: loaded from: classes8.dex */
final class RunnableC23862i implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ String f75417a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ String f75418b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Context f75419c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ String f75420d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ IUnionCallback f75421e;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ C23860g f75422f;

    public RunnableC23862i(C23860g c23860g, String str, String str2, Context context, String str3, IUnionCallback iUnionCallback) {
        this.f75422f = c23860g;
        this.f75417a = str;
        this.f75418b = str2;
        this.f75419c = context;
        this.f75420d = str3;
        this.f75421e = iUnionCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f75422f.f75412a.sendEmptyMessageDelayed(1006, 5000L);
            String str = String.format(this.f75417a, C23892b.m83278b(this.f75418b));
            C23900j.m83304a("uppay", "merUrl: " + str);
            C23838d c23838d = new C23838d(str);
            String strM83267a = C23892b.m83267a(this.f75419c);
            C23837c c23837c = new C23837c(c23838d, strM83267a);
            int iM83177a = TextUtils.isEmpty(this.f75418b) ? 22 : c23837c.m83177a();
            if (iM83177a == 0) {
                ArrayList<String> arrayListM83220a = this.f75422f.m83220a(this.f75419c, c23837c.m83178b(), this.f75420d);
                if (this.f75422f.f75412a != null) {
                    this.f75422f.f75412a.removeMessages(1006);
                    if (this.f75422f.f75413b || this.f75422f.f75414c == null) {
                        return;
                    }
                    Message messageObtainMessage = this.f75422f.f75412a.obtainMessage();
                    messageObtainMessage.what = 1007;
                    Bundle bundle = new Bundle();
                    bundle.putStringArrayList("directApps", arrayListM83220a);
                    messageObtainMessage.setData(bundle);
                    this.f75422f.f75412a.sendMessage(messageObtainMessage);
                    return;
                }
                return;
            }
            if (iM83177a != 22) {
                if (this.f75422f.f75412a != null) {
                    this.f75422f.f75412a.removeMessages(1006);
                }
                if (this.f75422f.f75413b || this.f75422f.f75414c == null) {
                    return;
                }
                this.f75421e.onError(UPPayAssistEx.SDK_TYPE, "network error");
                C23860g.m83224c(this.f75422f);
                return;
            }
            String str2 = String.format(this.f75417a, "conf_mode_02");
            c23838d.m83182b(str2);
            C23900j.m83304a("uppay", "baseUrl: " + str2);
            C23837c c23837c2 = new C23837c(c23838d, strM83267a);
            int iM83177a2 = c23837c2.m83177a();
            if (this.f75422f.f75412a != null) {
                this.f75422f.f75412a.removeMessages(1006);
            }
            if (iM83177a2 != 0) {
                if (this.f75422f.f75413b || this.f75422f.f75414c == null) {
                    return;
                }
                this.f75421e.onError(UPPayAssistEx.SDK_TYPE, "network error");
                C23860g.m83224c(this.f75422f);
                return;
            }
            ArrayList<String> arrayListM83220a2 = this.f75422f.m83220a(this.f75419c, c23837c2.m83178b(), this.f75420d);
            if (this.f75422f.f75413b || this.f75422f.f75414c == null || this.f75422f.f75412a == null) {
                return;
            }
            Message messageObtainMessage2 = this.f75422f.f75412a.obtainMessage();
            messageObtainMessage2.what = 1007;
            Bundle bundle2 = new Bundle();
            bundle2.putStringArrayList("directApps", arrayListM83220a2);
            messageObtainMessage2.setData(bundle2);
            this.f75422f.f75412a.sendMessage(messageObtainMessage2);
        } catch (Exception unused) {
            if (this.f75422f.f75412a != null) {
                this.f75422f.f75412a.removeMessages(1006);
            }
            if (this.f75422f.f75413b || this.f75422f.f75414c == null) {
                return;
            }
            this.f75421e.onError(o0OO000.OooO0OO.OooO0oo, "unknown error");
            C23860g.m83224c(this.f75422f);
        }
    }
}
