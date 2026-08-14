package com.octopus.p1218ad.internal.p1259b;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaPlayer;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.octopus.p1218ad.C17080R;
import com.octopus.p1218ad.C17098c;
import com.octopus.p1218ad.NativeAdResponse;
import com.octopus.p1218ad.Octopus;
import com.octopus.p1218ad.OnSensorListener;
import com.octopus.p1218ad.internal.C17253d;
import com.octopus.p1218ad.internal.C17296g;
import com.octopus.p1218ad.internal.C17297h;
import com.octopus.p1218ad.internal.C17298i;
import com.octopus.p1218ad.internal.C17300k;
import com.octopus.p1218ad.internal.C17303n;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.internal.C17324y;
import com.octopus.p1218ad.internal.EnumC17305p;
import com.octopus.p1218ad.internal.nativead.NativeAdEventListener;
import com.octopus.p1218ad.internal.nativead.NativeAdShownListener;
import com.octopus.p1218ad.internal.p1260c.AbstractC17236d;
import com.octopus.p1218ad.internal.p1260c.C17243k;
import com.octopus.p1218ad.internal.p1260c.C17249q;
import com.octopus.p1218ad.internal.p1261d.C17272h;
import com.octopus.p1218ad.internal.p1261d.InterfaceC17285u;
import com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a;
import com.octopus.p1218ad.internal.p1264e.ViewOnTouchListenerC17294h;
import com.octopus.p1218ad.internal.utilities.ImageManager;
import com.octopus.p1218ad.internal.utilities.ViewUtil;
import com.octopus.p1218ad.internal.video.VideoStateListener;
import com.octopus.p1218ad.listener.OnCpaListener;
import com.octopus.p1218ad.model.AdLogoInfo;
import com.octopus.p1218ad.model.ComplianceInfo;
import com.octopus.p1218ad.model.ShakeValue;
import com.octopus.p1218ad.p1219a.C17085a;
import com.octopus.p1218ad.p1219a.C17087c;
import com.octopus.p1218ad.p1219a.C17088d;
import com.octopus.p1218ad.p1220b.C17095a;
import com.octopus.p1218ad.p1220b.InterfaceC17096b;
import com.octopus.p1218ad.p1232d.C17182d;
import com.octopus.p1218ad.p1232d.C17187i;
import com.octopus.p1218ad.p1232d.C17190l;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.octopus.p1218ad.utils.ThreadUtils;
import com.octopus.p1218ad.widget.RegionClickView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import mtopsdk.xstate.util.XStateConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.octopus.ad.internal.b.e */
/* JADX INFO: compiled from: OctopusNativeAdResponse.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17229e implements NativeAdResponse {

    /* JADX INFO: renamed from: A */
    private Boolean f63348A;

    /* JADX INFO: renamed from: D */
    private String f63351D;

    /* JADX INFO: renamed from: E */
    private HashMap<String, Object> f63352E;

    /* JADX INFO: renamed from: L */
    private AdLogoInfo f63359L;

    /* JADX INFO: renamed from: M */
    private AdLogoInfo f63360M;

    /* JADX INFO: renamed from: N */
    private C17230f f63361N;

    /* JADX INFO: renamed from: O */
    private C17227c f63362O;

    /* JADX INFO: renamed from: P */
    private Context f63363P;

    /* JADX INFO: renamed from: Q */
    private AppCompatTextView f63364Q;

    /* JADX INFO: renamed from: R */
    private C17087c.v f63365R;

    /* JADX INFO: renamed from: S */
    private C17190l f63366S;

    /* JADX INFO: renamed from: T */
    private View f63367T;

    /* JADX INFO: renamed from: U */
    private VideoView f63368U;

    /* JADX INFO: renamed from: V */
    private TextureView f63369V;

    /* JADX INFO: renamed from: W */
    private ImageView f63370W;

    /* JADX INFO: renamed from: X */
    private LinearLayout f63371X;

    /* JADX INFO: renamed from: Y */
    private MediaPlayer f63372Y;

    /* JADX INFO: renamed from: Z */
    private ProgressBar f63373Z;

    /* JADX INFO: renamed from: a */
    private NativeAdResponse.EnumC17079b f63374a;

    /* JADX INFO: renamed from: aA */
    private C17324y f63375aA;

    /* JADX INFO: renamed from: aB */
    private C17296g f63376aB;

    /* JADX INFO: renamed from: aC */
    private C17297h f63377aC;

    /* JADX INFO: renamed from: aD */
    private ArrayList<C17303n> f63378aD;

    /* JADX INFO: renamed from: aE */
    private List<? extends View> f63379aE;

    /* JADX INFO: renamed from: aF */
    private OnSensorListener f63380aF;

    /* JADX INFO: renamed from: aG */
    private OnCpaListener f63381aG;

    /* JADX INFO: renamed from: aH */
    private C17095a f63382aH;

    /* JADX INFO: renamed from: aI */
    private C17300k.a f63383aI;

    /* JADX INFO: renamed from: aJ */
    private C17087c.b f63384aJ;

    /* JADX INFO: renamed from: aK */
    private ComplianceInfo f63385aK;

    /* JADX INFO: renamed from: aa */
    private Handler f63386aa;

    /* JADX INFO: renamed from: ab */
    private Runnable f63387ab;

    /* JADX INFO: renamed from: ac */
    private C17085a f63388ac;

    /* JADX INFO: renamed from: ad */
    private String f63389ad;

    /* JADX INFO: renamed from: ae */
    private boolean f63390ae;

    /* JADX INFO: renamed from: af */
    private boolean f63391af;

    /* JADX INFO: renamed from: ag */
    private boolean f63392ag;

    /* JADX INFO: renamed from: ah */
    private boolean f63393ah;

    /* JADX INFO: renamed from: ai */
    private boolean f63394ai;

    /* JADX INFO: renamed from: aj */
    private boolean f63395aj;

    /* JADX INFO: renamed from: am */
    private boolean f63398am;

    /* JADX INFO: renamed from: an */
    private int f63399an;

    /* JADX INFO: renamed from: ap */
    private int f63401ap;

    /* JADX INFO: renamed from: aq */
    private ViewGroup f63402aq;

    /* JADX INFO: renamed from: ar */
    private View f63403ar;

    /* JADX INFO: renamed from: as */
    private View f63404as;

    /* JADX INFO: renamed from: at */
    private List<View> f63405at;

    /* JADX INFO: renamed from: au */
    private List<View> f63406au;

    /* JADX INFO: renamed from: av */
    private NativeAdEventListener f63407av;

    /* JADX INFO: renamed from: aw */
    private VideoStateListener f63408aw;

    /* JADX INFO: renamed from: ax */
    private View.OnClickListener f63409ax;

    /* JADX INFO: renamed from: ay */
    private View.OnTouchListener f63410ay;

    /* JADX INFO: renamed from: az */
    private View.OnClickListener f63411az;

    /* JADX INFO: renamed from: b */
    private String f63412b;

    /* JADX INFO: renamed from: c */
    private String f63413c;

    /* JADX INFO: renamed from: d */
    private String f63414d;

    /* JADX INFO: renamed from: e */
    private String f63415e;

    /* JADX INFO: renamed from: f */
    private Bitmap f63416f;

    /* JADX INFO: renamed from: g */
    private Bitmap f63417g;

    /* JADX INFO: renamed from: h */
    private String f63418h;

    /* JADX INFO: renamed from: i */
    private String f63419i;

    /* JADX INFO: renamed from: j */
    private String f63420j;

    /* JADX INFO: renamed from: k */
    private double f63421k;

    /* JADX INFO: renamed from: l */
    private String f63422l;

    /* JADX INFO: renamed from: m */
    private int f63423m;

    /* JADX INFO: renamed from: n */
    private int f63424n;

    /* JADX INFO: renamed from: o */
    private boolean f63425o;

    /* JADX INFO: renamed from: p */
    private boolean f63426p;

    /* JADX INFO: renamed from: q */
    private boolean f63427q;

    /* JADX INFO: renamed from: r */
    private boolean f63428r;

    /* JADX INFO: renamed from: t */
    private boolean f63430t;

    /* JADX INFO: renamed from: u */
    private boolean f63431u;

    /* JADX INFO: renamed from: w */
    private boolean f63433w;

    /* JADX INFO: renamed from: x */
    private boolean f63434x;

    /* JADX INFO: renamed from: s */
    private boolean f63429s = false;

    /* JADX INFO: renamed from: v */
    private boolean f63432v = false;

    /* JADX INFO: renamed from: y */
    private int f63435y = 0;

    /* JADX INFO: renamed from: z */
    private int f63436z = 0;

    /* JADX INFO: renamed from: B */
    private boolean f63349B = false;

    /* JADX INFO: renamed from: C */
    private boolean f63350C = false;

    /* JADX INFO: renamed from: F */
    private boolean f63353F = false;

    /* JADX INFO: renamed from: G */
    private final ArrayList<String> f63354G = new ArrayList<>();

    /* JADX INFO: renamed from: H */
    private final ArrayList<String> f63355H = new ArrayList<>();

    /* JADX INFO: renamed from: I */
    private final ArrayList<String> f63356I = new ArrayList<>();

    /* JADX INFO: renamed from: J */
    private ArrayList<String> f63357J = new ArrayList<>();

    /* JADX INFO: renamed from: K */
    private ArrayList<String> f63358K = new ArrayList<>();

    /* JADX INFO: renamed from: ak */
    private boolean f63396ak = true;

    /* JADX INFO: renamed from: al */
    private boolean f63397al = true;

    /* JADX INFO: renamed from: ao */
    private int f63400ao = 0;

    /* JADX INFO: renamed from: a */
    public void m74883a(Context context) {
        this.f63363P = context;
        if (context == null) {
            this.f63363P = C17306q.m75560a().m75598l();
        }
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public void setNativeInfoListView(List<? extends View> list) {
        this.f63379aE = list;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public List<? extends View> getNativeInfoListView() {
        return this.f63379aE;
    }

    /* JADX INFO: renamed from: a */
    public void m74887a(AdLogoInfo adLogoInfo) {
        this.f63359L = adLogoInfo;
    }

    /* JADX INFO: renamed from: b */
    public void m74892b(AdLogoInfo adLogoInfo) {
        this.f63360M = adLogoInfo;
    }

    /* JADX INFO: renamed from: a */
    public void m74880a(int i) {
        this.f63424n = i;
    }

    /* JADX INFO: renamed from: a */
    public int m74879a() {
        return this.f63424n;
    }

    /* JADX INFO: renamed from: b */
    public C17230f m74890b() {
        return this.f63361N;
    }

    /* JADX INFO: renamed from: a */
    public static C17229e m74806a(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return null;
        }
        ArrayList<String> arrayListM75120a = C17243k.m75120a(C17243k.m75123a(jSONObject, "ImpressionTrackers"));
        C17229e c17229e = new C17229e();
        if (arrayListM75120a != null) {
            c17229e.f63357J = arrayListM75120a;
        }
        c17229e.f63412b = C17243k.m75127c(jSONObject, "Headline");
        c17229e.f63413c = C17243k.m75127c(jSONObject, "Body");
        c17229e.f63414d = C17243k.m75127c(jSONObject, "Image");
        c17229e.f63419i = C17243k.m75127c(jSONObject, "Cover");
        c17229e.f63435y = C17243k.m75128d(jSONObject, "LayoutType");
        c17229e.f63431u = C17243k.m75131g(jSONObject, "IsShowClose");
        JSONArray jSONArrayM75123a = C17243k.m75123a(jSONObject, "Images");
        JSONArray jSONArrayM75123a2 = C17243k.m75123a(jSONObject, "Videos");
        JSONArray jSONArrayM75123a3 = C17243k.m75123a(jSONObject, "Texts");
        if (jSONArrayM75123a != null) {
            for (int i = 0; i < jSONArrayM75123a.length(); i++) {
                c17229e.f63354G.add((String) jSONArrayM75123a.get(i));
            }
        }
        if (jSONArrayM75123a2 != null) {
            for (int i2 = 0; i2 < jSONArrayM75123a2.length(); i2++) {
                c17229e.f63355H.add((String) jSONArrayM75123a2.get(i2));
            }
        }
        if (jSONArrayM75123a3 != null) {
            for (int i3 = 0; i3 < jSONArrayM75123a3.length(); i3++) {
                c17229e.f63356I.add((String) jSONArrayM75123a3.get(i3));
            }
        }
        if (jSONObject.has("AppIcon")) {
            c17229e.f63374a = NativeAdResponse.EnumC17079b.APP_INSTALL;
            c17229e.f63415e = C17243k.m75127c(jSONObject, "AppIcon");
            c17229e.f63420j = C17243k.m75127c(jSONObject, "Action");
            c17229e.f63421k = C17243k.m75130f(jSONObject, "Star");
            c17229e.f63422l = C17243k.m75127c(jSONObject, "Store");
            c17229e.f63423m = C17243k.m75128d(jSONObject, "Price");
        } else {
            c17229e.f63374a = NativeAdResponse.EnumC17079b.CONTENT;
            c17229e.f63415e = C17243k.m75127c(jSONObject, "Logo");
            c17229e.f63420j = C17243k.m75127c(jSONObject, "Action");
            c17229e.f63351D = C17243k.m75127c(jSONObject, "Advertiser");
        }
        ArrayList<String> arrayListM75120a2 = C17243k.m75120a(C17243k.m75123a(jSONObject, "ClickTrackers"));
        if (arrayListM75120a2 != null) {
            c17229e.f63358K = arrayListM75120a2;
        }
        c17229e.f63352E = C17243k.m75122a(C17243k.m75126b(jSONObject, TypedValues.Custom.NAME));
        return c17229e;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public ArrayList<String> getImageUrls() {
        return this.f63354G;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public ArrayList<String> getVideoUrls() {
        return this.f63355H;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public ArrayList<String> getTextList() {
        return this.f63356I;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public void bindView(ViewGroup viewGroup, NativeAdEventListener nativeAdEventListener) {
        this.f63394ai = true;
        this.f63402aq = viewGroup;
        this.f63407av = nativeAdEventListener;
        m74845j();
        C17230f c17230f = this.f63361N;
        if (c17230f != null) {
            c17230f.m74999b();
        }
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public void bindUnifiedView(ViewGroup viewGroup, List<View> list, NativeAdEventListener nativeAdEventListener) {
        bindUnifiedView(viewGroup, list, null, nativeAdEventListener);
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public void bindUnifiedView(ViewGroup viewGroup, List<View> list, List<View> list2, NativeAdEventListener nativeAdEventListener) {
        this.f63394ai = true;
        this.f63402aq = viewGroup;
        this.f63407av = nativeAdEventListener;
        this.f63405at = list;
        this.f63406au = list2;
        m74848k();
        C17230f c17230f = this.f63361N;
        if (c17230f != null) {
            c17230f.m74999b();
        }
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public void setNativeAdEventListener(NativeAdEventListener nativeAdEventListener) {
        this.f63396ak = false;
        if (this.f63363P == null) {
            this.f63363P = C17306q.m75560a().m75598l();
        }
        this.f63394ai = false;
        FrameLayout frameLayout = new FrameLayout(this.f63363P);
        this.f63402aq = frameLayout;
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f63407av = nativeAdEventListener;
        C17230f c17230f = this.f63361N;
        if (c17230f != null) {
            if (c17230f.m75016m() == EnumC17305p.DRAW) {
                m74849l();
            } else if (this.f63361N.m75016m() == EnumC17305p.BANNER) {
                m74852m();
            } else {
                m74845j();
            }
            this.f63361N.m74999b();
        }
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public void setVideoStateListener(VideoStateListener videoStateListener) {
        this.f63408aw = videoStateListener;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public ShakeValue getShakeValue() {
        C17230f c17230f = this.f63361N;
        if (c17230f != null) {
            return c17230f.m74983aa();
        }
        return null;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public Map<String, Object> getMediaExtraInfo() {
        C17230f c17230f = this.f63361N;
        if (c17230f != null) {
            return c17230f.m74984ab();
        }
        return Collections.emptyMap();
    }

    /* JADX INFO: renamed from: j */
    private void m74845j() {
        if (this.f63402aq != null) {
            m74867u();
            int i = this.f63435y;
            if (i == 1) {
                m74809a(C17080R.layout.oct_native_text_above_img, 1.4f);
                return;
            }
            if (i == 2) {
                m74809a(C17080R.layout.oct_native_text_below_img, 1.4f);
                return;
            }
            if (i == 3) {
                m74809a(C17080R.layout.oct_native_text_right_img, 4.74f);
                return;
            } else if (i == 4) {
                m74809a(C17080R.layout.oct_native_text_left_img, 4.74f);
                return;
            } else {
                m74809a(C17080R.layout.oct_native_one_img, 1.78f);
                return;
            }
        }
        NativeAdEventListener nativeAdEventListener = this.f63407av;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onAdRenderFailed(80101);
        }
        C17230f c17230f = this.f63361N;
        if (c17230f != null) {
            c17230f.m74979a("AdContainer is null");
        }
    }

    /* JADX INFO: renamed from: k */
    private void m74848k() {
        if (this.f63402aq != null) {
            m74901e();
            m74867u();
            return;
        }
        NativeAdEventListener nativeAdEventListener = this.f63407av;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onAdRenderFailed(80101);
        }
        C17230f c17230f = this.f63361N;
        if (c17230f != null) {
            c17230f.m74979a("AdContainer is null");
        }
    }

    /* JADX INFO: renamed from: l */
    private void m74849l() {
        if (this.f63402aq != null) {
            m74867u();
            View viewInflate = LayoutInflater.from(this.f63402aq.getContext()).inflate(C17080R.layout.oct_layout_draw, this.f63402aq);
            this.f63403ar = viewInflate;
            this.f63399an = ViewUtil.getScreenWidth(viewInflate.getContext());
            m74808a(1.0f);
            return;
        }
        NativeAdEventListener nativeAdEventListener = this.f63407av;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onAdRenderFailed(80101);
        }
        C17230f c17230f = this.f63361N;
        if (c17230f != null) {
            c17230f.m74979a("AdContainer is null");
        }
    }

    /* JADX INFO: renamed from: m */
    private void m74852m() {
        int i;
        if (this.f63402aq != null) {
            m74867u();
            if (isVideo()) {
                i = C17080R.layout.oct_layout_banner_video;
            } else {
                i = C17080R.layout.oct_layout_banner;
            }
            m74809a(i, 6.4f);
            return;
        }
        NativeAdEventListener nativeAdEventListener = this.f63407av;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onAdRenderFailed(80101);
        }
        C17230f c17230f = this.f63361N;
        if (c17230f != null) {
            c17230f.m74979a("AdContainer is null");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m74809a(int i, float f) {
        ViewGroup viewGroup = this.f63402aq;
        if (viewGroup != null) {
            try {
                View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i, (ViewGroup) null);
                this.f63403ar = viewInflate;
                if (this.f63399an > 0) {
                    int i2 = this.f63399an;
                    this.f63402aq.addView(this.f63403ar, new ViewGroup.LayoutParams(i2, (int) (i2 / f)));
                } else {
                    this.f63402aq.addView(viewInflate);
                }
                m74808a(f);
                return;
            } catch (Exception e) {
                NativeAdEventListener nativeAdEventListener = this.f63407av;
                if (nativeAdEventListener != null) {
                    nativeAdEventListener.onAdRenderFailed(80101);
                }
                C17230f c17230f = this.f63361N;
                if (c17230f != null) {
                    c17230f.m74979a(e.getMessage());
                    return;
                }
                return;
            }
        }
        NativeAdEventListener nativeAdEventListener2 = this.f63407av;
        if (nativeAdEventListener2 != null) {
            nativeAdEventListener2.onAdRenderFailed(80101);
        }
        C17230f c17230f2 = this.f63361N;
        if (c17230f2 != null) {
            c17230f2.m74979a("AdContainer is null");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m74808a(final float f) {
        View view;
        if (this.f63402aq == null || (view = this.f63403ar) == null) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) view.findViewById(C17080R.id.fl_container);
        ImageView imageView = (ImageView) this.f63403ar.findViewById(C17080R.id.ad_image);
        TextView textView = (TextView) this.f63403ar.findViewById(C17080R.id.ad_feedback);
        FrameLayout frameLayout2 = (FrameLayout) this.f63403ar.findViewById(C17080R.id.ad_compliance);
        ImageView imageView2 = (ImageView) this.f63403ar.findViewById(C17080R.id.ad_logo);
        ImageView imageView3 = (ImageView) this.f63403ar.findViewById(C17080R.id.ad_logo_text);
        ImageView imageView4 = (ImageView) this.f63403ar.findViewById(C17080R.id.ad_close);
        TextView textView2 = (TextView) this.f63403ar.findViewById(C17080R.id.ad_title);
        TextView textView3 = (TextView) this.f63403ar.findViewById(C17080R.id.ad_action);
        this.f63368U = (VideoView) this.f63403ar.findViewById(C17080R.id.ad_video);
        this.f63369V = (TextureView) this.f63403ar.findViewById(C17080R.id.ad_texture);
        this.f63373Z = (ProgressBar) this.f63403ar.findViewById(C17080R.id.ad_loading);
        if (!TextUtils.isEmpty(getTitle())) {
            textView2.setText(getTitle());
        }
        if (!TextUtils.isEmpty(getButtonText())) {
            textView3.setText(getButtonText());
        }
        if (!TextUtils.isEmpty(getLogoUrl()) && getLogoUrl().endsWith("octlogo.png")) {
            imageView2.setImageResource(C17080R.drawable.oct_logo);
        } else {
            ImageManager.with(null).load(getLogoUrl()).into(imageView2);
        }
        if (!TextUtils.isEmpty(getTextLogoUrl()) && getTextLogoUrl().endsWith("remdad.png")) {
            imageView3.setImageResource(C17080R.drawable.oct_logo_text);
        } else {
            ImageManager.with(null).load(getTextLogoUrl()).into(imageView3);
        }
        this.f63405at = new ArrayList();
        if (this.f63431u) {
            imageView4.setVisibility(0);
            ArrayList arrayList = new ArrayList();
            this.f63406au = arrayList;
            arrayList.add(imageView4);
        } else {
            imageView4.setVisibility(8);
        }
        if (this.f63399an == 0) {
            this.f63398am = true;
        }
        if (this.f63398am) {
            this.f63402aq.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.octopus.ad.internal.b.e.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    try {
                        if (C17229e.this.f63402aq != null) {
                            C17229e.this.f63402aq.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                            int width = C17229e.this.f63402aq.getWidth();
                            if (width <= 0 || width == C17229e.this.f63399an) {
                                return;
                            }
                            C17229e.this.f63403ar.getLayoutParams().width = width;
                            C17229e.this.f63403ar.getLayoutParams().height = (int) (width / f);
                        }
                    } catch (Exception e) {
                        C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                    }
                }
            });
        }
        this.f63402aq.post(new AnonymousClass12(f, imageView2, imageView3, textView2, imageView4, textView3, textView, frameLayout, imageView, frameLayout2));
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.b.e$12, reason: invalid class name */
    /* JADX INFO: compiled from: OctopusNativeAdResponse.java */
    public class AnonymousClass12 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ float f63441a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ImageView f63442b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ImageView f63443c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ TextView f63444d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ ImageView f63445e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ TextView f63446f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ TextView f63447g;

        /* JADX INFO: renamed from: h */
        final /* synthetic */ FrameLayout f63448h;

        /* JADX INFO: renamed from: i */
        final /* synthetic */ ImageView f63449i;

        /* JADX INFO: renamed from: j */
        final /* synthetic */ FrameLayout f63450j;

        public AnonymousClass12(float f, ImageView imageView, ImageView imageView2, TextView textView, ImageView imageView3, TextView textView2, TextView textView3, FrameLayout frameLayout, ImageView imageView4, FrameLayout frameLayout2) {
            this.f63441a = f;
            this.f63442b = imageView;
            this.f63443c = imageView2;
            this.f63444d = textView;
            this.f63445e = imageView3;
            this.f63446f = textView2;
            this.f63447g = textView3;
            this.f63448h = frameLayout;
            this.f63449i = imageView4;
            this.f63450j = frameLayout2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C17229e.this.f63402aq == null) {
                return;
            }
            if (C17229e.this.f63399an <= 0) {
                C17229e c17229e = C17229e.this;
                c17229e.f63399an = c17229e.f63403ar.getWidth();
                if (C17229e.this.f63399an <= 0) {
                    C17229e c17229e2 = C17229e.this;
                    c17229e2.f63399an = ViewUtil.getScreenWidth(c17229e2.f63403ar.getContext());
                    C17229e.this.f63403ar.getLayoutParams().width = C17229e.this.f63399an;
                }
                C17229e.this.f63403ar.getLayoutParams().height = (int) (C17229e.this.f63399an / this.f63441a);
            }
            Log.i("native_size", "adWidth:" + C17229e.this.f63399an + "  adHeight:" + C17229e.this.f63403ar.getLayoutParams().height);
            int iPx2dip = ViewUtil.px2dip(C17229e.this.f63402aq.getContext(), (float) C17229e.this.f63399an);
            float f = iPx2dip > 0 ? iPx2dip / 360.0f : 1.0f;
            float f2 = f <= 1.0f ? f : 1.0f;
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f63442b);
            arrayList.add(this.f63443c);
            arrayList.add(this.f63444d);
            arrayList.add(this.f63445e);
            arrayList.add(this.f63446f);
            arrayList.add(this.f63447g);
            arrayList.add(C17229e.this.f63373Z);
            C17229e.this.m74823a((ArrayList<View>) arrayList, f2);
            if (C17229e.this.f63385aK != null) {
                C17229e c17229e3 = C17229e.this;
                c17229e3.f63364Q = ViewUtil.createComplianceView(c17229e3.f63402aq.getContext(), C17229e.this.f63385aK, f2, true);
                if (C17229e.this.f63435y == 3 || C17229e.this.f63435y == 4) {
                    C17229e.this.f63364Q.post(new Runnable() { // from class: com.octopus.ad.internal.b.e.12.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C17229e.this.f63403ar.getLayoutParams().height += C17229e.this.f63364Q.getHeight();
                        }
                    });
                }
            }
            if (C17229e.this.isVideo()) {
                if (!C17229e.this.getVideoUrls().isEmpty()) {
                    this.f63448h.setBackgroundColor(-16777216);
                    if (C17229e.this.f63391af) {
                        C17229e.this.f63369V.setVisibility(0);
                        C17229e.this.m74860q();
                    } else {
                        C17229e.this.f63368U.setVisibility(0);
                        C17229e.this.m74858p();
                    }
                }
            } else if (!TextUtils.isEmpty(C17229e.this.getImageUrl())) {
                ImageManager.with(null).getBitmap(C17229e.this.getImageUrl(), new AnonymousClass2());
            }
            C17229e.this.m74814a(this.f63450j);
            C17229e.this.m74812a((ViewGroup) this.f63448h);
            C17229e.this.m74810a(this.f63446f);
            C17229e.this.m74901e();
            if (Octopus.getCustomController() == null || Octopus.getCustomController().isShowFeedBack()) {
                final String strM75155a = C17249q.m75155a("https://www.adintl.cn/sdkFeedback.html?slotId=${SLOT_ID}&sdkVersion=${SDK_VERSION}&deviceId=${DEVICE_ID}", C17229e.this.f63361N.m75008e(), Octopus.getOaid(C17229e.this.f63363P));
                this.f63447g.setOnClickListener(new View.OnClickListener() { // from class: com.octopus.ad.internal.b.e.12.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        ViewUtil.openLocalBrowser(strM75155a, 0);
                        if (C17229e.this.f63361N != null) {
                            C17229e.this.f63361N.m75003c();
                        }
                    }
                });
            } else {
                this.f63447g.setVisibility(8);
            }
        }

        /* JADX INFO: renamed from: com.octopus.ad.internal.b.e$12$2, reason: invalid class name */
        /* JADX INFO: compiled from: OctopusNativeAdResponse.java */
        public class AnonymousClass2 implements ImageManager.BitmapLoadedListener {
            public AnonymousClass2() {
            }

            @Override // com.octopus.ad.internal.utilities.ImageManager.BitmapLoadedListener
            public void onBitmapLoaded(final Bitmap bitmap) {
                C17182d.m74515a(C17229e.this.f63363P, bitmap, new C17182d.a() { // from class: com.octopus.ad.internal.b.e.12.2.1
                    @Override // com.octopus.p1218ad.p1232d.C17182d.a
                    /* JADX INFO: renamed from: a */
                    public void mo74516a(final Bitmap bitmap2) {
                        ThreadUtils.runOnUIThread(new Runnable() { // from class: com.octopus.ad.internal.b.e.12.2.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    if (bitmap2 != null) {
                                        AnonymousClass12.this.f63449i.setBackground(new BitmapDrawable(C17229e.this.f63363P.getResources(), bitmap2));
                                    }
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    AnonymousClass12.this.f63449i.setImageBitmap(bitmap);
                                    if (C17229e.this.f63373Z != null) {
                                        C17229e.this.f63373Z.setVisibility(8);
                                    }
                                    C17229e.this.m74871w();
                                } catch (Exception e) {
                                    if (C17229e.this.f63407av != null) {
                                        C17229e.this.f63407av.onAdRenderFailed(80101);
                                    }
                                    if (C17229e.this.f63361N != null) {
                                        C17229e.this.f63361N.m74979a(e.getMessage());
                                    }
                                }
                            }
                        });
                    }
                });
            }

            @Override // com.octopus.ad.internal.utilities.ImageManager.BitmapLoadedListener
            public void onBitmapLoadFailed() {
                if (C17229e.this.f63407av != null) {
                    C17229e.this.f63407av.onAdRenderFailed(80101);
                }
                if (C17229e.this.f63361N != null) {
                    C17229e.this.f63361N.m74979a("onBitmapLoadFailed");
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    private void m74853n() {
        C17087c.p pVarM74955K;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        C17230f c17230f = this.f63361N;
        if (c17230f == null || (pVarM74955K = c17230f.m74955K()) == null) {
            return;
        }
        C17087c.n nVarM73707a = pVarM74955K.m73707a();
        if (this.f63361N.m75016m() == EnumC17305p.DRAW) {
            if (nVarM73707a == null || nVarM73707a.m73702a() != 1 || (viewGroup2 = this.f63402aq) == null) {
                return;
            }
            viewGroup2.setOnClickListener(this.f63409ax);
            this.f63402aq.setOnTouchListener(this.f63410ay);
            return;
        }
        if ((nVarM73707a == null || nVarM73707a.m73702a() == 1) && (viewGroup = this.f63402aq) != null) {
            viewGroup.setOnClickListener(this.f63409ax);
            this.f63402aq.setOnTouchListener(this.f63410ay);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m74810a(View view) {
        C17087c.p pVarM74955K;
        C17087c.s sVarM73712b;
        C17230f c17230f = this.f63361N;
        if (c17230f == null || c17230f.m75016m() != EnumC17305p.DRAW || (pVarM74955K = this.f63361N.m74955K()) == null || (sVarM73712b = pVarM74955K.m73712b()) == null || sVarM73712b.m73727a() != 1) {
            return;
        }
        m74811a(view, sVarM73712b.m73730b());
    }

    /* JADX INFO: renamed from: a */
    private void m74811a(View view, String str) {
        View view2;
        try {
            if (this.f63402aq != null && (view2 = this.f63403ar) != null) {
                RegionClickView regionClickView = (RegionClickView) view2.findViewById(C17080R.id.regionClickView);
                if (TextUtils.isEmpty(str)) {
                    str = "点击跳转至第三方应用或详情页";
                }
                regionClickView.setTitle(str);
                regionClickView.setVisibility(0);
                this.f63405at.add(view);
                this.f63405at.add(regionClickView);
                m74856o();
            }
        } catch (Exception e) {
            C17177f.m74453d("OctopusAd", "An Exception Caught: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: o */
    private void m74856o() {
        ViewGroup viewGroup = this.f63402aq;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.octopus.ad.internal.b.e.23
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    try {
                        if (C17229e.this.isVideo()) {
                            if (C17229e.this.f63391af) {
                                if (C17229e.this.f63372Y != null) {
                                    if (C17229e.this.f63372Y.isPlaying()) {
                                        C17229e.this.f63372Y.pause();
                                        C17229e.this.f63432v = true;
                                        if (C17229e.this.f63408aw != null) {
                                            C17229e.this.f63408aw.onVideoPause();
                                        }
                                    } else {
                                        C17229e.this.f63372Y.start();
                                        C17229e.this.f63432v = false;
                                        if (C17229e.this.f63408aw != null) {
                                            C17229e.this.f63408aw.onVideoResume();
                                        }
                                    }
                                }
                            } else if (C17229e.this.f63368U != null) {
                                if (C17229e.this.f63368U.isPlaying()) {
                                    C17229e.this.f63368U.pause();
                                    C17229e.this.f63432v = true;
                                    if (C17229e.this.f63408aw != null) {
                                        C17229e.this.f63408aw.onVideoPause();
                                    }
                                } else {
                                    C17229e.this.f63368U.start();
                                    C17229e.this.f63432v = false;
                                    if (C17229e.this.f63408aw != null) {
                                        C17229e.this.f63408aw.onVideoResume();
                                    }
                                }
                            }
                        }
                    } catch (Exception e) {
                        C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m74841g(boolean z) {
        NativeAdEventListener nativeAdEventListener;
        C17230f c17230f;
        if (this.f63390ae) {
            return;
        }
        this.f63390ae = true;
        if (z && (c17230f = this.f63361N) != null) {
            z = c17230f.m74962R();
        }
        if (z && (nativeAdEventListener = this.f63407av) != null) {
            nativeAdEventListener.onADExposed();
        }
        C17230f c17230f2 = this.f63361N;
        if (c17230f2 != null) {
            c17230f2.m74976a(this.f63388ac, z);
        }
        if (this.f63388ac == null || !m74903f().equals(this.f63388ac.m73446a())) {
            return;
        }
        C17306q.m75560a().f64258m.remove(this.f63388ac.m73452b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m74814a(FrameLayout frameLayout) {
        AppCompatTextView appCompatTextView;
        if (frameLayout == null || (appCompatTextView = this.f63364Q) == null) {
            return;
        }
        ViewUtil.removeChildFromParent(appCompatTextView);
        frameLayout.addView(this.f63364Q, new FrameLayout.LayoutParams(-1, -2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m74812a(ViewGroup viewGroup) {
        C17087c.v vVar;
        if (viewGroup == null || (vVar = this.f63365R) == null || vVar.m73791a() != 1) {
            return;
        }
        int i = this.f63435y;
        if (i == 3 || i == 4) {
            addShakeView(viewGroup, 130, 13.0f);
        } else {
            addShakeView(viewGroup, 100, 10.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m74823a(ArrayList<View> arrayList, final float f) {
        final View next;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator<View> it = arrayList.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            if (next instanceof TextView) {
                TextView textView = (TextView) next;
                textView.setTextSize(0, textView.getTextSize() * f);
            } else {
                next.post(new Runnable() { // from class: com.octopus.ad.internal.b.e.24
                    @Override // java.lang.Runnable
                    public void run() {
                        ViewGroup.LayoutParams layoutParams = next.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.width = (int) (next.getWidth() * f);
                            layoutParams.height = (int) (next.getHeight() * f);
                            next.setLayoutParams(layoutParams);
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m74858p() {
        if (this.f63368U == null) {
            return;
        }
        this.f63386aa = new Handler();
        this.f63387ab = new Runnable() { // from class: com.octopus.ad.internal.b.e.25
            @Override // java.lang.Runnable
            public void run() {
                int i;
                if (C17229e.this.f63368U == null || C17229e.this.f63368U.getDuration() <= 0) {
                    return;
                }
                int duration = C17229e.this.f63368U.getDuration();
                C17229e c17229e = C17229e.this;
                c17229e.f63401ap = c17229e.f63368U.getCurrentPosition();
                if (C17229e.this.f63368U.isPlaying()) {
                    C17229e.this.m74866t();
                    C17177f.m74449a("OctopusAd", "currentPosition:" + C17229e.this.f63401ap + "/" + duration);
                    if (C17229e.this.f63401ap / 1000 == duration / 4000) {
                        i = 1;
                    } else if (C17229e.this.f63401ap / 1000 == duration / 2000) {
                        i = 2;
                    } else {
                        i = C17229e.this.f63401ap / 1000 == (duration * 3) / 4000 ? 3 : 0;
                    }
                    if (i > 0 && C17229e.this.f63361N != null) {
                        C17229e.this.f63361N.m75004c(i);
                    }
                    C17177f.m74449a("OctopusAd", "video progress:" + i);
                    return;
                }
                if (C17229e.this.f63401ap <= 0 || C17229e.this.f63395aj || C17229e.this.f63361N == null) {
                    return;
                }
                C17229e.this.f63361N.m74991ai();
            }
        };
        this.f63368U.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.octopus.ad.internal.b.e.26
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                C17229e.this.f63395aj = true;
                C17229e.this.f63401ap = 0;
                if (C17229e.this.f63361N != null) {
                    C17229e.this.f63361N.m74992aj();
                }
                if (C17229e.this.f63408aw != null) {
                    C17229e.this.f63408aw.onVideoCompleted();
                }
            }
        });
        this.f63368U.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.octopus.ad.internal.b.e.27
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                if (C17229e.this.f63408aw == null) {
                    return true;
                }
                C17229e.this.f63408aw.onVideoError(i, i2);
                return true;
            }
        });
        this.f63368U.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.octopus.ad.internal.b.e.28
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mediaPlayer) {
                C17229e.this.f63372Y = mediaPlayer;
                if (C17229e.this.f63361N == null || !C17229e.this.f63361N.m74945A() || !C17306q.m75560a().m75594h() || !C17229e.this.f63397al) {
                    C17229e.this.f63397al = false;
                    mediaPlayer.setVolume(1.0f, 1.0f);
                } else {
                    C17229e.this.f63397al = true;
                    mediaPlayer.setVolume(0.0f, 0.0f);
                }
                if (C17229e.this.f63373Z != null) {
                    C17229e.this.f63373Z.setVisibility(8);
                }
                if (C17229e.this.f63361N != null) {
                    C17229e.this.f63361N.m74990ah();
                }
                if (C17229e.this.f63408aw != null) {
                    C17229e.this.f63408aw.onVideoStart();
                }
                C17229e.this.m74866t();
                C17229e.this.m74871w();
                C17229e.this.m74862r();
            }
        });
        this.f63368U.getHolder().addCallback(new SurfaceHolder.Callback() { // from class: com.octopus.ad.internal.b.e.29
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(@NonNull SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(@NonNull SurfaceHolder surfaceHolder) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(@NonNull SurfaceHolder surfaceHolder) {
                if (C17229e.this.f63368U == null || C17229e.this.f63368U.isPlaying()) {
                    return;
                }
                if (C17229e.this.f63401ap > 0) {
                    C17229e.this.f63368U.seekTo(C17229e.this.f63401ap);
                }
                C17229e.this.f63368U.start();
                if (C17229e.this.f63373Z != null) {
                    C17229e.this.f63373Z.setVisibility(0);
                }
                if (C17229e.this.f63408aw != null) {
                    C17229e.this.f63408aw.onVideoReady();
                }
            }
        });
        m74895c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public void m74860q() {
        TextureView textureView = this.f63369V;
        if (textureView == null) {
            return;
        }
        textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.octopus.ad.internal.b.e.2
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
                Surface surface = new Surface(surfaceTexture);
                C17229e.this.f63372Y = new MediaPlayer();
                C17229e.this.f63372Y.setSurface(surface);
                C17229e.this.f63372Y.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.octopus.ad.internal.b.e.2.1
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public void onCompletion(MediaPlayer mediaPlayer) {
                        C17229e.this.f63395aj = true;
                        C17229e.this.f63401ap = 0;
                        if (C17229e.this.f63361N != null) {
                            C17229e.this.f63361N.m74992aj();
                        }
                        if (C17229e.this.f63408aw != null) {
                            C17229e.this.f63408aw.onVideoCompleted();
                        }
                    }
                });
                C17229e.this.f63372Y.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.octopus.ad.internal.b.e.2.2
                    @Override // android.media.MediaPlayer.OnErrorListener
                    public boolean onError(MediaPlayer mediaPlayer, int i3, int i4) {
                        if (C17229e.this.f63408aw == null) {
                            return true;
                        }
                        C17229e.this.f63408aw.onVideoError(i3, i4);
                        return true;
                    }
                });
                C17229e.this.f63372Y.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.octopus.ad.internal.b.e.2.3
                    @Override // android.media.MediaPlayer.OnPreparedListener
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        C17229e.this.m74863s();
                        if (C17229e.this.f63361N == null || !C17229e.this.f63361N.m74945A() || !C17306q.m75560a().m75594h()) {
                            C17229e.this.f63397al = false;
                            mediaPlayer.setVolume(1.0f, 1.0f);
                        } else {
                            C17229e.this.f63397al = true;
                            mediaPlayer.setVolume(0.0f, 0.0f);
                        }
                        if (C17229e.this.f63373Z != null) {
                            C17229e.this.f63373Z.setVisibility(8);
                        }
                        if (C17229e.this.f63361N != null) {
                            C17229e.this.f63361N.m74990ah();
                        }
                        if (C17229e.this.f63408aw != null) {
                            C17229e.this.f63408aw.onVideoStart();
                        }
                        C17229e.this.m74866t();
                        C17229e.this.m74871w();
                        C17229e.this.m74862r();
                    }
                });
                C17229e.this.m74898d();
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
                if (C17229e.this.f63386aa != null) {
                    C17229e.this.f63386aa.removeCallbacksAndMessages(null);
                    C17229e.this.f63386aa = null;
                }
                if (C17229e.this.f63372Y != null) {
                    C17229e.this.f63372Y.release();
                    C17229e.this.f63372Y = null;
                }
                C17229e.this.f63387ab = null;
                return true;
            }
        });
        this.f63386aa = new Handler();
        this.f63387ab = new Runnable() { // from class: com.octopus.ad.internal.b.e.3
            @Override // java.lang.Runnable
            public void run() {
                int i;
                if (C17229e.this.f63372Y == null || C17229e.this.f63372Y.getDuration() <= 0) {
                    return;
                }
                int duration = C17229e.this.f63372Y.getDuration();
                C17229e c17229e = C17229e.this;
                c17229e.f63401ap = c17229e.f63372Y.getCurrentPosition();
                if (C17229e.this.f63372Y.isPlaying()) {
                    C17229e.this.m74866t();
                    C17177f.m74449a("OctopusAd", "currentPosition:" + C17229e.this.f63401ap + "/" + duration);
                    if (C17229e.this.f63401ap / 1000 == duration / 4000) {
                        i = 1;
                    } else if (C17229e.this.f63401ap / 1000 == duration / 2000) {
                        i = 2;
                    } else {
                        i = C17229e.this.f63401ap / 1000 == (duration * 3) / 4000 ? 3 : 0;
                    }
                    if (i > 0 && C17229e.this.f63361N != null) {
                        C17229e.this.f63361N.m75004c(i);
                    }
                    C17177f.m74449a("OctopusAd", "video progress:" + i);
                    return;
                }
                if (C17229e.this.f63401ap <= 0 || C17229e.this.f63395aj || C17229e.this.f63361N == null) {
                    return;
                }
                C17229e.this.f63361N.m74991ai();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public void m74862r() {
        C17230f c17230f;
        if (this.f63402aq == null || (c17230f = this.f63361N) == null || c17230f.m75016m() != EnumC17305p.DRAW || this.f63376aB != null) {
            return;
        }
        this.f63376aB = C17296g.m75512a(this.f63402aq, new NativeAdShownListener() { // from class: com.octopus.ad.internal.b.e.4
            @Override // com.octopus.p1218ad.internal.nativead.NativeAdShownListener
            public void onAdShown(boolean z) {
                try {
                    if (C17229e.this.f63391af) {
                        if (C17229e.this.f63372Y != null) {
                            if (z) {
                                if (!C17229e.this.f63432v && !C17229e.this.f63372Y.isPlaying()) {
                                    C17229e.this.f63372Y.start();
                                }
                            } else if (C17229e.this.f63372Y.isPlaying()) {
                                C17229e.this.f63372Y.pause();
                            }
                        }
                    } else if (z) {
                        if (!C17229e.this.f63432v && !C17229e.this.f63368U.isPlaying()) {
                            C17229e.this.f63368U.start();
                        }
                    } else if (C17229e.this.f63368U.isPlaying()) {
                        C17229e.this.f63368U.pause();
                    }
                } catch (Exception e) {
                    C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public void m74863s() {
        Matrix matrixM74117a;
        TextureView textureView = this.f63369V;
        if (textureView == null || this.f63372Y == null || (matrixM74117a = new C17098c(new C17098c.c(textureView.getWidth(), this.f63369V.getHeight()), new C17098c.c(this.f63372Y.getVideoWidth(), this.f63372Y.getVideoHeight())).m74117a(C17098c.b.FIT_CENTER)) == null) {
            return;
        }
        this.f63369V.setTransform(matrixM74117a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m74866t() {
        Handler handler = this.f63386aa;
        if (handler == null || this.f63387ab == null) {
            return;
        }
        handler.removeCallbacksAndMessages(null);
        this.f63386aa.postDelayed(this.f63387ab, 1000L);
    }

    /* JADX INFO: renamed from: c */
    public void m74895c() {
        String str = getVideoUrls().get(0);
        if (this.f63368U == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            C17272h c17272hM75584b = C17306q.m75560a().m75584b();
            if (c17272hM75584b != null) {
                String strM75257a = c17272hM75584b.m75257a(str);
                if (c17272hM75584b.m75261b(str)) {
                    this.f63368U.setVideoPath(strM75257a);
                } else {
                    AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.m75366a(str, (InterfaceC17285u) null);
                    this.f63368U.setVideoPath(str);
                }
            } else {
                this.f63368U.setVideoPath(str);
            }
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            NativeAdEventListener nativeAdEventListener = this.f63407av;
            if (nativeAdEventListener != null) {
                nativeAdEventListener.onAdRenderFailed(80202);
            }
            C17230f c17230f = this.f63361N;
            if (c17230f != null) {
                c17230f.m74979a(e.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m74898d() {
        String str = getVideoUrls().get(0);
        if (this.f63372Y == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            C17272h c17272hM75584b = C17306q.m75560a().m75584b();
            if (c17272hM75584b != null) {
                String strM75257a = c17272hM75584b.m75257a(str);
                if (c17272hM75584b.m75261b(str)) {
                    str = strM75257a;
                } else {
                    AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.m75366a(str, (InterfaceC17285u) null);
                }
            }
            this.f63372Y.setDataSource(str);
            this.f63372Y.prepare();
            this.f63372Y.start();
            VideoStateListener videoStateListener = this.f63408aw;
            if (videoStateListener != null) {
                videoStateListener.onVideoReady();
            }
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            NativeAdEventListener nativeAdEventListener = this.f63407av;
            if (nativeAdEventListener != null) {
                nativeAdEventListener.onAdRenderFailed(80202);
            }
            C17230f c17230f = this.f63361N;
            if (c17230f != null) {
                c17230f.m74979a(e.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m74901e() {
        m74877z();
        m74822a(new NativeAdShownListener() { // from class: com.octopus.ad.internal.b.e.5
            @Override // com.octopus.p1218ad.internal.nativead.NativeAdShownListener
            public void onAdShown(boolean z) {
                C17229e.this.m74841g(z);
            }
        });
    }

    /* JADX INFO: renamed from: u */
    private void m74867u() {
        C17230f c17230f;
        C17087c.p pVarM74955K;
        if (this.f63402aq == null || (c17230f = this.f63361N) == null || this.f63365R != null || (pVarM74955K = c17230f.m74955K()) == null) {
            return;
        }
        C17087c.v vVarM73713c = pVarM74955K.m73713c();
        this.f63365R = vVarM73713c;
        if (vVarM73713c == null || vVarM73713c.m73791a() != 1) {
            return;
        }
        m74828b(this.f63402aq);
    }

    /* JADX INFO: renamed from: b */
    private void m74828b(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (this.f63366S == null) {
            C17190l c17190l = new C17190l(viewGroup.getContext());
            this.f63366S = c17190l;
            c17190l.m74600a(this.f63365R);
            this.f63366S.m74599a(viewGroup);
            this.f63366S.m74602a(new C17190l.a() { // from class: com.octopus.ad.internal.b.e.6
                @Override // com.octopus.p1218ad.p1232d.C17190l.a
                /* JADX INFO: renamed from: a */
                public void mo74610a(C17088d c17088d) {
                    C17229e.this.m74815a(c17088d);
                    if (C17229e.this.f63380aF != null) {
                        C17229e.this.f63380aF.onShakeTrigger(1, c17088d.m73937o(), c17088d.m73938p());
                    }
                }
            });
        }
        this.f63366S.m74604b();
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public void addShakeView(final ViewGroup viewGroup, final int i, final float f) {
        if (viewGroup == null) {
            return;
        }
        viewGroup.post(new Runnable() { // from class: com.octopus.ad.internal.b.e.7
            @Override // java.lang.Runnable
            public void run() {
                if (C17229e.this.f63365R == null || C17229e.this.f63365R.m73791a() == 0) {
                    C17229e.this.f63365R = new C17087c.v(1.5d, 0.0d, 0, "摇动或点击了解更多", 1, 0, 0, 3);
                }
                C17229e.this.m74813a(viewGroup, i, f);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m74889a(boolean z) {
        this.f63392ag = z;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public boolean isVideo() {
        return this.f63392ag;
    }

    /* JADX INFO: renamed from: b */
    public void m74894b(boolean z) {
        this.f63393ah = z;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public boolean isShakeAd() {
        return this.f63393ah;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public int getMaterialType() {
        return isVideo() ? 2 : 1;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public View getVideoView(Context context) {
        if (context == null || !isVideo() || getVideoUrls().isEmpty()) {
            return null;
        }
        if (this.f63391af) {
            if (this.f63369V == null) {
                this.f63369V = new TextureView(context);
                m74860q();
            }
            return this.f63369V;
        }
        if (this.f63368U == null) {
            this.f63368U = new VideoView(context);
            m74858p();
        }
        return this.f63368U;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public void setIsVideoMute(boolean z) {
        this.f63397al = z;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public boolean isVideoMute() {
        return this.f63397al;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public void toggleVideoMute() {
        MediaPlayer mediaPlayer = this.f63372Y;
        if (mediaPlayer != null) {
            if (this.f63397al) {
                mediaPlayer.setVolume(1.0f, 1.0f);
            } else {
                mediaPlayer.setVolume(0.0f, 0.0f);
            }
            this.f63397al = !this.f63397al;
        }
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public View getBlurView(Context context) {
        return m74827b(context);
    }

    /* JADX INFO: renamed from: b */
    private View m74827b(Context context) {
        if (this.f63370W == null) {
            this.f63370W = new ImageView(context);
            ImageManager.with(context).getBitmap(getImageUrl(), new AnonymousClass8(context));
        }
        return this.f63370W;
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.b.e$8, reason: invalid class name */
    /* JADX INFO: compiled from: OctopusNativeAdResponse.java */
    public class AnonymousClass8 implements ImageManager.BitmapLoadedListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f63494a;

        @Override // com.octopus.ad.internal.utilities.ImageManager.BitmapLoadedListener
        public void onBitmapLoadFailed() {
        }

        public AnonymousClass8(Context context) {
            this.f63494a = context;
        }

        @Override // com.octopus.ad.internal.utilities.ImageManager.BitmapLoadedListener
        public void onBitmapLoaded(final Bitmap bitmap) {
            C17182d.m74515a(this.f63494a, bitmap, new C17182d.a() { // from class: com.octopus.ad.internal.b.e.8.1
                @Override // com.octopus.p1218ad.p1232d.C17182d.a
                /* JADX INFO: renamed from: a */
                public void mo74516a(final Bitmap bitmap2) {
                    ThreadUtils.runOnUIThread(new Runnable() { // from class: com.octopus.ad.internal.b.e.8.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                if (bitmap2 != null) {
                                    C17229e.this.f63370W.setBackground(new BitmapDrawable(AnonymousClass8.this.f63494a.getResources(), bitmap2));
                                }
                                C17229e.this.f63370W.setImageBitmap(bitmap);
                            } catch (Exception e) {
                                C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                            }
                        }
                    });
                }
            });
        }
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public View getNativeView() {
        return this.f63402aq;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m74813a(ViewGroup viewGroup, int i, float f) {
        if (viewGroup != null) {
            try {
                C17087c.v vVar = this.f63365R;
                if (vVar == null) {
                    return;
                }
                if (TextUtils.isEmpty(vVar.m73802e())) {
                    if (this.f63365R.m73808h() == 0) {
                        this.f63365R.m73794a("摇动或点击了解更多");
                    } else {
                        this.f63365R.m73794a("转动或点击了解更多");
                    }
                }
                if (this.f63366S == null) {
                    m74828b(viewGroup);
                }
                this.f63366S.m74603a("50%", "50%", i + "", i + "");
                if (this.f63361N != null) {
                    this.f63367T = this.f63366S.m74595a(this.f63402aq, viewGroup, f, this.f63365R.m73802e(), this.f63361N.m75016m(), this.f63396ak);
                }
                if (this.f63367T != null) {
                    if (this.f63365R.m73795b() == 1) {
                        this.f63436z = 7;
                    }
                    if (this.f63365R.m73806g() == 1) {
                        m74832c(viewGroup);
                    }
                    if (this.f63365R.m73809i() == 1) {
                        this.f63367T.setOnClickListener(this.f63409ax);
                        this.f63367T.setOnTouchListener(this.f63410ay);
                    } else {
                        this.f63367T.setOnClickListener(null);
                    }
                }
            } catch (Exception e) {
                C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m74832c(ViewGroup viewGroup) {
        View view;
        if (viewGroup == null || (view = this.f63367T) == null) {
            return;
        }
        ViewUtil.removeChildFromParent(view);
        if (viewGroup instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13, -1);
            viewGroup.addView(this.f63367T, layoutParams);
            return;
        }
        viewGroup.addView(this.f63367T);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m74815a(C17088d c17088d) {
        if (this.f63390ae || this.f63425o || this.f63429s) {
            boolean z = false;
            if (System.currentTimeMillis() - C17190l.f63118a > 2000) {
                this.f63427q = true;
                m74873x();
                C17227c c17227c = this.f63362O;
                boolean z2 = c17227c != null && c17227c.m74768h();
                NativeAdEventListener nativeAdEventListener = this.f63407av;
                if (nativeAdEventListener != null && z2) {
                    Boolean bool = Boolean.TRUE;
                    Boolean bool2 = this.f63348A;
                    if (bool == bool2 || (Boolean.FALSE != bool2 && !this.f63428r && !this.f63349B && !this.f63350C)) {
                        z = true;
                    }
                }
                if (z) {
                    nativeAdEventListener.onAdClick();
                }
                C17230f c17230f = this.f63361N;
                if (c17230f != null) {
                    if (z) {
                        c17230f.m74978a(this.f63381aG);
                    }
                    this.f63361N.m75002b(z);
                    int i = this.f63400ao + 1;
                    this.f63400ao = i;
                    this.f63361N.m74974a(this.f63363P, this.f63436z, this.f63425o, this.f63429s, z2, c17088d, i);
                }
                C17190l.f63118a = System.currentTimeMillis();
                return;
            }
            this.f63428r = false;
            this.f63436z = 0;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m74822a(final NativeAdShownListener nativeAdShownListener) {
        if (this.f63353F || this.f63402aq == null) {
            return;
        }
        C17324y c17324y = this.f63375aA;
        if (c17324y != null) {
            c17324y.m75640d();
        }
        Object tag = this.f63402aq.getTag(55665918);
        if (tag instanceof C17324y) {
            ((C17324y) tag).m75640d();
        }
        C17324y c17324yM75628a = C17324y.m75628a(this.f63402aq);
        this.f63375aA = c17324yM75628a;
        this.f63402aq.setTag(55665918, c17324yM75628a);
        if (this.f63375aA == null) {
            return;
        }
        if (this.f63362O != null) {
            this.f63377aC = C17297h.m75522a(this.f63402aq, (NativeAdShownListener) null);
            this.f63378aD = new ArrayList<>();
            for (String str : this.f63357J) {
                if (str.contains("?rv=1")) {
                    ViewUtil.openLocalBrowser(str, 0);
                } else {
                    if (str.contains("track=oct")) {
                        if (this.f63362O.m74768h()) {
                            C17230f c17230f = this.f63361N;
                            if (c17230f != null && !c17230f.m74962R()) {
                                str = str + "&opt=11";
                            }
                        } else {
                            str = str + "&opt=4";
                        }
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C17253d c17253dM74770j = this.f63362O.m74770j();
                    if (c17253dM74770j != null) {
                        jCurrentTimeMillis = c17253dM74770j.m75187h();
                    }
                    long j = jCurrentTimeMillis;
                    C17230f c17230f2 = this.f63361N;
                    C17303n c17303nM75549a = C17303n.m75549a("imp", this.f63362O.m74761d(), m74903f(), j, str, this.f63375aA, this.f63402aq.getContext(), c17230f2 != null ? c17230f2.m74997ao() : null);
                    if (c17303nM75549a != null && str.contains("track=octimp")) {
                        c17303nM75549a.m75554a(new AbstractC17236d.a() { // from class: com.octopus.ad.internal.b.e.9
                            @Override // com.octopus.p1218ad.internal.p1260c.AbstractC17236d.a
                            /* JADX INFO: renamed from: a */
                            public void mo74910a(int i, boolean z, String str2) {
                                if (nativeAdShownListener != null) {
                                    if (z && C17229e.this.f63362O != null) {
                                        z = C17229e.this.f63362O.m74768h();
                                    }
                                    nativeAdShownListener.onAdShown(z);
                                }
                            }
                        });
                    }
                    if (c17303nM75549a != null) {
                        this.f63378aD.add(c17303nM75549a);
                    }
                }
            }
        } else {
            this.f63390ae = true;
        }
        this.f63404as = this.f63402aq;
        C17230f c17230f3 = this.f63361N;
        if (c17230f3 == null || this.f63433w) {
            return;
        }
        this.f63433w = true;
        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.m75361a(c17230f3, new AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.c() { // from class: com.octopus.ad.internal.b.e.10
            @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.c
            /* JADX INFO: renamed from: a */
            public void mo74908a() {
                if (C17229e.this.f63426p || C17229e.this.f63427q || C17229e.this.f63404as == null || C17229e.this.f63361N == null) {
                    return;
                }
                if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.m75367a(C17229e.this.f63361N)) {
                    C17229e.this.f63428r = false;
                    C17229e.this.f63436z = 0;
                } else {
                    C17229e.this.f63428r = true;
                    C17229e.this.f63436z = 9;
                }
                C17229e c17229e = C17229e.this;
                c17229e.m74815a(c17229e.m74869v());
            }
        });
        this.f63348A = this.f63361N.m74963S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public C17088d m74869v() {
        int screenWidth;
        float f;
        int screenHeight;
        try {
            float f2 = 1.4f;
            if (this.f63429s || this.f63425o) {
                screenWidth = ViewUtil.getScreenWidth(C17306q.m75560a().m75598l());
                f = screenWidth;
                int i = (int) (f / 1.4f);
                C17230f c17230f = this.f63361N;
                if (c17230f == null) {
                    screenHeight = i;
                } else if (c17230f.m75016m() == EnumC17305p.DRAW) {
                    screenHeight = ViewUtil.getScreenHeight(C17306q.m75560a().m75598l());
                } else {
                    if (this.f63361N.m75016m() == EnumC17305p.BANNER) {
                        f2 = 6.4f;
                        screenHeight = (int) (f / f2);
                    }
                    screenHeight = i;
                }
            } else {
                ViewGroup viewGroup = this.f63402aq;
                if (viewGroup != null) {
                    screenWidth = viewGroup.getWidth();
                    screenHeight = this.f63402aq.getHeight();
                } else {
                    screenWidth = 0;
                    screenHeight = 0;
                }
                if (screenWidth == 0 || screenHeight == 0) {
                    screenWidth = ViewUtil.getScreenWidth(C17306q.m75560a().m75598l());
                    f = screenWidth;
                    screenHeight = (int) (f / f2);
                }
            }
            int iM74540a = C17187i.m74540a(screenWidth);
            int iM74540a2 = C17187i.m74540a(screenHeight);
            int iM74540a3 = C17187i.m74540a(150) + 50;
            C17088d c17088d = new C17088d(1);
            c17088d.m73913a(iM74540a);
            c17088d.m73917b(iM74540a2);
            c17088d.m73915a(String.valueOf(System.currentTimeMillis()));
            c17088d.m73924d(String.valueOf(System.currentTimeMillis()));
            c17088d.m73921c(String.valueOf(System.currentTimeMillis() / 1000));
            c17088d.m73920c(iM74540a);
            c17088d.m73923d(iM74540a2);
            c17088d.m73918b(String.valueOf(System.currentTimeMillis() + ((long) iM74540a3)));
            c17088d.m73926e(screenWidth);
            c17088d.m73928f(screenHeight);
            return c17088d;
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m74886a(C17230f c17230f) {
        this.f63361N = c17230f;
    }

    /* JADX INFO: renamed from: c */
    public void m74897c(boolean z) {
        this.f63391af = z;
    }

    /* JADX INFO: renamed from: a */
    public void m74888a(String str) {
        this.f63389ad = str;
    }

    /* JADX INFO: renamed from: f */
    public String m74903f() {
        if (this.f63389ad == null) {
            this.f63389ad = "";
        }
        return this.f63389ad;
    }

    /* JADX INFO: renamed from: a */
    public void m74885a(C17227c c17227c) {
        this.f63362O = c17227c;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public AdLogoInfo getTextLogoInfo() {
        return this.f63359L;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public AdLogoInfo getLogoInfo() {
        return this.f63360M;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public String getLogoUrl() {
        AdLogoInfo adLogoInfo = this.f63360M;
        if (adLogoInfo == null || adLogoInfo.getType() != AdLogoInfo.TYPE_PIC) {
            return null;
        }
        return this.f63360M.getAdurl();
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public String getTextLogoUrl() {
        AdLogoInfo adLogoInfo = this.f63359L;
        if (adLogoInfo == null || adLogoInfo.getType() != AdLogoInfo.TYPE_PIC) {
            return null;
        }
        return this.f63359L.getAdurl();
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public String getLandingPageUrl() {
        return this.f63418h;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public ComplianceInfo getComplianceInfo() {
        return this.f63385aK;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public View getComplianceView(Context context) {
        ComplianceInfo complianceInfo = this.f63385aK;
        if (complianceInfo != null) {
            return ViewUtil.createComplianceView(context, complianceInfo, 1.0f, true);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0016  */
    @Override // com.octopus.p1218ad.NativeAdResponse
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View getComplianceView(Context context, int i) {
        float f;
        if (this.f63385aK == null) {
            return null;
        }
        float screenWidthDp = ViewUtil.getScreenWidthDp(context);
        if (screenWidthDp <= 0.0f || i <= 0) {
            f = 1.0f;
        } else {
            float f2 = i;
            if (screenWidthDp > f2) {
                f = f2 / screenWidthDp;
            }
        }
        return ViewUtil.createComplianceView(context, this.f63385aK, f, true);
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public void setAutoFitWidth(boolean z) {
        this.f63398am = z;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public void setAdWidth(int i) {
        this.f63399an = i;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public int getPictureWidth() {
        C17230f c17230f = this.f63361N;
        if (c17230f != null) {
            return c17230f.m75019p();
        }
        return 0;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public int getPictureHeight() {
        C17230f c17230f = this.f63361N;
        if (c17230f != null) {
            return c17230f.m75018o();
        }
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public void m74905g() {
        C17230f c17230f;
        C17087c.x xVarM74956L;
        C17087c.q qVarM73905c;
        if (this.f63429s || (c17230f = this.f63361N) == null || (xVarM74956L = c17230f.m74956L()) == null || (qVarM73905c = xVarM74956L.m73905c()) == null) {
            return;
        }
        if (qVarM73905c.m73715a() == 1) {
            m74900d(true);
            new Handler().postDelayed(new Runnable() { // from class: com.octopus.ad.internal.b.e.11
                @Override // java.lang.Runnable
                public void run() {
                    C17229e.this.m74876y();
                }
            }, qVarM73905c.m73719c());
            if (qVarM73905c.m73717b() == 1) {
                this.f63428r = true;
                final boolean z = qVarM73905c.m73723e() == 1;
                if (z) {
                    this.f63383aI = new C17300k.a() { // from class: com.octopus.ad.internal.b.e.13
                        @Override // com.octopus.p1218ad.internal.C17300k.a
                        /* JADX INFO: renamed from: a */
                        public void mo74909a(String str) {
                            if (XStateConstants.KEY_APP_BACKGROUND.equals(str)) {
                                C17229e.this.f63430t = true;
                            }
                        }
                    };
                    C17300k.m75534a().m75535a(this.f63383aI);
                }
                new Handler().postDelayed(new Runnable() { // from class: com.octopus.ad.internal.b.e.14
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!C17229e.this.f63430t) {
                            C17229e c17229e = C17229e.this;
                            c17229e.m74815a(c17229e.m74869v());
                        }
                        if (z) {
                            C17300k.m75534a().m75537b(C17229e.this.f63383aI);
                        }
                    }
                }, qVarM73905c.m73721d());
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public void m74906h() {
        C17087c.x xVarM74956L;
        C17087c.q qVarM73905c;
        C17230f c17230f = this.f63361N;
        if (c17230f == null || (xVarM74956L = c17230f.m74956L()) == null || (qVarM73905c = xVarM74956L.m73905c()) == null) {
            return;
        }
        if (qVarM73905c.m73715a() == 1) {
            m74902e(true);
            new Handler().postDelayed(new Runnable() { // from class: com.octopus.ad.internal.b.e.15
                @Override // java.lang.Runnable
                public void run() {
                    C17229e.this.m74876y();
                }
            }, qVarM73905c.m73719c());
            if (qVarM73905c.m73717b() == 1) {
                this.f63428r = true;
                final boolean z = qVarM73905c.m73723e() == 1;
                if (z) {
                    this.f63383aI = new C17300k.a() { // from class: com.octopus.ad.internal.b.e.16
                        @Override // com.octopus.p1218ad.internal.C17300k.a
                        /* JADX INFO: renamed from: a */
                        public void mo74909a(String str) {
                            if (XStateConstants.KEY_APP_BACKGROUND.equals(str)) {
                                C17229e.this.f63430t = true;
                            }
                        }
                    };
                    C17300k.m75534a().m75535a(this.f63383aI);
                }
                new Handler().postDelayed(new Runnable() { // from class: com.octopus.ad.internal.b.e.17
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!C17229e.this.f63430t) {
                            C17229e c17229e = C17229e.this;
                            c17229e.m74815a(c17229e.m74869v());
                        }
                        if (z) {
                            C17300k.m75534a().m75537b(C17229e.this.f63383aI);
                        }
                    }
                }, qVarM73905c.m73721d());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m74882a(long j, long j2) {
        C17087c.l lVarM75013j;
        if (this.f63361N == null || !C17306q.m75560a().m75592f() || (lVarM75013j = this.f63361N.m75013j()) == null || TextUtils.isEmpty(lVarM75013j.m73694c())) {
            return;
        }
        C17306q.m75560a().m75578a(this.f63361N.m74989ag());
        if (lVarM75013j.m73691b() == 1) {
            this.f63388ac = C17306q.m75560a().f64258m.get(lVarM75013j.m73694c());
        }
        C17085a c17085a = this.f63388ac;
        if (c17085a == null || !c17085a.m73469j() || this.f63388ac.m73463f() < getPrice()) {
            C17085a c17085a2 = new C17085a();
            this.f63388ac = c17085a2;
            c17085a2.m73447a(getPrice());
            this.f63388ac.m73448a(j);
            this.f63388ac.m73454b(j2);
            this.f63388ac.m73449a(m74903f());
            this.f63388ac.m73453b(lVarM75013j.m73688a());
            this.f63388ac.m73455b(lVarM75013j.m73694c());
            this.f63388ac.m73458c(lVarM75013j.m73695d());
            this.f63388ac.m73451a(this.f63361N.m74966V());
            this.f63388ac.m73461e(this.f63361N.m74970Z());
            if (this.f63361N.m74971a() != null) {
                this.f63388ac.m73460d(this.f63361N.m74969Y());
                this.f63388ac.m73450a(this.f63361N.m74971a().m73590v());
            }
            C17306q.m75560a().f64258m.put(lVarM75013j.m73694c(), this.f63388ac);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m74871w() {
        C17230f c17230f;
        if (this.f63434x || this.f63403ar == null || (c17230f = this.f63361N) == null || c17230f.m75016m() != EnumC17305p.DRAW) {
            return;
        }
        this.f63434x = true;
        C17087c.z zVarM75014k = this.f63361N.m75014k();
        if (zVarM75014k == null || zVarM75014k.m73907a() != 1) {
            return;
        }
        this.f63371X = (LinearLayout) this.f63403ar.findViewById(C17080R.id.rl_auto);
        final TextView textView = (TextView) this.f63403ar.findViewById(C17080R.id.tv_auto);
        TextView textView2 = (TextView) this.f63403ar.findViewById(C17080R.id.tv_stop);
        this.f63371X.setVisibility(0);
        C17095a c17095a = new C17095a(((long) zVarM75014k.m73909b()) * 1000, 50L);
        this.f63382aH = c17095a;
        c17095a.m74094a(new InterfaceC17096b() { // from class: com.octopus.ad.internal.b.e.18
            @Override // com.octopus.p1218ad.p1220b.InterfaceC17096b
            /* JADX INFO: renamed from: b */
            public void mo74103b() {
            }

            @Override // com.octopus.p1218ad.p1220b.InterfaceC17096b
            /* JADX INFO: renamed from: a */
            public void mo74102a(long j) {
                int i = (int) ((j / 1000) + 1);
                textView.setText(String.format(Locale.US, "%d秒后自动跳转详情页", Integer.valueOf(i)));
                if (i <= 3) {
                    textView.setBackgroundResource(C17080R.drawable.oct_bg_common_orange);
                }
            }

            @Override // com.octopus.p1218ad.p1220b.InterfaceC17096b
            /* JADX INFO: renamed from: a */
            public void mo74101a() {
                C17229e.this.f63436z = 3;
                C17229e.this.f63428r = true;
                C17229e c17229e = C17229e.this;
                c17229e.m74815a(c17229e.m74869v());
                C17229e.this.m74873x();
            }
        });
        this.f63382aH.m74093a();
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.octopus.ad.internal.b.e.19
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C17229e.this.m74873x();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public void m74873x() {
        C17095a c17095a = this.f63382aH;
        if (c17095a != null) {
            c17095a.m74097d();
        }
        LinearLayout linearLayout = this.f63371X;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: i */
    public boolean m74907i() {
        return this.f63429s;
    }

    /* JADX INFO: renamed from: d */
    public void m74900d(boolean z) {
        this.f63429s = z;
    }

    /* JADX INFO: renamed from: e */
    public void m74902e(boolean z) {
        this.f63425o = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public void m74876y() {
        ArrayList<String> arrayList = this.f63357J;
        if (arrayList == null) {
            return;
        }
        for (String str : arrayList) {
            if (str.contains("?rv=1")) {
                ViewUtil.openLocalBrowser(str, 0);
            } else {
                if (str.contains("track=oct")) {
                    if (this.f63425o) {
                        str = str + "&opt=10";
                    } else if (this.f63429s) {
                        str = str + "&opt=1";
                    }
                }
                new C17298i(str).m75079b();
            }
        }
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public void setOnSensorListener(OnSensorListener onSensorListener) {
        this.f63380aF = onSensorListener;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public void setOnCpaListener(OnCpaListener onCpaListener) {
        this.f63381aG = onCpaListener;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public void showCloseButton(boolean z) {
        this.f63431u = z;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public NativeAdResponse.EnumC17078a getNetworkIdentifier() {
        return NativeAdResponse.EnumC17078a.OCTOPUS;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public NativeAdResponse.EnumC17079b getNativeAdType() {
        return this.f63374a;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public String getTitle() {
        return this.f63412b;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public String getDescription() {
        return this.f63413c;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public String getImageUrl() {
        return this.f63414d;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public Bitmap getImage() {
        return this.f63416f;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public void setImage(Bitmap bitmap) {
        this.f63416f = bitmap;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    @NonNull
    public Bitmap getLogo(@NonNull Context context) {
        return BitmapFactory.decodeResource(context.getResources(), C17080R.drawable.oct_logo);
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    @NonNull
    public Bitmap getTextLogo(@NonNull Context context) {
        return BitmapFactory.decodeResource(context.getResources(), C17080R.drawable.oct_logo_text);
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public String getIconUrl() {
        return this.f63415e;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public Bitmap getIcon() {
        return this.f63417g;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public void setIcon(Bitmap bitmap) {
        this.f63417g = bitmap;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public String getButtonText() {
        if (TextUtils.isEmpty(this.f63420j)) {
            return "查看详情";
        }
        return this.f63420j;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public String getCoveUrl() {
        return this.f63419i;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public double getStarRating() {
        return this.f63421k;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public int getInteractionType() {
        C17087c.b bVar = this.f63384aJ;
        if (bVar != null) {
            return bVar.m73566d();
        }
        return 4;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public String getStore() {
        return this.f63422l;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public int getPrice() {
        return this.f63423m;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public String getAdvertiser() {
        return this.f63351D;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public HashMap<String, Object> getNativeElements() {
        return this.f63352E;
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public boolean hasExpired() {
        return this.f63353F;
    }

    /* JADX INFO: renamed from: z */
    private void m74877z() {
        C17230f c17230f = this.f63361N;
        if (c17230f != null) {
            this.f63349B = c17230f.m74964T();
        }
        m74784A();
        m74786B();
        m74788C();
        List<View> list = this.f63405at;
        if (list != null && !list.isEmpty()) {
            for (View view : this.f63405at) {
                if (view != null) {
                    view.setOnClickListener(this.f63409ax);
                    view.setOnTouchListener(this.f63410ay);
                }
            }
        } else {
            m74853n();
        }
        List<View> list2 = this.f63406au;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        for (View view2 : this.f63406au) {
            if (view2 != null) {
                view2.setOnClickListener(this.f63411az);
            }
        }
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public void unregisterViews() {
        View view = this.f63404as;
        if (view != null) {
            view.setOnClickListener(null);
        }
        List<View> list = this.f63405at;
        if (list != null && !list.isEmpty()) {
            for (View view2 : this.f63405at) {
                if (view2 != null) {
                    view2.setOnClickListener(null);
                }
            }
        }
        List<View> list2 = this.f63406au;
        if (list2 != null && !list2.isEmpty()) {
            for (View view3 : this.f63406au) {
                if (view3 != null) {
                    view3.setOnClickListener(null);
                }
            }
        }
        destroy();
    }

    @Override // com.octopus.p1218ad.NativeAdResponse
    public void destroy() {
        this.f63426p = true;
        this.f63353F = true;
        m74873x();
        C17296g c17296g = this.f63376aB;
        if (c17296g != null) {
            c17296g.m75520a();
        }
        C17297h c17297h = this.f63377aC;
        if (c17297h != null) {
            c17297h.m75532a();
        }
        C17190l c17190l = this.f63366S;
        if (c17190l != null) {
            c17190l.m74596a();
            this.f63366S = null;
        }
        Handler handler = this.f63386aa;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f63386aa = null;
        }
        C17324y c17324y = this.f63375aA;
        if (c17324y != null) {
            c17324y.m75640d();
            this.f63375aA = null;
        }
        C17230f c17230f = this.f63361N;
        if (c17230f != null) {
            c17230f.m74994al();
            this.f63361N = null;
        }
        Bitmap bitmap = this.f63417g;
        if (bitmap != null) {
            bitmap.recycle();
            this.f63417g = null;
        }
        Bitmap bitmap2 = this.f63416f;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.f63416f = null;
        }
        MediaPlayer mediaPlayer = this.f63372Y;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.f63372Y = null;
        }
        this.f63387ab = null;
        this.f63404as = null;
        this.f63405at = null;
        this.f63406au = null;
        this.f63402aq = null;
        this.f63378aD = null;
        this.f63407av = null;
    }

    /* JADX INFO: renamed from: b */
    public void m74893b(String str) {
        this.f63418h = str;
    }

    /* JADX INFO: renamed from: a */
    public void m74884a(C17087c.b bVar) {
        this.f63384aJ = bVar;
        if (bVar != null) {
            this.f63385aK = bVar.m73577i();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m74896c(String str) {
        this.f63357J.add(str);
    }

    /* JADX INFO: renamed from: d */
    public void m74899d(String str) {
        this.f63358K.add(str);
    }

    /* JADX INFO: renamed from: f */
    public void m74904f(boolean z) {
        C17230f c17230f = this.f63361N;
        if (c17230f != null) {
            c17230f.m74981a(z);
        }
    }

    /* JADX INFO: renamed from: A */
    private void m74784A() {
        this.f63409ax = new View.OnClickListener() { // from class: com.octopus.ad.internal.b.e.20
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C17229e c17229e = C17229e.this;
                c17229e.m74815a(c17229e.m74869v());
            }
        };
    }

    /* JADX INFO: renamed from: B */
    private void m74786B() {
        this.f63410ay = new ViewOnTouchListenerC17294h(this.f63402aq, this.f63349B, new ViewOnTouchListenerC17294h.a() { // from class: com.octopus.ad.internal.b.e.21
            @Override // com.octopus.p1218ad.internal.p1264e.ViewOnTouchListenerC17294h.a
            /* JADX INFO: renamed from: a */
            public void mo74314a(View view, C17088d c17088d) {
                C17229e.this.m74815a(c17088d);
            }
        });
    }

    /* JADX INFO: renamed from: C */
    private void m74788C() {
        this.f63411az = new View.OnClickListener() { // from class: com.octopus.ad.internal.b.e.22
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C17229e.this.f63361N != null) {
                    C17229e c17229e = C17229e.this;
                    c17229e.f63350C = c17229e.f63361N.m74965U();
                }
                if (!C17229e.this.f63350C || C17229e.this.f63427q) {
                    if (C17229e.this.f63407av != null) {
                        C17229e.this.f63407av.onAdClose();
                    }
                    if (C17229e.this.f63361N != null) {
                        C17229e.this.f63361N.m74985ac();
                    }
                    if (C17229e.this.f63402aq != null) {
                        if (C17229e.this.f63394ai) {
                            C17229e.this.f63402aq.removeAllViews();
                        } else {
                            ViewUtil.removeChildFromParent(C17229e.this.f63402aq);
                        }
                    }
                    C17229e.this.destroy();
                    return;
                }
                C17229e.this.f63436z = 2;
                C17229e c17229e2 = C17229e.this;
                c17229e2.m74815a(c17229e2.m74869v());
            }
        };
    }

    /* JADX INFO: renamed from: b */
    public void m74891b(int i) {
        C17230f c17230f = this.f63361N;
        if (c17230f != null) {
            c17230f.m75000b(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m74881a(int i, String str, String str2) {
        List<C17087c.i> listM73590v;
        C17087c.b bVar = this.f63384aJ;
        if (bVar == null || (listM73590v = bVar.m73590v()) == null) {
            return;
        }
        for (int i2 = 0; i2 < listM73590v.size(); i2++) {
            C17087c.i iVar = listM73590v.get(i2);
            if (iVar != null && !TextUtils.isEmpty(iVar.m73671e())) {
                new C17298i(C17249q.m75152a(iVar.m73671e(), i, str, str2)).m75079b();
            }
        }
    }
}
