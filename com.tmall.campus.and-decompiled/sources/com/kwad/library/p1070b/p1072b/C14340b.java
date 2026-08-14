package com.kwad.library.p1070b.p1072b;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import androidx.annotation.NonNull;
import com.kwad.components.offline.api.adInnerEc.IAdInnerEcOfflineCompo;
import com.kwad.library.solder.lib.C14350a;
import com.kwad.sdk.utils.C15547ab;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.kwad.library.b.b.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14340b {
    private static Map<String, Resources> aDO = new HashMap();
    private static final Object aDP = new Object();

    @NonNull
    /* JADX INFO: renamed from: a */
    public static Resources m66077a(Context context, Resources resources, String str) {
        Resources resourcesM66081b;
        synchronized (aDP) {
            try {
                resourcesM66081b = aDO.get(str);
                if (resourcesM66081b == null) {
                    if (str.contains(IAdInnerEcOfflineCompo.PACKAGE_NAME)) {
                        Resources resourcesM66081b2 = m66081b(context, resources, str);
                        Objects.toString(resourcesM66081b2);
                        resourcesM66081b = new C14339a(context.getResources(), resourcesM66081b2);
                    } else {
                        resourcesM66081b = m66081b(context, resources, str);
                    }
                    if (resourcesM66081b != null) {
                        aDO.put(str, resources);
                    } else {
                        throw new RuntimeException("Can not createResources for " + str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return resourcesM66081b;
    }

    /* JADX INFO: renamed from: a */
    private static void m66078a(AssetManager assetManager, String str) {
        try {
            C15547ab.callMethodOrThrow(assetManager, "addOverlayPath", str);
        } catch (Throwable unused) {
            C15547ab.callMethodOrThrow(assetManager, "addAssetPath", str);
        }
    }

    /* JADX INFO: renamed from: b */
    private static int m66080b(AssetManager assetManager, String str) {
        try {
            C15547ab.callMethodOrThrow(assetManager, "addAssetPathAsSharedLibrary", str);
            return 0;
        } catch (Throwable unused) {
            C15547ab.callMethodOrThrow(assetManager, "addAssetPath", str);
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    private static Resources m66081b(Context context, Resources resources, String str) {
        AssetManager assetManager = (AssetManager) C15547ab.m70809i(AssetManager.class);
        C15547ab.callMethodOrThrow(assetManager, "addAssetPath", str);
        if (context != null) {
            C15547ab.callMethod(assetManager, "addAssetPath", context.getPackageResourcePath());
        } else {
            C14350a.m66137e("ResourcesManager", "context.getPackageResourcePath(): context is null");
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        try {
            Object field = C15547ab.getField(applicationInfo, "resourceDirs");
            if (field != null && field.getClass().isArray()) {
                Object[] objArr = (Object[]) field;
                if (objArr.length > 0) {
                    for (Object obj : objArr) {
                        if (obj instanceof String) {
                            m66078a(assetManager, (String) obj);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            String[] strArr = applicationInfo.sharedLibraryFiles;
            if (strArr != null && strArr.length > 0) {
                for (String str2 : strArr) {
                    if (str2 != null && str2.endsWith(".apk")) {
                        m66080b(assetManager, str2);
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return m66076a(context, assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
    }

    /* JADX INFO: renamed from: a */
    private static Resources m66076a(Context context, AssetManager assetManager, DisplayMetrics displayMetrics, Configuration configuration) {
        Resources resources = context.getResources();
        if (!m66079a(resources)) {
            if (!m66082b(resources)) {
                if (!m66085e(resources)) {
                    if (!m66083c(resources)) {
                        if (!m66084d(resources)) {
                            if (!m66086f(resources)) {
                                return new Resources(assetManager, displayMetrics, configuration);
                            }
                            return a.m66087a(resources, assetManager);
                        }
                        return e.m66098a(resources, assetManager);
                    }
                    return f.m66101a(context, resources, assetManager);
                }
                return b.m66089a(resources, assetManager);
            }
            return c.m66092a(resources, assetManager);
        }
        return d.m66095a(resources, assetManager);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m66079a(Resources resources) {
        return "android.content.res.MiuiResources".equals(resources.getClass().getName());
    }

    /* JADX INFO: renamed from: b */
    private static boolean m66082b(Resources resources) {
        return "android.content.res.MiuiResourcesImpl".equals(resources.getClass().getName());
    }

    /* JADX INFO: renamed from: c */
    private static boolean m66083c(Resources resources) {
        return "android.content.res.VivoResources".equals(resources.getClass().getName());
    }

    /* JADX INFO: renamed from: d */
    private static boolean m66084d(Resources resources) {
        return "android.content.res.NubiaResources".equals(resources.getClass().getName());
    }

    /* JADX INFO: renamed from: e */
    private static boolean m66085e(Resources resources) {
        return "android.content.res.HwResources".equals(resources.getClass().getName());
    }

    /* JADX INFO: renamed from: f */
    private static boolean m66086f(Resources resources) {
        return !"android.content.res.Resources".equals(resources.getClass().getName());
    }

    /* JADX INFO: renamed from: com.kwad.library.b.b.b$d */
    public static final class d {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static Resources m66095a(Resources resources, AssetManager assetManager) {
            try {
                try {
                    return m66096g(resources, assetManager);
                } catch (Exception unused) {
                    return new Resources(assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
                }
            } catch (Exception unused2) {
                return a.m66087a(resources, assetManager);
            }
        }

        /* JADX INFO: renamed from: g */
        private static Resources m66096g(Resources resources, AssetManager assetManager) {
            Resources resources2 = (Resources) C15547ab.newInstance("android.content.res.MiuiResources", assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
            if (resources2 != null) {
                return resources2;
            }
            throw new RuntimeException("Can not create Resources");
        }
    }

    /* JADX INFO: renamed from: com.kwad.library.b.b.b$c */
    public static final class c {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static Resources m66092a(Resources resources, AssetManager assetManager) {
            try {
                return m66093e(resources, assetManager);
            } catch (Exception e) {
                e.printStackTrace();
                try {
                    return a.m66087a(resources, assetManager);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return new Resources(assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
                }
            }
        }

        /* JADX INFO: renamed from: e */
        private static Resources m66093e(Resources resources, AssetManager assetManager) {
            Resources resources2 = (Resources) C15547ab.newInstance("android.content.res.MiuiResourcesImpl", assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
            if (resources2 != null) {
                return resources2;
            }
            throw new RuntimeException("Can not create Resources");
        }
    }

    /* JADX INFO: renamed from: com.kwad.library.b.b.b$b */
    public static final class b {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static Resources m66089a(Resources resources, AssetManager assetManager) {
            try {
                return m66090c(resources, assetManager);
            } catch (Exception e) {
                e.printStackTrace();
                try {
                    return a.m66087a(resources, assetManager);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return new Resources(assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
                }
            }
        }

        /* JADX INFO: renamed from: c */
        private static Resources m66090c(Resources resources, AssetManager assetManager) {
            Resources resources2 = (Resources) C15547ab.newInstance("android.content.res.HwResources", assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
            if (resources2 != null) {
                return resources2;
            }
            throw new RuntimeException("Can not create Resources");
        }
    }

    /* JADX INFO: renamed from: com.kwad.library.b.b.b$f */
    public static final class f {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static Resources m66101a(Context context, Resources resources, AssetManager assetManager) {
            try {
                return m66102b(context, resources, assetManager);
            } catch (Exception e) {
                e.printStackTrace();
                try {
                    return a.m66087a(resources, assetManager);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return new Resources(assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
                }
            }
        }

        /* JADX INFO: renamed from: b */
        private static Resources m66102b(Context context, Resources resources, AssetManager assetManager) {
            Resources resources2 = (Resources) C15547ab.newInstance("android.content.res.VivoResources", assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
            if (resources2 == null) {
                throw new RuntimeException("Can not create Resources");
            }
            try {
                C15547ab.callMethodOrThrow(resources2, "init", context.getPackageName());
            } catch (Exception e) {
                C14350a.m66138e("ResourcesManager", "createVivoResources init failed", e);
            }
            try {
                C15547ab.m70802b(resources2, "mThemeValues", C15547ab.m70806f(resources, "mThemeValues"));
            } catch (Exception e2) {
                C14350a.m66138e("ResourcesManager", "createVivoResources set mThemeValues failed", e2);
            }
            return resources2;
        }
    }

    /* JADX INFO: renamed from: com.kwad.library.b.b.b$e */
    public static final class e {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static Resources m66098a(Resources resources, AssetManager assetManager) {
            try {
                return m66099i(resources, assetManager);
            } catch (Exception e) {
                e.printStackTrace();
                try {
                    return a.m66087a(resources, assetManager);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return new Resources(assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
                }
            }
        }

        /* JADX INFO: renamed from: i */
        private static Resources m66099i(Resources resources, AssetManager assetManager) {
            Resources resources2 = (Resources) C15547ab.newInstance("android.content.res.NubiaResources", assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
            if (resources2 != null) {
                return resources2;
            }
            throw new RuntimeException("Can not create Resources");
        }
    }

    /* JADX INFO: renamed from: com.kwad.library.b.b.b$a */
    public static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static Resources m66087a(Resources resources, AssetManager assetManager) {
            try {
                Resources resources2 = (Resources) C15547ab.m70792a(resources.getClass(), assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
                if (resources2 != null) {
                    return resources2;
                }
                throw new RuntimeException("Can not create Resources");
            } catch (Exception unused) {
                return new Resources(assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
            }
        }
    }
}
