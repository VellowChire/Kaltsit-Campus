package com.taobao.slide.core;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.accs.ACCSClient;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.AccsException;
import com.taobao.accs.common.Constants;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.slide.api.SlideConfig;
import com.taobao.slide.api.SlideSubscriber;
import com.taobao.slide.control.ExpParse;
import com.taobao.slide.control.LocalProp;
import com.taobao.slide.model.AppDO;
import com.taobao.slide.model.PeaDO;
import com.taobao.slide.model.PodDO;
import com.taobao.slide.model.ResultDO;
import com.taobao.slide.model.SubKey;
import com.taobao.slide.model.TraceDO;
import com.taobao.slide.stat.BizStat;
import com.taobao.slide.stat.InnerStat;
import com.taobao.slide.stat.Monitor;
import com.taobao.slide.stat.MonitorProxy;
import com.taobao.slide.task.DispatchTask;
import com.taobao.slide.task.PushTask;
import com.taobao.slide.util.CommonUtil;
import com.taobao.slide.util.SLog;
import com.taobao.slide.util.TaskExecutor;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public class SlideLoadEngine {
    public SlideConfig config;
    public Context ctx;
    public AppDO curAppDO;
    public DiskCache<AppDO> diskCache;
    public Map<SubKey, SlideSubscriber> subscribers = new ConcurrentHashMap();

    public SlideLoadEngine(Context context, SlideConfig slideConfig) {
        this.ctx = context;
        this.config = slideConfig;
        this.diskCache = new DiskCache<>(new File(this.ctx.getFilesDir(), String.format("Slide_%s", slideConfig.getEnv().name())));
    }

    public void init() {
        try {
            AppDO appDO = (AppDO) this.diskCache.get("ALIBABA.SLIDE");
            this.curAppDO = appDO;
            if (appDO != null) {
                SLog.m78585i(DXMonitorConstant.DX_MONITOR_ENGINE, "init", "curAppDO", appDO);
                this.curAppDO.buildPodMap();
                MonitorProxy.setBizStatMonitor(new BizStat());
                match(this.curAppDO.pods, this.subscribers, false);
                processWaitingPush();
                return;
            }
            SLog.m78588w(DXMonitorConstant.DX_MONITOR_ENGINE, "init no local index file", new Object[0]);
        } catch (Throwable th) {
            if (this.curAppDO == null) {
                Monitor.commitCount("slide_cache", "get");
            }
            SLog.m78583e(DXMonitorConstant.DX_MONITOR_ENGINE, "init", th, new Object[0]);
        }
    }

    public Context getContext() {
        return this.ctx;
    }

    public SlideConfig getConfig() {
        return this.config;
    }

    public String getCurVersion() {
        AppDO appDO = this.curAppDO;
        return appDO == null ? "0" : appDO.version;
    }

    public String getCurDigest() {
        AppDO appDO = this.curAppDO;
        return appDO == null ? "" : appDO.dig;
    }

    public AppDO getCurAppDO() {
        return this.curAppDO;
    }

    public void process(AppDO appDO, boolean z) {
        boolean z2;
        SLog.m78585i(DXMonitorConstant.DX_MONITOR_ENGINE, "process", "newAppDO", appDO, "fromGateway", Boolean.valueOf(z));
        try {
            appDO.buildPodMap();
            ArrayList arrayList = new ArrayList();
            AppDO appDO2 = this.curAppDO;
            if (appDO2 == null || appDO2.pods == null) {
                SLog.m78585i(DXMonitorConstant.DX_MONITOR_ENGINE, "process not exist before", new Object[0]);
                this.curAppDO = appDO;
                arrayList.addAll(appDO.pods);
                z2 = true;
            } else {
                Iterator<PodDO> it = appDO.pods.iterator();
                while (it.hasNext()) {
                    updatePod(arrayList, it.next());
                }
                AppDO appDO3 = this.curAppDO;
                appDO3.version = appDO.version;
                appDO3.dig = appDO.dig;
                z2 = false;
            }
            match((List<PodDO>) arrayList, this.subscribers, true);
            if (!this.diskCache.save("ALIBABA.SLIDE", this.curAppDO)) {
                SLog.m78588w(DXMonitorConstant.DX_MONITOR_ENGINE, "process save local fail", new Object[0]);
                Monitor.commitCount("slide_cache", "save");
            }
            if (z2) {
                processWaitingPush();
            }
        } catch (Throwable th) {
            SLog.m78583e(DXMonitorConstant.DX_MONITOR_ENGINE, "process", th, new Object[0]);
        }
    }

    public void process(PodDO podDO) {
        SLog.m78585i(DXMonitorConstant.DX_MONITOR_ENGINE, "process", "pushPod", podDO);
        if (this.curAppDO == null) {
            SLog.m78584e(DXMonitorConstant.DX_MONITOR_ENGINE, "process receive push befeore init", "pushPod", podDO);
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        updatePod(arrayList, podDO);
        match((List<PodDO>) arrayList, this.subscribers, false);
        if (this.diskCache.save("ALIBABA.SLIDE", this.curAppDO)) {
            return;
        }
        SLog.m78588w(DXMonitorConstant.DX_MONITOR_ENGINE, "process save local fail", new Object[0]);
        Monitor.commitCount("slide_cache", "save");
    }

    public void processWaitingPush() throws AccsException {
        Set<PodDO> set = PushTask.waitingPods;
        if (set != null && set.size() > 0) {
            SLog.m78585i(DXMonitorConstant.DX_MONITOR_ENGINE, "processWaitingPush", "pushPods", set.toString());
            Iterator<PodDO> it = set.iterator();
            while (it.hasNext()) {
                process(it.next());
            }
            set.clear();
        }
        Set<String> set2 = PushTask.waitingTracePod;
        if (set2 == null || set2.size() <= 0) {
            return;
        }
        SLog.m78585i(DXMonitorConstant.DX_MONITOR_ENGINE, "processWaitingPush", "push trace", set2.toString());
        processTrace(new ArrayList(set2));
        set2.clear();
    }

    public final void updatePod(List<PodDO> list, PodDO podDO) {
        PodDO podDO2 = this.curAppDO.getPodMap().get(podDO.name);
        if (podDO2 == null) {
            this.curAppDO.pods.add(podDO);
            list.add(podDO);
            SLog.m78585i(DXMonitorConstant.DX_MONITOR_ENGINE, "process add", "name", podDO.name, "version", podDO.ver);
        } else if (CommonUtil.isLargerString(podDO.ver, podDO2.ver)) {
            Set<String> set = podDO2.notified;
            if (set != null && set.size() > 0) {
                podDO.notified = new HashSet(podDO2.notified);
            }
            this.curAppDO.pods.remove(podDO2);
            this.curAppDO.pods.add(podDO);
            list.add(podDO);
            SLog.m78585i(DXMonitorConstant.DX_MONITOR_ENGINE, "process update", "name", podDO.name, "version", podDO.ver, "oldversion", podDO2.ver);
        }
        this.curAppDO.buildPodMap();
    }

    public final String formatMsg(String str, String str2) {
        return String.format("%s[%s]", str, str2);
    }

    public final void match(List<PodDO> list, Map<SubKey, SlideSubscriber> map, boolean z) {
        if (list == null || list.isEmpty()) {
            SLog.m78588w(DXMonitorConstant.DX_MONITOR_ENGINE, "match not any update pods", new Object[0]);
            return;
        }
        SLog.m78585i(DXMonitorConstant.DX_MONITOR_ENGINE, "match start", "check", Boolean.valueOf(z));
        Iterator<PodDO> it = list.iterator();
        while (it.hasNext()) {
            match(it.next(), map, z);
        }
        Iterator<Map.Entry<SubKey, SlideSubscriber>> it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            SlideSubscriber value = it2.next().getValue();
            if (value.getResults() != null && value.getResults().size() != 0) {
                HashMap map2 = new HashMap(value.getResults());
                value.clearResults();
                DispatchTask dispatchTask = new DispatchTask(value, map2);
                Handler handler = value.getHandler();
                if (handler != null) {
                    handler.post(dispatchTask);
                } else {
                    TaskExecutor.dispatch(dispatchTask);
                }
            }
        }
        SLog.m78585i(DXMonitorConstant.DX_MONITOR_ENGINE, "match end", new Object[0]);
    }

    public final boolean match(PodDO podDO, Map<SubKey, SlideSubscriber> map, boolean z) {
        ExpParse expParseCompile;
        ExpParse expParse;
        String str;
        Iterator<Map.Entry<SubKey, SlideSubscriber>> it;
        boolean z2;
        int i;
        boolean z3;
        Iterator<PeaDO> it2;
        ExpParse expParseCompile2;
        SLog.m78586v(DXMonitorConstant.DX_MONITOR_ENGINE, "match start", "pod", podDO);
        boolean z4 = false;
        if (!podDO.isValid()) {
            SLog.m78588w(DXMonitorConstant.DX_MONITOR_ENGINE, formatMsg("pod invalid", podDO.name), "pod", podDO);
            return false;
        }
        boolean zIsEmpty = TextUtils.isEmpty(podDO.control);
        String str2 = Constants.KEY_CONTROL;
        if (zIsEmpty) {
            expParseCompile = null;
        } else {
            expParseCompile = ExpParse.compile(podDO.control);
            if (expParseCompile.match()) {
                SLog.m78588w(DXMonitorConstant.DX_MONITOR_ENGINE, formatMsg("pod fail", podDO.name), Constants.KEY_CONTROL, podDO.control);
                return false;
            }
        }
        Iterator<Map.Entry<SubKey, SlideSubscriber>> it3 = map.entrySet().iterator();
        boolean z5 = false;
        int i2 = 0;
        while (it3.hasNext()) {
            Map.Entry<SubKey, SlideSubscriber> next = it3.next();
            String[] strArr = next.getKey().podNames;
            SlideSubscriber value = next.getValue();
            SlideSubscriber.Type type = value.getType();
            if (!matchSubscribe(podDO.name, strArr, type)) {
                SLog.m78586v(DXMonitorConstant.DX_MONITOR_ENGINE, "match end", "pod", podDO);
            } else {
                Iterator<PeaDO> it4 = podDO.peas.iterator();
                while (it4.hasNext()) {
                    PeaDO next2 = it4.next();
                    it = it3;
                    SLog.m78586v(DXMonitorConstant.DX_MONITOR_ENGINE, formatMsg("pea start", podDO.name), "pea", next2);
                    int i3 = i2 + 1;
                    if (!next2.isValid()) {
                        i = i3;
                        it2 = it4;
                        z3 = z5;
                        InnerStat.commitError(getCurVersion(), podDO.name, podDO.ver, 1041, next2.etag);
                        SLog.m78584e(DXMonitorConstant.DX_MONITOR_ENGINE, formatMsg("pea invalid", next2.etag), "pea", next2);
                    } else {
                        i = i3;
                        z3 = z5;
                        it2 = it4;
                        if (z && podDO.isNotified(next2.etag)) {
                            SLog.m78585i(DXMonitorConstant.DX_MONITOR_ENGINE, formatMsg("pea already notified", next2.etag), "pea", next2);
                        } else {
                            if (TextUtils.isEmpty(next2.control)) {
                                expParseCompile2 = null;
                            } else {
                                expParseCompile2 = ExpParse.compile(next2.control);
                                if (expParseCompile2.match()) {
                                    SLog.m78588w(DXMonitorConstant.DX_MONITOR_ENGINE, formatMsg("pea fail", podDO.name), str2, next2.control);
                                }
                            }
                            if (!TextUtils.isEmpty(next2.condition)) {
                                expParseCompile2 = ExpParse.compile(next2.condition);
                                if (!expParseCompile2.match()) {
                                    SLog.m78588w(DXMonitorConstant.DX_MONITOR_ENGINE, formatMsg("pea fail", podDO.name), "condition", next2.condition);
                                }
                            }
                            SLog.m78586v(DXMonitorConstant.DX_MONITOR_ENGINE, formatMsg("pea success", podDO.name), new Object[0]);
                            str = str2;
                            expParse = expParseCompile;
                            ExpParse expParse2 = expParseCompile2;
                            ResultDO resultDO = new ResultDO(podDO.name, podDO.ver, podDO.extra, next2.extra, next2.resources, next2.etag);
                            resultDO.statData.appSnapshotVersion = getCurVersion();
                            resultDO.statData.stat = podDO.stat;
                            SLog.m78585i(DXMonitorConstant.DX_MONITOR_ENGINE, formatMsg("pea match", podDO.name), "subscriber", String.format("%s->%s", Arrays.toString(strArr), type));
                            value.addResult(podDO.name, resultDO);
                            podDO.latestPeaIndex = i2;
                            if (podDO.isNotified(next2.etag)) {
                                z2 = false;
                            } else {
                                SLog.m78585i(DXMonitorConstant.DX_MONITOR_ENGINE, "pea notify", "pod", podDO.name);
                                if (podDO.stat != 0) {
                                    z2 = false;
                                    InnerStat.commitMatch(getCurVersion(), podDO.name, podDO.ver, 0, next2.etag);
                                } else {
                                    z2 = false;
                                    SLog.m78584e(DXMonitorConstant.DX_MONITOR_ENGINE, "match stat closed!!", new Object[0]);
                                }
                                podDO.addNotify(next2.etag);
                            }
                            if (expParse2 != null && expParse2.errorExp) {
                                InnerStat.commitError(getCurVersion(), podDO.name, podDO.ver, 1042, next2.etag);
                            }
                            z5 = true;
                            i2 = i;
                            z4 = z2;
                            it3 = it;
                            str2 = str;
                            expParseCompile = expParse;
                        }
                    }
                    it3 = it;
                    i2 = i;
                    it4 = it2;
                    z5 = z3;
                    z4 = false;
                }
                expParse = expParseCompile;
                str = str2;
                it = it3;
                z2 = z4;
                z4 = z2;
                it3 = it;
                str2 = str;
                expParseCompile = expParse;
            }
        }
        ExpParse expParse3 = expParseCompile;
        boolean z6 = z5;
        if (expParse3 != null && expParse3.errorExp) {
            InnerStat.commitError(getCurVersion(), podDO.name, podDO.ver, 1042, "pea");
        }
        SLog.m78586v(DXMonitorConstant.DX_MONITOR_ENGINE, "match end", "pod", podDO);
        return z6;
    }

    public void subscribe(SubKey subKey, SlideSubscriber slideSubscriber) {
        if (subKey == null || this.subscribers.containsKey(subKey)) {
            SLog.m78588w(DXMonitorConstant.DX_MONITOR_ENGINE, "subscribe already exist", new Object[0]);
            return;
        }
        SLog.m78582d(DXMonitorConstant.DX_MONITOR_ENGINE, "subscribe", "subKey", subKey.toString(), "subscriber", slideSubscriber.getType());
        this.subscribers.put(subKey, slideSubscriber);
        ArrayList arrayList = new ArrayList(subKey.podNames.length);
        AppDO appDO = this.curAppDO;
        if (appDO != null && appDO.getPodMap() != null) {
            for (String str : subKey.podNames) {
                PodDO podDO = this.curAppDO.getPodMap().get(str);
                if (podDO != null) {
                    arrayList.add(podDO);
                }
            }
        }
        if (arrayList.size() == 0) {
            return;
        }
        HashMap map = new HashMap(1);
        map.put(subKey, slideSubscriber);
        match((List<PodDO>) arrayList, (Map<SubKey, SlideSubscriber>) map, false);
    }

    public void processTrace(List<String> list) throws AccsException {
        TraceDO traceDO = new TraceDO();
        TraceDO.Device device = new TraceDO.Device();
        device.app_key = getConfig().getAppKey();
        device.app_ver = ExpParse.getProperty("app_ver");
        device.did_hash = ExpParse.getProperty("did_hash");
        device.m_brand = ExpParse.getProperty("m_brand");
        device.m_model = ExpParse.getProperty("m_model");
        device.m_vendor = ExpParse.getProperty("m_vendor");
        device.os_ver = ExpParse.getProperty("os_ver");
        traceDO.device = device;
        AppDO curAppDO = getCurAppDO();
        if (curAppDO.isValid()) {
            traceDO.ver = curAppDO.version;
            traceDO.pods = new ArrayList();
            for (String str : list) {
                PodDO podDO = curAppDO.getPodMap().get(str);
                TraceDO.PodData podData = new TraceDO.PodData();
                if (podDO == null) {
                    SLog.m78584e(DXMonitorConstant.DX_MONITOR_ENGINE, "PushTask trace pod not exist", "name", str);
                } else {
                    String str2 = podDO.name;
                    podData.name = str2;
                    podData.byPush = podDO.pushType;
                    podData.ver = podDO.ver;
                    podData.selectedPea = podDO.latestPeaIndex;
                    podData.subs = getSubCount(str2);
                    traceDO.pods.add(podData);
                }
            }
        } else {
            SLog.m78584e(DXMonitorConstant.DX_MONITOR_ENGINE, "PushTask trace appdo invalid", new Object[0]);
        }
        JSONObject jSONObject = (JSONObject) ((JSONObject) JSON.toJSON(traceDO)).get("device");
        for (LocalProp localProp : ExpParse.getCustomProps()) {
            jSONObject.put(localProp.getKey(), (Object) localProp.getValue());
            SLog.m78585i(DXMonitorConstant.DX_MONITOR_ENGINE, "PushTask trace add custom prop", "key", localProp.getKey(), "value", localProp.getValue());
        }
        String jSONString = JSON.toJSONString(traceDO);
        SLog.m78585i(DXMonitorConstant.DX_MONITOR_ENGINE, "PushTask trace", "data", jSONString);
        ACCSClient.getAccsClient().sendData(new ACCSManager.AccsRequest(null, "slider", jSONString.getBytes(), null));
    }

    public final int getSubCount(String str) {
        int i = 0;
        for (Map.Entry<SubKey, SlideSubscriber> entry : this.subscribers.entrySet()) {
            if (matchSubscribe(str, entry.getKey().podNames, entry.getValue().getType())) {
                i++;
            }
        }
        return i;
    }

    public final boolean matchSubscribe(String str, String[] strArr, SlideSubscriber.Type type) {
        if (strArr == null) {
            return false;
        }
        for (String str2 : strArr) {
            if (type == SlideSubscriber.Type.EXACT) {
                if (str.equals(str2)) {
                    return true;
                }
            } else if (type == SlideSubscriber.Type.PREFIX) {
                if (str.startsWith(str2)) {
                    return true;
                }
            } else {
                if (Pattern.matches(str2, str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
