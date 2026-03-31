package net.metaquotes.analytics.data;

import defpackage.vk;
import net.metaquotes.analytics.ChannelsAnalyticsTrackInfo;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ChannelsBinFileAnalyticsBase implements vk {
    public ChannelsBinFileAnalyticsBase(String str) {
        baseInitialize(str);
    }

    @Override // defpackage.vk
    public ChannelsAnalyticsTrackInfo a(String str) {
        return getInfoByKey(str);
    }

    public native boolean addTrackInfo(String str, long j);

    @Override // defpackage.vk
    public boolean b(ChannelsAnalyticsTrackInfo channelsAnalyticsTrackInfo) {
        String a = channelsAnalyticsTrackInfo.a();
        return a(a) == null ? addTrackInfo(a, channelsAnalyticsTrackInfo.b()) : updateTrackInfo(a, channelsAnalyticsTrackInfo.b());
    }

    public native boolean baseInitialize(String str);

    public final native ChannelsAnalyticsTrackInfo getInfoByKey(String str);

    public native int total();

    public native boolean updateTrackInfo(String str, long j);
}
