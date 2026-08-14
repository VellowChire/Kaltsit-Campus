package com.kwad.components.p890ad.reward.p939b;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.Nullable;
import com.kwad.components.core.proxy.AbstractDialogFragmentC13920j;
import com.kwad.components.p890ad.reward.p939b.ViewOnClickListenerC13258a;
import com.kwad.components.p890ad.reward.p954n.C13370r;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.b.b */
/* JADX INFO: loaded from: classes5.dex */
public final class DialogFragmentC13259b extends AbstractDialogFragmentC13920j implements ViewOnClickListenerC13258a.b {
    private AdTemplate mAdTemplate;

    /* JADX INFO: renamed from: uG */
    private int[] f56538uG;

    /* JADX INFO: renamed from: uW */
    private ViewOnClickListenerC13258a f56539uW;

    /* JADX INFO: renamed from: uX */
    private a f56540uX;

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.b.b$a */
    public interface a {
        /* JADX INFO: renamed from: if */
        void mo60943if();
    }

    /* JADX INFO: renamed from: a */
    public static void m60941a(Activity activity, AdTemplate adTemplate, a aVar, int[] iArr) {
        if (adTemplate == null || activity == null) {
            return;
        }
        String string = adTemplate.toJson().toString();
        Bundle bundle = new Bundle();
        bundle.putString("key_template_json", string);
        bundle.putIntArray("key_end_location", iArr);
        DialogFragmentC13259b dialogFragmentC13259b = new DialogFragmentC13259b();
        dialogFragmentC13259b.m60942a(aVar);
        dialogFragmentC13259b.setArguments(bundle);
        dialogFragmentC13259b.show(activity.getFragmentManager(), "rewardCoupon");
    }

    /* JADX INFO: renamed from: a */
    private void m60942a(a aVar) {
        this.f56540uX = aVar;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (arguments.containsKey("key_template_json")) {
                try {
                    String string = arguments.getString("key_template_json");
                    AdTemplate adTemplate = new AdTemplate();
                    this.mAdTemplate = adTemplate;
                    adTemplate.parseJson(new JSONObject(string));
                } catch (Exception e) {
                    C14994c.printStackTraceOnly(e);
                }
            }
            if (arguments.containsKey("key_end_location")) {
                this.f56538uG = arguments.getIntArray("key_end_location");
            }
        }
    }

    @Override // com.kwad.components.core.proxy.AbstractDialogFragmentC13920j
    /* JADX INFO: renamed from: a */
    public final View mo60450a(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        ViewOnClickListenerC13258a viewOnClickListenerC13258a = new ViewOnClickListenerC13258a(layoutInflater.getContext(), viewGroup, this.f56538uG);
        this.f56539uW = viewOnClickListenerC13258a;
        viewOnClickListenerC13258a.m60931a(this);
        Window window = getDialog().getWindow();
        if (window != null) {
            window.getDecorView().setPadding(0, 0, 0, 0);
            getDialog().setCanceledOnTouchOutside(false);
            window.setLayout(-1, -1);
            window.setDimAmount(0.0f);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        this.f56539uW.m61413b(C13370r.m61501ah(this.mAdTemplate));
        getDialog().setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.kwad.components.ad.reward.b.b.1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return i == 4 && keyEvent.getAction() == 0;
            }
        });
        return this.f56539uW.mo60933ib();
    }

    @Override // com.kwad.components.p890ad.reward.p939b.ViewOnClickListenerC13258a.b
    /* JADX INFO: renamed from: if */
    public final void mo60939if() {
        dismiss();
        a aVar = this.f56540uX;
        if (aVar != null) {
            aVar.mo60943if();
        }
    }

    @Override // com.kwad.components.p890ad.reward.p939b.ViewOnClickListenerC13258a.b
    /* JADX INFO: renamed from: ig */
    public final void mo60940ig() {
        dismiss();
    }
}
