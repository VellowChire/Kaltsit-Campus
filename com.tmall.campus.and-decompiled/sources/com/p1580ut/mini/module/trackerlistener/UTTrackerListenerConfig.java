package com.p1580ut.mini.module.trackerlistener;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class UTTrackerListenerConfig implements Serializable {
    private List<String> close;
    private List<String> open;
    private String other;

    public List<String> getOpen() {
        return this.open;
    }

    public void setOpen(List<String> list) {
        this.open = list;
    }

    public List<String> getClose() {
        return this.close;
    }

    public void setClose(List<String> list) {
        this.close = list;
    }

    public String getOther() {
        return this.other;
    }

    public void setOther(String str) {
        this.other = str;
    }
}
