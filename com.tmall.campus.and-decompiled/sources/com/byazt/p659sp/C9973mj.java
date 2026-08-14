package com.byazt.p659sp;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.byazt.p479kg.InterfaceC8604i;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.sp.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 4, 120})
public final class C9973mj {

    /* JADX INFO: renamed from: vf */
    public static AbstractC9959a<C9977qa> f44862vf = new AbstractC9959a<C9977qa>() { // from class: com.byazt.sp.mj.1
        @Override // com.byazt.p659sp.AbstractC9959a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public C9977qa mo48095vf(Object... objArr) {
            return new C9977qa((Context) objArr[0]);
        }
    };

    @AnyThread
    /* JADX INFO: renamed from: vf */
    public static void m48129vf(@NonNull Context context) {
        f44862vf.m48094a(context).m48150a();
    }

    @WorkerThread
    /* JADX INFO: renamed from: vf */
    public static String m48126vf(SharedPreferences sharedPreferences) {
        SystemClock.elapsedRealtime();
        return C9963dt.m48106vf(sharedPreferences);
    }

    @Nullable
    @WorkerThread
    /* JADX INFO: renamed from: vf */
    public static Map<String, String> m48128vf(@NonNull Context context, @NonNull SharedPreferences sharedPreferences) {
        SystemClock.elapsedRealtime();
        C9977qa c9977qaM48094a = f44862vf.m48094a(context);
        return c9977qaM48094a.m48152vf(c9977qaM48094a.m48151vf() instanceof C9971l ? 200 : 100);
    }

    @Nullable
    @AnyThread
    /* JADX INFO: renamed from: vf */
    public static String m48127vf(@Nullable JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optString("id", null);
        }
        return null;
    }

    @AnyThread
    /* JADX INFO: renamed from: vf */
    public static void m48130vf(@Nullable InterfaceC8604i interfaceC8604i) {
        C9977qa.m48145vf(interfaceC8604i);
    }
}
