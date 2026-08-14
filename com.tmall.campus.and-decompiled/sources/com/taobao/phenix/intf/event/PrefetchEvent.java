package com.taobao.phenix.intf.event;

import com.taobao.tcommon.log.FLog;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class PrefetchEvent extends PhenixEvent {
    public boolean allSucceeded;
    public int completeCount;
    public int completeSize;
    public final List<String> listOfFailed;
    public final List<String> listOfSucceeded;
    public final List<Throwable> listOfThrowable;
    public int totalCount;

    public PrefetchEvent(List<String> list, List<String> list2) {
        super(null);
        this.listOfSucceeded = list;
        this.listOfFailed = list2;
        this.listOfThrowable = new ArrayList();
    }

    public String toString() {
        if (FLog.isLoggable(3)) {
            return "PrefetchEvent@" + Integer.toHexString(hashCode()) + "(totalCount:" + this.totalCount + ", completeCount:" + this.completeCount + ", completeSize:" + FLog.unitSize(this.completeSize) + ", allSucceeded:" + this.allSucceeded + ", succeeded:" + this.listOfSucceeded.size() + ", failed:" + this.listOfFailed.size() + ")";
        }
        return "PrefetchEvent@Release";
    }
}
