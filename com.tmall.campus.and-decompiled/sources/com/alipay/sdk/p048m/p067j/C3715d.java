package com.alipay.sdk.p048m.p067j;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.alipay.sdk.p048m.p069k.C3718a;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.alipay.sdk.p048m.p073m.C3731a;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.alipay.sdk.p048m.p087u.C3786n;
import com.baidu.mobads.sdk.internal.C5750cb;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alipay.sdk.m.j.d */
/* JADX INFO: loaded from: classes2.dex */
public class C3715d {

    /* JADX INFO: renamed from: a */
    public static final int f5067a = 1010;

    /* JADX INFO: renamed from: b */
    public static a f5068b;

    /* JADX INFO: renamed from: com.alipay.sdk.m.j.d$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo2591a(boolean z, JSONObject jSONObject, String str);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m2590a(C3770a c3770a, Context context) {
        return C3786n.m3019a(c3770a, context, (List<C3731a.b>) Collections.singletonList(new C3731a.b("com.taobao.taobao", 0, "")), false);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m2589a(C3770a c3770a, Activity activity, int i, String str, String str2, a aVar) {
        try {
            C3718a.m2600a(c3770a, C3719b.f5131l, C3719b.f5150u0);
            activity.startActivityForResult(new Intent(str2, Uri.parse(str)), i);
            f5068b = aVar;
            return true;
        } catch (Throwable th) {
            aVar.mo2591a(false, null, "UNKNOWN_ERROR");
            C3718a.m2602a(c3770a, C3719b.f5131l, C3719b.f5158y0, th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m2588a(C3770a c3770a, int i, int i2, Intent intent) {
        if (i != 1010 || intent == null) {
            return false;
        }
        a aVar = f5068b;
        if (aVar == null) {
            return true;
        }
        f5068b = null;
        if (i2 == -1) {
            C3718a.m2601a(c3770a, C3719b.f5131l, C3719b.f5156x0, intent.toUri(1));
            aVar.mo2591a(true, C3786n.m3015a(intent), C5750cb.f21390k);
        } else if (i2 != 0) {
            C3718a.m2606b(c3770a, C3719b.f5131l, C3719b.f5154w0, "" + i2);
        } else {
            C3718a.m2601a(c3770a, C3719b.f5131l, C3719b.f5152v0, intent.toUri(1));
            aVar.mo2591a(false, null, "CANCELED");
        }
        return true;
    }
}
