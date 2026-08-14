package com.tmall.campus.video;

import android.annotation.SuppressLint;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import com.tmall.campus.utils.FileUtils;
import java.io.File;
import java.nio.ByteBuffer;
import p007cj.mobile.utils.videocache.sourcestorage.DatabaseSourceInfoStorage;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"NewApi"})
public class VideoController {
    public static volatile VideoController Instance;
    public static File cachedFile;
    public String path;
    public boolean videoConvertFirstWrite = true;

    public interface CompressProgressListener {
        void onProgress(float f);
    }

    public static native int convertVideoFrame(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i, int i2, int i3, int i4, int i5);

    public static VideoController getInstance() {
        VideoController videoController = Instance;
        if (videoController == null) {
            synchronized (VideoController.class) {
                try {
                    videoController = Instance;
                    if (videoController == null) {
                        videoController = new VideoController();
                        Instance = videoController;
                    }
                } finally {
                }
            }
        }
        return videoController;
    }

    public final void didWriteData(boolean z, boolean z2) {
        if (this.videoConvertFirstWrite) {
            this.videoConvertFirstWrite = false;
        }
    }

    @SuppressLint({"WrongConstant"})
    public final long readAndWriteTrack(MediaExtractor mediaExtractor, MP4Builder mP4Builder, MediaCodec.BufferInfo bufferInfo, long j, long j2, File file, boolean z) throws Exception {
        long j3;
        boolean z2;
        int iSelectTrack = selectTrack(mediaExtractor, z);
        if (iSelectTrack < 0) {
            return -1L;
        }
        mediaExtractor.selectTrack(iSelectTrack);
        MediaFormat trackFormat = mediaExtractor.getTrackFormat(iSelectTrack);
        int iAddTrack = mP4Builder.addTrack(trackFormat, z);
        int integer = trackFormat.getInteger("max-input-size");
        long j4 = 0;
        if (j > 0) {
            mediaExtractor.seekTo(j, 0);
        } else {
            mediaExtractor.seekTo(0L, 0);
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(integer);
        long j5 = -1;
        boolean z3 = false;
        while (!z3) {
            int sampleTrackIndex = mediaExtractor.getSampleTrackIndex();
            if (sampleTrackIndex == iSelectTrack) {
                int sampleData = mediaExtractor.readSampleData(byteBufferAllocateDirect, 0);
                bufferInfo.size = sampleData;
                if (sampleData < 0) {
                    bufferInfo.size = 0;
                    j3 = j4;
                } else {
                    long sampleTime = mediaExtractor.getSampleTime();
                    bufferInfo.presentationTimeUs = sampleTime;
                    if (j > 0 && j5 == -1) {
                        j5 = sampleTime;
                    }
                    j3 = 0;
                    if (j2 < 0 || sampleTime < j2) {
                        bufferInfo.offset = 0;
                        bufferInfo.flags = mediaExtractor.getSampleFlags();
                        mP4Builder.writeSampleData(iAddTrack, byteBufferAllocateDirect, bufferInfo, z);
                        mediaExtractor.advance();
                    }
                }
            } else {
                j3 = j4;
                z2 = sampleTrackIndex == -1;
            }
            if (z2) {
                z3 = true;
            }
            j4 = j3;
        }
        mediaExtractor.unselectTrack(iSelectTrack);
        return j5;
    }

    public final int selectTrack(MediaExtractor mediaExtractor, boolean z) {
        int trackCount = mediaExtractor.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            String string = mediaExtractor.getTrackFormat(i).getString(DatabaseSourceInfoStorage.COLUMN_MIME);
            if (z) {
                if (string.startsWith("audio/")) {
                    return i;
                }
            } else if (string.startsWith("video/")) {
                return i;
            }
        }
        return -5;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:337|49|50|360|51|(8:372|52|347|53|357|54|55|(3:394|56|57))|(3:(5:390|60|(2:62|(2:64|(1:66)(1:72)))(3:74|(1:76)|(2:80|81))|73|(3:78|80|81))(1:82)|83|(11:(7:86|88|89|(1:91)(1:(1:94)(2:95|(8:386|97|98|(3:100|341|101)(1:108)|109|110|(2:179|403)(6:346|181|(1:183)(2:185|(2:188|(5:343|190|191|222|404)(1:(8:193|(1:195)(1:196)|197|(10:349|199|200|201|202|363|203|204|(3:206|362|207)(1:210)|211)(1:218)|219|(1:221)|222|404)(3:401|223|224)))(3:191|222|404))|184|222|404)|180)(2:115|(3:382|117|(9:119|120|(5:368|122|123|(4:125|378|126|(3:128|388|129)(1:136))(2:141|(7:143|(3:147|(1:410)(2:153|(4:407|155|156|157)(1:411))|164)|406|165|166|(1:169)|170))|130)(1:172)|173|(1:175)(1:176)|177|110|(0)(0)|180)(3:400|229|230))(3:399|231|232))))|92|(0)(0)|180)|71|384|253|254|367|255|(1:257)|(1:261)|(1:263)|(1:265)))|398|238|367|255|(0)|(0)|(0)|(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(20:352|27|366|28|380|29|374|30|31|(1:(1:34)(11:35|376|36|37|(1:39)(1:40)|(3:274|392|275)(1:281)|282|(3:284|358|285)|289|321|322))(1:46)|396|47|(24:337|49|50|360|51|372|52|347|53|357|54|55|394|56|57|(3:(5:390|60|(2:62|(2:64|(1:66)(1:72)))(3:74|(1:76)|(2:80|81))|73|(3:78|80|81))(1:82)|83|(11:(7:86|88|89|(1:91)(1:(1:94)(2:95|(8:386|97|98|(3:100|341|101)(1:108)|109|110|(2:179|403)(6:346|181|(1:183)(2:185|(2:188|(5:343|190|191|222|404)(1:(8:193|(1:195)(1:196)|197|(10:349|199|200|201|202|363|203|204|(3:206|362|207)(1:210)|211)(1:218)|219|(1:221)|222|404)(3:401|223|224)))(3:191|222|404))|184|222|404)|180)(2:115|(3:382|117|(9:119|120|(5:368|122|123|(4:125|378|126|(3:128|388|129)(1:136))(2:141|(7:143|(3:147|(1:410)(2:153|(4:407|155|156|157)(1:411))|164)|406|165|166|(1:169)|170))|130)(1:172)|173|(1:175)(1:176)|177|110|(0)(0)|180)(3:400|229|230))(3:399|231|232))))|92|(0)(0)|180)|71|384|253|254|367|255|(1:257)|(1:261)|(1:263)|(1:265)))|398|238|367|255|(0)|(0)|(0)|(0))(1:271)|272|(0)(0)|282|(0)|289|321|322) */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x0580, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x060c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x060d, code lost:
    
        r1 = "time = ";
        r2 = r0;
        r5 = r31;
        r8 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0617, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x0618, code lost:
    
        r14 = r42;
        r1 = "time = ";
        r11 = r10;
        r5 = r31;
        r8 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0260, code lost:
    
        r41 = r24;
        r24 = r0;
        r0 = r41;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x057c A[Catch: all -> 0x02a9, Exception -> 0x0580, TryCatch #5 {all -> 0x02a9, blocks: (B:255:0x0577, B:257:0x057c, B:261:0x058b, B:263:0x0590, B:265:0x0598, B:101:0x02a4), top: B:341:0x02a4 }] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x058b A[Catch: all -> 0x02a9, Exception -> 0x0580, TryCatch #5 {all -> 0x02a9, blocks: (B:255:0x0577, B:257:0x057c, B:261:0x058b, B:263:0x0590, B:265:0x0598, B:101:0x02a4), top: B:341:0x02a4 }] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0590 A[Catch: all -> 0x02a9, Exception -> 0x0580, TryCatch #5 {all -> 0x02a9, blocks: (B:255:0x0577, B:257:0x057c, B:261:0x058b, B:263:0x0590, B:265:0x0598, B:101:0x02a4), top: B:341:0x02a4 }] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0598 A[Catch: all -> 0x02a9, Exception -> 0x0580, TRY_LEAVE, TryCatch #5 {all -> 0x02a9, blocks: (B:255:0x0577, B:257:0x057c, B:261:0x058b, B:263:0x0590, B:265:0x0598, B:101:0x02a4), top: B:341:0x02a4 }] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x06b9  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x03d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean convertVideo(String str, String str2, int i, CompressProgressListener compressProgressListener) throws Throwable {
        int i2;
        int i3;
        int i4;
        int i5;
        long j;
        int i6;
        int i7;
        int i8;
        File file;
        String str3;
        Throwable th;
        MP4Builder mP4Builder;
        File file2;
        File file3;
        VideoController videoController;
        boolean z;
        MediaExtractor mediaExtractor;
        boolean z2;
        MediaCodec.BufferInfo bufferInfo;
        MP4Builder mP4BuilderCreateMovie;
        long j2;
        MP4Builder mP4Builder2;
        boolean z3;
        MediaExtractor mediaExtractor2;
        boolean z4;
        String str4;
        boolean z5;
        MP4Builder mP4Builder3;
        MediaExtractor mediaExtractor3;
        boolean z6;
        MediaExtractor mediaExtractor4;
        int i9;
        InputSurface inputSurface;
        MediaCodec mediaCodecCreateEncoderByType;
        MediaCodec mediaCodecCreateDecoderByType;
        OutputSurface outputSurface;
        Throwable th2;
        InputSurface inputSurface2;
        int i10;
        boolean z7;
        MediaFormat trackFormat;
        boolean z8;
        boolean z9;
        int i11;
        boolean z10;
        boolean z11;
        int iDequeueInputBuffer;
        int i12;
        InputSurface inputSurface3;
        boolean z12;
        int i13;
        ByteBuffer byteBufferAllocate;
        ByteBuffer byteBufferAllocate2;
        VideoController videoController2;
        boolean z13;
        MediaCodec mediaCodec;
        long j3;
        boolean z14;
        String str5 = "video/avc";
        this.path = str;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(this.path);
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
        String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
        long j4 = Long.parseLong(mediaMetadataRetriever.extractMetadata(9)) * 1000;
        int i14 = Integer.parseInt(strExtractMetadata3);
        int i15 = Integer.parseInt(strExtractMetadata);
        int i16 = Integer.parseInt(strExtractMetadata2);
        if (i == 2) {
            i2 = i15 / 2;
            i3 = i16 / 2;
            i4 = i2 * i3;
        } else {
            if (i != 3) {
                i2 = (i15 * 2) / 3;
                i3 = (i16 * 2) / 3;
                i5 = i2 * i3 * 30;
                int i17 = i5;
                File file4 = new File(str2);
                FileUtils.create(file4);
                if (i14 != 90) {
                    if (i14 == 180) {
                        i7 = i2;
                        j = j4;
                        i8 = 0;
                        i6 = i3;
                    } else if (i14 == 270) {
                        i6 = i2;
                        j = j4;
                        i8 = 0;
                        i7 = i3;
                    } else {
                        j = j4;
                        i6 = i3;
                        i7 = i2;
                        i8 = i14;
                    }
                }
                file = new File(this.path);
                if (file.canRead()) {
                    didWriteData(true, true);
                    return false;
                }
                this.videoConvertFirstWrite = true;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (i7 != 0 && i6 != 0) {
                    try {
                        try {
                            bufferInfo = new MediaCodec.BufferInfo();
                        } catch (Exception e) {
                            e = e;
                            file2 = file;
                            file3 = file4;
                            videoController = this;
                            str3 = "time = ";
                            z = true;
                        }
                        try {
                            Mp4Movie mp4Movie = new Mp4Movie();
                            mp4Movie.setCacheFile(file4);
                            mp4Movie.setRotation(i8);
                            mp4Movie.setSize(i7, i6);
                            mP4BuilderCreateMovie = new MP4Builder().createMovie(mp4Movie);
                        } catch (Exception e2) {
                            e = e2;
                            file2 = file;
                            file3 = file4;
                            videoController = this;
                            str3 = "time = ";
                            z = true;
                            mP4Builder = null;
                            mediaExtractor = null;
                            try {
                                Log.e("tmessages", e.getMessage());
                                if (mediaExtractor != null) {
                                    mediaExtractor.release();
                                }
                                if (mP4Builder != null) {
                                    try {
                                        mP4Builder.finishMovie(false);
                                    } catch (Exception e3) {
                                        Log.e("tmessages", e3.getMessage());
                                    }
                                }
                                Log.e("tmessages", str3 + (System.currentTimeMillis() - jCurrentTimeMillis));
                                z2 = z;
                                videoController.didWriteData(z, z2);
                                cachedFile = file3;
                                Log.e("ViratPath", videoController.path);
                                Log.e("ViratPath", file3.getPath());
                                Log.e("ViratPath", file2.getPath());
                                return z;
                            } catch (Throwable th3) {
                                th = th3;
                                if (mediaExtractor != null) {
                                }
                                if (mP4Builder != null) {
                                }
                                Log.e("tmessages", str3 + (System.currentTimeMillis() - jCurrentTimeMillis));
                                throw th;
                            }
                        }
                    } catch (Throwable th4) {
                        str3 = "time = ";
                        th = th4;
                        mP4Builder = null;
                    }
                    try {
                        mediaExtractor = new MediaExtractor();
                        try {
                            mediaExtractor.setDataSource(file.toString());
                            j2 = -1;
                        } catch (Exception e4) {
                            e = e4;
                            file2 = file;
                            file3 = file4;
                            videoController = this;
                            str3 = "time = ";
                            z = true;
                            mP4Builder = mP4BuilderCreateMovie;
                        } catch (Throwable th5) {
                            str3 = "time = ";
                            th = th5;
                            mP4Builder = mP4BuilderCreateMovie;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        file2 = file;
                        file3 = file4;
                        videoController = this;
                        str3 = "time = ";
                        z = true;
                        mP4Builder = mP4BuilderCreateMovie;
                        mediaExtractor = null;
                        Log.e("tmessages", e.getMessage());
                        if (mediaExtractor != null) {
                        }
                        if (mP4Builder != null) {
                        }
                        Log.e("tmessages", str3 + (System.currentTimeMillis() - jCurrentTimeMillis));
                        z2 = z;
                        videoController.didWriteData(z, z2);
                        cachedFile = file3;
                        Log.e("ViratPath", videoController.path);
                        Log.e("ViratPath", file3.getPath());
                        Log.e("ViratPath", file2.getPath());
                        return z;
                    } catch (Throwable th6) {
                        str3 = "time = ";
                        th = th6;
                        mP4Builder = mP4BuilderCreateMovie;
                        mediaExtractor = null;
                        if (mediaExtractor != null) {
                        }
                        if (mP4Builder != null) {
                        }
                        Log.e("tmessages", str3 + (System.currentTimeMillis() - jCurrentTimeMillis));
                        throw th;
                    }
                    if (i7 != i15) {
                        mP4Builder2 = mP4BuilderCreateMovie;
                        file2 = file;
                        file3 = file4;
                        z3 = true;
                        mediaExtractor2 = mediaExtractor;
                        z4 = false;
                    } else {
                        if (i6 == i16) {
                            file2 = file;
                            mP4Builder2 = mP4BuilderCreateMovie;
                            file3 = file4;
                            try {
                                long andWriteTrack = readAndWriteTrack(mediaExtractor, mP4BuilderCreateMovie, bufferInfo, -1L, -1L, file4, false);
                                if (andWriteTrack != -1) {
                                    j2 = andWriteTrack;
                                    str4 = "time = ";
                                    mediaExtractor2 = mediaExtractor;
                                    mP4Builder = mP4Builder2;
                                    z5 = false;
                                } else {
                                    j2 = -1;
                                    mediaExtractor2 = mediaExtractor;
                                    mP4Builder = mP4Builder2;
                                    z5 = false;
                                    str4 = "time = ";
                                }
                                if (z5) {
                                    mP4Builder3 = mP4Builder;
                                    videoController = this;
                                    mediaExtractor3 = mediaExtractor2;
                                    z6 = z5;
                                    z = true;
                                    try {
                                        readAndWriteTrack(mediaExtractor2, mP4Builder, bufferInfo, j2, -1L, file3, true);
                                    } catch (Exception e6) {
                                        e = e6;
                                        mP4Builder = mP4Builder3;
                                        mediaExtractor = mediaExtractor3;
                                        str3 = str4;
                                        Log.e("tmessages", e.getMessage());
                                        if (mediaExtractor != null) {
                                        }
                                        if (mP4Builder != null) {
                                        }
                                        Log.e("tmessages", str3 + (System.currentTimeMillis() - jCurrentTimeMillis));
                                        z2 = z;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        mP4Builder = mP4Builder3;
                                        mediaExtractor = mediaExtractor3;
                                        str3 = str4;
                                        if (mediaExtractor != null) {
                                        }
                                        if (mP4Builder != null) {
                                        }
                                        Log.e("tmessages", str3 + (System.currentTimeMillis() - jCurrentTimeMillis));
                                        throw th;
                                    }
                                } else {
                                    videoController = this;
                                    mP4Builder3 = mP4Builder;
                                    mediaExtractor3 = mediaExtractor2;
                                    z6 = z5;
                                    z = true;
                                }
                                mediaExtractor3.release();
                                if (mP4Builder3 != null) {
                                    try {
                                        mP4Builder3.finishMovie(false);
                                    } catch (Exception e7) {
                                        Log.e("tmessages", e7.getMessage());
                                    }
                                }
                                Log.e("tmessages", str4 + (System.currentTimeMillis() - jCurrentTimeMillis));
                                z2 = z6;
                            } catch (Exception e8) {
                                e = e8;
                                str3 = "time = ";
                                mediaExtractor = mediaExtractor;
                                mP4Builder = mP4Builder2;
                                videoController = this;
                                z = true;
                                Log.e("tmessages", e.getMessage());
                                if (mediaExtractor != null) {
                                }
                                if (mP4Builder != null) {
                                }
                                Log.e("tmessages", str3 + (System.currentTimeMillis() - jCurrentTimeMillis));
                                z2 = z;
                                videoController.didWriteData(z, z2);
                                cachedFile = file3;
                                Log.e("ViratPath", videoController.path);
                                Log.e("ViratPath", file3.getPath());
                                Log.e("ViratPath", file2.getPath());
                                return z;
                            } catch (Throwable th8) {
                                th = th8;
                                str3 = "time = ";
                                mediaExtractor = mediaExtractor;
                                mP4Builder = mP4Builder2;
                                if (mediaExtractor != null) {
                                }
                                if (mP4Builder != null) {
                                }
                                Log.e("tmessages", str3 + (System.currentTimeMillis() - jCurrentTimeMillis));
                                throw th;
                            }
                            videoController.didWriteData(z, z2);
                            cachedFile = file3;
                            Log.e("ViratPath", videoController.path);
                            Log.e("ViratPath", file3.getPath());
                            Log.e("ViratPath", file2.getPath());
                            return z;
                        }
                        mP4Builder2 = mP4BuilderCreateMovie;
                        file2 = file;
                        mediaExtractor2 = mediaExtractor;
                        file3 = file4;
                        z4 = false;
                        z3 = true;
                    }
                    int iSelectTrack = selectTrack(mediaExtractor2, z4);
                    if (iSelectTrack < 0) {
                        str4 = "time = ";
                        mP4Builder = mP4Builder2;
                        z7 = false;
                    } else {
                        try {
                            try {
                                Build.MANUFACTURER.toLowerCase();
                                Log.e("tmessages", "colorFormat = 2130708361");
                                mediaExtractor2.selectTrack(iSelectTrack);
                                mediaExtractor2.seekTo(0L, 0);
                                trackFormat = mediaExtractor2.getTrackFormat(iSelectTrack);
                                MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", i7, i6);
                                mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
                                mediaFormatCreateVideoFormat.setInteger(com.bykv.p828vk.component.ttvideo.player.MediaFormat.KEY_BIT_RATE, i17);
                                mediaFormatCreateVideoFormat.setInteger("frame-rate", 25);
                                mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 10);
                                mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("video/avc");
                                try {
                                    mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                                    inputSurface2 = new InputSurface(mediaCodecCreateEncoderByType.createInputSurface());
                                } catch (Exception e9) {
                                    e = e9;
                                    mediaExtractor4 = mediaExtractor2;
                                    str4 = "time = ";
                                    MP4Builder mP4Builder4 = mP4Builder2;
                                    i9 = iSelectTrack;
                                    mP4Builder = mP4Builder4;
                                    inputSurface = null;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                mediaExtractor4 = mediaExtractor2;
                                str4 = "time = ";
                            }
                        } catch (Exception e10) {
                            e = e10;
                            mediaExtractor4 = mediaExtractor2;
                            str4 = "time = ";
                            MP4Builder mP4Builder5 = mP4Builder2;
                            i9 = iSelectTrack;
                            mP4Builder = mP4Builder5;
                            inputSurface = null;
                            mediaCodecCreateEncoderByType = null;
                        }
                        try {
                            inputSurface2.makeCurrent();
                            mediaCodecCreateEncoderByType.start();
                            mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(trackFormat.getString(DatabaseSourceInfoStorage.COLUMN_MIME));
                            try {
                                outputSurface = new OutputSurface();
                                try {
                                    str4 = "time = ";
                                    try {
                                        mediaCodecCreateDecoderByType.configure(trackFormat, outputSurface.getSurface(), (MediaCrypto) null, 0);
                                        mediaCodecCreateDecoderByType.start();
                                        z9 = false;
                                        i11 = -5;
                                    } catch (Exception e11) {
                                        e = e11;
                                        inputSurface = inputSurface2;
                                        mediaExtractor4 = mediaExtractor2;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        mediaExtractor4 = mediaExtractor2;
                                        mP4Builder = mP4Builder2;
                                        th = th;
                                        str3 = str4;
                                        mediaExtractor = mediaExtractor4;
                                        if (mediaExtractor != null) {
                                        }
                                        if (mP4Builder != null) {
                                        }
                                        Log.e("tmessages", str3 + (System.currentTimeMillis() - jCurrentTimeMillis));
                                        throw th;
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    inputSurface = inputSurface2;
                                    mediaExtractor4 = mediaExtractor2;
                                    str4 = "time = ";
                                }
                            } catch (Exception e13) {
                                e = e13;
                                inputSurface = inputSurface2;
                                mediaExtractor4 = mediaExtractor2;
                                str4 = "time = ";
                                MP4Builder mP4Builder6 = mP4Builder2;
                                i9 = iSelectTrack;
                                mP4Builder = mP4Builder6;
                                outputSurface = null;
                            }
                        } catch (Exception e14) {
                            e = e14;
                            inputSurface = inputSurface2;
                            mediaExtractor4 = mediaExtractor2;
                            str4 = "time = ";
                            MP4Builder mP4Builder7 = mP4Builder2;
                            i9 = iSelectTrack;
                            mP4Builder = mP4Builder7;
                            mediaCodecCreateDecoderByType = null;
                            outputSurface = null;
                            try {
                                Log.e("tmessages", e.getMessage());
                                inputSurface2 = inputSurface;
                                mediaExtractor2 = mediaExtractor4;
                                i10 = i9;
                                z7 = true;
                                mediaExtractor2.unselectTrack(i10);
                                if (outputSurface != null) {
                                }
                                if (inputSurface2 != null) {
                                }
                                if (mediaCodecCreateDecoderByType != null) {
                                }
                                if (mediaCodecCreateEncoderByType != null) {
                                }
                                z5 = z7;
                                if (z5) {
                                }
                                mediaExtractor3.release();
                                if (mP4Builder3 != null) {
                                }
                                Log.e("tmessages", str4 + (System.currentTimeMillis() - jCurrentTimeMillis));
                                z2 = z6;
                            } catch (Exception e15) {
                                e = e15;
                                mediaExtractor2 = mediaExtractor4;
                                videoController = this;
                                mediaExtractor = mediaExtractor2;
                                str3 = str4;
                                z = true;
                                Log.e("tmessages", e.getMessage());
                                if (mediaExtractor != null) {
                                }
                                if (mP4Builder != null) {
                                }
                                Log.e("tmessages", str3 + (System.currentTimeMillis() - jCurrentTimeMillis));
                                z2 = z;
                                videoController.didWriteData(z, z2);
                                cachedFile = file3;
                                Log.e("ViratPath", videoController.path);
                                Log.e("ViratPath", file3.getPath());
                                Log.e("ViratPath", file2.getPath());
                                return z;
                            } catch (Throwable th11) {
                                th2 = th11;
                                mediaExtractor2 = mediaExtractor4;
                                th = th2;
                                mediaExtractor = mediaExtractor2;
                                str3 = str4;
                                if (mediaExtractor != null) {
                                }
                                if (mP4Builder != null) {
                                }
                                Log.e("tmessages", str3 + (System.currentTimeMillis() - jCurrentTimeMillis));
                                throw th;
                            }
                            videoController.didWriteData(z, z2);
                            cachedFile = file3;
                            Log.e("ViratPath", videoController.path);
                            Log.e("ViratPath", file3.getPath());
                            Log.e("ViratPath", file2.getPath());
                            return z;
                        }
                        for (z8 = false; !z8; z8 = z14) {
                            if (z9) {
                                z10 = z8;
                            } else {
                                try {
                                    int sampleTrackIndex = mediaExtractor2.getSampleTrackIndex();
                                    if (sampleTrackIndex == iSelectTrack) {
                                        z10 = z8;
                                        int iDequeueInputBuffer2 = mediaCodecCreateDecoderByType.dequeueInputBuffer(2500L);
                                        if (iDequeueInputBuffer2 >= 0) {
                                            int sampleData = mediaExtractor2.readSampleData(mediaCodecCreateDecoderByType.getInputBuffer(iDequeueInputBuffer2), 0);
                                            if (sampleData < 0) {
                                                mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer2, 0, 0, 0L, 4);
                                                z9 = true;
                                            } else {
                                                mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer2, 0, sampleData, mediaExtractor2.getSampleTime(), 0);
                                                mediaExtractor2.advance();
                                            }
                                        }
                                    } else {
                                        z10 = z8;
                                        z11 = sampleTrackIndex == -1;
                                        if (z11 && (iDequeueInputBuffer = mediaCodecCreateDecoderByType.dequeueInputBuffer(2500L)) >= 0) {
                                            mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                                            z9 = true;
                                        }
                                    }
                                    if (z11) {
                                        mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                                        z9 = true;
                                    }
                                } catch (Exception e16) {
                                    e = e16;
                                    inputSurface = inputSurface2;
                                    mediaExtractor4 = mediaExtractor2;
                                    MP4Builder mP4Builder8 = mP4Builder2;
                                    i9 = iSelectTrack;
                                    mP4Builder = mP4Builder8;
                                } catch (Throwable th12) {
                                    th = th12;
                                    mediaExtractor = mediaExtractor2;
                                    str3 = str4;
                                    mP4Builder = mP4Builder2;
                                    if (mediaExtractor != null) {
                                    }
                                    if (mP4Builder != null) {
                                    }
                                    Log.e("tmessages", str3 + (System.currentTimeMillis() - jCurrentTimeMillis));
                                    throw th;
                                }
                            }
                            int iAddTrack = i11;
                            boolean z15 = z10;
                            boolean z16 = true;
                            boolean z17 = true;
                            while (true) {
                                if (z16 || z17) {
                                    boolean z18 = z16;
                                    boolean z19 = z17;
                                    boolean z20 = z9;
                                    int iDequeueOutputBuffer = mediaCodecCreateEncoderByType.dequeueOutputBuffer(bufferInfo, 2500L);
                                    if (iDequeueOutputBuffer == -1) {
                                        i12 = iAddTrack;
                                        inputSurface3 = inputSurface2;
                                        z12 = z15;
                                        z17 = false;
                                        mediaExtractor4 = mediaExtractor2;
                                        i13 = -1;
                                    } else if (iDequeueOutputBuffer == -3) {
                                        i12 = iAddTrack;
                                        inputSurface3 = inputSurface2;
                                        z12 = z15;
                                        z17 = z19;
                                        mediaExtractor4 = mediaExtractor2;
                                        i13 = -1;
                                    } else if (iDequeueOutputBuffer == -2) {
                                        try {
                                            MediaFormat outputFormat = mediaCodecCreateEncoderByType.getOutputFormat();
                                            if (iAddTrack == -5) {
                                                MP4Builder mP4Builder9 = mP4Builder2;
                                                i9 = iSelectTrack;
                                                mP4Builder = mP4Builder9;
                                                try {
                                                    try {
                                                        iAddTrack = mP4Builder.addTrack(outputFormat, false);
                                                    } catch (Throwable th13) {
                                                        th2 = th13;
                                                        th = th2;
                                                        mediaExtractor = mediaExtractor2;
                                                        str3 = str4;
                                                        if (mediaExtractor != null) {
                                                            mediaExtractor.release();
                                                        }
                                                        if (mP4Builder != null) {
                                                            try {
                                                                mP4Builder.finishMovie(false);
                                                            } catch (Exception e17) {
                                                                Log.e("tmessages", e17.getMessage());
                                                            }
                                                        }
                                                        Log.e("tmessages", str3 + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                        throw th;
                                                    }
                                                } catch (Exception e18) {
                                                    e = e18;
                                                    inputSurface = inputSurface2;
                                                    mediaExtractor4 = mediaExtractor2;
                                                }
                                            } else {
                                                MP4Builder mP4Builder10 = mP4Builder2;
                                                i9 = iSelectTrack;
                                                mP4Builder = mP4Builder10;
                                            }
                                            i12 = iAddTrack;
                                            inputSurface3 = inputSurface2;
                                            z12 = z15;
                                            z17 = z19;
                                            mediaExtractor4 = mediaExtractor2;
                                            i13 = -1;
                                            if (iDequeueOutputBuffer != i13) {
                                                iAddTrack = i12;
                                                mediaExtractor2 = mediaExtractor4;
                                                z16 = z18;
                                                z9 = z20;
                                                z15 = z12;
                                                inputSurface2 = inputSurface3;
                                            } else {
                                                try {
                                                    try {
                                                        int i18 = i12;
                                                        String str6 = str5;
                                                        int iDequeueOutputBuffer2 = mediaCodecCreateDecoderByType.dequeueOutputBuffer(bufferInfo, 2500L);
                                                        if (iDequeueOutputBuffer2 == i13) {
                                                            mediaCodec = mediaCodecCreateDecoderByType;
                                                            j3 = j;
                                                            inputSurface = inputSurface3;
                                                        } else if (iDequeueOutputBuffer2 == -3) {
                                                            mediaCodec = mediaCodecCreateDecoderByType;
                                                            j3 = j;
                                                            inputSurface = inputSurface3;
                                                            j = j3;
                                                            mediaExtractor2 = mediaExtractor4;
                                                            iAddTrack = i18;
                                                            z9 = z20;
                                                            mediaCodecCreateDecoderByType = mediaCodec;
                                                            z15 = z12;
                                                            inputSurface2 = inputSurface;
                                                            str5 = str6;
                                                            z16 = z18;
                                                        } else if (iDequeueOutputBuffer2 != -2) {
                                                            if (iDequeueOutputBuffer2 < 0) {
                                                                throw new RuntimeException("unexpected result from decoder.dequeueOutputBuffer: " + iDequeueOutputBuffer2);
                                                            }
                                                            boolean z21 = bufferInfo.size != 0;
                                                            mediaCodecCreateDecoderByType.releaseOutputBuffer(iDequeueOutputBuffer2, z21);
                                                            if (z21) {
                                                                try {
                                                                    outputSurface.awaitNewImage();
                                                                    outputSurface.drawImage(false);
                                                                    inputSurface = inputSurface3;
                                                                    try {
                                                                        inputSurface.setPresentationTime(bufferInfo.presentationTimeUs * 1000);
                                                                        if (compressProgressListener != null) {
                                                                            mediaCodec = mediaCodecCreateDecoderByType;
                                                                            try {
                                                                                j3 = j;
                                                                                compressProgressListener.onProgress((bufferInfo.presentationTimeUs / j3) * 100.0f);
                                                                            } catch (Exception e19) {
                                                                                e = e19;
                                                                                mediaCodecCreateDecoderByType = mediaCodec;
                                                                            }
                                                                        } else {
                                                                            mediaCodec = mediaCodecCreateDecoderByType;
                                                                            j3 = j;
                                                                        }
                                                                        inputSurface.swapBuffers();
                                                                    } catch (Exception e20) {
                                                                        e = e20;
                                                                    }
                                                                } catch (Exception e21) {
                                                                    mediaCodec = mediaCodecCreateDecoderByType;
                                                                    j3 = j;
                                                                    inputSurface = inputSurface3;
                                                                    Log.e("tmessages", e21.getMessage());
                                                                }
                                                            } else {
                                                                mediaCodec = mediaCodecCreateDecoderByType;
                                                                j3 = j;
                                                                inputSurface = inputSurface3;
                                                            }
                                                            if ((bufferInfo.flags & 4) != 0) {
                                                                Log.e("tmessages", "decoder stream end");
                                                                mediaCodecCreateEncoderByType.signalEndOfInputStream();
                                                            }
                                                            j = j3;
                                                            mediaExtractor2 = mediaExtractor4;
                                                            iAddTrack = i18;
                                                            z9 = z20;
                                                            mediaCodecCreateDecoderByType = mediaCodec;
                                                            z15 = z12;
                                                            inputSurface2 = inputSurface;
                                                            str5 = str6;
                                                            z16 = z18;
                                                        } else {
                                                            try {
                                                                Log.e("tmessages", "newFormat = " + mediaCodecCreateDecoderByType.getOutputFormat());
                                                                mediaCodec = mediaCodecCreateDecoderByType;
                                                                j3 = j;
                                                                inputSurface = inputSurface3;
                                                                j = j3;
                                                                mediaExtractor2 = mediaExtractor4;
                                                                iAddTrack = i18;
                                                                z9 = z20;
                                                                mediaCodecCreateDecoderByType = mediaCodec;
                                                                z15 = z12;
                                                                inputSurface2 = inputSurface;
                                                                str5 = str6;
                                                                z16 = z18;
                                                            } catch (Exception e22) {
                                                                e = e22;
                                                                inputSurface = inputSurface3;
                                                                Log.e("tmessages", e.getMessage());
                                                                inputSurface2 = inputSurface;
                                                                mediaExtractor2 = mediaExtractor4;
                                                                i10 = i9;
                                                                z7 = true;
                                                                mediaExtractor2.unselectTrack(i10);
                                                                if (outputSurface != null) {
                                                                }
                                                                if (inputSurface2 != null) {
                                                                }
                                                                if (mediaCodecCreateDecoderByType != null) {
                                                                }
                                                                if (mediaCodecCreateEncoderByType != null) {
                                                                }
                                                                z5 = z7;
                                                                if (z5) {
                                                                }
                                                                mediaExtractor3.release();
                                                                if (mP4Builder3 != null) {
                                                                }
                                                                Log.e("tmessages", str4 + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                                z2 = z6;
                                                                videoController.didWriteData(z, z2);
                                                                cachedFile = file3;
                                                                Log.e("ViratPath", videoController.path);
                                                                Log.e("ViratPath", file3.getPath());
                                                                Log.e("ViratPath", file2.getPath());
                                                                return z;
                                                            }
                                                        }
                                                        z18 = false;
                                                        j = j3;
                                                        mediaExtractor2 = mediaExtractor4;
                                                        iAddTrack = i18;
                                                        z9 = z20;
                                                        mediaCodecCreateDecoderByType = mediaCodec;
                                                        z15 = z12;
                                                        inputSurface2 = inputSurface;
                                                        str5 = str6;
                                                        z16 = z18;
                                                    } catch (Throwable th14) {
                                                        th = th14;
                                                        th = th;
                                                        str3 = str4;
                                                        mediaExtractor = mediaExtractor4;
                                                        if (mediaExtractor != null) {
                                                        }
                                                        if (mP4Builder != null) {
                                                        }
                                                        Log.e("tmessages", str3 + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                        throw th;
                                                    }
                                                } catch (Exception e23) {
                                                    e = e23;
                                                }
                                            }
                                            int i19 = i9;
                                            mP4Builder2 = mP4Builder;
                                            iSelectTrack = i19;
                                        } catch (Exception e24) {
                                            e = e24;
                                            MP4Builder mP4Builder11 = mP4Builder2;
                                            i9 = iSelectTrack;
                                            mP4Builder = mP4Builder11;
                                        } catch (Throwable th15) {
                                            th2 = th15;
                                            mP4Builder = mP4Builder2;
                                            th = th2;
                                            mediaExtractor = mediaExtractor2;
                                            str3 = str4;
                                            if (mediaExtractor != null) {
                                            }
                                            if (mP4Builder != null) {
                                            }
                                            Log.e("tmessages", str3 + (System.currentTimeMillis() - jCurrentTimeMillis));
                                            throw th;
                                        }
                                    } else {
                                        MP4Builder mP4Builder12 = mP4Builder2;
                                        i9 = iSelectTrack;
                                        mP4Builder = mP4Builder12;
                                        if (iDequeueOutputBuffer < 0) {
                                            throw new RuntimeException("unexpected result from encoder.dequeueOutputBuffer: " + iDequeueOutputBuffer);
                                        }
                                        try {
                                            ByteBuffer outputBuffer = mediaCodecCreateEncoderByType.getOutputBuffer(iDequeueOutputBuffer);
                                            if (outputBuffer == null) {
                                                throw new RuntimeException("encoderOutputBuffer " + iDequeueOutputBuffer + " was null");
                                            }
                                            int i20 = bufferInfo.size;
                                            mediaExtractor4 = mediaExtractor2;
                                            if (i20 > 1) {
                                                try {
                                                    if ((bufferInfo.flags & 2) == 0) {
                                                        try {
                                                            if (mP4Builder.writeSampleData(iAddTrack, outputBuffer, bufferInfo, false)) {
                                                                videoController2 = this;
                                                                try {
                                                                    videoController2.didWriteData(false, false);
                                                                } catch (Exception e25) {
                                                                    e = e25;
                                                                    inputSurface = inputSurface2;
                                                                } catch (Throwable th16) {
                                                                    th = th16;
                                                                    th = th;
                                                                    str3 = str4;
                                                                    mediaExtractor = mediaExtractor4;
                                                                    if (mediaExtractor != null) {
                                                                    }
                                                                    if (mP4Builder != null) {
                                                                    }
                                                                    Log.e("tmessages", str3 + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                                    throw th;
                                                                }
                                                            }
                                                        } catch (Exception e26) {
                                                            e = e26;
                                                        } catch (Throwable th17) {
                                                            th = th17;
                                                            videoController2 = this;
                                                        }
                                                    } else if (iAddTrack == -5) {
                                                        byte[] bArr = new byte[i20];
                                                        outputBuffer.limit(bufferInfo.offset + i20);
                                                        outputBuffer.position(bufferInfo.offset);
                                                        outputBuffer.get(bArr);
                                                        byte b = 1;
                                                        int i21 = bufferInfo.size - 1;
                                                        while (i21 >= 0 && i21 > 3) {
                                                            if (bArr[i21] == b && bArr[i21 - 1] == 0 && bArr[i21 - 2] == 0) {
                                                                int i22 = i21 - 3;
                                                                if (bArr[i22] == 0) {
                                                                    byteBufferAllocate = ByteBuffer.allocate(i22);
                                                                    byteBufferAllocate2 = ByteBuffer.allocate(bufferInfo.size - i22);
                                                                    inputSurface3 = inputSurface2;
                                                                    byteBufferAllocate.put(bArr, 0, i22).position(0);
                                                                    byteBufferAllocate2.put(bArr, i22, bufferInfo.size - i22).position(0);
                                                                    break;
                                                                }
                                                            }
                                                            i21--;
                                                            inputSurface2 = inputSurface2;
                                                            b = 1;
                                                        }
                                                        inputSurface3 = inputSurface2;
                                                        byteBufferAllocate = null;
                                                        byteBufferAllocate2 = null;
                                                        MediaFormat mediaFormatCreateVideoFormat2 = MediaFormat.createVideoFormat(str5, i7, i6);
                                                        if (byteBufferAllocate != null && byteBufferAllocate2 != null) {
                                                            mediaFormatCreateVideoFormat2.setByteBuffer("csd-0", byteBufferAllocate);
                                                            mediaFormatCreateVideoFormat2.setByteBuffer("csd-1", byteBufferAllocate2);
                                                        }
                                                        iAddTrack = mP4Builder.addTrack(mediaFormatCreateVideoFormat2, false);
                                                    }
                                                    inputSurface3 = inputSurface2;
                                                } catch (Exception e27) {
                                                    e = e27;
                                                    inputSurface3 = inputSurface2;
                                                    inputSurface = inputSurface3;
                                                    Log.e("tmessages", e.getMessage());
                                                    inputSurface2 = inputSurface;
                                                    mediaExtractor2 = mediaExtractor4;
                                                    i10 = i9;
                                                    z7 = true;
                                                    mediaExtractor2.unselectTrack(i10);
                                                    if (outputSurface != null) {
                                                    }
                                                    if (inputSurface2 != null) {
                                                    }
                                                    if (mediaCodecCreateDecoderByType != null) {
                                                    }
                                                    if (mediaCodecCreateEncoderByType != null) {
                                                    }
                                                    z5 = z7;
                                                    if (z5) {
                                                    }
                                                    mediaExtractor3.release();
                                                    if (mP4Builder3 != null) {
                                                    }
                                                    Log.e("tmessages", str4 + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                    z2 = z6;
                                                    videoController.didWriteData(z, z2);
                                                    cachedFile = file3;
                                                    Log.e("ViratPath", videoController.path);
                                                    Log.e("ViratPath", file3.getPath());
                                                    Log.e("ViratPath", file2.getPath());
                                                    return z;
                                                }
                                            } else {
                                                inputSurface3 = inputSurface2;
                                            }
                                            if ((bufferInfo.flags & 4) != 0) {
                                                z13 = false;
                                                z12 = true;
                                            } else {
                                                z13 = false;
                                                z12 = false;
                                            }
                                            mediaCodecCreateEncoderByType.releaseOutputBuffer(iDequeueOutputBuffer, z13);
                                            i12 = iAddTrack;
                                            z17 = z19;
                                            i13 = -1;
                                            if (iDequeueOutputBuffer != i13) {
                                            }
                                            int i192 = i9;
                                            mP4Builder2 = mP4Builder;
                                            iSelectTrack = i192;
                                        } catch (Exception e28) {
                                            e = e28;
                                            inputSurface = inputSurface2;
                                            mediaExtractor4 = mediaExtractor2;
                                            Log.e("tmessages", e.getMessage());
                                            inputSurface2 = inputSurface;
                                            mediaExtractor2 = mediaExtractor4;
                                            i10 = i9;
                                            z7 = true;
                                            mediaExtractor2.unselectTrack(i10);
                                            if (outputSurface != null) {
                                            }
                                            if (inputSurface2 != null) {
                                            }
                                            if (mediaCodecCreateDecoderByType != null) {
                                            }
                                            if (mediaCodecCreateEncoderByType != null) {
                                            }
                                            z5 = z7;
                                            if (z5) {
                                            }
                                            mediaExtractor3.release();
                                            if (mP4Builder3 != null) {
                                            }
                                            Log.e("tmessages", str4 + (System.currentTimeMillis() - jCurrentTimeMillis));
                                            z2 = z6;
                                            videoController.didWriteData(z, z2);
                                            cachedFile = file3;
                                            Log.e("ViratPath", videoController.path);
                                            Log.e("ViratPath", file3.getPath());
                                            Log.e("ViratPath", file2.getPath());
                                            return z;
                                        } catch (Throwable th18) {
                                            th = th18;
                                            mediaExtractor4 = mediaExtractor2;
                                            th = th;
                                            str3 = str4;
                                            mediaExtractor = mediaExtractor4;
                                            if (mediaExtractor != null) {
                                            }
                                            if (mP4Builder != null) {
                                            }
                                            Log.e("tmessages", str3 + (System.currentTimeMillis() - jCurrentTimeMillis));
                                            throw th;
                                        }
                                    }
                                    MP4Builder mP4Builder13 = mP4Builder2;
                                    i9 = iSelectTrack;
                                    mP4Builder = mP4Builder13;
                                    if (iDequeueOutputBuffer != i13) {
                                    }
                                    int i1922 = i9;
                                    mP4Builder2 = mP4Builder;
                                    iSelectTrack = i1922;
                                }
                                MP4Builder mP4Builder82 = mP4Builder2;
                                i9 = iSelectTrack;
                                mP4Builder = mP4Builder82;
                                Log.e("tmessages", e.getMessage());
                                inputSurface2 = inputSurface;
                                mediaExtractor2 = mediaExtractor4;
                                i10 = i9;
                                z7 = true;
                                mediaExtractor2.unselectTrack(i10);
                                if (outputSurface != null) {
                                    outputSurface.release();
                                }
                                if (inputSurface2 != null) {
                                    inputSurface2.release();
                                }
                                if (mediaCodecCreateDecoderByType != null) {
                                    mediaCodecCreateDecoderByType.stop();
                                    mediaCodecCreateDecoderByType.release();
                                }
                                if (mediaCodecCreateEncoderByType != null) {
                                    mediaCodecCreateEncoderByType.stop();
                                    mediaCodecCreateEncoderByType.release();
                                }
                            }
                        }
                        MP4Builder mP4Builder14 = mP4Builder2;
                        int i23 = iSelectTrack;
                        mP4Builder = mP4Builder14;
                        i10 = i23;
                        z7 = false;
                        mediaExtractor2.unselectTrack(i10);
                        if (outputSurface != null) {
                        }
                        if (inputSurface2 != null) {
                        }
                        if (mediaCodecCreateDecoderByType != null) {
                        }
                        if (mediaCodecCreateEncoderByType != null) {
                        }
                    }
                    z5 = z7;
                    if (z5) {
                    }
                    mediaExtractor3.release();
                    if (mP4Builder3 != null) {
                    }
                    Log.e("tmessages", str4 + (System.currentTimeMillis() - jCurrentTimeMillis));
                    z2 = z6;
                    videoController.didWriteData(z, z2);
                    cachedFile = file3;
                    Log.e("ViratPath", videoController.path);
                    Log.e("ViratPath", file3.getPath());
                    Log.e("ViratPath", file2.getPath());
                    return z;
                }
                didWriteData(true, true);
                return false;
            }
            i2 = i15 / 2;
            i3 = i16 / 2;
            i4 = (i2 / 2) * (i3 / 2);
        }
        i5 = i4 * 10;
        int i172 = i5;
        File file42 = new File(str2);
        FileUtils.create(file42);
        if (i14 != 90) {
        }
        file = new File(this.path);
        if (file.canRead()) {
        }
    }
}
