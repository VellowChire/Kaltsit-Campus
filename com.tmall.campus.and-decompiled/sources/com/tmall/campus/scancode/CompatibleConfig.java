package com.tmall.campus.scancode;

import android.os.Build;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class CompatibleConfig {
    public final Set<String> torchBlackSet;
    public final Set<String> zoomBlackSet;

    public CompatibleConfig() {
        HashSet hashSet = new HashSet();
        this.torchBlackSet = hashSet;
        hashSet.add("samsung/SCH-I739");
        hashSet.add("LENOVO/Lenovo A820t");
        this.zoomBlackSet = new HashSet();
    }

    public boolean checkSupportAutoZoom() {
        return !this.zoomBlackSet.contains(Build.MANUFACTURER + "/" + Build.MODEL);
    }
}
