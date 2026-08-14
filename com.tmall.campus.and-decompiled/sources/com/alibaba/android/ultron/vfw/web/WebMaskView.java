package com.alibaba.android.ultron.vfw.web;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.ultron.vfw.R$id;
import com.alibaba.android.ultron.vfw.R$layout;
import com.taobao.vessel.VesselView;

/* JADX INFO: loaded from: classes2.dex */
public class WebMaskView extends RelativeLayout {
    public RelativeLayout mRlErrView;
    public RelativeLayout mRlLoading;
    public TextView mTextViewRefresh;
    public VesselView mVesselView;
    public String mWebUrl;

    public VesselView getVesselView() {
        return this.mVesselView;
    }

    public WebMaskView(VesselView vesselView, String str) {
        super(vesselView.getContext());
        init();
        this.mWebUrl = str;
        this.mVesselView = vesselView;
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setTag("WebMaskView");
        this.mVesselView.addView(this);
    }

    public final void loadView() {
        View viewInflate = View.inflate(getContext(), R$layout.ultron_mask_view_state, this);
        if (viewInflate != null) {
            this.mRlLoading = (RelativeLayout) viewInflate.findViewById(R$id.rl_loading);
            this.mRlErrView = (RelativeLayout) viewInflate.findViewById(R$id.rl_err);
            TextView textView = (TextView) viewInflate.findViewById(R$id.mask_view_refresh);
            this.mTextViewRefresh = textView;
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.android.ultron.vfw.web.WebMaskView.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (WebMaskView.this.mVesselView != null) {
                        WebMaskView.this.mVesselView.loadUrl(WebMaskView.this.mWebUrl);
                    }
                }
            });
        }
    }

    public final void init() {
        loadView();
    }

    public void setProgressBarVisible(boolean z) {
        if (z) {
            this.mRlLoading.setVisibility(0);
        } else {
            this.mRlLoading.setVisibility(8);
        }
    }

    public void setErrorTextVisible(boolean z) {
        if (getVisibility() == 8) {
            setVisibility(0);
        }
        if (z) {
            setProgressBarVisible(false);
            this.mRlErrView.setVisibility(0);
        } else {
            this.mRlErrView.setVisibility(8);
        }
    }
}
