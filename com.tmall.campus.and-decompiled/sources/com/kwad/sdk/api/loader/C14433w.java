package com.kwad.sdk.api.loader;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import androidx.annotation.NonNull;
import com.kwad.sdk.api.loader.ApiReflect;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.sdk.api.loader.w */
/* JADX INFO: loaded from: classes5.dex */
final class C14433w {
    private static Map<String, Resources> aDO = new HashMap();
    private static final Object aDP = new Object();

    @NonNull
    /* JADX INFO: renamed from: a */
    public static Resources m66533a(Context context, Resources resources, String str) {
        Resources resourcesM66537b;
        synchronized (aDP) {
            try {
                resourcesM66537b = aDO.get(str);
                if (resourcesM66537b == null) {
                    resourcesM66537b = m66537b(context, resources, str);
                    if (resourcesM66537b != null) {
                        aDO.put(str, resources);
                    } else {
                        throw new RuntimeException("Can not createResources for " + str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return resourcesM66537b;
    }

    /* JADX INFO: renamed from: a */
    private static void m66534a(AssetManager assetManager, String str) {
        try {
            ApiReflect.m66402k(assetManager).m66405a("addOverlayPath", new Class[]{String.class}, str);
        } catch (Throwable unused) {
            ApiReflect.m66402k(assetManager).m66405a("addAssetPath", new Class[]{String.class}, str);
        }
    }

    /* JADX INFO: renamed from: b */
    private static int m66536b(AssetManager assetManager, String str) {
        try {
            ApiReflect.m66402k(assetManager).m66405a("addAssetPathAsSharedLibrary", new Class[]{String.class}, str);
        } catch (Throwable unused) {
            ApiReflect.m66402k(assetManager).m66405a("addAssetPath", new Class[]{String.class}, str);
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    private static Resources m66537b(Context context, Resources resources, String str) {
        AssetManager assetManager = (AssetManager) ApiReflect.m66386a((Class<?>) AssetManager.class).m66404HC().get();
        ApiReflect.m66402k(assetManager).m66405a("addAssetPath", new Class[]{String.class}, str);
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        try {
            Object obj = ApiReflect.m66402k(applicationInfo).get("resourceDirs");
            if (obj != null && obj.getClass().isArray()) {
                Object[] objArr = (Object[]) obj;
                if (objArr.length > 0) {
                    for (Object obj2 : objArr) {
                        if (obj2 instanceof String) {
                            m66534a(assetManager, (String) obj2);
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
                        m66536b(assetManager, str2);
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return m66532a(context, assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
    }

    /* JADX INFO: renamed from: a */
    private static Resources m66532a(Context context, AssetManager assetManager, DisplayMetrics displayMetrics, Configuration configuration) {
        Resources resources = context.getResources();
        if (!m66535a(resources)) {
            if (!m66538b(resources)) {
                if (!m66541e(resources)) {
                    if (!m66539c(resources)) {
                        if (!m66540d(resources)) {
                            if (!m66542f(resources)) {
                                return new Resources(assetManager, displayMetrics, configuration);
                            }
                            return a.m66543a(resources, assetManager);
                        }
                        return e.m66554a(resources, assetManager);
                    }
                    return f.m66557a(context, resources, assetManager);
                }
                return b.m66545a(resources, assetManager);
            }
            return c.m66548a(resources, assetManager);
        }
        return d.m66551a(resources, assetManager);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m66535a(Resources resources) {
        return "android.content.res.MiuiResources".equals(resources.getClass().getName());
    }

    /* JADX INFO: renamed from: b */
    private static boolean m66538b(Resources resources) {
        return "android.content.res.MiuiResourcesImpl".equals(resources.getClass().getName());
    }

    /* JADX INFO: renamed from: c */
    private static boolean m66539c(Resources resources) {
        return "android.content.res.VivoResources".equals(resources.getClass().getName());
    }

    /* JADX INFO: renamed from: d */
    private static boolean m66540d(Resources resources) {
        return "android.content.res.NubiaResources".equals(resources.getClass().getName());
    }

    /* JADX INFO: renamed from: e */
    private static boolean m66541e(Resources resources) {
        return "android.content.res.HwResources".equals(resources.getClass().getName());
    }

    /* JADX INFO: renamed from: f */
    private static boolean m66542f(Resources resources) {
        return !"android.content.res.Resources".equals(resources.getClass().getName());
    }

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.w$d */
    public static final class d {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static Resources m66551a(Resources resources, AssetManager assetManager) {
            try {
                try {
                    return m66552g(resources, assetManager);
                } catch (Exception unused) {
                    return new Resources(assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
                }
            } catch (Exception unused2) {
                return a.m66543a(resources, assetManager);
            }
        }

        /* JADX INFO: renamed from: g */
        private static Resources m66552g(Resources resources, AssetManager assetManager) {
            Resources resources2 = (Resources) ApiReflect.m66398cW("android.content.res.MiuiResources").m66406a(new Class[]{AssetManager.class, DisplayMetrics.class, Configuration.class}, assetManager, resources.getDisplayMetrics(), resources.getConfiguration()).get();
            if (resources2 != null) {
                return resources2;
            }
            throw new RuntimeException("Can not create Resources");
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.w$c */
    public static final class c {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static Resources m66548a(Resources resources, AssetManager assetManager) {
            try {
                return m66549e(resources, assetManager);
            } catch (Exception e) {
                e.printStackTrace();
                try {
                    return a.m66543a(resources, assetManager);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return new Resources(assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
                }
            }
        }

        /* JADX INFO: renamed from: e */
        private static Resources m66549e(Resources resources, AssetManager assetManager) {
            Resources resources2 = (Resources) ApiReflect.m66398cW("android.content.res.MiuiResourcesImpl").m66406a(new Class[]{AssetManager.class, DisplayMetrics.class, Configuration.class}, assetManager, resources.getDisplayMetrics(), resources.getConfiguration()).get();
            if (resources2 != null) {
                return resources2;
            }
            throw new RuntimeException("Can not create Resources");
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.w$b */
    public static final class b {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static Resources m66545a(Resources resources, AssetManager assetManager) {
            try {
                return m66546c(resources, assetManager);
            } catch (Exception e) {
                e.printStackTrace();
                try {
                    return a.m66543a(resources, assetManager);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return new Resources(assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
                }
            }
        }

        /* JADX INFO: renamed from: c */
        private static Resources m66546c(Resources resources, AssetManager assetManager) {
            Resources resources2 = (Resources) ApiReflect.m66398cW("android.content.res.HwResources").m66406a(new Class[]{AssetManager.class, DisplayMetrics.class, Configuration.class}, assetManager, resources.getDisplayMetrics(), resources.getConfiguration()).get();
            if (resources2 != null) {
                return resources2;
            }
            throw new RuntimeException("Can not create Resources");
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.w$f */
    public static final class f {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static Resources m66557a(Context context, Resources resources, AssetManager assetManager) {
            try {
                return m66558b(context, resources, assetManager);
            } catch (Exception e) {
                e.printStackTrace();
                try {
                    return a.m66543a(resources, assetManager);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return new Resources(assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
                }
            }
        }

        /* JADX INFO: renamed from: b */
        private static Resources m66558b(Context context, Resources resources, AssetManager assetManager) {
            Resources resources2 = (Resources) ApiReflect.m66398cW("android.content.res.VivoResources").m66406a(new Class[]{AssetManager.class, DisplayMetrics.class, Configuration.class}, assetManager, resources.getDisplayMetrics(), resources.getConfiguration()).get();
            if (resources2 == null) {
                throw new RuntimeException("Can not create Resources");
            }
            try {
                ApiReflect.m66402k(resources2).m66405a("init", new Class[]{String.class}, context.getPackageName());
            } catch (ApiReflect.ReflectException e) {
                e.printStackTrace();
            }
            try {
                ApiReflect.m66402k(resources2).m66407b("mThemeValues", ApiReflect.m66402k(resources).get("mThemeValues"));
            } catch (ApiReflect.ReflectException e2) {
                e2.printStackTrace();
            }
            return resources2;
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.w$e */
    public static final class e {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static Resources m66554a(Resources resources, AssetManager assetManager) {
            try {
                return m66555i(resources, assetManager);
            } catch (Exception e) {
                e.printStackTrace();
                try {
                    return a.m66543a(resources, assetManager);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return new Resources(assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
                }
            }
        }

        /* JADX INFO: renamed from: i */
        private static Resources m66555i(Resources resources, AssetManager assetManager) {
            Resources resources2 = (Resources) ApiReflect.m66398cW("android.content.res.NubiaResources").m66406a(new Class[]{AssetManager.class, DisplayMetrics.class, Configuration.class}, assetManager, resources.getDisplayMetrics(), resources.getConfiguration()).get();
            if (resources2 != null) {
                return resources2;
            }
            throw new RuntimeException("Can not create Resources");
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.w$a */
    public static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static Resources m66543a(Resources resources, AssetManager assetManager) {
            try {
                Resources resources2 = (Resources) ApiReflect.m66386a(resources.getClass()).m66406a(new Class[]{AssetManager.class, DisplayMetrics.class, Configuration.class}, assetManager, resources.getDisplayMetrics(), resources.getConfiguration()).get();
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
