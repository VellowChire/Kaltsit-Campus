package com.anythink.core.common.inner.p136ui.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.FrameLayout;
import com.anythink.core.basead.C4463a;
import com.anythink.core.basead.p105b.C4472c;
import com.anythink.core.common.inner.mixad.C4706a;
import com.anythink.core.common.inner.p136ui.BaseATActivity;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p145l.p154f.p155a.InterfaceC4844a;

/* JADX INFO: loaded from: classes2.dex */
public class ATMixSplashActivity extends BaseATActivity {

    /* JADX INFO: renamed from: l */
    private String f14365l;

    /* JADX INFO: renamed from: m */
    private FrameLayout f14366m;

    /* JADX INFO: renamed from: b */
    public static void m11200b(Activity activity, C4472c c4472c) {
        if (c4472c == null) {
            return;
        }
        Context contextM8317g = C4569s.m8182b().m8317g();
        if (activity == null || activity.isFinishing()) {
            Log.i("anythink_BaseATActivity", "Activity is null");
        } else {
            contextM8317g = activity;
        }
        Intent intent = new Intent(contextM8317g, (Class<?>) ATMixSplashActivity.class);
        intent.putExtra(C4463a.a.f10389d, c4472c.f10444d);
        if (!(contextM8317g instanceof Activity)) {
            intent.addFlags(268435456);
        }
        contextM8317g.startActivity(intent);
        if (activity == null || activity.isFinishing()) {
            return;
        }
        activity.overridePendingTransition(0, 0);
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseATActivity
    /* JADX INFO: renamed from: a */
    public final void mo11045a(Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(this);
        this.f14366m = frameLayout;
        setContentView(frameLayout);
        try {
            this.f14365l = getIntent().getStringExtra(C4463a.a.f10389d);
            InterfaceC4844a.a aVarM10923c = C4706a.m10917a().m10923c(this.f14365l);
            if (aVarM10923c != null) {
                aVarM10923c.mo11513a(this, this.f14366m);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseATActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    /* JADX INFO: renamed from: a */
    private void m11198a() {
        this.f14365l = getIntent().getStringExtra(C4463a.a.f10389d);
    }

    /* JADX INFO: renamed from: b */
    private void m11199b() {
        InterfaceC4844a.a aVarM10923c = C4706a.m10917a().m10923c(this.f14365l);
        if (aVarM10923c != null) {
            aVarM10923c.mo11513a(this, this.f14366m);
        }
    }
}
