package com.taobao.downloader.adpater;

import com.taobao.downloader.request.task.SingleTask;
import com.taobao.downloader.request.task.TaskParam;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface TaskManager {
    void addTask(List<SingleTask> list, TaskParam taskParam);
}
