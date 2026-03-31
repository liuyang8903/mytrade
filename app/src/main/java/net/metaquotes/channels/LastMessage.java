package net.metaquotes.channels;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class LastMessage {
    private final long id;
    private final String text;
    private final long ts;

    public LastMessage(long j, long j2, String str) {
        this.id = j;
        this.ts = j2;
        this.text = str;
    }

    public long getId() {
        return this.id;
    }

    public String getText() {
        return this.text;
    }

    public long getTs() {
        return this.ts;
    }
}
