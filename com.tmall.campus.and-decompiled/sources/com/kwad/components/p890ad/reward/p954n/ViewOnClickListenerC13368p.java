package com.kwad.components.p890ad.reward.p954n;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.model.AdLiveEndResultData;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.n.p */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13368p extends AbstractC13371s implements View.OnClickListener {

    /* JADX INFO: renamed from: ED */
    private ImageView f57109ED;

    /* JADX INFO: renamed from: EE */
    private TextView f57110EE;

    /* JADX INFO: renamed from: EF */
    private TextView f57111EF;

    /* JADX INFO: renamed from: EG */
    private TextView f57112EG;

    /* JADX INFO: renamed from: EH */
    private TextView f57113EH;

    /* JADX INFO: renamed from: EI */
    private TextView f57114EI;

    /* JADX INFO: renamed from: EJ */
    private TextView f57115EJ;

    /* JADX INFO: renamed from: EK */
    private TextView f57116EK;

    /* JADX INFO: renamed from: uj */
    private C13290g f57117uj;

    public ViewOnClickListenerC13368p(C13290g c13290g) {
        this.f57117uj = c13290g;
    }

    /* JADX INFO: renamed from: j */
    public final void m61499j(ViewGroup viewGroup) {
        if (this.f57117uj.mContext.getResources().getConfiguration().orientation == 2) {
            super.m61503a(viewGroup, C14385R.id.ksad_reward_origin_live_end_page_stub_landscape, C14385R.id.ksad_live_end_page_layout_root_landscape);
        } else {
            super.m61503a(viewGroup, C14385R.id.ksad_reward_origin_live_end_page_stub, C14385R.id.ksad_live_end_page_layout_root);
        }
        initView();
    }

    private void initView() {
        if (this.f57118wT == null) {
            return;
        }
        if (this.f57117uj.mContext.getResources().getConfiguration().orientation == 2) {
            this.f57109ED = (ImageView) this.f57118wT.findViewById(C14385R.id.ksad_live_end_page_author_icon_landscape);
            this.f57110EE = (TextView) this.f57118wT.findViewById(C14385R.id.ksad_author_name_txt_landscape);
            this.f57111EF = (TextView) this.f57118wT.findViewById(C14385R.id.ksad_live_end_detail_watch_person_count_landscape);
            this.f57112EG = (TextView) this.f57118wT.findViewById(C14385R.id.ksad_live_end_detail_like_person_count_landscape);
            this.f57113EH = (TextView) this.f57118wT.findViewById(C14385R.id.ksad_live_end_detail_watch_time_landscape);
            this.f57114EI = (TextView) this.f57118wT.findViewById(C14385R.id.ksad_live_end_bottom_title_landscape);
            this.f57115EJ = (TextView) this.f57118wT.findViewById(C14385R.id.ksad_live_end_bottom_action_btn_landscape);
            this.f57116EK = (TextView) this.f57118wT.findViewById(C14385R.id.ksad_live_end_bottom_des_btn_landscape);
        } else {
            this.f57109ED = (ImageView) this.f57118wT.findViewById(C14385R.id.ksad_live_end_page_author_icon);
            this.f57110EE = (TextView) this.f57118wT.findViewById(C14385R.id.ksad_author_name_txt);
            this.f57111EF = (TextView) this.f57118wT.findViewById(C14385R.id.ksad_live_end_detail_watch_person_count);
            this.f57112EG = (TextView) this.f57118wT.findViewById(C14385R.id.ksad_live_end_detail_like_person_count);
            this.f57113EH = (TextView) this.f57118wT.findViewById(C14385R.id.ksad_live_end_detail_watch_time);
            this.f57114EI = (TextView) this.f57118wT.findViewById(C14385R.id.ksad_live_end_bottom_title);
            this.f57115EJ = (TextView) this.f57118wT.findViewById(C14385R.id.ksad_live_end_bottom_action_btn);
            this.f57116EK = (TextView) this.f57118wT.findViewById(C14385R.id.ksad_live_end_bottom_des_btn);
        }
        this.f57115EJ.setOnClickListener(this);
        this.f57116EK.setOnClickListener(this);
    }

    @Override // com.kwad.components.p890ad.reward.p954n.AbstractC13356d
    /* JADX INFO: renamed from: a */
    public final void mo60932a(C13370r c13370r) {
        super.mo60932a(c13370r);
        m61495n(c13370r.getAdTemplate());
    }

    /* JADX INFO: renamed from: n */
    private void m61495n(AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        KSImageLoader.loadCircleIcon(this.f57109ED, C15132a.m68948cv(adInfoM69168eO), this.f57109ED.getResources().getDrawable(C14385R.drawable.ksad_ic_default_user_avatar));
        this.f57110EE.setText(C15132a.m68945cs(adInfoM69168eO));
    }

    /* JADX INFO: renamed from: u */
    private static String m61496u(long j) {
        long j2 = (j / C12930bg.f54279s) % 24;
        long j3 = (j / 60000) % 60;
        long j4 = (j / 1000) % 60;
        if (j2 > 0) {
            return String.format("%02d:%02d:%02d", Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4));
        }
        return String.format("%02d:%02d", Long.valueOf(j3), Long.valueOf(j4));
    }

    /* JADX INFO: renamed from: a */
    public final void m61497a(C13290g c13290g, AdLiveEndResultData.AdLivePushEndInfo adLivePushEndInfo, long j) {
        this.f57112EG.setText(adLivePushEndInfo.mDisplayLikeUserCount);
        this.f57113EH.setText(m61496u(adLivePushEndInfo.mLiveDuration));
        this.f57111EF.setText(adLivePushEndInfo.mDisplayWatchingUserCount);
        if (c13290g.f56619sO) {
            String str = String.format("再停留%s秒，即可获得奖励", Integer.valueOf((int) (Math.max(C15132a.m68827ak(C15136e.m69168eO(c13290g.mAdTemplate)) - j, 0L) / 1000)));
            SpannableString spannableString = new SpannableString(str);
            int color = mo60933ib().getResources().getColor(C14385R.color.ksad_reward_main_color);
            spannableString.setSpan(new ForegroundColorSpan(color), 3, 6, 18);
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(color);
            int length = str.length();
            spannableString.setSpan(foregroundColorSpan, length - 2, length, 18);
            this.f57114EI.setText(spannableString);
            return;
        }
        this.f57114EI.setText("内容很精彩，不要错过哦");
    }

    /* JADX INFO: renamed from: at */
    public final void m61498at(int i) {
        TextView textView = this.f57114EI;
        if (textView != null) {
            if (i > 0) {
                if (this.f57117uj.f56619sO) {
                    String str = String.format("再停留%s秒，即可获得奖励", Integer.valueOf(i));
                    SpannableString spannableString = new SpannableString(str);
                    int color = mo60933ib().getResources().getColor(C14385R.color.ksad_reward_main_color);
                    spannableString.setSpan(new ForegroundColorSpan(color), 3, 6, 18);
                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(color);
                    int length = str.length();
                    spannableString.setSpan(foregroundColorSpan, length - 2, length, 18);
                    this.f57114EI.setText(spannableString);
                    return;
                }
                textView.setText("已获得奖励");
                return;
            }
            textView.setText("已获得奖励");
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C14554b c14554b = new C14554b();
        c14554b.m67238el(24);
        if (view.equals(this.f57115EJ)) {
            this.f57117uj.m61048a(2, view.getContext(), 38, 1, 0L, false, c14554b);
        } else if (view.equals(this.f57116EK)) {
            this.f57117uj.m61048a(2, view.getContext(), 37, 1, 0L, false, c14554b);
        }
    }
}
