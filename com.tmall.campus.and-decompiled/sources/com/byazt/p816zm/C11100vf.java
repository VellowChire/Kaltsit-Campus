package com.byazt.p816zm;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.evl.C7714t;
import com.byazt.p652sh.C9918dt;
import com.byazt.p652sh.C9925lg;
import com.byazt.p652sh.C9926mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p696ue.C10202vf;
import com.byazt.p715vc.C10312i;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.DislikeInfo;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationNativeAdInfo;
import com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationViewBinder;
import com.bytedance.sdk.openadsdk.mediation.p831ad.MediationAdDislike;
import com.bytedance.sdk.openadsdk.mediation.p831ad.MediationNativeAdAppInfo;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.zm.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1135, 16})
public class C11100vf implements IMediationNativeAdInfo {

    /* JADX INFO: renamed from: a */
    private ValueSet f50879a;

    /* JADX INFO: renamed from: vf */
    private final Function<SparseArray<Object>, Object> f50880vf;

    public C11100vf(Function<SparseArray<Object>, Object> function) {
        this.f50879a = C7714t.f32900vf;
        function = function == null ? C7714t.f32899t : function;
        this.f50880vf = function;
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, -99999986);
        sparseArray.put(-99999985, SparseArray.class);
        Object objApply = function.apply(sparseArray);
        if (objApply instanceof SparseArray) {
            this.f50879a = C7714t.m33660vf((SparseArray<Object>) objApply).m33661a();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationNativeAdInfo
    public String getTitle() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 268001);
        sparseArray.put(-99999985, String.class);
        return (String) this.f50880vf.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationNativeAdInfo
    public String getDescription() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 268002);
        sparseArray.put(-99999985, String.class);
        return (String) this.f50880vf.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationNativeAdInfo
    public String getIconUrl() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 268003);
        sparseArray.put(-99999985, String.class);
        return (String) this.f50880vf.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationNativeAdInfo
    public String getImageUrl() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 268004);
        sparseArray.put(-99999985, String.class);
        return (String) this.f50880vf.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationNativeAdInfo
    public String getActionText() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 268005);
        sparseArray.put(-99999985, String.class);
        return (String) this.f50880vf.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationNativeAdInfo
    public double getStarRating() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 268006);
        sparseArray.put(-99999985, String.class);
        return ((Double) this.f50880vf.apply(sparseArray)).doubleValue();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationNativeAdInfo
    public List<String> getImageList() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 268007);
        sparseArray.put(-99999985, List.class);
        return (List) this.f50880vf.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationNativeAdInfo
    public String getSource() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 268008);
        sparseArray.put(-99999985, String.class);
        return (String) this.f50880vf.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationNativeAdInfo
    public int getAdImageMode() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 268009);
        sparseArray.put(-99999985, Integer.TYPE);
        return ((Integer) this.f50880vf.apply(sparseArray)).intValue();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationNativeAdInfo
    public int getInteractionType() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 268010);
        sparseArray.put(-99999985, Integer.TYPE);
        return ((Integer) this.f50880vf.apply(sparseArray)).intValue();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationNativeAdInfo
    public void registerView(Activity activity, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, IMediationViewBinder iMediationViewBinder) {
        SparseArray<Object> sparseArray = new SparseArray<>(8);
        sparseArray.put(-99999987, 268011);
        sparseArray.put(0, activity);
        sparseArray.put(1, viewGroup);
        sparseArray.put(2, list);
        sparseArray.put(3, list2);
        sparseArray.put(4, list3);
        sparseArray.put(5, new C10312i(iMediationViewBinder));
        sparseArray.put(-99999985, Void.class);
        this.f50880vf.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationNativeAdInfo
    public MediationNativeAdAppInfo getNativeAdAppInfo() {
        return new C11099t(C9925lg.m47917vf(this.f50879a.objectValue(268101, Object.class)));
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationNativeAdInfo
    public boolean hasDislike() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 268012);
        sparseArray.put(-99999985, Boolean.TYPE);
        return ((Boolean) this.f50880vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationNativeAdInfo
    public MediationAdDislike getDislikeDialog(Activity activity) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(-99999987, 268102);
        sparseArray.put(-99999985, Object.class);
        sparseArray.put(0, activity);
        return new C11098a(C9925lg.m47917vf(this.f50880vf.apply(sparseArray)));
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationNativeAdInfo
    public MediationAdDislike getDislikeDialog(Activity activity, Map<String, Object> map) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(-99999987, 268103);
        sparseArray.put(-99999985, Object.class);
        sparseArray.put(0, activity);
        sparseArray.put(1, map);
        return new C11098a(C9925lg.m47917vf(this.f50880vf.apply(sparseArray)));
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationNativeAdInfo
    public void setDislikeCallback(Activity activity, TTAdDislike.DislikeInteractionCallback dislikeInteractionCallback) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(-99999987, 268016);
        sparseArray.put(-99999985, Void.class);
        sparseArray.put(0, activity);
        sparseArray.put(1, new C10202vf(dislikeInteractionCallback));
        this.f50880vf.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationNativeAdInfo
    public void setDislikeDialog(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(-99999987, 268017);
        sparseArray.put(-99999985, Void.class);
        sparseArray.put(0, tTDislikeDialogAbstract);
        sparseArray.put(1, C9925lg.m47918vf(tTDislikeDialogAbstract.getTTDislikeListViewIds()));
        this.f50880vf.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationNativeAdInfo
    public TTAdDislike getDislikeDialog2(Activity activity) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(-99999987, 268018);
        sparseArray.put(-99999985, Object.class);
        sparseArray.put(0, activity);
        return new C9926mj(C9925lg.m47917vf(this.f50880vf.apply(sparseArray)));
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationNativeAdInfo
    public TTAdDislike getDislikeDialog(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(-99999987, 268019);
        sparseArray.put(-99999985, Object.class);
        sparseArray.put(0, tTDislikeDialogAbstract);
        sparseArray.put(1, C9925lg.m47918vf(tTDislikeDialogAbstract.getTTDislikeListViewIds()));
        return new C9926mj(C9925lg.m47917vf(this.f50880vf.apply(sparseArray)));
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationNativeAdInfo
    public DislikeInfo getDislikeInfo() {
        SparseArray<Object> sparseArray = new SparseArray<>(1);
        sparseArray.put(-99999987, 268020);
        sparseArray.put(-99999985, Object.class);
        return new C9918dt(C9925lg.m47917vf(this.f50880vf.apply(sparseArray)));
    }
}
