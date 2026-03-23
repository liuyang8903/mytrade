package net.metaquotes.channels;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
