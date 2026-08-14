package com.byazt.p467jr;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.byazt.hel.C8119vf;
import com.byazt.hqs.C8151vf;
import com.byazt.p291bw.C7303vf;
import com.byazt.p305cl.C7407vf;
import com.byazt.p321de.C7494fo;
import com.byazt.p321de.C7496i;
import com.byazt.p483kk.C8651a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p523mj.AbstractC8949a;
import com.byazt.p562oh.C9289dt;
import com.byazt.p562oh.C9291t;
import com.byazt.p594pu.C9527vf;
import com.byazt.p617qv.InterfaceC9671dt;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p687tv.C10157a;
import com.byazt.p687tv.C10158vf;
import com.byazt.p786yd.C10886w;
import com.byazt.p801yy.C11025t;
import com.byazt.p813zj.C11071vf;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.jr.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 509, 71})
public class C8557dt extends AbstractC8565y {
    public C8557dt(AbstractC8949a abstractC8949a, Function<SparseArray<Object>, Object> function) {
        super(abstractC8949a, function);
        if (function != null) {
            function.apply(C9289dt.m43885vf().m43888vf(8127).m43890vf(Void.class).m43889vf(8034, this).m43887a());
            m39442vf();
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m39442vf() {
        PluginValueSet pluginValueSetM43897a = C9291t.m43897a(((AbstractC8562t) this).f37719g);
        if (pluginValueSetM43897a != null) {
            Map<String, Object> map = (Map) pluginValueSetM43897a.objectValue(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p, Map.class);
            String strStringValue = pluginValueSetM43897a.stringValue(8045);
            String strStringValue2 = pluginValueSetM43897a.stringValue(8046);
            String strStringValue3 = pluginValueSetM43897a.stringValue(8048);
            String strStringValue4 = pluginValueSetM43897a.stringValue(8049);
            String strStringValue5 = pluginValueSetM43897a.stringValue(8050);
            int iIntValue = pluginValueSetM43897a.intValue(8051);
            int iIntValue2 = pluginValueSetM43897a.intValue(8052);
            List<String> list = (List) pluginValueSetM43897a.objectValue(8053, List.class);
            String strStringValue6 = pluginValueSetM43897a.stringValue(8054);
            double dDoubleValue = pluginValueSetM43897a.doubleValue(8016);
            boolean zBooleanValue = pluginValueSetM43897a.booleanValue(8033);
            int iIntValue3 = pluginValueSetM43897a.intValue(8060);
            String strStringValue7 = pluginValueSetM43897a.stringValue(8061);
            double dDoubleValue2 = pluginValueSetM43897a.doubleValue(8082);
            int iIntValue4 = pluginValueSetM43897a.intValue(8420);
            int iIntValue5 = pluginValueSetM43897a.intValue(8421);
            int iIntValue6 = pluginValueSetM43897a.intValue(8059);
            Function function = (Function) pluginValueSetM43897a.objectValue(8315, Function.class);
            if (dDoubleValue > 0.0d) {
                setCpm(dDoubleValue);
            }
            setMediaExtraInfo(map);
            setTitle(strStringValue);
            setAdDescription(strStringValue2);
            setIconUrl(strStringValue3);
            setImageUrl(strStringValue5);
            setImageWidth(iIntValue2);
            setImageHeight(iIntValue);
            setActionText(strStringValue7);
            setPackageName(strStringValue6);
            setVideoWidth(iIntValue4);
            setVideoHeight(iIntValue5);
            setRating(dDoubleValue2);
            setImages(list);
            setSource(strStringValue4);
            setExpressAd(zBooleanValue);
            setImageMode(iIntValue3);
            setInteractionType(iIntValue6);
            if (function != null) {
                C10158vf c10158vf = new C10158vf(function);
                setAppName(c10158vf.m32076t());
                setAuthorName(c10158vf.m32068dt());
                setPackageSizeBytes(c10158vf.m32072i());
                setPermissionsUrl(c10158vf.m32082w());
                setPrivacyAgreement(c10158vf.m32084y());
                setVersionName(c10158vf.m32071g());
                setPermissionsMap(c10158vf.m32074mj());
                setFunctionDescUrl(c10158vf.m32065a());
                setRegUrl(c10158vf.m32078vf());
            }
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public AbstractC9904mj getDislikeDialog(Activity activity) {
        if (((AbstractC8562t) this).f37719g == null) {
            return null;
        }
        Object objApply = ((AbstractC8562t) this).f37719g.apply(C9289dt.m43885vf().m43888vf(6072).m43890vf(Object.class).m43889vf(20033, activity).m43887a());
        if (objApply == null) {
            return null;
        }
        final C10886w c10886w = new C10886w(C11025t.m53818vf(objApply));
        return new AbstractC9904mj() { // from class: com.byazt.jr.dt.1
            @Override // com.byazt.p649se.AbstractC9904mj
            public boolean isShow() {
                return false;
            }

            @Override // com.byazt.p649se.AbstractC9904mj
            public void resetDislikeStatus() {
            }

            @Override // com.byazt.p649se.AbstractC9904mj
            public void setDislikeSource(String str) {
            }

            @Override // com.byazt.p649se.AbstractC9904mj
            public void showDislikeDialog() {
                c10886w.m53110vf();
            }

            @Override // com.byazt.p649se.AbstractC9904mj
            public void setDislikeInteractionCallback(C8151vf c8151vf) {
                c10886w.m53111vf(new C10157a(c8151vf));
            }
        };
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void dislikeClick(String str, Map<String, Object> map) {
        if (((AbstractC8562t) this).f37719g != null) {
            ((AbstractC8562t) this).f37719g.apply(C9289dt.m43885vf().m43888vf(8194).m43890vf(Void.class).m43889vf(8036, str).m43889vf(8075, map).m43887a());
        }
    }

    @Override // com.byazt.p467jr.AbstractC8562t
    public void receiveBidResult(boolean z, double d, int i, Map<String, Object> map) {
        super.receiveBidResult(z, d, i, map);
        if (((AbstractC8562t) this).f37719g != null) {
            ((AbstractC8562t) this).f37719g.apply(C9289dt.m43885vf().m43888vf(8225).m43890vf(Void.class).m43889vf(8406, Boolean.valueOf(z)).m43889vf(8407, Double.valueOf(d)).m43889vf(8408, Integer.valueOf(i)).m43889vf(8075, map).m43887a());
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public View getAdView() {
        if (((AbstractC8562t) this).f37719g != null) {
            Object objApply = ((AbstractC8562t) this).f37719g.apply(C9289dt.m43885vf().m43888vf(6081).m43890vf(View.class).m43887a());
            if (objApply instanceof View) {
                return (View) objApply;
            }
            return null;
        }
        return super.getAdView();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public View getVideoView() {
        if (((AbstractC8562t) this).f37719g != null) {
            Object objApply = ((AbstractC8562t) this).f37719g.apply(C9289dt.m43885vf().m43888vf(6164).m43890vf(View.class).m43887a());
            if (objApply instanceof View) {
                return (View) objApply;
            }
            return null;
        }
        return super.getVideoView();
    }

    @Override // com.byazt.p467jr.AbstractC8565y
    public void register(@NonNull Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, C7494fo c7494fo) {
        if (((AbstractC8562t) this).f37719g != null) {
            ((AbstractC8562t) this).f37719g.apply(C9289dt.m43885vf().m43888vf(8159).m43890vf(Void.class).m43889vf(20033, activity).m43889vf(8067, viewGroup).m43889vf(8068, list).m43889vf(8069, list2).m43889vf(8070, list3).m43889vf(8071, C7494fo.m32043vf(c7494fo)).m43887a());
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public C7496i getGMNativeCustomVideoReporter() {
        if (((AbstractC8562t) this).f37719g != null) {
            Object objApply = ((AbstractC8562t) this).f37719g.apply(C9289dt.m43885vf().m43888vf(8320).m43890vf(Function.class).m43887a());
            if (objApply instanceof Function) {
                return C9527vf.m45664vf((Function) objApply);
            }
        }
        return super.getGMNativeCustomVideoReporter();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public boolean hasDislike() {
        if (((AbstractC8562t) this).f37719g != null) {
            Object objApply = ((AbstractC8562t) this).f37719g.apply(C9289dt.m43885vf().m43888vf(8135).m43890vf(Boolean.class).m43887a());
            return (objApply instanceof Boolean) && ((Boolean) objApply).booleanValue();
        }
        return super.hasDislike();
    }

    @Override // com.byazt.p467jr.AbstractC8562t, com.byazt.p709ux.AbstractC10288t
    public void onPause() {
        if (((AbstractC8562t) this).f37719g != null) {
            ((AbstractC8562t) this).f37719g.apply(C9289dt.m43885vf().m43888vf(8149).m43890vf(Void.class).m43887a());
        }
    }

    @Override // com.byazt.p467jr.AbstractC8562t, com.byazt.p709ux.AbstractC10288t
    public void onResume() {
        if (((AbstractC8562t) this).f37719g != null) {
            ((AbstractC8562t) this).f37719g.apply(C9289dt.m43885vf().m43888vf(8148).m43890vf(Void.class).m43887a());
        }
    }

    @Override // com.byazt.p467jr.AbstractC8562t, com.byazt.p709ux.AbstractC10288t
    public void onDestroy() {
        if (((AbstractC8562t) this).f37719g != null) {
            ((AbstractC8562t) this).f37719g.apply(C9289dt.m43885vf().m43888vf(8109).m43890vf(Void.class).m43887a());
        }
    }

    @Override // com.byazt.p467jr.AbstractC8562t, com.byazt.p709ux.AbstractC10288t
    public Integer isReadyStatus() {
        if (((AbstractC8562t) this).f37719g != null) {
            Integer numM36515vf = C8119vf.m36515vf(((AbstractC8562t) this).f37719g.apply(C9289dt.m43885vf().m43888vf(8121).m43889vf(20068, 1).m43890vf(Object.class).m43887a()));
            if (numM36515vf != null) {
                return numM36515vf;
            }
        }
        return 1;
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public String getVideoUrl() {
        if (((AbstractC8562t) this).f37719g != null) {
            Object objApply = ((AbstractC8562t) this).f37719g.apply(C9289dt.m43885vf().m43888vf(8228).m43890vf(String.class).m43887a());
            if (objApply instanceof String) {
                return objApply.toString();
            }
            return null;
        }
        return super.getVideoUrl();
    }

    public void callNativeRenderFail(View view, String str, int i) {
        if (getGMDrawAdListener() instanceof InterfaceC9671dt) {
            try {
                ((InterfaceC9671dt) getGMDrawAdListener()).mo33337vf(view, str, i);
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    public void callNativeRenderSuccess(float f, float f2) {
        if (getGMDrawAdListener() instanceof InterfaceC9671dt) {
            try {
                ((InterfaceC9671dt) getGMDrawAdListener()).mo33335vf(f, f2);
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    public void callNativeAdClick() {
        checkClick(new InterfaceC8563vf() { // from class: com.byazt.jr.dt.2
            @Override // com.byazt.p467jr.InterfaceC8563vf
            /* JADX INFO: renamed from: vf */
            public void mo39443vf() {
                if (C8557dt.this.getGMDrawAdListener() != null) {
                    C8557dt.this.getGMDrawAdListener().mo33336vf(null);
                }
            }
        });
    }

    public void callNativeAdShow() {
        checkShow(new InterfaceC8563vf() { // from class: com.byazt.jr.dt.3
            @Override // com.byazt.p467jr.InterfaceC8563vf
            /* JADX INFO: renamed from: vf */
            public void mo39443vf() {
                if (C8557dt.this.getGMDrawAdListener() != null) {
                    C8557dt.this.getGMDrawAdListener().mo33334vf();
                }
            }
        });
    }

    public void callNativeVideoStart() {
        if (getGMVideoListener() != null) {
            getGMVideoListener().mo32088a();
        }
    }

    public void callNativeVideoPause() {
        if (getGMVideoListener() != null) {
            getGMVideoListener().mo32091t();
        }
    }

    public void callNativeVideoResume() {
        if (getGMVideoListener() != null) {
            getGMVideoListener().mo32089dt();
        }
    }

    public void callNativeVideoCompleted() {
        if (getGMVideoListener() != null) {
            getGMVideoListener().mo32090i();
        }
    }

    public void callNativeVideoError(C7407vf c7407vf) {
        if (getGMVideoListener() != null) {
            getGMVideoListener().mo32094vf(new C7303vf(49012, C7303vf.m30599vf(49012), c7407vf == null ? -1 : c7407vf.m31189vf(), c7407vf == null ? "" : c7407vf.m31188a()));
        }
    }

    public void callNativeVideoProgressUpdate(long j, long j2) {
        if (getGMVideoListener() != null) {
            getGMVideoListener().mo32093vf(j, j2);
        }
    }

    public void callNativeOnIdle() {
        if (getGMAdAppDownloadListener() != null) {
            getGMAdAppDownloadListener().mo27523vf();
        }
    }

    public void callNativeOnDownloadActive(long j, long j2, String str, String str2) {
        if (getGMAdAppDownloadListener() != null) {
            getGMAdAppDownloadListener().mo27524vf(j, j2, -1, 1, str, str2);
        }
    }

    public void callNativeOnDownloadPaused(long j, long j2, String str, String str2) {
        if (getGMAdAppDownloadListener() != null) {
            getGMAdAppDownloadListener().mo27525vf(j, j2, str, str2);
        }
    }

    public void callNativeOnDownloadFailed(long j, long j2, String str, String str2) {
        if (getGMAdAppDownloadListener() != null) {
            getGMAdAppDownloadListener().mo27522a(j, j2, str, str2);
        }
    }

    public void callNativeOnDownloadFinished(long j, String str, String str2) {
        if (getGMAdAppDownloadListener() != null) {
            getGMAdAppDownloadListener().mo27526vf(j, str, str2);
        }
    }

    public void callNativeOnInstalled(String str, String str2) {
        if (getGMAdAppDownloadListener() != null) {
            getGMAdAppDownloadListener().mo27527vf(str, str2);
        }
    }

    public void callNativeDislikeShow() {
        if (getDislikeCallback() != null) {
            getDislikeCallback().mo31608vf();
        }
    }

    public void callNativeDislikeCancel() {
        if (getDislikeCallback() != null) {
            getDislikeCallback().mo31607a();
        }
    }

    public void callNativeDislikeSelected(int i, String str) {
        AbstractC8949a abstractC8949a = ((AbstractC8562t) this).f37720y;
        if (abstractC8949a != null) {
            abstractC8949a.nativeDislikeClick(this, str);
        }
        if (getDislikeCallback() != null) {
            getDislikeCallback().mo31585vf(i, str, false);
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t, com.byazt.ezw.AbstractC7729dt
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 8134) {
            int iIntValue = pluginValueSet.intValue(8014);
            String strStringValue = pluginValueSet.stringValue(8015);
            View view = (View) pluginValueSet.objectValue(8042, View.class);
            C8651a.m40000a(MediationConstant.TAG, "Adn custom draw ad : callNativeRenderFail code:" + iIntValue + " msg:" + strStringValue + " view" + view);
            callNativeRenderFail(view, strStringValue, iIntValue);
        } else if (i == 8133) {
            float fFloatValue = pluginValueSet.floatValue(8040);
            float fFloatValue2 = pluginValueSet.floatValue(8041);
            C8651a.m40000a(MediationConstant.TAG, "Adn custom draw ad : callNativeRenderSuccess width:" + fFloatValue + " height:" + fFloatValue2);
            callNativeRenderSuccess(fFloatValue, fFloatValue2);
        } else if (i == 8130) {
            C8651a.m40000a(MediationConstant.TAG, "Adn custom draw ad : callNativeAdClick");
            callNativeAdClick();
        } else if (i == 8113) {
            C8651a.m40000a(MediationConstant.TAG, "Adn custom draw ad : callNativeAdShow");
            callNativeAdShow();
        } else if (i == 8145) {
            C8651a.m40000a(MediationConstant.TAG, "Adn custom draw ad : callNativeVideoStart");
            callNativeVideoStart();
        } else if (i == 8146) {
            C8651a.m40000a(MediationConstant.TAG, "Adn custom draw ad : callNativeVideoPause");
            callNativeVideoPause();
        } else if (i == 8150) {
            C8651a.m40000a(MediationConstant.TAG, "Adn custom draw ad : callNativeVideoResume");
            callNativeVideoResume();
        } else if (i == 8118) {
            C8651a.m40000a(MediationConstant.TAG, "Adn custom draw ad : callNativeVideoCompleted");
            callNativeVideoCompleted();
        } else if (i == 8117) {
            int iIntValue2 = pluginValueSet.intValue(8014);
            String strStringValue2 = pluginValueSet.stringValue(8015);
            C8651a.m40000a(MediationConstant.TAG, "Adn custom draw ad : callNativeVideoError code:" + iIntValue2 + " msg:" + strStringValue2);
            callNativeVideoError(new C7407vf(iIntValue2, strStringValue2));
        } else if (i == 8154) {
            long jLongValue = pluginValueSet.longValue(8072);
            long jLongValue2 = pluginValueSet.longValue(8073);
            C8651a.m40000a(MediationConstant.TAG, "Adn custom draw ad : callNativeVideoError current:" + jLongValue + " duration:" + jLongValue2);
            callNativeVideoProgressUpdate(jLongValue, jLongValue2);
        } else if (i == 8152) {
            C8651a.m40000a(MediationConstant.TAG, "Adn custom draw ad : callNativeOnIdle");
            callNativeOnIdle();
        } else if (i == 8187) {
            long jLongValue3 = pluginValueSet.longValue(8062);
            long jLongValue4 = pluginValueSet.longValue(8063);
            pluginValueSet.intValue(8064);
            pluginValueSet.intValue(8065);
            C8651a.m40000a(MediationConstant.TAG, "Adn custom draw ad : callNativeOnDownloadActive totalBytes:" + jLongValue3 + " curlBytes:" + jLongValue4);
            callNativeOnDownloadActive(jLongValue3, jLongValue4, "", "");
        } else if (i == 8158) {
            long jLongValue5 = pluginValueSet.longValue(8062);
            long jLongValue6 = pluginValueSet.longValue(8063);
            String strStringValue3 = pluginValueSet.stringValue(8066);
            String strStringValue4 = pluginValueSet.stringValue(8056);
            C8651a.m40000a(MediationConstant.TAG, "Adn custom draw ad : callNativeOnDownloadPaused totalBytes:" + jLongValue5 + " curlBytes:" + jLongValue6 + " fileName:" + strStringValue3 + " appName:" + strStringValue4);
            callNativeOnDownloadPaused(jLongValue5, jLongValue6, strStringValue3, strStringValue4);
        } else if (i == 8157) {
            long jLongValue7 = pluginValueSet.longValue(8062);
            long jLongValue8 = pluginValueSet.longValue(8063);
            String strStringValue5 = pluginValueSet.stringValue(8066);
            String strStringValue6 = pluginValueSet.stringValue(8056);
            C8651a.m40000a(MediationConstant.TAG, "Adn custom draw ad : callNativeOnDownloadFailed totalBytes:" + jLongValue7 + " curlBytes:" + jLongValue8 + " fileName:" + strStringValue5 + " appName:" + strStringValue6);
            callNativeOnDownloadFailed(jLongValue7, jLongValue8, strStringValue5, strStringValue6);
        } else if (i == 8155) {
            long jLongValue9 = pluginValueSet.longValue(8062);
            String strStringValue7 = pluginValueSet.stringValue(8066);
            String strStringValue8 = pluginValueSet.stringValue(8056);
            C8651a.m40000a(MediationConstant.TAG, "Adn custom draw ad : callNativeOnDownloadFinished totalBytes:" + jLongValue9 + " fileName:" + strStringValue7 + " appName:" + strStringValue8);
            callNativeOnDownloadFinished(jLongValue9, strStringValue7, strStringValue8);
        } else if (i == 8156) {
            String strStringValue9 = pluginValueSet.stringValue(8066);
            String strStringValue10 = pluginValueSet.stringValue(8056);
            C8651a.m40000a(MediationConstant.TAG, "Adn custom draw ad : callNativeOnDownloadFinished  fileName:" + strStringValue9 + " appName:" + strStringValue10);
            callNativeOnInstalled(strStringValue9, strStringValue10);
        } else if (i == 8185) {
            C8651a.m40000a(MediationConstant.TAG, "Adn custom draw ad : callNativeDislikeShow");
            callNativeDislikeShow();
        } else if (i == 8184) {
            C8651a.m40000a(MediationConstant.TAG, "Adn custom draw ad : callNativeDislikeCancel");
            callNativeDislikeCancel();
        } else if (i != 6085) {
            if (i == 8110) {
                boolean zIsClientBiddingAd = isClientBiddingAd();
                C8651a.m40000a(MediationConstant.TAG, "Adn custom draw ad : isClientBiddingAd :".concat(String.valueOf(zIsClientBiddingAd)));
                return (T) Boolean.valueOf(zIsClientBiddingAd);
            }
            if (i == 8136) {
                boolean zIsServerBiddingAd = isServerBiddingAd();
                C8651a.m40000a(MediationConstant.TAG, "Adn custom draw ad : isServerBiddingAd :".concat(String.valueOf(zIsServerBiddingAd)));
                return (T) Boolean.valueOf(zIsServerBiddingAd);
            }
            if (i == 8160) {
                boolean zIsUseCustomVideo = isUseCustomVideo();
                C8651a.m40000a(MediationConstant.TAG, "Adn custom draw ad : isUseCustomVideo :".concat(String.valueOf(zIsUseCustomVideo)));
                return (T) Boolean.valueOf(zIsUseCustomVideo);
            }
            if (i == 8226) {
                int adNetworkSlotType = getAdNetworkSlotType();
                C8651a.m40000a(MediationConstant.TAG, "Adn custom draw ad : getBiddingType :".concat(String.valueOf(adNetworkSlotType)));
                return (T) Integer.valueOf(adNetworkSlotType);
            }
            if (i == 8132) {
                int iIntValue3 = pluginValueSet.intValue(8038);
                String strStringValue11 = pluginValueSet.stringValue(8039);
                C8651a.m40000a(MediationConstant.TAG, "Adn custom draw ad : callNativeDislikeSelected postion:" + iIntValue3 + " value:" + strStringValue11);
                callNativeDislikeSelected(iIntValue3, strStringValue11);
            }
        }
        return (T) C11071vf.m54014vf(cls);
    }
}
