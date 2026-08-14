package com.taobao.android.fcanvas.integration;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.fcanvas.integration.FCanvasInstance;
import com.taobao.android.fcanvas.integration.adapter.LoggingAdapter;
import com.taobao.android.fcanvas.integration.adapter.OnlineConfigAdapter;
import com.taobao.android.fcanvas.integration.bridge.FCanvasJNIBridge;
import com.taobao.android.fcanvas.integration.image.ExternalAdapterImageProvider;
import com.taobao.android.weex.WeexFactory;
import java.io.Serializable;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class FCanvas implements Serializable {
    public static final String TAG = "FCanvas";
    private final ExternalAdapterImageProvider mImageProvider;
    private final boolean mIsTinyAppInsideMode;

    @Nullable
    private final LoggingAdapter mLoggingAdapter;

    @Nullable
    private final OnlineConfigAdapter mOnlineConfigAdapter;

    private FCanvas(@NonNull Builder builder) {
        this.mLoggingAdapter = builder.loggingAdapter;
        this.mOnlineConfigAdapter = builder.onlineConfigAdapter;
        this.mIsTinyAppInsideMode = builder.isTinyAppInsideMode;
        this.mImageProvider = builder.imageProvider;
    }

    private void loadUnicornLibrary(Context context) {
        try {
            WeexFactory.engine().initApplicationSync((Application) context.getApplicationContext());
            printLog(0, "[FCanvasJNIBridge] load library success", null);
        } catch (Throwable th) {
            printLog(3, "[FCanvasJNIBridge] load library failed because of " + th.getMessage(), th);
        }
    }

    private void loadFCanvasCoreLibrary() {
        try {
            System.loadLibrary("fcanvas_core");
            printLog(0, "[FCanvasJNIBridge] load library success", null);
        } catch (Throwable th) {
            printLog(3, "[FCanvasJNIBridge] load library failed", th);
        }
    }

    public static void installImageProviderOnce(@Nullable ExternalAdapterImageProvider externalAdapterImageProvider) {
        FCanvasJNIBridge.installExternalAdapterImageProvider(externalAdapterImageProvider);
    }

    private void installOnlineConfigAdapter(OnlineConfigAdapter onlineConfigAdapter) {
        if (onlineConfigAdapter != null) {
            onlineConfigAdapter.registerConfigUpdateListener(new OnlineConfigAdapter.OnConfigUpdateListener() { // from class: com.taobao.android.fcanvas.integration.FCanvas.1
                @Override // com.taobao.android.fcanvas.integration.adapter.OnlineConfigAdapter.OnConfigUpdateListener
                public void onConfigUpdate(@Nullable String str) {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    FCanvasJNIBridge.nNotifyOnOnlineConfigChanged(str);
                }
            });
        }
    }

    @Nullable
    public FCanvasInstance createInstance(@Nullable Context context, @Nullable String str, @Nullable String str2, @Nullable FCanvasInstance.Configuration configuration) {
        if (context == null || str == null || configuration == null) {
            return null;
        }
        if (this.mIsTinyAppInsideMode) {
            loadFCanvasCoreLibrary();
        } else {
            loadUnicornLibrary(context);
        }
        installImageProviderOnce(this.mImageProvider);
        installOnlineConfigAdapter(this.mOnlineConfigAdapter);
        return new FCanvasInstance(context, str, str2, configuration, this);
    }

    public static JSONArray dumpProfileInfo() {
        String strDumpProfileInfo = FCanvasJNIBridge.dumpProfileInfo();
        if (!TextUtils.isEmpty(strDumpProfileInfo)) {
            try {
                return new JSONArray(strDumpProfileInfo);
            } catch (Throwable th) {
                Log.e(TAG, "unhandled err : ", th);
            }
        }
        return new JSONArray();
    }

    public void printLog(int i, String str, @Nullable Throwable th) {
        LoggingAdapter loggingAdapter = this.mLoggingAdapter;
        if (loggingAdapter != null) {
            try {
                loggingAdapter.printLog(3, TAG, str, th);
            } catch (Throwable th2) {
                Log.e(TAG, "unhandled err : ", th2);
            }
        }
    }

    public void updateOnlineConfig(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        FCanvasJNIBridge.nNotifyOnOnlineConfigChanged(str);
    }

    public static class Builder {
        private ExternalAdapterImageProvider imageProvider;
        private boolean isTinyAppInsideMode;
        private LoggingAdapter loggingAdapter;
        private OnlineConfigAdapter onlineConfigAdapter;

        public Builder withLoggingAdapter(@Nullable LoggingAdapter loggingAdapter) {
            this.loggingAdapter = loggingAdapter;
            return this;
        }

        public Builder withExternalImageProvider(@Nullable ExternalAdapterImageProvider externalAdapterImageProvider) {
            this.imageProvider = externalAdapterImageProvider;
            return this;
        }

        public Builder withOnlineConfigAdapter(@Nullable OnlineConfigAdapter onlineConfigAdapter) {
            this.onlineConfigAdapter = onlineConfigAdapter;
            return this;
        }

        public Builder isInsideMode(boolean z) {
            this.isTinyAppInsideMode = z;
            return this;
        }

        public FCanvas build() {
            return new FCanvas(this);
        }
    }
}
