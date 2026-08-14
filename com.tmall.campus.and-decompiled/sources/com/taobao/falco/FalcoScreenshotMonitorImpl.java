package com.taobao.falco;

import anet.channel.util.ALog;
import com.taobao.falco.FalcoScreenshotMonitor;
import com.taobao.tbpoplayer.watermask.screenshot.IScreenShotListener;
import com.taobao.tbpoplayer.watermask.screenshot.ScreenshotMonitor;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoScreenshotMonitorImpl implements FalcoScreenshotMonitor {
    @Override // com.taobao.falco.FalcoScreenshotMonitor
    public boolean registerListener(String str, final FalcoScreenshotMonitor.IScreenshotListener iScreenshotListener) {
        try {
            return ScreenshotMonitor.instance().registerListener(str, new IScreenShotListener() { // from class: com.taobao.falco.FalcoScreenshotMonitorImpl.1
            });
        } catch (Throwable th) {
            ALog.m355e("falco.ScreenshotMonitor", "registerListener error", null, th, new Object[0]);
            return false;
        }
    }

    @Override // com.taobao.falco.FalcoScreenshotMonitor
    public boolean unregisterListener(String str) {
        try {
            return ScreenshotMonitor.instance().unregisterListener(str);
        } catch (Throwable th) {
            ALog.m355e("falco.ScreenshotMonitor", "unregisterListener error", null, th, new Object[0]);
            return false;
        }
    }
}
