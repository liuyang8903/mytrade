package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import java.util.Arrays;
import java.util.Locale;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class h93 {
    private final e2 a;
    private final tn1 b;
    private final y72 c;
    private final bg1 d;

    public h93(e2 e2Var, tn1 tn1Var, y72 y72Var, bg1 bg1Var) {
        k61.e(e2Var, "mql5Chat");
        k61.e(tn1Var, "mql5LoginManager");
        k61.e(y72Var, "mqUrlBuilder");
        k61.e(bg1Var, "webBrowser");
        this.a = e2Var;
        this.b = tn1Var;
        this.c = y72Var;
        this.d = bg1Var;
    }

    private final Locale a(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        if (configuration == null) {
            return null;
        }
        return configuration.locale;
    }

    private final String c(Locale locale) {
        String language = locale != null ? locale.getLanguage() : null;
        if (language == null) {
            return "https://t.me/mql5dev";
        }
        int hashCode = language.hashCode();
        return hashCode != 3246 ? hashCode != 3276 ? (hashCode == 3651 && language.equals("ru")) ? "https://t.me/mql5ru" : "https://t.me/mql5dev" : !language.equals("fr") ? "https://t.me/mql5dev" : "https://t.me/mql5fr" : language.equals("es") ? "https://t.me/mql5es" : "https://t.me/mql5dev";
    }

    public final String b(Context context) {
        k61.e(context, "context");
        Locale a = a(context);
        String language = a != null ? a.getLanguage() : null;
        if (language == null) {
            return "en";
        }
        int hashCode = language.hashCode();
        if (hashCode != 3179) {
            if (hashCode == 3651) {
                return !language.equals("ru") ? "en" : "ru";
            }
            if (hashCode != 3886 || !language.equals("zh")) {
                return "en";
            }
        } else if (!language.equals("cn")) {
            return "en";
        }
        return "cn";
    }

    public final void d(Context context) {
        k61.e(context, "context");
        this.d.a(context, c(a(context)));
    }

    public final void e(Context context) {
        k61.e(context, "context");
        dm0.i();
        if (this.a.D() == 0) {
            this.b.b(true);
            return;
        }
        String j = fd1.j(Locale.getDefault());
        nu2 nu2Var = nu2.a;
        String format = String.format("https://mql5.com/%s", Arrays.copyOf(new Object[]{j}, 1));
        k61.d(format, "format(...)");
        ((cn1) this.c.get()).h(format).g("menu").e("traders.community").f(context);
    }
}
