package com.taobao.update.datasource.mtop;

import android.app.Application;
import com.alibaba.emas.publish.EmasPublishRequest;
import com.alibaba.emas.publish.EmasPublishService;
import com.alibaba.emas.publish.channel.mtop.PublishMtopResponse;
import com.alibaba.emas.publish.channel.mtop.PublishMtopUpdateInfo;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.update.adapter.UpdateAdapter;
import com.taobao.update.datasource.IUpdater;
import com.taobao.update.datasource.UpdateConstant;
import com.taobao.update.datasource.UpdateDataSource;
import com.taobao.update.datasource.data.UpdateDataListener;
import com.taobao.update.datasource.logger.Log;
import com.taobao.update.datasource.logger.LoggerWrapper;
import com.taobao.update.datasource.mtop.UpdateBusiness;
import com.taobao.update.utils.CpuArchUtils;
import com.taobao.update.utils.UpdateUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class MtopUpdater implements IUpdater {
    public DegradeListener mDegradeListener;
    public MtopDataListener mMtopDataListener;
    public UpdateBusiness updateBusiness;
    public List<UpdateDataListener> mListeners = new ArrayList();
    public Log log = LoggerWrapper.getLog(MtopUpdater.class, (Log) null);

    public interface DegradeListener {
        void onDegrade();
    }

    public interface MtopDataListener {
        void hasUpdate(String str);

        void noUpdate();
    }

    public MtopUpdater(Application application, String str, String str2, boolean z) {
        this.updateBusiness = UpdateBusiness.Builder.newBuilder(application).setTtid(str).setGroup(str2).setOutApk(z).setFrom(from()).build();
    }

    public MtopUpdater setDegradeListener(DegradeListener degradeListener) {
        this.mDegradeListener = degradeListener;
        return this;
    }

    public MtopUpdater setMtopDataListener(MtopDataListener mtopDataListener) {
        this.mMtopDataListener = mtopDataListener;
        return this;
    }

    public void startUpdate(boolean z, boolean z2) {
        UpdateAdapter updateAdapter = UpdateDataSource.sUpdateAdapter;
        if (updateAdapter != null && updateAdapter.hasEmasPublish() && UpdateDataSource.sUpdateAdapter.openEmasPublish() && !z) {
            this.log.mo78623e("UpdateSDK use emas publish update");
            try {
                startEmasUpdate(z, z2);
                return;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.log.mo78623e("UpdateSDK use old mtop update");
        JSONObject jSONObjectQueryUpdateInfo = this.updateBusiness.queryUpdateInfo();
        if (jSONObjectQueryUpdateInfo != null && jSONObjectQueryUpdateInfo.containsKey("hasUpdate") && jSONObjectQueryUpdateInfo.getBooleanValue("hasUpdate")) {
            this.log.mo78623e("dispatch mtop response:" + jSONObjectQueryUpdateInfo.toJSONString());
            MtopDataListener mtopDataListener = this.mMtopDataListener;
            if (mtopDataListener != null) {
                mtopDataListener.hasUpdate(jSONObjectQueryUpdateInfo.toJSONString());
            }
            dispatchUpdate(from(), z, jSONObjectQueryUpdateInfo.toJSONString(), new String[0]);
            return;
        }
        if (jSONObjectQueryUpdateInfo != null && jSONObjectQueryUpdateInfo.containsKey("degrade")) {
            DegradeListener degradeListener = this.mDegradeListener;
            if (degradeListener != null) {
                degradeListener.onDegrade();
                return;
            }
            return;
        }
        MtopDataListener mtopDataListener2 = this.mMtopDataListener;
        if (mtopDataListener2 != null) {
            mtopDataListener2.noUpdate();
        }
    }

    public final void startEmasUpdate(boolean z, boolean z2) throws Exception {
        EmasPublishRequest emasPublishRequest = new EmasPublishRequest();
        emasPublishRequest.bizName = "main";
        emasPublishRequest.currentVersion = UpdateUtils.getVersionName();
        HashMap map = new HashMap();
        map.put("cpuArch", String.valueOf(CpuArchUtils.getCpuArch()));
        if (z2) {
            map.put("noticeType", "NOTICE");
        }
        emasPublishRequest.args = map;
        PublishMtopResponse publishMtopResponseSendActiveMtop = EmasPublishService.getInstance().sendActiveMtop(emasPublishRequest);
        if (publishMtopResponseSendActiveMtop != null && publishMtopResponseSendActiveMtop.hasUpdate && publishMtopResponseSendActiveMtop.updateInfo != null) {
            for (PublishMtopUpdateInfo publishMtopUpdateInfo : publishMtopResponseSendActiveMtop.updateInfo) {
                this.log.mo78623e("dispatch mtop response:" + JSON.toJSONString(publishMtopUpdateInfo));
                MtopDataListener mtopDataListener = this.mMtopDataListener;
                if (mtopDataListener != null) {
                    mtopDataListener.hasUpdate(JSON.toJSONString(publishMtopUpdateInfo));
                }
                dispatchUpdate(UpdateConstant.EMAS_PUBLISH, z, JSON.toJSONString(publishMtopUpdateInfo), new String[0]);
            }
            return;
        }
        MtopDataListener mtopDataListener2 = this.mMtopDataListener;
        if (mtopDataListener2 != null) {
            mtopDataListener2.noUpdate();
        }
    }

    public void registerDataListener(UpdateDataListener updateDataListener) {
        synchronized (this.mListeners) {
            this.mListeners.add(updateDataListener);
        }
    }

    public String from() {
        return UpdateConstant.MTOP_SOURCE;
    }

    public void dispatchUpdate(String str, boolean z, String str2, String... strArr) {
        Iterator it = new ArrayList(this.mListeners).iterator();
        while (it.hasNext()) {
            ((UpdateDataListener) it.next()).onUpdate(str, null, z, str2, strArr);
        }
    }
}
