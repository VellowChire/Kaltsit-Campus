package com.byazt.svj;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.tnv.BinderC10132vf;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.receiver.PluginBroadcastReceiver;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.byazt.svj.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 448, 63})
public class C10064a {

    /* JADX INFO: renamed from: a */
    public static C10064a f45483a;

    /* JADX INFO: renamed from: t */
    public final Map<String, vf> f45485t = new ConcurrentHashMap();

    /* JADX INFO: renamed from: dt */
    public final Map<PluginBroadcastReceiver, BroadcastReceiver> f45484dt = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vf */
    public final Set<Integer> f45486vf = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: com.byazt.svj.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 448, 108})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public final Set<PluginBroadcastReceiver> f45487a = new CopyOnWriteArraySet();

        /* JADX INFO: renamed from: vf */
        public String f45488vf;

        public void registerReceiver(PluginBroadcastReceiver pluginBroadcastReceiver) {
            if (pluginBroadcastReceiver != null) {
                this.f45487a.add(pluginBroadcastReceiver);
            }
        }

        public void unregisterReceiver(PluginBroadcastReceiver pluginBroadcastReceiver) {
            if (pluginBroadcastReceiver != null) {
                try {
                    if (this.f45487a.size() > 0) {
                        this.f45487a.remove(pluginBroadcastReceiver);
                    }
                } catch (Throwable th) {
                    ZeusLogger.m55335w(ZeusLogger.TAG_RECEIVER, "unregisterReceiver-plugin-receiver->action:" + this.f45488vf + "[exception]:", th);
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public void m49031vf(Context context, Intent intent) {
            Set<PluginBroadcastReceiver> set = this.f45487a;
            if (set == null || set.size() <= 0) {
                return;
            }
            for (PluginBroadcastReceiver pluginBroadcastReceiver : this.f45487a) {
                if (pluginBroadcastReceiver != null) {
                    try {
                        pluginBroadcastReceiver.onReceive(context, intent);
                    } catch (Throwable th) {
                        ZeusLogger.m55335w(ZeusLogger.TAG_RECEIVER, "plugin-receiver->action:" + (intent != null ? intent.getAction() : "") + "[exception]:", th);
                    }
                }
            }
        }
    }

    private C10064a() {
    }

    /* JADX INFO: renamed from: vf */
    public static C10064a m49027vf() {
        if (f45483a == null) {
            synchronized (BinderC10132vf.class) {
                try {
                    if (f45483a == null) {
                        f45483a = new C10064a();
                    }
                } finally {
                }
            }
        }
        return f45483a;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m49030vf(int i) {
        return this.f45486vf.contains(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: vf */
    private void m49028vf(IntentFilter intentFilter, PluginBroadcastReceiver pluginBroadcastReceiver) {
        if (intentFilter == null || intentFilter.actionsIterator() == null) {
            return;
        }
        Iterator<String> itActionsIterator = intentFilter.actionsIterator();
        while (itActionsIterator.hasNext()) {
            String next = itActionsIterator.next();
            if (next != null) {
                vf vfVar = this.f45485t.get(next);
                if (vfVar != null) {
                    vfVar.registerReceiver(pluginBroadcastReceiver);
                } else {
                    vf vfVar2 = new vf();
                    vfVar2.f45488vf = next;
                    vfVar2.registerReceiver(pluginBroadcastReceiver);
                    this.f45485t.put(next, vfVar2);
                }
            }
        }
    }

    public Intent registerReceiver(Context context, PluginBroadcastReceiver pluginBroadcastReceiver, IntentFilter intentFilter) {
        Intent intentRegisterReceiver;
        if (intentFilter == null || intentFilter.actionsIterator() == null) {
            return null;
        }
        if (pluginBroadcastReceiver == null) {
            if (Build.VERSION.SDK_INT >= 34 && context.getApplicationInfo().targetSdkVersion >= 34) {
                return context.registerReceiver(null, intentFilter, 2);
            }
            return context.registerReceiver(null, intentFilter);
        }
        BroadcastReceiverProxy broadcastReceiverProxy = new BroadcastReceiverProxy();
        if (Build.VERSION.SDK_INT >= 34 && context.getApplicationInfo().targetSdkVersion >= 34) {
            intentRegisterReceiver = context.registerReceiver(broadcastReceiverProxy, intentFilter, 2);
        } else {
            intentRegisterReceiver = context.registerReceiver(broadcastReceiverProxy, intentFilter);
        }
        this.f45484dt.put(pluginBroadcastReceiver, broadcastReceiverProxy);
        m49028vf(intentFilter, pluginBroadcastReceiver);
        return intentRegisterReceiver;
    }

    public Intent registerReceiver(Context context, PluginBroadcastReceiver pluginBroadcastReceiver, IntentFilter intentFilter, String str, Handler handler) {
        Intent intentRegisterReceiver;
        if (intentFilter == null || intentFilter.actionsIterator() == null) {
            return null;
        }
        if (pluginBroadcastReceiver == null) {
            if (Build.VERSION.SDK_INT >= 34 && context.getApplicationInfo().targetSdkVersion >= 34) {
                return context.registerReceiver(null, intentFilter, 2);
            }
            return context.registerReceiver(null, intentFilter);
        }
        BroadcastReceiverProxy broadcastReceiverProxy = new BroadcastReceiverProxy();
        if (Build.VERSION.SDK_INT >= 34 && context.getApplicationInfo().targetSdkVersion >= 34) {
            intentRegisterReceiver = context.registerReceiver(broadcastReceiverProxy, intentFilter, str, handler, 2);
        } else {
            intentRegisterReceiver = context.registerReceiver(broadcastReceiverProxy, intentFilter, str, handler);
        }
        this.f45484dt.put(pluginBroadcastReceiver, broadcastReceiverProxy);
        if (handler != null) {
            this.f45486vf.add(Integer.valueOf(broadcastReceiverProxy.hashCode()));
        }
        m49028vf(intentFilter, pluginBroadcastReceiver);
        return intentRegisterReceiver;
    }

    public Intent registerReceiver(Context context, PluginBroadcastReceiver pluginBroadcastReceiver, IntentFilter intentFilter, int i) {
        if (intentFilter == null || intentFilter.actionsIterator() == null) {
            return null;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (pluginBroadcastReceiver == null) {
            if (i2 >= 34 && context.getApplicationInfo().targetSdkVersion >= 34) {
                return context.registerReceiver(null, intentFilter, 2);
            }
            return context.registerReceiver(null, intentFilter);
        }
        BroadcastReceiverProxy broadcastReceiverProxy = new BroadcastReceiverProxy();
        Intent intentRegisterReceiver = context.registerReceiver(broadcastReceiverProxy, intentFilter, i);
        this.f45484dt.put(pluginBroadcastReceiver, broadcastReceiverProxy);
        m49028vf(intentFilter, pluginBroadcastReceiver);
        return intentRegisterReceiver;
    }

    public Intent registerReceiver(Context context, PluginBroadcastReceiver pluginBroadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i) {
        if (intentFilter == null || intentFilter.actionsIterator() == null) {
            return null;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (pluginBroadcastReceiver == null) {
            if (i2 >= 34 && context.getApplicationInfo().targetSdkVersion >= 34) {
                return context.registerReceiver(null, intentFilter, 2);
            }
            return context.registerReceiver(null, intentFilter);
        }
        BroadcastReceiverProxy broadcastReceiverProxy = new BroadcastReceiverProxy();
        Intent intentRegisterReceiver = context.registerReceiver(broadcastReceiverProxy, intentFilter, str, handler, i);
        this.f45484dt.put(pluginBroadcastReceiver, broadcastReceiverProxy);
        if (handler != null) {
            this.f45486vf.add(Integer.valueOf(broadcastReceiverProxy.hashCode()));
        }
        m49028vf(intentFilter, pluginBroadcastReceiver);
        return intentRegisterReceiver;
    }

    public void unregisterReceiver(Context context, PluginBroadcastReceiver pluginBroadcastReceiver) {
        Iterator<Map.Entry<String, vf>> it = this.f45485t.entrySet().iterator();
        while (it.hasNext()) {
            vf value = it.next().getValue();
            if (value != null) {
                value.unregisterReceiver(pluginBroadcastReceiver);
            }
            BroadcastReceiver broadcastReceiver = this.f45484dt.get(pluginBroadcastReceiver);
            if (broadcastReceiver != null) {
                try {
                    this.f45486vf.remove(Integer.valueOf(broadcastReceiver.hashCode()));
                    this.f45484dt.remove(pluginBroadcastReceiver);
                    context.unregisterReceiver(broadcastReceiver);
                } catch (Throwable th) {
                    ZeusLogger.m55335w(ZeusLogger.TAG_RECEIVER, "unregisterReceiver-移除系统注册的广播发生异常:", th);
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m49029vf(Context context, Intent intent) {
        vf value;
        if (intent == null || intent.getAction() == null) {
            return;
        }
        String action = intent.getAction();
        Map<String, vf> map = this.f45485t;
        if (map == null || map.size() <= 0) {
            return;
        }
        for (Map.Entry<String, vf> entry : this.f45485t.entrySet()) {
            if (action.equals(entry.getKey()) && (value = entry.getValue()) != null) {
                value.m49031vf(context, intent);
            }
        }
    }
}
