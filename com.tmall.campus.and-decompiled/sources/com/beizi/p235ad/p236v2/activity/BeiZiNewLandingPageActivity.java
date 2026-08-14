package com.beizi.p235ad.p236v2.activity;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.VideoView;
import com.beizi.fusion.AbstractC6108c8;
import com.beizi.fusion.AbstractC6177em;
import com.beizi.fusion.AbstractC6181eq;
import com.beizi.fusion.AbstractC6193f9;
import com.beizi.fusion.AbstractC6349kq;
import com.beizi.fusion.AbstractC6440nh;
import com.beizi.fusion.AbstractC6449nq;
import com.beizi.fusion.AbstractC6523qg;
import com.beizi.fusion.AbstractC6555rl;
import com.beizi.fusion.AbstractC6578sg;
import com.beizi.fusion.AbstractC6586so;
import com.beizi.fusion.AbstractC6670vo;
import com.beizi.fusion.AbstractC6743wo;
import com.beizi.fusion.AbstractC6776y1;
import com.beizi.fusion.AbstractC6828zp;
import com.beizi.fusion.C5985R;
import com.beizi.fusion.C6076b4;
import com.beizi.fusion.C6132d4;
import com.beizi.fusion.C6245h5;
import com.beizi.fusion.C6320jp;
import com.beizi.fusion.C6442nj;
import com.beizi.fusion.C6444nl;
import com.beizi.fusion.C6470oj;
import com.beizi.fusion.C6508q1;
import com.beizi.fusion.C6524qh;
import com.beizi.fusion.C6549rf;
import com.beizi.fusion.C6641un;
import com.beizi.fusion.C6669vn;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.widget.BZCarouselView;
import com.beizi.p235ad.internal.activity.BeiZiDownloadDialogActivity;
import com.beizi.p235ad.internal.activity.DownloadAppInfoActivity;
import com.beizi.p235ad.internal.view.CustomRoundImageView;
import com.beizi.p235ad.lance.ApkBean;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes.dex */
public class BeiZiNewLandingPageActivity extends Activity {

    /* JADX INFO: renamed from: A */
    private C6320jp f22402A;

    /* JADX INFO: renamed from: D */
    private List f22405D;

    /* JADX INFO: renamed from: E */
    private List f22406E;

    /* JADX INFO: renamed from: G */
    private BZCarouselView f22408G;

    /* JADX INFO: renamed from: H */
    private TextView f22409H;

    /* JADX INFO: renamed from: I */
    private float f22410I;

    /* JADX INFO: renamed from: J */
    private float f22411J;

    /* JADX INFO: renamed from: K */
    private float f22412K;

    /* JADX INFO: renamed from: L */
    private float f22413L;

    /* JADX INFO: renamed from: M */
    private boolean f22414M;

    /* JADX INFO: renamed from: N */
    private int f22415N;

    /* JADX INFO: renamed from: O */
    private String f22416O;

    /* JADX INFO: renamed from: P */
    private String f22417P;

    /* JADX INFO: renamed from: Q */
    private String f22418Q;

    /* JADX INFO: renamed from: R */
    private String f22419R;

    /* JADX INFO: renamed from: S */
    private String f22420S;

    /* JADX INFO: renamed from: T */
    private String f22421T;

    /* JADX INFO: renamed from: U */
    private String f22422U;

    /* JADX INFO: renamed from: V */
    private String f22423V;

    /* JADX INFO: renamed from: W */
    private String f22424W;

    /* JADX INFO: renamed from: X */
    private String f22425X;

    /* JADX INFO: renamed from: Y */
    private String f22426Y;

    /* JADX INFO: renamed from: Z */
    private String f22427Z;

    /* JADX INFO: renamed from: a */
    private WebView f22428a;

    /* JADX INFO: renamed from: a0 */
    private boolean f22429a0;

    /* JADX INFO: renamed from: b */
    private ProgressBar f22430b;

    /* JADX INFO: renamed from: b0 */
    private int f22431b0;

    /* JADX INFO: renamed from: c */
    private boolean f22432c;

    /* JADX INFO: renamed from: c0 */
    private AbstractC6776y1.d f22433c0;

    /* JADX INFO: renamed from: d */
    private String f22434d;

    /* JADX INFO: renamed from: d0 */
    private int f22435d0;

    /* JADX INFO: renamed from: e */
    private String f22436e;

    /* JADX INFO: renamed from: e0 */
    private String f22437e0;

    /* JADX INFO: renamed from: f */
    private String f22438f;

    /* JADX INFO: renamed from: f0 */
    private String f22439f0;

    /* JADX INFO: renamed from: g */
    private boolean f22440g;

    /* JADX INFO: renamed from: g0 */
    private String f22441g0;

    /* JADX INFO: renamed from: h */
    private boolean f22442h;

    /* JADX INFO: renamed from: h0 */
    private String f22443h0;

    /* JADX INFO: renamed from: i */
    private boolean f22444i;

    /* JADX INFO: renamed from: i0 */
    private C6470oj f22445i0;

    /* JADX INFO: renamed from: j0 */
    private C6669vn f22447j0;

    /* JADX INFO: renamed from: k */
    private C6524qh f22448k;

    /* JADX INFO: renamed from: k0 */
    private View f22449k0;

    /* JADX INFO: renamed from: l */
    private View f22450l;

    /* JADX INFO: renamed from: l0 */
    private RelativeLayout f22451l0;

    /* JADX INFO: renamed from: m */
    private RelativeLayout f22452m;

    /* JADX INFO: renamed from: m0 */
    private CustomRoundImageView f22453m0;

    /* JADX INFO: renamed from: n */
    private ImageView f22454n;

    /* JADX INFO: renamed from: n0 */
    private ImageView f22455n0;

    /* JADX INFO: renamed from: o */
    private boolean f22456o;

    /* JADX INFO: renamed from: w */
    private long f22464w;

    /* JADX INFO: renamed from: x */
    private RelativeLayout f22465x;

    /* JADX INFO: renamed from: y */
    private FrameLayout f22466y;

    /* JADX INFO: renamed from: z */
    private C6132d4 f22467z;

    /* JADX INFO: renamed from: j */
    private boolean f22446j = true;

    /* JADX INFO: renamed from: p */
    private int f22457p = -1;

    /* JADX INFO: renamed from: q */
    private int f22458q = -1;

    /* JADX INFO: renamed from: r */
    private int f22459r = -1;

    /* JADX INFO: renamed from: s */
    private int f22460s = -1;

    /* JADX INFO: renamed from: t */
    private int f22461t = -1;

    /* JADX INFO: renamed from: u */
    private int f22462u = -1;

    /* JADX INFO: renamed from: v */
    private int f22463v = 0;

    /* JADX INFO: renamed from: B */
    private int f22403B = 0;

    /* JADX INFO: renamed from: C */
    private int f22404C = 3;

    /* JADX INFO: renamed from: F */
    private int f22407F = 0;

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewLandingPageActivity$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5934a implements C6549rf.f {
        public C5934a() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
            if (bitmap != null) {
                if (BeiZiNewLandingPageActivity.this.f22454n != null) {
                    BeiZiNewLandingPageActivity.this.f22454n.setImageBitmap(bitmap);
                }
                if (BeiZiNewLandingPageActivity.this.f22457p == 1 && BeiZiNewLandingPageActivity.this.f22458q == 1) {
                    BeiZiNewLandingPageActivity.this.m19156i();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewLandingPageActivity$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5936c extends AbstractC6828zp {
        public C5936c(Activity activity) {
            super(activity);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
            if (callback != null) {
                try {
                    callback.invoke(str, false, false);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            jsResult.confirm();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            if (BeiZiNewLandingPageActivity.this.f22430b == null) {
                return;
            }
            if (i < 100 && BeiZiNewLandingPageActivity.this.f22430b.getVisibility() == 8) {
                BeiZiNewLandingPageActivity.this.f22430b.setVisibility(0);
            }
            BeiZiNewLandingPageActivity.this.f22430b.setProgress(i);
            if (i == 100) {
                BeiZiNewLandingPageActivity.this.f22430b.setVisibility(8);
            }
        }

        @Override // com.beizi.fusion.AbstractC6828zp, android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            super.onShowCustomView(view, customViewCallback);
            if (view instanceof FrameLayout) {
                FrameLayout frameLayout = (FrameLayout) view;
                if (frameLayout.getFocusedChild() instanceof VideoView) {
                    VideoView videoView = (VideoView) frameLayout.getFocusedChild();
                    frameLayout.removeView(videoView);
                    BeiZiNewLandingPageActivity.this.setContentView(videoView);
                    videoView.start();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewLandingPageActivity$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5937d implements C6470oj.e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC6776y1.d f22471a;

        public C5937d(AbstractC6776y1.d dVar) {
            this.f22471a = dVar;
        }

        @Override // com.beizi.fusion.C6470oj.e
        /* JADX INFO: renamed from: a */
        public void mo19102a() {
            BeiZiNewLandingPageActivity.this.m19119a(this.f22471a);
        }

        @Override // com.beizi.fusion.C6470oj.e
        /* JADX INFO: renamed from: b */
        public void mo19103b() {
            try {
                if (BeiZiNewLandingPageActivity.this.f22467z != null) {
                    BeiZiNewLandingPageActivity.this.f22467z.m20603c(true);
                }
                BeiZiNewLandingPageActivity beiZiNewLandingPageActivity = BeiZiNewLandingPageActivity.this;
                beiZiNewLandingPageActivity.m19120a(this.f22471a, beiZiNewLandingPageActivity.f22466y);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewLandingPageActivity$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5938e implements C6669vn.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f22473a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC6776y1.d f22474b;

        public C5938e(int i, AbstractC6776y1.d dVar) {
            this.f22473a = i;
            this.f22474b = dVar;
        }

        @Override // com.beizi.fusion.C6669vn.f
        /* JADX INFO: renamed from: a */
        public void mo19097a() {
            AbstractC6440nh.m23342a("BeiZisAd", "handleShakeViewContent click");
            try {
                if (BeiZiNewLandingPageActivity.this.f22467z != null) {
                    BeiZiNewLandingPageActivity.this.f22467z.m20606d(true);
                }
                if (this.f22473a == 1) {
                    if (BeiZiNewLandingPageActivity.this.f22449k0 != null && BeiZiNewLandingPageActivity.this.f22466y != null) {
                        BeiZiNewLandingPageActivity.this.f22466y.removeView(BeiZiNewLandingPageActivity.this.f22449k0);
                        BeiZiNewLandingPageActivity.this.f22449k0 = null;
                    }
                    if (BeiZiNewLandingPageActivity.this.f22447j0 != null) {
                        BeiZiNewLandingPageActivity.this.f22447j0.m25093k();
                        BeiZiNewLandingPageActivity.this.f22447j0 = null;
                    }
                }
                BeiZiNewLandingPageActivity.this.m19121a(this.f22474b, "", "", "", "", "", "", "", "", 2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewLandingPageActivity$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5939f implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC6776y1.d f22476a;

        public ViewOnClickListenerC5939f(AbstractC6776y1.d dVar) {
            this.f22476a = dVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                if (BeiZiNewLandingPageActivity.this.f22451l0 != null) {
                    BeiZiNewLandingPageActivity.this.f22451l0.setVisibility(8);
                }
                BeiZiNewLandingPageActivity beiZiNewLandingPageActivity = BeiZiNewLandingPageActivity.this;
                beiZiNewLandingPageActivity.m19121a(this.f22476a, String.valueOf(beiZiNewLandingPageActivity.f22410I), String.valueOf(BeiZiNewLandingPageActivity.this.f22411J), String.valueOf(BeiZiNewLandingPageActivity.this.f22412K), String.valueOf(BeiZiNewLandingPageActivity.this.f22413L), String.valueOf(BeiZiNewLandingPageActivity.this.f22410I), String.valueOf(BeiZiNewLandingPageActivity.this.f22411J), String.valueOf(BeiZiNewLandingPageActivity.this.f22412K), String.valueOf(BeiZiNewLandingPageActivity.this.f22413L), 0);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewLandingPageActivity$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5940g implements C6549rf.f {
        public C5940g() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
            try {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                if (BeiZiNewLandingPageActivity.this.f22453m0 != null) {
                    int iM25116j = AbstractC6670vo.m25116j(BeiZiNewLandingPageActivity.this) - AbstractC6670vo.m25097a(BeiZiNewLandingPageActivity.this, 60.0f);
                    int iM25113g = AbstractC6670vo.m25113g(BeiZiNewLandingPageActivity.this) - AbstractC6670vo.m25097a(BeiZiNewLandingPageActivity.this, 120.0f);
                    if (width > iM25116j) {
                        width = iM25116j;
                    }
                    if (height > iM25113g) {
                        height = iM25113g;
                    }
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(width, height);
                    layoutParams.addRule(13);
                    BeiZiNewLandingPageActivity.this.f22453m0.setLayoutParams(layoutParams);
                    BeiZiNewLandingPageActivity.this.f22453m0.setRectRadius(AbstractC6181eq.m21113a(BeiZiNewLandingPageActivity.this, 6.0f));
                    BeiZiNewLandingPageActivity.this.f22453m0.setImageBitmap(bitmap);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewLandingPageActivity$h */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5941h implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC6776y1.d f22479a;

        public ViewOnClickListenerC5941h(AbstractC6776y1.d dVar) {
            this.f22479a = dVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                if (BeiZiNewLandingPageActivity.this.f22451l0 != null) {
                    BeiZiNewLandingPageActivity.this.f22451l0.setVisibility(8);
                }
                if (BeiZiNewLandingPageActivity.this.f22402A != null && BeiZiNewLandingPageActivity.this.f22402A.m22457c() == 1) {
                    BeiZiNewLandingPageActivity.this.f22402A.m22459d(0);
                    if (BeiZiNewLandingPageActivity.this.f22467z != null) {
                        BeiZiNewLandingPageActivity.this.f22467z.m20581a(BeiZiNewLandingPageActivity.this.f22402A);
                    }
                    BeiZiNewLandingPageActivity beiZiNewLandingPageActivity = BeiZiNewLandingPageActivity.this;
                    beiZiNewLandingPageActivity.m19121a(this.f22479a, String.valueOf(beiZiNewLandingPageActivity.f22410I), String.valueOf(BeiZiNewLandingPageActivity.this.f22411J), String.valueOf(BeiZiNewLandingPageActivity.this.f22412K), String.valueOf(BeiZiNewLandingPageActivity.this.f22413L), String.valueOf(BeiZiNewLandingPageActivity.this.f22410I), String.valueOf(BeiZiNewLandingPageActivity.this.f22411J), String.valueOf(BeiZiNewLandingPageActivity.this.f22412K), String.valueOf(BeiZiNewLandingPageActivity.this.f22413L), 0);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewLandingPageActivity$i */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnTouchListenerC5942i implements View.OnTouchListener {
        public ViewOnTouchListenerC5942i() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            BeiZiNewLandingPageActivity.this.f22410I = motionEvent.getX();
            BeiZiNewLandingPageActivity.this.f22411J = motionEvent.getY();
            BeiZiNewLandingPageActivity.this.f22412K = motionEvent.getX();
            BeiZiNewLandingPageActivity.this.f22413L = motionEvent.getY();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewLandingPageActivity$j */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5943j implements View.OnClickListener {
        public ViewOnClickListenerC5943j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                boolean zM19162l = BeiZiNewLandingPageActivity.this.f22403B == 1 ? BeiZiNewLandingPageActivity.this.m19162l() : false;
                BeiZiNewLandingPageActivity.this.f22403B = 0;
                if (BeiZiNewLandingPageActivity.this.f22402A != null) {
                    BeiZiNewLandingPageActivity.this.f22402A.m22454a(0);
                    if (BeiZiNewLandingPageActivity.this.f22467z != null) {
                        BeiZiNewLandingPageActivity.this.f22467z.m20581a(BeiZiNewLandingPageActivity.this.f22402A);
                    }
                }
                if (zM19162l) {
                    return;
                }
                BeiZiNewLandingPageActivity.this.m19114a();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewLandingPageActivity$k */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnTouchListenerC5944k implements View.OnTouchListener {
        public ViewOnTouchListenerC5944k() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            BeiZiNewLandingPageActivity.this.f22442h = true;
            return false;
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewLandingPageActivity$l */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5945l implements BZCarouselView.InterfaceC6697e {
        public C5945l() {
        }

        @Override // com.beizi.fusion.widget.BZCarouselView.InterfaceC6697e
        /* JADX INFO: renamed from: a */
        public void mo19178a(int i) {
            try {
                BeiZiNewLandingPageActivity.this.f22407F = i;
                AbstractC6776y1.d dVar = (AbstractC6776y1.d) BeiZiNewLandingPageActivity.this.f22405D.get(i);
                BeiZiNewLandingPageActivity beiZiNewLandingPageActivity = BeiZiNewLandingPageActivity.this;
                beiZiNewLandingPageActivity.m19120a(dVar, beiZiNewLandingPageActivity.f22466y);
                BeiZiNewLandingPageActivity.this.m19139c(dVar);
                BeiZiNewLandingPageActivity beiZiNewLandingPageActivity2 = BeiZiNewLandingPageActivity.this;
                beiZiNewLandingPageActivity2.m19177a((C6444nl) beiZiNewLandingPageActivity2.f22406E.get(i));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewLandingPageActivity$m */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5946m implements View.OnClickListener {
        public ViewOnClickListenerC5946m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                BeiZiNewLandingPageActivity.this.f22444i = true;
                AbstractC6776y1.d dVar = (AbstractC6776y1.d) BeiZiNewLandingPageActivity.this.f22405D.get(BeiZiNewLandingPageActivity.this.f22407F);
                BeiZiNewLandingPageActivity beiZiNewLandingPageActivity = BeiZiNewLandingPageActivity.this;
                beiZiNewLandingPageActivity.m19121a(dVar, String.valueOf(beiZiNewLandingPageActivity.f22410I), String.valueOf(BeiZiNewLandingPageActivity.this.f22411J), String.valueOf(BeiZiNewLandingPageActivity.this.f22412K), String.valueOf(BeiZiNewLandingPageActivity.this.f22413L), String.valueOf(BeiZiNewLandingPageActivity.this.f22410I), String.valueOf(BeiZiNewLandingPageActivity.this.f22411J), String.valueOf(BeiZiNewLandingPageActivity.this.f22412K), String.valueOf(BeiZiNewLandingPageActivity.this.f22413L), 0);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewLandingPageActivity$n */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnTouchListenerC5947n implements View.OnTouchListener {
        public ViewOnTouchListenerC5947n() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            BeiZiNewLandingPageActivity.this.f22410I = motionEvent.getX();
            BeiZiNewLandingPageActivity.this.f22411J = motionEvent.getY();
            BeiZiNewLandingPageActivity.this.f22412K = motionEvent.getX();
            BeiZiNewLandingPageActivity.this.f22413L = motionEvent.getY();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewLandingPageActivity$o */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5948o implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f22487a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f22488b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f22489c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f22490d;

        public ViewOnClickListenerC5948o(String str, String str2, String str3, String str4) {
            this.f22487a = str;
            this.f22488b = str2;
            this.f22489c = str3;
            this.f22490d = str4;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                Intent intent = new Intent(BeiZiNewLandingPageActivity.this, (Class<?>) DownloadAppInfoActivity.class);
                intent.putExtra("title_content_key", this.f22487a);
                intent.putExtra("privacy_content_key", this.f22488b);
                intent.putExtra("permission_content_key", this.f22489c);
                intent.putExtra("intro_content_key", this.f22490d);
                intent.setFlags(268435456);
                BeiZiNewLandingPageActivity.this.startActivity(intent);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewLandingPageActivity$p */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnTouchListenerC5949p implements View.OnTouchListener {
        public ViewOnTouchListenerC5949p() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            BeiZiNewLandingPageActivity.this.f22442h = true;
            return false;
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewLandingPageActivity$q */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5950q implements View.OnClickListener {
        public ViewOnClickListenerC5950q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewLandingPageActivity$r */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5951r implements View.OnClickListener {
        public ViewOnClickListenerC5951r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BeiZiNewLandingPageActivity.this.m19156i();
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        WebView webView;
        try {
            RelativeLayout relativeLayout = this.f22452m;
            if ((relativeLayout == null || relativeLayout.getVisibility() != 0) && (webView = this.f22428a) != null && webView.canGoBack()) {
                this.f22428a.goBack();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            setContentView(C5985R.layout.activtiy_beizi_new_landingpage);
            C6132d4 c6132d4 = C6132d4.f23407A0;
            this.f22467z = c6132d4;
            if (c6132d4 == null) {
                finish();
                return;
            }
            this.f22431b0 = c6132d4.m20624t();
            C6320jp c6320jpM20626v = this.f22467z.m20626v();
            this.f22402A = c6320jpM20626v;
            if (c6320jpM20626v != null) {
                this.f22403B = c6320jpM20626v.m22453a();
                int iM22455b = this.f22402A.m22455b();
                this.f22404C = iM22455b;
                if (iM22455b <= 0) {
                    this.f22404C = 3;
                }
            }
            AbstractC6776y1.d dVarM20600c = this.f22467z.m20600c(0);
            if (dVarM20600c == null) {
                finish();
            } else {
                m19130b(dVarM20600c);
                m19147e();
            }
        } catch (Exception e) {
            e.printStackTrace();
            finish();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            C6470oj c6470oj = this.f22445i0;
            if (c6470oj != null) {
                c6470oj.m23531b();
            }
            C6669vn c6669vn = this.f22447j0;
            if (c6669vn != null) {
                c6669vn.m25093k();
            }
            this.f22447j0 = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        C6669vn c6669vn = this.f22447j0;
        if (c6669vn != null) {
            c6669vn.m25094l();
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        List listM25881k;
        super.onResume();
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.f22467z == null) {
            finish();
            return;
        }
        if (!this.f22446j) {
            this.f22444i = false;
            AbstractC6776y1.b.C25948b c25948bM19128b = m19128b();
            if (c25948bM19128b != null && (listM25881k = c25948bM19128b.m25881k()) != null && listM25881k.size() > 0) {
                List listM25879j = c25948bM19128b.m25879j();
                c25948bM19128b.m25887p(null);
                AbstractC6177em.m21088a(listM25879j);
            }
            m19163m();
            if (!TextUtils.isEmpty(this.f22438f) && !TextUtils.isEmpty(this.f22436e) && !this.f22436e.equals(this.f22438f)) {
                this.f22428a.loadUrl(this.f22436e, AbstractC6193f9.m21180a());
            }
        }
        if (this.f22461t == 1 && System.currentTimeMillis() - this.f22464w < this.f22462u) {
            m19156i();
        }
        this.f22464w = 0L;
        C6669vn c6669vn = this.f22447j0;
        if (c6669vn != null) {
            c6669vn.m25095m();
        }
        this.f22446j = false;
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            this.f22464w = System.currentTimeMillis();
            if (this.f22444i) {
                this.f22438f = null;
                AbstractC6776y1.b.C25948b c25948bM19128b = m19128b();
                if (c25948bM19128b != null) {
                    List listM25881k = c25948bM19128b.m25881k();
                    c25948bM19128b.m25888q(null);
                    AbstractC6177em.m21088a(listM25881k);
                }
                m19158j();
            }
            m19168o();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m19147e() {
        List listM25942k;
        C6444nl c6444nlM19112a;
        try {
            if (this.f22467z == null) {
                return;
            }
            this.f22465x = (RelativeLayout) findViewById(C5985R.id.lp_new_root_container_rl);
            this.f22409H = (TextView) findViewById(C5985R.id.lp_new_group_download_tv);
            List<AbstractC6776y1.d> listM20623s = this.f22467z.m20623s();
            this.f22405D = new ArrayList();
            if (listM20623s != null && listM20623s.size() > 0) {
                for (AbstractC6776y1.d dVar : listM20623s) {
                    if (dVar != null) {
                        if (dVar.m25956y() == 0) {
                            this.f22405D.add(0, dVar);
                        }
                        if (dVar.m25956y() == 1) {
                            this.f22405D.add(dVar);
                        }
                    }
                }
            }
            int iM25116j = AbstractC6670vo.m25116j(this);
            int i = (int) (((double) iM25116j) * 0.5625d);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iM25116j, i);
            List list = this.f22405D;
            if (list != null && list.size() > 0) {
                FrameLayout frameLayout = (FrameLayout) findViewById(C5985R.id.lp_new_group_image_container_fl);
                this.f22466y = frameLayout;
                frameLayout.setVisibility(0);
                this.f22466y.setLayoutParams(layoutParams);
                ArrayList arrayList = null;
                for (AbstractC6776y1.d dVar2 : this.f22405D) {
                    if (dVar2 != null && (listM25942k = dVar2.m25942k()) != null && listM25942k.size() > 0 && (c6444nlM19112a = m19112a(((AbstractC6776y1.a) listM25942k.get(0)).m25805d())) != null) {
                        String strM23391i = c6444nlM19112a.m23391i();
                        if (!TextUtils.isEmpty(strM23391i)) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(strM23391i);
                            if (this.f22406E == null) {
                                this.f22406E = new ArrayList();
                            }
                            AbstractC6776y1.b bVarM25944m = dVar2.m25944m();
                            if (bVarM25944m != null) {
                                c6444nlM19112a.m23380c(bVarM25944m.m25806a());
                                c6444nlM19112a.m23375a(bVarM25944m.m25840n());
                                c6444nlM19112a.m23376a(bVarM25944m.m25817c());
                                c6444nlM19112a.m23388g(bVarM25944m.m25830i());
                                c6444nlM19112a.m23382d(bVarM25944m.m25824f());
                                c6444nlM19112a.m23384e(bVarM25944m.m25826g());
                                c6444nlM19112a.m23386f(bVarM25944m.m25828h());
                                c6444nlM19112a.m23390h(bVarM25944m.m25832j());
                                c6444nlM19112a.m23392i(bVarM25944m.m25834k());
                                c6444nlM19112a.m23378b(bVarM25944m.m25820d());
                            }
                            this.f22406E.add(c6444nlM19112a);
                        }
                    }
                }
                m19122a(arrayList, iM25116j, i);
            }
            this.f22428a = (WebView) findViewById(C5985R.id.lp_new_web_view);
            ((ImageView) findViewById(C5985R.id.lp_new_close_iv)).setOnClickListener(new ViewOnClickListenerC5943j());
            this.f22430b = (ProgressBar) findViewById(C5985R.id.lp_new_progress_bar);
            this.f22450l = findViewById(C5985R.id.lp_new_mask_view);
            this.f22452m = (RelativeLayout) findViewById(C5985R.id.lp_new_dialog_container_rl);
            this.f22454n = (ImageView) findViewById(C5985R.id.lp_new_dialog_iv);
            m19150f();
            WebView webView = this.f22428a;
            if (webView != null) {
                webView.setOnTouchListener(new ViewOnTouchListenerC5944k());
            }
            m19160k();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: f */
    private void m19150f() {
        WebView webView = this.f22428a;
        if (webView == null) {
            return;
        }
        AbstractC6449nq.m23449c(webView);
        if (!TextUtils.isEmpty(this.f22436e)) {
            this.f22428a.loadUrl(this.f22436e, AbstractC6193f9.m21180a());
        }
        this.f22428a.setWebViewClient(new C5935b());
        this.f22428a.setWebChromeClient(new C5936c(this));
    }

    /* JADX INFO: renamed from: g */
    private boolean m19152g() {
        int i = this.f22415N;
        return i == 2 ? !TextUtils.isEmpty(this.f22420S) && this.f22420S.startsWith("http") : i == 5 && !TextUtils.isEmpty(this.f22420S);
    }

    /* JADX INFO: renamed from: h */
    private boolean m19154h() {
        if (TextUtils.isEmpty(this.f22416O) || TextUtils.isEmpty(this.f22422U) || TextUtils.isEmpty(this.f22421T) || TextUtils.isEmpty(this.f22425X) || TextUtils.isEmpty(this.f22427Z)) {
            return false;
        }
        if (TextUtils.isEmpty(this.f22424W) && TextUtils.isEmpty(this.f22423V)) {
            return false;
        }
        int i = this.f22415N;
        return i == 2 || i == 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m19156i() {
        AbstractC6776y1.b.C25948b c25948bM19128b = m19128b();
        try {
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                if (c25948bM19128b != null) {
                    List listM25865c = c25948bM19128b.m25865c();
                    c25948bM19128b.m25870e(null);
                    AbstractC6177em.m21088a(listM25865c);
                }
                int i = this.f22463v + 1;
                this.f22463v = i;
                int i2 = this.f22457p;
                if (i2 > 1 || this.f22459r > 0) {
                    if (this.f22459r == 1) {
                        if (i2 == 1) {
                            if (i < this.f22460s + 1) {
                                return;
                            }
                            m19158j();
                            return;
                        } else {
                            if (i < this.f22460s) {
                                return;
                            }
                            m19158j();
                            return;
                        }
                    }
                    return;
                }
            } catch (Throwable th2) {
                int i3 = this.f22463v + 1;
                this.f22463v = i3;
                int i4 = this.f22457p;
                if (i4 <= 1 && this.f22459r <= 0) {
                    m19158j();
                } else if (this.f22459r == 1) {
                    if (i4 == 1) {
                        if (i3 >= this.f22460s + 1) {
                            m19158j();
                        }
                    } else if (i3 >= this.f22460s) {
                        m19158j();
                    }
                }
                throw th2;
            }
        }
        if (!this.f22456o) {
            int i5 = this.f22463v + 1;
            this.f22463v = i5;
            int i6 = this.f22457p;
            if (i6 <= 1 && this.f22459r <= 0) {
                m19158j();
                return;
            }
            if (this.f22459r == 1) {
                if (i6 == 1) {
                    if (i5 >= this.f22460s + 1) {
                        m19158j();
                        return;
                    }
                    return;
                } else {
                    if (i5 >= this.f22460s) {
                        m19158j();
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (TextUtils.isEmpty(this.f22434d)) {
            int i7 = this.f22463v + 1;
            this.f22463v = i7;
            int i8 = this.f22457p;
            if (i8 <= 1 && this.f22459r <= 0) {
                m19158j();
                return;
            }
            if (this.f22459r == 1) {
                if (i8 == 1) {
                    if (i7 >= this.f22460s + 1) {
                        m19158j();
                        return;
                    }
                    return;
                } else {
                    if (i7 >= this.f22460s) {
                        m19158j();
                        return;
                    }
                    return;
                }
            }
            return;
        }
        this.f22444i = true;
        this.f22440g = true;
        Uri uri = Uri.parse(this.f22434d);
        if (uri.getScheme() != null && uri.getScheme().equals("bzopen") && !TextUtils.isEmpty(uri.getHost()) && uri.getPathSegments().size() > 0) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.MAIN");
            intent.setFlags(268435456);
            intent.addCategory("android.intent.category.LAUNCHER");
            String queryParameter = uri.getQueryParameter("flags");
            if (!TextUtils.isEmpty(queryParameter)) {
                try {
                    if (queryParameter.startsWith("0x") || queryParameter.startsWith("0X")) {
                        intent.setFlags(Integer.parseInt(queryParameter.substring(2), 16));
                    } else {
                        intent.setFlags(Integer.parseInt(queryParameter));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            intent.setComponent(new ComponentName(uri.getHost(), uri.getPathSegments().get(0)));
            String queryParameter2 = uri.getQueryParameter("rect");
            if (!TextUtils.isEmpty(queryParameter2)) {
                try {
                    String[] strArrSplit = queryParameter2.split(SymbolExpUtil.SYMBOL_COLON);
                    if (strArrSplit.length == 4) {
                        Rect rect = new Rect();
                        rect.set(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), Integer.parseInt(strArrSplit[3]));
                        intent.setSourceBounds(rect);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            startActivity(intent);
        } else if (this.f22434d.startsWith("hwpps://landingpage")) {
            Intent intent2 = new Intent();
            intent2.setData(uri);
            intent2.addFlags(268435456);
            startActivity(intent2);
        } else if (this.f22434d.startsWith(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK)) {
            Intent uri2 = Intent.parseUri(this.f22434d, 1);
            uri2.addFlags(268435456);
            startActivity(uri2);
        } else {
            Intent intent3 = new Intent("android.intent.action.VIEW", uri);
            intent3.addFlags(805339136);
            startActivity(intent3);
        }
        if (c25948bM19128b != null) {
            List listM25871f = c25948bM19128b.m25871f();
            c25948bM19128b.m25876h(null);
            AbstractC6177em.m21088a(listM25871f);
            List listM25867d = c25948bM19128b.m25867d();
            c25948bM19128b.m25872f(null);
            AbstractC6177em.m21088a(listM25867d);
        }
        int i9 = this.f22463v + 1;
        this.f22463v = i9;
        int i10 = this.f22457p;
        if (i10 > 1 || this.f22459r > 0) {
            if (this.f22459r == 1) {
                if (i10 == 1) {
                    if (i9 < this.f22460s + 1) {
                        return;
                    }
                    m19158j();
                    return;
                } else {
                    if (i9 < this.f22460s) {
                        return;
                    }
                    m19158j();
                    return;
                }
            }
            return;
        }
        m19158j();
    }

    /* JADX INFO: renamed from: j */
    private void m19158j() {
        try {
            RelativeLayout relativeLayout = this.f22452m;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
                this.f22452m.setOnClickListener(null);
            }
            View view = this.f22450l;
            if (view != null) {
                view.setVisibility(8);
                this.f22450l.setOnClickListener(null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: k */
    private void m19160k() {
        C6132d4 c6132d4;
        C6442nj c6442njM20625u;
        C6444nl c6444nlM19112a;
        try {
            if (this.f22465x != null && (c6132d4 = this.f22467z) != null && (c6442njM20625u = c6132d4.m20625u()) != null && !this.f22467z.m20627z()) {
                AbstractC6776y1.d dVarM20600c = this.f22467z.m20600c(2);
                if (dVarM20600c == null) {
                    dVarM20600c = this.f22467z.m20600c(0);
                }
                if (dVarM20600c == null) {
                    return;
                }
                List listM25942k = dVarM20600c.m25942k();
                if (listM25942k != null && listM25942k.size() > 0 && (c6444nlM19112a = m19112a(((AbstractC6776y1.a) listM25942k.get(0)).m25805d())) != null) {
                    String strM23391i = c6444nlM19112a.m23391i();
                    if (!TextUtils.isEmpty(strM23391i)) {
                        c6442njM20625u.m23355c(strM23391i);
                    }
                    String strM23397l = c6444nlM19112a.m23397l();
                    if (!TextUtils.isEmpty(strM23397l)) {
                        c6442njM20625u.m23358d(strM23397l);
                    }
                    String strM23395k = c6444nlM19112a.m23395k();
                    if (!TextUtils.isEmpty(strM23395k)) {
                        c6442njM20625u.m23352b(strM23395k);
                    }
                }
                this.f22445i0 = new C6470oj();
                this.f22445i0.m23530a(this.f22465x, AbstractC6743wo.m25557h(this), AbstractC6743wo.m25556g(this), c6442njM20625u, new C5937d(dVarM20600c));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public boolean m19162l() {
        C6132d4 c6132d4;
        AbstractC6776y1.d dVarM20600c;
        List listM25942k;
        C6444nl c6444nlM19112a;
        try {
            if (this.f22403B != 1 || (c6132d4 = this.f22467z) == null || (dVarM20600c = c6132d4.m20600c(4)) == null || (listM25942k = dVarM20600c.m25942k()) == null || listM25942k.isEmpty() || (c6444nlM19112a = m19112a(((AbstractC6776y1.a) listM25942k.get(0)).m25805d())) == null) {
                return false;
            }
            String strM23391i = c6444nlM19112a.m23391i();
            if (TextUtils.isEmpty(strM23391i)) {
                return false;
            }
            this.f22451l0 = (RelativeLayout) findViewById(C5985R.id.lp_new_privilege_container_rl);
            this.f22453m0 = (CustomRoundImageView) findViewById(C5985R.id.lp_new_privilege_iv);
            this.f22455n0 = (ImageView) findViewById(C5985R.id.lp_new_privilege_close_iv);
            this.f22451l0.setVisibility(0);
            this.f22453m0.setOnClickListener(new ViewOnClickListenerC5939f(dVarM20600c));
            C6549rf.m24132a(this).m24138a(strM23391i, new C5940g());
            this.f22455n0.setOnClickListener(new ViewOnClickListenerC5941h(dVarM20600c));
            this.f22451l0.setOnTouchListener(new ViewOnTouchListenerC5942i());
            m19120a(dVarM20600c, this.f22451l0);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: m */
    private void m19163m() {
        try {
            BZCarouselView bZCarouselView = this.f22408G;
            if (bZCarouselView != null) {
                bZCarouselView.startCarousel();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: n */
    private void m19166n() {
        AbstractC6776y1.b.C25948b c25948bM19128b;
        AbstractC6776y1.b.C25948b c25948bM19128b2;
        try {
            if (this.f22435d0 == 0) {
                return;
            }
            if (!TextUtils.isEmpty(this.f22437e0) && !TextUtils.isEmpty(this.f22439f0)) {
                if (!AbstractC6349kq.m22622a(this, this.f22437e0, this.f22439f0, this.f22441g0) || (c25948bM19128b2 = m19128b()) == null) {
                    return;
                }
                List listM25875h = c25948bM19128b2.m25875h();
                c25948bM19128b2.m25882k(null);
                AbstractC6177em.m21088a(listM25875h);
                return;
            }
            if (TextUtils.isEmpty(this.f22443h0) || !AbstractC6349kq.m22621a(this, this.f22443h0) || (c25948bM19128b = m19128b()) == null) {
                return;
            }
            List listM25875h2 = c25948bM19128b.m25875h();
            c25948bM19128b.m25882k(null);
            AbstractC6177em.m21088a(listM25875h2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: o */
    private void m19168o() {
        try {
            BZCarouselView bZCarouselView = this.f22408G;
            if (bZCarouselView != null) {
                bZCarouselView.stopCarousel();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m19143d() {
        if (this.f22448k == null || TextUtils.isEmpty(this.f22434d) || this.f22414M) {
            return;
        }
        this.f22414M = true;
        String strM24011i = this.f22448k.m24011i();
        if (TextUtils.isEmpty(strM24011i)) {
            return;
        }
        boolean zM24188a = AbstractC6555rl.m24188a(this.f22448k.m24003e());
        this.f22456o = zM24188a;
        if (zM24188a) {
            WebView webView = this.f22428a;
            if (webView != null) {
                webView.setOnTouchListener(new ViewOnTouchListenerC5949p());
            }
            int iM24009h = this.f22448k.m24009h();
            View view = this.f22450l;
            if (view != null && iM24009h == 1) {
                view.setVisibility(0);
                this.f22450l.setOnClickListener(new ViewOnClickListenerC5950q());
            }
            this.f22457p = this.f22448k.m23999c();
            this.f22458q = this.f22448k.m24001d();
            this.f22459r = this.f22448k.m24005f();
            this.f22460s = this.f22448k.m24007g();
            this.f22461t = this.f22448k.m23994a();
            this.f22462u = this.f22448k.m23997b();
            if (!TextUtils.isEmpty(strM24011i)) {
                RelativeLayout relativeLayout = this.f22452m;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
                this.f22452m.setOnClickListener(new ViewOnClickListenerC5951r());
                C6549rf.m24132a(this).m24138a(strM24011i, new C5934a());
            } else {
                RelativeLayout relativeLayout2 = this.f22452m;
                if (relativeLayout2 != null) {
                    relativeLayout2.setVisibility(8);
                }
            }
            if (this.f22457p == 1) {
                int i = this.f22458q;
                if (i == 0 || i == 2) {
                    m19156i();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public boolean m19140c(String str) {
        try {
            List listM20091e = C6076b4.m20076j().m20091e();
            if (listM20091e != null && listM20091e.size() > 0) {
                Iterator it = listM20091e.iterator();
                while (it.hasNext()) {
                    if (str.contains((String) it.next())) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m19134b(String str) {
        return !m19145d(str) || this.f22432c;
    }

    /* JADX INFO: renamed from: a */
    private void m19122a(List list, int i, int i2) {
        if (list == null || list.isEmpty() || this.f22467z == null) {
            return;
        }
        BZCarouselView bZCarouselView = new BZCarouselView(this);
        this.f22408G = bZCarouselView;
        bZCarouselView.setOnContentChangeListener(new C5945l());
        this.f22408G.setImageUrls(list, i, i2);
        this.f22408G.setScrollInterval(this.f22404C);
        this.f22466y.setVisibility(0);
        this.f22466y.addView(this.f22408G);
        this.f22466y.setOnClickListener(new ViewOnClickListenerC5946m());
        this.f22466y.setOnTouchListener(new ViewOnTouchListenerC5947n());
        if (list.size() == 1) {
            m19177a((C6444nl) this.f22406E.get(0));
        }
        m19163m();
    }

    /* JADX INFO: renamed from: b */
    private void m19130b(AbstractC6776y1.d dVar) {
        this.f22433c0 = dVar;
        m19144d(dVar);
        if (!TextUtils.isEmpty(this.f22434d)) {
            AbstractC6776y1.b.C25948b c25948bM19128b = m19128b();
            try {
                this.f22440g = true;
                this.f22444i = true;
                Uri uri = Uri.parse(this.f22434d);
                if (uri.getScheme() != null && uri.getScheme().equals("bzopen") && !TextUtils.isEmpty(uri.getHost()) && uri.getPathSegments().size() > 0) {
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.MAIN");
                    intent.setFlags(268435456);
                    intent.addCategory("android.intent.category.LAUNCHER");
                    String queryParameter = uri.getQueryParameter("flags");
                    if (!TextUtils.isEmpty(queryParameter)) {
                        try {
                            if (!queryParameter.startsWith("0x") && !queryParameter.startsWith("0X")) {
                                intent.setFlags(Integer.parseInt(queryParameter));
                            } else {
                                intent.setFlags(Integer.parseInt(queryParameter.substring(2), 16));
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    intent.setComponent(new ComponentName(uri.getHost(), uri.getPathSegments().get(0)));
                    String queryParameter2 = uri.getQueryParameter("rect");
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        try {
                            String[] strArrSplit = queryParameter2.split(SymbolExpUtil.SYMBOL_COLON);
                            if (strArrSplit.length == 4) {
                                Rect rect = new Rect();
                                rect.set(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), Integer.parseInt(strArrSplit[3]));
                                intent.setSourceBounds(rect);
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                    startActivity(intent);
                } else if (this.f22434d.startsWith("hwpps://landingpage")) {
                    Intent intent2 = new Intent();
                    intent2.setData(uri);
                    intent2.addFlags(268435456);
                    startActivity(intent2);
                } else if (this.f22434d.startsWith(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK)) {
                    Intent uri2 = Intent.parseUri(this.f22434d, 1);
                    uri2.addFlags(268435456);
                    startActivity(uri2);
                } else {
                    Intent intent3 = new Intent("android.intent.action.VIEW", uri);
                    intent3.addFlags(805339136);
                    startActivity(intent3);
                }
                if (c25948bM19128b != null) {
                    List listM25871f = c25948bM19128b.m25871f();
                    c25948bM19128b.m25876h(null);
                    AbstractC6177em.m21088a(listM25871f);
                    List listM25867d = c25948bM19128b.m25867d();
                    c25948bM19128b.m25872f(null);
                    AbstractC6177em.m21088a(listM25867d);
                    return;
                }
                return;
            } catch (Throwable th) {
                th.printStackTrace();
                if (c25948bM19128b != null) {
                    List listM25865c = c25948bM19128b.m25865c();
                    c25948bM19128b.m25870e(null);
                    AbstractC6177em.m21088a(listM25865c);
                }
                m19137c();
                return;
            }
        }
        m19137c();
    }

    /* JADX INFO: renamed from: c */
    private void m19137c() {
        try {
            if (m19154h() && m19152g()) {
                AbstractC6776y1.b.C25948b c25948bM19128b = m19128b();
                int i = this.f22415N;
                if (i == 2) {
                    if (AbstractC6108c8.m20425a(this, this.f22417P)) {
                        AbstractC6108c8.m20429b(this, this.f22417P);
                        if (c25948bM19128b != null) {
                            List listM25877i = c25948bM19128b.m25877i();
                            c25948bM19128b.m25883l(null);
                            AbstractC6177em.m21088a(listM25877i);
                            return;
                        }
                        return;
                    }
                    m19115a((Context) this, 1);
                    return;
                }
                if (i == 5) {
                    if (!TextUtils.isEmpty(this.f22418Q) && AbstractC6108c8.m20425a(this, this.f22418Q)) {
                        AbstractC6108c8.m20429b(this, this.f22418Q);
                        return;
                    }
                    if (AbstractC6578sg.m24490a(this, this.f22420S)) {
                        if (!this.f22429a0 && this.f22431b0 != 0) {
                            m19115a((Context) this, 2);
                            return;
                        }
                        m19125a(this.f22420S, this);
                        if (c25948bM19128b != null) {
                            List listM25877i2 = c25948bM19128b.m25877i();
                            c25948bM19128b.m25883l(null);
                            AbstractC6177em.m21088a(listM25877i2);
                            return;
                        }
                        return;
                    }
                    m19166n();
                    return;
                }
                return;
            }
            m19166n();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewLandingPageActivity$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5935b extends WebViewClient {
        public C5935b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            BeiZiNewLandingPageActivity.this.m19143d();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            try {
                Uri url = webResourceRequest.getUrl();
                if (url == null) {
                    return false;
                }
                String string = url.toString();
                if (!string.startsWith("http")) {
                    if (BeiZiNewLandingPageActivity.this.m19134b(string) && !BeiZiNewLandingPageActivity.this.m19140c(string)) {
                        BeiZiNewLandingPageActivity.this.m19148e(string);
                    }
                    return true;
                }
                Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
                if (requestHeaders == null || requestHeaders.size() == 0) {
                    requestHeaders = new HashMap<>();
                }
                requestHeaders.put("X-Requested-With", "");
                webView.loadUrl(string, requestHeaders);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return true;
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("http")) {
                return false;
            }
            if (!BeiZiNewLandingPageActivity.this.m19134b(str) || BeiZiNewLandingPageActivity.this.m19140c(str)) {
                return true;
            }
            BeiZiNewLandingPageActivity.this.m19148e(str);
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19177a(C6444nl c6444nl) {
        try {
            TextView textView = this.f22409H;
            if (textView == null) {
                return;
            }
            if (c6444nl == null) {
                textView.setVisibility(8);
                return;
            }
            if (!c6444nl.m23400m()) {
                this.f22409H.setVisibility(8);
                return;
            }
            int iM23393j = c6444nl.m23393j();
            if (iM23393j != 2 && iM23393j != 5) {
                this.f22409H.setVisibility(8);
                return;
            }
            this.f22409H.setVisibility(0);
            String strM23377b = c6444nl.m23377b();
            String strM23374a = c6444nl.m23374a();
            String strM23385f = c6444nl.m23385f();
            String strM23381d = c6444nl.m23381d();
            String strM23379c = !TextUtils.isEmpty(strM23381d) ? strM23381d : c6444nl.m23379c();
            String strM23383e = c6444nl.m23383e();
            String strM23387g = c6444nl.m23387g();
            this.f22409H.setText(Html.fromHtml("应用名称：" + strM23377b + " | 开发者：" + strM23374a + " | 应用版本：" + strM23385f + " | <u>权限详情</u> | <u>隐私协议</u> | <u>功能介绍</u>"));
            this.f22409H.setTextColor(Color.parseColor("#999999"));
            this.f22409H.setShadowLayer(1.0f, 1.0f, 1.0f, Color.parseColor("#333333"));
            this.f22409H.setOnClickListener(new ViewOnClickListenerC5948o(strM23377b, strM23383e, strM23379c, strM23387g));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m19145d(String str) {
        List listM20095i = C6076b4.m20076j().m20095i();
        if (listM20095i == null || listM20095i.size() <= 0) {
            return false;
        }
        Iterator it = listM20095i.iterator();
        while (it.hasNext()) {
            if (str.contains((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    private void m19144d(AbstractC6776y1.d dVar) {
        AbstractC6776y1.b bVarM25944m;
        C6132d4 c6132d4;
        this.f22438f = this.f22436e;
        this.f22432c = false;
        this.f22415N = 0;
        this.f22416O = null;
        this.f22417P = null;
        this.f22418Q = null;
        this.f22419R = null;
        this.f22420S = null;
        this.f22421T = null;
        this.f22422U = null;
        this.f22423V = null;
        this.f22424W = null;
        this.f22425X = null;
        this.f22426Y = null;
        this.f22427Z = null;
        this.f22429a0 = false;
        this.f22436e = null;
        this.f22434d = null;
        this.f22435d0 = 0;
        this.f22437e0 = null;
        this.f22439f0 = null;
        this.f22441g0 = null;
        this.f22443h0 = null;
        if (this.f22467z == null || dVar == null || (bVarM25944m = dVar.m25944m()) == null) {
            return;
        }
        this.f22436e = bVarM25944m.m25844p();
        if (TextUtils.isEmpty(this.f22438f)) {
            this.f22438f = this.f22436e;
        }
        this.f22434d = bVarM25944m.m25834k();
        this.f22415N = bVarM25944m.m25840n();
        this.f22416O = bVarM25944m.m25806a();
        this.f22417P = bVarM25944m.m25851t();
        if (this.f22433c0.m25956y() == 0 && (c6132d4 = this.f22467z) != null) {
            this.f22418Q = c6132d4.mo20607e();
        }
        this.f22419R = bVarM25944m.m25814b();
        this.f22420S = bVarM25944m.m25820d();
        this.f22421T = bVarM25944m.m25830i();
        this.f22422U = bVarM25944m.m25817c();
        this.f22423V = bVarM25944m.m25824f();
        this.f22424W = bVarM25944m.m25826g();
        this.f22425X = bVarM25944m.m25828h();
        this.f22426Y = bVarM25944m.m25822e();
        this.f22427Z = bVarM25944m.m25832j();
        AbstractC6776y1.b.a aVarM25836l = bVarM25944m.m25836l();
        if (aVarM25836l != null) {
            if (aVarM25836l.m25855a() == 1) {
                this.f22432c = true;
            }
            if (aVarM25836l.m25857b() == 1) {
                this.f22429a0 = true;
            }
        }
        this.f22435d0 = bVarM25944m.m25842o();
        this.f22437e0 = bVarM25944m.m25848r();
        this.f22439f0 = bVarM25944m.m25850s();
        this.f22441g0 = bVarM25944m.m25846q();
        this.f22443h0 = bVarM25944m.m25854w();
    }

    /* JADX INFO: renamed from: b */
    private AbstractC6776y1.b.C25948b m19128b() {
        AbstractC6776y1.d dVar;
        AbstractC6776y1.b bVarM25944m;
        try {
            if (this.f22467z == null || (dVar = this.f22433c0) == null || (bVarM25944m = dVar.m25944m()) == null) {
                return null;
            }
            return bVarM25944m.m25838m();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m19148e(String str) {
        if (!this.f22440g || this.f22442h) {
            this.f22440g = true;
            Uri uri = AbstractC6586so.m24531b(str) ? null : Uri.parse(str);
            if (uri == null) {
                return;
            }
            this.f22444i = true;
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            intent.setFlags(268435456);
            try {
                startActivity(intent);
                AbstractC6776y1.b.C25948b c25948bM19128b = m19128b();
                if (c25948bM19128b != null) {
                    List listM25871f = c25948bM19128b.m25871f();
                    c25948bM19128b.m25876h(null);
                    AbstractC6177em.m21088a(listM25871f);
                    List listM25867d = c25948bM19128b.m25867d();
                    c25948bM19128b.m25872f(null);
                    AbstractC6177em.m21088a(listM25867d);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m19139c(AbstractC6776y1.d dVar) {
        C6641un c6641unM25955x;
        FrameLayout frameLayout;
        try {
            View view = this.f22449k0;
            if (view != null && (frameLayout = this.f22466y) != null) {
                frameLayout.removeView(view);
                this.f22449k0 = null;
            }
            C6669vn c6669vn = this.f22447j0;
            if (c6669vn != null) {
                c6669vn.m25093k();
                this.f22447j0 = null;
            }
            if (dVar == null || C6508q1.m23854i().m23881v() || (c6641unM25955x = dVar.m25955x()) == null) {
                return;
            }
            int iM24797g = c6641unM25955x.m24797g();
            int iM24800i = c6641unM25955x.m24800i();
            double dM24802k = c6641unM25955x.m24802k();
            double dM24801j = c6641unM25955x.m24801j();
            int iM24799h = c6641unM25955x.m24799h();
            int iM24784b = c6641unM25955x.m24784b();
            double dM24790d = c6641unM25955x.m24790d();
            double dM24787c = c6641unM25955x.m24787c();
            int iM24781a = c6641unM25955x.m24781a();
            int iM24793e = c6641unM25955x.m24793e();
            int iM24795f = c6641unM25955x.m24795f();
            boolean z = true;
            if (iM24793e != 1 || iM24784b <= 0 || dM24790d <= 0.0d || dM24787c <= 0.0d) {
                z = false;
            }
            boolean zM20575A = this.f22467z.m20575A();
            AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean = new AdSpacesBean.BuyerBean.ShakeViewBean();
            if (zM20575A && z) {
                shakeViewBean.setShakeCount(iM24784b);
                shakeViewBean.setShakeStartAmplitude(dM24790d);
                shakeViewBean.setShakeEndAmplitude(dM24787c);
                shakeViewBean.setRegulatoryAngle(iM24781a);
            } else {
                shakeViewBean.setShakeCount(iM24800i);
                shakeViewBean.setShakeStartAmplitude(dM24802k);
                shakeViewBean.setShakeEndAmplitude(dM24801j);
                shakeViewBean.setRegulatoryAngle(iM24799h);
            }
            C6669vn c6669vn2 = new C6669vn(this, shakeViewBean, null, dVar.m25923b());
            this.f22447j0 = c6669vn2;
            View viewM25078a = c6669vn2.m25078a(this.f22466y);
            this.f22449k0 = viewM25078a;
            if (viewM25078a != null) {
                if (iM24797g == 0) {
                    viewM25078a.setVisibility(4);
                } else {
                    viewM25078a.setVisibility(0);
                }
            }
            this.f22447j0.m25083a(new C5938e(iM24795f, dVar));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19114a() {
        try {
            WebView webView = this.f22428a;
            if (webView != null) {
                webView.destroy();
            }
            finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m19115a(Context context, int i) {
        try {
            File fileM20433f = AbstractC6108c8.m20433f(context);
            String absolutePath = "";
            if (fileM20433f != null) {
                absolutePath = fileM20433f.getAbsolutePath();
            }
            String str = absolutePath;
            AbstractC6776y1.b.C25948b c25948bM19128b = m19128b();
            ApkBean apkBean = new ApkBean(this.f22420S, this.f22417P + ".apk", this.f22417P, str, this.f22416O, this.f22419R, context.getPackageName() + ".bz.fileprovider", c25948bM19128b, this.f22421T, this.f22422U, this.f22423V, this.f22424W, this.f22425X, this.f22426Y, this.f22427Z);
            apkBean.setSendLocalBroadcast(true);
            Bundle bundle = new Bundle();
            bundle.putSerializable("apkBean", apkBean);
            bundle.putInt("type", i);
            bundle.putBoolean("isCanJump", this.f22432c);
            bundle.putBoolean("isDownload", m19154h());
            if (i == 2) {
                if (c25948bM19128b != null) {
                    bundle.putStringArrayList("openList", (ArrayList) c25948bM19128b.m25877i());
                }
                bundle.putString("landingPageUrl", this.f22436e);
            }
            if (!TextUtils.isEmpty(this.f22434d)) {
                bundle.putString("deeplinkUrl", this.f22434d);
            }
            Serializable serializable = this.f22448k;
            if (serializable != null) {
                bundle.putSerializable("lpOptimizeModule", serializable);
            }
            bundle.putBoolean("isForbidOpenLandingPage", true);
            Intent intent = new Intent(context, (Class<?>) BeiZiDownloadDialogActivity.class);
            intent.putExtra("data", bundle);
            intent.setFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m19125a(String str, Context context) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.setFlags(268435456);
        try {
            context.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private C6444nl m19112a(String str) {
        try {
            if (!TextUtils.isEmpty(str) && str.startsWith("{")) {
                JSONObject jSONObject = new JSONObject(str);
                String strM23993e = jSONObject.has("title") ? AbstractC6523qg.m23993e(jSONObject, "title") : null;
                String strM23993e2 = jSONObject.has("desc") ? AbstractC6523qg.m23993e(jSONObject, "desc") : null;
                String strM23993e3 = jSONObject.has("appIcon") ? AbstractC6523qg.m23993e(jSONObject, "appIcon") : null;
                String strM23993e4 = jSONObject.has("Image") ? AbstractC6523qg.m23993e(jSONObject, "Image") : null;
                C6444nl c6444nl = new C6444nl();
                c6444nl.m23399m(strM23993e);
                c6444nl.m23398l(strM23993e2);
                c6444nl.m23394j(strM23993e3);
                c6444nl.m23396k(strM23993e4);
                return c6444nl;
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19120a(AbstractC6776y1.d dVar, ViewGroup viewGroup) {
        C6132d4 c6132d4;
        if (dVar == null) {
            return;
        }
        try {
            if (dVar.m25956y() == 0 || (c6132d4 = this.f22467z) == null || viewGroup == null) {
                return;
            }
            c6132d4.m20587a(dVar, viewGroup);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19121a(AbstractC6776y1.d dVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i) {
        if (dVar == null) {
            return;
        }
        try {
            if (this.f22467z == null) {
                return;
            }
            if (dVar.m25956y() != 0) {
                C6245h5 c6245h5 = new C6245h5();
                c6245h5.m21776g(str);
                c6245h5.m21768c(str5);
                c6245h5.m21778h(str2);
                c6245h5.m21770d(str6);
                c6245h5.m21772e(str3);
                c6245h5.m21764a(str7);
                c6245h5.m21774f(str4);
                c6245h5.m21766b(str8);
                this.f22467z.m20588a(dVar, this.f22466y, c6245h5, String.valueOf(System.currentTimeMillis()), String.valueOf(System.currentTimeMillis() + 10), i);
            }
            m19130b(dVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19119a(AbstractC6776y1.d dVar) {
        try {
            int[] iArr = new int[2];
            int width = this.f22466y.getWidth();
            int height = this.f22466y.getHeight();
            this.f22466y.getLocationOnScreen(iArr);
            int[] iArrM24190b = AbstractC6555rl.m24190b(width / 2, height / 2);
            m19121a(dVar, String.valueOf(iArrM24190b[0]), String.valueOf(iArrM24190b[1]), String.valueOf(iArrM24190b[0] + iArr[0]), String.valueOf(iArrM24190b[1] + iArr[1]), String.valueOf(iArrM24190b[0]), String.valueOf(iArrM24190b[1]), String.valueOf(iArrM24190b[0] + iArr[0]), String.valueOf(iArrM24190b[1] + iArr[1]), 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
