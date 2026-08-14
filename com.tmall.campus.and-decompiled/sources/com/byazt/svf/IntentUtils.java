package com.byazt.svf;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.pangle.Zeus;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.IMAGE_LIST_CODE, 1110})
public class IntentUtils {

    /* JADX INFO: renamed from: vf */
    public static HashMap<Long, WeakReference<Bundle>> f45475vf = new HashMap<>();

    @Keep
    public static void setUseMemory(Intent intent) {
        intent.putExtra("pangle_use_memory", System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: vf */
    public static void m49019vf(Intent intent, String str) {
        long longExtra = intent.getLongExtra("pangle_use_memory", 0L);
        if (Zeus.getPlugin(str).mUseMemoryForActivityIntent && longExtra == 0) {
            longExtra = System.currentTimeMillis();
        }
        if (longExtra != 0) {
            Bundle extras = intent.getExtras();
            intent.replaceExtras((Bundle) null);
            m49017vf(longExtra, extras);
            intent.putExtra("pangle_use_memory", longExtra);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m49017vf(long j, Bundle bundle) {
        f45475vf.put(Long.valueOf(j), new WeakReference<>(bundle));
    }

    /* JADX INFO: renamed from: vf */
    public static void m49018vf(Intent intent) {
        Bundle bundleM49016vf;
        long longExtra = intent.getLongExtra("pangle_use_memory", 0L);
        if (longExtra == 0 || (bundleM49016vf = m49016vf(longExtra)) == null) {
            return;
        }
        intent.putExtras(bundleM49016vf);
    }

    /* JADX INFO: renamed from: vf */
    private static Bundle m49016vf(long j) {
        WeakReference<Bundle> weakReferenceRemove = f45475vf.remove(Long.valueOf(j));
        if (weakReferenceRemove != null) {
            return weakReferenceRemove.get();
        }
        return null;
    }
}
