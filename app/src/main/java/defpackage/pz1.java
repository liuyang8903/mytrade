package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import java.util.Locale;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class pz1 {
    private final Context a;
    private final td3 b;
    private final jf1 c;

    public pz1(Context context, td3 td3Var, jf1 jf1Var) {
        this.a = context;
        this.b = td3Var;
        this.c = jf1Var;
    }

    private Locale b() {
        Configuration configuration;
        Resources resources = this.a.getResources();
        if (resources == null || (configuration = resources.getConfiguration()) == null) {
            return null;
        }
        return configuration.locale;
    }

    public boolean a(ChatMessage chatMessage) {
        Locale b;
        if (chatMessage == null || chatMessage.id == 0 || (b = b()) == null) {
            return false;
        }
        return this.b.a(this.a, c(b, chatMessage));
    }

    public String c(Locale locale, ChatMessage chatMessage) {
        if (locale == null || chatMessage == null) {
            return null;
        }
        return "https://www.mql5.com/" + this.c.a(locale) + "/messaging/" + chatMessage.id;
    }
}
