package net.metaquotes.analytics;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ChannelsAnalyticsTrackInfo {
    private final String a;
    private final long b;

    public ChannelsAnalyticsTrackInfo(String str, long j) {
        this.a = str;
        this.b = j;
    }

    public String a() {
        return this.a;
    }

    public long b() {
        return this.b;
    }

    public String toString() {
        return "AnalyticsTrackInfo{key='" + this.a + "', sendTimeMs=" + this.b + '}';
    }
}
