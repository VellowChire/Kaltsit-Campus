package com.kwad.sdk.p1079a.p1080a;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.DialogInterface;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.proxy.AbstractAlertDialogC13917g;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.commercial.p1088a.C14466a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.download.C15003a;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15566au;
import com.taobao.android.dinamicx.DXError;

/* JADX INFO: renamed from: com.kwad.sdk.a.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class AlertDialogC14387a extends AbstractAlertDialogC13917g {

    @SuppressLint({"StaticFieldLeak"})
    private static AlertDialogC14387a aGR;

    @Nullable
    private final DialogInterface.OnDismissListener aGS;
    private final AdTemplate mAdTemplate;

    @Nullable
    private final DialogInterface.OnClickListener mOnClickListener;

    /* JADX INFO: renamed from: a */
    public static boolean m66306a(Activity activity, AdTemplate adTemplate, @Nullable DialogInterface.OnDismissListener onDismissListener, @Nullable DialogInterface.OnClickListener onClickListener) {
        if (activity != null && !activity.isFinishing() && adTemplate != null) {
            AlertDialogC14387a alertDialogC14387a = aGR;
            if (alertDialogC14387a != null && alertDialogC14387a.isShowing()) {
                aGR.dismiss();
            }
            try {
                AlertDialogC14387a alertDialogC14387a2 = new AlertDialogC14387a(activity, adTemplate, onDismissListener, onClickListener);
                alertDialogC14387a2.show();
                aGR = alertDialogC14387a2;
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m66305a(Activity activity, DialogInterface.OnDismissListener onDismissListener, DialogInterface.OnClickListener onClickListener) {
        AdTemplate adTemplateM66352Hm;
        if (activity == null || activity.isFinishing() || (adTemplateM66352Hm = C14391c.m66332Hl().m66352Hm()) == null) {
            return false;
        }
        return m66306a(activity, adTemplateM66352Hm, onDismissListener, onClickListener);
    }

    /* JADX INFO: renamed from: pG */
    public static boolean m66308pG() {
        AlertDialogC14387a alertDialogC14387a = aGR;
        return alertDialogC14387a != null && alertDialogC14387a.isShowing();
    }

    /* JADX INFO: renamed from: Hf */
    public static boolean m66303Hf() {
        AlertDialogC14387a alertDialogC14387a = aGR;
        if (alertDialogC14387a == null || !alertDialogC14387a.isShowing()) {
            return false;
        }
        aGR.dismiss();
        return true;
    }

    private AlertDialogC14387a(@NonNull Activity activity, @NonNull AdTemplate adTemplate, @Nullable DialogInterface.OnDismissListener onDismissListener, @Nullable DialogInterface.OnClickListener onClickListener) {
        super(activity);
        this.mAdTemplate = adTemplate;
        this.aGS = onDismissListener;
        this.mOnClickListener = onClickListener;
    }

    @Override // com.kwad.components.core.proxy.AbstractAlertDialogC13917g
    public final int getLayoutId() {
        return C14385R.layout.ksad_install_dialog;
    }

    @Override // com.kwad.components.core.proxy.AbstractAlertDialogC13917g
    /* JADX INFO: renamed from: g */
    public final void mo60231g(View view) {
        TextView textView = (TextView) view.findViewById(C14385R.id.ksad_install_tips_content);
        TextView textView2 = (TextView) view.findViewById(C14385R.id.ksad_install_cancel);
        TextView textView3 = (TextView) view.findViewById(C14385R.id.ksad_install_tv);
        final AdInfo adInfoM69168eO = C15136e.m69168eO(this.mAdTemplate);
        String strM66361H = C14392d.m66361H(C15136e.m69168eO(this.mAdTemplate));
        if (strM66361H.equals("")) {
            strM66361H = this.mContext.getString(C14385R.string.ksad_install_tips, C15132a.m68792aB(adInfoM69168eO));
        }
        textView.setText(strM66361H);
        textView3.setText(C14392d.m66362Hr());
        textView2.setText(C14392d.m66363Hs());
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.sdk.a.a.a.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AlertDialogC14387a.this.dismiss();
                if (AlertDialogC14387a.this.mOnClickListener != null) {
                    AlertDialogC14387a.this.mOnClickListener.onClick(AlertDialogC14387a.this, -2);
                }
            }
        });
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.sdk.a.a.a.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                if (AlertDialogC14387a.this.mOnClickListener != null) {
                    AlertDialogC14387a.this.mOnClickListener.onClick(AlertDialogC14387a.this, -1);
                }
                C15566au.m71032a(C15003a.m68340J(adInfoM69168eO), new C15566au.a() { // from class: com.kwad.sdk.a.a.a.2.1
                    @Override // com.kwad.sdk.utils.C15566au.a
                    /* JADX INFO: renamed from: qD */
                    public final void mo63326qD() {
                        C14552c.m67183l(AlertDialogC14387a.this.mAdTemplate, 1);
                        C14466a.m66742bG(AlertDialogC14387a.this.mAdTemplate);
                    }

                    @Override // com.kwad.sdk.utils.C15566au.a
                    /* JADX INFO: renamed from: d */
                    public final void mo63325d(Throwable th) {
                        C14466a.m66746j(AlertDialogC14387a.this.mAdTemplate, DXError.DX_ERROR_CODE_AST_EVENT_HANDLER_NOT_FOUND, Log.getStackTraceString(th));
                    }
                });
            }
        });
    }

    @Override // com.kwad.components.core.proxy.AbstractAlertDialogC13917g, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        try {
            super.dismiss();
            DialogInterface.OnDismissListener onDismissListener = this.aGS;
            if (onDismissListener != null) {
                onDismissListener.onDismiss(this);
            }
            aGR = null;
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
