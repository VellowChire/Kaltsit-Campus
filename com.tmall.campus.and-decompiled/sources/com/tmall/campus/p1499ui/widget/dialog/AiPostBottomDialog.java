package com.tmall.campus.p1499ui.widget.dialog;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.google.android.material.imageview.ShapeableImageView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseBottomDialog;
import com.tmall.campus.p1499ui.util.Resource;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AiPostBottomDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0005¢\u0006\u0002\u0010\u0002J \u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\fH\u0016J\b\u0010\u0017\u001a\u00020\u0007H\u0016J\b\u0010\u0018\u001a\u00020\fH\u0016J\u0010\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0016\u0010\u001c\u001a\u00020\f2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bJ\u0010\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/AiPostBottomDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "()V", "aiTitle", "", RemoteMessageConst.Notification.ICON, "margin17", "", "margin32", "margin44", "onItemClickListener", "Lkotlin/Function0;", "", "tryContent", "type", "applyGradient", "textView", "Landroid/widget/TextView;", "colors", "", "positions", "", "dismiss", "getDialogLayoutId", WeexContainerFragment.KEY_INIT_DATA, "initView", "view", "Landroid/view/View;", "setOnTryAiClickListener", "listener", "updateTextViewGradient", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAiPostBottomDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiPostBottomDialog.kt\ncom/tmall/campus/ui/widget/dialog/AiPostBottomDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1#2:179\n*E\n"})
public final class AiPostBottomDialog extends BaseBottomDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public String aiTitle;

    @Nullable
    public String icon;

    @Nullable
    public Function0<Unit> onItemClickListener;

    @Nullable
    public String tryContent;
    public final int margin44 = (int) Resource.getDimens(R$dimen.dp_44);
    public final int margin32 = (int) Resource.getDimens(R$dimen.dp_32);
    public final int margin17 = (int) Resource.getDimens(R$dimen.dp_17);

    @NotNull
    public String type = "AI_POST";

    /* JADX INFO: compiled from: AiPostBottomDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/AiPostBottomDialog$Companion;", "", "()V", "ARG_AI_TITLE", "", "ARG_ICON", "ARG_TRY_CONTENT", "ARG_TYPE", "TYPE_AI_POST", "TYPE_AI_REAL", "newInstance", "Lcom/tmall/campus/ui/widget/dialog/AiPostBottomDialog;", RemoteMessageConst.Notification.ICON, "aiTitle", "tryContent", "type", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public static /* synthetic */ AiPostBottomDialog newInstance$default(Companion companion, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 8) != 0) {
                str4 = "AI_POST";
            }
            return companion.newInstance(str, str2, str3, str4);
        }

        @NotNull
        public final AiPostBottomDialog newInstance(@Nullable String icon, @Nullable String aiTitle, @Nullable String tryContent, @NotNull String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            AiPostBottomDialog aiPostBottomDialog = new AiPostBottomDialog();
            Bundle bundle = new Bundle();
            bundle.putString(RemoteMessageConst.Notification.ICON, icon);
            bundle.putString("ai_title", aiTitle);
            bundle.putString("try_content", tryContent);
            bundle.putString("type", type);
            aiPostBottomDialog.setArguments(bundle);
            return aiPostBottomDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_try_ai_post;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.icon = arguments.getString(RemoteMessageConst.Notification.ICON);
            this.aiTitle = arguments.getString("ai_title");
            this.tryContent = arguments.getString("try_content");
            String string = arguments.getString("type");
            if (string == null) {
                string = "AI_POST";
            } else {
                Intrinsics.checkNotNull(string);
            }
            this.type = string;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x014d  */
    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void initView(@NotNull View view) {
        TextView textView;
        ConstraintLayout constraintLayout;
        TextView textView2;
        TextView textView3;
        ConstraintLayout constraintLayout2;
        String str;
        Unit unit;
        TextView textView4;
        Intrinsics.checkNotNullParameter(view, "view");
        ImageView imageView = (ImageView) view.findViewById(R$id.iv_close);
        ImageView imageView2 = (ImageView) view.findViewById(R$id.iv_ai_post);
        ShapeableImageView shapeableImageView = (ShapeableImageView) view.findViewById(R$id.iv_header);
        TextView textView5 = (TextView) view.findViewById(R$id.tv_ai_title);
        TextView textView6 = (TextView) view.findViewById(R$id.tv_title);
        TextView textView7 = (TextView) view.findViewById(R$id.tv_content);
        ConstraintLayout constraintLayout3 = (ConstraintLayout) view.findViewById(R$id.cl_try);
        TextView textView8 = (TextView) view.findViewById(R$id.tv_try);
        String str2 = this.icon;
        if (str2 != null) {
            Intrinsics.checkNotNull(shapeableImageView);
            textView = textView8;
            constraintLayout = constraintLayout3;
            textView2 = textView7;
            textView3 = textView6;
            ImageViewExtensionsKt.load(shapeableImageView, str2, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        } else {
            textView = textView8;
            constraintLayout = constraintLayout3;
            textView2 = textView7;
            textView3 = textView6;
        }
        String str3 = this.aiTitle;
        if (str3 != null) {
            textView5.setText(str3);
        }
        String str4 = this.type;
        Unit unit2 = null;
        if (Intrinsics.areEqual(str4, "AI_POST")) {
            imageView2.setImageResource(R$drawable.ic_ai_post_title);
            ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
            layoutParams.width = this.margin44;
            layoutParams.height = this.margin17;
            imageView2.setLayoutParams(layoutParams);
            try {
                String str5 = this.tryContent;
                List listSplit$default = str5 != null ? StringsKt__StringsKt.split$default((CharSequence) str5, new String[]{"\n"}, false, 0, 6, (Object) null) : null;
                List list = listSplit$default;
                if (list != null && !list.isEmpty()) {
                    String str6 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0);
                    if (str6 != null) {
                        textView3.setText(str6);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        Intrinsics.checkNotNull(textView3);
                        ViewExtensionsKt.gone(textView3);
                    }
                    String str7 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1);
                    if (str7 != null) {
                        textView4 = textView2;
                        textView4.setText(str7);
                        unit2 = Unit.INSTANCE;
                    } else {
                        textView4 = textView2;
                    }
                    if (unit2 == null) {
                        Intrinsics.checkNotNull(textView4);
                        ViewExtensionsKt.gone(textView4);
                    }
                } else {
                    TextView textView9 = textView2;
                    Intrinsics.checkNotNull(textView3);
                    ViewExtensionsKt.gone(textView3);
                    Intrinsics.checkNotNull(textView9);
                    ViewExtensionsKt.gone(textView9);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            constraintLayout2 = constraintLayout;
            constraintLayout2.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_try_ai_post));
        } else {
            constraintLayout2 = constraintLayout;
            TextView textView10 = textView2;
            if (Intrinsics.areEqual(str4, "AI_REAL")) {
                imageView2.setImageResource(R$drawable.ic_ai_real_post_title);
                ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
                layoutParams2.width = this.margin32;
                layoutParams2.height = this.margin17;
                imageView2.setLayoutParams(layoutParams2);
                Intrinsics.checkNotNull(textView10);
                ViewExtensionsKt.gone(textView10);
                String str8 = this.tryContent;
                if (str8 == null) {
                    str = "";
                    textView3.setText(str);
                    constraintLayout2.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_try_ai_real));
                } else {
                    str = StringsKt__StringsJVMKt.isBlank(str8) ^ true ? str8 : null;
                    if (str == null) {
                    }
                    textView3.setText(str);
                    constraintLayout2.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_try_ai_real));
                }
            }
        }
        Intrinsics.checkNotNull(imageView);
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.AiPostBottomDialog.initView.6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AiPostBottomDialog.this.dismiss();
            }
        });
        Intrinsics.checkNotNull(constraintLayout2);
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout2, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.AiPostBottomDialog.initView.7
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Function0 function0 = AiPostBottomDialog.this.onItemClickListener;
                if (function0 != null) {
                    function0.invoke();
                }
                AiPostBottomDialog.this.dismiss();
            }
        });
        final TextView textView11 = textView;
        textView11.post(new Runnable() { // from class: com.tmall.campus.ui.widget.dialog.AiPostBottomDialog$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AiPostBottomDialog.initView$lambda$6(this.f$0, textView11);
            }
        });
    }

    public static final void initView$lambda$6(AiPostBottomDialog this$0, TextView textView) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(textView);
        this$0.updateTextViewGradient(textView);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
    }

    public final void updateTextViewGradient(TextView textView) {
        String str = this.type;
        if (Intrinsics.areEqual(str, "AI_POST")) {
            Resource resource = Resource.INSTANCE;
            applyGradient(textView, new int[]{resource.getColor(R$color.ct_post_ai_start), resource.getColor(R$color.ct_post_ai_center), resource.getColor(R$color.ct_post_ai_end)}, new float[]{0.0f, 0.5f, 1.0f});
        } else if (Intrinsics.areEqual(str, "AI_REAL")) {
            Resource resource2 = Resource.INSTANCE;
            applyGradient(textView, new int[]{resource2.getColor(R$color.ct_post_ai_real_start), resource2.getColor(R$color.ct_post_ai_real_end)}, new float[]{0.0f, 1.0f});
        }
    }

    public final void applyGradient(TextView textView, int[] colors, float[] positions) {
        textView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, textView.getPaint().measureText(textView.getText().toString()), textView.getTextSize(), colors, positions, Shader.TileMode.CLAMP));
        textView.invalidate();
    }

    public final void setOnTryAiClickListener(@Nullable Function0<Unit> listener) {
        this.onItemClickListener = listener;
    }
}
