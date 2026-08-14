package com.taobao.android.abilityidl.ability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SharePannel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD, AnnotationTarget.FUNCTION, AnnotationTarget.CLASS, AnnotationTarget.TYPE})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface SharePannelShareTarget {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @NotNull
    public static final String alipay = "alipay";

    @NotNull
    public static final String contacts = "contacts";

    @NotNull
    public static final String copy = "copy";

    @NotNull
    public static final String dingtalk = "dingtalk";

    /* JADX INFO: renamed from: qq */
    @NotNull
    public static final String f71208qq = "qq";

    @NotNull
    public static final String sms = "sms";

    @NotNull
    public static final String taopassword = "taopassword";

    @NotNull
    public static final String tyq = "tyq";

    @NotNull
    public static final String weibo = "weibo";

    @NotNull
    public static final String wxfriend = "wxfriend";

    @NotNull
    public static final String wxminiapp = "wxminiapp";

    @NotNull
    public static final String wxtimeline = "wxtimeline";

    /* JADX INFO: compiled from: SharePannel.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String alipay = "alipay";

        @NotNull
        public static final String contacts = "contacts";

        @NotNull
        public static final String copy = "copy";

        @NotNull
        public static final String dingtalk = "dingtalk";

        /* JADX INFO: renamed from: qq */
        @NotNull
        public static final String f71209qq = "qq";

        @NotNull
        public static final String sms = "sms";

        @NotNull
        public static final String taopassword = "taopassword";

        @NotNull
        public static final String tyq = "tyq";

        @NotNull
        public static final String weibo = "weibo";

        @NotNull
        public static final String wxfriend = "wxfriend";

        @NotNull
        public static final String wxminiapp = "wxminiapp";

        @NotNull
        public static final String wxtimeline = "wxtimeline";

        private Companion() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Nullable
        public final String cast2Enum(@Nullable String str) {
            if (str != null) {
                switch (str.hashCode()) {
                    case -1838124510:
                        if (str.equals("wxtimeline")) {
                            return "wxtimeline";
                        }
                        break;
                    case -1716864963:
                        if (str.equals("taopassword")) {
                            return "taopassword";
                        }
                        break;
                    case -1414960566:
                        if (str.equals("alipay")) {
                            return "alipay";
                        }
                        break;
                    case -904024897:
                        if (str.equals("wxfriend")) {
                            return "wxfriend";
                        }
                        break;
                    case -590347159:
                        if (str.equals("wxminiapp")) {
                            return "wxminiapp";
                        }
                        break;
                    case -567451565:
                        if (str.equals("contacts")) {
                            return "contacts";
                        }
                        break;
                    case 3616:
                        if (str.equals("qq")) {
                            return "qq";
                        }
                        break;
                    case 114009:
                        if (str.equals("sms")) {
                            return "sms";
                        }
                        break;
                    case 115340:
                        if (str.equals("tyq")) {
                            return "tyq";
                        }
                        break;
                    case 3059573:
                        if (str.equals("copy")) {
                            return "copy";
                        }
                        break;
                    case 113011944:
                        if (str.equals("weibo")) {
                            return "weibo";
                        }
                        break;
                    case 133862058:
                        if (str.equals("dingtalk")) {
                            return "dingtalk";
                        }
                        break;
                }
            }
            return null;
        }
    }
}
