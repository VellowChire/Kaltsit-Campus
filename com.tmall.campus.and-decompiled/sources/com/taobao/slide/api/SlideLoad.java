package com.taobao.slide.api;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import anetwork.channel.interceptor.InterceptorManager;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.p1450ta.utdid2.device.UTDevice;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.slide.compare.HashCompare;
import com.taobao.slide.compare.StringCompare;
import com.taobao.slide.compare.VersionCompare;
import com.taobao.slide.control.ExpParse;
import com.taobao.slide.control.LocalProp;
import com.taobao.slide.core.SlideLoadEngine;
import com.taobao.slide.core.SlideReceiver;
import com.taobao.slide.model.StatData;
import com.taobao.slide.model.SubKey;
import com.taobao.slide.plugin.SlideWVPlugin;
import com.taobao.slide.probe.SlideInterceptor;
import com.taobao.slide.request.BaseRequest;
import com.taobao.slide.stat.BizStatData;
import com.taobao.slide.stat.InnerStat;
import com.taobao.slide.stat.Monitor;
import com.taobao.slide.stat.MonitorProxy;
import com.taobao.slide.task.PushTask;
import com.taobao.slide.util.CommonUtil;
import com.taobao.slide.util.Precondition;
import com.taobao.slide.util.SLog;
import com.taobao.slide.util.TaskExecutor;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public class SlideLoad {
    public static final Object ERROR_PROP_NULL = "prop is null";
    public static boolean isDebug = false;
    public Context ctx;
    public SlideLoadEngine engine;
    public Map<SubKey, SlideSubscriber> failSubscribers;
    public AtomicBoolean initialized;
    public String utdid;

    public SlideLoad() {
        this.initialized = new AtomicBoolean(false);
        this.failSubscribers = new ConcurrentHashMap();
    }

    public static class SlideLoadHolder {
        public static final SlideLoad INSTANCE = new SlideLoad();
    }

    public static SlideLoad getInstance() {
        return SlideLoadHolder.INSTANCE;
    }

    @AnyThread
    public void init(@NonNull Context context, @NonNull final SlideConfig slideConfig) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Precondition.checkNotNull(context, "init error as context is null");
        Precondition.checkNotNull(slideConfig, "init error as slideConfig is null");
        if (this.initialized.get()) {
            SLog.m78582d("Load", "init already", new Object[0]);
        } else {
            this.ctx = context.getApplicationContext();
            TaskExecutor.submit(new Runnable() { // from class: com.taobao.slide.api.SlideLoad.1
                @Override // java.lang.Runnable
                public void run() {
                    if (SlideLoad.this.initialized.get()) {
                        return;
                    }
                    try {
                        if (CommonUtil.isMainProcess(SlideLoad.this.ctx)) {
                            SlideLoad.this.registerReceiver();
                            SlideLoad slideLoad = SlideLoad.this;
                            slideLoad.utdid = UTDevice.getUtdid(slideLoad.ctx);
                            boolean z = (SlideLoad.this.ctx.getApplicationInfo().flags & 2) != 0;
                            SlideLoad.isDebug = z;
                            SLog.setUseTLog(!z);
                            SLog.m78585i("Load", "init start", "sdkVersion", "1.0.0", "utdid", SlideLoad.this.utdid, WeexContainerFragment.KEY_CONFIG, slideConfig.toString());
                            SlideLoad.this.initLocalProp(slideConfig);
                            SlideLoad slideLoad2 = SlideLoad.this;
                            slideLoad2.engine = new SlideLoadEngine(slideLoad2.ctx, slideConfig);
                            SlideLoad.this.engine.init();
                            SlideLoad.this.initInterceptor();
                            SlideLoad.this.initialized.set(true);
                            for (Map.Entry<SubKey, SlideSubscriber> entry : SlideLoad.this.failSubscribers.entrySet()) {
                                SlideLoad.this.engine.subscribe(entry.getKey(), entry.getValue());
                            }
                            SlideLoad.this.failSubscribers.clear();
                            SlideLoad.this.checkUtdid();
                            SlideLoad.this.registerWVPlugin();
                            SLog.m78585i("Load", "init", "time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                            return;
                        }
                        SLog.m78588w("Load", "init broken as not in main process", new Object[0]);
                    } catch (Throwable th) {
                        InnerStat.commitUpdate(null, 1000);
                        SLog.m78587w("Load", "init", th, new Object[0]);
                    }
                }
            });
        }
    }

    public final void registerWVPlugin() {
        try {
            WVPluginManager.registerPlugin("Slide", SlideWVPlugin.class);
        } catch (Throwable unused) {
            SLog.m78588w("Load", "SlideWVPlugin register fail, can not find WV", new Object[0]);
        }
    }

    public final void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        this.ctx.registerReceiver(new SlideReceiver(), intentFilter);
    }

    public final void initLocalProp(SlideConfig slideConfig) {
        StringCompare stringCompare = new StringCompare();
        ExpParse.addProperty(new LocalProp("did_hash", this.utdid, new HashCompare()).setDefault(true), new LocalProp("ttid", slideConfig.getTtid(), stringCompare).setDefault(true), new LocalProp("app_ver", slideConfig.getAppVersion(), new VersionCompare()).setDefault(true), new LocalProp("os_ver", String.valueOf(Build.VERSION.SDK_INT), new VersionCompare()).setDefault(true), new LocalProp("m_vendor", Build.MANUFACTURER, stringCompare).setDefault(true), new LocalProp("m_brand", Build.BRAND, stringCompare).setDefault(true), new LocalProp("m_model", Build.MODEL, stringCompare).setDefault(true));
    }

    public final void initInterceptor() {
        try {
            BaseRequest.existNetworkSdk = true;
        } catch (Throwable unused) {
            SLog.m78588w("Load", "init not found taobao networksdk", new Object[0]);
        }
        try {
            InterceptorManager.addInterceptor(new SlideInterceptor(this.engine));
        } catch (Throwable unused2) {
            SLog.m78588w("Load", "init not found networksdk interceptor", new Object[0]);
        }
    }

    public final void checkUtdid() {
        SharedPreferences sharedPreferences = this.ctx.getSharedPreferences("slide_utdid", 0);
        String string = sharedPreferences.getString("local", "");
        if (!this.utdid.equals(string)) {
            sharedPreferences.edit().putString("local", this.utdid).commit();
            if (TextUtils.isEmpty(string)) {
                Monitor.commitSuccess("slide_utdid", null);
                return;
            } else {
                SLog.m78588w("Load", "init utdid has changed", new Object[0]);
                Monitor.commitFail("slide_utdid", null, null, null);
                return;
            }
        }
        Monitor.commitSuccess("slide_utdid", null);
    }

    @AnyThread
    public void subscribe(@NonNull final String[] strArr, @NonNull final SlideSubscriber slideSubscriber) {
        Precondition.checkNotNull(strArr, "podname is empty");
        Precondition.checkNotNull(slideSubscriber, "subscriber is null");
        TaskExecutor.submit(new Runnable() { // from class: com.taobao.slide.api.SlideLoad.2
            @Override // java.lang.Runnable
            public void run() {
                SubKey subKey = new SubKey(strArr);
                SlideLoad slideLoad = SlideLoad.this;
                SlideLoadEngine slideLoadEngine = slideLoad.engine;
                if (slideLoadEngine == null) {
                    slideLoad.failSubscribers.put(subKey, slideSubscriber);
                    SLog.m78588w("Load", "subscribe delay wait init complete", new Object[0]);
                } else {
                    slideLoadEngine.subscribe(subKey, slideSubscriber);
                }
            }
        });
    }

    @AnyThread
    public void addProperty(@NonNull LocalProp localProp) {
        Precondition.checkNotNull(localProp, ERROR_PROP_NULL);
        String key = localProp.getKey();
        if ("did_hash".equals(key) || "app_ver".equals(key) || "os_ver".equals(key) || "m_vendor".equals(key) || "m_brand".equals(key) || "m_model".equals(key)) {
            SLog.m78584e("Load", "addProperty fail as not allow cover build-in prop", new Object[0]);
        } else {
            ExpParse.addProperty(localProp);
        }
    }

    @AnyThread
    @Deprecated
    public void commitDownload(@NonNull StatData statData, @NonNull String str, int i, String str2) {
        Precondition.checkNotEmpty(str);
        if (statData == null) {
            SLog.m78584e("BizStat", "commitDownload statData null", "digest", str);
            return;
        }
        if (statData.stat == 2) {
            SLog.m78585i("Load", "commitDownload", "pod", statData.bizId);
            BizStatData bizStatData = new BizStatData();
            bizStatData.bizId = statData.bizId;
            bizStatData.etag = statData.etag;
            bizStatData.podver = statData.podver;
            bizStatData.appSnapshotVersion = statData.appSnapshotVersion;
            bizStatData.digest = str;
            bizStatData.code = i;
            bizStatData.message = str2;
            MonitorProxy.getBizStat().commitDownload(bizStatData);
        }
    }

    @AnyThread
    @Deprecated
    public void commitUse(@NonNull StatData statData, @NonNull String str, int i, String str2) {
        if (TextUtils.isEmpty(str) || statData == null) {
            SLog.m78584e("Load", "commitUse param null", new Object[0]);
            return;
        }
        if (statData.stat == 2) {
            SLog.m78585i("Load", "commitUse", "pod", statData.bizId);
            BizStatData bizStatData = new BizStatData();
            bizStatData.bizId = statData.bizId;
            bizStatData.etag = statData.etag;
            bizStatData.podver = statData.podver;
            bizStatData.appSnapshotVersion = statData.appSnapshotVersion;
            bizStatData.digest = str;
            bizStatData.code = i;
            bizStatData.message = str2;
            MonitorProxy.getBizStat().commitUse(bizStatData);
        }
    }

    @AnyThread
    public void handlePush(String str) {
        TaskExecutor.submit(new PushTask(str, this.engine));
    }

    @AnyThread
    public JSONObject getAppSnapshot() {
        SlideLoadEngine slideLoadEngine = this.engine;
        if (slideLoadEngine != null) {
            return JSON.parseObject(JSON.toJSONString(slideLoadEngine.getCurAppDO()));
        }
        return null;
    }
}
