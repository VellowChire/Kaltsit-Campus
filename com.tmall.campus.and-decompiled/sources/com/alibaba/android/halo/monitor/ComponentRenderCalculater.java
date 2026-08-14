package com.alibaba.android.halo.monitor;

import java.util.Timer;

/* JADX INFO: loaded from: classes2.dex */
public class ComponentRenderCalculater {
    public boolean isFirstComponentRendering = true;
    public final long timeStep = 10;
    public Timer timer = new Timer();
    public boolean isRendering = true;
}
