package com.kwad.components.core.page;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.components.core.proxy.AbstractC13919i;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.proxy.app.BaseFragmentActivity;
import com.kwad.sdk.service.C15534c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15546aa;
import com.kwad.sdk.utils.C15566au;

/* JADX INFO: renamed from: com.kwad.components.core.page.g */
/* JADX INFO: loaded from: classes5.dex */
public class C13871g extends AbstractC13919i {
    private boolean adF;

    @Override // com.kwad.components.core.proxy.AbstractC13919i
    public String getPageName() {
        return "RequestInstallPermissionImpl";
    }

    @InvokeBy(invokerClass = C15534c.class, methodId = "initComponentProxyForInvoker")
    public static void register() {
        try {
            C15534c.putComponentProxy(BaseFragmentActivity.RequestInstallPermissionActivity.class, C13871g.class);
        } catch (Throwable unused) {
        }
    }

    @Override // com.kwad.components.core.proxy.AbstractC13919i, com.kwad.sdk.api.proxy.IActivityProxy
    public void onCreate(@Nullable Bundle bundle) {
        try {
            super.onCreate(bundle);
            Intent intent = getIntent();
            if (intent == null) {
                finish();
                return;
            }
            boolean booleanExtra = intent.getBooleanExtra("fromNotification", false);
            this.adF = booleanExtra;
            if (booleanExtra) {
                if (C15546aa.m70787dh(getActivity())) {
                    m64316aT(this.adF);
                    return;
                } else {
                    m64318ue();
                    return;
                }
            }
            if (intent.getBooleanExtra("needAllowDialog", false)) {
                m64317ud();
            } else {
                m64318ue();
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: ud */
    private void m64317ud() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle(C14385R.string.ksad_request_install_title);
        builder.setMessage(C14385R.string.ksad_request_install_content);
        builder.setNegativeButton(C14385R.string.ksad_request_install_nagative, new DialogInterface.OnClickListener() { // from class: com.kwad.components.core.page.g.1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                C13871g.this.finish();
            }
        });
        builder.setPositiveButton(C14385R.string.ksad_request_install_positive, new DialogInterface.OnClickListener() { // from class: com.kwad.components.core.page.g.2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                C13871g.this.m64318ue();
            }
        });
        builder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ue */
    public void m64318ue() {
        Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + getActivity().getApplicationInfo().packageName));
        intent.addFlags(TTAdConstant.KEY_CLICK_AREA);
        getActivity().startActivityForResult(intent, 100);
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 100 && i2 == -1) {
            m64316aT(this.adF);
        }
        finish();
    }

    /* JADX INFO: renamed from: aT */
    private void m64316aT(boolean z) {
        Intent intent = getIntent();
        if (z) {
            getActivity().startActivity((Intent) intent.getParcelableExtra("pendingIntent"));
        } else {
            String stringExtra = intent.getStringExtra("filePath");
            if (TextUtils.isEmpty(stringExtra)) {
                return;
            }
            C15566au.m71043hV(stringExtra);
        }
    }
}
