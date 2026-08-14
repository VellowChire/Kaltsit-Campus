package com.meishu.sdk.meishu_ad.view.player;

import android.media.MediaPlayer;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.bquery.C15943b;
import com.meishu.sdk.core.safe.C16028d;
import com.meishu.sdk.core.safe.C16030f;
import com.meishu.sdk.core.safe.C16032h;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.meishu_ad.view.player.C16288c;
import com.meishu.sdk.meishu_ad.view.player.media.datasouce.InterfaceC16293c;
import com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16295b;
import com.p1574uc.webview.export.media.MessageID;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.a */
/* JADX INFO: compiled from: CacheMediaPlayerHelper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16286a extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f61014a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f61015b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f61016c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C16288c.a f61017d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f61018e;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.a$a */
    /* JADX INFO: compiled from: CacheMediaPlayerHelper.java */
    public class a extends C16032h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean[] f61019a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C16290e[] f61020b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaPlayer f61021c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int[] f61022d;

        /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CacheMediaPlayerHelper.java */
        public class C26191a extends RunnableC16036l {
            public C26191a() {
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                StringBuilder sbM71655a = C15897a.m71655a("cache video success:");
                sbM71655a.append(System.currentTimeMillis() - C16286a.this.f61016c);
                LogUtil.m71801d("CacheMediaPlayerHelper", sbM71655a.toString());
                a aVar = a.this;
                C16286a c16286a = C16286a.this;
                ((C15943b) c16286a.f61017d).m71664a(c16286a.f61018e, aVar.f61021c);
            }
        }

        public a(boolean[] zArr, C16290e[] c16290eArr, MediaPlayer mediaPlayer, int[] iArr) {
            this.f61019a = zArr;
            this.f61020b = c16290eArr;
            this.f61021c = mediaPlayer;
            this.f61022d = iArr;
        }

        @Override // com.meishu.sdk.core.safe.C16032h
        /* JADX INFO: renamed from: a */
        public void mo71783a(MediaPlayer mediaPlayer) {
            LogUtil.m71801d("CacheMediaPlayerHelper", MessageID.onPrepared);
            this.f61019a[0] = true;
            try {
                C16286a c16286a = C16286a.this;
                int i = c16286a.f61014a;
                if (i > 0 && i > c16286a.f61015b && this.f61020b[0] != null) {
                    int duration = this.f61021c.getDuration();
                    long size = this.f61020b[0].getSize();
                    if (duration > 0 && size > 0) {
                        long j = (long) ((((double) C16286a.this.f61014a) / ((double) duration)) * size);
                        InterfaceC16295b interfaceC16295b = this.f61020b[0].f61041a.f61051j;
                        if (interfaceC16295b != null) {
                            interfaceC16295b.mo72200a(j);
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            boolean[] zArr = this.f61019a;
            if (zArr[1] || !C16288c.m72190a(zArr[0], mediaPlayer, this.f61022d[0], C16286a.this.f61015b)) {
                return;
            }
            this.f61019a[1] = true;
            SdkHandler.runOnMainThread(new C26191a());
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.a$b */
    /* JADX INFO: compiled from: CacheMediaPlayerHelper.java */
    public class b extends C16028d {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int[] f61025a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean[] f61026b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaPlayer f61027c;

        /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.a$b$a */
        /* JADX INFO: compiled from: CacheMediaPlayerHelper.java */
        public class a extends RunnableC16036l {
            public a() {
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                StringBuilder sbM71655a = C15897a.m71655a("cache video success :");
                sbM71655a.append(System.currentTimeMillis() - C16286a.this.f61016c);
                LogUtil.m71801d("CacheMediaPlayerHelper", sbM71655a.toString());
                b bVar = b.this;
                C16286a c16286a = C16286a.this;
                ((C15943b) c16286a.f61017d).m71664a(c16286a.f61018e, bVar.f61027c);
            }
        }

        public b(int[] iArr, boolean[] zArr, MediaPlayer mediaPlayer) {
            this.f61025a = iArr;
            this.f61026b = zArr;
            this.f61027c = mediaPlayer;
        }

        @Override // com.meishu.sdk.core.safe.C16028d
        /* JADX INFO: renamed from: a */
        public void mo71780a(MediaPlayer mediaPlayer, int i) {
            this.f61025a[0] = i;
            boolean[] zArr = this.f61026b;
            if (zArr[1] || !C16288c.m72190a(zArr[0], mediaPlayer, i, C16286a.this.f61015b)) {
                return;
            }
            this.f61026b[1] = true;
            SdkHandler.runOnMainThread(new a());
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.a$c */
    /* JADX INFO: compiled from: CacheMediaPlayerHelper.java */
    public class c extends C16030f {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean[] f61030a;

        /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.a$c$a */
        /* JADX INFO: compiled from: CacheMediaPlayerHelper.java */
        public class a extends RunnableC16036l {
            public a() {
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                ((C15943b) C16286a.this.f61017d).m71663a();
            }
        }

        public c(boolean[] zArr) {
            this.f61030a = zArr;
        }

        @Override // com.meishu.sdk.core.safe.C16030f
        /* JADX INFO: renamed from: a */
        public boolean mo71782a(MediaPlayer mediaPlayer, int i, int i2) {
            LogUtil.m71801d("CacheMediaPlayerHelper", "onError: what:" + i + "  extra:" + i2);
            boolean[] zArr = this.f61030a;
            if (zArr[1]) {
                return false;
            }
            zArr[1] = true;
            SdkHandler.runOnMainThread(new a());
            return false;
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.a$d */
    /* JADX INFO: compiled from: CacheMediaPlayerHelper.java */
    public class d implements InterfaceC16293c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int[] f61033a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean[] f61034b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaPlayer f61035c;

        /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.a$d$a */
        /* JADX INFO: compiled from: CacheMediaPlayerHelper.java */
        public class a extends RunnableC16036l {
            public a() {
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                StringBuilder sbM71655a = C15897a.m71655a("cache video success  :");
                sbM71655a.append(System.currentTimeMillis() - C16286a.this.f61016c);
                LogUtil.m71801d("CacheMediaPlayerHelper", sbM71655a.toString());
                d dVar = d.this;
                C16286a c16286a = C16286a.this;
                ((C15943b) c16286a.f61017d).m71664a(c16286a.f61018e, dVar.f61035c);
            }
        }

        public d(int[] iArr, boolean[] zArr, MediaPlayer mediaPlayer) {
            this.f61033a = iArr;
            this.f61034b = zArr;
            this.f61035c = mediaPlayer;
        }

        /* JADX INFO: renamed from: a */
        public void m72188a(int i) {
            this.f61033a[0] = i;
            boolean[] zArr = this.f61034b;
            if (zArr[1] || !C16288c.m72190a(zArr[0], this.f61035c, i, C16286a.this.f61015b)) {
                return;
            }
            this.f61034b[1] = true;
            SdkHandler.runOnMainThread(new a());
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.a$e */
    /* JADX INFO: compiled from: CacheMediaPlayerHelper.java */
    public class e extends RunnableC16036l {
        public e() {
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            ((C15943b) C16286a.this.f61017d).m71663a();
        }
    }

    public C16286a(int i, int i2, long j, C16288c.a aVar, String str) {
        this.f61014a = i;
        this.f61015b = i2;
        this.f61016c = j;
        this.f61017d = aVar;
        this.f61018e = str;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        try {
            boolean[] zArr = new boolean[2];
            int[] iArr = new int[1];
            MediaPlayer mediaPlayer = new MediaPlayer();
            mediaPlayer.setAudioStreamType(3);
            mediaPlayer.setOnPreparedListener(new a(zArr, c16290eArr, mediaPlayer, iArr));
            mediaPlayer.setOnBufferingUpdateListener(new b(iArr, zArr, mediaPlayer));
            mediaPlayer.setOnErrorListener(new c(zArr));
            C16290e c16290e = new C16290e(this.f61018e, new d(iArr, zArr, mediaPlayer));
            C16290e[] c16290eArr = {c16290e};
            mediaPlayer.setDataSource(c16290e);
            mediaPlayer.prepareAsync();
        } catch (Throwable th) {
            th.printStackTrace();
            SdkHandler.runOnMainThread(new e());
        }
    }
}
