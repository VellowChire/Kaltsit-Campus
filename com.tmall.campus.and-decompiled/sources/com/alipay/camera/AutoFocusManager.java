package com.alipay.camera;

import android.content.Context;
import android.hardware.Camera;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.alipay.mobile.bqcscanservice.MPaasLogger;
import com.alipay.mobile.bqcscanservice.behavior.WalletBury;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes2.dex */
public final class AutoFocusManager implements Camera.AutoFocusCallback {
    private static final long AUTO_FOCUS_INTERVAL_MS = 2000;
    private static final Collection<String> FOCUS_MODES_CALLING_AF;
    private static final String TAG = "AutoFocusManager";
    private long autoFocusInterval;
    private long beginAutofocus;
    private final Camera camera;
    private long checkAutoFocusInterval;
    private AsyncTask<?, ?, ?> checkAutoFocusTask;
    private Handler firstFocusHandler;
    private boolean focusing;
    private boolean isFirstFocus;
    private boolean needCheckAutoFocusCallback;
    private AsyncTask<?, ?, ?> outstandingTask;
    private boolean stopped;
    private final boolean useAutoFocus;

    static {
        ArrayList arrayList = new ArrayList(2);
        FOCUS_MODES_CALLING_AF = arrayList;
        arrayList.add("auto");
        arrayList.add(BQCCameraParam.FOCUS_TYPE_MACRO);
    }

    public AutoFocusManager(Context context, Camera camera) {
        this(context, camera, null, false);
    }

    public AutoFocusManager(Context context, Camera camera, String str) {
        this(context, camera, str, false);
    }

    public AutoFocusManager(Context context, Camera camera, String str, boolean z) {
        this.needCheckAutoFocusCallback = true;
        this.autoFocusInterval = 2000L;
        this.checkAutoFocusInterval = 2000L;
        this.camera = camera;
        this.firstFocusHandler = new Handler(context.getMainLooper()) { // from class: com.alipay.camera.AutoFocusManager.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                MPaasLogger.m2337d(AutoFocusManager.TAG, "AutoFocusManager start autoFous");
                AutoFocusManager.this.start();
            }
        };
        str = TextUtils.isEmpty(str) ? camera.getParameters().getFocusMode() : str;
        boolean z2 = FOCUS_MODES_CALLING_AF.contains(str) || z;
        this.useAutoFocus = z2;
        this.isFirstFocus = true;
        MPaasLogger.m2340i(TAG, "AutoFocusManager Current focus mode '" + str + "'; use auto focus? " + z2 + " requestAutoFocus: " + z);
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public synchronized void onAutoFocus(boolean z, Camera camera) {
        try {
            this.focusing = false;
            this.needCheckAutoFocusCallback = false;
            MPaasLogger.m2337d(TAG, "AutoFocusManager.onAutoFocus(): success= " + z);
            if (this.isFirstFocus) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.beginAutofocus;
                MPaasLogger.m2337d(TAG, "focus During time: " + jCurrentTimeMillis + " success: " + z);
                WalletBury.addWalletBury("recordFirstAutoFocus", new Class[]{Boolean.TYPE, Long.TYPE}, new Object[]{Boolean.valueOf(z), Long.valueOf(jCurrentTimeMillis)});
                this.isFirstFocus = false;
            }
            autoFocusAgainLater();
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void autoFocusAgainLater() {
        if (!this.stopped && this.outstandingTask == null) {
            AutoFocusTask autoFocusTask = new AutoFocusTask();
            try {
                autoFocusTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
                this.outstandingTask = autoFocusTask;
            } catch (RejectedExecutionException e) {
                MPaasLogger.m2338e(TAG, "Could not request auto focus:" + e.getMessage());
            }
        }
    }

    public synchronized void restart() {
        this.stopped = false;
        start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void start() {
        if (this.useAutoFocus) {
            this.outstandingTask = null;
            if (!this.stopped && !this.focusing) {
                try {
                    MPaasLogger.m2337d(TAG, "camera.autoFocus");
                    this.beginAutofocus = System.currentTimeMillis();
                    this.camera.autoFocus(this);
                    this.focusing = true;
                    if (this.needCheckAutoFocusCallback) {
                        CheckAutoFocusTask checkAutoFocusTask = new CheckAutoFocusTask();
                        this.checkAutoFocusTask = checkAutoFocusTask;
                        try {
                            checkAutoFocusTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
                        } catch (RejectedExecutionException e) {
                            MPaasLogger.m2338e(TAG, "CheckAutoFocusTask exception:" + e.getMessage());
                        }
                    }
                } catch (RuntimeException unused) {
                    MPaasLogger.m2338e(TAG, "Unexpected exception while focusing");
                    autoFocusAgainLater();
                }
            }
        }
    }

    private synchronized void cancelOutstandingTask() {
        try {
            AsyncTask<?, ?, ?> asyncTask = this.outstandingTask;
            if (asyncTask != null) {
                if (asyncTask.getStatus() != AsyncTask.Status.FINISHED) {
                    this.outstandingTask.cancel(true);
                }
                this.outstandingTask = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void cancelCheckAutoFocusTask() {
        try {
            AsyncTask<?, ?, ?> asyncTask = this.checkAutoFocusTask;
            if (asyncTask != null) {
                if (asyncTask.getStatus() != AsyncTask.Status.FINISHED) {
                    this.checkAutoFocusTask.cancel(true);
                }
                this.checkAutoFocusTask = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void stop() {
        this.stopped = true;
        if (this.useAutoFocus) {
            cancelOutstandingTask();
            cancelCheckAutoFocusTask();
            try {
                this.camera.cancelAutoFocus();
                this.focusing = false;
            } catch (RuntimeException e) {
                MPaasLogger.m2338e(TAG, "Unexpected exception while cancelling focusing:" + e.getMessage());
            }
        }
    }

    public final class CheckAutoFocusTask extends AsyncTask<Object, Object, Object> {
        private CheckAutoFocusTask() {
        }

        @Override // android.os.AsyncTask
        public Object doInBackground(Object... objArr) {
            try {
                Thread.sleep(AutoFocusManager.this.checkAutoFocusInterval);
            } catch (InterruptedException unused) {
                MPaasLogger.m2338e(AutoFocusManager.TAG, "InterruptedException");
            }
            if (!AutoFocusManager.this.needCheckAutoFocusCallback) {
                return null;
            }
            try {
                AutoFocusManager.this.camera.cancelAutoFocus();
            } catch (RuntimeException e) {
                MPaasLogger.m2338e(AutoFocusManager.TAG, "exception while cancel autofocus:" + e.getMessage());
            }
            AutoFocusManager.this.focusing = false;
            AutoFocusManager.this.needCheckAutoFocusCallback = false;
            AutoFocusManager.this.start();
            return null;
        }
    }

    public final class AutoFocusTask extends AsyncTask<Object, Object, Object> {
        private AutoFocusTask() {
        }

        @Override // android.os.AsyncTask
        public Object doInBackground(Object... objArr) {
            try {
                Thread.sleep(AutoFocusManager.this.autoFocusInterval);
            } catch (InterruptedException unused) {
            }
            AutoFocusManager.this.start();
            return null;
        }
    }

    public void startAutoFocus() {
        Handler handler = this.firstFocusHandler;
        if (handler != null) {
            handler.sendEmptyMessage(0);
        }
    }

    public void setAutoFocusInterval(long j) {
        if (j >= 0) {
            this.autoFocusInterval = j;
        }
    }

    public void setCheckAutoFocusInterval(long j) {
        if (j >= 0) {
            this.checkAutoFocusInterval = j;
        }
    }
}
