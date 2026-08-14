package com.meishu.sdk.platform.p1179ms.recycler;

import android.content.Context;
import android.text.TextUtils;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.meishu_ad.nativ.C16233f;

/* JADX INFO: loaded from: classes5.dex */
public class MsCustomVideo {
    private static final String TAG = "MsCustomVideo";
    private C16233f adSlot;
    private Context context;
    private boolean isStarted;

    public MsCustomVideo(C16233f c16233f) {
        this.adSlot = c16233f;
    }

    public void reportVideoClose() {
        try {
            LogUtil.m71801d(TAG, "send onVideoClose");
            String[] strArr = this.adSlot.f60707u;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(AdSdk.getContext(), C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void reportVideoComplete() {
        try {
            LogUtil.m71801d(TAG, "send onVideoComplete");
            String[] strArr = this.adSlot.f60700n;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(AdSdk.getContext(), C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void reportVideoMute() {
        try {
            LogUtil.m71801d(TAG, "send onVideoMute");
            String[] strArr = this.adSlot.f60704r;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(AdSdk.getContext(), C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void reportVideoOneHalf() {
        try {
            LogUtil.m71801d(TAG, "send onVideoOneHalf");
            String[] strArr = this.adSlot.f60698l;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(AdSdk.getContext(), C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void reportVideoOneQuarter() {
        try {
            LogUtil.m71801d(TAG, "send onVideoOneQuarter");
            String[] strArr = this.adSlot.f60697k;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(AdSdk.getContext(), C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void reportVideoPause() {
        try {
            LogUtil.m71801d(TAG, "send onVideoPause");
            String[] strArr = this.adSlot.f60701o;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(AdSdk.getContext(), C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void reportVideoReplay() {
        try {
            LogUtil.m71801d(TAG, "send onVideoReplay");
            String[] strArr = this.adSlot.f60706t;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(AdSdk.getContext(), C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void reportVideoResume() {
        try {
            LogUtil.m71801d(TAG, "send onVideoResume");
            String[] strArr = this.adSlot.f60702p;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(AdSdk.getContext(), C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void reportVideoSkip() {
        try {
            LogUtil.m71801d(TAG, "send onVideoSkip");
            String[] strArr = this.adSlot.f60703q;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(AdSdk.getContext(), C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void reportVideoStart() {
        try {
            LogUtil.m71801d(TAG, "send onVideoStart");
            if (this.isStarted) {
                return;
            }
            String[] strArr = this.adSlot.f60696j;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(AdSdk.getContext(), C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
            this.isStarted = true;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void reportVideoThreeQuarter() {
        try {
            LogUtil.m71801d(TAG, "send onVideoThreeQuarter");
            String[] strArr = this.adSlot.f60699m;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(AdSdk.getContext(), C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void reportVideoUnmute() {
        try {
            LogUtil.m71801d(TAG, "send onVideoUnmute");
            String[] strArr = this.adSlot.f60705s;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(AdSdk.getContext(), C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
