package com.meishu.sdk.core.utils;

import android.app.Activity;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.service.AbstractC16040a;
import com.meishu.sdk.core.service.C16043d;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.m0 */
/* JADX INFO: compiled from: OpenAppDialogStateChecker.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16100m0 extends AbstractC16040a {

    /* JADX INFO: renamed from: a */
    public boolean f60227a;

    /* JADX INFO: renamed from: b */
    public long f60228b;

    /* JADX INFO: renamed from: c */
    public long f60229c;

    /* JADX INFO: renamed from: d */
    public long f60230d;

    /* JADX INFO: renamed from: e */
    public boolean f60231e;

    /* JADX INFO: renamed from: f */
    public volatile Boolean f60232f;

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.m0$a */
    /* JADX INFO: compiled from: OpenAppDialogStateChecker.java */
    public class a extends RunnableC16036l {
        public a() {
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            super.safeRun();
            StringBuilder sbM71655a = C15897a.m71655a("dialog state 0 ：");
            sbM71655a.append(C16100m0.this.f60228b);
            sbM71655a.append(TextNode.PADDING_TEXT);
            sbM71655a.append(C16043d.m71787a());
            LogUtil.dev("OpenAppDialogStateChecker", sbM71655a.toString());
            long j = C16100m0.this.f60228b;
            if (j == 0) {
                LogUtil.dev("OpenAppDialogStateChecker", "dialog state 1");
                C16100m0.this.f60232f = Boolean.FALSE;
                C16100m0 c16100m0 = C16100m0.this;
                C16100m0.m71932a(c16100m0, c16100m0.f60232f.booleanValue());
                return;
            }
            if (j > 0) {
                if (C16043d.m71787a()) {
                    C16100m0.this.f60231e = true;
                    return;
                }
                LogUtil.dev("OpenAppDialogStateChecker", "dialog state 2");
                C16100m0.this.f60232f = Boolean.TRUE;
                C16100m0 c16100m02 = C16100m0.this;
                C16100m0.m71932a(c16100m02, c16100m02.f60232f.booleanValue());
            }
        }
    }

    public C16100m0(long j) {
        this(j, true);
    }

    /* JADX INFO: renamed from: a */
    public static void m71932a(C16100m0 c16100m0, boolean z) {
        if (c16100m0.f60227a) {
            if (c16100m0.f60230d > 0) {
                z = true;
            }
            if (C16043d.f60029e) {
                C16109p0.m71944a(z);
            } else {
                C16043d.m71785a(new C16106o0(z));
            }
        }
        C16043d.m71788b(c16100m0);
    }

    @Override // com.meishu.sdk.core.service.AbstractC16040a, com.meishu.sdk.core.service.InterfaceC16044e
    public void onActivityPause(Activity activity) {
        this.f60228b = System.currentTimeMillis();
        LogUtil.dev("OpenAppDialogStateChecker", "onActivityPause");
    }

    @Override // com.meishu.sdk.core.service.AbstractC16040a, com.meishu.sdk.core.service.InterfaceC16044e
    public void onActivityResume(Activity activity) {
        this.f60229c = System.currentTimeMillis();
        LogUtil.dev("OpenAppDialogStateChecker", "onActivityResume");
        long j = this.f60228b;
        if (j <= 0 || this.f60229c <= j || this.f60232f != null) {
            C16043d.m71788b(this);
        } else {
            LogUtil.dev("OpenAppDialogStateChecker", "dialog close");
            SdkHandler.getInstance().postDelay(new C16103n0(this), 150L);
        }
    }

    @Override // com.meishu.sdk.core.service.InterfaceC16044e
    public boolean onAppStateUpdate(boolean z) {
        LogUtil.dev("OpenAppDialogStateChecker", "onAppStateUpdate:" + z);
        if (z) {
            System.currentTimeMillis();
            return true;
        }
        this.f60230d = System.currentTimeMillis();
        return true;
    }

    public C16100m0(long j, boolean z) {
        this.f60227a = true;
        this.f60228b = 0L;
        this.f60229c = 0L;
        this.f60230d = 0L;
        this.f60231e = false;
        this.f60232f = null;
        this.f60227a = z;
        SdkHandler.getInstance().postDelay(new a(), j <= 0 ? 900L : j);
    }
}
