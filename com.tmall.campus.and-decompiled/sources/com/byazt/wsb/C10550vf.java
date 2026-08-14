package com.byazt.wsb;

import android.text.TextUtils;
import com.byazt.p611qp.InterfaceC9639ju;
import com.byazt.p611qp.InterfaceC9643vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.DataLoaderHelper;
import com.bykv.p828vk.component.ttvideo.TTVideoEngine;
import java.io.File;

/* JADX INFO: renamed from: com.byazt.wsb.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1276, 16})
public class C10550vf implements InterfaceC9643vf {

    /* JADX INFO: renamed from: vf */
    public long f48071vf;

    /* JADX INFO: renamed from: a */
    public String f48064a = "tt_video_reward_full";

    /* JADX INFO: renamed from: t */
    public String f48070t = "tt_video_brand";

    /* JADX INFO: renamed from: dt */
    public String f48065dt = "tt_video_splash";

    /* JADX INFO: renamed from: i */
    public String f48068i = "tt_video_default";

    /* JADX INFO: renamed from: w */
    public String f48072w = null;

    /* JADX INFO: renamed from: mj */
    public String f48069mj = null;

    /* JADX INFO: renamed from: y */
    public String f48073y = null;

    /* JADX INFO: renamed from: g */
    public String f48067g = null;

    /* JADX INFO: renamed from: fo */
    public String f48066fo = null;

    /* JADX INFO: renamed from: z */
    public String f48074z = null;

    @Override // com.byazt.p611qp.InterfaceC9643vf
    public void clearCache() {
    }

    @Override // com.byazt.p611qp.InterfaceC9643vf
    public void setRootDir(String str) {
        if (!TextUtils.isEmpty(this.f48074z) && !this.f48074z.equals(str)) {
            this.f48072w = null;
            this.f48069mj = null;
            this.f48073y = null;
            this.f48067g = null;
            this.f48066fo = null;
        }
        this.f48074z = str;
    }

    @Override // com.byazt.p611qp.InterfaceC9643vf
    public String getOtherCacheDir() {
        if (this.f48066fo == null) {
            this.f48066fo = this.f48074z + File.separator + this.f48068i;
            File file = new File(this.f48066fo);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f48066fo;
    }

    @Override // com.byazt.p611qp.InterfaceC9643vf
    public String getRewardFullCacheDir() {
        if (this.f48069mj == null) {
            this.f48069mj = this.f48074z + File.separator + this.f48064a;
            File file = new File(this.f48069mj);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f48069mj;
    }

    @Override // com.byazt.p611qp.InterfaceC9643vf
    public String getBrandCacheDir() {
        if (this.f48073y == null) {
            this.f48073y = this.f48074z + File.separator + this.f48070t;
            File file = new File(this.f48073y);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f48073y;
    }

    @Override // com.byazt.p611qp.InterfaceC9643vf
    public String getSplashCacheDir() {
        if (this.f48067g == null) {
            this.f48067g = this.f48074z + File.separator + this.f48065dt;
            File file = new File(this.f48067g);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f48067g;
    }

    @Override // com.byazt.p611qp.InterfaceC9643vf
    public boolean isVideoCached(InterfaceC9639ju interfaceC9639ju) {
        DataLoaderHelper.DataLoaderCacheInfo cacheInfoByFilePath = TTVideoEngine.getCacheInfoByFilePath(interfaceC9639ju.getFileNameKey(), interfaceC9639ju.getCacheParentDir());
        if (cacheInfoByFilePath != null) {
            boolean zIsPreloadAll = interfaceC9639ju.isPreloadAll();
            this.f48071vf = cacheInfoByFilePath.mCacheSizeFromZero;
            int pitayaCacheSize = interfaceC9639ju.getPitayaCacheSize() > 0 ? interfaceC9639ju.getPitayaCacheSize() : interfaceC9639ju.getPreloadSize();
            if (zIsPreloadAll) {
                pitayaCacheSize = (int) interfaceC9639ju.getVideoSize();
            }
            if (cacheInfoByFilePath.mCacheSizeFromZero >= pitayaCacheSize) {
                return true;
            }
        }
        return false;
    }

    @Override // com.byazt.p611qp.InterfaceC9643vf
    public long getCachedSize(InterfaceC9639ju interfaceC9639ju) {
        return this.f48071vf;
    }
}
