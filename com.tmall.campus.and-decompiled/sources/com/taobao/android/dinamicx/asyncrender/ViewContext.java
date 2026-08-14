package com.taobao.android.dinamicx.asyncrender;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.log.DXLog;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class ViewContext extends ContextWrapper {
    static final String TAG = "ViewContext";
    private WeakReference<Context> currContextRef;

    public ViewContext(Context context) {
        super(context.getApplicationContext());
        this.currContextRef = new WeakReference<>(context);
    }

    public void setCurrentContext(Context context) {
        this.currContextRef = new WeakReference<>(context);
    }

    public Context getCurrentContext() {
        WeakReference<Context> weakReference = this.currContextRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        WeakReference<Context> weakReference = this.currContextRef;
        Context context = weakReference != null ? weakReference.get() : null;
        if (context != null) {
            context.startActivity(intent);
        } else {
            super.startActivity(intent);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    @TargetApi(16)
    public void startActivity(Intent intent, Bundle bundle) {
        WeakReference<Context> weakReference = this.currContextRef;
        Context context = weakReference != null ? weakReference.get() : null;
        if (context != null) {
            context.startActivity(intent, bundle);
        } else {
            super.startActivity(intent, bundle);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void startActivities(Intent[] intentArr) {
        WeakReference<Context> weakReference = this.currContextRef;
        Context context = weakReference != null ? weakReference.get() : null;
        if (context != null) {
            context.startActivities(intentArr);
        } else {
            super.startActivities(intentArr);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    @TargetApi(16)
    public void startActivities(Intent[] intentArr, Bundle bundle) {
        WeakReference<Context> weakReference = this.currContextRef;
        Context context = weakReference != null ? weakReference.get() : null;
        if (context != null) {
            context.startActivities(intentArr, bundle);
        } else {
            super.startActivities(intentArr, bundle);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        WeakReference<Context> weakReference = this.currContextRef;
        Context context = weakReference != null ? weakReference.get() : null;
        if (context != null) {
            return context.getResources();
        }
        return super.getResources();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        WeakReference<Context> weakReference = this.currContextRef;
        Context context = weakReference != null ? weakReference.get() : null;
        if (context != null) {
            return context.getTheme();
        }
        return super.getTheme();
    }

    public static Context getRealContext(Context context) {
        if (context instanceof ViewContext) {
            Context currentContext = ((ViewContext) context).getCurrentContext();
            if (currentContext != null) {
                return currentContext;
            }
            DXLog.m78472d(TAG, "getRealContext but currContext is null");
        }
        return context;
    }

    @Nullable
    public static Activity getActivity(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ViewContext)) {
            return null;
        }
        Context currentContext = ((ViewContext) context).getCurrentContext();
        if (currentContext instanceof Activity) {
            return (Activity) currentContext;
        }
        return null;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        try {
            Context currentContext = getCurrentContext();
            if (currentContext != null) {
                return currentContext.registerReceiver(broadcastReceiver, intentFilter);
            }
            return super.registerReceiver(broadcastReceiver, intentFilter);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler) {
        try {
            Context currentContext = getCurrentContext();
            if (currentContext != null) {
                return currentContext.registerReceiver(broadcastReceiver, intentFilter, str, handler);
            }
            return super.registerReceiver(broadcastReceiver, intentFilter, str, handler);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        try {
            Context currentContext = getCurrentContext();
            if (currentContext != null) {
                currentContext.unregisterReceiver(broadcastReceiver);
                return;
            }
        } catch (Throwable unused) {
        }
        try {
            super.unregisterReceiver(broadcastReceiver);
        } catch (Throwable unused2) {
        }
    }
}
