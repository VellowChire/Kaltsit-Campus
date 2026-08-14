package com.kwad.sdk.p1162m;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15621i;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.m.f */
/* JADX INFO: loaded from: classes5.dex */
public class C15451f {
    public static final String TAG = "Ranger_" + C15451f.class.getSimpleName();

    /* JADX INFO: renamed from: dC */
    public static void m70308dC(final String str) {
        C15621i.schedule(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.m.f.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                String str2 = str;
                if (TextUtils.isEmpty(str2)) {
                    C14994c.m68256w(C15451f.TAG, "config is empty");
                    return;
                }
                C15449d c15449dM70311hy = C15451f.m70311hy(str2);
                if (c15449dM70311hy != null) {
                    C14994c.m68247d(C15451f.TAG, "config:" + c15449dM70311hy.toJson().toString());
                }
                if (c15449dM70311hy == null || c15449dM70311hy.m70291TK()) {
                    return;
                }
                C15451f.m70307d(c15449dM70311hy);
            }
        }, 0L, TimeUnit.SECONDS);
    }

    /* JADX INFO: renamed from: hy */
    public static C15449d m70311hy(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            C15449d c15449d = new C15449d();
            c15449d.parseJson(jSONObject);
            return c15449d;
        } catch (Exception e) {
            C14994c.m68257w(TAG, e);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m70307d(@NonNull C15449d c15449d) {
        if (new Random().nextFloat() >= c15449d.sampleRate) {
            C14994c.m68247d(TAG, "config.sampleRate：" + c15449d.sampleRate + " return");
            return;
        }
        if (c15449d.m70292TL()) {
            m70306a(c15449d);
        }
        if (c15449d.m70293TM()) {
            m70309e(c15449d);
        }
        if (c15449d.m70294TN()) {
            m70310f(c15449d);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m70306a(@NonNull C15449d c15449d) {
        try {
            C15438a.m70235a(c15449d);
        } catch (Throwable th) {
            C14994c.m68249e(TAG, Log.getStackTraceString(th));
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m70309e(C15449d c15449d) {
        C15448c.m70278TI().m70288c(c15449d);
    }

    /* JADX INFO: renamed from: f */
    private static void m70310f(final C15449d c15449d) {
        GlobalThreadPools.m69215NX().execute(new Runnable() { // from class: com.kwad.sdk.m.f.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C15441b.m70245TD().m70267b(c15449d);
                    C15441b.m70245TD().m70266TF();
                    C15441b.m70245TD().clearAll();
                    C15441b.m70245TD().start();
                } catch (Exception e) {
                    C14994c.m68249e(C15451f.TAG, Log.getStackTraceString(e));
                }
            }
        });
    }
}
