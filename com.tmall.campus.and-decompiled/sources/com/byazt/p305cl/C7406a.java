package com.byazt.p305cl;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.hqs.C8151vf;
import com.byazt.p288bt.InterfaceC7273a;
import com.byazt.p318da.InterfaceC7468a;
import com.byazt.p318da.InterfaceC7469dt;
import com.byazt.p318da.InterfaceC7470g;
import com.byazt.p318da.InterfaceC7471i;
import com.byazt.p318da.InterfaceC7472mj;
import com.byazt.p318da.InterfaceC7473t;
import com.byazt.p318da.InterfaceC7475w;
import com.byazt.p318da.InterfaceC7476y;
import com.byazt.p321de.C7494fo;
import com.byazt.p321de.C7496i;
import com.byazt.p321de.InterfaceC7492a;
import com.byazt.p321de.InterfaceC7501y;
import com.byazt.p392gn.InterfaceC8012w;
import com.byazt.p408hf.AbstractC8122vf;
import com.byazt.p431id.AbstractC8267a;
import com.byazt.p431id.AbstractC8268vf;
import com.byazt.p617qv.InterfaceC9674vf;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.InterfaceC10167lg;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p725vp.AbstractC10352vf;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.cl.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 886, 63})
public class C7406a extends AbstractC10288t {

    /* JADX INFO: renamed from: cz */
    public InterfaceC7473t f31169cz;

    /* JADX INFO: renamed from: fo */
    public InterfaceC7471i f31170fo;

    /* JADX INFO: renamed from: g */
    public C8151vf f31171g;

    /* JADX INFO: renamed from: h */
    public InterfaceC7470g f31172h;

    /* JADX INFO: renamed from: jq */
    public InterfaceC7475w f31173jq;

    /* JADX INFO: renamed from: ju */
    public InterfaceC7472mj f31174ju;

    /* JADX INFO: renamed from: l */
    public InterfaceC7468a f31175l;

    /* JADX INFO: renamed from: lg */
    public InterfaceC7469dt f31176lg;

    /* JADX INFO: renamed from: qa */
    public InterfaceC7476y f31177qa;

    /* JADX INFO: renamed from: y */
    public AbstractC8268vf f31178y;

    /* JADX INFO: renamed from: z */
    public InterfaceC10167lg f31179z;

    @Override // com.byazt.p709ux.AbstractC10288t
    public void cancelDownload() {
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public boolean hasDestroyed() {
        return false;
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void pauseAppDownload() {
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void registerViewForInteraction(@NonNull Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, C7494fo c7494fo, List<View> list4) {
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void render() {
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void resumeAppDownload() {
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void unregisterView() {
    }

    public void setCustomNativeConvert(InterfaceC7468a interfaceC7468a) {
        this.f31175l = interfaceC7468a;
    }

    public void setCustomNativeExpressConvert(InterfaceC7472mj interfaceC7472mj) {
        this.f31174ju = interfaceC7472mj;
    }

    public void setCustomNativeLifecycleConvert(InterfaceC7470g interfaceC7470g) {
        this.f31172h = interfaceC7470g;
    }

    public void setIGMCustomNativeDislikeConvert(InterfaceC7469dt interfaceC7469dt) {
        this.f31176lg = interfaceC7469dt;
    }

    public void setIGMCustomNativeIsReadyStatusConvert(InterfaceC7476y interfaceC7476y) {
        this.f31177qa = interfaceC7476y;
    }

    public void setCustomNativeCustomizeVideoConvert(InterfaceC7473t interfaceC7473t) {
        this.f31169cz = interfaceC7473t;
    }

    public void setCustomNativeDownloadStatusControllerConvert(InterfaceC7475w interfaceC7475w) {
        this.f31173jq = interfaceC7475w;
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public int getDownloadStatus() {
        InterfaceC7475w interfaceC7475w = this.f31173jq;
        if (interfaceC7475w != null) {
            return interfaceC7475w.m31866vf();
        }
        return -1;
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public final Integer isReadyStatus() {
        InterfaceC7476y interfaceC7476y = this.f31177qa;
        if (interfaceC7476y != null) {
            return interfaceC7476y.m31867vf();
        }
        AbstractC8268vf abstractC8268vf = this.f31178y;
        if (abstractC8268vf != null) {
            return abstractC8268vf.m37709t();
        }
        return super.isReadyStatus();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    @Nullable
    public String getVideoUrl() {
        InterfaceC7473t interfaceC7473t = this.f31169cz;
        if (interfaceC7473t != null) {
            return interfaceC7473t.m31865vf();
        }
        return null;
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    @Nullable
    public C7496i getGMNativeCustomVideoReporter() {
        InterfaceC7473t interfaceC7473t = this.f31169cz;
        if (interfaceC7473t != null) {
            return interfaceC7473t.m31863a();
        }
        return null;
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    @Nullable
    public View getAdView() {
        AbstractC8268vf abstractC8268vf = this.f31178y;
        if (abstractC8268vf != null && (abstractC8268vf instanceof AbstractC10352vf)) {
            return ((AbstractC10352vf) abstractC8268vf).m50573vf();
        }
        InterfaceC7472mj interfaceC7472mj = this.f31174ju;
        if (interfaceC7472mj != null) {
            return interfaceC7472mj.m31862vf();
        }
        return null;
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public View getVideoView() {
        InterfaceC7473t interfaceC7473t = this.f31169cz;
        if (interfaceC7473t != null) {
            return interfaceC7473t.m31864t();
        }
        return super.getVideoView();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void showAd(Activity activity, Object obj, String str) {
        AbstractC8268vf abstractC8268vf = this.f31178y;
        if (abstractC8268vf == null || !(abstractC8268vf instanceof AbstractC8267a)) {
            return;
        }
        ((AbstractC8267a) abstractC8268vf).m37707vf(activity);
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void showSplashAd(ViewGroup viewGroup) {
        AbstractC8268vf abstractC8268vf = this.f31178y;
        if (abstractC8268vf == null || !(abstractC8268vf instanceof AbstractC8122vf)) {
            return;
        }
        ((AbstractC8122vf) abstractC8268vf).m36519vf(viewGroup);
    }

    public void setGMCustomBaseAdapter(AbstractC8268vf abstractC8268vf) {
        this.f31178y = abstractC8268vf;
    }

    public void setGmReceiveBidResultCallback(InterfaceC10167lg interfaceC10167lg) {
        this.f31179z = interfaceC10167lg;
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public InterfaceC7492a getGMNativeAdListener() {
        return this.f46780vf;
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public InterfaceC7501y getGMVideoListener() {
        return this.f46707a;
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public InterfaceC7273a getGMAdAppDownloadListener() {
        return this.f46771t;
    }

    public InterfaceC8012w getTTAdapterCallback() {
        return this.f46752mj;
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public InterfaceC9674vf getGMDrawAdListener() {
        return this.f46782w;
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void onPause() {
        super.onPause();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void onResume() {
        super.onResume();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void setDislikeCallback(Activity activity, C8151vf c8151vf) {
        this.f31171g = c8151vf;
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public C8151vf getDislikeCallback() {
        return this.f31171g;
    }

    public void setDislikeDialogCallBack(InterfaceC7471i interfaceC7471i) {
        this.f31170fo = interfaceC7471i;
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public boolean hasDislike() {
        try {
            InterfaceC7469dt interfaceC7469dt = this.f31176lg;
            if (interfaceC7469dt != null) {
                return interfaceC7469dt.m31860vf();
            }
        } catch (Exception unused) {
        }
        return super.hasDislike();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void bidLoseNotify(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        try {
            Object obj = map.get("bidding_lose_reason_NUM");
            if (obj instanceof Integer) {
                ((Integer) obj).intValue();
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void bidWinNotify(Map<String, Object> map) {
        if (this.f31178y != null) {
            getCpm();
        }
        if (this.f31179z != null) {
            getCpm();
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public AbstractC9904mj getDislikeDialog(Activity activity) {
        InterfaceC7471i interfaceC7471i = this.f31170fo;
        if (interfaceC7471i != null) {
            return interfaceC7471i.m31861vf(activity);
        }
        return super.getDislikeDialog(activity);
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void dislikeClick(String str, Map<String, Object> map) {
        super.dislikeClick(str, map);
    }

    public final void nativeDislikeClick(String str) {
        AbstractC8268vf abstractC8268vf = this.f31178y;
        if (abstractC8268vf != null) {
            abstractC8268vf.m37710vf(this, str);
        }
    }
}
