package com.taobao.monitor.impl.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.taobao.android.weex_ability.modules.WXAPMModule;
import com.taobao.monitor.logger.DataLoggerUtils;

/* JADX INFO: loaded from: classes6.dex */
public class Global {

    @SuppressLint({"StaticFieldLeak"})
    public static final Global instance = new Global();
    public Context context;
    public volatile Handler frameMetricsHandler;
    public final HandlerThread frameMetricsThread;
    public volatile Handler handler;
    public final HandlerThread handlerThread;
    public final Handler mainHandler = new Handler(Looper.getMainLooper());
    public String namespace;
    public String publishType;

    /* JADX INFO: renamed from: sp */
    public volatile SharedPreferences f71292sp;
    public String ttid;

    public Global() {
        HandlerThread handlerThread = new HandlerThread("APM-Procedure");
        this.handlerThread = handlerThread;
        handlerThread.start();
        HandlerThread handlerThread2 = new HandlerThread("APM-FrameMetrics");
        this.frameMetricsThread = handlerThread2;
        handlerThread2.start();
    }

    public static Global instance() {
        return instance;
    }

    public Context context() {
        return this.context;
    }

    public Global setContext(Context context) {
        this.context = context;
        return this;
    }

    public Global setNamespace(String str) {
        this.namespace = str;
        return this;
    }

    public String getNamespace() {
        return this.namespace;
    }

    public Handler handler() {
        if (this.handler == null) {
            synchronized (Global.class) {
                try {
                    if (this.handler == null) {
                        this.handler = new Handler(this.handlerThread.getLooper());
                    }
                } finally {
                }
            }
        }
        return this.handler;
    }

    public Handler frameMetricsHandler() {
        if (this.frameMetricsHandler == null) {
            synchronized (Global.class) {
                try {
                    if (this.frameMetricsHandler == null) {
                        this.frameMetricsHandler = new Handler(this.frameMetricsThread.getLooper());
                    }
                } finally {
                }
            }
        }
        return this.frameMetricsHandler;
    }

    public Handler mainHandler() {
        return this.mainHandler;
    }

    public Handler getAsyncUiHandler() {
        return this.handler;
    }

    public void setTtid(String str) {
        this.ttid = str;
    }

    public String getTtid() {
        Context context = this.context;
        if (context == null) {
            return "";
        }
        if (this.ttid == null) {
            int identifier = context.getResources().getIdentifier("ttid", "string", this.context.getPackageName());
            if (identifier <= 0) {
                DataLoggerUtils.log("Global", "can not find valid ttid");
                this.ttid = "";
            } else {
                this.ttid = this.context.getString(identifier);
            }
        }
        return this.ttid;
    }

    public SharedPreferences getSp() {
        if (this.f71292sp == null) {
            synchronized (Global.class) {
                try {
                    if (this.f71292sp == null) {
                        this.f71292sp = this.context.getSharedPreferences(WXAPMModule.NAME, 0);
                    }
                } finally {
                }
            }
        }
        return this.f71292sp;
    }

    public boolean isGreyPackage() {
        Context context = this.context;
        if (context == null) {
            return false;
        }
        if (this.publishType == null) {
            int identifier = context.getResources().getIdentifier("publish_type", "string", this.context.getPackageName());
            if (identifier <= 0) {
                DataLoggerUtils.log("Global", "can not find valid publish_type");
                this.publishType = "";
            } else {
                this.publishType = this.context.getString(identifier);
            }
        }
        return "0".equals(this.publishType);
    }
}
