package com.byazt.p446is;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.byazt.p265ar.C7040fo;
import com.byazt.p265ar.C7043mj;
import com.byazt.p633ro.C9786a;
import com.byazt.p641rw.InterfaceC9850vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p758wy.DynamicBaseWidget;
import com.byazt.p797yu.WriggleGuideAnimationView;
import com.byazt.p823zt.C11201y;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.is.tn */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_MASTER_CLOCK_BY_PTS, 86})
public class C8418tn implements InterfaceC8415mj<WriggleGuideAnimationView> {

    /* JADX INFO: renamed from: a */
    public WriggleGuideAnimationView f37040a;

    /* JADX INFO: renamed from: dt */
    public DynamicBaseWidget f37041dt;

    /* JADX INFO: renamed from: i */
    public C7043mj f37042i;

    /* JADX INFO: renamed from: mj */
    public C7040fo f37043mj;

    /* JADX INFO: renamed from: t */
    public Context f37044t;

    /* JADX INFO: renamed from: vf */
    public int f37045vf;

    /* JADX INFO: renamed from: w */
    public String f37046w;

    /* JADX INFO: renamed from: y */
    public boolean f37047y;

    public C8418tn(Context context, DynamicBaseWidget dynamicBaseWidget, C7043mj c7043mj, String str, C7040fo c7040fo, boolean z, int i) {
        this.f37044t = context;
        this.f37041dt = dynamicBaseWidget;
        this.f37042i = c7043mj;
        this.f37046w = str;
        this.f37043mj = c7040fo;
        this.f37047y = z;
        this.f37045vf = i;
        m38511i();
    }

    /* JADX INFO: renamed from: i */
    private void m38511i() {
        int iM27175sh = this.f37042i.m27175sh();
        final InterfaceC9850vf dynamicClickListener = this.f37041dt.getDynamicClickListener();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("convertActionType", 2);
            dynamicClickListener.mo39736vf(jSONObject);
        } catch (Throwable unused) {
        }
        if ("18".equals(this.f37046w)) {
            Context context = this.f37044t;
            WriggleGuideAnimationView wriggleGuideAnimationView = new WriggleGuideAnimationView(context, C9786a.m47167g(context), this.f37043mj, this.f37047y, this.f37045vf);
            this.f37040a = wriggleGuideAnimationView;
            if (wriggleGuideAnimationView.getWriggleLayout() != null) {
                this.f37040a.getWriggleLayout().setOnClickListener((View.OnClickListener) dynamicClickListener);
            }
            if (this.f37040a.getTopTextView() != null) {
                if (TextUtils.isEmpty(this.f37042i.m27191yf())) {
                    this.f37040a.getTopTextView().setText("扭动手机 或 点击图标");
                } else {
                    this.f37040a.getTopTextView().setText(this.f37042i.m27191yf());
                }
            }
        } else {
            Context context2 = this.f37044t;
            this.f37040a = new WriggleGuideAnimationView(context2, C9786a.m47167g(context2), this.f37043mj, this.f37047y, this.f37045vf);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        this.f37040a.setTranslationY(-((int) C11201y.m54956vf(this.f37044t, iM27175sh)));
        this.f37040a.setLayoutParams(layoutParams);
        this.f37040a.setShakeText(this.f37042i.m27151jr());
        this.f37040a.setClipChildren(false);
        final View wriggleProgressIv = this.f37040a.getWriggleProgressIv();
        this.f37040a.setOnShakeViewListener(new WriggleGuideAnimationView.InterfaceC10998vf() { // from class: com.byazt.is.tn.1
            @Override // com.byazt.p797yu.WriggleGuideAnimationView.InterfaceC10998vf
            /* JADX INFO: renamed from: vf */
            public void mo38514vf() {
                if (wriggleProgressIv != null) {
                    if (C8418tn.this.f37040a != null) {
                        C8418tn.this.f37040a.setOnClickListener((View.OnClickListener) dynamicClickListener);
                        C8418tn.this.f37040a.performClick();
                    }
                    if (C8418tn.this.f37042i == null || !C8418tn.this.f37042i.m27180u()) {
                        return;
                    }
                    C8418tn.this.f37040a.setOnClickListener(null);
                }
            }
        });
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: vf */
    public void mo38492vf() {
        this.f37040a.m53712vf();
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: a */
    public void mo38489a() {
        this.f37040a.clearAnimation();
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: dt, reason: merged with bridge method [inline-methods] */
    public WriggleGuideAnimationView mo38491t() {
        return this.f37040a;
    }
}
