package net.metaquotes.analytics;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
