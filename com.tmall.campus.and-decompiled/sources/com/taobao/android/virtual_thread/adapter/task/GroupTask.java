package com.taobao.android.virtual_thread.adapter.task;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class GroupTask implements Task {
    private final List<Task> tasks = new ArrayList();

    @Override // com.taobao.android.virtual_thread.adapter.task.Task
    public void execute() {
        Iterator<Task> it = this.tasks.iterator();
        while (it.hasNext()) {
            it.next().execute();
        }
    }

    public GroupTask addTask(Task task) {
        this.tasks.add(task);
        return this;
    }
}
