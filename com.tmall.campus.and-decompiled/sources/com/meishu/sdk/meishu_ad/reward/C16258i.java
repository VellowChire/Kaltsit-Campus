package com.meishu.sdk.meishu_ad.reward;

import com.meishu.sdk.activity.MeishuRewardH5Activity;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.safe.C16038n;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.core.webview.C16161h;
import com.meishu.sdk.meishu_ad.C16198f0;
import com.meishu.sdk.meishu_ad.C16276v;
import java.util.Timer;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.reward.i */
/* JADX INFO: compiled from: RewardH5.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16258i {

    /* JADX INFO: renamed from: c */
    public c f60781c;

    /* JADX INFO: renamed from: a */
    public volatile boolean f60779a = false;

    /* JADX INFO: renamed from: b */
    public final Object f60780b = new Object();

    /* JADX INFO: renamed from: d */
    public volatile Boolean f60782d = null;

    /* JADX INFO: renamed from: e */
    public volatile Boolean f60783e = null;

    /* JADX INFO: renamed from: f */
    public final C16161h f60784f = new C16161h(new C16161h.a() { // from class: com.meishu.sdk.meishu_ad.reward.i$$ExternalSyntheticLambda0
        @Override // com.meishu.sdk.core.webview.C16161h.a
        /* JADX INFO: renamed from: a */
        public final void mo72050a(boolean z) {
            this.f$0.m72121a(z);
        }
    });

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.reward.i$a */
    /* JADX INFO: compiled from: RewardH5.java */
    public class a extends C16038n {

        /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.reward.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RewardH5.java */
        public class C26189a extends RunnableC16036l {
            public C26189a() {
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                LogUtil.dev("RewardH5", "timeoutCheck");
                C16258i.m72120a(C16258i.this);
            }
        }

        public a() {
        }

        @Override // com.meishu.sdk.core.safe.C16038n
        /* JADX INFO: renamed from: a */
        public void mo71784a() {
            cancel();
            SdkHandler.getInstance().runOnUiThread(new C26189a());
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.reward.i$b */
    /* JADX INFO: compiled from: RewardH5.java */
    public class b extends C16038n {

        /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.reward.i$b$a */
        /* JADX INFO: compiled from: RewardH5.java */
        public class a extends RunnableC16036l {
            public a() {
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                C16258i.m72120a(C16258i.this);
            }
        }

        public b() {
        }

        @Override // com.meishu.sdk.core.safe.C16038n
        /* JADX INFO: renamed from: a */
        public void mo71784a() {
            cancel();
            SdkHandler.getInstance().runOnUiThread(new a());
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.reward.i$c */
    /* JADX INFO: compiled from: RewardH5.java */
    public interface c {
    }

    public C16258i(c cVar) {
        this.f60781c = cVar;
        try {
            new Timer().schedule(new a(), 5000L);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m72121a(boolean z) {
        if (this.f60783e != null) {
            return;
        }
        this.f60783e = Boolean.valueOf(z);
        if (this.f60783e.booleanValue()) {
            LogUtil.dev("RewardH5", "onH5ReadyRes 2");
            m72125c(true);
        } else if (this.f60782d != null) {
            LogUtil.dev("RewardH5", "onH5ReadyRes 3");
            if (this.f60782d.booleanValue()) {
                LogUtil.dev("RewardH5", "onH5ReadyRes 4");
                m72125c(false);
            } else {
                LogUtil.dev("RewardH5", "onH5ReadyRes 5");
                m72122a();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m72124b(boolean z) {
        if (this.f60782d != null) {
            return;
        }
        this.f60782d = Boolean.valueOf(z);
        LogUtil.dev("RewardH5", "nativeReadyRes:" + z);
        if (this.f60782d.booleanValue()) {
            if (this.f60783e == null) {
                LogUtil.dev("RewardH5", "nativeReadyRes2");
                m72123b();
                return;
            } else {
                LogUtil.dev("RewardH5", "nativeReadyRes3");
                m72125c(this.f60783e.booleanValue());
                return;
            }
        }
        if (this.f60783e == null) {
            LogUtil.dev("RewardH5", "nativeReadyRes4");
            m72123b();
            return;
        }
        LogUtil.dev("RewardH5", "nativeReadyRes5");
        if (this.f60783e.booleanValue()) {
            LogUtil.dev("RewardH5", "nativeReadyRes6");
            m72125c(true);
        } else {
            LogUtil.dev("RewardH5", "nativeReadyRes7");
            m72122a();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m72125c(boolean z) {
        synchronized (this.f60780b) {
            try {
                if (this.f60781c != null) {
                    LogUtil.dev("RewardH5", "final reward notifySuccess:" + z);
                    C16276v.c cVar = (C16276v.c) this.f60781c;
                    cVar.getClass();
                    if (z && !cVar.f60909a.f60680l) {
                        MeishuRewardH5Activity.setRewardH5Data(cVar.f60910b[0], cVar.f60909a);
                    }
                    SdkHandler.getInstance().runOnUiThread(new C16198f0(cVar));
                    this.f60781c = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m72126d(boolean z) {
        C16161h c16161h = this.f60784f;
        if (c16161h.f60421c != null) {
            return;
        }
        c16161h.f60421c = Boolean.valueOf(z);
        LogUtil.dev("RewardH5", "h5LoadedRes:" + z);
        if (c16161h.f60421c.booleanValue()) {
            synchronized (c16161h.f60419a) {
                try {
                    C16161h.a aVar = c16161h.f60420b;
                    if (aVar != null) {
                        aVar.mo72050a(true);
                        c16161h.f60420b = null;
                    }
                } finally {
                }
            }
            return;
        }
        synchronized (c16161h.f60419a) {
            try {
                C16161h.a aVar2 = c16161h.f60420b;
                if (aVar2 != null) {
                    aVar2.mo72050a(false);
                    c16161h.f60420b = null;
                }
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m72120a(C16258i c16258i) {
        if (c16258i.f60783e == null) {
            c16258i.f60783e = Boolean.valueOf(Boolean.TRUE.equals(c16258i.f60784f.f60421c));
        }
        Boolean bool = Boolean.TRUE;
        if (!bool.equals(c16258i.f60783e) && !bool.equals(c16258i.f60782d)) {
            c16258i.m72122a();
        } else {
            c16258i.m72125c(bool.equals(c16258i.f60783e));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m72122a() {
        synchronized (this.f60780b) {
            try {
                if (this.f60781c != null) {
                    LogUtil.dev("RewardH5", "final reward notifyFail");
                    C16276v.c cVar = (C16276v.c) this.f60781c;
                    if (cVar.f60912d != 1) {
                        C16276v.this.m72164a(cVar.f60911c, "video load error", ErrorCodeUtil.AD_LOAD_ERROR);
                    }
                    this.f60781c = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m72123b() {
        try {
            if (this.f60779a) {
                return;
            }
            this.f60779a = true;
            new Timer().schedule(new b(), 5000L);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
