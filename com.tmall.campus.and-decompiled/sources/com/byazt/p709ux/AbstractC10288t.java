package com.byazt.p709ux;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.ezw.AbstractC7729dt;
import com.byazt.hqs.C8151vf;
import com.byazt.p288bt.InterfaceC7273a;
import com.byazt.p288bt.InterfaceC7275i;
import com.byazt.p305cl.C7406a;
import com.byazt.p321de.C7494fo;
import com.byazt.p321de.C7496i;
import com.byazt.p321de.InterfaceC7492a;
import com.byazt.p321de.InterfaceC7495g;
import com.byazt.p321de.InterfaceC7501y;
import com.byazt.p392gn.InterfaceC8012w;
import com.byazt.p467jr.AbstractC8562t;
import com.byazt.p483kk.C8653i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p551nt.C9245tn;
import com.byazt.p617qv.InterfaceC9674vf;
import com.byazt.p649se.AbstractC9896dt;
import com.byazt.p649se.AbstractC9900i;
import com.byazt.p649se.AbstractC9902l;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p730vw.C10374t;
import com.byazt.p795yr.C10954vf;
import com.byazt.swg.C10068vf;
import com.byazt.zjs.C11074a;
import com.byazt.zjs.C11075t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bytedance.gromore.R$id;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.byazt.ux.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_KEEP_FORMAT_THREAD_ALIVE, 15})
public abstract class AbstractC10288t extends AbstractC7729dt implements Comparable<AbstractC10288t> {

    /* JADX INFO: renamed from: a */
    public InterfaceC7501y f46707a;

    /* JADX INFO: renamed from: ab */
    public double f46708ab;

    /* JADX INFO: renamed from: au */
    public int f46709au;

    /* JADX INFO: renamed from: b */
    public String f46710b;

    /* JADX INFO: renamed from: c */
    public String f46712c;

    /* JADX INFO: renamed from: ce */
    public String f46713ce;

    /* JADX INFO: renamed from: cm */
    public vf f46714cm;

    /* JADX INFO: renamed from: cp */
    public String f46715cp;

    /* JADX INFO: renamed from: cz */
    public String f46716cz;

    /* JADX INFO: renamed from: d */
    public int f46717d;

    /* JADX INFO: renamed from: da */
    public String f46718da;

    /* JADX INFO: renamed from: dh */
    public int f46721dh;

    /* JADX INFO: renamed from: dt */
    public InterfaceC7275i f46722dt;

    /* JADX INFO: renamed from: ef */
    public String f46724ef;

    /* JADX INFO: renamed from: em */
    public int f46725em;

    /* JADX INFO: renamed from: f */
    public int f46726f;

    /* JADX INFO: renamed from: fj */
    public Map<String, String> f46728fj;

    /* JADX INFO: renamed from: fk */
    public long f46729fk;

    /* JADX INFO: renamed from: fo */
    public String f46730fo;

    /* JADX INFO: renamed from: fy */
    public String f46731fy;

    /* JADX INFO: renamed from: g */
    public String f46732g;

    /* JADX INFO: renamed from: gm */
    public String f46733gm;

    /* JADX INFO: renamed from: gn */
    public String f46734gn;

    /* JADX INFO: renamed from: gt */
    public String f46736gt;

    /* JADX INFO: renamed from: h */
    public int f46737h;

    /* JADX INFO: renamed from: hz */
    public boolean f46738hz;

    /* JADX INFO: renamed from: i */
    public InterfaceC7495g f46739i;

    /* JADX INFO: renamed from: if */
    public String f46740if;

    /* JADX INFO: renamed from: jq */
    public double f46741jq;

    /* JADX INFO: renamed from: jr */
    public String f46742jr;

    /* JADX INFO: renamed from: ju */
    public int f46743ju;

    /* JADX INFO: renamed from: kn */
    public String f46745kn;

    /* JADX INFO: renamed from: l */
    public int f46746l;

    /* JADX INFO: renamed from: lg */
    public int f46747lg;

    /* JADX INFO: renamed from: lz */
    public volatile boolean f46749lz;

    /* JADX INFO: renamed from: mg */
    public String f46751mg;

    /* JADX INFO: renamed from: mj */
    public InterfaceC8012w f46752mj;

    /* JADX INFO: renamed from: mp */
    public double f46753mp;

    /* JADX INFO: renamed from: mq */
    public int f46754mq;

    /* JADX INFO: renamed from: my */
    public int f46755my;

    /* JADX INFO: renamed from: n */
    public long f46756n;

    /* JADX INFO: renamed from: o */
    public String f46757o;

    /* JADX INFO: renamed from: or */
    public int f46759or;

    /* JADX INFO: renamed from: ot */
    public double f46760ot;

    /* JADX INFO: renamed from: ox */
    public String f46761ox;

    /* JADX INFO: renamed from: p */
    public int f46762p;

    /* JADX INFO: renamed from: po */
    public Map<String, Object> f46763po;

    /* JADX INFO: renamed from: pw */
    public int f46764pw;

    /* JADX INFO: renamed from: qa */
    public String f46765qa;

    /* JADX INFO: renamed from: r */
    public String f46766r;

    /* JADX INFO: renamed from: s */
    public String f46767s;

    /* JADX INFO: renamed from: sh */
    public String f46768sh;

    /* JADX INFO: renamed from: st */
    public String f46769st;

    /* JADX INFO: renamed from: sx */
    public String f46770sx;

    /* JADX INFO: renamed from: t */
    public InterfaceC7273a f46771t;

    /* JADX INFO: renamed from: td */
    public String f46773td;

    /* JADX INFO: renamed from: u */
    public boolean f46776u;

    /* JADX INFO: renamed from: ud */
    public String f46777ud;

    /* JADX INFO: renamed from: uh */
    public boolean f46778uh;

    /* JADX INFO: renamed from: vc */
    public int f46779vc;

    /* JADX INFO: renamed from: vf */
    public InterfaceC7492a f46780vf;

    /* JADX INFO: renamed from: vi */
    public C8151vf f46781vi;

    /* JADX INFO: renamed from: w */
    public InterfaceC9674vf f46782w;

    /* JADX INFO: renamed from: wh */
    public int f46783wh;

    /* JADX INFO: renamed from: ww */
    public boolean f46785ww;

    /* JADX INFO: renamed from: xj */
    public String f46787xj;

    /* JADX INFO: renamed from: xz */
    public String f46789xz;

    /* JADX INFO: renamed from: y */
    public String f46790y;

    /* JADX INFO: renamed from: yb */
    public volatile boolean f46791yb;

    /* JADX INFO: renamed from: yq */
    public int f46793yq;

    /* JADX INFO: renamed from: yz */
    public boolean f46794yz;

    /* JADX INFO: renamed from: z */
    public String f46795z;

    /* JADX INFO: renamed from: tn */
    public List<String> f46774tn = new ArrayList();

    /* JADX INFO: renamed from: e */
    public int f46723e = -1;

    /* JADX INFO: renamed from: m */
    public int f46750m = 1;

    /* JADX INFO: renamed from: k */
    public int f46744k = 1;

    /* JADX INFO: renamed from: bp */
    public int f46711bp = 1;

    /* JADX INFO: renamed from: oi */
    public int f46758oi = 1;

    /* JADX INFO: renamed from: dd */
    public volatile boolean f46719dd = false;

    /* JADX INFO: renamed from: xp */
    public volatile boolean f46788xp = false;

    /* JADX INFO: renamed from: tc */
    public volatile boolean f46772tc = false;

    /* JADX INFO: renamed from: dg */
    public volatile boolean f46720dg = false;

    /* JADX INFO: renamed from: ls */
    public final Map<String, Object> f46748ls = new C9245tn();

    /* JADX INFO: renamed from: x */
    public boolean f46786x = false;

    /* JADX INFO: renamed from: yf */
    public boolean f46792yf = false;

    /* JADX INFO: renamed from: gq */
    public boolean f46735gq = false;

    /* JADX INFO: renamed from: fc */
    public String f46727fc = "1";

    /* JADX INFO: renamed from: wm */
    public Map<String, Object> f46784wm = new HashMap();

    /* JADX INFO: renamed from: to */
    public Map<String, Object> f46775to = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.byazt.ux.t$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo31471vf();

        /* JADX INFO: renamed from: vf */
        void mo31472vf(AbstractC10288t abstractC10288t);
    }

    public boolean adnHasAdVideoCachedApi() {
        return false;
    }

    @Override // com.byazt.ezw.AbstractC7729dt
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        return null;
    }

    public void bidLoseNotify(Map<String, Object> map) {
    }

    public void bidWinNotify(Map<String, Object> map) {
    }

    public void cancelDownload() {
    }

    public void dislikeClick(String str, Map<String, Object> map) {
    }

    public long getAdId() {
        return 0L;
    }

    public String getAdLifecycleId() {
        return null;
    }

    public Bitmap getAdLogo() {
        return null;
    }

    public View getAdView() {
        return null;
    }

    public int getAppCommentNum() {
        return 0;
    }

    public long getCreativeId() {
        return 0L;
    }

    public AbstractC9904mj getDislikeDialog(Activity activity) {
        return null;
    }

    public AbstractC9904mj getDislikeDialog(Dialog dialog, Integer[] numArr) {
        return null;
    }

    public AbstractC9896dt getDislikeInfo() {
        return null;
    }

    public int getDownloadStatus() {
        return -1;
    }

    public AbstractC9900i getDownloadStatusController() {
        return null;
    }

    public C7496i getGMNativeCustomVideoReporter() {
        return null;
    }

    public int[] getMinWindowSize() {
        return null;
    }

    public String getReqId() {
        return null;
    }

    public Bitmap getSplashBitMap() {
        return null;
    }

    public View getSplashCardView() {
        return null;
    }

    public AbstractC9902l getVideoCoverImage() {
        return null;
    }

    public double getVideoDuration() {
        return 0.0d;
    }

    public String getVideoUrl() {
        return null;
    }

    public View getVideoView() {
        return null;
    }

    public abstract boolean hasDestroyed();

    public boolean hasDislike() {
        return false;
    }

    public void hideSkipBtn() {
    }

    public void hideSkipButton() {
    }

    public boolean isAdnPreload() {
        return false;
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void pauseAppDownload() {
    }

    public void render() {
    }

    public void resumeAppDownload() {
    }

    public void setActivityForDownloadApp(Activity activity) {
    }

    public void setAdInteractionListener(C11074a c11074a) {
    }

    public void setCanInterruptVideoPlay(boolean z) {
    }

    public void setDislikeDialog(Dialog dialog, Integer[] numArr) {
    }

    public void setDownloadListener(C11075t c11075t) {
    }

    public void setDrawVideoListener(C10068vf c10068vf) {
    }

    public void setPauseIcon(Bitmap bitmap, int i) {
    }

    public void setRewardAdPlayAgainController(Object obj) {
    }

    public void setSlideIntervalTime(int i) {
    }

    public void setVideoAdListener(C10374t c10374t) {
    }

    public void showAd(Activity activity, Object obj, String str) {
    }

    public void showMinWindow(Rect rect, InterfaceC8012w interfaceC8012w) {
    }

    public void showSplashAd(ViewGroup viewGroup) {
    }

    public void showSplashCardView(ViewGroup viewGroup, Activity activity) {
    }

    public void splashMinWindowAnimationFinish() {
    }

    public void unregisterView() {
    }

    public void uploadDislikeEvent(String str) {
    }

    public void setOriginPrimeRit(String str) {
        this.f46736gt = str;
    }

    public String getOriginPrimeRit() {
        return this.f46736gt;
    }

    public void setUseFromCache(boolean z) {
        this.f46738hz = z;
    }

    public boolean isUseFromCache() {
        return this.f46738hz;
    }

    public void setOriginLinkId(String str) {
        this.f46745kn = str;
    }

    public String getOriginLinkId() {
        return this.f46745kn;
    }

    public void setIsRefresh(int i) {
        this.f46721dh = i;
    }

    public int getIsRefresh() {
        return this.f46721dh;
    }

    public int getSupportRender() {
        return this.f46759or;
    }

    public void setSupportRender(int i) {
        this.f46759or = i;
    }

    public void setIfReuseAds(int i) {
        this.f46717d = i;
    }

    public int getIfReuseAds() {
        return this.f46717d;
    }

    public boolean isIsCallback() {
        return this.f46792yf;
    }

    public void setIsCallback(boolean z) {
        this.f46792yf = z;
    }

    public boolean isTimeoutFill() {
        return this.f46786x;
    }

    public void setTimeoutFill(boolean z) {
        this.f46786x = z;
    }

    public void setMediaExtraInfo(Map<String, Object> map) {
        if (map != null) {
            this.f46748ls.putAll(map);
        }
    }

    public Map<String, Object> getMediaExtraInfo() {
        return this.f46748ls;
    }

    public boolean isShowRepeatOnce() {
        if (this.f46719dd) {
            return true;
        }
        this.f46719dd = true;
        return false;
    }

    public boolean isShowListenRepeatOnce() {
        if (this.f46788xp) {
            return true;
        }
        this.f46788xp = true;
        return false;
    }

    public boolean isClickListenRepeatOnce() {
        if (this.f46772tc) {
            return true;
        }
        this.f46772tc = true;
        return false;
    }

    public boolean isClickListenRepeatPlayAgainOnce() {
        if (this.f46720dg) {
            return true;
        }
        this.f46720dg = true;
        return false;
    }

    public int getPricingType() {
        return this.f46709au;
    }

    public void setPricingType(int i) {
        this.f46709au = i;
    }

    public void setUseCustomVideo(boolean z) {
        this.f46776u = z;
    }

    public boolean isUseCustomVideo() {
        return this.f46776u;
    }

    public String getWinCallback() {
        return this.f46710b;
    }

    public void setWinCallback(String str) {
        this.f46710b = str;
    }

    public String getFailCallback() {
        return this.f46757o;
    }

    public void setFailCallback(String str) {
        this.f46757o = str;
    }

    public String getAid() {
        return this.f46740if;
    }

    public void setAid(String str) {
        this.f46740if = str;
    }

    public String getAdExtra() {
        return this.f46742jr;
    }

    public void setAdExtra(String str) {
        this.f46742jr = str;
    }

    public int getSubAdType() {
        return this.f46725em;
    }

    public void setSubAdType(int i) {
        this.f46725em = i;
    }

    public int getOriginType() {
        return this.f46793yq;
    }

    public void setOriginType(int i) {
        this.f46793yq = i;
    }

    public void setLinkIdFromRealReq(String str) {
        this.f46768sh = str;
    }

    public void setMediationRitReqTypeFromRealReq(int i) {
        this.f46711bp = i;
    }

    public void setMediationRitReqTypeSrcFromRealReq(int i) {
        this.f46758oi = i;
    }

    public int getMediationRitReqType(String str) {
        if (TextUtils.equals(str, this.f46768sh)) {
            return this.f46711bp;
        }
        return this.f46750m;
    }

    public void setMediationRitReqType(int i) {
        this.f46750m = i;
    }

    public int getMediationRitReqTypeSrc(String str) {
        if (TextUtils.equals(str, this.f46768sh)) {
            return this.f46758oi;
        }
        return this.f46744k;
    }

    public void setMediationRitReqTypeSrc(int i) {
        this.f46744k = i;
    }

    public String getRegUrl() {
        return this.f46731fy;
    }

    public void setRegUrl(String str) {
        this.f46731fy = str;
    }

    public String getRegNumber() {
        return this.f46724ef;
    }

    public void setRegNumber(String str) {
        this.f46724ef = str;
    }

    public String getFunctionDescUrl() {
        return this.f46733gm;
    }

    public void setFunctionDescUrl(String str) {
        this.f46733gm = str;
    }

    public void putExtraMsg(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        this.f46784wm.put(str, obj);
    }

    public void putExtraMsg(Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        this.f46784wm.putAll(map);
    }

    public final Map<String, Object> getExtraMsg() {
        return this.f46784wm;
    }

    public String getErrorMsg() {
        return this.f46777ud;
    }

    public void setErrorMsg(String str) {
        this.f46777ud = str;
    }

    public String getLevelTag() {
        return this.f46769st;
    }

    public void setLevelTag(String str) {
        this.f46769st = str;
    }

    public boolean isHasShown() {
        return this.f46791yb;
    }

    public void setHasShown(boolean z) {
        this.f46791yb = z;
    }

    public boolean isHasShowCallback() {
        return this.f46749lz;
    }

    public void setHasShowCallback(boolean z) {
        this.f46749lz = z;
    }

    public final void setFillTime(long j) {
        if (this.f46729fk == 0) {
            this.f46729fk = j;
        }
    }

    public final long getFillTime() {
        return this.f46729fk;
    }

    public Map<String, Object> getEventMap() {
        return this.f46775to;
    }

    public void putEventParam(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        this.f46775to.put(str, obj);
    }

    public void putEventParams(Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        this.f46775to.putAll(map);
    }

    public void setExchangeRate(String str) {
        this.f46727fc = str;
    }

    public String getExchangeRate() {
        return this.f46727fc;
    }

    public void setAdNetWorkName(String str) {
        this.f46713ce = str;
    }

    public String getAdNetWorkName() {
        return this.f46713ce;
    }

    public void setCustomAdNetWorkName(String str) {
        this.f46770sx = str;
    }

    public String getCustomAdNetWorkName() {
        return this.f46770sx;
    }

    public String getAdnName() {
        return TextUtils.isEmpty(this.f46713ce) ? this.f46770sx : this.f46713ce;
    }

    public void setSdkVersion(String str) {
        this.f46789xz = str;
    }

    public String getSdkVersion() {
        return this.f46789xz;
    }

    public void setExpressAd(boolean z) {
        this.f46785ww = z;
    }

    public boolean isExpressAd() {
        return this.f46785ww;
    }

    public void setImageMode(int i) {
        this.f46762p = i;
    }

    public void setInteractionType(int i) {
        this.f46723e = i;
    }

    public int getInteractionType() {
        return this.f46723e;
    }

    public int getImageMode() {
        return this.f46762p;
    }

    @Deprecated
    public int getSdkNum() {
        return this.f46783wh;
    }

    public int getAdNetworkPlatformId() {
        return this.f46783wh;
    }

    public void setSdkNum(int i) {
        this.f46783wh = i;
    }

    public void setRit(String str) {
        this.f46718da = str;
    }

    public String getAdNetworkSlotId() {
        return this.f46761ox;
    }

    public void setAdNetworkSlotId(String str) {
        this.f46761ox = str;
    }

    public String getStore() {
        return this.f46773td;
    }

    public void setStore(String str) {
        this.f46773td = str;
    }

    public boolean getIsAppDownload() {
        return this.f46794yz;
    }

    public void setIsAppDownload(boolean z) {
        this.f46794yz = z;
    }

    public boolean hasAppInfo() {
        if (!TextUtils.isEmpty(this.f46751mg) || !TextUtils.isEmpty(this.f46734gn) || this.f46756n > 0 || !TextUtils.isEmpty(this.f46766r)) {
            return true;
        }
        Map<String, String> map = this.f46728fj;
        return ((map == null || map.size() <= 0) && TextUtils.isEmpty(this.f46767s) && TextUtils.isEmpty(this.f46787xj) && TextUtils.isEmpty(this.f46733gm)) ? false : true;
    }

    public String getAppName() {
        return this.f46751mg;
    }

    public void setAppName(String str) {
        this.f46751mg = str;
    }

    public String getAuthorName() {
        return this.f46734gn;
    }

    public void setAuthorName(String str) {
        this.f46734gn = str;
    }

    public long getPackageSizeBytes() {
        return this.f46756n;
    }

    public void setPackageSizeBytes(long j) {
        this.f46756n = j;
    }

    public String getPermissionsUrl() {
        return this.f46766r;
    }

    public void setPermissionsUrl(String str) {
        this.f46766r = str;
    }

    public String getPrivacyAgreement() {
        return this.f46767s;
    }

    public void setPrivacyAgreement(String str) {
        this.f46767s = str;
    }

    public String getVersionName() {
        return this.f46787xj;
    }

    public void setVersionName(String str) {
        this.f46787xj = str;
    }

    public Map<String, String> getPermissionsMap() {
        return this.f46728fj;
    }

    public void setPermissionsMap(Map<String, String> map) {
        this.f46728fj = map;
    }

    public Map<String, Object> getAppInfoExtra() {
        return this.f46763po;
    }

    public void setAppInfoExtra(Map<String, Object> map) {
        this.f46763po = map;
    }

    public double getCpm() {
        try {
        } catch (NumberFormatException e) {
            C8826qa.m41139vf(e);
        }
        if (isServerBiddingAd()) {
            if (getServerBiddingShowCpm() < 0.0d) {
                return 0.0d;
            }
            return getServerBiddingShowCpm();
        }
        if (isClientBiddingAd() || isMultiBiddingAd()) {
            return this.f46760ot * Double.valueOf(this.f46727fc).doubleValue();
        }
        return this.f46760ot;
    }

    public String getDiscount() {
        return this.f46715cp;
    }

    public void setDiscount(String str) {
        this.f46715cp = str;
    }

    public double getStrategyCpm() {
        if (TextUtils.isEmpty(this.f46715cp)) {
            return getCpm();
        }
        try {
            double d = Double.parseDouble(this.f46715cp);
            if (d > 0.0d && d <= 100.0d) {
                return (getCpm() * d) / 100.0d;
            }
            return getCpm();
        } catch (Exception unused) {
            return getCpm();
        }
    }

    public void setCpm(double d) {
        this.f46760ot = d;
    }

    public double getBiddingCpmWithOutExchangeRate() {
        if (!isServerBiddingAd()) {
            return this.f46760ot;
        }
        if (getServerBiddingShowCpm() < 0.0d) {
            return 0.0d;
        }
        return getServerBiddingShowCpm();
    }

    public double getServerBiddingShowCpm() {
        return this.f46708ab;
    }

    public void setServerBiddingShowCpm(double d) {
        this.f46708ab = d;
    }

    public double getServerBiddingLoadCpm() {
        return this.f46753mp;
    }

    public void setServerBiddingLoadCpm(double d) {
        this.f46753mp = d;
    }

    public String getNetWorkPlatFormCpm() {
        if (!isServerBiddingAd()) {
            return String.valueOf(getCpm());
        }
        if (getServerBiddingShowCpm() < 0.0d) {
            return BiddingConst.ADN_ID.OTHER;
        }
        return String.valueOf(getServerBiddingShowCpm());
    }

    public String getMultiCpm() {
        if (!isServerBiddingAd()) {
            return String.valueOf(getCpm());
        }
        if (getServerBiddingLoadCpm() < 0.0d) {
            return BiddingConst.ADN_ID.OTHER;
        }
        return String.valueOf(getServerBiddingLoadCpm());
    }

    public boolean isServerBiddingAd() {
        return this.f46779vc == 2;
    }

    public boolean canAdReuse() {
        int i = this.f46779vc;
        return i == 0 || i == 100;
    }

    public boolean isClientBiddingAd() {
        return this.f46779vc == 1;
    }

    public boolean isMultiBiddingAd() {
        return this.f46779vc == 3;
    }

    public boolean isNormalAd() {
        return this.f46779vc == 0;
    }

    public boolean isPAd() {
        return this.f46779vc == 100;
    }

    public void setAdType(int i) {
        this.f46764pw = i;
    }

    public int getAdNetworkSlotType() {
        return this.f46779vc;
    }

    public void setAdNetworkSlotType(int i) {
        this.f46779vc = i;
    }

    public void setShowSort(int i) {
        this.f46755my = i;
    }

    public int getShowSort() {
        return this.f46755my;
    }

    public void setLoadSort(int i) {
        this.f46754mq = i;
    }

    public int getLoadSort() {
        return this.f46754mq;
    }

    public List<String> getImages() {
        return this.f46774tn;
    }

    public void setImages(List<String> list) {
        if (list != null) {
            this.f46774tn.addAll(list);
        }
    }

    public void setIconUrl(String str) {
        this.f46730fo = str;
    }

    public String getIconUrl() {
        return this.f46730fo;
    }

    public String getImageUrl() {
        return this.f46795z;
    }

    public void setImageUrl(String str) {
        this.f46795z = str;
    }

    public int getImageWidth() {
        return this.f46746l;
    }

    public void setImageWidth(int i) {
        this.f46746l = i;
    }

    public int getImageHeight() {
        return this.f46743ju;
    }

    public void setImageHeight(int i) {
        this.f46743ju = i;
    }

    public String getActionText() {
        return this.f46765qa;
    }

    public void setActionText(String str) {
        this.f46765qa = str;
    }

    public String getPackageName() {
        return this.f46716cz;
    }

    public void setPackageName(String str) {
        this.f46716cz = str;
    }

    public void setAppSize(int i) {
        this.f46726f = i;
    }

    public int getAppSize() {
        return this.f46726f;
    }

    public int getAdType() {
        return this.f46764pw;
    }

    public String getAdTitle() {
        return this.f46790y;
    }

    public void setTitle(String str) {
        this.f46790y = str;
    }

    public void setAdDescription(String str) {
        this.f46732g = str;
    }

    public String getAdDescription() {
        return this.f46732g;
    }

    public double getStarRating() {
        return this.f46741jq;
    }

    public void setRating(double d) {
        this.f46741jq = d;
    }

    public void setSource(String str) {
        this.f46712c = str;
    }

    public String getSource() {
        return this.f46712c;
    }

    public final boolean isReady(String str) {
        Integer numIsReadyStatus = isReadyStatus();
        return numIsReadyStatus.intValue() == 1 ? !C10954vf.m53508vf().m50343vf(str, this) : numIsReadyStatus.intValue() == 2;
    }

    public Integer isReadyStatus() {
        return 1;
    }

    public void setVideoWidth(int i) {
        this.f46737h = i;
    }

    public int getVideoWidth() {
        return this.f46737h;
    }

    public void setVideoHeight(int i) {
        this.f46747lg = i;
    }

    public int getVideoHeight() {
        return this.f46747lg;
    }

    public boolean isCacheSuccess() {
        return this.f46778uh;
    }

    public void setCacheSuccess(boolean z) {
        this.f46778uh = z;
    }

    /* JADX INFO: renamed from: vf */
    private void m50327vf(ViewGroup viewGroup, C7494fo c7494fo) {
        m50326vf(viewGroup);
        View viewFindViewById = viewGroup.findViewById(R$id.tt_mediation_mtg_ad_choice);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        if (c7494fo != null) {
            clearLogoView(viewGroup.findViewById(c7494fo.f31795l));
        }
    }

    public void registerView(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, List<View> list4, View view) {
        m50327vf(viewGroup, null);
    }

    public void registerViewForInteraction(@NonNull Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, C7494fo c7494fo, List<View> list4) {
        if (list3 != null) {
            if (list2 == null) {
                list2 = new ArrayList<>();
            }
            list2.addAll(list3);
        }
        m50327vf(viewGroup, c7494fo);
    }

    public void clearLogoView(View view) {
        if (view != null) {
            view.setVisibility(0);
            if (view instanceof ViewGroup) {
                ((ViewGroup) view).removeAllViews();
            } else if (view instanceof ImageView) {
                ((ImageView) view).setImageDrawable(null);
            }
        }
    }

    public void removeSelfFromParent(View view) {
        if (view != null) {
            try {
                ViewParent parent = view.getParent();
                if (parent == null || !(parent instanceof ViewGroup)) {
                    return;
                }
                ((ViewGroup) parent).removeView(view);
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m50326vf(@NonNull ViewGroup viewGroup) {
        try {
            if (viewGroup.getChildCount() == 0 || getAdNetworkPlatformId() == 3) {
                return;
            }
            int i = 0;
            if (viewGroup.getChildAt(0) instanceof ViewGroup) {
                ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(0);
                if (!MediationConstant.TT_GDT_NATIVE_ROOT_VIEW_TAG.equals(viewGroup2.getTag(R$id.tt_mediation_gdt_developer_view_root_tag_key)) && !MediationConstant.TT_GDT_NATIVE_ROOT_VIEW_TAG.equals(viewGroup2.getTag(2114387452))) {
                    return;
                }
                viewGroup.removeView(viewGroup2);
                while (i < viewGroup2.getChildCount()) {
                    View childAt = viewGroup2.getChildAt(i);
                    if (childAt == null || (!MediationConstant.TT_GDT_NATIVE_VIEW_TAG.equals(childAt.getTag(R$id.tt_mediation_gdt_developer_view_tag_key)) && !MediationConstant.TT_GDT_NATIVE_VIEW_TAG.equals(childAt.getTag(2114387451)))) {
                        i++;
                    }
                    viewGroup2.removeView(childAt);
                    viewGroup.addView(childAt, childAt.getLayoutParams());
                }
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    public void onDestroy() {
        this.f46780vf = null;
        this.f46707a = null;
        this.f46771t = null;
    }

    @Override // java.lang.Comparable
    public int compareTo(AbstractC10288t abstractC10288t) {
        if (abstractC10288t == null || this.f46754mq > abstractC10288t.getLoadSort()) {
            return 1;
        }
        if (this.f46754mq < abstractC10288t.getLoadSort()) {
            return -1;
        }
        if (this.f46755my > abstractC10288t.getShowSort()) {
            return 1;
        }
        return this.f46755my < abstractC10288t.getShowSort() ? -1 : 0;
    }

    public InterfaceC7492a getGMNativeAdListener() {
        return this.f46780vf;
    }

    public InterfaceC9674vf getGMDrawAdListener() {
        return this.f46782w;
    }

    public InterfaceC7501y getGMVideoListener() {
        return this.f46707a;
    }

    public InterfaceC7273a getGMAdAppDownloadListener() {
        return this.f46771t;
    }

    public void setGMVideoRewardListener(InterfaceC7495g interfaceC7495g) {
        this.f46739i = interfaceC7495g;
    }

    public void setGmShakeViewListener(InterfaceC7275i interfaceC7275i) {
        this.f46722dt = interfaceC7275i;
    }

    public void setTTNativeAdListener(InterfaceC7492a interfaceC7492a) {
        this.f46780vf = interfaceC7492a;
    }

    public void setTTVideoListener(InterfaceC7501y interfaceC7501y) {
        this.f46707a = interfaceC7501y;
    }

    public void setTTAdAppDownloadListener(final InterfaceC7273a interfaceC7273a) {
        if (interfaceC7273a != null) {
            this.f46771t = new InterfaceC7273a() { // from class: com.byazt.ux.t.1
                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: vf */
                public void mo27523vf() {
                    C8653i.m40024t(new Runnable() { // from class: com.byazt.ux.t.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            interfaceC7273a.mo27523vf();
                        }
                    });
                }

                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: a */
                public void mo27521a() {
                    C8653i.m40024t(new Runnable() { // from class: com.byazt.ux.t.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            interfaceC7273a.mo27521a();
                        }
                    });
                }

                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: vf */
                public void mo27524vf(final long j, final long j2, final int i, final int i2, @Nullable final String str, @Nullable final String str2) {
                    C8653i.m40024t(new Runnable() { // from class: com.byazt.ux.t.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            interfaceC7273a.mo27524vf(j, j2, i, i2, str, str2);
                        }
                    });
                }

                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: vf */
                public void mo27525vf(final long j, final long j2, @Nullable final String str, @Nullable final String str2) {
                    C8653i.m40024t(new Runnable() { // from class: com.byazt.ux.t.1.4
                        @Override // java.lang.Runnable
                        public void run() {
                            interfaceC7273a.mo27525vf(j, j2, str, str2);
                        }
                    });
                }

                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: a */
                public void mo27522a(final long j, final long j2, @Nullable final String str, @Nullable final String str2) {
                    C8653i.m40024t(new Runnable() { // from class: com.byazt.ux.t.1.5
                        @Override // java.lang.Runnable
                        public void run() {
                            interfaceC7273a.mo27522a(j, j2, str, str2);
                        }
                    });
                }

                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: vf */
                public void mo27526vf(final long j, @Nullable final String str, @Nullable final String str2) {
                    C8653i.m40024t(new Runnable() { // from class: com.byazt.ux.t.1.6
                        @Override // java.lang.Runnable
                        public void run() {
                            interfaceC7273a.mo27526vf(j, str, str2);
                        }
                    });
                }

                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: vf */
                public void mo27527vf(@Nullable final String str, @Nullable final String str2) {
                    C8653i.m40024t(new Runnable() { // from class: com.byazt.ux.t.1.7
                        @Override // java.lang.Runnable
                        public void run() {
                            interfaceC7273a.mo27527vf(str, str2);
                        }
                    });
                }
            };
        }
    }

    public void setGMDrawAdListener(InterfaceC9674vf interfaceC9674vf) {
        this.f46782w = interfaceC9674vf;
    }

    public void setTTAdatperCallback(InterfaceC8012w interfaceC8012w) {
        this.f46752mj = interfaceC8012w;
    }

    public InterfaceC8012w getTTAdatperCallback() {
        return this.f46752mj;
    }

    public boolean isCustomAd() {
        return (this instanceof C7406a) || (this instanceof AbstractC8562t);
    }

    public void setDislikeCallback(Activity activity, C8151vf c8151vf) {
        this.f46781vi = c8151vf;
    }

    public C8151vf getDislikeCallback() {
        return this.f46781vi;
    }

    public boolean isLoadByDexPl() {
        return this.f46735gq;
    }

    public void setLoadByDexPl(boolean z) {
        this.f46735gq = z;
    }

    public vf getCallBack() {
        return this.f46714cm;
    }

    public void setCallBack(vf vfVar) {
        this.f46714cm = vfVar;
    }
}
