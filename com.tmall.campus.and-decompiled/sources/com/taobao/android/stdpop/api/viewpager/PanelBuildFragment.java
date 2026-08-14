package com.taobao.android.stdpop.api.viewpager;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.tbabilitykit.C20185R;
import com.taobao.android.weex.WeexFactory;
import com.taobao.themis.external.embed.StartParams;
import com.taobao.themis.external.embed.TMSEmbed;
import com.taobao.themis.external.embed.TMSEmbedSolutionType;
import com.taobao.themis.external.embed.WebStartParams;
import com.taobao.themis.external.embed.Weex2StartParams;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PanelBuildFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class PanelBuildFragment extends Fragment {
    private static final String CONTENT = "content";

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final String IS_WEEX_URL = "isWeex";
    private static final String URL = "url";
    private TMSEmbed mInstance;
    private StartParams mParams;

    /* JADX INFO: compiled from: PanelBuildFragment.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Fragment newInstance(@NotNull PanelPageUrlInfo info) {
            Intrinsics.checkNotNullParameter(info, "info");
            PanelBuildFragment panelBuildFragment = new PanelBuildFragment();
            Bundle bundle = new Bundle();
            if (WeexFactory.engine().isValidWeexV2URL(info.getUrl())) {
                bundle.putBoolean(PanelBuildFragment.IS_WEEX_URL, true);
            } else {
                bundle.putBoolean(PanelBuildFragment.IS_WEEX_URL, false);
            }
            bundle.putString("url", info.getUrl());
            bundle.putSerializable("content", info.getContent());
            panelBuildFragment.setArguments(bundle);
            return panelBuildFragment;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0055  */
    @Override // androidx.fragment.app.Fragment
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        TMSEmbed tMSEmbed;
        TMSEmbed tMSEmbed2;
        String string;
        StartParams startParams;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(C20185R.layout.std_fragment_container, viewGroup, false);
        if (viewInflate == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout");
        }
        FrameLayout frameLayout = (FrameLayout) viewInflate;
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean(IS_WEEX_URL)) {
            StartParams weex2StartParams = new Weex2StartParams();
            Bundle arguments2 = getArguments();
            Serializable serializable = arguments2 != null ? arguments2.getSerializable("content") : null;
            if (!(serializable instanceof JSONObject)) {
                serializable = null;
            }
            weex2StartParams.setInitData((JSONObject) serializable);
            Unit unit = Unit.INSTANCE;
            this.mParams = weex2StartParams;
            FragmentActivity it1 = getActivity();
            if (it1 != null) {
                Intrinsics.checkNotNullExpressionValue(it1, "it1");
                tMSEmbed = new TMSEmbed(it1, TMSEmbedSolutionType.WEEX);
            }
        } else {
            this.mParams = new WebStartParams();
            FragmentActivity it12 = getActivity();
            if (it12 != null) {
                Intrinsics.checkNotNullExpressionValue(it12, "it1");
                tMSEmbed = new TMSEmbed(it12, TMSEmbedSolutionType.WEB_SINGLE_PAGE);
            } else {
                tMSEmbed = null;
            }
        }
        this.mInstance = tMSEmbed;
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string = arguments3.getString("url")) != null && (startParams = this.mParams) != null) {
            startParams.setUrl(string);
        }
        StartParams startParams2 = this.mParams;
        if (startParams2 != null && (tMSEmbed2 = this.mInstance) != null) {
            tMSEmbed2.init(startParams2);
        }
        TMSEmbed tMSEmbed3 = this.mInstance;
        View rootView = tMSEmbed3 != null ? tMSEmbed3.getRootView() : null;
        TMSEmbed tMSEmbed4 = this.mInstance;
        if (tMSEmbed4 != null) {
            tMSEmbed4.render();
        }
        if (rootView != null) {
            frameLayout.addView(rootView);
        }
        return frameLayout;
    }
}
