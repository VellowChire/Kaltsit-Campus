package com.alibaba.android.umbrella.performance;

import android.os.SystemClock;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ProcessEvent {

    /* JADX INFO: renamed from: ab */
    public String f4368ab;
    public String abBucket;
    public Map<String, String> args;
    public String bizName;
    public String childBizName;
    public long costTime;
    public String eventPoint;
    public int eventType;
    public UmbrellaProcess process;
    public long uptimeMillis;

    public ProcessEvent(ProcessEventBuilder processEventBuilder) {
        this.eventType = processEventBuilder.eventType;
        this.bizName = processEventBuilder.bizName;
        this.childBizName = processEventBuilder.childBizName;
        this.f4368ab = processEventBuilder.f4369ab;
        this.abBucket = processEventBuilder.abBucket;
        this.uptimeMillis = processEventBuilder.uptimeMillis;
        this.process = processEventBuilder.process;
        this.eventPoint = processEventBuilder.point;
        this.args = processEventBuilder.args;
        this.costTime = processEventBuilder.costTime;
    }

    public static class ProcessEventBuilder {

        /* JADX INFO: renamed from: ab */
        public String f4369ab;
        public String abBucket;
        public Map<String, String> args;
        public String bizName;
        public String childBizName;
        public long costTime;
        public int eventType;
        public String point;
        public UmbrellaProcess process;
        public long uptimeMillis;

        public ProcessEventBuilder(String str) {
            this.bizName = str;
            this.uptimeMillis = SystemClock.uptimeMillis();
        }

        public ProcessEventBuilder(String str, long j) {
            this.bizName = str;
            if (j > 0) {
                this.uptimeMillis = j;
            } else {
                this.uptimeMillis = SystemClock.uptimeMillis();
            }
        }

        public ProcessEventBuilder eventType(int i) {
            this.eventType = i;
            return this;
        }

        public ProcessEventBuilder eventPoint(String str) {
            this.point = str;
            return this;
        }

        public ProcessEventBuilder args(Map<String, String> map) {
            this.args = map;
            return this;
        }

        public ProcessEventBuilder umbrellaProcess(UmbrellaProcess umbrellaProcess) {
            this.process = umbrellaProcess;
            return this;
        }

        public ProcessEventBuilder costTime(long j) {
            this.costTime = j;
            return this;
        }

        public ProcessEventBuilder abId(String str) {
            this.f4369ab = str;
            return this;
        }

        public ProcessEventBuilder abBucket(String str) {
            this.abBucket = str;
            return this;
        }

        public ProcessEventBuilder childBizName(String str) {
            this.childBizName = str;
            return this;
        }

        public ProcessEvent build() {
            return new ProcessEvent(this);
        }
    }
}
