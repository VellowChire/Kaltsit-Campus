package com.byazt.p758wy;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import com.byazt.p265ar.C7047y;
import com.byazt.p395gq.C8046dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p777xt.C10839z;
import com.byazt.p797yu.AnimationText;
import com.byazt.p823zt.C11201y;
import com.bykv.p828vk.component.ttvideo.player.MediaFormat;
import java.text.DecimalFormat;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 1138})
public class DynamicTextView extends DynamicBaseWidgetImp {
    public DynamicTextView(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
        this.f48230y += 6;
        if (this.f48221l.m27125ab()) {
            AnimationText animationText = new AnimationText(context, this.f48221l.m27160mj(), this.f48221l.m27148i(), 1, this.f48221l.m27190y());
            this.f48222lg = animationText;
            animationText.setMaxLines(1);
        } else {
            TextView textView = new TextView(context);
            this.f48222lg = textView;
            textView.setIncludeFontPadding(false);
        }
        this.f48222lg.setTag(Integer.valueOf(getClickArea()));
        addView(this.f48222lg, getWidgetLayoutParams());
    }

    @Override // com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.InterfaceC10624dt
    /* JADX INFO: renamed from: y */
    public boolean mo51708y() {
        int i;
        double d;
        super.mo51708y();
        if (TextUtils.isEmpty(getText())) {
            this.f48222lg.setVisibility(4);
            return true;
        }
        if (this.f48221l.m27125ab()) {
            m51729z();
            return true;
        }
        ((TextView) this.f48222lg).setText(this.f48221l.m27185w());
        ((TextView) this.f48222lg).setTextDirection(5);
        this.f48222lg.setTextAlignment(this.f48221l.m27190y());
        ((TextView) this.f48222lg).setTextColor(this.f48221l.m27160mj());
        ((TextView) this.f48222lg).setTextSize(this.f48221l.m27148i());
        if (!this.f48221l.m27130cp()) {
            ((TextView) this.f48222lg).setMaxLines(1);
            ((TextView) this.f48222lg).setGravity(17);
            ((TextView) this.f48222lg).setEllipsize(TextUtils.TruncateAt.END);
        } else {
            int iM27169p = this.f48221l.m27169p();
            if (iM27169p > 0) {
                ((TextView) this.f48222lg).setLines(iM27169p);
                ((TextView) this.f48222lg).setEllipsize(TextUtils.TruncateAt.END);
            }
        }
        C7047y c7047y = this.f48220ju;
        if (c7047y != null && c7047y.m27459fo() != null) {
            if (C8046dt.m36050vf() && m51728g() && (TextUtils.equals(this.f48220ju.m27459fo().getType(), "text_star") || TextUtils.equals(this.f48220ju.m27459fo().getType(), "score-count") || TextUtils.equals(this.f48220ju.m27459fo().getType(), "score-count-type-1") || TextUtils.equals(this.f48220ju.m27459fo().getType(), "score-count-type-2"))) {
                setVisibility(8);
                return true;
            }
            if (TextUtils.equals(this.f48220ju.m27459fo().getType(), "score-count") || TextUtils.equals(this.f48220ju.m27459fo().getType(), "score-count-type-2")) {
                try {
                    try {
                        i = Integer.parseInt(getText());
                    } catch (NumberFormatException unused) {
                        i = -1;
                    }
                    if (i < 0) {
                        if (C8046dt.m36050vf()) {
                            setVisibility(8);
                            return true;
                        }
                        this.f48222lg.setVisibility(0);
                    }
                    if (TextUtils.equals(this.f48220ju.m27459fo().getType(), "score-count-type-2")) {
                        ((TextView) this.f48222lg).setText(String.format(new DecimalFormat("(###,###,###)").format(i), Integer.valueOf(i)));
                        ((TextView) this.f48222lg).setGravity(17);
                        return true;
                    }
                    m51730vf((TextView) this.f48222lg, i);
                } catch (Exception unused2) {
                }
            } else if (TextUtils.equals(this.f48220ju.m27459fo().getType(), "text_star")) {
                try {
                    d = Double.parseDouble(getText());
                } catch (Exception e) {
                    C8826qa.m41125dt("DynamicStarView applyNativeStyle", e.toString());
                    d = -1.0d;
                }
                if (d < 0.0d || d > 5.0d) {
                    if (C8046dt.m36050vf()) {
                        setVisibility(8);
                        return true;
                    }
                    this.f48222lg.setVisibility(0);
                }
                ((TextView) this.f48222lg).setIncludeFontPadding(false);
                ((TextView) this.f48222lg).setText(String.format("%.1f", Double.valueOf(d)));
            } else if (TextUtils.equals("privacy-detail", this.f48220ju.m27459fo().getType())) {
                ((TextView) this.f48222lg).setText("功能 | 权限 | 隐私");
            } else if (TextUtils.equals(this.f48220ju.m27459fo().getType(), "development-name")) {
                ((TextView) this.f48222lg).setText("开发者：" + getText());
            } else if (TextUtils.equals(this.f48220ju.m27459fo().getType(), "app-version")) {
                ((TextView) this.f48222lg).setText("版本号：V" + getText());
            } else {
                ((TextView) this.f48222lg).setText(getText());
            }
            this.f48222lg.setTextAlignment(this.f48221l.m27190y());
            ((TextView) this.f48222lg).setGravity(this.f48221l.m27142g());
            if (C8046dt.m36050vf()) {
                m51727fo();
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    private boolean m51728g() {
        DynamicRootView dynamicRootView = this.f48217h;
        return (dynamicRootView == null || dynamicRootView.getRenderRequest() == null || this.f48217h.getRenderRequest().m52003l() == 4) ? false : true;
    }

    /* JADX INFO: renamed from: fo */
    private void m51727fo() {
        int iM54956vf;
        if (TextUtils.equals(this.f48220ju.m27459fo().getType(), "source") || TextUtils.equals(this.f48220ju.m27459fo().getType(), "title") || TextUtils.equals(this.f48220ju.m27459fo().getType(), "text_star")) {
            int[] iArrM52968a = C10839z.m52968a(this.f48221l.m27185w(), this.f48221l.m27148i(), true);
            int iM54956vf2 = (int) C11201y.m54956vf(getContext(), this.f48221l.m27124a());
            int iM54956vf3 = (int) C11201y.m54956vf(getContext(), this.f48221l.m27176t());
            int iM54956vf4 = (int) C11201y.m54956vf(getContext(), this.f48221l.m27136dt());
            int iM54956vf5 = (int) C11201y.m54956vf(getContext(), this.f48221l.m27182vf());
            int iMin = Math.min(iM54956vf2, iM54956vf5);
            if (TextUtils.equals(this.f48220ju.m27459fo().getType(), "source") && (iM54956vf = ((this.f48230y - ((int) C11201y.m54956vf(getContext(), this.f48221l.m27148i()))) - iM54956vf2) - iM54956vf5) > 1 && iM54956vf <= iMin * 2) {
                int i = iM54956vf / 2;
                this.f48222lg.setPadding(iM54956vf3, iM54956vf2 - i, iM54956vf4, iM54956vf5 - (iM54956vf - i));
                return;
            }
            int i2 = (((iArrM52968a[1] + iM54956vf2) + iM54956vf5) - this.f48230y) - 2;
            if (i2 <= 1) {
                return;
            }
            if (i2 <= iMin * 2) {
                int i3 = i2 / 2;
                this.f48222lg.setPadding(iM54956vf3, iM54956vf2 - i3, iM54956vf4, iM54956vf5 - (i2 - i3));
            } else if (i2 > iM54956vf2 + iM54956vf5) {
                final int i4 = (i2 - iM54956vf2) - iM54956vf5;
                this.f48222lg.setPadding(iM54956vf3, 0, iM54956vf4, 0);
                if (i4 <= ((int) C11201y.m54956vf(getContext(), 1.0f)) + 1) {
                    ((TextView) this.f48222lg).setTextSize(this.f48221l.m27148i() - 1.0f);
                } else if (i4 <= (((int) C11201y.m54956vf(getContext(), 1.0f)) + 1) * 2) {
                    ((TextView) this.f48222lg).setTextSize(this.f48221l.m27148i() - 2.0f);
                } else {
                    post(new Runnable() { // from class: com.byazt.wy.DynamicTextView.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ViewGroup.LayoutParams layoutParams = DynamicTextView.this.f48222lg.getLayoutParams();
                                DynamicTextView dynamicTextView = DynamicTextView.this;
                                layoutParams.height = dynamicTextView.f48230y + i4;
                                dynamicTextView.f48222lg.setLayoutParams(layoutParams);
                                DynamicTextView.this.f48222lg.setTranslationY(-i4);
                                ((ViewGroup) DynamicTextView.this.f48222lg.getParent()).setClipChildren(false);
                                ((ViewGroup) DynamicTextView.this.f48222lg.getParent().getParent()).setClipChildren(false);
                            } catch (Throwable unused) {
                            }
                        }
                    });
                }
            } else if (iM54956vf2 > iM54956vf5) {
                this.f48222lg.setPadding(iM54956vf3, iM54956vf2 - (i2 - iMin), iM54956vf4, iM54956vf5 - iMin);
            } else {
                this.f48222lg.setPadding(iM54956vf3, iM54956vf2 - iMin, iM54956vf4, iM54956vf5 - (i2 - iMin));
            }
        }
        if (TextUtils.equals(this.f48220ju.m27459fo().getType(), "fillButton")) {
            this.f48222lg.setTextAlignment(2);
            ((TextView) this.f48222lg).setGravity(17);
        }
    }

    public String getText() {
        String strM27185w = this.f48221l.m27185w();
        if (TextUtils.isEmpty(strM27185w)) {
            if (!C8046dt.m36050vf() && TextUtils.equals(this.f48220ju.m27459fo().getType(), "text_star")) {
                strM27185w = "5";
            }
            if (!C8046dt.m36050vf() && TextUtils.equals(this.f48220ju.m27459fo().getType(), "score-count")) {
                strM27185w = "6870";
            }
        }
        return (TextUtils.equals(this.f48220ju.m27459fo().getType(), "title") || TextUtils.equals(this.f48220ju.m27459fo().getType(), MediaFormat.KEY_SUBTITLE)) ? strM27185w.replace("\n", "") : strM27185w;
    }

    /* JADX INFO: renamed from: vf */
    public void m51730vf(TextView textView, int i) {
        textView.setText("(" + String.format("%1$s个评分", Integer.valueOf(i)) + ")");
        if (i == -1) {
            textView.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: z */
    private void m51729z() {
        if (this.f48222lg instanceof AnimationText) {
            String text = getText();
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(text);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.optString(i));
                }
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
                arrayList.add(text);
            }
            ((AnimationText) this.f48222lg).setMaxLines(1);
            ((AnimationText) this.f48222lg).setTextColor(this.f48221l.m27160mj());
            ((AnimationText) this.f48222lg).setTextSize(this.f48221l.m27148i());
            ((AnimationText) this.f48222lg).setAnimationText(arrayList);
            ((AnimationText) this.f48222lg).setAnimationType(this.f48221l.m27139f());
            ((AnimationText) this.f48222lg).setAnimationDuration(this.f48221l.m27161mp() * 1000);
            ((AnimationText) this.f48222lg).m53567vf();
        }
    }
}
