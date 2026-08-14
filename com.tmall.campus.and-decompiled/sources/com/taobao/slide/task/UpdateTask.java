package com.taobao.slide.task;

import android.os.Handler;
import android.os.Looper;
import androidx.core.view.PointerIconCompat;
import com.alibaba.fastjson.JSON;
import com.taobao.slide.core.SlideException;
import com.taobao.slide.core.SlideLoadEngine;
import com.taobao.slide.core.SlideReceiver;
import com.taobao.slide.model.AppDO;
import com.taobao.slide.model.AppUpdateDO;
import com.taobao.slide.request.CdnRequest;
import com.taobao.slide.stat.InnerStat;
import com.taobao.slide.stat.Monitor;
import com.taobao.slide.util.CommonUtil;
import com.taobao.slide.util.SLog;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class UpdateTask implements Runnable {
    public static Handler handler;
    public SlideLoadEngine engine;
    public Boolean fromGateWay;
    public Boolean isJson;
    public String updateInfo;
    public static AtomicInteger continueFailCounts = new AtomicInteger(0);
    public static AtomicBoolean isUpdateAllow = new AtomicBoolean(true);

    public static boolean isAllow() {
        return SlideReceiver.isNetworkValid() && isUpdateAllow.get();
    }

    public UpdateTask(SlideLoadEngine slideLoadEngine, boolean z, boolean z2, String str) {
        this.engine = slideLoadEngine;
        this.isJson = Boolean.valueOf(z);
        this.updateInfo = str;
        this.fromGateWay = Boolean.valueOf(z2);
    }

    @Override // java.lang.Runnable
    public void run() {
        AppUpdateDO appUpdateDO;
        synchronized (this) {
            try {
                if (this.isJson.booleanValue()) {
                    appUpdateDO = (AppUpdateDO) JSON.parseObject(this.updateInfo, AppUpdateDO.class);
                } else {
                    appUpdateDO = parse(this.updateInfo);
                }
            } catch (SlideException e) {
                InnerStat.commitUpdate(appUpdateDO.ver, e.getCode());
                SLog.m78587w("UpdateTask", "sync", e, new Object[0]);
                if (continueFailCounts.get() == 10) {
                    Monitor.commitCount("slide_fails", appUpdateDO.url);
                    SLog.m78588w("UpdateTask", "sync fail exceed max counts so freeze isAllow", new Object[0]);
                    if (handler == null) {
                        handler = new Handler(Looper.getMainLooper());
                    }
                    handler.postDelayed(new Runnable() { // from class: com.taobao.slide.task.UpdateTask.2
                        @Override // java.lang.Runnable
                        public void run() {
                            SLog.m78588w("UpdateTask", "sync unfreeze isAllow", new Object[0]);
                            UpdateTask.continueFailCounts.set(0);
                            UpdateTask.isUpdateAllow.set(true);
                        }
                    }, 180000L);
                    isUpdateAllow.set(false);
                }
                continueFailCounts.incrementAndGet();
            } finally {
            }
            if (appUpdateDO != null && appUpdateDO.isValid()) {
                if (!appUpdateDO.dig.equals(this.engine.getCurDigest()) && !appUpdateDO.ver.equals(this.engine.getCurVersion())) {
                    SLog.m78585i("UpdateTask", "UpdateTask", "updateInfo", this.updateInfo);
                    if (!appUpdateDO.isValid()) {
                        throw new SlideException(1002, "update invalid");
                    }
                    SLog.m78585i("UpdateTask", "run", "result", appUpdateDO);
                    try {
                        AppDO appDOSync = new CdnRequest<AppDO>(this.engine.getContext(), appUpdateDO.url, appUpdateDO.dig) { // from class: com.taobao.slide.task.UpdateTask.1
                            @Override // com.taobao.slide.request.BaseRequest
                            public AppDO parse(String str) {
                                return (AppDO) JSON.parseObject(str, AppDO.class);
                            }
                        }.sync();
                        if (appDOSync == null || !appDOSync.isValid()) {
                            throw new SlideException(PointerIconCompat.TYPE_GRAB, "index invalid");
                        }
                        if (!this.engine.getConfig().getAppKey().equals(appDOSync.app)) {
                            throw new SlideException(1021, "index appKey invalid");
                        }
                        if (!appUpdateDO.ver.equals(appDOSync.version)) {
                            throw new SlideException(1022, "index version invalid");
                        }
                        if (!CommonUtil.isLargerString(appDOSync.version, this.engine.getCurVersion())) {
                            throw new SlideException(1023, "index version not higher");
                        }
                        InnerStat.commitUpdate(appUpdateDO.ver, 0);
                        continueFailCounts.set(0);
                        isUpdateAllow.set(true);
                        appDOSync.dig = appUpdateDO.dig;
                        this.engine.process(appDOSync, this.fromGateWay.booleanValue());
                        return;
                    } catch (SlideException e2) {
                        throw e2;
                    }
                }
                return;
            }
            SLog.m78584e("UpdateTask", "updateDO invalid", "updateDO", appUpdateDO);
        }
    }

    public final AppUpdateDO parse(String str) {
        AppUpdateDO appUpdateDO = new AppUpdateDO();
        for (String str2 : str.split("&")) {
            String[] strArrSplit = str2.split("=");
            if (strArrSplit.length == 2) {
                String str3 = strArrSplit[0];
                String str4 = strArrSplit[1];
                if ("ver".equals(str3)) {
                    appUpdateDO.ver = CommonUtil.getDecodeValue(str4);
                } else if ("dig".equals(str3)) {
                    appUpdateDO.dig = CommonUtil.getDecodeValue(str4);
                } else if ("url".equals(str3)) {
                    appUpdateDO.url = CommonUtil.getDecodeValue(str4);
                }
            }
        }
        return appUpdateDO;
    }
}
