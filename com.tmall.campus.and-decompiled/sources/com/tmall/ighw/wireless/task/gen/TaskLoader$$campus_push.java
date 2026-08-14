package com.tmall.ighw.wireless.task.gen;

import com.tmall.campus.push.ACCSInitJob;
import com.tmall.campus.push.AgooAssistInitJob;
import com.tmall.campus.push.NotificationInitJob;
import com.tmall.ighw.wireless.task.runtime.ITaskLoader;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class TaskLoader$$campus_push implements ITaskLoader {
    @Override // com.tmall.ighw.wireless.task.runtime.ITaskLoader
    public void loadInto(List<Runnable> list) {
        list.add(new AgooAssistInitJob());
        list.add(new NotificationInitJob());
        list.add(new ACCSInitJob());
    }
}
