package com.smartdigimkt.p1358l0;

import android.media.MediaCodecInfo;
import android.util.Log;
import android.util.SparseIntArray;
import com.p1574uc.webview.export.extension.UCExtension;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.smartdigimkt.l0.j */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18162j {

    /* JADX INFO: renamed from: d */
    public static final SparseIntArray f67545d;

    /* JADX INFO: renamed from: e */
    public static final SparseIntArray f67546e;

    /* JADX INFO: renamed from: f */
    public static final HashMap f67547f;

    /* JADX INFO: renamed from: a */
    public static final C18153a f67542a = new C18153a("OMX.google.raw.decoder", null, null, true, false, false);

    /* JADX INFO: renamed from: b */
    public static final Pattern f67543b = Pattern.compile("^\\D?(\\d+)$");

    /* JADX INFO: renamed from: c */
    public static final HashMap f67544c = new HashMap();

    /* JADX INFO: renamed from: g */
    public static int f67548g = -1;

    /* JADX INFO: renamed from: a */
    public static C18153a m77257a(String str, boolean z) {
        List listUnmodifiableList;
        synchronized (AbstractC18162j.class) {
            try {
                C18157e c18157e = new C18157e(str, z);
                listUnmodifiableList = (List) f67544c.get(c18157e);
                if (listUnmodifiableList == null) {
                    int i = AbstractC19100t.f70365a;
                    InterfaceC18159g c18161i = i >= 21 ? new C18161i(z) : new C18160h();
                    ArrayList arrayListM77258a = m77258a(c18157e, c18161i, str);
                    if (z && arrayListM77258a.isEmpty() && 21 <= i && i <= 23) {
                        c18161i = new C18160h();
                        arrayListM77258a = m77258a(c18157e, c18161i, str);
                        if (!arrayListM77258a.isEmpty()) {
                            Log.w("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((C18153a) arrayListM77258a.get(0)).f67495a);
                        }
                    }
                    if ("audio/eac3-joc".equals(str)) {
                        arrayListM77258a.addAll(m77258a(new C18157e("audio/eac3", z), c18161i, str));
                    }
                    if (i < 26) {
                        int i2 = 1;
                        if (arrayListM77258a.size() > 1 && "OMX.MTK.AUDIO.DECODER.RAW".equals(((C18153a) arrayListM77258a.get(0)).f67495a)) {
                            while (true) {
                                if (i2 >= arrayListM77258a.size()) {
                                    break;
                                }
                                C18153a c18153a = (C18153a) arrayListM77258a.get(i2);
                                if ("OMX.google.raw.decoder".equals(c18153a.f67495a)) {
                                    arrayListM77258a.remove(i2);
                                    arrayListM77258a.add(0, c18153a);
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    listUnmodifiableList = Collections.unmodifiableList(arrayListM77258a);
                    f67544c.put(c18157e, listUnmodifiableList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (listUnmodifiableList.isEmpty()) {
            return null;
        }
        return (C18153a) listUnmodifiableList.get(0);
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f67545d = sparseIntArray;
        sparseIntArray.put(66, 1);
        sparseIntArray.put(77, 2);
        sparseIntArray.put(88, 4);
        sparseIntArray.put(100, 8);
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f67546e = sparseIntArray2;
        sparseIntArray2.put(10, 1);
        sparseIntArray2.put(11, 4);
        sparseIntArray2.put(12, 8);
        sparseIntArray2.put(13, 16);
        sparseIntArray2.put(20, 32);
        sparseIntArray2.put(21, 64);
        sparseIntArray2.put(22, 128);
        sparseIntArray2.put(30, 256);
        sparseIntArray2.put(31, 512);
        sparseIntArray2.put(32, 1024);
        sparseIntArray2.put(40, 2048);
        sparseIntArray2.put(41, 4096);
        sparseIntArray2.put(42, 8192);
        sparseIntArray2.put(50, 16384);
        sparseIntArray2.put(51, 32768);
        sparseIntArray2.put(52, 65536);
        HashMap map = new HashMap();
        f67547f = map;
        map.put("L30", 1);
        map.put("L60", 4);
        map.put("L63", 16);
        map.put("L90", 64);
        map.put("L93", 256);
        map.put("L120", 1024);
        map.put("L123", 4096);
        map.put("L150", 16384);
        map.put("L153", 65536);
        map.put("L156", 262144);
        map.put("L180", 1048576);
        map.put("L183", 4194304);
        map.put("L186", 16777216);
        map.put("H30", 2);
        map.put("H60", 8);
        map.put("H63", 32);
        map.put("H90", 128);
        map.put("H93", 512);
        map.put("H120", 2048);
        map.put("H123", 8192);
        map.put("H150", 32768);
        map.put("H153", 131072);
        map.put("H156", 524288);
        map.put("H180", 2097152);
        map.put("H183", 8388608);
        map.put("H186", Integer.valueOf(UCExtension.EXTEND_INPUT_TYPE_IDCARD));
    }

    /* JADX INFO: renamed from: a */
    public static int m77256a() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int i;
        if (f67548g == -1) {
            int iMax = 0;
            C18153a c18153aM77257a = m77257a("video/avc", false);
            if (c18153aM77257a != null) {
                MediaCodecInfo.CodecCapabilities codecCapabilities = c18153aM77257a.f67497c;
                if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                int length = codecProfileLevelArr.length;
                int iMax2 = 0;
                while (iMax < length) {
                    int i2 = codecProfileLevelArr[iMax].level;
                    if (i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 16:
                            case 32:
                                i = 101376;
                                break;
                            case 64:
                                i = 202752;
                                break;
                            case 128:
                            case 256:
                                i = 414720;
                                break;
                            case 512:
                                i = 921600;
                                break;
                            case 1024:
                                i = 1310720;
                                break;
                            case 2048:
                            case 4096:
                                i = 2097152;
                                break;
                            case 8192:
                                i = 2228224;
                                break;
                            case 16384:
                                i = 5652480;
                                break;
                            case 32768:
                            case 65536:
                                i = 9437184;
                                break;
                            default:
                                i = -1;
                                break;
                        }
                    } else {
                        i = 25344;
                    }
                    iMax2 = Math.max(i, iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, AbstractC19100t.f70365a >= 21 ? 345600 : 172800);
            }
            f67548g = iMax;
        }
        return f67548g;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010a A[Catch: Exception -> 0x012a, TRY_ENTER, TryCatch #1 {Exception -> 0x012a, blocks: (B:3:0x0004, B:5:0x0016, B:7:0x0026, B:9:0x002e, B:52:0x0102, B:55:0x010a, B:57:0x0110, B:60:0x012c, B:61:0x014f), top: B:70:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m77258a(C18157e c18157e, InterfaceC18159g interfaceC18159g, String str) throws C18158f {
        String str2;
        int i;
        int i2;
        String[] strArr;
        String str3;
        MediaCodecInfo mediaCodecInfo;
        String str4;
        InterfaceC18159g interfaceC18159g2 = interfaceC18159g;
        try {
            ArrayList arrayList = new ArrayList();
            String str5 = c18157e.f67538a;
            int iMo77252a = interfaceC18159g.mo77252a();
            boolean zMo77255b = interfaceC18159g.mo77255b();
            int i3 = 0;
            while (i3 < iMo77252a) {
                MediaCodecInfo mediaCodecInfoMo77253a = interfaceC18159g2.mo77253a(i3);
                String name = mediaCodecInfoMo77253a.getName();
                if (m77259a(mediaCodecInfoMo77253a, name, zMo77255b, str)) {
                    String[] supportedTypes = mediaCodecInfoMo77253a.getSupportedTypes();
                    int length = supportedTypes.length;
                    int i4 = 0;
                    while (i4 < length) {
                        String str6 = supportedTypes[i4];
                        if (str6.equalsIgnoreCase(str5)) {
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoMo77253a.getCapabilitiesForType(str6);
                                boolean zMo77254a = interfaceC18159g2.mo77254a(str5, capabilitiesForType);
                                if (AbstractC19100t.f70365a <= 22) {
                                    try {
                                        String str7 = AbstractC19100t.f70368d;
                                        if ("ODROID-XU3".equals(str7) || "Nexus 10".equals(str7)) {
                                            boolean z = "OMX.Exynos.AVC.Decoder".equals(name) || "OMX.Exynos.AVC.Decoder.secure".equals(name);
                                            if (!(zMo77255b && c18157e.f67539b == zMo77254a) && (zMo77255b || c18157e.f67539b)) {
                                                i2 = length;
                                                strArr = supportedTypes;
                                                str4 = name;
                                                mediaCodecInfo = mediaCodecInfoMo77253a;
                                                str2 = str6;
                                                i = i4;
                                                if (!zMo77255b && zMo77254a) {
                                                    StringBuilder sb = new StringBuilder();
                                                    str3 = str4;
                                                    try {
                                                        sb.append(str3);
                                                        sb.append(".secure");
                                                        arrayList.add(new C18153a(sb.toString(), str5, capabilitiesForType, false, z, true));
                                                        return arrayList;
                                                    } catch (Exception e) {
                                                        e = e;
                                                        if (AbstractC19100t.f70365a > 23) {
                                                        }
                                                        Log.e("MediaCodecUtil", "Failed to query codec " + str3 + " (" + str2 + ")");
                                                        throw e;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    str2 = str6;
                                                    i = i4;
                                                    i2 = length;
                                                    strArr = supportedTypes;
                                                    str4 = name;
                                                    mediaCodecInfo = mediaCodecInfoMo77253a;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    i2 = length;
                                                    strArr = supportedTypes;
                                                    str4 = name;
                                                    mediaCodecInfo = mediaCodecInfoMo77253a;
                                                    str2 = str6;
                                                    i = i4;
                                                    str3 = str4;
                                                    if (AbstractC19100t.f70365a > 23 && !arrayList.isEmpty()) {
                                                        Log.e("MediaCodecUtil", "Skipping codec " + str3 + " (failed to query capabilities)");
                                                    } else {
                                                        Log.e("MediaCodecUtil", "Failed to query codec " + str3 + " (" + str2 + ")");
                                                        throw e;
                                                    }
                                                }
                                                try {
                                                    arrayList.add(new C18153a(name, str5, capabilitiesForType, false, z, false));
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    str3 = str4;
                                                    if (AbstractC19100t.f70365a > 23) {
                                                    }
                                                    Log.e("MediaCodecUtil", "Failed to query codec " + str3 + " (" + str2 + ")");
                                                    throw e;
                                                }
                                            }
                                            str3 = str4;
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        i2 = length;
                                        strArr = supportedTypes;
                                        str3 = name;
                                        mediaCodecInfo = mediaCodecInfoMo77253a;
                                        str2 = str6;
                                        i = i4;
                                        if (AbstractC19100t.f70365a > 23) {
                                        }
                                        Log.e("MediaCodecUtil", "Failed to query codec " + str3 + " (" + str2 + ")");
                                        throw e;
                                    }
                                }
                            } catch (Exception e5) {
                                e = e5;
                                str2 = str6;
                                i = i4;
                                i2 = length;
                                strArr = supportedTypes;
                                str3 = name;
                                mediaCodecInfo = mediaCodecInfoMo77253a;
                            }
                        } else {
                            i = i4;
                            i2 = length;
                            strArr = supportedTypes;
                            str3 = name;
                            mediaCodecInfo = mediaCodecInfoMo77253a;
                        }
                        i4 = i + 1;
                        interfaceC18159g2 = interfaceC18159g;
                        name = str3;
                        mediaCodecInfoMo77253a = mediaCodecInfo;
                        length = i2;
                        supportedTypes = strArr;
                    }
                }
                i3++;
                interfaceC18159g2 = interfaceC18159g;
            }
            return arrayList;
        } catch (Exception e6) {
            throw new C18158f(e6);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m77259a(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z && str.endsWith(".secure"))) {
            return false;
        }
        int i = AbstractC19100t.f70365a;
        if (i < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i < 18 && "OMX.SEC.MP3.Decoder".equals(str)) {
            return false;
        }
        if (i < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str)) {
            String str3 = AbstractC19100t.f70366b;
            if ("a70".equals(str3) || ("Xiaomi".equals(AbstractC19100t.f70367c) && str3.startsWith("HM"))) {
                return false;
            }
        }
        if (i == 16 && "OMX.qcom.audio.decoder.mp3".equals(str)) {
            String str4 = AbstractC19100t.f70366b;
            if ("dlxu".equals(str4) || "protou".equals(str4) || "ville".equals(str4) || "villeplus".equals(str4) || "villec2".equals(str4) || str4.startsWith("gee") || "C6602".equals(str4) || "C6603".equals(str4) || "C6606".equals(str4) || "C6616".equals(str4) || "L36h".equals(str4) || "SO-02E".equals(str4)) {
                return false;
            }
        }
        if (i == 16 && "OMX.qcom.audio.decoder.aac".equals(str)) {
            String str5 = AbstractC19100t.f70366b;
            if ("C1504".equals(str5) || "C1505".equals(str5) || "C1604".equals(str5) || "C1605".equals(str5)) {
                return false;
            }
        }
        if (i < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(AbstractC19100t.f70367c))) {
            String str6 = AbstractC19100t.f70366b;
            if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                return false;
            }
        }
        if (i <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(AbstractC19100t.f70367c)) {
            String str7 = AbstractC19100t.f70366b;
            if (str7.startsWith("d2") || str7.startsWith("serrano") || str7.startsWith("jflte") || str7.startsWith("santos") || str7.startsWith("t0")) {
                return false;
            }
        }
        if (i <= 19 && AbstractC19100t.f70366b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return ("audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }
}
