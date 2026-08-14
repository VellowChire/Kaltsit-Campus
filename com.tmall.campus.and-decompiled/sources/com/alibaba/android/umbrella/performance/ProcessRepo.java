package com.alibaba.android.umbrella.performance;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ProcessRepo {
    public static ProcessRepo instance;
    public HashMap<String, ProcessEntity> entities;

    public static ProcessRepo getInstance() {
        if (instance == null) {
            instance = new ProcessRepo(5);
        }
        return instance;
    }

    public ProcessRepo(int i) {
        this.entities = new HashMap<>(i);
    }

    public void add(ProcessEntity processEntity) {
        if (processEntity == null || TextUtils.isEmpty(processEntity.bizName)) {
            return;
        }
        if (this.entities.containsKey(processEntity.bizName)) {
            this.entities.remove(processEntity);
        }
        this.entities.put(processEntity.bizName, processEntity);
    }

    public void remove(ProcessEntity processEntity) {
        if (processEntity == null || TextUtils.isEmpty(processEntity.bizName) || !this.entities.containsKey(processEntity.bizName)) {
            return;
        }
        this.entities.remove(processEntity.bizName);
    }

    public ProcessEntity getProcessEntity(String str) {
        HashMap<String, ProcessEntity> map;
        if (TextUtils.isEmpty(str) || (map = this.entities) == null || !map.containsKey(str)) {
            return null;
        }
        return this.entities.get(str);
    }

    public Map<String, ProcessEntity> getProcessMap() {
        return this.entities;
    }

    public boolean isContains(String str) {
        HashMap<String, ProcessEntity> map;
        return (TextUtils.isEmpty(str) || (map = this.entities) == null || !map.containsKey(str)) ? false : true;
    }
}
