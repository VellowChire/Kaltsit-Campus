package com.kwad.sdk.components;

import android.content.Context;
import androidx.annotation.Nullable;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.service.ServiceProvider;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.kwad.sdk.components.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C14513d {
    private static final Map<Class, InterfaceC14511b> aKJ = new ConcurrentHashMap();

    @Nullable
    /* JADX INFO: renamed from: dO */
    public static DevelopMangerComponents.DevelopValue m67001dO(String str) {
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public static <T extends InterfaceC14511b> T m67002f(Class<T> cls) {
        Map<Class, InterfaceC14511b> map = aKJ;
        T t = (T) map.get(cls);
        if (t != null) {
            return t;
        }
        try {
            if (!DevelopMangerComponents.class.isAssignableFrom(cls)) {
                return null;
            }
            C14515f c14515f = new C14515f();
            map.put(cls, c14515f);
            return c14515f;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m67000a(Class cls, InterfaceC14511b interfaceC14511b) {
        aKJ.put(cls, interfaceC14511b);
    }

    public static void init(Context context) {
        ArrayList<InterfaceC14511b> arrayList = new ArrayList(aKJ.values());
        Collections.sort(arrayList, new Comparator<InterfaceC14511b>() { // from class: com.kwad.sdk.components.d.1
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(InterfaceC14511b interfaceC14511b, InterfaceC14511b interfaceC14511b2) {
                return m67003a(interfaceC14511b, interfaceC14511b2);
            }

            /* JADX INFO: renamed from: a */
            private static int m67003a(InterfaceC14511b interfaceC14511b, InterfaceC14511b interfaceC14511b2) {
                if (interfaceC14511b == null) {
                    return -1;
                }
                if (interfaceC14511b2 == null) {
                    return 1;
                }
                try {
                    try {
                        return interfaceC14511b.priority() - interfaceC14511b2.priority();
                    } catch (Exception unused) {
                        return 1;
                    }
                } catch (Exception unused2) {
                    return -1;
                }
            }
        });
        for (InterfaceC14511b interfaceC14511b : arrayList) {
            if (interfaceC14511b != null) {
                try {
                    interfaceC14511b.init(context);
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        }
    }
}
