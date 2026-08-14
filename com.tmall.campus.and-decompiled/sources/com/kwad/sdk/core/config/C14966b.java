package com.kwad.sdk.core.config;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.core.config.item.AbstractC14971b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15591bq;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.config.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14966b {
    public static final Map<String, Set<AbstractC14971b>> aMW = new ConcurrentHashMap();
    private static SharedPreferences aMX = null;

    /* JADX INFO: renamed from: a */
    public static <T> void m68073a(@NonNull AbstractC14971b<T> abstractC14971b) {
        String key = abstractC14971b.getKey();
        if (TextUtils.isEmpty(key)) {
            return;
        }
        Set<AbstractC14971b> setM68076ei = m68076ei(key);
        if (setM68076ei == null) {
            setM68076ei = new CopyOnWriteArraySet<>();
            aMW.put(key, setM68076ei);
        }
        setM68076ei.add(abstractC14971b);
    }

    @Nullable
    /* JADX INFO: renamed from: ei */
    private static Set<AbstractC14971b> m68076ei(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return aMW.get(str);
    }

    /* JADX INFO: renamed from: k */
    public static void m68077k(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        for (String str : aMW.keySet()) {
            Set<AbstractC14971b> set = aMW.get(str);
            if (set != null && !set.isEmpty() && jSONObject.has(str)) {
                for (AbstractC14971b abstractC14971b : set) {
                    if (abstractC14971b != null) {
                        abstractC14971b.mo68222l(jSONObject);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ji */
    private static SharedPreferences m68069Ji() {
        if (aMX == null) {
            aMX = C15591bq.m71207if("ksadsdk_config");
        }
        return aMX;
    }

    @WorkerThread
    /* JADX INFO: renamed from: bL */
    public static synchronized void m68074bL(Context context) {
        try {
            SharedPreferences sharedPreferencesM68069Ji = m68069Ji();
            if (sharedPreferencesM68069Ji != null) {
                SharedPreferences.Editor editorEdit = sharedPreferencesM68069Ji.edit();
                m68071a(editorEdit);
                editorEdit.commit();
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: bM */
    public static synchronized void m68075bM(Context context) {
        SharedPreferences sharedPreferencesM68069Ji = m68069Ji();
        if (sharedPreferencesM68069Ji != null) {
            m68072a(sharedPreferencesM68069Ji);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m68071a(SharedPreferences.Editor editor) {
        if (editor != null) {
            Iterator<String> it = aMW.keySet().iterator();
            while (it.hasNext()) {
                Set<AbstractC14971b> set = aMW.get(it.next());
                if (set != null && !set.isEmpty()) {
                    for (AbstractC14971b abstractC14971b : set) {
                        if (abstractC14971b != null) {
                            abstractC14971b.mo68221b(editor);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m68072a(SharedPreferences sharedPreferences) {
        if (sharedPreferences != null) {
            Iterator<String> it = aMW.keySet().iterator();
            while (it.hasNext()) {
                Set<AbstractC14971b> set = aMW.get(it.next());
                if (set != null && !set.isEmpty()) {
                    for (AbstractC14971b abstractC14971b : set) {
                        if (abstractC14971b != null) {
                            try {
                                abstractC14971b.mo68220a(sharedPreferences);
                            } catch (Exception e) {
                                C14994c.printStackTraceOnly(e);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m68070a(Context context, AbstractC14971b<?> abstractC14971b) {
        SharedPreferences sharedPreferencesM68069Ji;
        if (abstractC14971b == null || (sharedPreferencesM68069Ji = m68069Ji()) == null) {
            return;
        }
        try {
            abstractC14971b.mo68220a(sharedPreferencesM68069Ji);
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
    }
}
