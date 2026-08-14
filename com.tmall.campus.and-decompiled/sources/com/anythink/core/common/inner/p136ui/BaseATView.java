package com.anythink.core.common.inner.p136ui;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.anythink.core.common.inner.p127e.C4705e;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.C4682x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseATView extends RelativeLayout {

    /* JADX INFO: renamed from: e */
    String f14085e;

    /* JADX INFO: renamed from: f */
    protected C4682x f14086f;

    /* JADX INFO: renamed from: g */
    protected AbstractC4681w f14087g;

    /* JADX INFO: renamed from: h */
    volatile boolean f14088h;

    /* JADX INFO: renamed from: i */
    String f14089i;

    /* JADX INFO: renamed from: j */
    protected List<View> f14090j;

    /* JADX INFO: renamed from: k */
    protected ScanningAnimButton f14091k;

    /* JADX INFO: renamed from: a */
    public abstract void mo11027a();

    /* JADX INFO: renamed from: a */
    public abstract void mo11047a(C4705e c4705e);

    /* JADX INFO: renamed from: a */
    public abstract void mo11048a(boolean z);

    /* JADX INFO: renamed from: d */
    public void mo11049d() {
    }

    public void destroy() {
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo11050e();

    public BaseATView(Context context, C4682x c4682x, AbstractC4681w abstractC4681w, String str) {
        super(context);
        this.f14085e = "BaseATView";
        this.f14088h = false;
        this.f14086f = c4682x;
        this.f14087g = abstractC4681w;
        this.f14089i = str;
        this.f14090j = new ArrayList();
        mo11049d();
        mo11027a();
    }

    public BaseATView(Context context, C4682x c4682x, AbstractC4681w abstractC4681w) {
        this(context, c4682x, abstractC4681w, "");
    }

    public BaseATView(Context context) {
        super(context);
        this.f14085e = "BaseATView";
        this.f14088h = false;
    }

    /* JADX INFO: renamed from: b */
    private synchronized void m11046b() {
        if (this.f14088h) {
            return;
        }
        this.f14088h = true;
        mo11050e();
    }
}
