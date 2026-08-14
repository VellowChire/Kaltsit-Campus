package com.tmall.campus.p1499ui.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FindPartnerResourceCode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002*+Bc\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0005\u0012\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003J\u0013\u0010\u001d\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0005HÆ\u0003J\u0013\u0010\u001e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u0016Jz\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00052\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00052\u0012\b\u0002\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u001b\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u001b\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011¨\u0006,"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/FindPartnerResourceCode;", "Ljava/io/Serializable;", "hasFollow", "", "categoryList", "", "Lcom/tmall/campus/ui/bean/FindPartnerResourceCode$CategoryInfo;", "posts", "Lcom/tmall/campus/ui/bean/PostInfo;", "location", "Lcom/tmall/campus/ui/bean/FindPartnerResourceCode$LocationInfo;", "pageCursor", "extra", ProtocolConst.KEY_HAS_MORE, "", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getCategoryList", "()Ljava/util/List;", "getExtra", "()Ljava/lang/String;", "getHasFollow", "getHasMore", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLocation", "getPageCursor", "getPosts", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/tmall/campus/ui/bean/FindPartnerResourceCode;", "equals", "other", "", "hashCode", "", AtomString.ATOM_toString, "CategoryInfo", "LocationInfo", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class FindPartnerResourceCode implements Serializable {

    @Nullable
    private final List<CategoryInfo> categoryList;

    @Nullable
    private final String extra;

    @Nullable
    private final String hasFollow;

    @Nullable
    private final Boolean hasMore;

    @Nullable
    private final List<LocationInfo> location;

    @Nullable
    private final String pageCursor;

    @Nullable
    private final List<PostInfo> posts;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FindPartnerResourceCode copy$default(FindPartnerResourceCode findPartnerResourceCode, String str, List list, List list2, List list3, String str2, String str3, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = findPartnerResourceCode.hasFollow;
        }
        if ((i & 2) != 0) {
            list = findPartnerResourceCode.categoryList;
        }
        List list4 = list;
        if ((i & 4) != 0) {
            list2 = findPartnerResourceCode.posts;
        }
        List list5 = list2;
        if ((i & 8) != 0) {
            list3 = findPartnerResourceCode.location;
        }
        List list6 = list3;
        if ((i & 16) != 0) {
            str2 = findPartnerResourceCode.pageCursor;
        }
        String str4 = str2;
        if ((i & 32) != 0) {
            str3 = findPartnerResourceCode.extra;
        }
        String str5 = str3;
        if ((i & 64) != 0) {
            bool = findPartnerResourceCode.hasMore;
        }
        return findPartnerResourceCode.copy(str, list4, list5, list6, str4, str5, bool);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHasFollow() {
        return this.hasFollow;
    }

    @Nullable
    public final List<CategoryInfo> component2() {
        return this.categoryList;
    }

    @Nullable
    public final List<PostInfo> component3() {
        return this.posts;
    }

    @Nullable
    public final List<LocationInfo> component4() {
        return this.location;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPageCursor() {
        return this.pageCursor;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getExtra() {
        return this.extra;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getHasMore() {
        return this.hasMore;
    }

    @NotNull
    public final FindPartnerResourceCode copy(@Nullable String hasFollow, @Nullable List<CategoryInfo> categoryList, @Nullable List<PostInfo> posts, @Nullable List<LocationInfo> location, @Nullable String pageCursor, @Nullable String extra, @Nullable Boolean hasMore) {
        return new FindPartnerResourceCode(hasFollow, categoryList, posts, location, pageCursor, extra, hasMore);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FindPartnerResourceCode)) {
            return false;
        }
        FindPartnerResourceCode findPartnerResourceCode = (FindPartnerResourceCode) other;
        return Intrinsics.areEqual(this.hasFollow, findPartnerResourceCode.hasFollow) && Intrinsics.areEqual(this.categoryList, findPartnerResourceCode.categoryList) && Intrinsics.areEqual(this.posts, findPartnerResourceCode.posts) && Intrinsics.areEqual(this.location, findPartnerResourceCode.location) && Intrinsics.areEqual(this.pageCursor, findPartnerResourceCode.pageCursor) && Intrinsics.areEqual(this.extra, findPartnerResourceCode.extra) && Intrinsics.areEqual(this.hasMore, findPartnerResourceCode.hasMore);
    }

    public int hashCode() {
        String str = this.hasFollow;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<CategoryInfo> list = this.categoryList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<PostInfo> list2 = this.posts;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<LocationInfo> list3 = this.location;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str2 = this.pageCursor;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.extra;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.hasMore;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FindPartnerResourceCode(hasFollow=" + this.hasFollow + ", categoryList=" + this.categoryList + ", posts=" + this.posts + ", location=" + this.location + ", pageCursor=" + this.pageCursor + ", extra=" + this.extra + ", hasMore=" + this.hasMore + DinamicTokenizer.TokenRPR;
    }

    public FindPartnerResourceCode(@Nullable String str, @Nullable List<CategoryInfo> list, @Nullable List<PostInfo> list2, @Nullable List<LocationInfo> list3, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool) {
        this.hasFollow = str;
        this.categoryList = list;
        this.posts = list2;
        this.location = list3;
        this.pageCursor = str2;
        this.extra = str3;
        this.hasMore = bool;
    }

    @Nullable
    public final String getHasFollow() {
        return this.hasFollow;
    }

    @Nullable
    public final List<CategoryInfo> getCategoryList() {
        return this.categoryList;
    }

    @Nullable
    public final List<PostInfo> getPosts() {
        return this.posts;
    }

    @Nullable
    public final List<LocationInfo> getLocation() {
        return this.location;
    }

    @Nullable
    public final String getPageCursor() {
        return this.pageCursor;
    }

    @Nullable
    public final String getExtra() {
        return this.extra;
    }

    @Nullable
    public final Boolean getHasMore() {
        return this.hasMore;
    }

    /* JADX INFO: compiled from: FindPartnerResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/FindPartnerResourceCode$CategoryInfo;", "Ljava/io/Serializable;", "id", "", "name", "", "image", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getImage", "()Ljava/lang/String;", "getName", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/ui/bean/FindPartnerResourceCode$CategoryInfo;", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CategoryInfo implements Serializable {

        @Nullable
        private final Integer id;

        @Nullable
        private final String image;

        @Nullable
        private final String name;

        public static /* synthetic */ CategoryInfo copy$default(CategoryInfo categoryInfo, Integer num, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                num = categoryInfo.id;
            }
            if ((i & 2) != 0) {
                str = categoryInfo.name;
            }
            if ((i & 4) != 0) {
                str2 = categoryInfo.image;
            }
            return categoryInfo.copy(num, str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getId() {
            return this.id;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getImage() {
            return this.image;
        }

        @NotNull
        public final CategoryInfo copy(@Nullable Integer id, @Nullable String name, @Nullable String image) {
            return new CategoryInfo(id, name, image);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CategoryInfo)) {
                return false;
            }
            CategoryInfo categoryInfo = (CategoryInfo) other;
            return Intrinsics.areEqual(this.id, categoryInfo.id) && Intrinsics.areEqual(this.name, categoryInfo.name) && Intrinsics.areEqual(this.image, categoryInfo.image);
        }

        public int hashCode() {
            Integer num = this.id;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.name;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.image;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CategoryInfo(id=" + this.id + ", name=" + this.name + ", image=" + this.image + DinamicTokenizer.TokenRPR;
        }

        public CategoryInfo(@Nullable Integer num, @Nullable String str, @Nullable String str2) {
            this.id = num;
            this.name = str;
            this.image = str2;
        }

        @Nullable
        public final Integer getId() {
            return this.id;
        }

        @Nullable
        public final String getName() {
            return this.name;
        }

        @Nullable
        public final String getImage() {
            return this.image;
        }
    }

    /* JADX INFO: compiled from: FindPartnerResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/FindPartnerResourceCode$LocationInfo;", "Ljava/io/Serializable;", "cityCode", "", "locationName", "", "tabType", "", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;)V", "getCityCode", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLocationName", "()Ljava/lang/String;", "getTabType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tmall/campus/ui/bean/FindPartnerResourceCode$LocationInfo;", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class LocationInfo implements Serializable {

        @Nullable
        private final Long cityCode;

        @Nullable
        private final String locationName;

        @Nullable
        private final Integer tabType;

        public static /* synthetic */ LocationInfo copy$default(LocationInfo locationInfo, Long l, String str, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                l = locationInfo.cityCode;
            }
            if ((i & 2) != 0) {
                str = locationInfo.locationName;
            }
            if ((i & 4) != 0) {
                num = locationInfo.tabType;
            }
            return locationInfo.copy(l, str, num);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Long getCityCode() {
            return this.cityCode;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLocationName() {
            return this.locationName;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getTabType() {
            return this.tabType;
        }

        @NotNull
        public final LocationInfo copy(@Nullable Long cityCode, @Nullable String locationName, @Nullable Integer tabType) {
            return new LocationInfo(cityCode, locationName, tabType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LocationInfo)) {
                return false;
            }
            LocationInfo locationInfo = (LocationInfo) other;
            return Intrinsics.areEqual(this.cityCode, locationInfo.cityCode) && Intrinsics.areEqual(this.locationName, locationInfo.locationName) && Intrinsics.areEqual(this.tabType, locationInfo.tabType);
        }

        public int hashCode() {
            Long l = this.cityCode;
            int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
            String str = this.locationName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.tabType;
            return iHashCode2 + (num != null ? num.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LocationInfo(cityCode=" + this.cityCode + ", locationName=" + this.locationName + ", tabType=" + this.tabType + DinamicTokenizer.TokenRPR;
        }

        public LocationInfo(@Nullable Long l, @Nullable String str, @Nullable Integer num) {
            this.cityCode = l;
            this.locationName = str;
            this.tabType = num;
        }

        @Nullable
        public final Long getCityCode() {
            return this.cityCode;
        }

        @Nullable
        public final String getLocationName() {
            return this.locationName;
        }

        @Nullable
        public final Integer getTabType() {
            return this.tabType;
        }
    }
}
