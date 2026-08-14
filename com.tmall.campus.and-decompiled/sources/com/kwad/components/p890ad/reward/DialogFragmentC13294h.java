package com.kwad.components.p890ad.reward;

import android.app.Activity;
import android.app.DialogFragment;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.p1037t.C13970m;
import com.kwad.components.core.proxy.AbstractDialogFragmentC13920j;
import com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c;
import com.kwad.components.core.widget.C14209e;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.components.p890ad.reward.p950l.AbstractC13331a;
import com.kwad.components.p890ad.reward.p950l.p951a.C13332a;
import com.kwad.components.p890ad.reward.p950l.p952b.C13334a;
import com.kwad.components.p890ad.reward.p954n.ViewOnClickListenerC13362j;
import com.kwad.components.p890ad.reward.p954n.ViewOnClickListenerC13365m;
import com.kwad.components.p890ad.reward.widget.RewardTaskStepView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.h */
/* JADX INFO: loaded from: classes5.dex */
public final class DialogFragmentC13294h extends AbstractDialogFragmentC13920j {

    /* JADX INFO: renamed from: tJ */
    private static String f56707tJ = "进阶奖励还差 %s 步到手，\n确认放弃吗？";

    /* JADX INFO: renamed from: tK */
    private static String f56708tK = "再观看%ss可获得基础奖励，\n确认放弃吗？";
    private AdTemplate mAdTemplate;

    /* JADX INFO: renamed from: tI */
    private a f56709tI;

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.h$a */
    public interface a extends InterfaceC14170c {
        /* JADX INFO: renamed from: h */
        void mo61133h(int i, int i2);

        /* JADX INFO: renamed from: ht */
        void mo61134ht();
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.h$b */
    public static class b implements a {
        @Override // com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c
        /* JADX INFO: renamed from: H */
        public void mo61135H(boolean z) {
        }

        @Override // com.kwad.components.p890ad.reward.DialogFragmentC13294h.a
        /* JADX INFO: renamed from: h */
        public void mo61133h(int i, int i2) {
        }

        @Override // com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c
        /* JADX INFO: renamed from: hm */
        public void mo61105hm() {
        }

        @Override // com.kwad.components.p890ad.reward.DialogFragmentC13294h.a
        /* JADX INFO: renamed from: ht */
        public void mo61134ht() {
        }

        @Override // com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c
        /* JADX INFO: renamed from: hu */
        public void mo61136hu() {
        }

        @Override // com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c
        /* JADX INFO: renamed from: hv */
        public void mo61137hv() {
        }
    }

    /* JADX INFO: renamed from: g */
    public static c m61132g(String str, int i) {
        return c.m61146h(str, i);
    }

    /* JADX INFO: renamed from: a */
    public static c m61126a(C13290g c13290g, @Nullable String str) {
        int i;
        AdTemplate adTemplate = c13290g.mAdTemplate;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        C13334a c13334a = c13290g.f56642ti;
        C13332a c13332a = c13290g.f56643tj;
        int i2 = c13290g.f56644tk;
        boolean zM69193n = C15136e.m69193n(adTemplate, C13256b.m60913l(C15136e.m69168eO(adTemplate)));
        int i3 = 0;
        if (zM69193n || C15136e.m69156S(adTemplate)) {
            int iM68823ag = (int) C15132a.m68823ag(adInfoM69168eO);
            int iM68776N = C15132a.m68776N(adInfoM69168eO);
            if (iM68823ag > iM68776N) {
                iM68823ag = iM68776N;
            }
            long playDuration = c13290g.f56633sz.getPlayDuration();
            if (playDuration < (iM68823ag * 1000) - 800 && (i = (int) (iM68823ag - ((playDuration / 1000.0f) + 0.5f))) >= 0) {
                i3 = i;
            }
        }
        if (zM69193n && c13334a != null) {
            return c.m61142a(c13334a, adTemplate, String.valueOf(i3));
        }
        if (C15136e.m69156S(adTemplate) && c13332a != null) {
            return c.m61141a(c13332a, adTemplate, String.valueOf(i3));
        }
        if (C13256b.m60911j(adInfoM69168eO)) {
            return c.m61147i(adInfoM69168eO);
        }
        if (C15132a.m68943cq(adInfoM69168eO) == 1 && C13256b.m60905hV() == 1) {
            return c.m61143a(adInfoM69168eO, i2);
        }
        if (adTemplate.isNativeRewardPreview) {
            return c.m61146h(str, i2);
        }
        if (C15132a.m68925cY(adInfoM69168eO)) {
            return c.m61144c(adTemplate, i2);
        }
        if (C15132a.m68914cN(adTemplate)) {
            return c.m61145d(adTemplate, i2);
        }
        if (C13256b.m60899hP() == 1) {
            return c.m61148q(i2);
        }
        return c.m61138F(str);
    }

    /* JADX INFO: renamed from: a */
    public static DialogFragmentC13294h m61127a(Activity activity, AdTemplate adTemplate, c cVar, a aVar) {
        DialogFragmentC13294h dialogFragmentC13294h = new DialogFragmentC13294h();
        Bundle bundle = new Bundle();
        bundle.putString("key_params_json", cVar.toJson().toString());
        bundle.putString("key_template_json", adTemplate.toJson().toString());
        dialogFragmentC13294h.setArguments(bundle);
        dialogFragmentC13294h.m61128a(aVar);
        dialogFragmentC13294h.show(activity.getFragmentManager(), "videoCloseDialog");
        return dialogFragmentC13294h;
    }

    /* JADX INFO: renamed from: a */
    private void m61128a(a aVar) {
        this.f56709tI = aVar;
    }

    @Override // com.kwad.components.core.proxy.AbstractDialogFragmentC13920j
    @Nullable
    /* JADX INFO: renamed from: a */
    public final View mo60450a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        View viewM61123a;
        Bundle arguments = getArguments();
        String string = arguments.getString("key_params_json");
        try {
            String string2 = arguments.getString("key_template_json");
            AdTemplate adTemplate = new AdTemplate();
            this.mAdTemplate = adTemplate;
            adTemplate.parseJson(new JSONObject(string2));
        } catch (Throwable unused) {
        }
        c cVarM61139G = c.m61139G(string);
        int style = cVarM61139G.getStyle();
        if (style == 1) {
            viewM61123a = m61123a(this, layoutInflater, viewGroup, cVarM61139G, this.mAdTemplate, this.f56709tI);
        } else if (style == 2) {
            viewM61123a = m61129b(this, layoutInflater, viewGroup, cVarM61139G, this.mAdTemplate, this.f56709tI);
        } else if (style == 4) {
            viewM61123a = m61130c(this, layoutInflater, viewGroup, cVarM61139G, this.mAdTemplate, this.f56709tI);
            C13970m.m64723a(new C14209e(), (ViewGroup) viewM61123a);
        } else if (style == 5) {
            ViewOnClickListenerC13362j viewOnClickListenerC13362j = new ViewOnClickListenerC13362j(this, this.mAdTemplate, layoutInflater, viewGroup, this.f56709tI);
            viewOnClickListenerC13362j.m61463a(cVarM61139G);
            viewM61123a = viewOnClickListenerC13362j.mo60933ib();
        } else if (style == 6) {
            viewM61123a = m61124a(this, layoutInflater, viewGroup, cVarM61139G, this.f56709tI);
        } else if (style == 8) {
            ViewOnClickListenerC13365m viewOnClickListenerC13365m = new ViewOnClickListenerC13365m(this, this.mAdTemplate, layoutInflater, viewGroup, this.f56709tI);
            viewOnClickListenerC13365m.m61480a(cVarM61139G);
            viewM61123a = viewOnClickListenerC13365m.mo60933ib();
        } else {
            viewM61123a = m61122a((DialogFragment) this, layoutInflater, viewGroup, cVarM61139G, this.f56709tI);
        }
        getDialog().setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.kwad.components.ad.reward.h.1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return i == 4 && keyEvent.getAction() == 0;
            }
        });
        return viewM61123a;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        Window window = getDialog().getWindow();
        if (window == null) {
            return;
        }
        getDialog().setCanceledOnTouchOutside(false);
        window.setLayout(-1, -1);
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        a aVar = this.f56709tI;
        if (aVar != null) {
            aVar.mo61105hm();
        }
    }

    /* JADX INFO: renamed from: a */
    private static View m61122a(final DialogFragment dialogFragment, LayoutInflater layoutInflater, ViewGroup viewGroup, c cVar, final a aVar) {
        View viewInflate = layoutInflater.inflate(C14385R.layout.ksad_video_close_dialog, viewGroup, false);
        ((TextView) viewInflate.findViewById(C14385R.id.ksad_title)).setText(cVar.getTitle());
        TextView textView = (TextView) viewInflate.findViewById(C14385R.id.ksad_close_btn);
        TextView textView2 = (TextView) viewInflate.findViewById(C14385R.id.ksad_continue_btn);
        textView.setText(cVar.m61153hw());
        textView2.setText(cVar.m61154hx());
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.reward.h.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialogFragment.dismiss();
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo61135H(false);
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.reward.h.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialogFragment.dismiss();
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo61137hv();
                }
            }
        });
        return viewInflate;
    }

    /* JADX INFO: renamed from: a */
    private View m61124a(final DialogFragmentC13294h dialogFragmentC13294h, LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, c cVar, final a aVar) {
        View viewInflate = layoutInflater.inflate(C14385R.layout.ksad_video_close_extend_dialog, viewGroup, false);
        ((TextView) viewInflate.findViewById(C14385R.id.ksad_reward_close_extend_dialog_play_time_tips)).setText(m61131f(viewInflate.getContext(), cVar.f56737tW));
        TextView textView = (TextView) viewInflate.findViewById(C14385R.id.ksad_reward_close_extend_dialog_btn_deny);
        TextView textView2 = (TextView) viewInflate.findViewById(C14385R.id.ksad_reward_close_extend_dialog_btn_continue);
        textView.setText(cVar.m61153hw());
        textView2.setText(cVar.m61154hx());
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.reward.h.5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialogFragmentC13294h.dismiss();
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo61135H(false);
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.reward.h.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialogFragmentC13294h.dismiss();
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo61137hv();
                }
            }
        });
        return viewInflate;
    }

    /* JADX INFO: renamed from: f */
    private static SpannableString m61131f(Context context, String str) {
        SpannableString spannableString = new SpannableString("再看" + str + "秒，即可获得奖励");
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(C14445a.getColor(context, C14385R.color.ksad_reward_main_color));
        ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(C14445a.getColor(context, C14385R.color.ksad_reward_main_color));
        StyleSpan styleSpan = new StyleSpan(1);
        int length = spannableString.length();
        spannableString.setSpan(foregroundColorSpan, 2, length - 7, 34);
        spannableString.setSpan(foregroundColorSpan2, length - 2, length, 34);
        spannableString.setSpan(styleSpan, 0, length, 34);
        return spannableString;
    }

    /* JADX INFO: renamed from: a */
    private static View m61125a(AbstractC13331a abstractC13331a, final DialogFragment dialogFragment, LayoutInflater layoutInflater, ViewGroup viewGroup, c cVar, AdTemplate adTemplate, final a aVar) {
        String str;
        int i;
        View viewInflate = layoutInflater.inflate(C14385R.layout.ksad_reward_task_launch_app_dialog, viewGroup, false);
        if (abstractC13331a instanceof C13334a) {
            C13334a.m61241a((C13334a) abstractC13331a, viewInflate.getContext(), adTemplate);
        }
        ((RewardTaskStepView) viewInflate.findViewById(C14385R.id.ksad_reward_task_dialog_steps)).m62196a(abstractC13331a.mo61230kW(), cVar.f56733tS);
        KSImageLoader.loadAppIcon((ImageView) viewInflate.findViewById(C14385R.id.ksad_reward_task_dialog_icon), cVar.m61149hA(), adTemplate, 12);
        TextView textView = (TextView) viewInflate.findViewById(C14385R.id.ksad_reward_task_dialog_abandon);
        TextView textView2 = (TextView) viewInflate.findViewById(C14385R.id.ksad_reward_task_dialog_continue);
        TextView textView3 = (TextView) viewInflate.findViewById(C14385R.id.ksad_reward_task_dialog_title);
        StringBuilder sb = new StringBuilder();
        sb.append(abstractC13331a.mo61231kX());
        String string = sb.toString();
        String str2 = cVar.f56733tS;
        boolean zEquals = "0".equals(str2);
        if (zEquals) {
            str = String.format(f56707tJ, string);
        } else {
            str = String.format(f56708tK, str2);
        }
        int iIndexOf = zEquals ? str.indexOf(string) : str.indexOf(str2);
        if (iIndexOf < 0) {
            textView3.setText(str);
        } else {
            if (zEquals) {
                i = iIndexOf + 1;
            } else {
                i = str2.length() > 1 ? iIndexOf + 3 : iIndexOf + 2;
            }
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(viewInflate.getContext().getResources().getColor(C14385R.color.ksad_reward_main_color));
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(foregroundColorSpan, iIndexOf, i, 17);
            textView3.setText(spannableString);
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.reward.h.7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialogFragment.dismiss();
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo61135H(false);
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.reward.h.8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialogFragment.dismiss();
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo61137hv();
                }
            }
        });
        return viewInflate;
    }

    /* JADX INFO: renamed from: a */
    private static View m61123a(DialogFragment dialogFragment, LayoutInflater layoutInflater, ViewGroup viewGroup, c cVar, AdTemplate adTemplate, a aVar) {
        return m61125a(cVar.m61155hy(), dialogFragment, layoutInflater, viewGroup, cVar, adTemplate, aVar);
    }

    /* JADX INFO: renamed from: b */
    private static View m61129b(DialogFragment dialogFragment, LayoutInflater layoutInflater, ViewGroup viewGroup, c cVar, AdTemplate adTemplate, a aVar) {
        return m61125a(cVar.m61156hz(), dialogFragment, layoutInflater, viewGroup, cVar, adTemplate, aVar);
    }

    /* JADX INFO: renamed from: c */
    private static View m61130c(final DialogFragment dialogFragment, LayoutInflater layoutInflater, ViewGroup viewGroup, c cVar, AdTemplate adTemplate, final a aVar) {
        View viewInflate = layoutInflater.inflate(C14385R.layout.ksad_reward_order_dialog, viewGroup, false);
        KSImageLoader.loadImage((KSCornerImageView) viewInflate.findViewById(C14385R.id.ksad_reward_order_dialog_icon), cVar.f56734tT, adTemplate);
        ((TextView) viewInflate.findViewById(C14385R.id.ksad_reward_order_dialog_desc)).setText(cVar.getTitle());
        viewInflate.findViewById(C14385R.id.ksad_reward_order_dialog_btn_close).setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.reward.h.9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialogFragment.dismiss();
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo61137hv();
                }
            }
        });
        viewInflate.findViewById(C14385R.id.ksad_reward_order_dialog_btn_view_detail).setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.reward.h.10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo61134ht();
                }
            }
        });
        viewInflate.findViewById(C14385R.id.ksad_reward_order_dialog_btn_deny).setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.reward.h.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialogFragment.dismiss();
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo61135H(false);
                }
            }
        });
        return viewInflate;
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.h$c */
    @KsJson
    public static class c extends C15131a {
        public int style;

        /* JADX INFO: renamed from: tP */
        public String f56730tP;

        /* JADX INFO: renamed from: tQ */
        public String f56731tQ;

        /* JADX INFO: renamed from: tR */
        public String f56732tR;

        /* JADX INFO: renamed from: tS */
        public String f56733tS;

        /* JADX INFO: renamed from: tT */
        public String f56734tT;

        /* JADX INFO: renamed from: tU */
        public String f56735tU;

        /* JADX INFO: renamed from: tV */
        public String f56736tV;

        /* JADX INFO: renamed from: tW */
        public String f56737tW;

        /* JADX INFO: renamed from: ti */
        public C13334a f56738ti;
        public String title;

        /* JADX INFO: renamed from: tj */
        public C13332a f56739tj;

        private c() {
        }

        /* JADX INFO: renamed from: F */
        public static c m61138F(String str) {
            c cVar = new c();
            cVar.style = 0;
            cVar.title = str;
            cVar.f56730tP = "关闭广告";
            cVar.f56731tQ = "继续观看";
            return cVar;
        }

        /* JADX INFO: renamed from: q */
        public static c m61148q(long j) {
            c cVar = new c();
            cVar.style = 6;
            cVar.f56730tP = "残忍离开";
            cVar.f56731tQ = "留下看看";
            if (j > 0) {
                cVar.m61140H(String.valueOf(j));
            } else {
                cVar.m61140H(null);
            }
            return cVar;
        }

        /* JADX INFO: renamed from: c */
        public static c m61144c(AdTemplate adTemplate, long j) {
            AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
            c cVar = new c();
            cVar.style = 8;
            cVar.f56734tT = C15132a.m68948cv(adInfoM69168eO);
            cVar.title = String.format("再看%s秒，可获得奖励", Long.valueOf(j));
            cVar.f56735tU = C15132a.m68945cs(adInfoM69168eO);
            cVar.f56736tV = C15132a.m68791aA(adInfoM69168eO);
            cVar.f56730tP = "放弃奖励";
            cVar.f56731tQ = "继续观看";
            cVar.f56732tR = C15132a.m68801aK(C15136e.m69168eO(adTemplate));
            return cVar;
        }

        /* JADX INFO: renamed from: d */
        public static c m61145d(AdTemplate adTemplate, long j) {
            AdMatrixInfo.MerchantLiveReservationInfo merchantLiveReservationInfoM69035dU = C15133b.m69035dU(adTemplate);
            c cVar = new c();
            cVar.style = 8;
            cVar.f56734tT = merchantLiveReservationInfoM69035dU.userHeadUrl;
            cVar.title = String.format("再看%s秒，可获得奖励", Long.valueOf(j));
            cVar.f56735tU = merchantLiveReservationInfoM69035dU.title;
            cVar.f56730tP = "放弃奖励";
            cVar.f56731tQ = "继续观看";
            cVar.f56732tR = C15132a.m68801aK(C15136e.m69168eO(adTemplate));
            return cVar;
        }

        /* JADX INFO: renamed from: h */
        public static c m61146h(String str, int i) {
            c cVar = new c();
            cVar.style = 6;
            cVar.title = str;
            cVar.f56730tP = "残忍离开";
            cVar.f56731tQ = "留下看看";
            if (i > 0) {
                cVar.f56737tW = String.valueOf(i);
            }
            return cVar;
        }

        /* JADX INFO: renamed from: a */
        public static c m61142a(C13334a c13334a, AdTemplate adTemplate, String str) {
            c cVar = new c();
            cVar.style = 1;
            cVar.f56738ti = c13334a;
            cVar.f56733tS = str;
            cVar.f56734tT = C15132a.m68948cv(C15136e.m69168eO(adTemplate));
            return cVar;
        }

        /* JADX INFO: renamed from: a */
        public static c m61141a(C13332a c13332a, AdTemplate adTemplate, String str) {
            c cVar = new c();
            cVar.style = 2;
            cVar.f56739tj = c13332a;
            cVar.f56733tS = str;
            cVar.f56734tT = C15132a.m68948cv(C15136e.m69168eO(adTemplate));
            return cVar;
        }

        /* JADX INFO: renamed from: i */
        public static c m61147i(AdInfo adInfo) {
            c cVar = new c();
            cVar.style = 4;
            AdProductInfo adProductInfoM68963dc = C15132a.m68963dc(adInfo);
            cVar.title = C15132a.m68791aA(adInfo);
            cVar.f56734tT = adProductInfoM68963dc.getIcon();
            return cVar;
        }

        /* JADX INFO: renamed from: a */
        public static c m61143a(AdInfo adInfo, long j) {
            c cVar = new c();
            cVar.style = 5;
            AdProductInfo adProductInfoM68963dc = C15132a.m68963dc(adInfo);
            cVar.f56735tU = C15132a.m68791aA(adInfo);
            String name = adProductInfoM68963dc.getName();
            cVar.title = name;
            if (TextUtils.isEmpty(name)) {
                cVar.title = C15132a.m68794aD(adInfo);
            }
            cVar.f56734tT = adProductInfoM68963dc.getIcon();
            if (j > 0) {
                cVar.m61140H(String.valueOf(j));
            } else {
                cVar.m61140H(null);
            }
            return cVar;
        }

        /* JADX INFO: renamed from: G */
        public static c m61139G(String str) {
            c cVar = new c();
            try {
                cVar.parseJson(new JSONObject(str));
            } catch (JSONException unused) {
            }
            return cVar;
        }

        public final int getStyle() {
            return this.style;
        }

        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: hw */
        public final String m61153hw() {
            if (TextUtils.isEmpty(this.f56730tP)) {
                return "关闭广告";
            }
            return this.f56730tP;
        }

        /* JADX INFO: renamed from: hx */
        public final String m61154hx() {
            if (TextUtils.isEmpty(this.f56731tQ)) {
                return "继续观看";
            }
            return this.f56731tQ;
        }

        /* JADX INFO: renamed from: hy */
        public final C13334a m61155hy() {
            return this.f56738ti;
        }

        /* JADX INFO: renamed from: hz */
        public final C13332a m61156hz() {
            return this.f56739tj;
        }

        /* JADX INFO: renamed from: hA */
        public final String m61149hA() {
            return this.f56734tT;
        }

        /* JADX INFO: renamed from: hB */
        public final String m61150hB() {
            return this.f56735tU;
        }

        /* JADX INFO: renamed from: hC */
        public final String m61151hC() {
            return this.f56736tV;
        }

        /* JADX INFO: renamed from: hD */
        public final String m61152hD() {
            if (TextUtils.isEmpty(this.f56737tW)) {
                return "";
            }
            return String.format("再看%s秒，可获得优惠", this.f56737tW);
        }

        /* JADX INFO: renamed from: H */
        private void m61140H(String str) {
            this.f56737tW = str;
        }

        @Override // com.kwad.sdk.core.response.p1125a.C15131a
        public void afterParseJson(@Nullable JSONObject jSONObject) {
            super.afterParseJson(jSONObject);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("mLaunchAppTask");
            if (jSONObjectOptJSONObject != null) {
                if (this.f56738ti == null) {
                    this.f56738ti = new C13334a();
                }
                this.f56738ti.parseJson(jSONObjectOptJSONObject);
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("mLandPageOpenTask");
            if (jSONObjectOptJSONObject2 != null) {
                if (this.f56739tj == null) {
                    this.f56739tj = new C13332a();
                }
                this.f56739tj.parseJson(jSONObjectOptJSONObject2);
            }
        }

        @Override // com.kwad.sdk.core.response.p1125a.C15131a
        public void afterToJson(JSONObject jSONObject) {
            super.afterToJson(jSONObject);
            C13334a c13334a = this.f56738ti;
            if (c13334a != null) {
                C15548ac.m70816a(jSONObject, "mLaunchAppTask", c13334a);
            }
            C13332a c13332a = this.f56739tj;
            if (c13332a != null) {
                C15548ac.m70816a(jSONObject, "mLandPageOpenTask", c13332a);
            }
        }
    }
}
