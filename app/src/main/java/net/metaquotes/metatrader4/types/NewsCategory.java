package net.metaquotes.metatrader4.types;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class NewsCategory implements Comparable<NewsCategory> {
    public int count;
    public boolean isVisible;
    public String name;

    public NewsCategory() {
        this.count = 0;
        this.isVisible = false;
    }

    @Override // java.lang.Comparable
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(NewsCategory newsCategory) {
        String str = this.name;
        if (str == null) {
            return -1;
        }
        String str2 = newsCategory.name;
        if (str2 != null) {
            return str.compareTo(str2);
        }
        return 1;
    }

    public boolean equals(Object obj) {
        return (obj instanceof NewsCategory) && this.name.equals(((NewsCategory) obj).name);
    }

    public NewsCategory(String str, int i, boolean z) {
        this.name = str;
        this.count = i;
        this.isVisible = z;
    }
}
