package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import java.util.Arrays;
import java.util.Locale;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class rv2 {
    private final d2 a;
    private final sh1 b;
    private final ny1 c;
    private final za1 d;

    public rv2(d2 d2Var, sh1 sh1Var, ny1 ny1Var, za1 za1Var) {
        v11.e(d2Var, "mql5Chat");
        v11.e(sh1Var, "mql5LoginManager");
        v11.e(ny1Var, "mqUrlBuilder");
        v11.e(za1Var, "webBrowser");
        this.a = d2Var;
        this.b = sh1Var;
        this.c = ny1Var;
        this.d = za1Var;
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
        v11.e(context, "context");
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
        v11.e(context, "context");
        this.d.a(context, c(a(context)));
    }

    public final void e(Context context) {
        v11.e(context, "context");
        qj0.i();
        if (this.a.D() == 0) {
            this.b.b(true);
            return;
        }
        String j = c81.j(Locale.getDefault());
        qi2 qi2Var = qi2.a;
        String format = String.format("https://mql5.com/%s", Arrays.copyOf(new Object[]{j}, 1));
        v11.d(format, "format(...)");
        ((bh1) this.c.get()).h(format).g("menu").e("traders.community").f(context);
    }
}
