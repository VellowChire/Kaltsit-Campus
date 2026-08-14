package p007cj.mobile.p013jt.core.modle;

import android.content.Context;
import android.content.SharedPreferences;
import com.taobao.android.weex_framework.common.MUSConfig;
import org.json.JSONObject;
import p007cj.mobile.p013jt.common.cryptor.C2145a;
import p007cj.mobile.p013jt.common.net.C2173e;
import p007cj.mobile.p013jt.common.net.C2175g;
import p007cj.mobile.p013jt.common.utils.C2310e1;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;

/* JADX INFO: renamed from: cj.mobile.jt.core.modle.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2460c0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2462d0 f3668a;

    public RunnableC2460c0(C2462d0 c2462d0) {
        this.f3668a = c2462d0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArr;
        Context appContext = JuTuiAdSdk.getAppContext();
        boolean z = true;
        this.f3668a.f3670a = appContext.getSharedPreferences("jutui_sp", 0).getInt("useSecurityDL", 1) == 1;
        try {
            this.f3668a.f3671b = C2310e1.m1475a(appContext.getSharedPreferences("jutui_sp", 0).getString("black_scheme", ""), Integer.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
        C2173e c2173e = new C2173e(C2145a.m1311a("bok3D7vZNfs86epfSI6_rvRnK-t4eLRxHl60qz4KFBhsQdYIKsHPhYibiZ9v_44g") + "/JTConfig.txt");
        C2175g c2175gM1348a = c2173e.m1348a(c2173e.mo1353a(false));
        if (c2175gM1348a == null || (bArr = c2175gM1348a.f3066b) == null) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(new String(bArr)).optJSONObject(MUSConfig.ANDROID);
            if (jSONObjectOptJSONObject == null) {
                return;
            }
            int iOptInt = jSONObjectOptJSONObject.optInt("securityDL", 0);
            C2462d0 c2462d0 = this.f3668a;
            if (iOptInt != 1) {
                z = false;
            }
            c2462d0.f3670a = z;
            SharedPreferences.Editor editorEdit = appContext.getSharedPreferences("jutui_sp", 0).edit();
            editorEdit.putInt("useSecurityDL", iOptInt);
            editorEdit.commit();
            String strOptString = jSONObjectOptJSONObject.optString("black_scheme", "");
            this.f3668a.f3671b = C2310e1.m1475a(strOptString, Integer.class);
            SharedPreferences.Editor editorEdit2 = appContext.getSharedPreferences("jutui_sp", 0).edit();
            editorEdit2.putString("black_scheme", strOptString);
            editorEdit2.commit();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
