package com.tmall.campus.webview.holder;

import android.annotation.SuppressLint;
import com.p1574uc.webview.export.WebSettings;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WebSettingsHolder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018B\u0011\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0019J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u0006J\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0006R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/webview/holder/WebSettingsHolder;", "", "", "enabled", "", "setJavaScriptEnabled", "(Z)V", "isSupport", "setSupportZoom", "enable", "setBuiltInZoomControls", "setMediaPlaybackRequiresUserGesture", "use", "useWideViewPort", "loadWithOverviewMode", "setAllowFileAccess", "setAllowContentAccess", "Landroid/webkit/WebSettings;", "webSettings", "Landroid/webkit/WebSettings;", "Lcom/uc/webview/export/WebSettings;", "ucWebSettings", "Lcom/uc/webview/export/WebSettings;", "<init>", "(Landroid/webkit/WebSettings;)V", "(Lcom/uc/webview/export/WebSettings;)V", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class WebSettingsHolder {

    @Nullable
    public WebSettings ucWebSettings;

    @Nullable
    public android.webkit.WebSettings webSettings;

    public WebSettingsHolder(@NotNull android.webkit.WebSettings webSettings) {
        Intrinsics.checkNotNullParameter(webSettings, "webSettings");
        this.webSettings = webSettings;
        this.ucWebSettings = null;
    }

    public WebSettingsHolder(@NotNull WebSettings ucWebSettings) {
        Intrinsics.checkNotNullParameter(ucWebSettings, "ucWebSettings");
        this.ucWebSettings = ucWebSettings;
        this.webSettings = null;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public final void setJavaScriptEnabled(boolean enabled) {
        android.webkit.WebSettings webSettings = this.webSettings;
        if (webSettings != null) {
            if (webSettings == null) {
                return;
            }
            webSettings.setJavaScriptEnabled(enabled);
        } else {
            WebSettings webSettings2 = this.ucWebSettings;
            if (webSettings2 == null) {
                return;
            }
            webSettings2.setJavaScriptEnabled(enabled);
        }
    }

    public final void setSupportZoom(boolean isSupport) {
        android.webkit.WebSettings webSettings = this.webSettings;
        if (webSettings != null) {
            if (webSettings != null) {
                webSettings.setSupportZoom(isSupport);
            }
        } else {
            WebSettings webSettings2 = this.ucWebSettings;
            if (webSettings2 != null) {
                webSettings2.setSupportZoom(isSupport);
            }
        }
    }

    public final void setBuiltInZoomControls(boolean enable) {
        android.webkit.WebSettings webSettings = this.webSettings;
        if (webSettings != null) {
            if (webSettings == null) {
                return;
            }
            webSettings.setBuiltInZoomControls(enable);
        } else {
            WebSettings webSettings2 = this.ucWebSettings;
            if (webSettings2 == null) {
                return;
            }
            webSettings2.setBuiltInZoomControls(enable);
        }
    }

    public final void setMediaPlaybackRequiresUserGesture(boolean enable) {
        android.webkit.WebSettings webSettings = this.webSettings;
        if (webSettings != null) {
            if (webSettings == null) {
                return;
            }
            webSettings.setMediaPlaybackRequiresUserGesture(enable);
        } else {
            WebSettings webSettings2 = this.ucWebSettings;
            if (webSettings2 == null) {
                return;
            }
            webSettings2.setMediaPlaybackRequiresUserGesture(enable);
        }
    }

    public final void useWideViewPort(boolean use) {
        android.webkit.WebSettings webSettings = this.webSettings;
        if (webSettings != null) {
            if (webSettings == null) {
                return;
            }
            webSettings.setUseWideViewPort(use);
        } else {
            WebSettings webSettings2 = this.ucWebSettings;
            if (webSettings2 == null) {
                return;
            }
            webSettings2.setUseWideViewPort(use);
        }
    }

    public final void loadWithOverviewMode(boolean enabled) {
        android.webkit.WebSettings webSettings = this.webSettings;
        if (webSettings != null) {
            if (webSettings == null) {
                return;
            }
            webSettings.setLoadWithOverviewMode(enabled);
        } else {
            WebSettings webSettings2 = this.ucWebSettings;
            if (webSettings2 == null) {
                return;
            }
            webSettings2.setLoadWithOverviewMode(enabled);
        }
    }

    public final void setAllowFileAccess(boolean enabled) {
        android.webkit.WebSettings webSettings = this.webSettings;
        if (webSettings != null) {
            if (webSettings == null) {
                return;
            }
            webSettings.setAllowFileAccess(enabled);
        } else {
            WebSettings webSettings2 = this.ucWebSettings;
            if (webSettings2 == null) {
                return;
            }
            webSettings2.setAllowFileAccess(enabled);
        }
    }

    public final void setAllowContentAccess(boolean enabled) {
        android.webkit.WebSettings webSettings = this.webSettings;
        if (webSettings != null) {
            if (webSettings == null) {
                return;
            }
            webSettings.setAllowContentAccess(enabled);
        } else {
            WebSettings webSettings2 = this.ucWebSettings;
            if (webSettings2 == null) {
                return;
            }
            webSettings2.setAllowContentAccess(enabled);
        }
    }
}
