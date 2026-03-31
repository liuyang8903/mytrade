package defpackage;

import net.metaquotes.finteza.FintezaConnect;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class lm0 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public enum a {
        SYMBOLS("Symbols"),
        MARKET_WATCH("MarketWatch");

        private String m;

        a(String str) {
            this.m = str;
        }

        public void e() {
            if (lm0.c()) {
                lm0.d("View", this.m);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public enum b {
        JOURNAL("Journal"),
        TRADE("Trade"),
        MAIL("Mail"),
        HISTORY("History"),
        NEWS("News");

        private String m;

        b(String str) {
            this.m = str;
        }

        public void e() {
            if (lm0.c()) {
                lm0.d("Window", this.m);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean c() {
        ml1.j();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(String str, String str2) {
        FintezaConnect.pushEventOur(str + " " + str2);
    }
}
