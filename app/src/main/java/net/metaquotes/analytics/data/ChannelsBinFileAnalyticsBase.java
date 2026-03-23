package net.metaquotes.analytics.data;

import defpackage.dk;
import net.metaquotes.analytics.ChannelsAnalyticsTrackInfo;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ChannelsBinFileAnalyticsBase implements dk {
    public ChannelsBinFileAnalyticsBase(String str) {
        baseInitialize(str);
    }

    @Override // defpackage.dk
    public ChannelsAnalyticsTrackInfo a(String str) {
        return getInfoByKey(str);
    }

    public native boolean addTrackInfo(String str, long j);

    @Override // defpackage.dk
    public boolean b(ChannelsAnalyticsTrackInfo channelsAnalyticsTrackInfo) {
        String a = channelsAnalyticsTrackInfo.a();
        return a(a) == null ? addTrackInfo(a, channelsAnalyticsTrackInfo.b()) : updateTrackInfo(a, channelsAnalyticsTrackInfo.b());
    }

    public native boolean baseInitialize(String str);

    public final native ChannelsAnalyticsTrackInfo getInfoByKey(String str);

    public native int total();

    public native boolean updateTrackInfo(String str, long j);
}
