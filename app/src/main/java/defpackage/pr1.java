package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import java.util.Locale;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class pr1 {
    private final Context a;
    private final yz2 b;
    private final ha1 c;

    public pr1(Context context, yz2 yz2Var, ha1 ha1Var) {
        this.a = context;
        this.b = yz2Var;
        this.c = ha1Var;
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
