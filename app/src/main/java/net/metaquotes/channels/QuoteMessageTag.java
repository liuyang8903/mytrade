package net.metaquotes.channels;

import defpackage.d92;
import java.util.Objects;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class QuoteMessageTag extends MessageTag {
    private final d92 author;
    private final long messageId;
    private final String text;

    public QuoteMessageTag(int i, int i2, long j, String str, long j2, String str2) {
        super(i, i2);
        this.messageId = j;
        this.text = str;
        this.author = new d92(j2, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            QuoteMessageTag quoteMessageTag = (QuoteMessageTag) obj;
            if (this.messageId == quoteMessageTag.messageId && Objects.equals(this.text, quoteMessageTag.text) && Objects.equals(this.author, quoteMessageTag.author)) {
                return true;
            }
        }
        return false;
    }

    public d92 getAuthor() {
        return this.author;
    }

    public long getMessageId() {
        return this.messageId;
    }

    public String getText() {
        return this.text;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.messageId), this.text, this.author);
    }
}
