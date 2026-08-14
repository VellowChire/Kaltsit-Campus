package com.tmall.campus.p1499ui.enums;

import io.noties.markwon.html.jsoup.nodes.DocumentType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ShareChannalEnum.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/ui/enums/ShareChannalEnum;", "", "code", "", "channal", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getChannal", "()Ljava/lang/String;", "getCode", "()I", "WECHAT", "QQ", "LINKCOPY", DocumentType.SYSTEM_KEY, "WEIBO", "QRCODE", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ShareChannalEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ShareChannalEnum[] $VALUES;

    @NotNull
    private final String channal;
    private final int code;
    public static final ShareChannalEnum WECHAT = new ShareChannalEnum("WECHAT", 0, 1, "微信");

    /* JADX INFO: renamed from: QQ */
    public static final ShareChannalEnum f71532QQ = new ShareChannalEnum("QQ", 1, 2, "QQ");
    public static final ShareChannalEnum LINKCOPY = new ShareChannalEnum("LINKCOPY", 2, 3, "复制链接");
    public static final ShareChannalEnum SYSTEM = new ShareChannalEnum(DocumentType.SYSTEM_KEY, 3, 4, "系统分享");
    public static final ShareChannalEnum WEIBO = new ShareChannalEnum("WEIBO", 4, 5, "微博");
    public static final ShareChannalEnum QRCODE = new ShareChannalEnum("QRCODE", 5, 6, "二维码");

    private static final /* synthetic */ ShareChannalEnum[] $values() {
        return new ShareChannalEnum[]{WECHAT, f71532QQ, LINKCOPY, SYSTEM, WEIBO, QRCODE};
    }

    @NotNull
    public static EnumEntries<ShareChannalEnum> getEntries() {
        return $ENTRIES;
    }

    public static ShareChannalEnum valueOf(String str) {
        return (ShareChannalEnum) Enum.valueOf(ShareChannalEnum.class, str);
    }

    public static ShareChannalEnum[] values() {
        return (ShareChannalEnum[]) $VALUES.clone();
    }

    private ShareChannalEnum(String str, int i, int i2, String str2) {
        this.code = i2;
        this.channal = str2;
    }

    @NotNull
    public final String getChannal() {
        return this.channal;
    }

    public final int getCode() {
        return this.code;
    }

    static {
        ShareChannalEnum[] shareChannalEnumArr$values = $values();
        $VALUES = shareChannalEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(shareChannalEnumArr$values);
    }
}
