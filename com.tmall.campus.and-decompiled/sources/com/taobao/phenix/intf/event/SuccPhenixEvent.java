package com.taobao.phenix.intf.event;

import android.graphics.drawable.BitmapDrawable;
import com.taobao.phenix.intf.PhenixTicket;

/* JADX INFO: loaded from: classes6.dex */
public class SuccPhenixEvent extends PhenixEvent {
    public BitmapDrawable drawable;
    public boolean fromDisk;
    public boolean fromSecondary;
    public boolean immediate;
    public boolean intermediate;
    public boolean needRefresh;

    public SuccPhenixEvent(PhenixTicket phenixTicket) {
        super(phenixTicket);
    }

    public BitmapDrawable getDrawable() {
        return this.drawable;
    }

    public void setDrawable(BitmapDrawable bitmapDrawable) {
        this.drawable = bitmapDrawable;
    }

    public void setImmediate(boolean z) {
        this.immediate = z;
    }

    public void setIntermediate(boolean z) {
        this.intermediate = z;
    }

    public void fromDisk(boolean z) {
        this.fromDisk = z;
    }

    public void fromSecondary(boolean z) {
        this.fromSecondary = z;
    }

    public boolean isImmediate() {
        return this.immediate;
    }

    public boolean isFromDisk() {
        return this.fromDisk;
    }

    public boolean isIntermediate() {
        return this.intermediate;
    }

    public boolean isNeedRefresh() {
        return this.needRefresh;
    }

    public void setNeedRefresh(boolean z) {
        this.needRefresh = z;
    }
}
