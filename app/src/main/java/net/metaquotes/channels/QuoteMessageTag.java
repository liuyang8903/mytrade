package net.metaquotes.channels;

import defpackage.tz1;
import java.util.Objects;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class QuoteMessageTag extends MessageTag {
    private final tz1 author;
    private final long messageId;
    private final String text;

    public QuoteMessageTag(int i, int i2, long j, String str, long j2, String str2) {
        super(i, i2);
        this.messageId = j;
        this.text = str;
        this.author = new tz1(j2, str2);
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

    public tz1 getAuthor() {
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
