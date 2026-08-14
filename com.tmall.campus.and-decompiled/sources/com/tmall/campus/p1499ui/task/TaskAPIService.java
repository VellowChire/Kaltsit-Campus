package com.tmall.campus.p1499ui.task;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TaskAPIService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/ui/task/TaskAPIService;", "", "triggerTask", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/ui/task/TaskTriggerResult;", "taskId", "", "idempotent", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface TaskAPIService {
    @API(value = "mtop.tmall.campus.guide.taskcenter.task.trigger", version = "1.0")
    @Nullable
    APICall<TaskTriggerResult> triggerTask(@Field("taskId") @NotNull String taskId, @Field("idempotent") @NotNull String idempotent);
}
