package com.taobao.update.datasource;

import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.widget.Toast;
import com.alibaba.emas.publish.EmasPublishService;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.update.adapter.UpdateAdapter;
import com.taobao.update.datasource.accs.AccsUpdater;
import com.taobao.update.datasource.data.UpdateDataListener;
import com.taobao.update.datasource.emas.EmasPublishUpdater;
import com.taobao.update.datasource.emas.EmasPublishUpdater.PublishCallback;
import com.taobao.update.datasource.local.UpdateInfo;
import com.taobao.update.datasource.local.UpdateLocalDataStore;
import com.taobao.update.datasource.logger.Log;
import com.taobao.update.datasource.logger.LoggerWrapper;
import com.taobao.update.datasource.mtop.MtopUpdater;
import com.taobao.update.datasource.slide.SlideUpdater;
import com.taobao.update.types.PatchType;
import com.taobao.update.utils.UpdateUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateDataSource implements UpdateDataListener {
    public static boolean inited = false;
    public static Application sContext;
    public static String sGroup;
    public static UpdateAdapter sUpdateAdapter;
    public Handler handler;
    public HandlerThread handlerThread;
    public String ttid;
    public UpdateStrategy updateStrategy;
    public static Map<String, UpdateListener> listenerMap = new HashMap();
    public static UpdateDataSource INSTANCE = new UpdateDataSource();
    public volatile boolean hasUpdate = false;
    public Map<String, IUpdater> updaters = new HashMap();
    public final int ACCS = 0;
    public final int MTOP = 1;
    public final int SCAN = 2;
    public final int SLIDE = 3;
    public final int SAFE_MODE = 4;
    public final int NOTICE = 5;
    public final int EMAS_PUBLISH = 6;
    public Log log = LoggerWrapper.getLog(UpdateDataSource.class, (Log) null);
    public volatile boolean isUpdating = false;

    public static /* synthetic */ AddUpdateCallback access$000(UpdateDataSource updateDataSource) {
        updateDataSource.getClass();
        return null;
    }

    public UpdateDataSource() {
        this.handlerThread = null;
        HandlerThread handlerThread = new HandlerThread(getClass().getName());
        this.handlerThread = handlerThread;
        handlerThread.start();
        this.handler = new Handler(this.handlerThread.getLooper()) { // from class: com.taobao.update.datasource.UpdateDataSource.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                switch (message.what) {
                    case 0:
                        UpdateInfo updateInfo = (UpdateInfo) message.obj;
                        UpdateDataSource updateDataSource = UpdateDataSource.this;
                        UpdateDataSource.access$000(updateDataSource);
                        updateDataSource.buildTasks(updateInfo, true, null, UpdateConstant.ACCS_SOURCE);
                        try {
                            TaskManager.instance().run();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        break;
                    case 1:
                        UpdateInfo updateInfo2 = (UpdateInfo) message.obj;
                        Bundle data = message.getData();
                        UpdateDataSource updateDataSource2 = UpdateDataSource.this;
                        boolean z = data.getBoolean(AtomString.ATOM_EXT_background);
                        UpdateDataSource.access$000(UpdateDataSource.this);
                        updateDataSource2.buildTasks(updateInfo2, z, null, UpdateConstant.MTOP_SOURCE);
                        try {
                            TaskManager.instance().run();
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                            return;
                        }
                        break;
                    case 2:
                        Object obj = message.obj;
                        if (obj != null) {
                            UpdateDataSource updateDataSource3 = UpdateDataSource.this;
                            UpdateDataSource.access$000(updateDataSource3);
                            updateDataSource3.buildTasks((UpdateInfo) obj, false, null, UpdateConstant.SCAN);
                        }
                        try {
                            TaskManager.instance().run();
                        } catch (InterruptedException e3) {
                            e3.printStackTrace();
                            return;
                        }
                        break;
                    case 3:
                        Object obj2 = message.obj;
                        if (obj2 != null) {
                            Bundle data2 = message.getData();
                            UpdateDataSource updateDataSource4 = UpdateDataSource.this;
                            boolean z2 = data2.getBoolean(AtomString.ATOM_EXT_background);
                            UpdateDataSource.access$000(UpdateDataSource.this);
                            updateDataSource4.buildTasks((UpdateInfo) obj2, z2, null, UpdateConstant.SLIDE);
                        }
                        try {
                            TaskManager.instance().run();
                        } catch (InterruptedException e4) {
                            e4.printStackTrace();
                            return;
                        }
                        break;
                    case 4:
                        Object obj3 = message.obj;
                        if (obj3 != null) {
                            UpdateDataSource updateDataSource5 = UpdateDataSource.this;
                            UpdateDataSource.access$000(updateDataSource5);
                            updateDataSource5.buildTasks((UpdateInfo) obj3, true, null, UpdateConstant.SAFE_MODE);
                        }
                        try {
                            TaskManager.instance().run();
                        } catch (InterruptedException e5) {
                            e5.printStackTrace();
                            return;
                        }
                        break;
                    case 5:
                        UpdateInfo updateInfo3 = (UpdateInfo) message.obj;
                        Bundle data3 = message.getData();
                        UpdateDataSource updateDataSource6 = UpdateDataSource.this;
                        boolean z3 = data3.getBoolean(AtomString.ATOM_EXT_background);
                        UpdateDataSource.access$000(UpdateDataSource.this);
                        updateDataSource6.buildTasks(updateInfo3, z3, null, "NOTICE");
                        try {
                            TaskManager.instance().run();
                        } catch (InterruptedException e6) {
                            e6.printStackTrace();
                            return;
                        }
                        break;
                    case 6:
                        UpdateInfo updateInfo4 = (UpdateInfo) message.obj;
                        Bundle data4 = message.getData();
                        UpdateDataSource updateDataSource7 = UpdateDataSource.this;
                        boolean z4 = data4.getBoolean(AtomString.ATOM_EXT_background);
                        UpdateDataSource.access$000(UpdateDataSource.this);
                        updateDataSource7.buildTasks(updateInfo4, z4, null, UpdateConstant.EMAS_PUBLISH);
                        try {
                            TaskManager.instance().run();
                        } catch (InterruptedException e7) {
                            e7.printStackTrace();
                            return;
                        }
                        break;
                }
            }
        };
    }

    public static UpdateDataSource getInstance() {
        return INSTANCE;
    }

    public Application getApplication() {
        return sContext;
    }

    public void registerListener(String str, UpdateListener updateListener) {
        listenerMap.put(str, updateListener);
    }

    public IUpdater getUpdater(String str) {
        return this.updaters.get(str);
    }

    public synchronized void init(Application application, String str, String str2, boolean z, UpdateAdapter updateAdapter) {
        try {
            if (inited) {
                return;
            }
            inited = true;
            sGroup = str;
            this.ttid = str2;
            sContext = application;
            sUpdateAdapter = updateAdapter;
            this.updateStrategy = new UpdateStrategy();
            if (updateAdapter.hasSlide()) {
                SlideUpdater slideUpdater = new SlideUpdater(this.handler);
                slideUpdater.registerDataListener(this);
                this.updaters.put(UpdateConstant.SLIDE, slideUpdater);
            }
            if (updateAdapter.hasEmasPublish() && sUpdateAdapter.openEmasPublish()) {
                this.log.mo78623e("UpdateSDK use emas publish update init");
                EmasPublishUpdater emasPublishUpdater = new EmasPublishUpdater(this.handler);
                emasPublishUpdater.registerDataListener(this);
                this.updaters.put(UpdateConstant.EMAS_PUBLISH, emasPublishUpdater);
                EmasPublishService.getInstance().init(application, Boolean.valueOf(z), str, str2);
                sUpdateAdapter.registerEmasPublishApi(UpdateUtils.getVersionName(), emasPublishUpdater.new PublishCallback());
            }
            MtopUpdater mtopUpdater = new MtopUpdater(application, str2, str, z);
            mtopUpdater.registerDataListener(this);
            this.updaters.put(UpdateConstant.MTOP_SOURCE, mtopUpdater);
            if (updateAdapter.hasAccs()) {
                AccsUpdater accsUpdater = new AccsUpdater(sUpdateAdapter);
                accsUpdater.registerDataListener(this);
                this.updaters.put(UpdateConstant.ACCS_SOURCE, accsUpdater);
                sUpdateAdapter.registerPushApi(application, accsUpdater);
            }
            this.log.mo78622d(" inited ");
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean hasMsg() {
        return this.handler.hasMessages(0) || this.handler.hasMessages(1) || this.handler.hasMessages(2) || this.handler.hasMessages(3);
    }

    public final Task buildTask(final PatchType patchType, final UpdateInfo.UpdateData updateData, String str, final boolean z) {
        final UpdateListener updateListener = listenerMap.get(patchType.getKey());
        return new PriorityTask(patchType, new PatchRunnable(updateListener) { // from class: com.taobao.update.datasource.UpdateDataSource.2
            @Override // java.lang.Runnable
            public void run() {
                UpdateListener updateListener2 = updateListener;
                if (updateListener2 != null) {
                    try {
                        boolean z2 = "instantpatch".equals(patchType.getKey()) ? true : z;
                        UpdateInfo.UpdateData updateData2 = updateData;
                        updateListener2.onUpdate(z2, updateData2.value, updateData2.from);
                    } catch (Throwable th) {
                        th.printStackTrace();
                        UpdateDataSource.this.resetCacheData(updateData, patchType);
                    }
                }
            }
        }, str, z);
    }

    public final synchronized void resetCacheData(UpdateInfo.UpdateData updateData, PatchType patchType) {
        Map<String, UpdateInfo.UpdateData> map;
        try {
            if (!TextUtils.isEmpty(updateData.subFrom) && updateData.subFrom.equals(UpdateConstant.CACHE_SOURCE)) {
                UpdateInfo data = UpdateLocalDataStore.getInstance(sContext).getData();
                if (data != null && (map = data.updateList) != null) {
                    map.remove(patchType.getKey());
                }
                UpdateLocalDataStore.getInstance(sContext).resetData(data);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void getRecentData(boolean z) {
        Map<String, UpdateInfo.UpdateData> map;
        if (UpdateUtils.getProcessName(sContext) != null && UpdateUtils.getProcessName(sContext).contains("com.youku.phone")) {
            queryFromServer(true);
        }
        if (z && !sUpdateAdapter.subscribed) {
            queryFromServer(true);
            return;
        }
        UpdateInfo data = UpdateLocalDataStore.getInstance(sContext).getData();
        if (this.updateStrategy.isLocalDataValid(data)) {
            this.hasUpdate = true;
            String str = null;
            if (data != null && (map = data.updateList) != null) {
                for (UpdateInfo.UpdateData updateData : map.values()) {
                    updateData.subFrom = UpdateConstant.CACHE_SOURCE;
                    str = updateData.from;
                }
            }
            onUpdate(str, UpdateConstant.CACHE_SOURCE, !z, JSON.toJSONString(data), new String[0]);
            return;
        }
        clearCache();
        queryFromServer(z);
    }

    public final void queryFromServer(final boolean z) {
        if (this.updaters.get(UpdateConstant.MTOP_SOURCE) != null) {
            ((MtopUpdater) this.updaters.get(UpdateConstant.MTOP_SOURCE)).setDegradeListener(new MtopUpdater.DegradeListener() { // from class: com.taobao.update.datasource.UpdateDataSource.4
                @Override // com.taobao.update.datasource.mtop.MtopUpdater.DegradeListener
                public void onDegrade() {
                    UpdateDataSource.sUpdateAdapter.registerSlideApi((SlideUpdater) UpdateDataSource.this.updaters.get(UpdateConstant.SLIDE), TextUtils.isEmpty(UpdateDataSource.this.ttid) ? "600000" : UpdateDataSource.this.ttid, !z);
                }
            }).setMtopDataListener(new MtopUpdater.MtopDataListener() { // from class: com.taobao.update.datasource.UpdateDataSource.3
                @Override // com.taobao.update.datasource.mtop.MtopUpdater.MtopDataListener
                public void hasUpdate(String str) {
                }

                @Override // com.taobao.update.datasource.mtop.MtopUpdater.MtopDataListener
                public void noUpdate() {
                    UpdateDataSource.this.log.mo78623e("invoke mtop no update!");
                    if (z) {
                        UpdateDataSource.getInstance().toast("您使用的版本已是最新的了哦!");
                    }
                }
            }).startUpdate(!z, false);
        }
    }

    public void invalidUpdateInfo(String str) {
        UpdateInfo.UpdateData updateData;
        UpdateInfo data = UpdateLocalDataStore.getInstance(sContext).getData();
        if (data == null || (updateData = data.updateList.get(str)) == null) {
            return;
        }
        updateData.valid = false;
        UpdateLocalDataStore.getInstance(sContext).updateData(data);
    }

    public void clearCache() {
        UpdateLocalDataStore.getInstance(sContext).clearCache();
    }

    public void startUpdate(final boolean z, boolean z2) {
        if (inited) {
            if (this.isUpdating) {
                if (z) {
                    return;
                }
                toast("已经有更新正在运行中");
            } else {
                this.isUpdating = true;
                Runnable runnable = new Runnable() { // from class: com.taobao.update.datasource.UpdateDataSource.5
                    @Override // java.lang.Runnable
                    public void run() {
                        UpdateDataSource.this.getRecentData(!z);
                        UpdateDataSource.this.isUpdating = false;
                    }
                };
                if (z2) {
                    runnable.run();
                } else {
                    sUpdateAdapter.executeThread(runnable);
                }
            }
        }
    }

    public final void buildTasks(UpdateInfo updateInfo, boolean z, AddUpdateCallback addUpdateCallback, String str) {
        ArrayList arrayList = new ArrayList();
        if (updateInfo.updateList.containsKey("sopatch")) {
            arrayList.add("sopatch");
            TaskManager.instance().add(buildTask(PatchType.SOPATCH, updateInfo.updateList.get("sopatch"), str, z));
        }
        if (updateInfo.updateList.containsKey("dynamic") && Build.VERSION.SDK_INT < 28) {
            arrayList.add("dynamic");
            TaskManager.instance().add(buildTask(PatchType.DYNAMIC, updateInfo.updateList.get("dynamic"), str, z));
        }
        if (updateInfo.updateList.containsKey("instantpatch")) {
            arrayList.add("instantpatch");
            TaskManager.instance().add(buildTask(PatchType.INSTANTPATCH, updateInfo.updateList.get("instantpatch"), str, z));
        }
        if (updateInfo.updateList.containsKey("main")) {
            arrayList.add("main");
            TaskManager.instance().add(buildTask(PatchType.MAIN, updateInfo.updateList.get("main"), str, z));
        }
        if (updateInfo.updateList.containsKey("dexpatch") && Build.VERSION.SDK_INT < 28) {
            arrayList.add("dexpatch");
            TaskManager.instance().add(buildTask(PatchType.DEXPATCH, updateInfo.updateList.get("dexpatch"), str, z));
        }
        if (updateInfo.updateList.containsKey("bundle")) {
            arrayList.add("bundle");
            TaskManager.instance().add(buildTask(PatchType.BUNDLES, updateInfo.updateList.get("bundle"), str, z));
        }
        if (addUpdateCallback != null) {
            addUpdateCallback.onAdded(arrayList);
        }
        if (arrayList.contains("main") || z || str.equals(UpdateConstant.SCAN) || !listenerMap.containsKey("main")) {
            return;
        }
        listenerMap.get("main").onUpdate(false, null, "");
    }

    public final boolean validUpdateInfo(UpdateInfo updateInfo) {
        Map<String, UpdateInfo.UpdateData> map;
        return (updateInfo == null || (map = updateInfo.updateList) == null || map.size() == 0) ? false : true;
    }

    public void toast(final String str) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.update.datasource.UpdateDataSource.7
            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(UpdateDataSource.sContext, str, 1).show();
            }
        });
    }

    public final UpdateInfo convertData(String str, String str2, String str3) {
        JSONObject object = JSON.parseObject(str3);
        if (!TextUtils.isEmpty(str2) && str2.equals(UpdateConstant.CACHE_SOURCE)) {
            return (UpdateInfo) JSON.parseObject(str3, UpdateInfo.class);
        }
        if (str.equals(UpdateConstant.ACCS_SOURCE) || str.equals(UpdateConstant.SAFE_MODE) || str.equals(UpdateConstant.SCAN)) {
            if (object != null && object.containsKey("data")) {
                JSONObject jSONObject = object.getJSONObject("data");
                boolean zBooleanValue = jSONObject.containsKey("hasUpdate") ? jSONObject.getBoolean("hasUpdate").booleanValue() : false;
                UpdateInfo updateInfoConvert2UpdateInfo = UpdateUtils.convert2UpdateInfo(jSONObject, str);
                if (zBooleanValue && validUpdateInfo(updateInfoConvert2UpdateInfo)) {
                    return updateInfoConvert2UpdateInfo;
                }
            }
        } else if (str.equalsIgnoreCase(UpdateConstant.EMAS_PUBLISH)) {
            UpdateInfo updateInfoConvert2EmasUpdateInfo = UpdateUtils.convert2EmasUpdateInfo(object, str);
            if (validUpdateInfo(updateInfoConvert2EmasUpdateInfo)) {
                return updateInfoConvert2EmasUpdateInfo;
            }
        } else if (object != null && object.containsKey("hasUpdate") && object.getBoolean("hasUpdate").booleanValue()) {
            UpdateInfo updateInfoConvert2UpdateInfo2 = UpdateUtils.convert2UpdateInfo(object, str);
            if (validUpdateInfo(updateInfoConvert2UpdateInfo2)) {
                return updateInfoConvert2UpdateInfo2;
            }
        }
        return null;
    }

    @Override // com.taobao.update.datasource.data.UpdateDataListener
    public synchronized void onUpdate(String str, String str2, boolean z, String str3, String... strArr) {
        UpdateStrategy updateStrategy;
        UpdateStrategy updateStrategy2 = this.updateStrategy;
        try {
            if (updateStrategy2 == null) {
                this.log.mo78623e("no inited");
                return;
            }
            try {
            } catch (Exception e) {
                e.printStackTrace();
                updateStrategy = this.updateStrategy;
            }
            if (updateStrategy2.isUpdating()) {
                this.log.mo78622d("is updating ... discard data from:" + str);
                return;
            }
            this.log.mo78622d(" >>>>>> on " + str + " update info <<<<<<   " + str3);
            if (!TextUtils.isEmpty(str3) && inited) {
                UpdateInfo updateInfoConvertData = convertData(str, str2, str3);
                if (updateInfoConvertData == null) {
                    this.log.mo78623e("updateInfo invalid!");
                    if (!z && listenerMap.containsKey("main")) {
                        listenerMap.get("main").onUpdate(false, null, "");
                    }
                    return;
                }
                this.updateStrategy.startUpdate();
                if (str.equals(UpdateConstant.SLIDE)) {
                    UpdateLocalDataStore.getInstance(sContext).resetMemoryData(updateInfoConvertData);
                } else if ((str.equals(UpdateConstant.ACCS_SOURCE) || str.equals(UpdateConstant.MTOP_SOURCE)) && TextUtils.isEmpty(str2)) {
                    UpdateLocalDataStore.getInstance(sContext).resetData(updateInfoConvertData);
                } else if (str.equals(UpdateConstant.EMAS_PUBLISH) && TextUtils.isEmpty(str2)) {
                    UpdateLocalDataStore.getInstance(sContext).resetData(updateInfoConvertData);
                }
                if (hasMsg()) {
                    this.log.mo78623e("handling msg......");
                    if (!str.equals(UpdateConstant.SCAN)) {
                        return;
                    } else {
                        toast("已经有更新正在运行中");
                    }
                }
                Message messageObtainMessage = this.handler.obtainMessage();
                if (str.equals(UpdateConstant.SCAN)) {
                    messageObtainMessage.what = 2;
                } else if (str.equals(UpdateConstant.ACCS_SOURCE)) {
                    messageObtainMessage.what = 0;
                    sUpdateAdapter.commitSuccess("update_center_accs", "dispatch_message", "");
                    if (strArr != null && strArr.length >= 1) {
                        sUpdateAdapter.commitSuccess("update_center_accs", "dispatch_message", strArr[0]);
                    }
                } else if (str.equals(UpdateConstant.SLIDE)) {
                    messageObtainMessage.what = 3;
                } else if (str.equals(UpdateConstant.SAFE_MODE)) {
                    messageObtainMessage.what = 4;
                } else if (str.equals(UpdateConstant.MTOP_SOURCE)) {
                    sUpdateAdapter.commitSuccess("update_center_mtop", "mtop_dispatch_message", "");
                    messageObtainMessage.what = 1;
                } else if (str.equals("NOTICE")) {
                    messageObtainMessage.what = 5;
                } else if (str.equals(UpdateConstant.EMAS_PUBLISH)) {
                    messageObtainMessage.what = 6;
                }
                messageObtainMessage.obj = updateInfoConvertData;
                Bundle bundle = new Bundle();
                bundle.putBoolean(AtomString.ATOM_EXT_background, z);
                messageObtainMessage.setData(bundle);
                messageObtainMessage.sendToTarget();
                updateStrategy = this.updateStrategy;
                updateStrategy.finishUpdate();
            }
        } finally {
            this.updateStrategy.finishUpdate();
        }
    }
}
