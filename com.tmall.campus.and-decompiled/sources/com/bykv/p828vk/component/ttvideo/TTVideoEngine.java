package com.bykv.p828vk.component.ttvideo;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.byazt.p545nl.PluginConstants;
import com.bykv.p828vk.component.ttvideo.DataLoaderHelper;
import com.bykv.p828vk.component.ttvideo.log.C11342d;
import com.bykv.p828vk.component.ttvideo.log.EnumC11343e;
import com.bykv.p828vk.component.ttvideo.log.InterfaceC11339a;
import com.bykv.p828vk.component.ttvideo.log.InterfaceC11340b;
import com.bykv.p828vk.component.ttvideo.log.VideoEventEngineUploader;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.component.ttvideo.player.TTPlayerConfiger;
import com.bykv.p828vk.component.ttvideo.utils.C11377a;
import com.bykv.p828vk.component.ttvideo.utils.EngineThreadPool;
import com.bykv.p828vk.component.ttvideo.utils.Error;
import com.bykv.p828vk.component.ttvideo.utils.TTVideoEngineLog;
import com.kuaishou.weapon.p887p0.C13009t;
import com.p1574uc.webview.export.media.MessageID;
import java.io.FileDescriptor;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TTVideoEngine implements InterfaceC11339a, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener {
    public static final int ENGINE_STATE_ERROR = 4;
    public static final int ENGINE_STATE_PLAYER_RUNNING = 3;
    public static final int ENGINE_STATE_RELEASE = 5;
    public static final int ENGINE_STATE_UNKNOWN = 0;
    public static final int LOAD_STATE_ERROR = 3;
    public static final int LOAD_STATE_PLAYABLE = 1;
    public static final int LOAD_STATE_STALLED = 2;
    public static final int LOAD_STATE_UNKNOWN = 0;
    public static final int PLAYBACK_STATE_ERROR = 3;
    public static final int PLAYBACK_STATE_PAUSED = 2;
    public static final int PLAYBACK_STATE_PLAYING = 1;
    public static final int PLAYBACK_STATE_STOPPED = 0;
    public static final int PLAYER_BUFFERING_DATA_OF_MILLISECONDS = 118;
    public static final int PLAYER_BUFFERING_TIMEOUT = 11;
    public static final int PLAYER_MAX_BUFFERING_DATA_OF_MILLISECONDS = 202;
    public static final int PLAYER_NETWORK_TIMEOUT = 12;
    public static final int PLAYER_OPTION_ENABLE_DATALOADER = 160;
    public static final int PLAYER_OPTION_NOTIFY_BUFFERING_DIRECTLY = 322;
    public static final int PLAYER_OPTION_OUTPUT_LOG = 472;
    public static final int PLAYER_TIME_BASE = 1000000;
    public static final int PLAYER_TYPE_OS = 1;
    public static final int PLAYER_TYPE_OWN = 0;

    /* JADX INFO: renamed from: l0 */
    private static boolean f51762l0;

    /* JADX INFO: renamed from: B */
    VideoEngineSimpleCallback f51764B;

    /* JADX INFO: renamed from: C */
    SeekCompletionListener f51765C;

    /* JADX INFO: renamed from: D */
    private final Context f51766D;

    /* JADX INFO: renamed from: E */
    private Surface f51767E;

    /* JADX INFO: renamed from: F */
    private SurfaceHolder f51768F;

    /* JADX INFO: renamed from: G */
    private final InterfaceC11340b f51769G;

    /* JADX INFO: renamed from: H */
    private MediaPlayer f51770H;

    /* JADX INFO: renamed from: I */
    private Handler f51771I;

    /* JADX INFO: renamed from: K */
    private boolean f51773K;

    /* JADX INFO: renamed from: W */
    private final C11377a f51785W;

    /* JADX INFO: renamed from: a */
    private boolean f51789a;

    /* JADX INFO: renamed from: b */
    private int f51791b;

    /* JADX INFO: renamed from: c */
    private boolean f51793c;

    /* JADX INFO: renamed from: d */
    private boolean f51795d;

    /* JADX INFO: renamed from: e */
    private int f51797e;

    /* JADX INFO: renamed from: e0 */
    private long f51798e0;

    /* JADX INFO: renamed from: f0 */
    private long f51800f0;

    /* JADX INFO: renamed from: g0 */
    private FileDescriptor f51802g0;

    /* JADX INFO: renamed from: h */
    private boolean f51803h;

    /* JADX INFO: renamed from: h0 */
    private SurfaceHolderCallbackC11337b f51804h0;

    /* JADX INFO: renamed from: i */
    private boolean f51805i;

    /* JADX INFO: renamed from: j */
    private boolean f51807j;

    /* JADX INFO: renamed from: o */
    private boolean f51814o;

    /* JADX INFO: renamed from: p */
    private boolean f51815p;

    /* JADX INFO: renamed from: t */
    private boolean f51819t;

    /* JADX INFO: renamed from: v */
    private boolean f51821v;

    /* JADX INFO: renamed from: x */
    private int f51823x;

    /* JADX INFO: renamed from: y */
    private String f51824y;

    /* JADX INFO: renamed from: z */
    private int f51825z;

    /* JADX INFO: renamed from: f */
    private boolean f51799f = true;

    /* JADX INFO: renamed from: g */
    private boolean f51801g = true;

    /* JADX INFO: renamed from: k */
    private int f51809k = 0;

    /* JADX INFO: renamed from: l */
    private int f51811l = 0;

    /* JADX INFO: renamed from: m */
    private int f51812m = 0;

    /* JADX INFO: renamed from: n */
    private int f51813n = 0;

    /* JADX INFO: renamed from: q */
    private int f51816q = 0;

    /* JADX INFO: renamed from: r */
    private int f51817r = 30;

    /* JADX INFO: renamed from: s */
    private int f51818s = 5000;

    /* JADX INFO: renamed from: u */
    private int f51820u = 1;

    /* JADX INFO: renamed from: w */
    private boolean f51822w = true;

    /* JADX INFO: renamed from: A */
    private final HashMap<String, String> f51763A = new HashMap<>();

    /* JADX INFO: renamed from: J */
    private int f51772J = 0;

    /* JADX INFO: renamed from: L */
    private float f51774L = -1.0f;

    /* JADX INFO: renamed from: M */
    private boolean f51775M = false;

    /* JADX INFO: renamed from: N */
    private String f51776N = "";

    /* JADX INFO: renamed from: O */
    private boolean f51777O = false;

    /* JADX INFO: renamed from: P */
    private String f51778P = "";

    /* JADX INFO: renamed from: Q */
    private int f51779Q = 0;

    /* JADX INFO: renamed from: R */
    private boolean f51780R = false;

    /* JADX INFO: renamed from: S */
    private Error f51781S = null;

    /* JADX INFO: renamed from: T */
    private boolean f51782T = false;

    /* JADX INFO: renamed from: U */
    private boolean f51783U = false;

    /* JADX INFO: renamed from: V */
    private int f51784V = -1;

    /* JADX INFO: renamed from: X */
    private boolean f51786X = false;

    /* JADX INFO: renamed from: Y */
    private final Map<String, String> f51787Y = new HashMap();

    /* JADX INFO: renamed from: Z */
    private final List<String> f51788Z = new ArrayList();

    /* JADX INFO: renamed from: a0 */
    private String f51790a0 = null;

    /* JADX INFO: renamed from: b0 */
    private boolean f51792b0 = false;

    /* JADX INFO: renamed from: c0 */
    private long f51794c0 = 0;

    /* JADX INFO: renamed from: d0 */
    private int f51796d0 = -1;

    /* JADX INFO: renamed from: i0 */
    private int f51806i0 = 0;

    /* JADX INFO: renamed from: j0 */
    private int f51808j0 = 0;

    /* JADX INFO: renamed from: k0 */
    private int f51810k0 = 5000;

    /* JADX INFO: renamed from: com.bykv.vk.component.ttvideo.TTVideoEngine$a */
    public class RunnableC11328a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ MediaPlayer f51826a;

        public RunnableC11328a(TTVideoEngine tTVideoEngine, MediaPlayer mediaPlayer) {
            this.f51826a = mediaPlayer;
        }

        @Override // java.lang.Runnable
        public void run() {
            MediaPlayer mediaPlayer = this.f51826a;
            if (mediaPlayer != null) {
                try {
                    mediaPlayer.release();
                } catch (Exception e) {
                    TTVideoEngineLog.m55290i("TTVideoEngine", "release Exception " + e);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.bykv.vk.component.ttvideo.TTVideoEngine$b */
    public class HandlerC11329b extends Handler {
        public HandlerC11329b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            VideoEngineSimpleCallback videoEngineSimpleCallback;
            super.handleMessage(message);
            if (message.what == 10) {
                String str = (String) message.obj;
                long j = message.arg1;
                if (TTVideoEngine.this.f51791b == 5 || !TTVideoEngine.this.f51787Y.containsKey(str) || (videoEngineSimpleCallback = TTVideoEngine.this.f51764B) == null) {
                    return;
                }
                videoEngineSimpleCallback.onMDLHitCache(str, j);
            }
        }
    }

    /* JADX INFO: renamed from: com.bykv.vk.component.ttvideo.TTVideoEngine$c */
    public static class RunnableC11330c implements Runnable {

        /* JADX INFO: renamed from: a */
        private final Map<String, String> f51828a;

        /* JADX INFO: renamed from: b */
        private final WeakReference<TTVideoEngine> f51829b;

        public RunnableC11330c(TTVideoEngine tTVideoEngine, Map<String, String> map) {
            this.f51829b = new WeakReference<>(tTVideoEngine);
            this.f51828a = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            Map<String, String> map;
            TTVideoEngine tTVideoEngine = this.f51829b.get();
            if (tTVideoEngine == null || tTVideoEngine.f51791b == 5 || (map = this.f51828a) == null || map.size() <= 0) {
                return;
            }
            for (String str : this.f51828a.keySet()) {
                String str2 = this.f51828a.get(str);
                long cacheFileSizeByFilePath = !TextUtils.isEmpty(str2) ? TTVideoEngine.getCacheFileSizeByFilePath(str, str2) : TTVideoEngine.getCacheFileSize(str);
                if (tTVideoEngine.f51771I != null) {
                    int i = (int) cacheFileSizeByFilePath;
                    tTVideoEngine.f51771I.sendMessage(Message.obtain(tTVideoEngine.f51771I, 10, i, i, str));
                }
            }
        }
    }

    public TTVideoEngine(Context context, int i) {
        TTVideoEngineLog.m55290i("TTVideoEngine", "init, type:" + i + ", context:" + context + ", this:" + this);
        this.f51766D = context;
        this.f51825z = i;
        this.f51819t = f51762l0;
        this.f51769G = new C11342d(context, this);
        this.f51785W = new C11377a();
        EnumC11343e.instance.m55266a(context);
    }

    /* JADX INFO: renamed from: a */
    private String m55205a(String str, String str2, long j, String[] strArr, String str3) {
        String str_proxyUrl = DataLoaderHelper.getDataLoader()._proxyUrl(str, str2, j, strArr, str3);
        if (!TextUtils.isEmpty(str_proxyUrl)) {
            TTVideoEngineLog.m55290i("TTVideoEngine", "_mdlUrl get proxyUrl: key = " + str + ", videoId = " + str2);
            if (TextUtils.isEmpty(str2)) {
                str2 = str;
            }
            this.f51790a0 = str2;
            if (!TextUtils.isEmpty(str)) {
                this.f51787Y.put(str, str3);
            }
            m55219d();
        }
        return str_proxyUrl;
    }

    /* JADX INFO: renamed from: a */
    private void m55206a(int i, int i2) {
        if (this.f51811l != i) {
            TTVideoEngineLog.m55290i("TTVideoEngine", "load state changed prev:" + this.f51811l + ", new:" + i);
            if (i == 2 && this.f51789a && !this.f51793c && this.f51811l != 3) {
                this.f51784V = i2;
            }
            this.f51811l = i;
            VideoEngineSimpleCallback videoEngineSimpleCallback = this.f51764B;
            if (videoEngineSimpleCallback != null) {
                if (this.f51782T || i != 3) {
                    videoEngineSimpleCallback.onLoadStateChanged(this, i);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m55207a(Error error) {
        C11377a c11377a = this.f51785W;
        if (c11377a != null) {
            this.f51769G.mo55253b(c11377a.m55295b());
        }
        this.f51769G.mo55249a(error, 0);
        this.f51807j = false;
        VideoEngineSimpleCallback videoEngineSimpleCallback = this.f51764B;
        if (videoEngineSimpleCallback != null) {
            videoEngineSimpleCallback.onError(error);
        }
        this.f51779Q = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x01b0  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m55208a(String str, HashMap map) {
        Surface surface;
        VideoEngineSimpleCallback videoEngineSimpleCallback;
        String str2 = Error.VideoOwnPlayer;
        if (this.f51783U) {
            TTVideoEngineLog.m55293w("TTVideoEngine", "_playInternal should stop");
            return;
        }
        if (this.f51770H != null && isSystemPlayer()) {
            this.f51770H.release();
            this.f51770H = null;
            this.f51792b0 = false;
        }
        m55214b(str);
        if (this.f51770H == null) {
            MediaPlayer mediaPlayerM55240a = C11336a.m55240a(this.f51766D, this.f51825z);
            this.f51770H = mediaPlayerM55240a;
            int playerType = mediaPlayerM55240a.getPlayerType();
            if (playerType == 0) {
                this.f51825z = 1;
            } else if (playerType == 1) {
                this.f51825z = 0;
            }
            this.f51770H.setOnPreparedListener(this);
            this.f51770H.setOnBufferingUpdateListener(this);
            this.f51770H.setOnCompletionListener(this);
            this.f51770H.setOnErrorListener(this);
            this.f51770H.setOnSeekCompleteListener(this);
            this.f51770H.setOnInfoListener(this);
            this.f51770H.setOnVideoSizeChangedListener(this);
            m55239b(this.f51773K);
            this.f51803h = false;
        } else if (this.f51781S != null) {
            TTVideoEngineLog.m55290i("TTVideoEngine", "mediaPlayer reset, surface holder:" + this.f51768F + " ,surface empty:" + this.f51767E);
            this.f51770H.reset();
            this.f51803h = false;
            this.f51781S = null;
        }
        this.f51770H.setIntOption(100, this.f51772J);
        this.f51770H.setIntOption(82, 1);
        this.f51770H.setIntOption(59, 1);
        this.f51770H.setIntOption(97, 1);
        this.f51770H.setIntOption(223, this.f51816q);
        this.f51770H.setIntOption(81, this.f51817r);
        this.f51770H.setIntOption(9, this.f51818s * 1000000);
        this.f51770H.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_PRE_DECODE_AUTO_PAUSE, !this.f51799f ? 1 : 0);
        this.f51770H.setIntOption(94, 1);
        float f = this.f51774L;
        if (f >= 0.0f) {
            this.f51770H.setVolume(f, f);
        }
        this.f51770H.setIntOption(86, this.f51808j0);
        this.f51770H.setIntOption(110, this.f51810k0);
        this.f51770H.setIntOption(211, this.f51806i0);
        if (this.f51819t) {
            EngineThreadPool.m55285a().execute(new RunnableC11330c(this, new HashMap(this.f51787Y)));
        }
        try {
            this.f51770H.setScreenOnWhilePlaying(this.f51822w);
            int i = this.f51823x;
            if (i != 0) {
                this.f51770H.setWakeMode(this.f51766D, i);
            }
            this.f51770H.setLooping(this.f51821v);
            FileDescriptor fileDescriptor = this.f51802g0;
            if (fileDescriptor != null) {
                this.f51770H.setDataSource(fileDescriptor, this.f51798e0, this.f51800f0);
            } else {
                if (map == null) {
                    map = new HashMap();
                }
                this.f51770H.setDataSource(this.f51766D, Uri.parse(str), map);
            }
            if (!TextUtils.isEmpty(this.f51824y)) {
                this.f51770H.setStringOption(205, this.f51824y);
            }
            if (this.f51780R) {
                this.f51770H.setIntOption(100, this.f51797e);
            }
            if (this.f51803h) {
                m55232o();
            } else {
                try {
                    if (this.f51768F != null) {
                        if (this.f51804h0 == null) {
                            SurfaceHolderCallbackC11337b surfaceHolderCallbackC11337b = new SurfaceHolderCallbackC11337b(this);
                            this.f51804h0 = surfaceHolderCallbackC11337b;
                            this.f51768F.addCallback(surfaceHolderCallbackC11337b);
                        }
                        surface = this.f51768F.getSurface();
                    } else {
                        surface = this.f51767E;
                        if (surface != null) {
                        }
                        this.f51770H.prepareAsync();
                        videoEngineSimpleCallback = this.f51764B;
                        if (videoEngineSimpleCallback != null) {
                            videoEngineSimpleCallback.onPrepare(this);
                        }
                    }
                    this.f51770H.prepareAsync();
                    videoEngineSimpleCallback = this.f51764B;
                    if (videoEngineSimpleCallback != null) {
                    }
                } catch (Exception e) {
                    if (this.f51770H.isOSPlayer()) {
                        str2 = Error.VideoOSPlayer;
                    }
                    m55213b(new Error(str2, Error.PlayerStateIllegal, e.toString()));
                    return;
                }
                m55236a(surface);
            }
            this.f51791b = 3;
        } catch (Throwable th) {
            if (this.f51770H.isOSPlayer()) {
                str2 = Error.VideoOSPlayer;
            }
            m55213b(new Error(str2, Error.PlayerStateIllegal, th.toString()));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m55209a(boolean z, int i) {
        C11377a c11377a;
        TTVideoEngineLog.m55290i("TTVideoEngine", "_stop, mState:" + this.f51791b + ", this:" + this);
        int i2 = this.f51791b;
        if (i2 == 0 || i2 == 3) {
            this.f51795d = true;
        }
        if (this.f51770H != null && z && !isSystemPlayer() && this.f51803h) {
            this.f51770H.stop();
        }
        C11377a c11377a2 = this.f51785W;
        if (c11377a2 != null) {
            c11377a2.m55298e();
        }
        if (this.f51809k != 0 && (c11377a = this.f51785W) != null) {
            this.f51769G.mo55253b(c11377a.m55295b());
        }
        this.f51769G.mo55254c(i);
        m55222e(0);
        this.f51789a = false;
        this.f51814o = false;
        this.f51815p = false;
        this.f51794c0 = 0L;
        this.f51779Q = 0;
    }

    public static void addTask(PreloaderURLItem preloaderURLItem) {
        DataLoaderHelper.getDataLoader().addTask(preloaderURLItem);
    }

    /* JADX INFO: renamed from: b */
    private void m55211b() {
        this.f51775M = false;
        this.f51777O = false;
        MediaPlayer mediaPlayer = this.f51770H;
        if (mediaPlayer != null && mediaPlayer.getPlayerType() == 0) {
            this.f51770H.release();
            this.f51770H = null;
        }
        m55230m();
        this.f51791b = 0;
        this.f51779Q = 0;
        this.f51778P = null;
        this.f51776N = null;
        this.f51824y = null;
        this.f51802g0 = null;
        this.f51792b0 = false;
        this.f51789a = false;
        this.f51814o = false;
        this.f51815p = false;
        this.f51785W.m55296c();
        this.f51786X = false;
        this.f51794c0 = 0L;
        this.f51796d0 = -1;
        this.f51788Z.clear();
        this.f51795d = false;
        this.f51801g = true;
        this.f51797e = 0;
    }

    /* JADX INFO: renamed from: b */
    private void m55212b(int i) {
        TTVideoEngineLog.m55290i("TTVideoEngine", "buffering end,this:" + this + ", code:" + i);
        C11377a c11377a = this.f51785W;
        if (c11377a != null && this.f51789a) {
            c11377a.m55297d();
        }
        this.f51784V = -1;
        VideoEngineSimpleCallback videoEngineSimpleCallback = this.f51764B;
        if (videoEngineSimpleCallback != null) {
            videoEngineSimpleCallback.onBufferEnd(i);
        }
        m55206a(1, i);
    }

    /* JADX INFO: renamed from: b */
    private void m55213b(Error error) {
        TTVideoEngineLog.m55290i("TTVideoEngine", "videoEngine failed:" + error.toString());
        if (this.f51795d) {
            this.f51791b = 0;
            return;
        }
        int iM55223f = m55223f();
        if (!this.f51780R) {
            int i = this.f51772J;
            if (i != 0) {
                this.f51797e = i;
                this.f51772J = 0;
            } else if (!isSystemPlayer() || (isSystemPlayer() && this.f51803h)) {
                int i2 = this.f51812m;
                if (i2 <= 0 || iM55223f - i2 <= -1000) {
                    this.f51797e = iM55223f;
                } else {
                    this.f51797e = 0;
                }
            }
        }
        MediaPlayer mediaPlayer = this.f51770H;
        if (mediaPlayer != null && mediaPlayer.isOSPlayer()) {
            this.f51770H.release();
            this.f51770H = null;
            this.f51799f = true;
            m55207a(error);
            return;
        }
        this.f51791b = 4;
        if (this.f51779Q >= this.f51820u) {
            TTVideoEngineLog.m55289e("TTVideoEngine", "videoEngine retry failed");
            m55207a(error);
            return;
        }
        if (error.notNeedRetry()) {
            TTVideoEngineLog.m55289e("TTVideoEngine", "not need retry");
            m55207a(error);
            return;
        }
        this.f51780R = true;
        if (this.f51779Q == this.f51820u - 1 || error.needFallbackOS()) {
            MediaPlayer mediaPlayer2 = this.f51770H;
            if (mediaPlayer2 != null) {
                mediaPlayer2.release();
                this.f51770H = null;
            }
            this.f51825z = 1;
        }
        this.f51769G.mo55250a(error, 0, 0);
        VideoEngineSimpleCallback videoEngineSimpleCallback = this.f51764B;
        if (videoEngineSimpleCallback != null) {
            videoEngineSimpleCallback.onRetry(this.f51825z);
        }
        this.f51779Q++;
        m55208a(this.f51775M ? this.f51776N : this.f51778P, this.f51763A);
    }

    /* JADX INFO: renamed from: b */
    private void m55214b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f51801g) {
            this.f51801g = false;
            this.f51769G.mo55252a(str, "");
        }
        this.f51769G.mo55251a(str);
    }

    /* JADX INFO: renamed from: c */
    private void m55216c() {
        TTVideoEngineLog.m55290i("TTVideoEngine", "_audioRenderStart, this:".concat(String.valueOf(this)));
        MediaPlayer mediaPlayer = this.f51770H;
        if (mediaPlayer == null) {
            return;
        }
        if (!this.f51815p) {
            this.f51815p = true;
        }
        if (!this.f51789a && mediaPlayer.getIntOption(62, -100) == 0 && !this.f51805i && this.f51782T && this.f51799f) {
            m55228k();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: c */
    private void m55217c(int i) {
        TTVideoEngineLog.m55290i("TTVideoEngine", "buffering start,this:" + this + ", code:" + i);
        C11377a c11377a = this.f51785W;
        if (c11377a != null) {
            c11377a.m55298e();
        }
        boolean z = this.f51792b0;
        VideoEngineSimpleCallback videoEngineSimpleCallback = this.f51764B;
        if (videoEngineSimpleCallback != null) {
            videoEngineSimpleCallback.onBufferStart(i, z ? 1 : 0, 0);
        }
        m55206a(2, i);
    }

    /* JADX INFO: renamed from: c */
    private void m55218c(boolean z) {
        TTVideoEngineLog.m55290i("TTVideoEngine", "seek complete");
        C11377a c11377a = this.f51785W;
        if (c11377a != null && z && this.f51789a) {
            c11377a.m55297d();
        }
        SeekCompletionListener seekCompletionListener = this.f51765C;
        if (seekCompletionListener != null) {
            seekCompletionListener.onCompletion(z);
            this.f51765C = null;
        }
    }

    public static void cancelAllPreloadTasks() {
        DataLoaderHelper.getDataLoader().cancelAllTasks();
    }

    public static void cancelPreloadTask(String str) {
        DataLoaderHelper.getDataLoader().cancelTask(str);
    }

    public static void clearAllCaches() {
        DataLoaderHelper.getDataLoader().clearAllCaches();
    }

    public static void closeDataLoader() {
        DataLoaderHelper.getDataLoader().close();
    }

    /* JADX INFO: renamed from: d */
    private void m55219d() {
        DataLoaderHelper.getDataLoader()._addEngine(this, this.f51790a0);
    }

    /* JADX INFO: renamed from: d */
    private void m55220d(int i) {
        TTVideoEngineLog.m55290i("TTVideoEngine", "render seek complete:".concat(String.valueOf(i)));
        this.f51769G.mo55246a();
        if (this.f51793c) {
            this.f51793c = false;
        }
        if (this.f51764B != null) {
            TTVideoEngineLog.m55290i("TTVideoEngine", "render seek complete call back ".concat(String.valueOf(i)));
            this.f51764B.onRenderSeekComplete(i);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m55221e() {
        DataLoaderHelper.getDataLoader()._removeEngine(this, this.f51790a0);
        Iterator<String> it = this.f51787Y.keySet().iterator();
        while (it.hasNext()) {
            DataLoaderHelper.getDataLoader()._removePlayTask(it.next());
        }
        m55231n();
    }

    /* JADX INFO: renamed from: e */
    private void m55222e(int i) {
        if (this.f51809k != i) {
            TTVideoEngineLog.m55290i("TTVideoEngine", "playback state changed prev:" + this.f51809k + ", new:" + i);
            this.f51809k = i;
            VideoEngineSimpleCallback videoEngineSimpleCallback = this.f51764B;
            if (videoEngineSimpleCallback != null) {
                videoEngineSimpleCallback.onPlaybackStateChanged(this, i);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private int m55223f() {
        MediaPlayer mediaPlayer = this.f51770H;
        if (mediaPlayer == null) {
            return 0;
        }
        return mediaPlayer.getCurrentPosition();
    }

    public static void forceRemoveCacheFile(String str) {
        DataLoaderHelper.getDataLoader().removeCacheFile(str, true);
    }

    /* JADX INFO: renamed from: g */
    private void m55224g() {
        if (this.f51771I != null) {
            return;
        }
        this.f51771I = new HandlerC11329b(getLooper());
    }

    public static long getCacheFileSize(String str) {
        return DataLoaderHelper.getDataLoader().getCacheSize(str);
    }

    public static long getCacheFileSizeByFilePath(String str, String str2) {
        return DataLoaderHelper.getDataLoader().getCacheSizeByFilePath(str, str2);
    }

    public static DataLoaderHelper.DataLoaderCacheInfo getCacheInfoByFilePath(String str, String str2) {
        return DataLoaderHelper.getDataLoader().getCacheInfoByFilePath(str, str2);
    }

    public static String getEngineVersion() {
        return "1.0.2";
    }

    public static Looper getLooper() {
        return Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper();
    }

    /* JADX INFO: renamed from: h */
    private void m55225h() {
        if (this.f51769G != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f51794c0 = jCurrentTimeMillis;
            this.f51769G.mo55248a(jCurrentTimeMillis, (String) null);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m55226i() {
        if (this.f51789a) {
            return;
        }
        this.f51769G.mo55246a();
        this.f51789a = true;
    }

    /* JADX INFO: renamed from: j */
    private void m55227j() {
        C11377a c11377a = this.f51785W;
        if (c11377a != null) {
            c11377a.m55294a();
        }
        if (this.f51775M || this.f51777O || this.f51802g0 != null) {
            m55225h();
            m55214b(this.f51775M ? this.f51776N : this.f51778P);
            m55208a(this.f51775M ? this.f51776N : this.f51778P, this.f51763A);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m55228k() {
        TTVideoEngineLog.m55290i("TTVideoEngine", "start to render,this:".concat(String.valueOf(this)));
        if (this.f51782T) {
            m55222e(1);
        }
        m55226i();
        if (!this.f51814o) {
            this.f51814o = true;
        }
        this.f51792b0 = true;
        m55206a(1, -1);
        C11377a c11377a = this.f51785W;
        if (c11377a != null) {
            c11377a.m55297d();
        }
        if (this.f51780R) {
            if (this.f51797e != 0 && isSystemPlayer()) {
                m55235a(this.f51797e);
            }
            this.f51780R = false;
        }
        if (this.f51772J != 0 && isSystemPlayer()) {
            m55235a(this.f51772J);
        }
        this.f51772J = 0;
        this.f51779Q = 0;
        if (this.f51764B != null) {
            TTVideoEngineLog.m55290i("TTVideoEngine", "notify render start");
            this.f51764B.onRenderStart(this);
        }
    }

    /* JADX INFO: renamed from: l */
    private void m55229l() {
        if (m55233p()) {
            if (this.f51775M || this.f51777O || this.f51802g0 != null) {
                m55225h();
                m55208a(this.f51775M ? this.f51776N : this.f51778P, this.f51763A);
                return;
            }
            return;
        }
        if (this.f51786X || (this.f51809k == 0 && this.f51794c0 == 0)) {
            m55225h();
            C11377a c11377a = this.f51785W;
            if (c11377a != null) {
                c11377a.m55294a();
            }
        }
        m55232o();
    }

    /* JADX INFO: renamed from: m */
    private void m55230m() {
        TTVideoEngineLog.m55290i("TTVideoEngine", "reset, this:".concat(String.valueOf(this)));
        this.f51782T = false;
        this.f51783U = false;
        this.f51803h = false;
        this.f51763A.clear();
        m55209a(true, 6);
        MediaPlayer mediaPlayer = this.f51770H;
        if (mediaPlayer != null) {
            mediaPlayer.setSurface(null);
            this.f51770H.reset();
        }
        this.f51789a = false;
        this.f51814o = false;
        this.f51815p = false;
        this.f51780R = false;
        this.f51769G.reset();
    }

    /* JADX INFO: renamed from: n */
    private void m55231n() {
        this.f51787Y.clear();
        this.f51790a0 = null;
    }

    /* JADX INFO: renamed from: o */
    private void m55232o() {
        TTVideoEngineLog.m55290i("TTVideoEngine", "_resumeVideo, shouldplay:" + this.f51782T + ", mediaplayer:" + this.f51770H + ", prepared:" + this.f51803h);
        MediaPlayer mediaPlayer = this.f51770H;
        if (mediaPlayer == null || !this.f51782T) {
            return;
        }
        mediaPlayer.setScreenOnWhilePlaying(this.f51822w);
        int i = this.f51823x;
        if (i != 0) {
            this.f51770H.setWakeMode(this.f51766D, i);
        }
        if (!this.f51803h) {
            this.f51805i = false;
            return;
        }
        this.f51770H.setIntOption(100, this.f51772J);
        this.f51770H.start();
        C11377a c11377a = this.f51785W;
        if (c11377a != null && this.f51789a) {
            c11377a.m55297d();
        }
        if (this.f51770H.getIntOption(62, -100) == 0 && !this.f51814o && (this.f51809k == 0 || this.f51786X)) {
            m55228k();
        } else {
            m55222e(1);
        }
    }

    /* JADX INFO: renamed from: p */
    private boolean m55233p() {
        int i = this.f51809k;
        if ((i == 0 || i == 3) && !this.f51803h) {
            return true;
        }
        return (this.f51770H == null || !isSystemPlayer() || this.f51803h) ? false : true;
    }

    public static void removeCacheFile(String str) {
        DataLoaderHelper.getDataLoader().removeCacheFile(str, false);
    }

    public static void setCacheInfoLists(String[] strArr, long[] jArr) {
        DataLoaderHelper.getDataLoader().setCacheInfoLists(strArr, jArr);
    }

    public static void setIntValue(int i, int i2) {
        DataLoaderHelper.getDataLoader().setIntValue(i, i2);
    }

    public static void setStringValue(int i, String str) {
        DataLoaderHelper.getDataLoader().setStringValue(i, str);
    }

    public static void setVideoEventUploader(VideoEventEngineUploader videoEventEngineUploader) {
        TTVideoEngineLog.m55290i("TTVideoEngine", "setVideoEventUploader uploader");
        EnumC11343e.instance.m55267a(videoEventEngineUploader);
        DataLoaderHelper.getDataLoader().setEngineUploader(videoEventEngineUploader);
    }

    public static void startDataLoader(Context context) {
        DataLoaderHelper.getDataLoader().setContext(context);
        DataLoaderHelper.getDataLoader().start();
        f51762l0 = true;
    }

    /* JADX INFO: renamed from: a */
    public void m55234a() {
        if (this.f51764B != null) {
            TTVideoEngineLog.m55290i("TTVideoEngine", "notify cache end. source id: " + this.f51790a0);
            this.f51764B.onUseMDLCacheEnd();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m55235a(int i) {
        C11377a c11377a;
        TTVideoEngineLog.m55290i("TTVideoEngine", "_seekTo:".concat(String.valueOf(i)));
        if (this.f51770H == null || !this.f51807j) {
            m55218c(false);
            return;
        }
        if (!this.f51793c && (c11377a = this.f51785W) != null) {
            c11377a.m55298e();
        }
        this.f51793c = true;
        this.f51770H.seekTo(i);
    }

    /* JADX INFO: renamed from: a */
    public void m55236a(Surface surface) {
        TTVideoEngineLog.m55290i("TTVideoEngine", "_doSetPlayerSurface surface:" + surface + ", pre-surface:" + this.f51767E + ", this:" + this);
        this.f51767E = surface;
        MediaPlayer mediaPlayer = this.f51770H;
        if (mediaPlayer != null) {
            mediaPlayer.setSurface(surface);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m55237a(String str) {
        if (str != null && !str.equals(this.f51778P)) {
            TTVideoEngineLog.m55290i("TTVideoEngine", String.format("set direct url:%s", str));
            m55211b();
        }
        this.f51807j = false;
        this.f51777O = true;
        this.f51778P = str;
    }

    /* JADX INFO: renamed from: a */
    public void m55238a(boolean z) {
        TTVideoEngineLog.m55290i("TTVideoEngine", "_play, mState:" + this.f51791b + ", byPlay:" + z + ", this:" + this);
        this.f51807j = true;
        this.f51805i = false;
        m55224g();
        if (z) {
            this.f51769G.mo55255d(10);
        }
        int i = this.f51791b;
        if (i != 0) {
            if (i == 3) {
                m55229l();
                return;
            } else if (i != 4) {
                return;
            }
        }
        m55227j();
    }

    /* JADX INFO: renamed from: b */
    public void m55239b(boolean z) {
        MediaPlayer mediaPlayer = this.f51770H;
        if (mediaPlayer != null) {
            mediaPlayer.setIsMute(z);
        }
    }

    public int getBufferingType() {
        return this.f51784V;
    }

    public int getCurrentPlaybackTime() {
        TTVideoEngineLog.m55290i("TTVideoEngine", "getCurrentPlaybackTime state:" + this.f51791b);
        int i = this.f51791b;
        if (i == 3) {
            return m55223f();
        }
        if (i == 4) {
            return this.f51797e;
        }
        return -1;
    }

    public int getCurrentPlaybackTimeAsync() {
        return isSystemPlayer() ? getCurrentPlaybackTime() : this.f51796d0;
    }

    public int getDuration() {
        return this.f51812m;
    }

    public int getLoadState() {
        return this.f51811l;
    }

    public int getLoadedProgress() {
        return this.f51813n;
    }

    public int getPlaybackState() {
        return this.f51809k;
    }

    public boolean isLooping() {
        return this.f51821v;
    }

    public boolean isMute() {
        MediaPlayer mediaPlayer = this.f51770H;
        return mediaPlayer != null ? mediaPlayer.isMute() : this.f51773K;
    }

    public boolean isSystemPlayer() {
        MediaPlayer mediaPlayer = this.f51770H;
        return mediaPlayer == null ? this.f51825z == 1 : mediaPlayer.isOSPlayer();
    }

    @Override // com.bykv.vk.component.ttvideo.player.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        if (this.f51775M) {
            i = 100;
        }
        this.f51813n = i;
        VideoEngineSimpleCallback videoEngineSimpleCallback = this.f51764B;
        if (videoEngineSimpleCallback != null) {
            videoEngineSimpleCallback.onBufferingUpdate(this, i);
        }
    }

    @Override // com.bykv.vk.component.ttvideo.player.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        TTVideoEngineLog.m55290i("TTVideoEngine", "receive onCompletion,this:".concat(String.valueOf(this)));
        if (!this.f51821v) {
            this.f51786X = true;
            m55222e(0);
            C11377a c11377a = this.f51785W;
            if (c11377a != null) {
                c11377a.m55298e();
                this.f51769G.mo55253b(this.f51785W.m55295b());
            }
            this.f51769G.mo55247a(3);
            this.f51789a = false;
            this.f51814o = false;
            this.f51815p = false;
            this.f51797e = 0;
            this.f51780R = false;
            this.f51807j = false;
        }
        VideoEngineSimpleCallback videoEngineSimpleCallback = this.f51764B;
        if (videoEngineSimpleCallback != null) {
            videoEngineSimpleCallback.onCompletion(this);
        }
        if (mediaPlayer != null && mediaPlayer.isOSPlayer()) {
            this.f51803h = false;
        }
        this.f51772J = 0;
    }

    @Override // com.bykv.vk.component.ttvideo.player.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        C11377a c11377a = this.f51785W;
        if (c11377a != null) {
            c11377a.m55298e();
        }
        m55222e(3);
        m55206a(3, -1);
        Error error = new Error((mediaPlayer == null || !mediaPlayer.isOSPlayer()) ? Error.VideoOwnPlayer : Error.VideoOSPlayer, i, i2, null);
        this.f51781S = error;
        m55213b(error);
        return true;
    }

    @Override // com.bykv.vk.component.ttvideo.player.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        if (i == -268435438) {
            TTVideoEngineLog.m55290i("TTVideoEngine", "player position update ".concat(String.valueOf(i2)));
            this.f51796d0 = i2;
        } else if (i == 3) {
            TTVideoEngineLog.m55290i("TTVideoEngine", "player callback render start");
            m55228k();
        } else if (i == 801) {
            m55218c(false);
        } else if (i == 251658248) {
            m55220d(i2);
        } else if (i == 251658252) {
            m55216c();
        } else if (i == 701) {
            m55217c(i2);
        } else if (i == 702) {
            m55212b(i2);
        }
        return false;
    }

    @Override // com.bykv.vk.component.ttvideo.player.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        TTVideoEngineLog.m55290i("TTVideoEngine", MessageID.onPrepared);
        if (this.f51783U) {
            return;
        }
        if (mediaPlayer == null) {
            TTVideoEngineLog.m55289e("TTVideoEngine", "onPrepared mediaPlayer is null!");
            return;
        }
        TTVideoEngineLog.m55290i("TTVideoEngine", "onPrepared videoCodecId " + mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID, -1));
        this.f51781S = null;
        int duration = mediaPlayer.getDuration();
        this.f51812m = duration;
        this.f51803h = true;
        this.f51769G.mo55256e(duration);
        VideoEngineSimpleCallback videoEngineSimpleCallback = this.f51764B;
        if (videoEngineSimpleCallback != null) {
            videoEngineSimpleCallback.onPrepared(this);
        }
        if ((this.f51805i || !this.f51782T) && this.f51799f) {
            return;
        }
        mediaPlayer.start();
    }

    @Override // com.bykv.vk.component.ttvideo.player.MediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(MediaPlayer mediaPlayer) {
        m55218c(true);
    }

    @Override // com.bykv.vk.component.ttvideo.player.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        TTVideoEngineLog.m55290i("TTVideoEngine", "video size changed = " + i + ", " + i2);
        VideoEngineSimpleCallback videoEngineSimpleCallback = this.f51764B;
        if (videoEngineSimpleCallback != null) {
            videoEngineSimpleCallback.onVideoSizeChanged(this, i, i2);
        }
    }

    public void pause() {
        TTVideoEngineLog.m55290i("TTVideoEngine", "pause, ".concat(String.valueOf(this)));
        this.f51782T = false;
        if (!this.f51803h) {
            this.f51805i = true;
            m55222e(2);
            return;
        }
        if (this.f51770H != null) {
            TTVideoEngineLog.m55290i("TTVideoEngine", "player will pause");
            this.f51770H.pause();
            m55222e(2);
        }
        C11377a c11377a = this.f51785W;
        if (c11377a != null) {
            c11377a.m55298e();
        }
    }

    public void play() {
        TTVideoEngineLog.m55290i("TTVideoEngine", "play, ".concat(String.valueOf(this)));
        if (this.f51791b == 5) {
            TTVideoEngineLog.m55289e("TTVideoEngine", "already released, return");
            return;
        }
        boolean z = true;
        this.f51782T = true;
        this.f51783U = false;
        this.f51795d = false;
        if (!this.f51799f && this.f51794c0 <= 0 && !this.f51803h) {
            z = false;
        }
        m55238a(z);
        this.f51786X = false;
    }

    public void prepare() {
        TTVideoEngineLog.m55290i("TTVideoEngine", "prepare, ".concat(String.valueOf(this)));
        this.f51799f = false;
        this.f51782T = false;
        this.f51783U = false;
        this.f51795d = false;
        m55238a(false);
        this.f51786X = false;
    }

    public void release() {
        TTVideoEngineLog.m55290i("TTVideoEngine", "release, ".concat(String.valueOf(this)));
        this.f51783U = true;
        this.f51782T = false;
        m55209a(false, 1);
        MediaPlayer mediaPlayer = this.f51770H;
        this.f51770H = null;
        if (mediaPlayer != null) {
            EngineThreadPool.m55285a().execute(new RunnableC11328a(this, mediaPlayer));
        }
        m55221e();
        this.f51791b = 5;
    }

    public void reset() {
        m55211b();
    }

    public void seekTo(int i, SeekCompletionListener seekCompletionListener) {
        TTVideoEngineLog.m55290i("TTVideoEngine", "seek to time:".concat(String.valueOf(i)));
        this.f51765C = seekCompletionListener;
        m55235a(i);
    }

    public void setDataSource(FileDescriptor fileDescriptor, long j, long j2) {
        this.f51798e0 = j;
        this.f51800f0 = j2;
        m55211b();
        this.f51802g0 = fileDescriptor;
    }

    public void setDirectURL(String str) {
        m55237a(str);
    }

    public void setDirectUrlUseDataLoader(String str, String str2) {
        setDirectUrlUseDataLoader(str, str2, this.f51824y);
    }

    public void setDirectUrlUseDataLoader(String str, String str2, String str3) {
        setDirectUrlUseDataLoader(str, str2, str3, (String) null);
    }

    public void setDirectUrlUseDataLoader(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setDirectUrlUseDataLoader(new String[]{str}, str2, str3, str4);
    }

    public void setDirectUrlUseDataLoader(String[] strArr, String str, String str2, String str3) {
        if (strArr == null || strArr.length == 0 || TextUtils.isEmpty(strArr[0])) {
            TTVideoEngineLog.m55289e("TTVideoEngine", "invalid urls list, it is empty");
            return;
        }
        this.f51824y = str2;
        if (TextUtils.isEmpty(str) || !this.f51819t) {
            m55237a(strArr[0]);
            return;
        }
        m55231n();
        TTVideoEngineLog.m55290i("TTVideoEngine", "setDirectUrlUseDataLoader key:" + str + ", videoId:" + str2 + ", filePath:" + str3);
        String strM55205a = m55205a(str, str2, 0L, strArr, str3);
        if (!this.f51788Z.contains(str)) {
            this.f51788Z.add(str);
        }
        if (TextUtils.isEmpty(strM55205a)) {
            setDirectURL(strArr[0]);
        } else {
            setDirectURL(strM55205a);
        }
    }

    public void setIntOption(int i, int i2) {
        MediaPlayer mediaPlayer;
        int i3;
        if (i == 11) {
            this.f51817r = i2;
            mediaPlayer = this.f51770H;
            if (mediaPlayer != null) {
                i3 = 81;
                mediaPlayer.setIntOption(i3, i2);
            }
        } else if (i == 12) {
            this.f51818s = i2;
            MediaPlayer mediaPlayer2 = this.f51770H;
            if (mediaPlayer2 != null) {
                mediaPlayer2.setIntOption(9, 1000000 * i2);
            }
        } else if (i == 118) {
            this.f51808j0 = i2;
            mediaPlayer = this.f51770H;
            if (mediaPlayer != null) {
                i3 = 86;
                mediaPlayer.setIntOption(i3, i2);
            }
        } else if (i == 160) {
            this.f51819t = i2 > 0;
        } else if (i == 202) {
            this.f51810k0 = i2;
            mediaPlayer = this.f51770H;
            if (mediaPlayer != null) {
                i3 = 110;
                mediaPlayer.setIntOption(i3, i2);
            }
        } else if (i == 322) {
            this.f51806i0 = i2;
            mediaPlayer = this.f51770H;
            if (mediaPlayer != null) {
                i3 = 211;
                mediaPlayer.setIntOption(i3, i2);
            }
        } else if (i == 472) {
            this.f51816q = i2;
            MediaPlayer mediaPlayer3 = this.f51770H;
            if (mediaPlayer3 != null) {
                mediaPlayer3.setIntOption(223, i2);
            }
            DataLoaderHelper.getDataLoader().setIntValue(512, i2);
        }
        TTVideoEngineLog.m55290i("TTVideoEngine", "set int option key:" + i + " value:" + i2);
    }

    public void setIsMute(boolean z) {
        TTVideoEngineLog.m55290i("TTVideoEngine", String.format("setIsMute:%s", Boolean.valueOf(z)));
        this.f51773K = z;
        m55239b(z);
    }

    public void setLocalURL(String str) {
        if (str != null && !str.equals(this.f51776N)) {
            TTVideoEngineLog.m55290i("TTVideoEngine", String.format("set local url:%s", str));
            m55211b();
        }
        this.f51807j = false;
        this.f51775M = true;
        this.f51776N = str;
    }

    public void setLooping(boolean z) {
        TTVideoEngineLog.m55290i("TTVideoEngine", "setLooping:".concat(String.valueOf(z)));
        this.f51821v = z;
        MediaPlayer mediaPlayer = this.f51770H;
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(z);
        }
    }

    public void setMaxRetryCount(int i) {
        this.f51820u = i;
    }

    public void setScreenOnWhilePlaying(boolean z) {
        TTVideoEngineLog.m55290i("TTVideoEngine", "setScreenOnWhilePlaying:".concat(String.valueOf(z)));
        this.f51822w = z;
        MediaPlayer mediaPlayer = this.f51770H;
        if (mediaPlayer != null) {
            mediaPlayer.setScreenOnWhilePlaying(z);
        }
    }

    public void setStartTime(int i) {
        TTVideoEngineLog.m55290i("TTVideoEngine", "setStartTime:".concat(String.valueOf(i)));
        this.f51772J = i;
    }

    public void setSurface(Surface surface) {
        TTVideoEngineLog.m55290i("TTVideoEngine", "setSurface surface:" + surface + ", pre-surface:" + this.f51767E + ", this:" + this);
        m55236a(surface);
    }

    public void setSurfaceHolder(SurfaceHolder surfaceHolder) {
        Surface surface;
        TTVideoEngineLog.m55290i("TTVideoEngine", "setSurfaceHolder = " + surfaceHolder + ", this:" + this);
        this.f51768F = surfaceHolder;
        if (surfaceHolder == null) {
            surface = null;
        } else {
            SurfaceHolderCallbackC11337b surfaceHolderCallbackC11337b = new SurfaceHolderCallbackC11337b(this);
            this.f51804h0 = surfaceHolderCallbackC11337b;
            this.f51768F.addCallback(surfaceHolderCallbackC11337b);
            surface = this.f51768F.getSurface();
        }
        m55236a(surface);
    }

    public void setTrackVolume(float f) {
        TTVideoEngineLog.m55290i("TTVideoEngine", "setTrackVolume ".concat(String.valueOf(f)));
        MediaPlayer mediaPlayer = this.f51770H;
        if (mediaPlayer == null) {
            return;
        }
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        this.f51774L = f;
        mediaPlayer.setVolume(f, f);
    }

    public void setVideoEngineSimpleCallback(VideoEngineSimpleCallback videoEngineSimpleCallback) {
        this.f51764B = videoEngineSimpleCallback;
    }

    public void setWakeMode(int i) {
        TTVideoEngineLog.m55290i("TTVideoEngine", "setWakeMode:".concat(String.valueOf(i)));
        this.f51823x = i;
        MediaPlayer mediaPlayer = this.f51770H;
        if (mediaPlayer != null) {
            mediaPlayer.setWakeMode(this.f51766D, i);
        }
    }

    public void start() {
        TTVideoEngineLog.m55290i("TTVideoEngine", "start, ".concat(String.valueOf(this)));
        this.f51782T = true;
        this.f51783U = false;
        this.f51795d = false;
        m55238a(true);
        this.f51786X = false;
    }

    public void stop() {
        TTVideoEngineLog.m55290i("TTVideoEngine", "stop, ".concat(String.valueOf(this)));
        this.f51782T = false;
        this.f51792b0 = false;
        this.f51783U = true;
        m55209a(true, 0);
        m55221e();
    }

    @Override // com.bykv.p828vk.component.ttvideo.log.InterfaceC11339a
    public Map versionInfo() {
        HashMap map = new HashMap();
        String value = TTPlayerConfiger.getValue(14, "");
        TTVideoEngineLog.m55290i("TTVideoEngine", "SDK version:1.0.2, player version:".concat(String.valueOf(value)));
        map.put(C13009t.f54763x, value);
        map.put(PluginConstants.KEY_SDK_VERSION, "1.0.2");
        map.put(C3770a.f5518t, "5.6");
        return map;
    }
}
