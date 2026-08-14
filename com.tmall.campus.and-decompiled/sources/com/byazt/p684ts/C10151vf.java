package com.byazt.p684ts;

import android.content.Context;
import com.byazt.eyk.C7723a;
import com.byazt.p611qp.InterfaceC9635fo;
import com.byazt.p611qp.InterfaceC9639ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.DataLoaderHelper;
import com.bykv.p828vk.component.ttvideo.IPreLoaderItemCallBackListener;
import com.bykv.p828vk.component.ttvideo.PreLoaderItemCallBackInfo;
import com.bykv.p828vk.component.ttvideo.PreloaderURLItem;
import com.bykv.p828vk.component.ttvideo.TTVideoEngine;

/* JADX INFO: renamed from: com.byazt.ts.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1455, 16})
public class C10151vf implements InterfaceC9635fo {

    /* JADX INFO: renamed from: a */
    public static volatile int f45881a;

    /* JADX INFO: renamed from: dt */
    public static volatile int f45882dt;

    /* JADX INFO: renamed from: i */
    public static Object f45883i = new Object();

    /* JADX INFO: renamed from: t */
    public static volatile int f45884t;

    /* JADX INFO: renamed from: vf */
    public static volatile int f45885vf;

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
    
        r6 = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0022 A[PHI: r1
  0x0022: PHI (r1v3 long) = (r1v2 long), (r1v9 long) binds: [B:6:0x0015, B:8:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.byazt.p611qp.InterfaceC9635fo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void execVideoPreload(Context context, final InterfaceC9639ju interfaceC9639ju, final InterfaceC9635fo.vf vfVar) {
        long j;
        long preloadSize = interfaceC9639ju.getPreloadSize();
        if (interfaceC9639ju.isPreloadAll()) {
            preloadSize = 2147483647L;
        }
        int pitayaCacheSize = interfaceC9639ju.getPitayaCacheSize();
        if (pitayaCacheSize > 0) {
            preloadSize = pitayaCacheSize;
            j = preloadSize >= interfaceC9639ju.getVideoSize() ? 2147483647L : preloadSize;
        }
        DataLoaderHelper.DataLoaderCacheInfo cacheInfoByFilePath = TTVideoEngine.getCacheInfoByFilePath(interfaceC9639ju.getFileNameKey(), interfaceC9639ju.getCacheParentDir());
        int i = 0;
        C7723a.m33733vf("TTVideoPreloadImp", "TTMediaPlayer execVideoPreload: sourceType = ", 0, " preloadSize = ", Long.valueOf(j));
        if (cacheInfoByFilePath != null) {
            if (j == 2147483647L) {
                C7723a.m33733vf("TTVideoPreloadImp", "TTMediaPlayer execVideoPreload: cacheInfo.mCacheSizeFromZero = ", Long.valueOf(cacheInfoByFilePath.mCacheSizeFromZero), " cacheInfo.mMediaSize = ", Long.valueOf(cacheInfoByFilePath.mMediaSize), " sourceType = ", Integer.valueOf(i));
            } else {
                C7723a.m33733vf("TTVideoPreloadImp", "TTMediaPlayer execVideoPreload: cacheInfo.mCacheSizeFromZero = ", Long.valueOf(cacheInfoByFilePath.mCacheSizeFromZero), " cacheInfo.mMediaSize = ", Long.valueOf(cacheInfoByFilePath.mMediaSize), " sourceType = ", Integer.valueOf(i));
            }
        }
        interfaceC9639ju.setSourceType(i);
        PreloaderURLItem preloaderURLItem = new PreloaderURLItem(interfaceC9639ju.getFileNameKey(), null, j, new String[]{interfaceC9639ju.getUrl()}, interfaceC9639ju.getCacheParentDir());
        preloaderURLItem.setCallBackListener(new IPreLoaderItemCallBackListener() { // from class: com.byazt.ts.vf.1
            @Override // com.bykv.p828vk.component.ttvideo.IPreLoaderItemCallBackListener
            public void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
                synchronized (C10151vf.f45883i) {
                    try {
                        if (preLoaderItemCallBackInfo == null) {
                            return;
                        }
                        int key = preLoaderItemCallBackInfo.getKey();
                        C7723a.m33733vf("TTVideoPreloadImp", "TTMediaPlayer execVideoPreload: callback key =", Integer.valueOf(key), "  fileHash =", interfaceC9639ju.getFileNameKey());
                        if (key == 2) {
                            InterfaceC9635fo.vf vfVar2 = vfVar;
                            if (vfVar2 != null) {
                                vfVar2.onVideoPreloadSuccess(interfaceC9639ju, preLoaderItemCallBackInfo.getKey());
                            }
                            C10151vf.f45881a++;
                        } else if (key == 3) {
                            InterfaceC9635fo.vf vfVar3 = vfVar;
                            if (vfVar3 != null) {
                                vfVar3.onVideoPreloadFail(interfaceC9639ju, preLoaderItemCallBackInfo.getKey(), "error");
                            }
                            C10151vf.f45884t++;
                        } else if (key == 5) {
                            InterfaceC9635fo.vf vfVar4 = vfVar;
                            if (vfVar4 != null) {
                                vfVar4.cancel(interfaceC9639ju, preLoaderItemCallBackInfo.getKey());
                            }
                            C10151vf.f45882dt++;
                        }
                        C7723a.m33733vf("TTVideoPreloadImp", "preloadItemInfo:  preTime = ", Integer.valueOf(C10151vf.f45885vf), "  callback =", Integer.valueOf(C10151vf.f45881a + C10151vf.f45884t + C10151vf.f45882dt), "  callback2 =", Integer.valueOf(C10151vf.f45881a), "  callback3=", Integer.valueOf(C10151vf.f45884t), "  callback5 =", Integer.valueOf(C10151vf.f45882dt));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
        C7723a.m33733vf("TTVideoPreloadImp", "TTMediaPlayer execVideoPreload start: fileName = ", interfaceC9639ju.getFileNameKey(), " url =", interfaceC9639ju.getUrl(), " isH265=", Boolean.valueOf(interfaceC9639ju.isH265()), " presize=", Integer.valueOf(interfaceC9639ju.getPreloadSize()), " path=", interfaceC9639ju.getCacheParentDir());
        synchronized (f45883i) {
            f45885vf++;
        }
        TTVideoEngine.addTask(preloaderURLItem);
        C7723a.m33733vf("TTVideoPreloadImp", "TTMediaPlayer execVideoPreload end: fileName = ", interfaceC9639ju.getFileNameKey());
    }
}
