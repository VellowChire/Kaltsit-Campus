package com.kwad.components.p890ad.feed;

import android.content.Context;
import com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b;
import com.kwad.components.model.FeedType;
import com.kwad.components.p890ad.feed.widget.C13121f;
import com.kwad.components.p890ad.feed.widget.C13122g;
import com.kwad.components.p890ad.feed.widget.C13123h;
import com.kwad.components.p890ad.feed.widget.C13124i;
import com.kwad.components.p890ad.feed.widget.C13126k;
import com.kwad.components.p890ad.feed.widget.C13128m;
import com.kwad.components.p890ad.feed.widget.ViewOnClickListenerC13125j;
import com.kwad.components.p890ad.feed.widget.ViewOnClickListenerC13127l;
import com.kwad.components.p890ad.feed.widget.ViewOnClickListenerC13129n;
import com.kwad.components.p890ad.feed.widget.ViewOnClickListenerC13130o;
import com.kwad.components.p890ad.feed.widget.ViewOnClickListenerC13131p;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.components.ad.feed.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13108b {
    /* JADX INFO: renamed from: a */
    public static AbstractDialogInterfaceOnDismissListenerC14206b m59534a(Context context, FeedType feedType, int i) {
        if (feedType == FeedType.FEED_TYPE_TEXT_NEW) {
            if (i == 1 || i == 8) {
                return new C13126k(context);
            }
            return new ViewOnClickListenerC13125j(context);
        }
        if (i != 1) {
            if (i == 2) {
                return m59533a(context, feedType);
            }
            if (i == 3) {
                return m59536c(context, feedType);
            }
            if (i != 8) {
                C14994c.m68249e("KSFeedFactory", "getNewFeedView materialType is unknown");
                return null;
            }
        }
        return m59537d(context, feedType);
    }

    /* JADX INFO: renamed from: a */
    private static AbstractDialogInterfaceOnDismissListenerC14206b m59533a(Context context, FeedType feedType) {
        switch (AnonymousClass1.f55372hc[feedType.ordinal()]) {
            case 1:
                return new ViewOnClickListenerC13129n(context);
            case 2:
                return new ViewOnClickListenerC13125j(context);
            case 3:
                return new ViewOnClickListenerC13127l(context);
            case 4:
                return new ViewOnClickListenerC13130o(context);
            case 5:
                return new ViewOnClickListenerC13131p(context);
            case 6:
            case 7:
            case 8:
                return m59535b(context, feedType);
            case 9:
            case 10:
                C14994c.m68249e("KSFeedFactory", "getSingleImageView type is unknown:" + feedType);
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.feed.b$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: hc */
        static final /* synthetic */ int[] f55372hc;

        /* JADX INFO: renamed from: hd */
        static final /* synthetic */ int[] f55373hd;

        static {
            int[] iArr = new int[FeedType.FeedDefaultType.values().length];
            f55373hd = iArr;
            try {
                iArr[FeedType.FeedDefaultType.FEED_VERTICAL_ORIGIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55373hd[FeedType.FeedDefaultType.FEED_VERTICAL_NOVEL_DEFAULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f55373hd[FeedType.FeedDefaultType.FEED_VERTICAL_BISERIAL_DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[FeedType.values().length];
            f55372hc = iArr2;
            try {
                iArr2[FeedType.FEED_TYPE_TEXT_IMMERSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f55372hc[FeedType.FEED_TYPE_TEXT_ABOVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f55372hc[FeedType.FEED_TYPE_TEXT_BELOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f55372hc[FeedType.FEED_TYPE_TEXT_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f55372hc[FeedType.FEED_TYPE_TEXT_RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f55372hc[FeedType.FEED_TYPE_VERTICAL_ORIGIN.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f55372hc[FeedType.FEED_TYPE_VERTICAL_NOVEL.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f55372hc[FeedType.FEED_TYPE_VERTICAL_BISERIAL.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f55372hc[FeedType.FEED_TYPE_TEXT_ABOVE_GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f55372hc[FeedType.FEED_TYPE_UNKNOWN.ordinal()] = 10;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static AbstractDialogInterfaceOnDismissListenerC14206b m59535b(Context context, FeedType feedType) {
        FeedType.FeedDefaultType feedDefaultType = feedType.getFeedDefaultType();
        int i = AnonymousClass1.f55373hd[feedDefaultType.ordinal()];
        if (i == 1) {
            return new ViewOnClickListenerC13125j(context);
        }
        if (i == 2) {
            return new C13123h(context);
        }
        if (i == 3) {
            return new C13121f(context);
        }
        C14994c.m68249e("KSFeedFactory", "buildVerticalImageView subType is unknown:" + feedDefaultType);
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static AbstractDialogInterfaceOnDismissListenerC14206b m59536c(Context context, FeedType feedType) {
        int i = AnonymousClass1.f55372hc[feedType.ordinal()];
        if (i == 1) {
            return new ViewOnClickListenerC13129n(context);
        }
        if (i == 2) {
            return new ViewOnClickListenerC13125j(context);
        }
        if (i == 3) {
            return new ViewOnClickListenerC13127l(context);
        }
        if (i == 4) {
            return new ViewOnClickListenerC13130o(context);
        }
        if (i == 5) {
            return new ViewOnClickListenerC13131p(context);
        }
        if (i == 9) {
            return new ViewOnClickListenerC13127l(context);
        }
        if (i != 10) {
            return null;
        }
        C14994c.m68249e("KSFeedFactory", "getVideoView type is unknown" + feedType);
        return null;
    }

    /* JADX INFO: renamed from: d */
    private static AbstractDialogInterfaceOnDismissListenerC14206b m59537d(Context context, FeedType feedType) {
        int i = AnonymousClass1.f55372hc[feedType.ordinal()];
        if (i == 1 || i == 2) {
            return new C13126k(context);
        }
        if (i == 3) {
            return new C13128m(context);
        }
        if (i == 6 || i == 7 || i == 8) {
            return m59538e(context, feedType);
        }
        C14994c.m68249e("KSFeedFactory", "getVideoView type is unknown:" + feedType);
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static AbstractDialogInterfaceOnDismissListenerC14206b m59538e(Context context, FeedType feedType) {
        FeedType.FeedDefaultType feedDefaultType = feedType.getFeedDefaultType();
        int i = AnonymousClass1.f55373hd[feedDefaultType.ordinal()];
        if (i == 1) {
            return new C13126k(context);
        }
        if (i == 2) {
            return new C13124i(context);
        }
        if (i == 3) {
            return new C13122g(context);
        }
        C14994c.m68249e("KSFeedFactory", "buildVerticalVideoView defaultType is unknown:" + feedDefaultType.getDefaultType());
        return null;
    }
}
