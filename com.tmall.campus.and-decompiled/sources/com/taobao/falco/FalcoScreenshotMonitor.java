package com.taobao.falco;

/* JADX INFO: loaded from: classes6.dex */
public interface FalcoScreenshotMonitor {

    public interface IScreenshotListener {
    }

    boolean registerListener(String str, IScreenshotListener iScreenshotListener);

    boolean unregisterListener(String str);
}
