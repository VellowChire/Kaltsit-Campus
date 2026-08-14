package com.tmall.campus.utils;

import com.anythink.core.bridge.C4492b;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: FileTypeUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/utils/FileTypeUtils;", "", "()V", "getFileExtension", "", "fileName", "getFileTypeIcon", "", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class FileTypeUtils {

    @NotNull
    public static final FileTypeUtils INSTANCE = new FileTypeUtils();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0170, code lost:
    
        if (r2.equals("vsd") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x017f, code lost:
    
        if (r2.equals("url") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0199, code lost:
    
        if (r2.equals("tif") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01a4, code lost:
    
        if (r2.equals("tar") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01af, code lost:
    
        if (r2.equals("svg") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01ba, code lost:
    
        if (r2.equals("stl") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01c5, code lost:
    
        if (r2.equals("sql") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
    
        if (r2.equals("blend") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x01df, code lost:
    
        if (r2.equals("rpm") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x01e9, code lost:
    
        if (r2.equals("rar") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x01f3, code lost:
    
        if (r2.equals(com.kuaishou.weapon.p887p0.C13009t.f54758s) == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x01fd, code lost:
    
        if (r2.equals("ps1") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0207, code lost:
    
        if (r2.equals("ppt") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0215, code lost:
    
        if (r2.equals("png") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x021f, code lost:
    
        if (r2.equals("ply") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0229, code lost:
    
        if (r2.equals("php") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0241, code lost:
    
        if (r2.equals("ost") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0044, code lost:
    
        if (r2.equals("xlsx") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x024b, code lost:
    
        if (r2.equals("ogg") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0255, code lost:
    
        if (r2.equals("obj") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x025f, code lost:
    
        if (r2.equals("msi") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0269, code lost:
    
        if (r2.equals("msg") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0273, code lost:
    
        if (r2.equals("mov") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x027d, code lost:
    
        if (r2.equals("mp4") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0287, code lost:
    
        if (r2.equals("mp3") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0291, code lost:
    
        if (r2.equals("mkv") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x029b, code lost:
    
        if (r2.equals("max") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x02a5, code lost:
    
        if (r2.equals("m4v") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
    
        if (r2.equals("webp") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x02af, code lost:
    
        if (r2.equals("m4a") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x02b9, code lost:
    
        if (r2.equals("jpg") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x02c3, code lost:
    
        if (r2.equals("iso") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x02cd, code lost:
    
        if (r2.equals("ico") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x02d7, code lost:
    
        if (r2.equals("htm") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x02e1, code lost:
    
        if (r2.equals("hpp") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x02f9, code lost:
    
        if (r2.equals(com.bykv.p828vk.component.ttvideo.LiveConfigKey.FLV) == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0303, code lost:
    
        if (r2.equals("fbx") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        if (r2.equals("webm") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x030d, code lost:
    
        if (r2.equals("exe") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0317, code lost:
    
        if (r2.equals("eml") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0325, code lost:
    
        if (r2.equals("doc") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x0333, code lost:
    
        if (r2.equals("dmg") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x033d, code lost:
    
        if (r2.equals("deb") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x034b, code lost:
    
        if (r2.equals("dae") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0355, code lost:
    
        if (r2.equals("css") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x035f, code lost:
    
        if (r2.equals("cpp") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x0369, code lost:
    
        if (r2.equals("cmd") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0065, code lost:
    
        if (r2.equals("vssx") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x0373, code lost:
    
        if (r2.equals("cab") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x037d, code lost:
    
        if (r2.equals("bz2") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x0387, code lost:
    
        if (r2.equals("bmp") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0395, code lost:
    
        if (r2.equals("bat") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x039f, code lost:
    
        if (r2.equals("azw") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x03ad, code lost:
    
        if (r2.equals("avi") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x03b7, code lost:
    
        if (r2.equals("c4d") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x03cf, code lost:
    
        if (r2.equals("aac") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (r2.equals("vsdx") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x03dd, code lost:
    
        if (r2.equals("3gp") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x03eb, code lost:
    
        if (r2.equals("3ds") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x03f6, code lost:
    
        if (r2.equals("xz") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0401, code lost:
    
        if (r2.equals(com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting.TIME_DISPLAY_SETTING) == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x040c, code lost:
    
        if (r2.equals("sh") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x0417, code lost:
    
        if (r2.equals("rs") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x0421, code lost:
    
        if (r2.equals("rb") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x042b, code lost:
    
        if (r2.equals("py") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0435, code lost:
    
        if (r2.equals(com.bykv.p828vk.component.ttvideo.LiveConfigKey.MEDIUM) == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007b, code lost:
    
        if (r2.equals("vsdm") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0443, code lost:
    
        if (r2.equals("mb") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x044c, code lost:
    
        if (r2.equals("ma") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x0458, code lost:
    
        if (r2.equals("kt") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x0461, code lost:
    
        if (r2.equals("js") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x046a, code lost:
    
        if (r2.equals("gz") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x0473, code lost:
    
        if (r2.equals(com.taobao.android.weex_framework.common.MUSConstants.ReturnTypes.f71281GO) == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x047c, code lost:
    
        if (r2.equals("7z") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x0488, code lost:
    
        if (r2.equals(com.baidu.mobads.sdk.api.IAdInterListener.AdReqParam.HEIGHT) == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x0491, code lost:
    
        if (r2.equals("c") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0086, code lost:
    
        if (r2.equals("tiff") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x049e, code lost:
    
        if (r2.equals("webloc") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x04a5, code lost:
    
        return com.tmall.campus.utils.R$drawable.ic_file_link;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:?, code lost:
    
        return com.tmall.campus.utils.R$drawable.ic_file_excel;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:?, code lost:
    
        return com.tmall.campus.utils.R$drawable.ic_file_visio;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:?, code lost:
    
        return com.tmall.campus.utils.R$drawable.ic_file_ppt;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:?, code lost:
    
        return com.tmall.campus.utils.R$drawable.ic_file_outlook;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:?, code lost:
    
        return com.tmall.campus.utils.R$drawable.ic_file_word;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:?, code lost:
    
        return com.tmall.campus.utils.R$drawable.ic_file_exe;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:?, code lost:
    
        return com.tmall.campus.utils.R$drawable.ic_file_pic;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:?, code lost:
    
        return com.tmall.campus.utils.R$drawable.ic_file_epub;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:?, code lost:
    
        return com.tmall.campus.utils.R$drawable.ic_file_audio;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:?, code lost:
    
        return com.tmall.campus.utils.R$drawable.ic_file_video;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:?, code lost:
    
        return com.tmall.campus.utils.R$drawable.ic_file_markdown;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:?, code lost:
    
        return com.tmall.campus.utils.R$drawable.ic_file_3d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:?, code lost:
    
        return com.tmall.campus.utils.R$drawable.ic_file_zip;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:?, code lost:
    
        return com.tmall.campus.utils.R$drawable.ic_file_code;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0091, code lost:
    
        if (r2.equals("rmvb") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009b, code lost:
    
        if (r2.equals("pptx") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a5, code lost:
    
        if (r2.equals("mobi") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00af, code lost:
    
        if (r2.equals("json") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b9, code lost:
    
        if (r2.equals("jpeg") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c3, code lost:
    
        if (r2.equals(com.p1574uc.crashsdk.export.LogType.JAVA_TYPE) == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00cd, code lost:
    
        if (r2.equals(com.baidu.mobads.sdk.internal.C5688a.f20924f) == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d7, code lost:
    
        if (r2.equals("heic") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00e1, code lost:
    
        if (r2.equals("flac") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00eb, code lost:
    
        if (r2.equals("epub") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f5, code lost:
    
        if (r2.equals("docx") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00ff, code lost:
    
        if (r2.equals("azw3") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.equals("markdown") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0109, code lost:
    
        if (r2.equals("avif") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0114, code lost:
    
        if (r2.equals(com.taobao.android.weex_ability.modules.WeexZipModule.NAME) == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x011f, code lost:
    
        if (r2.equals("xml") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x012a, code lost:
    
        if (r2.equals("xls") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0139, code lost:
    
        if (r2.equals("wmv") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0144, code lost:
    
        if (r2.equals("wma") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x014f, code lost:
    
        if (r2.equals("wav") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x015a, code lost:
    
        if (r2.equals("vst") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0165, code lost:
    
        if (r2.equals("vss") == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002f, code lost:
    
        if (r2.equals("swift") == false) goto L341;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int getFileTypeIcon(@NotNull String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        String lowerCase = getFileExtension(fileName).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -791795860:
                break;
            case 99:
                break;
            case 104:
                break;
            case 1827:
                break;
            case 3304:
                break;
            case 3315:
                break;
            case 3401:
                break;
            case 3433:
                break;
            case 3476:
                break;
            case 3477:
                break;
            case 3479:
                break;
            case 3593:
                break;
            case 3632:
                break;
            case 3649:
                break;
            case 3669:
                break;
            case 3711:
                break;
            case 3842:
                break;
            case 52226:
                break;
            case 52316:
                break;
            case 96323:
                break;
            case 96796:
                if (lowerCase.equals("apk")) {
                    return R$drawable.ic_file_apk;
                }
                return R$drawable.ic_file_unknown;
            case 96851:
                break;
            case 96980:
                break;
            case 97118:
                break;
            case 97301:
                break;
            case 97669:
                break;
            case 98010:
                break;
            case 98244:
                break;
            case 98618:
                break;
            case 98723:
                break;
            case 98819:
                break;
            case 99208:
                break;
            case 99329:
                break;
            case 99582:
                break;
            case 99640:
                break;
            case 100548:
                break;
            case 100882:
                break;
            case 101180:
                break;
            case 101488:
                break;
            case 102340:
                if (lowerCase.equals("gif")) {
                    return R$drawable.ic_file_gif;
                }
                return R$drawable.ic_file_unknown;
            case 103528:
                break;
            case 103649:
                break;
            case 104085:
                break;
            case 104581:
                break;
            case 105441:
                break;
            case 106458:
                break;
            case 106479:
                break;
            case 107876:
                break;
            case 108184:
                break;
            case 108272:
                break;
            case 108273:
                break;
            case 108308:
                break;
            case 108417:
                break;
            case 108419:
                break;
            case 109815:
                break;
            case 109967:
                break;
            case 110352:
                break;
            case 110834:
                if (lowerCase.equals(C4492b.f10576b)) {
                    return R$drawable.ic_file_pdf;
                }
                return R$drawable.ic_file_unknown;
            case 110968:
                break;
            case 111101:
                break;
            case 111145:
                break;
            case 111220:
                break;
            case 111246:
                break;
            case 111313:
                break;
            case 112675:
                break;
            case 113135:
                break;
            case 113252:
                if (lowerCase.equals("rtf")) {
                    return R$drawable.ic_file_rtf;
                }
                return R$drawable.ic_file_unknown;
            case 114126:
                break;
            case 114219:
                break;
            case 114276:
                break;
            case 114597:
                break;
            case 114833:
                break;
            case 115312:
                if (lowerCase.equals("txt")) {
                    return R$drawable.ic_file_txt;
                }
                return R$drawable.ic_file_unknown;
            case 116079:
                break;
            case 117063:
                break;
            case 117078:
                break;
            case 117079:
                break;
            case 117484:
                break;
            case 117835:
                break;
            case 117856:
                break;
            case 118783:
                break;
            case 118807:
                break;
            case 120609:
                break;
            case 3006482:
                break;
            case 3010709:
                break;
            case 3088960:
                break;
            case 3120248:
                break;
            case 3145576:
                break;
            case 3198679:
                break;
            case 3213227:
                break;
            case 3254818:
                break;
            case 3268712:
                break;
            case 3271912:
                break;
            case 3357033:
                break;
            case 3447940:
                break;
            case 3504679:
                break;
            case 3559925:
                break;
            case 3629062:
                break;
            case 3629073:
                break;
            case 3629538:
                break;
            case 3645337:
                break;
            case 3645340:
                break;
            case 3682393:
                break;
            case 93823057:
                break;
            case 109854227:
                break;
            case 246938863:
                break;
            default:
                return R$drawable.ic_file_unknown;
        }
    }

    public final String getFileExtension(String fileName) {
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) fileName, '.', 0, false, 6, (Object) null);
        if (iLastIndexOf$default > 0 && iLastIndexOf$default < fileName.length() - 1) {
            String strSubstring = fileName.substring(iLastIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return "";
    }
}
