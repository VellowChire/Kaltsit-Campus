package com.kwad.components.p890ad.feed.widget;

import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b;
import com.kwad.components.core.widget.ComplianceTextView;
import com.kwad.components.p890ad.feed.monitor.C13115b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.imageloader.core.assist.FailReason;
import com.kwad.sdk.core.imageloader.core.decode.DecodedResult;
import com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.C15572b;

/* JADX INFO: renamed from: com.kwad.components.ad.feed.widget.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13116a extends AbstractDialogInterfaceOnDismissListenerC14206b<AdResultData, AdTemplate> {

    /* JADX INFO: renamed from: hO */
    private boolean f55431hO;

    /* JADX INFO: renamed from: hP */
    protected long f55432hP;

    /* JADX INFO: renamed from: hQ */
    private float f55433hQ;

    /* JADX INFO: renamed from: hR */
    private float f55434hR;

    /* JADX INFO: renamed from: hS */
    private int f55435hS;

    /* JADX INFO: renamed from: hT */
    private MotionEvent f55436hT;

    /* JADX INFO: renamed from: hU */
    protected SimpleImageLoadingListener f55437hU;

    /* JADX INFO: renamed from: cp */
    public final void m59614cp() {
        if (this.f55431hO) {
            return;
        }
        this.f55431hO = true;
        C13115b.m59594a(this.mAdTemplate, 1, getStayTime());
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f55433hQ = motionEvent.getX();
            this.f55434hR = motionEvent.getY();
            this.f55436hT = MotionEvent.obtain(motionEvent);
            this.f55435hS = 0;
        }
        if (m59612a(motionEvent)) {
            if (!C15572b.m71066a(this.f55436hT, motionEvent, this.mAdTemplate)) {
                return true;
            }
            if (action == 3 && this.f55435hS == 0) {
                motionEvent.setAction(1);
                this.f55435hS = 1;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: a */
    private boolean m59612a(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 1 || !(action != 3 || motionEvent.getX() == 0.0f || motionEvent.getY() == 0.0f)) {
            return Math.abs(motionEvent.getX() - this.f55433hQ) > 20.0f || Math.abs(motionEvent.getY() - this.f55434hR) > 20.0f;
        }
        return false;
    }

    public AbstractC13116a(@NonNull Context context) {
        super(context);
        this.f55435hS = 0;
        this.f55437hU = new SimpleImageLoadingListener() { // from class: com.kwad.components.ad.feed.widget.a.1
            @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
            public final void onLoadingFailed(String str, View view, FailReason failReason) {
                C13115b.m59593a(AbstractC13116a.this.mAdTemplate, 2, 2, str, failReason.toString(), SystemClock.elapsedRealtime() - AbstractC13116a.this.f55432hP);
            }

            @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
            public final void onLoadingComplete(String str, View view, DecodedResult decodedResult) {
                C13115b.m59593a(AbstractC13116a.this.mAdTemplate, 1, 2, str, null, SystemClock.elapsedRealtime() - AbstractC13116a.this.f55432hP);
            }
        };
    }

    /* JADX INFO: renamed from: cq */
    public final void m59615cq() {
        ComplianceTextView complianceTextView = (ComplianceTextView) findViewById(C14385R.id.ksad_compliance_view);
        if (C15132a.m68812aV(this.mAdInfo)) {
            complianceTextView.setVisibility(0);
            complianceTextView.setAdTemplate(this.mAdTemplate);
        } else {
            complianceTextView.setVisibility(8);
        }
    }
}
