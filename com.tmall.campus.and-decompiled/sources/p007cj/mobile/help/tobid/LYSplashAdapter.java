package p007cj.mobile.help.tobid;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.windmill.sdk.base.WMAdapterError;
import com.windmill.sdk.custom.WMCustomSplashAdapter;
import com.windmill.sdk.models.BidPrice;
import java.util.Map;
import p007cj.mobile.CJSplash;
import p007cj.mobile.listener.CJSplashListener;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.Utils;

/* JADX INFO: loaded from: classes.dex */
public class LYSplashAdapter extends WMCustomSplashAdapter {
    public CJSplash splash = new CJSplash();

    public void destroyAd() {
        this.splash.destroy();
    }

    public boolean isReady() {
        return this.splash.isValid();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [cj.mobile.CJSplash] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void loadAd(Context context, ViewGroup viewGroup, Map<String, Object> map, Map<String, Object> map2) {
        ?? r10;
        int i;
        int i2;
        ?? r3;
        String string = map2.get("placementId").toString();
        int iDpToPx = 0;
        int height = 0;
        iDpToPx = 0;
        try {
            try {
            } catch (Exception unused) {
                i = iDpToPx == true ? 1 : 0;
                r10 = iDpToPx;
            }
        } catch (Exception unused2) {
            int i3 = iDpToPx;
            r10 = viewGroup;
            i = i3 == true ? 1 : 0;
        }
        if (viewGroup != 0) {
            int width = viewGroup.getWidth();
            try {
                height = viewGroup.getHeight();
                if (width == 0 || height == 0) {
                    i2 = height;
                    r3 = width;
                } else {
                    viewGroup = Utils.dpToPx(context, width);
                    iDpToPx = Utils.dpToPx(context, height);
                }
            } catch (Exception unused3) {
                i = height;
                r10 = width;
                i2 = i;
                r3 = r10;
            }
            this.splash.loadAd(context, string, r3, i2, new CJSplashListener() { // from class: cj.mobile.help.tobid.LYSplashAdapter.1
                @Override // p007cj.mobile.listener.CJSplashListener
                public void onClick() {
                    LYSplashAdapter.this.callSplashAdClick();
                }

                @Override // p007cj.mobile.listener.CJSplashListener
                public void onClose() {
                    LYSplashAdapter.this.callSplashAdClosed();
                }

                @Override // p007cj.mobile.listener.CJSplashListener
                public void onError(String str, String str2) {
                    LYSplashAdapter.this.callLoadFail(new WMAdapterError(10004, str2));
                }

                @Override // p007cj.mobile.listener.CJSplashListener
                public void onLoad() {
                    if (LYSplashAdapter.this.getBiddingType() == 1) {
                        LYSplashAdapter.this.callLoadBiddingSuccess(new BidPrice(LYSplashAdapter.this.splash.getEcpm() + "", BidPrice.CNY));
                    }
                    LYSplashAdapter.this.callLoadSuccess();
                }

                @Override // p007cj.mobile.listener.CJSplashListener
                public void onShow() {
                    LYSplashAdapter.this.callSplashAdShow();
                }
            });
        }
        viewGroup = Common.width;
        iDpToPx = Common.height;
        r3 = viewGroup;
        i2 = iDpToPx == true ? 1 : 0;
        this.splash.loadAd(context, string, r3, i2, new CJSplashListener() { // from class: cj.mobile.help.tobid.LYSplashAdapter.1
            @Override // p007cj.mobile.listener.CJSplashListener
            public void onClick() {
                LYSplashAdapter.this.callSplashAdClick();
            }

            @Override // p007cj.mobile.listener.CJSplashListener
            public void onClose() {
                LYSplashAdapter.this.callSplashAdClosed();
            }

            @Override // p007cj.mobile.listener.CJSplashListener
            public void onError(String str, String str2) {
                LYSplashAdapter.this.callLoadFail(new WMAdapterError(10004, str2));
            }

            @Override // p007cj.mobile.listener.CJSplashListener
            public void onLoad() {
                if (LYSplashAdapter.this.getBiddingType() == 1) {
                    LYSplashAdapter.this.callLoadBiddingSuccess(new BidPrice(LYSplashAdapter.this.splash.getEcpm() + "", BidPrice.CNY));
                }
                LYSplashAdapter.this.callLoadSuccess();
            }

            @Override // p007cj.mobile.listener.CJSplashListener
            public void onShow() {
                LYSplashAdapter.this.callSplashAdShow();
            }
        });
    }

    public void showAd(Activity activity, ViewGroup viewGroup, Map<String, Object> map) {
        this.splash.showAd(activity, viewGroup);
    }
}
