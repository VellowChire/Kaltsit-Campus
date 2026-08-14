package com.byazt.opg;

import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import com.byazt.p374fr.C7870a;
import com.byazt.p374fr.C7871vf;
import com.byazt.p427hz.C8194t;
import com.byazt.p427hz.InterfaceC8191a;
import com.byazt.p433if.LottieAnimationView;
import com.byazt.p505ln.C8826qa;
import com.byazt.p605qh.C9579a;
import com.byazt.p611qp.InterfaceC9639ju;
import com.byazt.p611qp.InterfaceC9641mj;
import com.byazt.p611qp.InterfaceC9642t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p716vd.InterfaceC10317a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.opg.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_PROBESIZE, 63})
public class C9341a implements InterfaceC9641mj {

    /* JADX INFO: renamed from: a */
    public final int f41359a;

    /* JADX INFO: renamed from: dt */
    public boolean f41360dt;

    /* JADX INFO: renamed from: g */
    public final InterfaceC9641mj f41362g;

    /* JADX INFO: renamed from: l */
    public LottieAnimationView f41364l;

    /* JADX INFO: renamed from: t */
    public final int f41366t;

    /* JADX INFO: renamed from: w */
    public long f41368w;

    /* JADX INFO: renamed from: z */
    public final InterfaceC10317a f41370z;

    /* JADX INFO: renamed from: vf */
    public final String f41367vf = "UpieVideoPlayer";

    /* JADX INFO: renamed from: i */
    public int f41363i = 0;

    /* JADX INFO: renamed from: mj */
    public volatile boolean f41365mj = false;

    /* JADX INFO: renamed from: y */
    public volatile boolean f41369y = false;

    /* JADX INFO: renamed from: fo */
    public final Map<InterfaceC9641mj.vf, InterfaceC9641mj.vf> f41361fo = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vf */
    public static /* synthetic */ int m44106vf(C9341a c9341a) {
        int i = c9341a.f41363i;
        c9341a.f41363i = i + 1;
        return i;
    }

    public C9341a(InterfaceC9641mj interfaceC9641mj, C7871vf c7871vf, InterfaceC8191a interfaceC8191a, InterfaceC10317a interfaceC10317a) {
        this.f41362g = interfaceC9641mj;
        this.f41359a = c7871vf.m34719dt();
        this.f41366t = c7871vf.m34720i();
        this.f41370z = interfaceC10317a;
        if (interfaceC10317a instanceof UpieVideoView) {
            LottieAnimationView lottieAnimationView = ((UpieVideoView) interfaceC10317a).getLottieAnimationView();
            this.f41364l = lottieAnimationView;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVideoStats(interfaceC8191a);
            }
        }
        m44114vf(c7871vf.m34723vf());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m44114vf(final String str) {
        if (TextUtils.isEmpty(str)) {
            m44113vf(new C8194t(60008, 10000, "lottieJsonUrl为空"));
        } else {
            C9579a.m45925t(new Runnable() { // from class: com.byazt.opg.a.1
                @Override // java.lang.Runnable
                public void run() {
                    String strM34705vf = C7870a.m34700vf().m34705vf(str);
                    if (!TextUtils.isEmpty(strM34705vf)) {
                        C8826qa.m41136vf("UpieVideoPlayer", "--==-- lottie use cache ok");
                        C9341a.this.m44115vf(strM34705vf, str);
                    } else {
                        C7870a.m34700vf().m34708vf(str, new C7870a.vf<String>() { // from class: com.byazt.opg.a.1.1
                            @Override // com.byazt.p374fr.C7870a.vf
                            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                            public void mo34710vf(String str2) {
                                C8826qa.m41136vf("UpieVideoPlayer", "--==-- lottie load jsonStr ok");
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                C9341a.this.m44115vf(str2, str);
                            }

                            @Override // com.byazt.p374fr.C7870a.vf
                            /* JADX INFO: renamed from: vf */
                            public void mo34709vf(int i, String str2) {
                                C8826qa.m41136vf("UpieVideoPlayer", "--==-- lottie jsonStr load fail: " + i + ", " + str2);
                                if (i == 10006) {
                                    C9341a.this.m44113vf(new C8194t(60008, i, str2));
                                    return;
                                }
                                C9341a.m44106vf(C9341a.this);
                                if (C9341a.this.f41363i <= 3) {
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    C9341a.this.m44114vf(str);
                                } else {
                                    C9341a.this.m44113vf(new C8194t(60008, i, str2));
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m44113vf(final InterfaceC9642t interfaceC9642t) {
        C9579a.m45924a(new Runnable() { // from class: com.byazt.opg.a.2
            @Override // java.lang.Runnable
            public void run() {
                if (C9341a.this.f41360dt) {
                    return;
                }
                C9341a.this.f41360dt = true;
                C8826qa.m41136vf("UpieVideoPlayer", "--==--play err, code: " + interfaceC9642t.getCode() + ", extra: " + interfaceC9642t.getExtraCode() + ", msg: " + interfaceC9642t.getMsg());
                Iterator it = C9341a.this.f41361fo.entrySet().iterator();
                while (it.hasNext()) {
                    ((InterfaceC9641mj.vf) ((Map.Entry) it.next()).getKey()).onError(C9341a.this, interfaceC9642t);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m44115vf(final String str, final String str2) {
        C9579a.m45926vf(new Runnable() { // from class: com.byazt.opg.a.3
            @Override // java.lang.Runnable
            public void run() {
                C9341a.this.f41365mj = true;
                if (C9341a.this.f41364l != null) {
                    C9341a.this.f41364l.m37937vf(str, str2);
                }
                C9341a.this.m44107vf();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m44107vf() {
        C9579a.m45924a(new Runnable() { // from class: com.byazt.opg.a.4
            @Override // java.lang.Runnable
            public void run() {
                if (C9341a.this.f41369y && C9341a.this.f41365mj) {
                    C9341a.this.f41362g.play();
                    if (C9341a.this.f41364l != null) {
                        C9341a.this.f41364l.m37932vf();
                        if (C9341a.this.f41368w > 0) {
                            C9341a c9341a = C9341a.this;
                            c9341a.m44108vf(c9341a.f41368w);
                        }
                    }
                }
            }
        });
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setDataSource(InterfaceC9639ju interfaceC9639ju) {
        C8826qa.m41136vf("UpieVideoPlayer", "--==--setDataSource: ".concat(String.valueOf(interfaceC9639ju)));
        this.f41362g.setDataSource(interfaceC9639ju);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setQuietPlay(boolean z) {
        C8826qa.m41136vf("UpieVideoPlayer", "--==--isMute: ".concat(String.valueOf(z)));
        this.f41362g.setQuietPlay(z);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setSeekMode(int i) {
        C8826qa.m41136vf("UpieVideoPlayer", "--==--setSeekMode: ".concat(String.valueOf(i)));
        this.f41362g.setSeekMode(i);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void start(boolean z, long j, boolean z2) {
        C8826qa.m41136vf("UpieVideoPlayer", "--==--start: " + z + ", " + j + ", " + z2);
        this.f41362g.start(z, j, z2);
        this.f41368w = j;
        InterfaceC10317a interfaceC10317a = this.f41370z;
        if (interfaceC10317a instanceof UpieVideoView) {
            ((UpieVideoView) interfaceC10317a).m44095vf();
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void restart() {
        C8826qa.m41136vf("UpieVideoPlayer", "--==--restart");
        this.f41362g.restart();
        LottieAnimationView lottieAnimationView = this.f41364l;
        if (lottieAnimationView != null) {
            lottieAnimationView.m37940w();
            this.f41364l.setProgress(0.0f);
            this.f41364l.m37932vf();
        }
        InterfaceC10317a interfaceC10317a = this.f41370z;
        if (interfaceC10317a instanceof UpieVideoView) {
            ((UpieVideoView) interfaceC10317a).m44095vf();
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void play() {
        C8826qa.m41136vf("UpieVideoPlayer", "--==--play");
        this.f41362g.play();
        LottieAnimationView lottieAnimationView = this.f41364l;
        if (lottieAnimationView != null) {
            lottieAnimationView.m37923a();
        }
        InterfaceC10317a interfaceC10317a = this.f41370z;
        if (interfaceC10317a instanceof UpieVideoView) {
            ((UpieVideoView) interfaceC10317a).m44095vf();
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void pause() {
        C8826qa.m41136vf("UpieVideoPlayer", "--==--pause");
        this.f41362g.pause();
        LottieAnimationView lottieAnimationView = this.f41364l;
        if (lottieAnimationView != null) {
            lottieAnimationView.m37929mj();
        }
        InterfaceC10317a interfaceC10317a = this.f41370z;
        if (interfaceC10317a instanceof UpieVideoView) {
            ((UpieVideoView) interfaceC10317a).m44094a();
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void stop() {
        C8826qa.m41136vf("UpieVideoPlayer", "--==--stop");
        this.f41362g.stop();
        LottieAnimationView lottieAnimationView = this.f41364l;
        if (lottieAnimationView != null) {
            lottieAnimationView.m37929mj();
        }
        InterfaceC10317a interfaceC10317a = this.f41370z;
        if (interfaceC10317a instanceof UpieVideoView) {
            ((UpieVideoView) interfaceC10317a).m44094a();
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void reset() {
        C8826qa.m41136vf("UpieVideoPlayer", "--==--reset");
        this.f41362g.reset();
        LottieAnimationView lottieAnimationView = this.f41364l;
        if (lottieAnimationView != null) {
            lottieAnimationView.m37929mj();
            this.f41364l.setProgress(0.0f);
        }
        InterfaceC10317a interfaceC10317a = this.f41370z;
        if (interfaceC10317a instanceof UpieVideoView) {
            ((UpieVideoView) interfaceC10317a).m44094a();
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void release() {
        C8826qa.m41136vf("UpieVideoPlayer", "--==--release");
        this.f41362g.release();
        LottieAnimationView lottieAnimationView = this.f41364l;
        if (lottieAnimationView != null) {
            lottieAnimationView.m37940w();
        }
        InterfaceC10317a interfaceC10317a = this.f41370z;
        if (interfaceC10317a instanceof UpieVideoView) {
            ((UpieVideoView) interfaceC10317a).m44094a();
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void seekTo(long j) {
        C8826qa.m41136vf("UpieVideoPlayer", "--==--seekTo: ".concat(String.valueOf(j)));
        this.f41362g.seekTo(j);
        m44108vf(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m44108vf(long j) {
        LottieAnimationView lottieAnimationView = this.f41364l;
        if (lottieAnimationView != null) {
            long duration = lottieAnimationView.getDuration();
            if (duration <= 0) {
                duration = getVideoDuration();
            }
            if (duration > 0) {
                this.f41364l.setProgress((j % duration) / duration);
            }
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isFirstFrameSuccess() {
        return this.f41362g.isFirstFrameSuccess();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setSurfaceValid(boolean z) {
        this.f41362g.setSurfaceValid(z);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setDisplay(SurfaceHolder surfaceHolder) {
        this.f41362g.setDisplay(surfaceHolder);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public SurfaceHolder getSurfaceHolder() {
        return this.f41362g.getSurfaceHolder();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setSurface(SurfaceTexture surfaceTexture) {
        this.f41362g.setSurface(surfaceTexture);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public SurfaceTexture getSurfaceTexture() {
        return this.f41362g.getSurfaceTexture();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isCompleted() {
        boolean z = !this.f41360dt && this.f41362g.isCompleted();
        C8826qa.m41136vf("UpieVideoPlayer", "--==--isCompleted: " + z + ",      errorInvoked: " + this.f41360dt);
        return z;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isPrepared() {
        boolean z = !this.f41360dt && this.f41362g.isPrepared();
        C8826qa.m41136vf("UpieVideoPlayer", "--==--isPrepared: " + z + ",     errorInvoked: " + this.f41360dt);
        return z;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isStarted() {
        boolean z = !this.f41360dt && this.f41362g.isStarted();
        C8826qa.m41136vf("UpieVideoPlayer", "--==--isStarted: " + z + ",      errorInvoked: " + this.f41360dt);
        return z;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public int getVideoWidth() {
        return this.f41359a;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public int getVideoHeight() {
        return this.f41366t;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isPlaying() {
        boolean z = !this.f41360dt && this.f41362g.isPlaying();
        C8826qa.m41136vf("UpieVideoPlayer", "--==--isPlaying: " + z + ",      errorInvoked: " + this.f41360dt);
        return z;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isPaused() {
        boolean z = !this.f41360dt && this.f41362g.isPaused();
        C8826qa.m41136vf("UpieVideoPlayer", "--==--isPaused: " + z + ",      errorInvoked: " + this.f41360dt);
        return z;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isReleased() {
        boolean z = !this.f41360dt && this.f41362g.isReleased();
        C8826qa.m41136vf("UpieVideoPlayer", "--==--isReleased: " + z + ",      errorInvoked: " + this.f41360dt);
        return z;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public long getTotalBufferTime() {
        return this.f41362g.getTotalBufferTime();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public int getBufferCount() {
        return this.f41362g.getBufferCount();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public long getVideoDuration() {
        return this.f41362g.getVideoDuration();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public long getCurrentPosition() {
        return this.f41362g.getCurrentPosition();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setLoop(boolean z) {
        this.f41362g.setLoop(z);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isLooping() {
        return this.f41362g.isLooping();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void addIVideoPlayerCallback(final InterfaceC9641mj.vf vfVar) {
        if (vfVar == null) {
            return;
        }
        InterfaceC9641mj.vf vfVar2 = new InterfaceC9641mj.vf() { // from class: com.byazt.opg.a.5
            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onCompletion(InterfaceC9641mj interfaceC9641mj) {
                vfVar.onCompletion(C9341a.this);
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onRenderStart(InterfaceC9641mj interfaceC9641mj, final long j) {
                C9579a.m45926vf(new Runnable() { // from class: com.byazt.opg.a.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                        vfVar.onRenderStart(C9341a.this, j);
                    }
                });
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onPrepared(InterfaceC9641mj interfaceC9641mj) {
                C9579a.m45926vf(new Runnable() { // from class: com.byazt.opg.a.5.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C9341a.this.f41369y = true;
                        if (!C9341a.this.f41365mj) {
                            C9341a.this.f41362g.pause();
                        }
                        AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                        vfVar.onPrepared(C9341a.this);
                        C9341a.this.m44107vf();
                    }
                });
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onError(InterfaceC9641mj interfaceC9641mj, InterfaceC9642t interfaceC9642t) {
                C9341a.this.m44113vf(interfaceC9642t);
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onSeekCompletion(InterfaceC9641mj interfaceC9641mj, boolean z) {
                vfVar.onSeekCompletion(C9341a.this, z);
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onRelease(InterfaceC9641mj interfaceC9641mj) {
                vfVar.onRelease(C9341a.this);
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
            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onVideoSizeChanged(InterfaceC9641mj interfaceC9641mj, int i, int i2) {
                InterfaceC9641mj.vf vfVar3 = vfVar;
                C9341a c9341a = C9341a.this;
                vfVar3.onVideoSizeChanged(c9341a, c9341a.f41359a, C9341a.this.f41366t);
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onBufferStart(InterfaceC9641mj interfaceC9641mj, int i, int i2, int i3) {
                vfVar.onBufferStart(C9341a.this, i, i2, i3);
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onBufferEnd(InterfaceC9641mj interfaceC9641mj, int i) {
                vfVar.onBufferEnd(C9341a.this, i);
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onBufferingUpdate(InterfaceC9641mj interfaceC9641mj, int i) {
                vfVar.onBufferingUpdate(C9341a.this, i);
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onPlayPositionUpdate(InterfaceC9641mj interfaceC9641mj, long j, long j2) {
                vfVar.onPlayPositionUpdate(C9341a.this, j, j2);
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onMonitorLog(InterfaceC9641mj interfaceC9641mj, JSONObject jSONObject, String str) {
                vfVar.onMonitorLog(C9341a.this, jSONObject, str);
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onPause(InterfaceC9641mj interfaceC9641mj) {
                vfVar.onPause(C9341a.this);
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onResume(InterfaceC9641mj interfaceC9641mj) {
                vfVar.onResume(C9341a.this);
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onStart(InterfaceC9641mj interfaceC9641mj) {
                vfVar.onStart(C9341a.this);
            }
        };
        this.f41361fo.put(vfVar, vfVar2);
        this.f41362g.addIVideoPlayerCallback(vfVar2);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void removeIVideoPlayerCallback(InterfaceC9641mj.vf vfVar) {
        InterfaceC9641mj.vf vfVarRemove = this.f41361fo.remove(vfVar);
        if (vfVarRemove != null) {
            this.f41362g.removeIVideoPlayerCallback(vfVarRemove);
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setUpdateProgressInterval(int i) {
        this.f41362g.setUpdateProgressInterval(i);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public int getUpdateProgressInterval() {
        return this.f41362g.getUpdateProgressInterval();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setPlaySpeedRatio(float f) {
        this.f41362g.setPlaySpeedRatio(f);
        LottieAnimationView lottieAnimationView = this.f41364l;
        if (lottieAnimationView != null) {
            lottieAnimationView.setSpeed(f);
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public String getCodec() {
        return "";
    }
}
