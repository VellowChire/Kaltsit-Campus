package com.taobao.android.weex;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex.storage.IWeexStorageFactory;
import com.taobao.android.weex.util.WeexUtils;
import com.taobao.android.weex_framework.IMUSActivityNav;
import com.taobao.android.weex_framework.IWeexAudioResolver;
import com.taobao.android.weex_framework.IWeexVideoResolver;
import com.taobao.android.weex_framework.adapter.IMUSApmAdapter;
import com.taobao.android.weex_framework.adapter.IMUSFontAdapter;
import com.taobao.android.weex_framework.adapter.IMUSHttpAdapter;
import com.taobao.android.weex_framework.adapter.IMUSImageAdapter;
import com.taobao.android.weex_framework.adapter.IWXNavigationAdapter;
import com.taobao.android.weex_framework.adapter.IWeex2ExceptionAdapter;
import com.taobao.android.weex_framework.adapter.IWeexApplicationAdapter;
import com.taobao.android.weex_framework.adapter.IWeexConfigAdapter;
import com.taobao.android.weex_framework.module.builtin.storage.IMUSStorageAdapter;
import com.taobao.android.weex_framework.performance.IApmGenerator;
import com.taobao.android.weex_framework.util.MUSLog;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexAdapterFactory {
    private static volatile IApmGenerator sApmAdapter;
    private static volatile IWeexApplicationAdapter sApplicationAdapter;
    public static volatile IWeexAudioResolver sAudioResolver;
    private static volatile IWeexConfigAdapter sConfigAdapter;
    private static volatile IWeex2ExceptionAdapter sExceptionAdapter;
    private static volatile IMUSHttpAdapter sHttpAdapter;
    private static volatile IMUSApmAdapter sMusApmAdapter;
    private static volatile IMUSFontAdapter sMusFontAdapter;
    private static volatile IMUSImageAdapter sMusImageAdapter;
    private static volatile IMUSActivityNav sNavAdapter;
    private static volatile IMUSStorageAdapter sStorageAdapter;
    private static volatile IWeexStorageFactory sStorageFactoryAdapter;
    public static volatile IWeexVideoResolver sVideoResolver;
    private static volatile IWXNavigationAdapter sWXNavigationAdapter;

    @NonNull
    public static IMUSHttpAdapter getHttpAdapter() {
        if (sHttpAdapter != null) {
            return sHttpAdapter;
        }
        synchronized (IMUSHttpAdapter.class) {
            try {
                if (sHttpAdapter != null) {
                    return sHttpAdapter;
                }
                sHttpAdapter = (IMUSHttpAdapter) makeAdapter(WeexEngineConfig.httpAdapter, IMUSHttpAdapter.class, "WeexEngineConfig.httpAdapter");
                return sHttpAdapter;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public static IMUSActivityNav getNavAdapter() {
        if (sNavAdapter != null) {
            return sNavAdapter;
        }
        synchronized (IMUSActivityNav.class) {
            try {
                if (sNavAdapter != null) {
                    return sNavAdapter;
                }
                sNavAdapter = (IMUSActivityNav) makeAdapter(WeexEngineConfig.navAdapter, IMUSActivityNav.class, "WeexEngineConfig.navAdapter");
                return sNavAdapter;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public static IWeex2ExceptionAdapter getExceptionAdapter() {
        if (sExceptionAdapter != null) {
            return sExceptionAdapter;
        }
        synchronized (IWeex2ExceptionAdapter.class) {
            try {
                if (sExceptionAdapter != null) {
                    return sExceptionAdapter;
                }
                sExceptionAdapter = (IWeex2ExceptionAdapter) makeAdapter(WeexEngineConfig.exceptionAdapter, IWeex2ExceptionAdapter.class, "WeexEngineConfig.exceptionAdapter");
                return sExceptionAdapter;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public static IApmGenerator getApmAdapter() {
        if (sApmAdapter != null) {
            return sApmAdapter;
        }
        synchronized (IApmGenerator.class) {
            try {
                if (sApmAdapter != null) {
                    return sApmAdapter;
                }
                sApmAdapter = (IApmGenerator) makeAdapter(WeexEngineConfig.apmAdapter, IApmGenerator.class, "WeexEngineConfig.apmAdapter");
                return sApmAdapter;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public static IMUSStorageAdapter getStorageAdapter() {
        if (sStorageAdapter != null) {
            return sStorageAdapter;
        }
        synchronized (IMUSStorageAdapter.class) {
            try {
                if (sStorageAdapter != null) {
                    return sStorageAdapter;
                }
                sStorageAdapter = (IMUSStorageAdapter) makeAdapter(WeexEngineConfig.storageAdapter, IMUSStorageAdapter.class, "WeexEngineConfig.storageAdapter");
                return sStorageAdapter;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public static IWXNavigationAdapter getWXNavigationAdapter() {
        if (sWXNavigationAdapter != null) {
            return sWXNavigationAdapter;
        }
        synchronized (IWXNavigationAdapter.class) {
            try {
                if (sWXNavigationAdapter != null) {
                    return sWXNavigationAdapter;
                }
                sWXNavigationAdapter = (IWXNavigationAdapter) makeAdapter(WeexEngineConfig.wxNavigationAdapter, IWXNavigationAdapter.class, "WeexEngineConfig.wxNavigationAdapter");
                return sWXNavigationAdapter;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public static IWeexApplicationAdapter getApplicationAdapter() {
        if (sApplicationAdapter != null) {
            return sApplicationAdapter;
        }
        synchronized (IWeexApplicationAdapter.class) {
            try {
                if (sApplicationAdapter != null) {
                    return sApplicationAdapter;
                }
                sApplicationAdapter = (IWeexApplicationAdapter) makeAdapter(WeexEngineConfig.applicationAdapter, IWeexApplicationAdapter.class, "WeexEngineConfig.applicationAdapter");
                return sApplicationAdapter;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public static IWeexConfigAdapter getConfigAdapter() {
        if (sConfigAdapter != null) {
            return sConfigAdapter;
        }
        synchronized (IWeexConfigAdapter.class) {
            try {
                if (sConfigAdapter != null) {
                    return sConfigAdapter;
                }
                sConfigAdapter = (IWeexConfigAdapter) makeAdapter(WeexEngineConfig.configAdapter, IWeexConfigAdapter.class, "WeexEngineConfig.configAdapter");
                return sConfigAdapter;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public static IWeexStorageFactory getStorageFactoryAdapter() {
        if (sStorageFactoryAdapter != null) {
            return sStorageFactoryAdapter;
        }
        synchronized (IWeexStorageFactory.class) {
            try {
                if (sStorageFactoryAdapter != null) {
                    return sStorageFactoryAdapter;
                }
                sStorageFactoryAdapter = (IWeexStorageFactory) makeAdapter(WeexEngineConfig.storageFactoryAdapter, IWeexStorageFactory.class, "WeexEngineConfig.storageFactoryAdapter");
                return sStorageFactoryAdapter;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public static IMUSImageAdapter getMusImageAdapter() {
        if (sMusImageAdapter != null) {
            return sMusImageAdapter;
        }
        synchronized (IMUSImageAdapter.class) {
            try {
                if (sMusImageAdapter != null) {
                    return sMusImageAdapter;
                }
                sMusImageAdapter = (IMUSImageAdapter) makeAdapter(WeexEngineConfig.musImageAdapter, IMUSImageAdapter.class, "WeexEngineConfig.musImageAdapter");
                return sMusImageAdapter;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public static IMUSFontAdapter getMusFontAdapter() {
        if (sMusFontAdapter != null) {
            return sMusFontAdapter;
        }
        synchronized (IMUSFontAdapter.class) {
            try {
                if (sMusFontAdapter != null) {
                    return sMusFontAdapter;
                }
                sMusFontAdapter = (IMUSFontAdapter) makeAdapter(WeexEngineConfig.musFontAdapter, IMUSFontAdapter.class, "WeexEngineConfig.musFontAdapter");
                return sMusFontAdapter;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public static IMUSApmAdapter getMusApmAdapter() {
        if (sMusApmAdapter != null) {
            return sMusApmAdapter;
        }
        synchronized (IMUSApmAdapter.class) {
            try {
                if (sMusApmAdapter != null) {
                    return sMusApmAdapter;
                }
                sMusApmAdapter = (IMUSApmAdapter) makeAdapter(WeexEngineConfig.musApmAdapter, IMUSApmAdapter.class, "WeexEngineConfig.musApmAdapter");
                return sMusApmAdapter;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public static IWeexVideoResolver getVideoResolver() {
        if (sVideoResolver != null) {
            return sVideoResolver;
        }
        synchronized (IWeexVideoResolver.class) {
            try {
                if (sVideoResolver != null) {
                    return sVideoResolver;
                }
                sVideoResolver = (IWeexVideoResolver) makeAdapter(WeexEngineConfig.videoResolver, IWeexVideoResolver.class, "WeexEngineConfig.videoResolver");
                return sVideoResolver;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public static IWeexAudioResolver getAudioResolver() {
        if (sAudioResolver != null) {
            return sAudioResolver;
        }
        synchronized (IWeexAudioResolver.class) {
            try {
                if (sAudioResolver != null) {
                    return sAudioResolver;
                }
                sAudioResolver = (IWeexAudioResolver) makeAdapter(WeexEngineConfig.audioResolver, IWeexAudioResolver.class, "WeexEngineConfig.audioResolver");
                return sAudioResolver;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void setHttpAdapter(@NonNull IMUSHttpAdapter iMUSHttpAdapter) {
        synchronized (IMUSHttpAdapter.class) {
            sHttpAdapter = iMUSHttpAdapter;
        }
    }

    public static void setNavAdapter(@NonNull IMUSActivityNav iMUSActivityNav) {
        synchronized (IMUSActivityNav.class) {
            sNavAdapter = iMUSActivityNav;
        }
    }

    public static void setExceptionAdapter(@NonNull IWeex2ExceptionAdapter iWeex2ExceptionAdapter) {
        synchronized (IWeex2ExceptionAdapter.class) {
            sExceptionAdapter = iWeex2ExceptionAdapter;
        }
    }

    public static void setApmAdapter(@NonNull IApmGenerator iApmGenerator) {
        synchronized (IApmGenerator.class) {
            sApmAdapter = iApmGenerator;
        }
    }

    public static void setStorageAdapter(@NonNull IMUSStorageAdapter iMUSStorageAdapter) {
        synchronized (IMUSStorageAdapter.class) {
            sStorageAdapter = iMUSStorageAdapter;
        }
    }

    public static void setWXNavigationAdapter(@NonNull IWXNavigationAdapter iWXNavigationAdapter) {
        synchronized (IWXNavigationAdapter.class) {
            sWXNavigationAdapter = iWXNavigationAdapter;
        }
    }

    public static void setApplicationAdapter(@NonNull IWeexApplicationAdapter iWeexApplicationAdapter) {
        synchronized (IWeexApplicationAdapter.class) {
            sApplicationAdapter = iWeexApplicationAdapter;
        }
    }

    public static void setConfigAdapter(@NonNull IWeexConfigAdapter iWeexConfigAdapter) {
        synchronized (IWeexConfigAdapter.class) {
            sConfigAdapter = iWeexConfigAdapter;
        }
    }

    public static void setStorageFactoryAdapter(@NonNull IWeexStorageFactory iWeexStorageFactory) {
        synchronized (IWeexStorageFactory.class) {
            sStorageFactoryAdapter = iWeexStorageFactory;
        }
    }

    public static void setMusImageAdapter(@NonNull IMUSImageAdapter iMUSImageAdapter) {
        synchronized (IMUSImageAdapter.class) {
            sMusImageAdapter = iMUSImageAdapter;
        }
    }

    public static void setMusFontAdapter(@NonNull IMUSFontAdapter iMUSFontAdapter) {
        synchronized (IMUSFontAdapter.class) {
            sMusFontAdapter = iMUSFontAdapter;
        }
    }

    public static void setMusApmAdapter(@NonNull IMUSApmAdapter iMUSApmAdapter) {
        synchronized (IMUSApmAdapter.class) {
            sMusApmAdapter = iMUSApmAdapter;
        }
    }

    public static void setVideoResolver(@NonNull IWeexVideoResolver iWeexVideoResolver) {
        synchronized (IWeexVideoResolver.class) {
            sVideoResolver = iWeexVideoResolver;
        }
    }

    public static void setAudioResolver(@NonNull IWeexAudioResolver iWeexAudioResolver) {
        synchronized (IWeexAudioResolver.class) {
            sAudioResolver = iWeexAudioResolver;
        }
    }

    @Nullable
    public static <T> T makeAdapter(Class<? extends T> cls, Class<T> cls2, String str) {
        if (cls == null) {
            MUSLog.m78525e("WeexAdapter", "makeAdapter clz is null: " + str);
            return null;
        }
        if (cls == cls2) {
            return null;
        }
        try {
            return cls.newInstance();
        } catch (Throwable th) {
            String str2 = "Weex adapter create can't fail: " + str;
            MUSLog.m78527e(str2, th);
            WeexUtils.ASSERT(false, str2);
            return null;
        }
    }
}
