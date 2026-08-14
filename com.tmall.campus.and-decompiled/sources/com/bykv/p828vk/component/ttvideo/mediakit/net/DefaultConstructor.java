package com.bykv.p828vk.component.ttvideo.mediakit.net;

import android.os.Handler;
import com.byazt.p505ln.C8826qa;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultConstructor implements CreateConstructor {
    @Override // com.bykv.p828vk.component.ttvideo.mediakit.net.CreateConstructor
    public BaseDNS createDns(String str, AVMDLNetClient aVMDLNetClient, int i, Handler handler) {
        try {
            return new HTTPDNS(str, aVMDLNetClient, i, handler);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }
}
