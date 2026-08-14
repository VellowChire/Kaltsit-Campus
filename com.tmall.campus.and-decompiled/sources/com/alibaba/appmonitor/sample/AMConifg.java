package com.alibaba.appmonitor.sample;

import com.alibaba.analytics.core.p032db.Entity;
import com.alibaba.analytics.core.p032db.annotation.Column;
import com.alibaba.analytics.core.p032db.annotation.Ingore;
import com.alibaba.analytics.utils.Logger;
import com.alipay.sdk.p048m.p069k.C3719b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AMConifg extends Entity implements Cloneable {

    @Column("module")
    public String module;

    @Column("mp")
    public String monitorPoint;

    @Column("offline")
    public String offline;

    @Ingore
    public HashMap<String, AMConifg> relationMap;

    @Column(C3719b.f5133m)
    public int sampling;

    public boolean isSampled(int i, String str, String str2, Map<String, String> map) {
        ArrayList<String> arrayList = new ArrayList<>(2);
        arrayList.add(str);
        arrayList.add(str2);
        return sampling(i, arrayList);
    }

    public final boolean sampling(int i, ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return checkSelfSampling(i);
        }
        String strRemove = arrayList.remove(0);
        if (isContains(strRemove)) {
            return this.relationMap.get(strRemove).sampling(i, arrayList);
        }
        return checkSelfSampling(i);
    }

    public boolean checkSelfSampling(int i) {
        Logger.m1871sd("AMConifg", "sampling module", this.module, "monitorPoint", this.monitorPoint, "samplingSeed", Integer.valueOf(i), "sampling", Integer.valueOf(this.sampling));
        return i < this.sampling;
    }

    public synchronized void add(String str, AMConifg aMConifg) {
        HashMap<String, AMConifg> map;
        HashMap<String, AMConifg> map2;
        try {
            if (this.relationMap == null) {
                this.relationMap = new HashMap<>();
            }
            if (isContains(str)) {
                AMConifg aMConifg2 = this.relationMap.get(str);
                if (aMConifg2 != null && (map = aMConifg2.relationMap) != null && (map2 = aMConifg.relationMap) != null) {
                    map2.putAll(map);
                }
                Logger.m1873w("config object order errror", "config:", aMConifg + "");
            }
            this.relationMap.put(str, aMConifg);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean isContains(String str) {
        HashMap<String, AMConifg> map = this.relationMap;
        if (map == null) {
            return false;
        }
        return map.containsKey(str);
    }

    public synchronized AMConifg getOrBulidNext(String str) {
        AMConifg next;
        AMConifg aMConifg;
        CloneNotSupportedException e;
        next = getNext(str);
        if (next == null) {
            try {
                aMConifg = (AMConifg) clone();
                try {
                    aMConifg.module = str;
                } catch (CloneNotSupportedException e2) {
                    e = e2;
                    e.printStackTrace();
                }
            } catch (CloneNotSupportedException e3) {
                aMConifg = next;
                e = e3;
            }
            next = aMConifg;
        }
        this.relationMap.put(str, next);
        return next;
    }

    public synchronized AMConifg getNext(String str) {
        try {
            if (this.relationMap == null) {
                this.relationMap = new HashMap<>();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.relationMap.get(str);
    }

    public void setSampling(int i) {
        this.sampling = i;
    }

    public boolean isOffline(String str, String str2) {
        ArrayList<String> arrayList = new ArrayList<>(2);
        arrayList.add(str);
        arrayList.add(str2);
        return isOffline(arrayList);
    }

    public final boolean isOffline(ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return checkSelfOffline();
        }
        String strRemove = arrayList.remove(0);
        if (isContains(strRemove)) {
            return this.relationMap.get(strRemove).isOffline(arrayList);
        }
        return checkSelfOffline();
    }

    public final boolean checkSelfOffline() {
        return "1".equalsIgnoreCase(this.offline);
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
