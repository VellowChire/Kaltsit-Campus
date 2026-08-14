package com.byazt.dmn;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Looper;
import android.os.Process;
import com.byazt.aze.C7134h;
import com.byazt.aze.C7142vf;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.dmn.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 21, 73})
public class C7535i {
    /* JADX INFO: renamed from: vf */
    public static JSONObject m32209vf(boolean z) throws JSONException {
        StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("thread_number", 1);
        jSONObject.put("mainStackFromTrace", C7134h.m29155vf(stackTrace));
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public static String m32208vf(Context context, int i) {
        ActivityManager.ProcessErrorStateInfo processErrorStateInfoM29210vf = C7142vf.m29210vf(context, i);
        if (processErrorStateInfoM29210vf == null || Process.myPid() != processErrorStateInfoM29210vf.pid) {
            return null;
        }
        return C7533a.m32204vf(processErrorStateInfoM29210vf);
    }
}
