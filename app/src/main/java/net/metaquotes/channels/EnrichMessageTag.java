package net.metaquotes.channels;

import defpackage.al0;
import java.util.Objects;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class EnrichMessageTag extends MessageTag {
    private final String description;
    private final String imageUrl;
    private final al0 preview;
    private final String site;
    private final String title;
    private final String url;

    public EnrichMessageTag(int i, int i2, String str, String str2, String str3, String str4, String str5, int i3, int i4, byte[] bArr) {
        super(i, i2);
        this.url = str;
        this.imageUrl = str2;
        this.title = str3;
        this.site = str4;
        this.description = str5;
        if (i3 <= 0 || i4 <= 0 || bArr == null) {
            this.preview = null;
        } else {
            this.preview = new al0(i3, i4, bArr);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && EnrichMessageTag.class == obj.getClass()) {
            EnrichMessageTag enrichMessageTag = (EnrichMessageTag) obj;
            if (Objects.equals(this.url, enrichMessageTag.url) && Objects.equals(this.imageUrl, enrichMessageTag.imageUrl) && Objects.equals(this.title, enrichMessageTag.title) && Objects.equals(this.site, enrichMessageTag.site) && Objects.equals(this.description, enrichMessageTag.description) && Objects.equals(this.preview, enrichMessageTag.preview)) {
                return true;
            }
        }
        return false;
    }

    public String getDescription() {
        return this.description;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public al0 getPreview() {
        return this.preview;
    }

    public String getSite() {
        return this.site;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Objects.hash(this.url, this.imageUrl, this.title, this.site, this.description, this.preview);
    }
}
