package com.beizi.fusion.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.motion.widget.Key;
import com.beizi.fusion.AbstractC6798yn;
import com.beizi.fusion.C5985R;
import com.beizi.fusion.C5991a4;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.update.ShakeArcView;
import com.byazt.p428i.C8209z;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class EulerAngleView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private boolean f27216a;

    /* JADX INFO: renamed from: b */
    private Context f27217b;

    /* JADX INFO: renamed from: c */
    private AdSpacesBean.BuyerBean.EulerAngleViewRuleBean f27218c;

    /* JADX INFO: renamed from: d */
    private AdSpacesBean.BuyerBean.EulerAngleRenderBean f27219d;

    /* JADX INFO: renamed from: e */
    private LinearLayout f27220e;

    /* JADX INFO: renamed from: f */
    private RelativeLayout f27221f;

    /* JADX INFO: renamed from: g */
    private ImageView f27222g;

    /* JADX INFO: renamed from: h */
    private ShakeArcView f27223h;

    /* JADX INFO: renamed from: i */
    private TextView f27224i;

    /* JADX INFO: renamed from: j */
    private TextView f27225j;

    /* JADX INFO: renamed from: k */
    private float f27226k;

    /* JADX INFO: renamed from: l */
    private float f27227l;

    /* JADX INFO: renamed from: m */
    private float f27228m;

    /* JADX INFO: renamed from: n */
    private int f27229n;

    /* JADX INFO: renamed from: o */
    private int f27230o;

    /* JADX INFO: renamed from: p */
    private int f27231p;

    /* JADX INFO: renamed from: q */
    private double f27232q;

    /* JADX INFO: renamed from: r */
    private double f27233r;

    /* JADX INFO: renamed from: s */
    private double f27234s;

    /* JADX INFO: renamed from: t */
    private String f27235t;

    /* JADX INFO: renamed from: u */
    private String f27236u;

    /* JADX INFO: renamed from: v */
    private String f27237v;

    /* JADX INFO: renamed from: w */
    private AnimatorSet f27238w;

    /* JADX INFO: renamed from: x */
    private Boolean f27239x;

    /* JADX INFO: renamed from: com.beizi.fusion.widget.EulerAngleView$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6715a implements C5991a4.c {
        public C6715a() {
        }

        @Override // com.beizi.fusion.C5991a4.c
        /* JADX INFO: renamed from: a */
        public void mo19457a() {
        }

        @Override // com.beizi.fusion.C5991a4.c
        /* JADX INFO: renamed from: a */
        public void mo19458a(Bitmap bitmap) {
            try {
                if (EulerAngleView.this.f27222g == null || bitmap == null) {
                    return;
                }
                EulerAngleView.this.f27222g.setImageBitmap(bitmap);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.EulerAngleView$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6716b implements Animator.AnimatorListener {
        public C6716b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            try {
                if (EulerAngleView.this.f27238w != null) {
                    EulerAngleView.this.f27238w.start();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public EulerAngleView(Context context) {
        super(context);
        this.f27216a = false;
        this.f27226k = 60.0f;
        this.f27227l = 60.0f;
        this.f27228m = 30.0f;
        this.f27229n = 350;
        this.f27232q = 0.0d;
        this.f27233r = 0.0d;
        this.f27234s = 0.0d;
        init(context);
    }

    public void buildEulerAngleView() {
        String downloadSubTitle;
        TextView textView;
        TextView textView2;
        List<String> imgs;
        try {
            if (this.f27218c == null) {
                return;
            }
            View.inflate(getContext(), C5985R.layout.beizi_interaction_euler_angle_view, this);
            this.f27220e = (LinearLayout) findViewById(C5985R.id.bz_eav_container_ll);
            this.f27221f = (RelativeLayout) findViewById(C5985R.id.bz_eav_img_container_rl);
            this.f27222g = (ImageView) findViewById(C5985R.id.bz_eav_img_iv);
            this.f27223h = (ShakeArcView) findViewById(C5985R.id.bz_eav_sav_iv);
            this.f27224i = (TextView) findViewById(C5985R.id.bz_eav_title_tv);
            this.f27225j = (TextView) findViewById(C5985R.id.bz_eav_subtitle_tv);
            RelativeLayout relativeLayout = this.f27221f;
            if (relativeLayout != null) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) relativeLayout.getLayoutParams();
                layoutParams.width = this.f27230o;
                layoutParams.height = this.f27231p;
                this.f27221f.setLayoutParams(layoutParams);
            }
            ImageView imageView = this.f27222g;
            if (imageView != null) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
                layoutParams2.width = (int) (((double) this.f27230o) * 0.35d);
                double d = this.f27231p;
                layoutParams2.height = (int) (0.5d * d);
                layoutParams2.setMargins(0, 0, 0, (int) (d * 0.2d));
                this.f27222g.setLayoutParams(layoutParams2);
            }
            ShakeArcView shakeArcView = this.f27223h;
            if (shakeArcView != null) {
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) shakeArcView.getLayoutParams();
                layoutParams3.width = (int) (((double) Math.min(this.f27230o, this.f27231p)) * 0.7d);
                layoutParams3.height = (int) (((double) Math.min(this.f27230o, this.f27231p)) * 0.7d);
                this.f27223h.setLayoutParams(layoutParams3);
                if (!TextUtils.isEmpty(this.f27235t)) {
                    this.f27223h.setArrowDirection(0);
                } else if (("1".equals(this.f27236u) && "1".equals(this.f27237v)) || ((TextUtils.isEmpty(this.f27236u) && "1".equals(this.f27237v)) || (TextUtils.isEmpty(this.f27237v) && "1".equals(this.f27236u)))) {
                    this.f27223h.setArrowDirection(1);
                } else if (("2".equals(this.f27236u) && "2".equals(this.f27237v)) || ((TextUtils.isEmpty(this.f27236u) && "2".equals(this.f27237v)) || (TextUtils.isEmpty(this.f27237v) && "2".equals(this.f27236u)))) {
                    this.f27223h.setArrowDirection(2);
                }
                try {
                    this.f27223h.setLineWidth(Math.min(this.f27230o, this.f27231p) / 30);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            AdSpacesBean.BuyerBean.EulerAngleRenderBean eulerAngleRenderBean = this.f27219d;
            String color = eulerAngleRenderBean != null ? eulerAngleRenderBean.getColor() : "#66333333";
            String title = null;
            if (!TextUtils.isEmpty(color) && color.startsWith("#")) {
                AbstractC6798yn.m26179a(this.f27221f, color, 0, null, this.f27230o / 2);
            }
            AdSpacesBean.BuyerBean.EulerAngleStyleBean style = this.f27218c.getStyle();
            String str = (style == null || (imgs = style.getImgs()) == null || imgs.size() <= 0) ? null : imgs.get(0);
            if (!TextUtils.isEmpty(str)) {
                C5991a4.m19447a(this.f27217b).m19456b(str, new C6715a());
            }
            ShakeArcView shakeArcView2 = this.f27223h;
            if (shakeArcView2 != null) {
                shakeArcView2.setMaxProgress(100.0d);
            }
            if (style != null) {
                title = style.getTitle();
                if (this.f27239x.booleanValue()) {
                    downloadSubTitle = style.getDownloadSubTitle();
                    if (TextUtils.isEmpty(downloadSubTitle)) {
                        downloadSubTitle = "下载应用";
                    }
                } else {
                    downloadSubTitle = style.getSubTitle();
                }
            } else {
                downloadSubTitle = null;
            }
            if (!TextUtils.isEmpty(title) && (textView2 = this.f27224i) != null) {
                textView2.setText(title);
                this.f27224i.setTextColor(Color.parseColor("#FFFFFFFF"));
                this.f27224i.setShadowLayer(5.0f, 4.0f, 4.0f, Color.parseColor("#8C000000"));
            }
            if (TextUtils.isEmpty(downloadSubTitle) || (textView = this.f27225j) == null) {
                return;
            }
            textView.setText(downloadSubTitle);
            this.f27225j.setTextColor(Color.parseColor("#FFFFFFFF"));
            this.f27225j.setShadowLayer(5.0f, 4.0f, 4.0f, Color.parseColor("#8C000000"));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void init(Context context) {
        if (this.f27216a) {
            return;
        }
        this.f27217b = context;
        this.f27216a = true;
    }

    public void onDestroy() {
        try {
            this.f27217b = null;
            AnimatorSet animatorSet = this.f27238w;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
            }
            this.f27238w = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setAngle(double d, double d2, double d3) {
        this.f27232q = d;
        this.f27233r = d2;
        this.f27234s = d3;
    }

    public void setAnimationViewWidthAndHeight(int i, int i2) {
        this.f27230o = i;
        this.f27231p = i2;
    }

    public void setCurrentProgress(double d, double d2, double d3) {
        try {
            if (this.f27223h != null) {
                double dAbs = 0.0d;
                double dAbs2 = (this.f27232q <= 0.0d || ((!"2".equals(this.f27235t) || d <= 0.0d) && !(("1".equals(this.f27235t) && d < 0.0d) || "0".equals(this.f27235t) || "3".equals(this.f27235t)))) ? 0.0d : (Math.abs(d) * 100.0d) / this.f27232q;
                double dAbs3 = (this.f27233r <= 0.0d || ((!"2".equals(this.f27236u) || d2 >= 0.0d) && !(("1".equals(this.f27236u) && d2 > 0.0d) || "0".equals(this.f27236u) || "3".equals(this.f27236u)))) ? 0.0d : (Math.abs(d2) * 100.0d) / this.f27233r;
                if (this.f27234s > 0.0d && (("2".equals(this.f27237v) && d3 > 0.0d) || (("1".equals(this.f27237v) && d3 < 0.0d) || "0".equals(this.f27237v) || "3".equals(this.f27237v)))) {
                    dAbs = (Math.abs(d3) * 100.0d) / this.f27234s;
                }
                this.f27223h.setCurrentProgress(Math.max(Math.max(dAbs2, dAbs3), dAbs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setDownloadApp(Boolean bool) {
        this.f27239x = bool;
    }

    public void setEulerAngleRenderBean(AdSpacesBean.BuyerBean.EulerAngleRenderBean eulerAngleRenderBean) {
        List<AdSpacesBean.BuyerBean.EulerAngleRuleBean> rules;
        try {
            this.f27219d = eulerAngleRenderBean;
            AdSpacesBean.BuyerBean.EulerAngleViewRuleBean eulerAngleViewRuleBean = this.f27218c;
            if (eulerAngleViewRuleBean != null && (rules = eulerAngleViewRuleBean.getRules()) != null && rules.size() != 0) {
                for (AdSpacesBean.BuyerBean.EulerAngleRuleBean eulerAngleRuleBean : rules) {
                    if (eulerAngleRuleBean != null) {
                        String direction = eulerAngleRuleBean.getDirection();
                        if ("x".equalsIgnoreCase(eulerAngleRuleBean.getAxis())) {
                            this.f27235t = direction;
                        } else if ("y".equalsIgnoreCase(eulerAngleRuleBean.getAxis())) {
                            this.f27236u = direction;
                        } else if (C8209z.f35854vf.equalsIgnoreCase(eulerAngleRuleBean.getAxis())) {
                            this.f27237v = direction;
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setEulerAngleViewRuleBean(AdSpacesBean.BuyerBean.EulerAngleViewRuleBean eulerAngleViewRuleBean) {
        this.f27218c = eulerAngleViewRuleBean;
    }

    public void startContinuousRotations() {
        List<AdSpacesBean.BuyerBean.EulerAngleRuleBean> rules;
        try {
            AdSpacesBean.BuyerBean.EulerAngleViewRuleBean eulerAngleViewRuleBean = this.f27218c;
            if (eulerAngleViewRuleBean != null && (rules = eulerAngleViewRuleBean.getRules()) != null && rules.size() != 0) {
                ArrayList arrayList = new ArrayList();
                for (AdSpacesBean.BuyerBean.EulerAngleRuleBean eulerAngleRuleBean : rules) {
                    if (eulerAngleRuleBean != null && eulerAngleRuleBean.getAngle() != 0.0d) {
                        if ("x".equalsIgnoreCase(eulerAngleRuleBean.getAxis())) {
                            if ("2".equals(eulerAngleRuleBean.getDirection())) {
                                m25410a(arrayList, "rotationX", 0.0f, -this.f27226k);
                                m25410a(arrayList, "rotationX", -this.f27226k, 0.0f);
                            } else if ("1".equals(eulerAngleRuleBean.getDirection())) {
                                m25410a(arrayList, "rotationX", 0.0f, this.f27226k);
                                m25410a(arrayList, "rotationX", this.f27226k, 0.0f);
                            } else {
                                m25410a(arrayList, "rotationX", 0.0f, this.f27226k);
                                m25410a(arrayList, "rotationX", this.f27226k, 0.0f);
                                m25410a(arrayList, "rotationX", 0.0f, -this.f27226k);
                                m25410a(arrayList, "rotationX", -this.f27226k, 0.0f);
                            }
                        } else if ("y".equalsIgnoreCase(eulerAngleRuleBean.getAxis())) {
                            if ("2".equals(eulerAngleRuleBean.getDirection())) {
                                m25410a(arrayList, "rotationY", 0.0f, -this.f27227l);
                                m25410a(arrayList, "rotationY", -this.f27227l, 0.0f);
                            } else if ("1".equals(eulerAngleRuleBean.getDirection())) {
                                m25410a(arrayList, "rotationY", 0.0f, this.f27227l);
                                m25410a(arrayList, "rotationY", this.f27227l, 0.0f);
                            } else {
                                m25410a(arrayList, "rotationY", 0.0f, this.f27227l);
                                m25410a(arrayList, "rotationY", this.f27227l, 0.0f);
                                m25410a(arrayList, "rotationY", 0.0f, -this.f27227l);
                                m25410a(arrayList, "rotationY", -this.f27227l, 0.0f);
                            }
                        } else if (C8209z.f35854vf.equalsIgnoreCase(eulerAngleRuleBean.getAxis())) {
                            if ("2".equals(eulerAngleRuleBean.getDirection())) {
                                m25410a(arrayList, Key.ROTATION, 0.0f, -this.f27228m);
                                m25410a(arrayList, Key.ROTATION, -this.f27228m, 0.0f);
                            } else if ("1".equals(eulerAngleRuleBean.getDirection())) {
                                m25410a(arrayList, Key.ROTATION, 0.0f, this.f27228m);
                                m25410a(arrayList, Key.ROTATION, this.f27228m, 0.0f);
                            } else {
                                m25410a(arrayList, Key.ROTATION, 0.0f, this.f27228m);
                                m25410a(arrayList, Key.ROTATION, this.f27228m, 0.0f);
                                m25410a(arrayList, Key.ROTATION, 0.0f, -this.f27228m);
                                m25410a(arrayList, Key.ROTATION, -this.f27228m, 0.0f);
                            }
                        }
                    }
                }
                if (arrayList.size() > 0) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    this.f27238w = animatorSet;
                    animatorSet.addListener(new C6716b());
                    this.f27238w.playSequentially(arrayList);
                    this.f27238w.start();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m25410a(List list, String str, float f, float f2) {
        try {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f27222g, str, f, f2);
            objectAnimatorOfFloat.setDuration(this.f27229n);
            list.add(objectAnimatorOfFloat);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public EulerAngleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27216a = false;
        this.f27226k = 60.0f;
        this.f27227l = 60.0f;
        this.f27228m = 30.0f;
        this.f27229n = 350;
        this.f27232q = 0.0d;
        this.f27233r = 0.0d;
        this.f27234s = 0.0d;
        init(context);
    }

    public EulerAngleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f27216a = false;
        this.f27226k = 60.0f;
        this.f27227l = 60.0f;
        this.f27228m = 30.0f;
        this.f27229n = 350;
        this.f27232q = 0.0d;
        this.f27233r = 0.0d;
        this.f27234s = 0.0d;
        init(context);
    }
}
