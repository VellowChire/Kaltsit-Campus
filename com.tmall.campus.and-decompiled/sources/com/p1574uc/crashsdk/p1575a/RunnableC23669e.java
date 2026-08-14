package com.p1574uc.crashsdk.p1575a;

import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.p1574uc.crashsdk.C23664a;
import com.p1574uc.crashsdk.C23673b;
import com.p1574uc.crashsdk.C23676e;
import com.p1574uc.crashsdk.C23677f;

/* JADX INFO: renamed from: com.uc.crashsdk.a.e */
/* JADX INFO: compiled from: ProGuard */
/* JADX INFO: loaded from: classes8.dex */
public class RunnableC23669e implements Runnable {

    /* JADX INFO: renamed from: a */
    static final /* synthetic */ boolean f73835a = true;

    /* JADX INFO: renamed from: b */
    private final int f73836b;

    /* JADX INFO: renamed from: c */
    private final Object[] f73837c;

    public RunnableC23669e(int i) {
        this.f73836b = i;
        this.f73837c = null;
    }

    public RunnableC23669e(int i, Object[] objArr) {
        this.f73836b = i;
        this.f73837c = objArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i = this.f73836b;
        if (i == 10) {
            C23670f.m81066a(i, this.f73837c);
            return;
        }
        if (i == 500) {
            C23668d.m81055a(i);
            return;
        }
        if (i == 700) {
            C23677f.m81404b(i);
            return;
        }
        if (i == 800) {
            C23671g.m81078a(i);
            return;
        }
        if (i != 201 && i != 202) {
            switch (i) {
                case 100:
                case 101:
                case 102:
                case 103:
                case 104:
                    C23673b.m81187a(i);
                    return;
                default:
                    switch (i) {
                        case 301:
                        case 302:
                        case 303:
                            C23672h.m81115a(i, this.f73837c);
                            return;
                        default:
                            switch (i) {
                                case 401:
                                case 402:
                                case 403:
                                    break;
                                default:
                                    switch (i) {
                                        case 405:
                                        case 406:
                                        case 407:
                                        case 408:
                                        case TTAdConstant.IMAGE_LIST_CODE /* 409 */:
                                        case TTAdConstant.IMAGE_LIST_SIZE_CODE /* 410 */:
                                        case TTAdConstant.IMAGE_CODE /* 411 */:
                                        case TTAdConstant.IMAGE_URL_CODE /* 412 */:
                                        case TTAdConstant.VIDEO_INFO_CODE /* 413 */:
                                        case TTAdConstant.VIDEO_URL_CODE /* 414 */:
                                        case TTAdConstant.VIDEO_COVER_URL_CODE /* 415 */:
                                        case 416:
                                            break;
                                        default:
                                            C23665a.m81035d("crashsdk", "Unknown async runnable: " + toString());
                                            if (!f73835a) {
                                                throw new AssertionError();
                                            }
                                            return;
                                    }
                                    break;
                            }
                            C23676e.m81279a(i, this.f73837c);
                            return;
                    }
            }
        }
        C23664a.m81000a(i);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m81063a() {
        int i = this.f73836b;
        if (i != 451 && i != 452) {
            switch (i) {
                case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_CACHED /* 351 */:
                case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT /* 352 */:
                case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS /* 353 */:
                case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_CERT_VERIFY /* 354 */:
                    return C23672h.m81131b(i, this.f73837c);
                default:
                    switch (i) {
                        case 751:
                        case 752:
                        case 753:
                        case 754:
                        case 755:
                        case 756:
                            return C23677f.m81397a(i, this.f73837c);
                        default:
                            C23665a.m81035d("crashsdk", "Unknown sync runnable: " + toString());
                            if (f73835a) {
                                return false;
                            }
                            throw new AssertionError();
                    }
            }
        }
        return C23676e.m81313b(i, this.f73837c);
    }

    public String toString() {
        return super.toString() + "@action_" + this.f73836b;
    }
}
