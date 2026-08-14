package com.taobao.update.adapter;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.alibaba.emas.publish.EmasPublishCallback;
import com.alibaba.emas.publish.EmasPublishRequest;
import com.alibaba.emas.publish.EmasPublishService;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.base.AccsAbstractDataListener;
import com.taobao.orange.OrangeConfig;
import com.taobao.slide.api.SlideLoad;
import com.taobao.slide.control.LocalProp;
import com.taobao.update.datasource.UpdateConstant;
import com.taobao.update.datasource.UpdateDataSource;
import com.taobao.update.datasource.slide.PodNameGetter;
import com.taobao.update.datasource.slide.SlideUpdater;
import com.taobao.update.datasource.slide.SlideUpdater.DefaultSlideSubscriber;
import com.taobao.update.datasource.slide.TtidCompare;
import com.taobao.update.utils.CpuArchUtils;
import java.io.Serializable;
import java.util.HashMap;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopBuilder;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateAdapter {
    public static boolean hasInit = false;
    public Boolean hasAccs;
    public Boolean hasAppMonitor;
    public Boolean hasEmasPublish;
    public Boolean hasMtop;
    public Boolean hasOrange;
    public Boolean hasSlide;
    public boolean subscribed = false;

    public JSONObject invokePullApi(Serializable serializable, Context context, String str, boolean z) {
        if (!hasMtop()) {
            android.util.Log.e("UpdateAdapter", "mtop is not found");
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            str = "600000";
        }
        MtopBuilder mtopBuilderBuild = Mtop.instance(z ? Mtop.InterfaceC25476Id.OPEN : Mtop.InterfaceC25476Id.INNER, context).build(serializable, str);
        mtopBuilderBuild.reqMethod(MethodEnum.GET);
        MtopResponse mtopResponseSyncRequest = mtopBuilderBuild.syncRequest();
        if (mtopResponseSyncRequest.isApiSuccess()) {
            try {
                String str2 = new String(mtopResponseSyncRequest.getBytedata());
                if (!TextUtils.isEmpty(str2)) {
                    JSONObject object = JSON.parseObject(str2);
                    if (object.containsKey("data")) {
                        return object.getJSONObject("data");
                    }
                }
            } catch (Exception e) {
                android.util.Log.e("UpdateAdapter", "get mtop data exception", e);
            }
        } else {
            if (!TextUtils.isEmpty(mtopResponseSyncRequest.getRetCode()) && !TextUtils.isEmpty(mtopResponseSyncRequest.getRetMsg()) && mtopResponseSyncRequest.getRetCode().equals("USE_ALTER_SYSTEM_DATA") && mtopResponseSyncRequest.getRetMsg().equals("走变更sdk")) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("degrade", (Object) Boolean.TRUE);
                return jSONObject;
            }
            android.util.Log.e("UpdateAdapter", "invoke mtop api error, " + mtopResponseSyncRequest.getRetMsg());
        }
        return null;
    }

    public synchronized void registerPushApi(Context context, AccsAbstractDataListener accsAbstractDataListener) {
        if (hasAccs()) {
            if (hasInit) {
                return;
            }
            hasInit = true;
            ACCSManager.registerDataListener(context, "mtl", accsAbstractDataListener);
        }
    }

    public String getConfig(String str, String str2, String str3) {
        return hasOrange() ? OrangeConfig.getInstance().getConfig(str, str2, str3) : str3;
    }

    public void commitSuccess(String str, String str2, String str3) {
        if (hasAppMonitor()) {
            AppMonitor.Alarm.commitSuccess(str, str2, str3);
        }
    }

    public void executeThread(final Runnable runnable) {
        new AsyncTask<Void, Void, Void>() { // from class: com.taobao.update.adapter.UpdateAdapter.1
            @Override // android.os.AsyncTask
            public Void doInBackground(Void... voidArr) {
                runnable.run();
                return null;
            }
        }.execute(new Void[0]);
    }

    public final boolean hasOrange() {
        if (this.hasOrange == null) {
            try {
                Class.forName(OrangeConfig.class.getName());
                this.hasOrange = Boolean.TRUE;
            } catch (Throwable unused) {
                this.hasOrange = Boolean.FALSE;
            }
        }
        return this.hasOrange.booleanValue();
    }

    public boolean hasMtop() {
        if (this.hasMtop == null) {
            try {
                Class.forName(Mtop.class.getName());
                this.hasMtop = Boolean.TRUE;
            } catch (Throwable unused) {
                this.hasMtop = Boolean.FALSE;
            }
        }
        return this.hasMtop.booleanValue();
    }

    public boolean hasAccs() {
        if (this.hasAccs == null) {
            try {
                Class.forName(AccsAbstractDataListener.class.getName());
                this.hasAccs = Boolean.TRUE;
            } catch (Throwable unused) {
                this.hasAccs = Boolean.FALSE;
            }
        }
        return this.hasAccs.booleanValue();
    }

    public boolean hasAppMonitor() {
        if (this.hasAppMonitor == null) {
            try {
                Class.forName(AppMonitor.class.getName());
                this.hasAppMonitor = Boolean.TRUE;
            } catch (Throwable unused) {
                this.hasAppMonitor = Boolean.FALSE;
            }
        }
        return this.hasAppMonitor.booleanValue();
    }

    public void registerSlideApi(SlideUpdater slideUpdater, String str, boolean z) {
        if (!hasSlide() || this.subscribed) {
            return;
        }
        SlideLoad.getInstance().addProperty(new LocalProp("channel", str, new TtidCompare()));
        SlideLoad slideLoad = SlideLoad.getInstance();
        String[] podNames = PodNameGetter.create(UpdateDataSource.sGroup).getPodNames();
        slideUpdater.getClass();
        slideLoad.subscribe(podNames, slideUpdater.new DefaultSlideSubscriber(null, z));
        this.subscribed = true;
    }

    public boolean hasSlide() {
        if (this.hasSlide == null) {
            try {
                Class.forName(SlideLoad.class.getName());
                this.hasSlide = Boolean.TRUE;
            } catch (Throwable unused) {
                this.hasSlide = Boolean.FALSE;
            }
        }
        return this.hasSlide.booleanValue();
    }

    public void registerEmasPublishApi(String str, EmasPublishCallback emasPublishCallback) {
        EmasPublishRequest emasPublishRequest = new EmasPublishRequest();
        emasPublishRequest.bizName = "main";
        emasPublishRequest.currentVersion = str;
        emasPublishRequest.callback = emasPublishCallback;
        emasPublishRequest.args = new HashMap();
        emasPublishRequest.args.put("cpuArch", String.valueOf(CpuArchUtils.getCpuArch()));
        EmasPublishService.getInstance().registEmasPublish(emasPublishRequest);
    }

    public boolean hasEmasPublish() {
        if (this.hasEmasPublish == null) {
            try {
                Class.forName(EmasPublishService.class.getName());
                this.hasEmasPublish = Boolean.TRUE;
            } catch (Throwable unused) {
                this.hasEmasPublish = Boolean.FALSE;
            }
        }
        return this.hasEmasPublish.booleanValue();
    }

    public boolean openEmasPublish() {
        return getConfig(UpdateConstant.UPDATE_EMAS_CONFIG_GROUP, UpdateConstant.UPDATE_MTOP_OPEN, "true").equals("false");
    }
}
