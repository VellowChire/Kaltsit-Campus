package com.tmall.ighw.wireless.task.runtime;

import android.text.TextUtils;
import com.alibaba.android.common.ServiceProxyFactory;
import com.alibaba.android.initscheduler.IInitJob;
import com.alibaba.android.initscheduler.IProcessSelector;
import com.alibaba.android.initscheduler.InitFlow;
import com.alibaba.android.initscheduler.InitScheduler;
import com.tmall.ighw.wireless.task.annotations.Task;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public class TaskExecutor {
    private static final String ACTION = "Bundle_Task_Executor";
    private static volatile TaskExecutor instance;

    public static void start() {
        if (instance == null) {
            synchronized (TaskExecutor.class) {
                try {
                    if (instance == null) {
                        instance = new TaskExecutor();
                        instance.execute();
                    }
                } finally {
                }
            }
        }
    }

    private TaskExecutor() {
    }

    private void execute() {
        ArrayList arrayList = new ArrayList();
        TaskLoader.init(ServiceProxyFactory.getProxy().getApplicationContext()).loadInto(arrayList);
        if (arrayList.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        InitFlow initFlow = new InitFlow(ACTION);
        initFlow.setTimeout(20000);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            addTask(initFlow, (Runnable) it.next());
        }
        map.put(ACTION, initFlow);
        InitScheduler.registerInitFlow(map);
        InitScheduler.execute(ACTION);
    }

    private void addTask(InitFlow initFlow, final Runnable runnable) {
        final Task task = (Task) runnable.getClass().getAnnotation(Task.class);
        if (task == null) {
            return;
        }
        initFlow.addInitJob(task.priority(), task.name(), new IInitJob() { // from class: com.tmall.ighw.wireless.task.runtime.TaskExecutor.1
            @Override // com.alibaba.android.initscheduler.IInitJob
            public void execute(String str) {
                runnable.run();
            }
        }, new IProcessSelector() { // from class: com.tmall.ighw.wireless.task.runtime.TaskExecutor.2
            @Override // com.alibaba.android.initscheduler.IProcessSelector
            public boolean isSelectedProcess(String str) {
                return TextUtils.isEmpty(task.procNamePattern()) || Pattern.matches(task.procNamePattern(), str);
            }
        }, task.keyJob(), task.delay());
    }
}
