package com.alibaba.android.umbrella.performance;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ProcessRecord {
    public static void register(ProcessEvent processEvent) {
        checkAndCommit();
        ProcessRepo.getInstance().add(new ProcessEntity(processEvent.bizName, processEvent.uptimeMillis));
    }

    public static void recordProcess(ProcessEvent processEvent) {
        ProcessEntity processEntity;
        if (checkConditionEmpty(processEvent) || (processEntity = ProcessRepo.getInstance().getProcessEntity(processEvent.bizName)) == null) {
            return;
        }
        Map<String, String> map = processEvent.args;
        if (map != null && map.size() > 0) {
            processEntity.addArgs(processEvent.args);
        }
        if (UmbrellaProcess.PAGELOAD.equals(processEvent.process)) {
            processEntity.addPageLoad(processEvent.costTime);
        } else {
            processEntity.addProcess(processEvent.process.getName(), processEvent.costTime);
        }
    }

    public static void recordSubProcess(ProcessEvent processEvent) {
        ProcessEntity processEntity;
        if (checkConditionEmpty(processEvent) || TextUtils.isEmpty(processEvent.eventPoint) || (processEntity = ProcessRepo.getInstance().getProcessEntity(processEvent.bizName)) == null) {
            return;
        }
        Map<String, String> map = processEvent.args;
        if (map != null && map.size() > 0) {
            processEntity.addArgs(processEvent.args);
        }
        UmbrellaProcess umbrellaProcess = processEvent.process;
        if (umbrellaProcess == UmbrellaProcess.INIT) {
            processEntity.addInit(processEvent.eventPoint, processEvent.costTime);
            return;
        }
        if (umbrellaProcess == UmbrellaProcess.LIFECYCLE) {
            processEntity.addLifeCycle(processEvent.eventPoint, processEvent.costTime);
            return;
        }
        if (umbrellaProcess == UmbrellaProcess.NETWORK) {
            processEntity.addNetwork(processEvent.eventPoint, processEvent.costTime);
            return;
        }
        if (umbrellaProcess == UmbrellaProcess.DATAPARSE) {
            processEntity.addDataParse(processEvent.eventPoint, processEvent.costTime);
        } else if (umbrellaProcess == UmbrellaProcess.SUB_CREATE_VIEW) {
            processEntity.addCreateView(processEvent.eventPoint, processEvent.costTime);
        } else if (umbrellaProcess == UmbrellaProcess.SUB_BIND_VIEW) {
            processEntity.addBindView(processEvent.eventPoint, processEvent.costTime);
        }
    }

    public static void recordOtherProcess(ProcessEvent processEvent) {
        ProcessEntity processEntity;
        if (checkParamsEmpty(processEvent) || TextUtils.isEmpty(processEvent.eventPoint) || (processEntity = ProcessRepo.getInstance().getProcessEntity(processEvent.bizName)) == null) {
            return;
        }
        processEntity.addOtherProcess(processEvent.eventPoint, processEvent.costTime);
    }

    public static void recordArgs(ProcessEvent processEvent) {
        ProcessEntity processEntity;
        Map<String, String> map;
        if (checkParamsEmpty(processEvent) || (processEntity = ProcessRepo.getInstance().getProcessEntity(processEvent.bizName)) == null || (map = processEvent.args) == null || map.size() <= 0) {
            return;
        }
        processEntity.addArgs(processEvent.args);
    }

    public static void setChildBizName(ProcessEvent processEvent) {
        ProcessEntity processEntity;
        if (checkParamsEmpty(processEvent) || (processEntity = ProcessRepo.getInstance().getProcessEntity(processEvent.bizName)) == null) {
            return;
        }
        processEntity.setChildBizName(processEvent.childBizName);
    }

    public static void addAbInfo(ProcessEvent processEvent) {
        ProcessEntity processEntity;
        if (checkParamsEmpty(processEvent) || (processEntity = ProcessRepo.getInstance().getProcessEntity(processEvent.bizName)) == null) {
            return;
        }
        processEntity.addAbTest(processEvent.f4368ab, processEvent.abBucket);
    }

    public static void commitPerformance(ProcessEvent processEvent) {
        ProcessEntity processEntity = ProcessRepo.getInstance().getProcessEntity(processEvent.bizName);
        if (processEntity == null) {
            return;
        }
        ProcessRepo.getInstance().remove(processEntity);
        if (processEntity.pageLoad > 0) {
            doCommitPerformance(processEntity);
        }
    }

    public static void doCommitPerformance(ProcessEntity processEntity) {
        PerformanceEngine.commitPerformancePage(processEntity);
    }

    public static void checkAndCommit() {
        Map<String, ProcessEntity> processMap = ProcessRepo.getInstance().getProcessMap();
        if (processMap != null || processMap.size() <= 0) {
            for (String str : processMap.keySet()) {
                ProcessEntity processEntity = processMap.get(str);
                if (processEntity == null) {
                    processMap.remove(str);
                } else {
                    processMap.remove(str);
                    doCommitPerformance(processEntity);
                }
            }
        }
    }

    public static boolean checkConditionEmpty(ProcessEvent processEvent) {
        UmbrellaProcess umbrellaProcess;
        return processEvent == null || TextUtils.isEmpty(processEvent.bizName) || (umbrellaProcess = processEvent.process) == null || TextUtils.isEmpty(umbrellaProcess.getName()) || !ProcessRepo.getInstance().isContains(processEvent.bizName);
    }

    public static boolean checkParamsEmpty(ProcessEvent processEvent) {
        return processEvent == null || TextUtils.isEmpty(processEvent.bizName) || !ProcessRepo.getInstance().isContains(processEvent.bizName);
    }
}
