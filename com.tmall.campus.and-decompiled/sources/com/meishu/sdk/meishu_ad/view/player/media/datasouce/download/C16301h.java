package com.meishu.sdk.meishu_ad.view.player.media.datasouce.download;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.h */
/* JADX INFO: compiled from: VideoDownloadHelper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16301h {

    /* JADX INFO: renamed from: a */
    public static final ConcurrentHashMap<String, InterfaceC16295b> f61103a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.h$a */
    /* JADX INFO: compiled from: VideoDownloadHelper.java */
    public static class a implements InterfaceC16299f {

        /* JADX INFO: renamed from: a */
        public final String f61104a;

        public a(String str) {
            this.f61104a = str;
        }

        @Override // com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16299f
        /* JADX INFO: renamed from: a */
        public void mo72195a() {
            try {
                C16301h.f61103a.remove(this.f61104a);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16299f
        /* JADX INFO: renamed from: a */
        public void mo72196a(long j) {
        }

        @Override // com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16299f
        /* JADX INFO: renamed from: a */
        public void mo72197a(long j, int i) {
        }

        @Override // com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16299f
        /* JADX INFO: renamed from: b */
        public void mo72198b() {
            try {
                C16301h.f61103a.remove(this.f61104a);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
