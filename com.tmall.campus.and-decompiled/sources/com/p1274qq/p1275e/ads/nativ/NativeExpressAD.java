package com.p1274qq.p1275e.ads.nativ;

import android.content.Context;
import android.text.TextUtils;
import com.p1274qq.p1275e.ads.NativeAbstractAD;
import com.p1274qq.p1275e.ads.cfg.VideoOption;
import com.p1274qq.p1275e.ads.rewardvideo.ServerSideVerificationOptions;
import com.p1274qq.p1275e.comm.adevent.ADEvent;
import com.p1274qq.p1275e.comm.adevent.ADListener;
import com.p1274qq.p1275e.comm.constants.LoadAdParams;
import com.p1274qq.p1275e.comm.listeners.ADRewardListener;
import com.p1274qq.p1275e.comm.listeners.NegativeFeedbackListener;
import com.p1274qq.p1275e.comm.p1276pi.IReward;
import com.p1274qq.p1275e.comm.p1276pi.NEADI;
import com.p1274qq.p1275e.comm.p1276pi.POFactory;
import com.p1274qq.p1275e.comm.util.AdErrorConvertor;
import com.p1274qq.p1275e.comm.util.GDTLogger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class NativeExpressAD extends NativeAbstractAD<NEADI> implements IReward {

    /* JADX INFO: renamed from: h */
    private volatile int f64694h;

    /* JADX INFO: renamed from: i */
    private volatile int f64695i;

    /* JADX INFO: renamed from: j */
    private List<Integer> f64696j = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: k */
    private VideoOption f64697k;

    /* JADX INFO: renamed from: l */
    private ADSize f64698l;

    /* JADX INFO: renamed from: m */
    private NativeExpressADListener f64699m;

    /* JADX INFO: renamed from: n */
    private final ADListenerAdapter f64700n;

    /* JADX INFO: renamed from: o */
    private LoadAdParams f64701o;

    /* JADX INFO: renamed from: p */
    private volatile ServerSideVerificationOptions f64702p;

    public static class ADListenerAdapter implements ADListener {

        /* JADX INFO: renamed from: a */
        private NativeExpressADListener f64703a;

        /* JADX INFO: renamed from: b */
        private NativeExpressMediaListener f64704b;

        /* JADX INFO: renamed from: c */
        private NegativeFeedbackListener f64705c;

        /* JADX INFO: renamed from: d */
        private ADRewardListener f64706d;

        public ADListenerAdapter(NativeExpressADListener nativeExpressADListener) {
            this.f64703a = nativeExpressADListener;
        }

        @Override // com.p1274qq.p1275e.comm.adevent.ADListener
        public void onADEvent(ADEvent aDEvent) {
            if (NativeExpressAD.m76158b(this.f64703a, aDEvent) || NativeExpressAD.m76159b(this.f64704b, aDEvent) || NativeExpressAD.m76161b(this.f64705c, aDEvent)) {
                return;
            }
            NativeExpressAD.m76160b(this.f64706d, aDEvent);
        }

        public void setAdRewardListener(ADRewardListener aDRewardListener) {
            this.f64706d = aDRewardListener;
        }

        public void setMediaListener(NativeExpressMediaListener nativeExpressMediaListener) {
            this.f64704b = nativeExpressMediaListener;
        }

        public void setNegativeFeedbackListener(NegativeFeedbackListener negativeFeedbackListener) {
            this.f64705c = negativeFeedbackListener;
        }

        public ADListenerAdapter(NativeExpressMediaListener nativeExpressMediaListener) {
            this.f64704b = nativeExpressMediaListener;
        }
    }

    public interface NativeExpressADListener extends NativeAbstractAD.BasicADListener {
        void onADClicked(NativeExpressADView nativeExpressADView);

        void onADClosed(NativeExpressADView nativeExpressADView);

        void onADExposure(NativeExpressADView nativeExpressADView);

        void onADLeftApplication(NativeExpressADView nativeExpressADView);

        void onADLoaded(List<NativeExpressADView> list);

        void onRenderFail(NativeExpressADView nativeExpressADView);

        void onRenderSuccess(NativeExpressADView nativeExpressADView);
    }

    public NativeExpressAD(Context context, ADSize aDSize, String str, NativeExpressADListener nativeExpressADListener) {
        this.f64699m = nativeExpressADListener;
        this.f64700n = new ADListenerAdapter(nativeExpressADListener);
        if (m76153a(aDSize)) {
            return;
        }
        m76117a(context, str);
    }

    @Override // com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public NEADI mo76115a(Context context, POFactory pOFactory, String str, String str2, String str3) {
        return pOFactory.getNativeExpressADDelegate(context, this.f64698l, str, str2, str3, this.f64700n);
    }

    public String getAdNetWorkName() {
        T t = this.f64599a;
        if (t != 0) {
            return ((NEADI) t).getAdNetWorkName();
        }
        m76120a("getAdNetWorkName");
        return null;
    }

    public void loadAD(int i) {
        loadAD(i, null);
    }

    public void setAdParams(LoadAdParams loadAdParams) {
        this.f64701o = loadAdParams;
    }

    public void setMaxVideoDuration(int i) {
        this.f64695i = i;
        if (this.f64695i > 0 && this.f64694h > this.f64695i) {
            GDTLogger.m76282e("maxVideoDuration 设置值非法，不得小于minVideoDuration");
        }
        T t = this.f64599a;
        if (t != 0) {
            ((NEADI) t).setMaxVideoDuration(this.f64695i);
        }
    }

    public void setMinVideoDuration(int i) {
        this.f64694h = i;
        if (this.f64695i > 0 && this.f64694h > this.f64695i) {
            GDTLogger.m76282e("minVideoDuration 设置值非法，不得大于maxVideoDuration");
        }
        T t = this.f64599a;
        if (t != 0) {
            ((NEADI) t).setMinVideoDuration(this.f64694h);
        }
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IReward
    public void setRewardListener(ADRewardListener aDRewardListener) {
        this.f64700n.setAdRewardListener(aDRewardListener);
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IReward
    public void setServerSideVerificationOptions(ServerSideVerificationOptions serverSideVerificationOptions) {
        this.f64702p = serverSideVerificationOptions;
        T t = this.f64599a;
        if (t != 0) {
            ((NEADI) t).setServerSideVerificationOptions(serverSideVerificationOptions);
        }
    }

    public void setVideoOption(VideoOption videoOption) {
        this.f64697k = videoOption;
        T t = this.f64599a;
        if (t == 0 || videoOption == null) {
            return;
        }
        ((NEADI) t).setVideoOption(videoOption);
    }

    public NativeExpressAD(Context context, ADSize aDSize, String str, NativeExpressADListener nativeExpressADListener, String str2) {
        this.f64699m = nativeExpressADListener;
        this.f64700n = new ADListenerAdapter(nativeExpressADListener);
        if (m76153a(aDSize)) {
            return;
        }
        m76118a(context, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static boolean m76158b(NativeExpressADListener nativeExpressADListener, ADEvent aDEvent) {
        if (nativeExpressADListener == null) {
            return false;
        }
        int type = aDEvent.getType();
        if (type == 100) {
            List<NativeExpressADView> list = (List) aDEvent.getParam(List.class);
            if (list == null) {
                return true;
            }
            nativeExpressADListener.onADLoaded(list);
            return true;
        }
        if (type == 101) {
            nativeExpressADListener.onNoAD(AdErrorConvertor.getAdError(aDEvent));
            return true;
        }
        if (type == 103) {
            NativeExpressADView nativeExpressADView = (NativeExpressADView) aDEvent.getParam(NativeExpressADView.class);
            if (nativeExpressADView == null) {
                return true;
            }
            nativeExpressADListener.onADExposure(nativeExpressADView);
            return true;
        }
        if (type == 303) {
            NativeExpressADView nativeExpressADView2 = (NativeExpressADView) aDEvent.getParam(NativeExpressADView.class);
            if (nativeExpressADView2 == null) {
                return true;
            }
            nativeExpressADListener.onADLeftApplication(nativeExpressADView2);
            return true;
        }
        if (type == 105) {
            NativeExpressADView nativeExpressADView3 = (NativeExpressADView) aDEvent.getParam(NativeExpressADView.class);
            if (nativeExpressADView3 == null) {
                return true;
            }
            nativeExpressADListener.onADClicked(nativeExpressADView3);
            return true;
        }
        if (type == 106) {
            NativeExpressADView nativeExpressADView4 = (NativeExpressADView) aDEvent.getParam(NativeExpressADView.class);
            if (nativeExpressADView4 == null) {
                return true;
            }
            nativeExpressADListener.onADClosed(nativeExpressADView4);
            nativeExpressADView4.negativeFeedback();
            return true;
        }
        if (type == 109) {
            NativeExpressADView nativeExpressADView5 = (NativeExpressADView) aDEvent.getParam(NativeExpressADView.class);
            if (nativeExpressADView5 == null) {
                return true;
            }
            nativeExpressADListener.onRenderSuccess(nativeExpressADView5);
            return true;
        }
        if (type != 110) {
            return false;
        }
        NativeExpressADView nativeExpressADView6 = (NativeExpressADView) aDEvent.getParam(NativeExpressADView.class);
        if (nativeExpressADView6 == null) {
            return true;
        }
        nativeExpressADListener.onRenderFail(nativeExpressADView6);
        return true;
    }

    public void loadAD(int i, LoadAdParams loadAdParams) {
        if (m76121a()) {
            if (loadAdParams != null) {
                setAdParams(loadAdParams);
            }
            if (!m76123b()) {
                synchronized (this.f64696j) {
                    this.f64696j.add(Integer.valueOf(i));
                }
                return;
            }
            T t = this.f64599a;
            if (t == 0) {
                m76120a("loadAD");
                return;
            }
            LoadAdParams loadAdParams2 = this.f64701o;
            NEADI neadi = (NEADI) t;
            if (loadAdParams2 != null) {
                neadi.loadAd(i, loadAdParams2);
            } else {
                neadi.loadAd(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static boolean m76159b(NativeExpressMediaListener nativeExpressMediaListener, ADEvent aDEvent) {
        NativeExpressADView nativeExpressADView;
        if (nativeExpressMediaListener == null || (nativeExpressADView = (NativeExpressADView) aDEvent.getParam(NativeExpressADView.class)) == null) {
            return false;
        }
        int type = aDEvent.getType();
        if (type == 201) {
            nativeExpressMediaListener.onVideoCached(nativeExpressADView);
        } else if (type == 202) {
            nativeExpressMediaListener.onVideoStart(nativeExpressADView);
        } else if (type == 204) {
            nativeExpressMediaListener.onVideoPause(nativeExpressADView);
        } else if (type == 206) {
            nativeExpressMediaListener.onVideoComplete(nativeExpressADView);
        } else if (type == 207) {
            Integer num = (Integer) aDEvent.getParam(1, Integer.class);
            if (num != null) {
                nativeExpressMediaListener.onVideoError(nativeExpressADView, AdErrorConvertor.formatErrorCode(num.intValue()));
            }
        } else if (type == 301) {
            nativeExpressMediaListener.onVideoPageOpen(nativeExpressADView);
        } else if (type != 302) {
            switch (type) {
                case 209:
                    nativeExpressMediaListener.onVideoInit(nativeExpressADView);
                    break;
                case 210:
                    if (((Integer) aDEvent.getParam(1, Integer.class)) != null) {
                        nativeExpressMediaListener.onVideoReady(nativeExpressADView, r7.intValue());
                    }
                    break;
                case 211:
                    nativeExpressMediaListener.onVideoLoading(nativeExpressADView);
                    break;
                default:
                    return false;
            }
        } else {
            nativeExpressMediaListener.onVideoPageClose(nativeExpressADView);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static boolean m76161b(NegativeFeedbackListener negativeFeedbackListener, ADEvent aDEvent) {
        if (negativeFeedbackListener == null || aDEvent.getType() != 304) {
            return false;
        }
        negativeFeedbackListener.onComplainSuccess();
        return true;
    }

    /* JADX INFO: renamed from: a */
    private boolean m76153a(ADSize aDSize) {
        if (aDSize != null) {
            this.f64698l = aDSize;
            return false;
        }
        GDTLogger.m76282e("初始化错误：参数adSize不能为空");
        m76116a(2001);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static boolean m76160b(ADRewardListener aDRewardListener, ADEvent aDEvent) {
        if (aDRewardListener == null || aDEvent.getType() != 104) {
            return false;
        }
        Map<String, Object> map = new HashMap<>();
        Object obj = (String) aDEvent.getParam(String.class);
        if (obj != null) {
            map.put("transId", obj);
        }
        String str = (String) aDEvent.getParam(1, String.class);
        if (!TextUtils.isEmpty(str)) {
            map.put(IReward.DEV_EXT, str);
        }
        Object obj2 = (NativeExpressADView) aDEvent.getParam(2, NativeExpressADView.class);
        if (obj2 != null) {
            map.put(IReward.AD_VIEW, obj2);
        }
        aDRewardListener.onReward(map);
        return true;
    }

    @Override // com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: b */
    public void mo76122b(int i) {
        NativeExpressADListener nativeExpressADListener = this.f64699m;
        if (nativeExpressADListener != null) {
            nativeExpressADListener.onNoAD(AdErrorConvertor.formatErrorCode(i));
        }
    }

    @Override // com.p1274qq.p1275e.ads.NativeAbstractAD, com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo76119a(NEADI neadi) {
        super.mo76119a(neadi);
        neadi.setMinVideoDuration(this.f64694h);
        neadi.setMaxVideoDuration(this.f64695i);
        ((NEADI) this.f64599a).setServerSideVerificationOptions(this.f64702p);
        VideoOption videoOption = this.f64697k;
        if (videoOption != null) {
            setVideoOption(videoOption);
        }
        synchronized (this.f64696j) {
            try {
                Iterator<Integer> it = this.f64696j.iterator();
                while (it.hasNext()) {
                    T t = this.f64599a;
                    if (t != 0) {
                        if (this.f64701o != null) {
                            ((NEADI) t).loadAd(it.next().intValue(), this.f64701o);
                        } else {
                            ((NEADI) t).loadAd(it.next().intValue());
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
