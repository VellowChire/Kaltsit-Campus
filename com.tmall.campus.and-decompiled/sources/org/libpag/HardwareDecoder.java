package org.libpag;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Log;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.libpag.HandlerC25693d;
import p007cj.mobile.utils.videocache.sourcestorage.DatabaseSourceInfoStorage;

/* JADX INFO: loaded from: classes8.dex */
class HardwareDecoder {

    /* JADX INFO: renamed from: f */
    private static final AtomicInteger f78545f = new AtomicInteger();

    /* JADX INFO: renamed from: b */
    private MediaCodec f78547b;

    /* JADX INFO: renamed from: a */
    private VideoSurface f78546a = null;

    /* JADX INFO: renamed from: c */
    private boolean f78548c = true;

    /* JADX INFO: renamed from: d */
    private MediaCodec.BufferInfo f78549d = new MediaCodec.BufferInfo();

    /* JADX INFO: renamed from: e */
    private int f78550e = -1;

    /* JADX INFO: renamed from: org.libpag.HardwareDecoder$a */
    public class C25683a implements HandlerC25693d.b {

        /* JADX INFO: renamed from: a */
        private MediaCodec f78551a;

        /* JADX INFO: renamed from: b */
        private long f78552b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ MediaFormat f78553c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ VideoSurface f78554d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ MediaCodec[] f78555e;

        public C25683a(MediaFormat mediaFormat, VideoSurface videoSurface, MediaCodec[] mediaCodecArr) {
            this.f78553c = mediaFormat;
            this.f78554d = videoSurface;
            this.f78555e = mediaCodecArr;
        }

        @Override // org.libpag.HandlerC25693d.b
        /* JADX INFO: renamed from: a */
        public void mo86710a(boolean z) {
            if (z && this.f78551a != null) {
                long jUptimeMillis = SystemClock.uptimeMillis() - this.f78552b;
                try {
                    this.f78551a.stop();
                } catch (Exception unused) {
                }
                try {
                    this.f78551a.release();
                } catch (Exception unused2) {
                }
                this.f78551a = null;
                this.f78554d.m86744a();
                new RuntimeException("init decoder timeout. cost: " + jUptimeMillis + "ms").printStackTrace();
            }
            if (!z) {
                this.f78555e[0] = this.f78551a;
            }
            HardwareDecoder.f78545f.getAndDecrement();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f78552b = SystemClock.uptimeMillis();
            try {
                MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(this.f78553c.getString(DatabaseSourceInfoStorage.COLUMN_MIME));
                this.f78551a = mediaCodecCreateDecoderByType;
                mediaCodecCreateDecoderByType.configure(this.f78553c, this.f78554d.getInputSurface(), (MediaCrypto) null, 0);
                this.f78551a.start();
            } catch (Exception unused) {
                Log.e("HardwareDecoder", "create and config hardware decoder have exception");
                MediaCodec mediaCodec = this.f78551a;
                if (mediaCodec != null) {
                    mediaCodec.release();
                    this.f78551a = null;
                    this.f78554d.m86744a();
                }
            }
        }
    }

    private static HardwareDecoder Create(MediaFormat mediaFormat) {
        VideoSurface videoSurfaceM86743a;
        AtomicInteger atomicInteger = f78545f;
        if (atomicInteger.get() >= 10 || (videoSurfaceM86743a = VideoSurface.m86743a(mediaFormat.getInteger("width"), mediaFormat.getInteger("height"))) == null) {
            return null;
        }
        atomicInteger.getAndIncrement();
        HandlerThread handlerThread = new HandlerThread("libpag_GPUDecoder_init_decoder");
        try {
            handlerThread.start();
            MediaCodec[] mediaCodecArr = {null};
            boolean zM86761a = new HandlerC25693d(handlerThread.getLooper()).m86761a(new C25683a(mediaFormat, videoSurfaceM86743a, mediaCodecArr), 2000L);
            handlerThread.quitSafely();
            if (!zM86761a) {
                return null;
            }
            HardwareDecoder hardwareDecoder = new HardwareDecoder();
            hardwareDecoder.f78546a = videoSurfaceM86743a;
            hardwareDecoder.f78547b = mediaCodecArr[0];
            return hardwareDecoder;
        } catch (Error | Exception e) {
            e.printStackTrace();
            f78545f.getAndDecrement();
            return null;
        }
    }

    private int dequeueInputBuffer() {
        try {
            return this.f78547b.dequeueInputBuffer(1000L);
        } catch (Error | Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    private int dequeueOutputBuffer() {
        try {
            return this.f78547b.dequeueOutputBuffer(this.f78549d, 1000L);
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    private VideoSurface getVideoSurface() {
        return this.f78546a;
    }

    private int onDecodeFrame() {
        releaseOutputBuffer();
        try {
            int iDequeueOutputBuffer = dequeueOutputBuffer();
            if ((this.f78549d.flags & 4) == 0) {
                if (iDequeueOutputBuffer >= 0) {
                    this.f78550e = iDequeueOutputBuffer;
                }
                return this.f78550e != -1 ? 0 : -1;
            }
            if (iDequeueOutputBuffer < 0) {
                return -3;
            }
            this.f78550e = iDequeueOutputBuffer;
            return -3;
        } catch (Exception e) {
            e.printStackTrace();
            return -2;
        }
    }

    private int onEndOfStream() {
        int iDequeueInputBuffer = dequeueInputBuffer();
        if (iDequeueInputBuffer >= 0) {
            return queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
        }
        return -1;
    }

    private void onFlush() {
        if (this.f78548c) {
            return;
        }
        try {
            this.f78547b.flush();
            this.f78549d = new MediaCodec.BufferInfo();
            this.f78550e = -1;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void onRelease() {
        if (this.f78547b == null) {
            return;
        }
        releaseOutputBuffer();
        try {
            this.f78547b.stop();
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            this.f78547b.release();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.f78547b = null;
        this.f78546a.m86744a();
    }

    private boolean onRenderFrame() {
        int i = this.f78550e;
        if (i == -1) {
            return false;
        }
        int iReleaseOutputBuffer = releaseOutputBuffer(i, true);
        this.f78550e = -1;
        return iReleaseOutputBuffer == 0;
    }

    private int onSendBytes(ByteBuffer byteBuffer, long j) {
        int iDequeueInputBuffer = dequeueInputBuffer();
        if (iDequeueInputBuffer < 0) {
            return -1;
        }
        ByteBuffer inputBuffer = getInputBuffer(iDequeueInputBuffer);
        if (inputBuffer == null) {
            return -2;
        }
        inputBuffer.clear();
        byteBuffer.position(0);
        inputBuffer.put(byteBuffer);
        return queueInputBuffer(iDequeueInputBuffer, 0, byteBuffer.limit(), j, 0);
    }

    private long presentationTime() {
        return this.f78549d.presentationTimeUs;
    }

    private int queueInputBuffer(int i, int i2, int i3, long j, int i4) {
        try {
            this.f78547b.queueInputBuffer(i, i2, i3, j, i4);
            this.f78548c = false;
            return 0;
        } catch (Error | Exception e) {
            e.printStackTrace();
            return -2;
        }
    }

    private void releaseOutputBuffer() {
        int i = this.f78550e;
        if (i != -1) {
            releaseOutputBuffer(i, false);
            this.f78550e = -1;
        }
    }

    private ByteBuffer getInputBuffer(int i) {
        try {
            return this.f78547b.getInputBuffer(i);
        } catch (Error | Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private int releaseOutputBuffer(int i, boolean z) {
        try {
            this.f78547b.releaseOutputBuffer(i, z);
            return 0;
        } catch (Error | Exception e) {
            e.printStackTrace();
            return -2;
        }
    }
}
