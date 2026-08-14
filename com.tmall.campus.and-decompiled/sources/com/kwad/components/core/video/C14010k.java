package com.kwad.components.core.video;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.diskcache.p1110b.C15000a;
import com.kwad.sdk.core.network.p1121a.C15072a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.videocache.p1131c.C15190a;
import com.kwad.sdk.utils.C15559an;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.kwad.components.core.video.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C14010k {
    private static Map<String, Integer> anV = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static boolean m64914a(@NonNull String str, String str2, C15072a.a aVar) {
        String strMd5 = C15559an.md5(str2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C14994c.m68254i("VideoCacheHelper", "start cache video key:" + strMd5 + "--url:" + str);
        boolean zM68331b = C15000a.m68327Lx().m68331b(str, str2, aVar);
        C14994c.m68254i("VideoCacheHelper", "finish cache video key:" + strMd5 + "--cache time:" + (System.currentTimeMillis() - jCurrentTimeMillis) + "--success:" + zM68331b);
        return zM68331b;
    }

    /* JADX INFO: renamed from: bh */
    public static boolean m64915bh(@NonNull AdTemplate adTemplate) {
        File fileM68332cO = C15000a.m68327Lx().m68332cO(C15132a.m68775M(C15136e.m69168eO(adTemplate)));
        return fileM68332cO != null && fileM68332cO.exists();
    }

    /* JADX INFO: renamed from: j */
    public static String m64917j(Context context, @NonNull AdTemplate adTemplate) {
        return m64913a(context, C15136e.m69184fe(adTemplate), C15132a.m68775M(C15136e.m69168eO(adTemplate)));
    }

    /* JADX INFO: renamed from: k */
    public static String m64918k(Context context, String str) {
        return m64913a(context, m64916bq(str), str);
    }

    /* JADX INFO: renamed from: a */
    private static String m64913a(Context context, int i, String str) {
        if (i >= 0) {
            return i > 0 ? C15190a.m69351cm(context).m69384fx(str) : str;
        }
        File fileM68332cO = C15000a.m68327Lx().m68332cO(str);
        return (fileM68332cO == null || !fileM68332cO.exists()) ? str : fileM68332cO.getAbsolutePath();
    }

    /* JADX INFO: renamed from: n */
    public static void m64919n(String str, int i) {
        anV.put(str, Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: bq */
    private static int m64916bq(String str) {
        Integer num = anV.get(str);
        if (num != null) {
            return num.intValue();
        }
        return C14969e.m68098Ga();
    }
}
