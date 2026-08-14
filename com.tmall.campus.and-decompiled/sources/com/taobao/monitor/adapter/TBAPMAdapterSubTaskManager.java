package com.taobao.monitor.adapter;

import com.taobao.android.abilitykit.utils.AKConst;
import com.taobao.android.dinamicx.DXRenderPipeline;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.procedure.IProcedure;
import com.taobao.monitor.procedure.ProcedureConfig;
import com.taobao.monitor.procedure.ProcedureFactoryProxy;
import com.taobao.monitor.procedure.ProcedureManagerProxy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class TBAPMAdapterSubTaskManager {
    public static Map<String, SubTask> mPendingTasks = new HashMap();
    public static Map<String, IProcedure> sProcedureHashMap = new HashMap();
    public static boolean isPendingState = true;

    public static class SubTask {
        public long cpuEndTime;
        public long cpuStartTime;
        public long endTime;
        public boolean isMainThread;
        public long startTime;
        public String threadName;
    }

    public static void transferPendingTasks() {
        async(new Runnable() { // from class: com.taobao.monitor.adapter.TBAPMAdapterSubTaskManager.3
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = TBAPMAdapterSubTaskManager.mPendingTasks.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    String str = (String) entry.getKey();
                    SubTask subTask = (SubTask) entry.getValue();
                    if (subTask.endTime != 0) {
                        ProcedureConfig procedureConfigBuild = new ProcedureConfig.Builder().setIndependent(false).setUpload(false).setParentNeedStats(false).setParent(ProcedureManagerProxy.PROXY.getLauncherProcedure()).build();
                        IProcedure iProcedureCreateProcedure = ProcedureFactoryProxy.PROXY.createProcedure("/" + str, procedureConfigBuild);
                        iProcedureCreateProcedure.begin();
                        iProcedureCreateProcedure.stage("taskStart", subTask.startTime);
                        iProcedureCreateProcedure.stage("cpuStartTime", subTask.cpuStartTime);
                        iProcedureCreateProcedure.addProperty(AKConst.KEY_IS_MAIN, Boolean.valueOf(subTask.isMainThread));
                        iProcedureCreateProcedure.addProperty(DXRenderPipeline.THREAD_NAME, subTask.threadName);
                        iProcedureCreateProcedure.stage("taskEnd", subTask.endTime);
                        iProcedureCreateProcedure.stage("cpuEndTime", subTask.cpuEndTime);
                        iProcedureCreateProcedure.end();
                        it.remove();
                    }
                }
                boolean unused = TBAPMAdapterSubTaskManager.isPendingState = false;
            }
        });
    }

    public static void async(Runnable runnable) {
        Global.instance().handler().post(runnable);
    }
}
