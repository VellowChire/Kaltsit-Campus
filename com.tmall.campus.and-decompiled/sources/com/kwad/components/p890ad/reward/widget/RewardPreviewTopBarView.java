package com.kwad.components.p890ad.reward.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.widget.KSFrameLayout;

/* JADX INFO: loaded from: classes5.dex */
public class RewardPreviewTopBarView extends KSFrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: FC */
    private String f57747FC;

    /* JADX INFO: renamed from: FD */
    private String f57748FD;

    /* JADX INFO: renamed from: FE */
    private ProgressBar f57749FE;

    /* JADX INFO: renamed from: FF */
    private TextView f57750FF;

    /* JADX INFO: renamed from: FG */
    private long f57751FG;

    /* JADX INFO: renamed from: FH */
    private long f57752FH;

    /* JADX INFO: renamed from: FI */
    private boolean f57753FI;

    /* JADX INFO: renamed from: FJ */
    private InterfaceC13467a f57754FJ;

    /* JADX INFO: renamed from: cH */
    private ImageView f57755cH;

    /* JADX INFO: renamed from: wU */
    private TextView f57756wU;

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.widget.RewardPreviewTopBarView$a */
    public interface InterfaceC13467a {
        /* JADX INFO: renamed from: H */
        void mo61509H(boolean z);

        /* JADX INFO: renamed from: I */
        void mo61510I(boolean z);
    }

    public RewardPreviewTopBarView(@NonNull Context context) {
        super(context);
        this.f57747FC = " 秒后即可获得奖励";
        this.f57748FD = "恭喜你获得奖励";
        this.f57751FG = -1L;
        this.f57753FI = false;
    }

    public RewardPreviewTopBarView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f57747FC = " 秒后即可获得奖励";
        this.f57748FD = "恭喜你获得奖励";
        this.f57751FG = -1L;
        this.f57753FI = false;
    }

    public RewardPreviewTopBarView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f57747FC = " 秒后即可获得奖励";
        this.f57748FD = "恭喜你获得奖励";
        this.f57751FG = -1L;
        this.f57753FI = false;
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public final void init(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super.init(context, attributeSet);
        View.inflate(getContext(), C14385R.layout.ksad_activity_preview_topbar, this);
        this.f57749FE = (ProgressBar) findViewById(C14385R.id.ksad_preview_topbar_progress);
        this.f57756wU = (TextView) findViewById(C14385R.id.ksad_preview_topbar_reward_tips);
        this.f57750FF = (TextView) findViewById(C14385R.id.ksad_preview_topbar_reward_count);
        ImageView imageView = (ImageView) findViewById(C14385R.id.ksad_preview_topbar_close);
        this.f57755cH = imageView;
        imageView.setVisibility(8);
        this.f57755cH.setOnClickListener(this);
    }

    @MainThread
    public void setRewardTips(String str) {
        TextView textView = this.f57756wU;
        if (textView == null || str == null) {
            return;
        }
        textView.setText(str);
    }

    @MainThread
    public void setCloseBtnDelayShowDuration(long j) {
        this.f57752FH = j;
        if (j <= 0) {
            this.f57755cH.setVisibility(0);
        }
    }

    @MainThread
    public void setTotalCountDuration(long j) {
        this.f57751FG = j;
        this.f57749FE.setMax((int) j);
    }

    public void setTopBarListener(InterfaceC13467a interfaceC13467a) {
        this.f57754FJ = interfaceC13467a;
    }

    @MainThread
    /* JADX INFO: renamed from: v */
    public final void m62189v(long j) {
        int iCeil = (int) Math.ceil(j / 1000.0f);
        TextView textView = this.f57750FF;
        if (textView != null) {
            textView.setText(iCeil + this.f57747FC);
        }
        m62186e(j, this.f57751FG);
        if (this.f57751FG - j >= this.f57752FH && this.f57755cH.getVisibility() != 0) {
            this.f57755cH.setVisibility(0);
        }
        if (iCeil <= 0) {
            m62187f(true, false);
        }
    }

    /* JADX INFO: renamed from: lJ */
    public final boolean m62188lJ() {
        return this.f57753FI;
    }

    @MainThread
    /* JADX INFO: renamed from: f */
    private void m62187f(boolean z, boolean z2) {
        if (!this.f57753FI) {
            this.f57756wU.setVisibility(8);
            this.f57750FF.setText(this.f57748FD);
            InterfaceC13467a interfaceC13467a = this.f57754FJ;
            if (interfaceC13467a != null) {
                interfaceC13467a.mo61510I(false);
            }
        } else {
            this.f57756wU.setVisibility(0);
        }
        this.f57753FI = true;
    }

    @MainThread
    /* JADX INFO: renamed from: e */
    private void m62186e(long j, long j2) {
        this.f57749FE.setProgress((int) (j2 - j));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC13467a interfaceC13467a;
        if (!view.equals(this.f57755cH) || (interfaceC13467a = this.f57754FJ) == null) {
            return;
        }
        interfaceC13467a.mo61509H(this.f57753FI);
    }
}
