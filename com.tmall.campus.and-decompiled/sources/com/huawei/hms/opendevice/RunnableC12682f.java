package com.huawei.hms.opendevice;

import android.content.Context;

/* JADX INFO: renamed from: com.huawei.hms.opendevice.f */
/* JADX INFO: compiled from: AutoInitRunnable.java */
/* JADX INFO: loaded from: classes5.dex */
public class RunnableC12682f implements Runnable {

    /* JADX INFO: renamed from: a */
    public Context f53459a;

    public RunnableC12682f(Context context) {
        this.f53459a = context;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:33:0x008e
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // java.lang.Runnable
    public void run() {
        /*
            r9 = this;
            java.lang.String r0 = "push kit sdk not exists"
            java.lang.String r1 = "Push init failed"
            java.lang.String r2 = "AutoInit"
            com.huawei.hms.aaid.constant.ErrorEnum r3 = com.huawei.hms.aaid.constant.ErrorEnum.SUCCESS     // Catch: java.lang.Exception -> L29
            int r3 = r3.getInternalCode()     // Catch: java.lang.Exception -> L29
            r4 = 0
            android.content.Context r5 = r9.f53459a     // Catch: java.lang.Exception -> L29 com.huawei.hms.common.ApiException -> L2b
            com.huawei.hms.aaid.HmsInstanceId r5 = com.huawei.hms.aaid.HmsInstanceId.getInstance(r5)     // Catch: java.lang.Exception -> L29 com.huawei.hms.common.ApiException -> L2b
            android.content.Context r6 = r9.f53459a     // Catch: java.lang.Exception -> L29 com.huawei.hms.common.ApiException -> L2b
            java.lang.String r6 = com.huawei.hms.utils.Util.getAppId(r6)     // Catch: java.lang.Exception -> L29 com.huawei.hms.common.ApiException -> L2b
            java.lang.String r4 = r5.getToken(r6, r4)     // Catch: java.lang.Exception -> L29 com.huawei.hms.common.ApiException -> L2b
            java.lang.String r5 = "Push init succeed"
            com.huawei.hms.support.log.HMSLog.m57339i(r2, r5)     // Catch: java.lang.Exception -> L29 com.huawei.hms.common.ApiException -> L2b
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Exception -> L29 com.huawei.hms.common.ApiException -> L2b
            if (r5 == 0) goto L33
            return
        L29:
            r0 = move-exception
            goto L92
        L2b:
            r3 = move-exception
            int r3 = r3.getStatusCode()     // Catch: java.lang.Exception -> L29
            com.huawei.hms.support.log.HMSLog.m57337e(r2, r1)     // Catch: java.lang.Exception -> L29
        L33:
            android.content.Context r5 = r9.f53459a     // Catch: java.lang.Exception -> L29 android.content.pm.PackageManager.NameNotFoundException -> L8e
            android.content.pm.PackageManager r5 = r5.getPackageManager()     // Catch: java.lang.Exception -> L29 android.content.pm.PackageManager.NameNotFoundException -> L8e
            android.content.Context r6 = r9.f53459a     // Catch: java.lang.Exception -> L29 android.content.pm.PackageManager.NameNotFoundException -> L8e
            java.lang.String r6 = r6.getPackageName()     // Catch: java.lang.Exception -> L29 android.content.pm.PackageManager.NameNotFoundException -> L8e
            r7 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r5 = r5.getApplicationInfo(r6, r7)     // Catch: java.lang.Exception -> L29 android.content.pm.PackageManager.NameNotFoundException -> L8e
            android.os.Bundle r5 = r5.metaData     // Catch: java.lang.Exception -> L29 android.content.pm.PackageManager.NameNotFoundException -> L8e
            if (r5 == 0) goto L8a
            java.lang.String r6 = "com.huawei.hms.client.service.name:push"
            java.lang.String r5 = r5.getString(r6)     // Catch: java.lang.Exception -> L29 android.content.pm.PackageManager.NameNotFoundException -> L8e
            if (r5 == 0) goto L8a
            android.content.Intent r5 = new android.content.Intent     // Catch: java.lang.Exception -> L29 android.content.pm.PackageManager.NameNotFoundException -> L8e
            java.lang.String r6 = "com.huawei.push.action.MESSAGING_EVENT"
            r5.<init>(r6)     // Catch: java.lang.Exception -> L29 android.content.pm.PackageManager.NameNotFoundException -> L8e
            android.content.Context r6 = r9.f53459a     // Catch: java.lang.Exception -> L29 android.content.pm.PackageManager.NameNotFoundException -> L8e
            java.lang.String r6 = r6.getPackageName()     // Catch: java.lang.Exception -> L29 android.content.pm.PackageManager.NameNotFoundException -> L8e
            r5.setPackage(r6)     // Catch: java.lang.Exception -> L29 android.content.pm.PackageManager.NameNotFoundException -> L8e
            android.os.Bundle r6 = new android.os.Bundle     // Catch: java.lang.Exception -> L29 android.content.pm.PackageManager.NameNotFoundException -> L8e
            r6.<init>()     // Catch: java.lang.Exception -> L29 android.content.pm.PackageManager.NameNotFoundException -> L8e
            java.lang.String r7 = "message_type"
            java.lang.String r8 = "new_token"
            r6.putString(r7, r8)     // Catch: java.lang.Exception -> L29 android.content.pm.PackageManager.NameNotFoundException -> L8e
            java.lang.String r7 = "device_token"
            r6.putString(r7, r4)     // Catch: java.lang.Exception -> L29 android.content.pm.PackageManager.NameNotFoundException -> L8e
            java.lang.String r4 = "error"
            r6.putInt(r4, r3)     // Catch: java.lang.Exception -> L29 android.content.pm.PackageManager.NameNotFoundException -> L8e
            com.huawei.hms.opendevice.h r3 = new com.huawei.hms.opendevice.h     // Catch: java.lang.Exception -> L29 android.content.pm.PackageManager.NameNotFoundException -> L8e
            r3.<init>()     // Catch: java.lang.Exception -> L29 android.content.pm.PackageManager.NameNotFoundException -> L8e
            android.content.Context r4 = r9.f53459a     // Catch: java.lang.Exception -> L29 android.content.pm.PackageManager.NameNotFoundException -> L8e
            boolean r3 = r3.m57106a(r4, r6, r5)     // Catch: java.lang.Exception -> L29 android.content.pm.PackageManager.NameNotFoundException -> L8e
            if (r3 != 0) goto L95
            java.lang.String r3 = "start service failed"
            com.huawei.hms.support.log.HMSLog.m57337e(r2, r3)     // Catch: java.lang.Exception -> L29 android.content.pm.PackageManager.NameNotFoundException -> L8e
            goto L95
        L8a:
            com.huawei.hms.support.log.HMSLog.m57339i(r2, r0)     // Catch: java.lang.Exception -> L29 android.content.pm.PackageManager.NameNotFoundException -> L8e
            goto L95
        L8e:
            com.huawei.hms.support.log.HMSLog.m57339i(r2, r0)     // Catch: java.lang.Exception -> L29
            goto L95
        L92:
            com.huawei.hms.support.log.HMSLog.m57338e(r2, r1, r0)
        L95:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.opendevice.RunnableC12682f.run():void");
    }
}
