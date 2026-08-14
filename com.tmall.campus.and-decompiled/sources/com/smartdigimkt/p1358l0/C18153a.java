package com.smartdigimkt.p1358l0;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Log;
import android.util.Pair;
import com.alibaba.dingpaas.aim.AIMFileMimeType;
import com.smartdigimkt.p1420v0.AbstractC19088h;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;

/* JADX INFO: renamed from: com.smartdigimkt.l0.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18153a {

    /* JADX INFO: renamed from: a */
    public final String f67495a;

    /* JADX INFO: renamed from: b */
    public final String f67496b;

    /* JADX INFO: renamed from: c */
    public final MediaCodecInfo.CodecCapabilities f67497c;

    /* JADX INFO: renamed from: d */
    public final boolean f67498d;

    /* JADX INFO: renamed from: e */
    public final boolean f67499e;

    /* JADX INFO: renamed from: f */
    public final boolean f67500f;

    /* JADX INFO: renamed from: g */
    public final boolean f67501g;

    public C18153a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3) {
        str.getClass();
        this.f67495a = str;
        this.f67496b = str2;
        this.f67497c = codecCapabilities;
        this.f67501g = z;
        boolean z4 = true;
        this.f67498d = !z2 && codecCapabilities != null && AbstractC19100t.f70365a >= 19 && codecCapabilities.isFeatureSupported("adaptive-playback");
        this.f67499e = codecCapabilities != null && AbstractC19100t.f70365a >= 21 && codecCapabilities.isFeatureSupported("tunneled-playback");
        if (!z3 && (codecCapabilities == null || AbstractC19100t.f70365a < 21 || !codecCapabilities.isFeatureSupported("secure-playback"))) {
            z4 = false;
        }
        this.f67500f = z4;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009c  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m77242a(String str) {
        String strM78003a;
        String[] strArrSplit;
        Pair pair;
        Integer numValueOf;
        Integer numValueOf2;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        if (str == null || this.f67496b == null) {
            return true;
        }
        ArrayList arrayList = AbstractC19088h.f70338a;
        String strTrim = str.trim();
        int i = 2;
        if (strTrim.startsWith("avc1") || strTrim.startsWith("avc3")) {
            strM78003a = "video/avc";
        } else if (strTrim.startsWith("hev1") || strTrim.startsWith("hvc1")) {
            strM78003a = "video/hevc";
        } else if (strTrim.startsWith("vp9") || strTrim.startsWith("vp09")) {
            strM78003a = "video/x-vnd.on2.vp9";
        } else if (strTrim.startsWith("vp8") || strTrim.startsWith("vp08")) {
            strM78003a = "video/x-vnd.on2.vp8";
        } else if (strTrim.startsWith("mp4a")) {
            if (strTrim.startsWith("mp4a.")) {
                String strSubstring = strTrim.substring(5);
                if (strSubstring.length() >= 2) {
                    try {
                        String strSubstring2 = strSubstring.substring(0, 2);
                        int i2 = AbstractC19100t.f70365a;
                        strM78003a = AbstractC19088h.m78003a(Integer.parseInt(strSubstring2 == null ? null : strSubstring2.toUpperCase(Locale.US), 16));
                    } catch (NumberFormatException unused) {
                        strM78003a = null;
                    }
                    if (strM78003a == null) {
                        strM78003a = "audio/mp4a-latm";
                    }
                } else {
                    strM78003a = null;
                    if (strM78003a == null) {
                    }
                }
            }
        } else if (strTrim.startsWith("ac-3") || strTrim.startsWith("dac3")) {
            strM78003a = "audio/ac3";
        } else if (strTrim.startsWith("ec-3") || strTrim.startsWith("dec3")) {
            strM78003a = "audio/eac3";
        } else if (strTrim.startsWith("ec+3")) {
            strM78003a = "audio/eac3-joc";
        } else if (strTrim.startsWith("dtsc") || strTrim.startsWith("dtse")) {
            strM78003a = "audio/vnd.dts";
        } else if (strTrim.startsWith("dtsh") || strTrim.startsWith("dtsl")) {
            strM78003a = "audio/vnd.dts.hd";
        } else if (strTrim.startsWith("opus")) {
            strM78003a = AIMFileMimeType.MT_AUDIO_OPUS;
        } else if (strTrim.startsWith("vorbis")) {
            strM78003a = "audio/vorbis";
        } else {
            ArrayList arrayList2 = AbstractC19088h.f70338a;
            if (arrayList2.size() > 0) {
                arrayList2.get(0).getClass();
                throw new ClassCastException();
            }
            strM78003a = null;
        }
        if (strM78003a == null) {
            return true;
        }
        if (!this.f67496b.equals(strM78003a)) {
            m77243b("codec.mime " + str + ", " + strM78003a);
            return false;
        }
        C18153a c18153a = AbstractC18162j.f67542a;
        strArrSplit = str.split("\\.");
        String str2 = strArrSplit[0];
        str2.getClass();
        switch (str2) {
            case "avc1":
            case "avc2":
                if (strArrSplit.length >= 2) {
                    try {
                        if (strArrSplit[1].length() == 6) {
                            numValueOf = Integer.valueOf(Integer.parseInt(strArrSplit[1].substring(0, 2), 16));
                            numValueOf2 = Integer.valueOf(Integer.parseInt(strArrSplit[1].substring(4), 16));
                        } else if (strArrSplit.length >= 3) {
                            numValueOf = Integer.valueOf(Integer.parseInt(strArrSplit[1]));
                            numValueOf2 = Integer.valueOf(Integer.parseInt(strArrSplit[2]));
                        } else {
                            Log.w("MediaCodecUtil", "Ignoring malformed AVC codec string: ".concat(str));
                        }
                        int i3 = AbstractC18162j.f67545d.get(numValueOf.intValue(), -1);
                        if (i3 != -1) {
                            int i4 = AbstractC18162j.f67546e.get(numValueOf2.intValue(), -1);
                            if (i4 != -1) {
                                pair = new Pair(Integer.valueOf(i3), Integer.valueOf(i4));
                            } else {
                                Log.w("MediaCodecUtil", "Unknown AVC level: " + numValueOf2);
                            }
                        } else {
                            Log.w("MediaCodecUtil", "Unknown AVC profile: " + numValueOf);
                        }
                    } catch (NumberFormatException unused2) {
                        Log.w("MediaCodecUtil", "Ignoring malformed AVC codec string: ".concat(str));
                    }
                    break;
                } else {
                    Log.w("MediaCodecUtil", "Ignoring malformed AVC codec string: ".concat(str));
                }
                pair = null;
                break;
            case "hev1":
            case "hvc1":
                if (strArrSplit.length >= 4) {
                    Matcher matcher = AbstractC18162j.f67543b.matcher(strArrSplit[1]);
                    if (matcher.matches()) {
                        String strGroup = matcher.group(1);
                        if ("1".equals(strGroup)) {
                            i = 1;
                        } else if (!"2".equals(strGroup)) {
                            Log.w("MediaCodecUtil", "Unknown HEVC profile string: " + strGroup);
                        }
                        Integer num = (Integer) AbstractC18162j.f67547f.get(strArrSplit[3]);
                        if (num != null) {
                            pair = new Pair(Integer.valueOf(i), num);
                        } else {
                            Log.w("MediaCodecUtil", "Unknown HEVC level string: " + matcher.group(1));
                        }
                    } else {
                        Log.w("MediaCodecUtil", "Ignoring malformed HEVC codec string: ".concat(str));
                    }
                    break;
                } else {
                    Log.w("MediaCodecUtil", "Ignoring malformed HEVC codec string: ".concat(str));
                }
                pair = null;
                break;
            default:
                pair = null;
                break;
        }
        if (pair == null) {
            return true;
        }
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f67497c;
        if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
            if (codecProfileLevel.profile == ((Integer) pair.first).intValue() && codecProfileLevel.level >= ((Integer) pair.second).intValue()) {
                return true;
            }
        }
        m77243b("codec.profileLevel, " + str + ", " + strM78003a);
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m77244b(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f67497c;
        if (codecCapabilities == null) {
            m77243b("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m77243b("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i)) {
            return true;
        }
        m77243b("sampleRate.support, " + i);
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m77243b(String str) {
        Log.d("MediaCodecInfo", "NoSupport [" + str + "] [" + this.f67495a + ", " + this.f67496b + "] [" + AbstractC19100t.f70369e + "]");
    }

    /* JADX INFO: renamed from: a */
    public final boolean m77241a(int i, int i2, double d) {
        boolean zIsSizeSupported;
        boolean zIsSizeSupported2;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f67497c;
        if (codecCapabilities == null) {
            m77243b("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m77243b("sizeAndRate.vCaps");
            return false;
        }
        if (d != -1.0d && d > 0.0d) {
            zIsSizeSupported = videoCapabilities.areSizeAndRateSupported(i, i2, d);
        } else {
            zIsSizeSupported = videoCapabilities.isSizeSupported(i, i2);
        }
        if (zIsSizeSupported) {
            return true;
        }
        if (i < i2) {
            if (d != -1.0d && d > 0.0d) {
                zIsSizeSupported2 = videoCapabilities.areSizeAndRateSupported(i2, i, d);
            } else {
                zIsSizeSupported2 = videoCapabilities.isSizeSupported(i2, i);
            }
            if (zIsSizeSupported2) {
                Log.d("MediaCodecInfo", "AssumedSupport [" + ("sizeAndRate.rotated, " + i + "x" + i2 + "x" + d) + "] [" + this.f67495a + ", " + this.f67496b + "] [" + AbstractC19100t.f70369e + "]");
                return true;
            }
        }
        m77243b("sizeAndRate.support, " + i + "x" + i2 + "x" + d);
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final Point m77239a(int i, int i2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f67497c;
        if (codecCapabilities == null) {
            m77243b("align.caps");
            return null;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m77243b("align.vCaps");
            return null;
        }
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        int i3 = AbstractC19100t.f70365a;
        return new Point((((i + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i2 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m77240a(int i) {
        int i2;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f67497c;
        if (codecCapabilities == null) {
            m77243b("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m77243b("channelCount.aCaps");
            return false;
        }
        String str = this.f67495a;
        String str2 = this.f67496b;
        int maxInputChannelCount = audioCapabilities.getMaxInputChannelCount();
        if (maxInputChannelCount <= 1 && ((AbstractC19100t.f70365a < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !AIMFileMimeType.MT_AUDIO_OPUS.equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2))) {
            if ("audio/ac3".equals(str2)) {
                i2 = 6;
            } else {
                i2 = "audio/eac3".equals(str2) ? 16 : 30;
            }
            Log.w("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + maxInputChannelCount + " to " + i2 + "]");
            maxInputChannelCount = i2;
        }
        if (maxInputChannelCount >= i) {
            return true;
        }
        m77243b("channelCount.support, " + i);
        return false;
    }
}
