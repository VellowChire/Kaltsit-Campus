package com.tmall.campus.photoselector;

import com.luck.picture.lib.C15747R;
import com.luck.picture.lib.style.BottomNavBarStyle;
import com.luck.picture.lib.style.PictureSelectorStyle;
import com.luck.picture.lib.style.SelectMainStyle;
import com.luck.picture.lib.style.TitleBarStyle;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: DefaultSelectorUIStyle.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/photoselector/DefaultSelectorUIStyle;", "Lcom/luck/picture/lib/style/PictureSelectorStyle;", "()V", "defaultBottomBarStyle", "Lcom/luck/picture/lib/style/BottomNavBarStyle;", "defaultSelectMainStyle", "Lcom/luck/picture/lib/style/SelectMainStyle;", "defaultTitleBarStyle", "Lcom/luck/picture/lib/style/TitleBarStyle;", "campus_photoselector_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class DefaultSelectorUIStyle extends PictureSelectorStyle {

    @NotNull
    public final BottomNavBarStyle defaultBottomBarStyle;

    @NotNull
    public final SelectMainStyle defaultSelectMainStyle;

    @NotNull
    public final TitleBarStyle defaultTitleBarStyle;

    public DefaultSelectorUIStyle() {
        TitleBarStyle titleBarStyle = new TitleBarStyle();
        this.defaultTitleBarStyle = titleBarStyle;
        BottomNavBarStyle bottomNavBarStyle = new BottomNavBarStyle();
        this.defaultBottomBarStyle = bottomNavBarStyle;
        SelectMainStyle selectMainStyle = new SelectMainStyle();
        this.defaultSelectMainStyle = selectMainStyle;
        Resource resource = Resource.INSTANCE;
        titleBarStyle.setTitleBackgroundColor(resource.getColor(R$color.white));
        titleBarStyle.setTitleTextColor(resource.getColor(com.tmall.campus.p1499ui.R$color.color_191919));
        titleBarStyle.setTitleLeftBackResource(R$drawable.ic_black_back);
        titleBarStyle.setTitleDrawableRightResource(C15747R.drawable.ps_ic_grey_arrow);
        bottomNavBarStyle.setBottomNarBarBackgroundColor(resource.getColor(R$color.white));
        bottomNavBarStyle.setBottomSelectNumTextColor(resource.getColor(com.tmall.campus.p1499ui.R$color.color_FF2842));
        bottomNavBarStyle.setBottomPreviewSelectTextColor(resource.getColor(com.tmall.campus.p1499ui.R$color.color_FF2842));
        bottomNavBarStyle.setBottomOriginalTextColor(resource.getColor(com.tmall.campus.p1499ui.R$color.color_FF2842));
        bottomNavBarStyle.setCompleteCountTips(false);
        selectMainStyle.setSelectTextColor(resource.getColor(com.tmall.campus.p1499ui.R$color.color_FF2842));
        selectMainStyle.setSelectText(Resource.getString(com.tmall.campus.p1499ui.R$string.confirm));
        selectMainStyle.setAdapterCameraDrawableTop(com.tmall.campus.p1499ui.R$drawable.ic_selector_camera);
        selectMainStyle.setAdapterCameraText(Resource.getString(com.tmall.campus.p1499ui.R$string.selector_camera));
        selectMainStyle.setSelectBackground(R$drawable.ps_photo_select_background);
        setTitleBarStyle(titleBarStyle);
        setBottomBarStyle(bottomNavBarStyle);
        setSelectMainStyle(selectMainStyle);
    }
}
