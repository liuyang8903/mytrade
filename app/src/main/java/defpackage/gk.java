package defpackage;

import net.metaquotes.analytics.ChannelsAnalyticsTrackInfo;
import net.metaquotes.analytics.data.ChannelsBinFileAnalyticsBase;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class gk {
    private static final Object b = new Object();
    private static gk c;
    private final dk a;

    public gk(dk dkVar) {
        this.a = dkVar;
    }

    private ChannelsAnalyticsTrackInfo a(String str, String str2) {
        return new ChannelsAnalyticsTrackInfo(str + "_" + str2, System.currentTimeMillis() / 1000);
    }

    public static gk b(String str) {
        gk gkVar;
        synchronized (b) {
            try {
                if (c == null) {
                    c = new gk(new ChannelsBinFileAnalyticsBase(str));
                }
                gkVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gkVar;
    }

    private fk f(String str) {
        return ek.a(str);
    }

    public boolean c(String str, String str2) {
        return d(f(str), str2);
    }

    public boolean d(fk fkVar, String str) {
        if (fkVar instanceof ik) {
            return true;
        }
        if (!(fkVar instanceof jk)) {
            return false;
        }
        boolean e = e((jk) fkVar, str);
        if (e) {
            g(fkVar.a, str);
        }
        return e;
    }

    public boolean e(jk jkVar, String str) {
        ChannelsAnalyticsTrackInfo a = this.a.a(a(jkVar.a, str).a());
        if (a == null) {
            return true;
        }
        return System.currentTimeMillis() / 86400000 != (a.b() * 1000) / jkVar.a();
    }

    public boolean g(String str, String str2) {
        return this.a.b(a(str, str2));
    }
}
