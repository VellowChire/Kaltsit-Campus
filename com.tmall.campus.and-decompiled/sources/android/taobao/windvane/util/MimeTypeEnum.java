package android.taobao.windvane.util;

import com.alibaba.dingpaas.aim.AIMFileMimeType;
import com.baidu.mobads.sdk.internal.C5688a;

/* JADX INFO: loaded from: classes.dex */
public enum MimeTypeEnum {
    JS("js", "application/x-javascript"),
    CSS("css", "text/css"),
    JPG("jpg", "image/jpeg"),
    JPEG("jpep", "image/jpeg"),
    SVG("svg", "image/svg+xml"),
    PNG("png", "image/png"),
    WEBP("webp", AIMFileMimeType.MT_IMAGE_WEBP),
    GIF("gif", AIMFileMimeType.MT_IMAGE_GIF),
    HTM("htm", "text/html"),
    HTML(C5688a.f20924f, "text/html"),
    HEIC("heic", "image/heic");

    private String mimeType;
    private String suffix;

    MimeTypeEnum(String str, String str2) {
        this.suffix = str;
        this.mimeType = str2;
    }

    public String getSuffix() {
        return this.suffix;
    }

    public void setSuffix(String str) {
        this.suffix = str;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public void setMimeType(String str) {
        this.mimeType = str;
    }
}
