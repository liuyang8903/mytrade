package defpackage;

import net.metaquotes.analytics.ChannelsAnalyticsTrackInfo;
import net.metaquotes.analytics.data.ChannelsBinFileAnalyticsBase;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class yk {
    private static final Object b = new Object();
    private static yk c;
    private final vk a;

    public yk(vk vkVar) {
        this.a = vkVar;
    }

    private ChannelsAnalyticsTrackInfo a(String str, String str2) {
        return new ChannelsAnalyticsTrackInfo(str + "_" + str2, System.currentTimeMillis() / 1000);
    }

    public static yk b(String str) {
        yk ykVar;
        synchronized (b) {
            try {
                if (c == null) {
                    c = new yk(new ChannelsBinFileAnalyticsBase(str));
                }
                ykVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ykVar;
    }

    private xk f(String str) {
        return wk.a(str);
    }

    public boolean c(String str, String str2) {
        return d(f(str), str2);
    }

    public boolean d(xk xkVar, String str) {
        if (xkVar instanceof al) {
            return true;
        }
        if (!(xkVar instanceof bl)) {
            return false;
        }
        boolean e = e((bl) xkVar, str);
        if (e) {
            g(xkVar.a, str);
        }
        return e;
    }

    public boolean e(bl blVar, String str) {
        ChannelsAnalyticsTrackInfo a = this.a.a(a(blVar.a, str).a());
        if (a == null) {
            return true;
        }
        return System.currentTimeMillis() / 86400000 != (a.b() * 1000) / blVar.a();
    }

    public boolean g(String str, String str2) {
        return this.a.b(a(str, str2));
    }
}
