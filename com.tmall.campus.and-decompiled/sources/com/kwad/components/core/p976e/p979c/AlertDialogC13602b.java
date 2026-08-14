package com.kwad.components.core.p976e.p979c;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.C13568a;
import com.kwad.components.core.p976e.p979c.C13601a;
import com.kwad.components.core.proxy.AbstractAlertDialogC13917g;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1079a.p1080a.C14391c;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.wrapper.C15668m;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.e.c.b */
/* JADX INFO: loaded from: classes5.dex */
public final class AlertDialogC13602b extends AbstractAlertDialogC13917g {

    /* JADX INFO: renamed from: Qv */
    @Nullable
    private static AlertDialogC13602b f58642Qv;

    /* JADX INFO: renamed from: QA */
    private boolean f58643QA;

    /* JADX INFO: renamed from: Qw */
    @NonNull
    private final b f58644Qw;

    /* JADX INFO: renamed from: Qz */
    private C13601a f58645Qz;

    @Override // com.kwad.components.core.proxy.AbstractAlertDialogC13917g
    public final int getLayoutId() {
        return 0;
    }

    @Override // com.kwad.components.core.proxy.AbstractAlertDialogC13917g
    /* JADX INFO: renamed from: pH */
    public final boolean mo63145pH() {
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m63142a(Context context, b bVar) {
        Activity activityFromContext;
        AlertDialogC13602b alertDialogC13602b = f58642Qv;
        if ((alertDialogC13602b == null || !alertDialogC13602b.isShowing()) && context != null && (activityFromContext = C15668m.getActivityFromContext(context)) != null && !activityFromContext.isFinishing()) {
            C14391c.m66332Hl().dismiss();
            try {
                AlertDialogC13602b alertDialogC13602b2 = new AlertDialogC13602b(activityFromContext, bVar);
                f58642Qv = alertDialogC13602b2;
                alertDialogC13602b2.show();
                C14552c.m67139b(bVar.adTemplate, 86, (JSONObject) null);
                return true;
            } catch (Throwable th) {
                C14994c.printStackTrace(th);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: pG */
    public static boolean m63143pG() {
        AlertDialogC13602b alertDialogC13602b = f58642Qv;
        if (alertDialogC13602b != null) {
            return alertDialogC13602b.isShowing();
        }
        return false;
    }

    private AlertDialogC13602b(Activity activity, @NonNull b bVar) {
        super(activity);
        this.f58643QA = false;
        this.f58644Qw = bVar;
        if (C14445a.m66656f(activity)) {
            getWindow().addFlags(1024);
        }
        setOnShowListener(bVar.f58649QC);
        setOnDismissListener(bVar.f58650QD);
    }

    @Override // com.kwad.components.core.proxy.AbstractAlertDialogC13917g
    /* JADX INFO: renamed from: dC */
    public final ViewGroup mo60230dC() {
        C13601a c13601a = new C13601a(this.mContext, this, this.f58644Qw);
        this.f58645Qz = c13601a;
        return c13601a;
    }

    @Override // com.kwad.components.core.proxy.AbstractAlertDialogC13917g
    /* JADX INFO: renamed from: g */
    public final void mo60231g(View view) {
        this.f58645Qz.setChangeListener(new C13601a.a() { // from class: com.kwad.components.core.e.c.b.1
            @Override // com.kwad.components.core.p976e.p979c.C13601a.a
            /* JADX INFO: renamed from: pF */
            public final void mo63141pF() {
                AlertDialogC13602b.this.dismiss();
            }
        });
    }

    @Override // com.kwad.components.core.proxy.AbstractAlertDialogC13917g, android.app.Dialog
    public final void onStart() {
        super.onStart();
        AlertDialogC13602b alertDialogC13602b = f58642Qv;
        if (alertDialogC13602b != null) {
            alertDialogC13602b.setTitle((CharSequence) null);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f58642Qv = null;
    }

    @Override // com.kwad.components.core.proxy.AbstractAlertDialogC13917g, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        f58642Qv = null;
    }

    /* JADX INFO: renamed from: an */
    public final void m63144an(boolean z) {
        this.f58643QA = z;
        dismiss();
    }

    /* JADX INFO: renamed from: pI */
    public final boolean m63146pI() {
        return this.f58643QA;
    }

    @Override // android.app.Dialog
    public final void show() {
        Resources resources;
        int identifier;
        try {
            super.show();
            try {
                if (getContext() == null || (resources = getContext().getResources()) == null || (identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android")) <= 0 || getContext().getResources().getDimensionPixelSize(identifier) <= 0) {
                    return;
                }
                getWindow().getDecorView().setSystemUiVisibility(5382);
            } catch (Throwable th) {
                C14994c.printStackTraceOnly(th);
            }
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
    }

    @Override // android.app.Dialog
    public final boolean isShowing() {
        return super.isShowing();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        super.onBackPressed();
        C14552c.m67164cx(this.f58644Qw.adTemplate);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.e.c.b$b */
    public static class b {

        /* JADX INFO: renamed from: QC */
        @Nullable
        protected DialogInterface.OnShowListener f58649QC;

        /* JADX INFO: renamed from: QD */
        @Nullable
        protected DialogInterface.OnDismissListener f58650QD;
        protected final AdTemplate adTemplate;
        protected String url;

        public /* synthetic */ b(a aVar, byte b) {
            this(aVar);
        }

        private b(a aVar) {
            this.adTemplate = aVar.adTemplate;
            this.url = aVar.url;
            this.f58649QC = aVar.f58647QC;
            this.f58650QD = aVar.f58648QD;
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.e.c.b$a */
    public static class a {

        /* JADX INFO: renamed from: QC */
        @Nullable
        private DialogInterface.OnShowListener f58647QC;

        /* JADX INFO: renamed from: QD */
        @Nullable
        private DialogInterface.OnDismissListener f58648QD;
        private AdTemplate adTemplate;
        private String url;

        /* JADX INFO: renamed from: aH */
        public final a m63152aH(AdTemplate adTemplate) {
            this.adTemplate = adTemplate;
            return this;
        }

        /* JADX INFO: renamed from: ao */
        public final a m63153ao(String str) {
            this.url = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m63151a(@Nullable DialogInterface.OnShowListener onShowListener) {
            this.f58647QC = onShowListener;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m63154c(@Nullable DialogInterface.OnDismissListener onDismissListener) {
            this.f58648QD = onDismissListener;
            return this;
        }

        /* JADX INFO: renamed from: pJ */
        public final b m63155pJ() {
            if (C13568a.f58461pe.booleanValue() && (this.adTemplate == null || TextUtils.isEmpty(this.url))) {
                throw new IllegalArgumentException("param is error, please check it");
            }
            return new b(this, (byte) 0);
        }
    }
}
